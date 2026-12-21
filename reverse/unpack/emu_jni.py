import os
import struct, time, sys, zlib
from unicorn import *
from unicorn.arm64_const import *

IMG='libSecShell.unpacked.bin'
img=open(IMG,'rb').read()
B=0x10000000
STACK=0x80000000; STACK_SIZE=0x200000
HEAP=0x70000000; HEAP_SIZE=0x10000000
STUB=0x50000000; STUB_SIZE=0x20000
JNI_TBL=0x60000000; JNI_SIZE=0x2000
JNI_STUB=0x61000000; JNI_STUB_SIZE=0x2000
ENVPTR=0x62000000
VM=0x63000000; VM_TBL=0x63001000; VM_STUB=0x63002000
HANDLE=0x64000000
GUARD=0x6F000000
SENT=0x40000000

uc=Uc(UC_ARCH_ARM64, UC_MODE_ARM)
uc.mem_map(B,0x160000); uc.mem_write(B,img[:0x160000])
uc.mem_map(STACK,STACK_SIZE)
uc.mem_map(HEAP,HEAP_SIZE)
uc.mem_map(STUB,STUB_SIZE)
uc.mem_map(JNI_TBL,JNI_SIZE); uc.mem_map(JNI_STUB,JNI_STUB_SIZE)
uc.mem_map(ENVPTR,0x1000)
uc.mem_map(VM,0x1000); uc.mem_map(VM_TBL,0x1000); uc.mem_map(VM_STUB,0x1000)
uc.mem_map(HANDLE,0x10000)
uc.mem_map(GUARD,0x2000)
uc.mem_map(SENT,0x1000)

# parse dynsym names
d=open('decoded/lib/arm64-v8a/libSecShell.so','rb').read()
strtab=0x8968
def srel(rel):
    e=d.index(b'\0',strtab+rel); return d[strtab+rel:e].decode('utf-8','replace')
symnames={}
for i in range(1,1500):
    p=0x2320+i*24
    if p+24>len(d): break
    st_name=struct.unpack_from('<I',d,p)[0]
    try: symnames[i]=srel(st_name)
    except: pass
def v2o(v):
    if v<0x119b20: return v
    if 0x12a170<=v<0x12a170+0xa118: return 0x11a170+(v-0x12a170)
    if 0x14a078<=v<0x14a078+0xa54: return 0x125078+(v-0x14a078)
    return None
# relocations
relocs=[]
for base,size in [(0xfff8,0x3de0),(0x13dd8,0xed0)]:
    o=v2o(base)
    for i in range(size//24):
        r_off,r_info,r_add=struct.unpack_from('<QQq',d,o+i*24)
        relocs.append((r_off,r_info>>32,r_info&0xffffffff,r_add))
# assign stubs to imports
func_stubs={}; stub_funcs={}
next_stub=STUB
for r_off,sym,typ,r_add in relocs:
    if typ in (1025,1026):
        name=symnames.get(sym,'?')
        if name not in func_stubs:
            func_stubs[name]=next_stub
            stub_funcs[next_stub]=name
            uc.mem_write(next_stub,b'\xc0\x03\x5f\xd6') # ret
            next_stub+=0x10
print('imports',len(func_stubs))
stub_next=[next_stub]
def get_stub(name):
    if name in func_stubs: return func_stubs[name]
    addr=stub_next[0]; stub_next[0]+=0x10
    func_stubs[name]=addr; stub_funcs[addr]=name
    uc.mem_write(addr,b'\xc0\x03\x5f\xd6')
    if stub_next[0] >= STUB+STUB_SIZE: print('STUB OVERFLOW')
    return addr

# apply relocations
for r_off,sym,typ,r_add in relocs:
    addr=B+r_off
    if typ==1027:
        uc.mem_write(addr,struct.pack('<Q',B+r_add))
    elif typ in (1025,1026):
        name=symnames.get(sym,'?')
        if name in ('__stack_chk_guard','environ','__sF'):
            uc.mem_write(addr,struct.pack('<Q',GUARD))
        else:
            uc.mem_write(addr,struct.pack('<Q',func_stubs[name]))
    elif typ==257:
        uc.mem_write(addr,struct.pack('<Q',0))
    else:
        print('unknown reloc',typ,r_off)
# guard var
uc.mem_write(GUARD,struct.pack('<Q',0x123456789abcdef0))
# JNI tables
for i in range(240):
    uc.mem_write(JNI_TBL+i*8,struct.pack('<Q',JNI_STUB+i*0x10))
    uc.mem_write(JNI_STUB+i*0x10,b'\xc0\x03\x5f\xd6')
uc.mem_write(ENVPTR,struct.pack('<Q',JNI_TBL))
uc.mem_write(VM,struct.pack('<Q',VM_TBL))
for i in range(8):
    uc.mem_write(VM_TBL+i*8,struct.pack('<Q',VM_STUB+i*0x10))
    uc.mem_write(VM_STUB+i*0x10,b'\xc0\x03\x5f\xd6')
uc.mem_write(VM_STUB+6*0x10,b'\xc0\x03\x5f\xd6')

heap_ptr=[HEAP+0x1000]; heap_sizes={}
file_objs={}; file_handle_ctr=[0]; assets={}; asset_handle_ctr=[0]
zstreams={}; zctr=[0]
raw_fds={}; raw_fd_ctr=[1000]
APK_PATH=os.environ.get('APK_PATH','一合物联_2.4.1.apk')
import zipfile
apk_bytes=open(APK_PATH,'rb').read()
apk_zip=zipfile.ZipFile(APK_PATH)
apk_entries={n:apk_zip.read(n) for n in apk_zip.namelist()}

handle_ctr=[0]
def alloc(n):
    n=(n+0xf)&~0xf
    a=heap_ptr[0]; heap_ptr[0]+=n
    return a
def read_cstr(a,maxn=4096):
    if not a: return ''
    out=bytearray()
    for i in range(maxn):
        try: b=uc.mem_read(a+i,1)[0]
        except: break
        if b==0: break
        out.append(b)
    return out.decode('utf-8','replace')
def write_cstr(a,s):
    uc.mem_write(a,s.encode()+b'\0')
class Obj: pass
objects={}; classes={}; methods={}; fields={}; strings={}
register_calls=[]
trace=[]
def make_obj(typ, **kw):
    handle_ctr[0]+=1
    h=HANDLE+handle_ctr[0]*8
    o=Obj(); o.type=typ; o.__dict__.update(kw)
    objects[h]=o
    return h
def make_string(s):
    h=make_obj('String', value=s)
    strings[h]=s
    return h
def make_class(name):
    for h,o in objects.items():
        if o.type=='Class' and o.name==name: return h
    h=make_obj('Class', name=name)
    classes[h]=name
    return h
def make_method(clazz,name,sig):
    handle_ctr[0]+=1
    h=HANDLE+0x200000+handle_ctr[0]*8
    methods[h]=(clazz,name,sig)
    return h
def make_field(clazz,name,sig):
    handle_ctr[0]+=1
    h=HANDLE+0x400000+handle_ctr[0]*8
    fields[h]=(clazz,name,sig)
    return h
def obj_debug(h):
    o=objects.get(h)
    if o: return f"{o.type}:{getattr(o,'value',getattr(o,'name',''))}"
    return f"h={h:x}"
def find_class(name):
    return make_class(name)
def method_name(mid):
    return methods.get(mid,(None,'?',''))[1]
def field_info(fid):
    return fields.get(fid,(None,'?',''))
def default_cstr_value(typ,name):
    if typ=='ApplicationInfo' or typ=='PackageInfo':
        pass
    return None
def call_method(obj, mid, static=False):
    clazz,name,sig=methods.get(mid,(None,'?',''))
    typ=objects.get(obj).type if obj in objects else 'null'
    # log selected
    print('CALL',('static ' if static else '')+f'{clazz}.{name}{sig} on {obj_debug(obj)}',flush=True)
    if static:
        if name=='currentActivityThread': return make_obj('ActivityThread')
        if name=='getSystemContext': return make_obj('Context', path='/data/user/0/com.yhwl.myapplication')
        if name=='currentApplication': return make_obj('Application', path='/data/user/0/com.yhwl.myapplication')
        if name in ('getPackageName',): return make_string('com.yhwl.myapplication')
        if name in ('getFilesDir',): return make_obj('File', path='/data/user/0/com.yhwl.myapplication/files')
        if name=='getApplicationInfo': return make_obj('ApplicationInfo')
        return make_obj('Object')
    if name in ('getSystemContext','getApplicationContext','getBaseContext','getApplication'):
        return make_obj('Context', path='/data/user/0/com.yhwl.myapplication')
    if name=='getPackageManager':
        return make_obj('PackageManager')
    if name in ('getPackageInfo','getApplicationInfo'):
        return make_obj('PackageInfo' if name=='getPackageInfo' else 'ApplicationInfo')
    if name=='getPackageName': return make_string('com.yhwl.myapplication')
    if name in ('getProcessName',): return make_string('com.yhwl.myapplication')
    if name in ('getFilesDir','getCacheDir','getCodeCacheDir','getDataDir','getNoBackupFilesDir'):
        paths={'getFilesDir':'/data/user/0/com.yhwl.myapplication/files','getCacheDir':'/data/user/0/com.yhwl.myapplication/cache','getCodeCacheDir':'/data/user/0/com.yhwl.myapplication/code_cache','getDataDir':'/data/user/0/com.yhwl.myapplication','getNoBackupFilesDir':'/data/user/0/com.yhwl.myapplication/no_backup'}
        return make_obj('File', path=paths.get(name,'/data/user/0/com.yhwl.myapplication'))
    if name in ('getExternalFilesDir','getExternalCacheDir','getExternalFilesDirs','getExternalCacheDirs'):
        return make_obj('File', path='/storage/emulated/0/Android/data/com.yhwl.myapplication/files')
    if name in ('getAbsolutePath','getPath','getCanonicalPath','toString'):
        o=objects.get(obj)
        if o and getattr(o,'path',None) is not None: return make_string(o.path)
        if o and getattr(o,'value',None) is not None: return make_string(o.value)
        if o and getattr(o,'name',None) is not None: return make_string(o.name)
        return make_string('')
    if name in ('getPackageCodePath','getPackageResourcePath'):
        return make_string('/data/app/~~x/com.yhwl.myapplication-1/base.apk')
    if name in ('getClassLoader',):
        return make_obj('ClassLoader')
    if name in ('loadClass','findClass','forName'):
        return make_obj('Class', name='java.lang.Object')
    if name in ('getName',):
        o=objects.get(obj)
        if o and hasattr(o,'name'): return make_string(o.name)
        return make_string('')
    if name in ('getAssets',):
        return make_obj('AssetManager')
    if name in ('getApplicationInfo',):
        return make_obj('ApplicationInfo')
    if name in ('getDir',):
        return make_obj('File', path='/data/user/0/com.yhwl.myapplication/files')
    if name in ('exists','isDirectory','isFile','mkdir','mkdirs','canRead','canWrite'):
        return 1
    if name in ('length',):
        return 0
    if name in ('getClass',):
        o=objects.get(obj)
        return make_class('java.lang.Object' if not o else o.type)
    if name in ('getDeclaredField','getField'):
        return make_field('?', '?', '?')
    if name in ('getDeclaredMethod','getMethod'):
        return make_method('?', '?', '?')
    if name in ('intValue','longValue','booleanValue'):
        return 0
    return make_obj('Object')

def get_field(obj, fid, static=False):
    clazz,name,sig=field_info(fid)
    o=objects.get(obj)
    typ=o.type if o else 'null'
    print('FIELD',('static ' if static else '')+f'{clazz}.{name}{sig} on {obj_debug(obj)}',flush=True)
    if name in ('PKGNAME',): return make_string('com.yhwl.myapplication')
    if name in ('APPNAME',): return make_string('com.yhwl.myapplication.zcom.App')
    if name in ('ACFNAME',): return make_string('androidx.core.app.CoreComponentFactory')
    if name in ('HAVEX86',): return make_string('true')
    if name in ('ISMPAAS',): return make_string('###MPAAS###')
    if name in ('sourceDir','publicSourceDir'):
        return make_string('/data/app/~~x/com.yhwl.myapplication-1/base.apk')
    if name in ('dataDir',):
        return make_string('/data/user/0/com.yhwl.myapplication')
    if name in ('nativeLibraryDir',):
        return make_string('/data/app/~~x/com.yhwl.myapplication-1/lib/arm64')
    if name in ('packageName',):
        return make_string('com.yhwl.myapplication')
    if name in ('applicationInfo',):
        return make_obj('ApplicationInfo')
    if name in ('classLoader',):
        return make_obj('ClassLoader')
    if name in ('value',):
        return make_obj('Object')
    return make_obj('Object')

def jni_call(idx,args):
    x1,x2,x3,x4=args
    # names for logging
    names={4:'GetVersion',6:'FindClass',15:'ExceptionOccurred',17:'ExceptionClear',21:'NewGlobalRef',24:'IsSameObject',25:'NewLocalRef',
           28:'NewObject',29:'NewObjectV',30:'NewObjectA',31:'GetObjectClass',33:'GetMethodID',34:'CallObjectMethod',35:'CallObjectMethodV',36:'CallObjectMethodA',
           37:'CallBooleanMethod',38:'CallBooleanMethodV',39:'CallBooleanMethodA',49:'CallIntMethod',50:'CallIntMethodV',51:'CallIntMethodA',
           61:'CallVoidMethod',62:'CallVoidMethodV',63:'CallVoidMethodA',94:'GetFieldID',95:'GetObjectField',113:'GetStaticMethodID',
           114:'CallStaticObjectMethod',115:'CallStaticObjectMethodV',116:'CallStaticObjectMethodA',129:'CallStaticIntMethod',130:'CallStaticIntMethodV',131:'CallStaticIntMethodA',
           141:'CallStaticVoidMethod',142:'CallStaticVoidMethodV',143:'CallStaticVoidMethodA',144:'GetStaticFieldID',145:'GetStaticObjectField',
           163:'NewString',164:'GetStringLength',167:'NewStringUTF',168:'GetStringUTFLength',169:'GetStringUTFChars',170:'ReleaseStringUTFChars',
           171:'GetArrayLength',172:'NewObjectArray',173:'GetObjectArrayElement',215:'RegisterNatives',219:'GetJavaVM',228:'ExceptionCheck'}
    if idx in (4,): return 0x00010006
    if idx==6:
        nm=read_cstr(x1); h=find_class(nm); print('FindClass',nm,'->',hex(h),flush=True); return h
    if idx==31:
        o=objects.get(x1); nm=o.type if o else 'java.lang.Object'; return make_class(nm)
    if idx in (33,113):
        clazz=classes.get(x1,'?')
        nm=read_cstr(x2); sig=read_cstr(x3)
        mid=make_method(clazz,nm,sig)
        print(('GetStaticMethodID' if idx==113 else 'GetMethodID'),clazz,nm,sig,'->',hex(mid),flush=True)
        return mid
    if idx in (94,144):
        clazz=classes.get(x1,'?')
        nm=read_cstr(x2); sig=read_cstr(x3)
        fid=make_field(clazz,nm,sig)
        print(('GetStaticFieldID' if idx==144 else 'GetFieldID'),clazz,nm,sig,'->',hex(fid),flush=True)
        return fid
    if idx==145: return get_field(x1,x2,True)
    if idx==95: return get_field(x1,x2,False)
    if idx in (34,35,36):
        return call_method(x1,x2,False)
    if idx in (114,115,116):
        return call_method(x1,x2,True)
    if idx in (37,38,39,49,50,51,117,118,119,129,130,131):
        return 0
    if idx in (61,62,63,141,142,143):
        return None
    if idx in (15,17,24,228): return 0
    if idx==21: return x1
    if idx==25: return x1
    if idx==219:
        uc.mem_write(x1,struct.pack('<Q',VM)); return 0
    if idx==215:
        n=x3; arr=x2; regs=[]
        for i in range(min(n,64)):
            namep=struct.unpack('<Q',bytes(uc.mem_read(arr+i*24,8)))[0]
            sigp=struct.unpack('<Q',bytes(uc.mem_read(arr+i*24+8,8)))[0]
            fn=struct.unpack('<Q',bytes(uc.mem_read(arr+i*24+16,8)))[0]
            regs.append((read_cstr(namep),read_cstr(sigp),fn))
        register_calls.append((x1,regs))
        print('*** RegisterNatives class',hex(x1),classes.get(x1,'?'),'n',n,regs,flush=True)
        return 0
    if idx==167:
        s=read_cstr(x1); return make_string(s)
    if idx==163:
        # NewString(env, unicode chars, len) not used much
        return make_string('')
    if idx in (164,168):
        o=objects.get(x1); s=getattr(o,'value','') if o else ''
        return len(s)
    if idx==169:
        o=objects.get(x1); s=getattr(o,'value','') if o else ''
        a=alloc(len(s)+1); write_cstr(a,s); return a
    if idx==170: return None
    if idx==171: return 0
    if idx in (28,29,30):
        return make_obj('Object')
    if idx==172: return make_obj('ObjectArray')
    if idx==173: return 0
    if idx==174: return None
    if idx in (220,221): return None
    return 0

def make_file(path,mode):
    file_handle_ctr[0]+=1
    h=HEAP+0x8000000+file_handle_ctr[0]*0x100  # fixed region in heap
    data=bytearray()
    if 'w' in mode or 'a' in mode:
        data=bytearray()
    else:
        if path.endswith('base.apk'):
            data=bytearray(apk_bytes)
        elif path=='/proc/self/cmdline':
            data=bytearray(b'com.yhwl.myapplication\x00')
        elif path=='/proc/self/maps':
            data=bytearray(b'10000000-11000000 r-xp 00000000 /data/app/com.yhwl.myapplication/base.apk\n')
        elif path in apk_entries:
            data=bytearray(apk_entries[path])
        else:
            data=bytearray()
    file_objs[h]={'path':path,'mode':mode,'data':data,'pos':0,'closed':False}
    print('FOPEN',path,mode,'->',hex(h),'size',len(data),flush=True)
    return h
def raw_open(path, flags):
    raw_fd_ctr[0]+=1
    fd=raw_fd_ctr[0]
    wronly=bool(flags & 3)
    creat=bool(flags & 0x40); trunc=bool(flags & 0x200); append=bool(flags & 0x400)
    data=bytearray()
    if not (flags & 3):
        if path.endswith('base.apk'): data=bytearray(apk_bytes)
        elif path=='/proc/self/cmdline': data=bytearray(b'com.yhwl.myapplication\x00')
        elif path=='/proc/self/maps': data=bytearray(b'10000000-11000000 r-xp 00000000 /data/app/com.yhwl.myapplication/base.apk\n')
        elif path in apk_entries: data=bytearray(apk_entries[path])
    raw_fds[fd]={'path':path,'flags':flags,'data':data,'pos':0}
    print('OPENAT',path,hex(flags),'->',fd,flush=True)
    return fd
def make_asset(name):
    if name in apk_entries:
        data=apk_entries[name]
    elif ('assets/'+name) in apk_entries:
        data=apk_entries['assets/'+name]
    else:
        data=b''
    asset_handle_ctr[0]+=1
    h=HEAP+0x9000000+asset_handle_ctr[0]*0x100
    assets[h]={'name':name,'data':data}
    print('ASSET OPEN',name,'size',len(data),flush=True)
    return h
def hook_code(uc,address,size,user_data):
    trace.append(address)
    if len(trace)>80: del trace[0]
    if address==B+0x1f1b0:
        x27=uc.reg_read(UC_ARM64_REG_X27); x19=uc.reg_read(UC_ARM64_REG_X19)
        print('NULLCALL strings',repr(read_cstr(x27)),repr(read_cstr(x19)),flush=True)
        uc.reg_write(UC_ARM64_REG_X0,0)
        uc.reg_write(UC_ARM64_REG_PC,B+0x1f1b4)
        return
    if address==SENT:
        print('SENTINEL'); uc.emu_stop(); return
    if STUB<=address<STUB+STUB_SIZE:
        name=stub_funcs.get(address)
        if not name: return
        x0=uc.reg_read(UC_ARM64_REG_X0); x1=uc.reg_read(UC_ARM64_REG_X1); x2=uc.reg_read(UC_ARM64_REG_X2); x3=uc.reg_read(UC_ARM64_REG_X3)
        ret=0
        if name=='malloc':
            ret=alloc(x0)
        elif name=='calloc':
            ret=alloc(x0*x1); uc.mem_write(ret,b'\0'*(x0*x1))
        elif name=='realloc':
            ret=alloc(x1)
        elif name=='free': ret=0
        elif name in ('memcpy','memmove'):
            b=bytes(uc.mem_read(x1,x2)); uc.mem_write(x0,b); ret=x0
        elif name=='memset':
            uc.mem_write(x0,bytes([x1&0xff])*x2); ret=x0
        elif name=='strlen':
            ret=len(read_cstr(x0))
        elif name in ('strcmp','strcasecmp'):
            a=read_cstr(x0); b=read_cstr(x1); ret=(a>b)-(a<b)
        elif name in ('strncmp','strncasecmp'):
            a=read_cstr(x0,x2); b=read_cstr(x1,x2); ret=(a>b)-(a<b)
        elif name in ('strcpy','stpcpy'):
            s=read_cstr(x1); write_cstr(x0,s); ret=x0
        elif name=='strncpy':
            s=read_cstr(x1,x2)[:x2]; uc.mem_write(x0,s.encode()+b'\0'*max(0,x2-len(s))); ret=x0
        elif name=='strcat':
            a=read_cstr(x0); b=read_cstr(x1); write_cstr(x0,a+b); ret=x0
        elif name=='strncat':
            a=read_cstr(x0); b=read_cstr(x1)[:x2]; write_cstr(x0,a+b); ret=x0
        elif name in ('strchr','strrchr'):
            s=read_cstr(x0); c=chr(x1&0xff); idx=s.rfind(c) if name=='strrchr' else s.find(c)
            ret=(x0+idx) if idx>=0 else 0
        elif name in ('strstr','strcasestr'):
            a=read_cstr(x0).lower() if name=='strcasestr' else read_cstr(x0)
            b=read_cstr(x1).lower() if name=='strcasestr' else read_cstr(x1)
            idx=a.find(b); ret=(x0+idx) if idx>=0 else 0
        elif name=='memcmp':
            a=bytes(uc.mem_read(x0,x2)); b=bytes(uc.mem_read(x1,x2)); ret=(a>b)-(a<b)
        elif name in ('atoi','atol','strtol'):
            try: ret=int(read_cstr(x0).strip() or '0',0)
            except: ret=0
        elif name in ('sprintf','snprintf'):
            if name=='sprintf':
                n=None; fmt=read_cstr(x1); args=[x2,x3,uc.reg_read(UC_ARM64_REG_X4),uc.reg_read(UC_ARM64_REG_X5)]
            else:
                n=x1; fmt=read_cstr(x2); args=[x3,uc.reg_read(UC_ARM64_REG_X4),uc.reg_read(UC_ARM64_REG_X5),uc.reg_read(UC_ARM64_REG_X6)]
            ai=0; out=''; i=0
            while i<len(fmt):
                if fmt[i]=='%' and i+1<len(fmt):
                    c=fmt[i+1]
                    if c=='s': out+=read_cstr(args[ai]); ai+=1; i+=2; continue
                    if c in 'dxp': out+=(str(args[ai]) if c=='d' else hex(args[ai])); ai+=1; i+=2; continue
                    if c=='%': out+='%'; i+=2; continue
                out+=fmt[i]; i+=1
            if name=='sprintf':
                write_cstr(x0,out); ret=len(out)
            else:
                uc.mem_write(x0,out.encode()[:max(0,n-1)]+b'\0'); ret=len(out)
        elif name=='__android_log_print':
            print('LOG',x1,x2,read_cstr(x3)[:300],flush=True); ret=0
        elif name in ('abort','__stack_chk_fail'):
            print('ABORT',name); uc.emu_stop(); ret=0
        elif name=='__errno':
            ret=GUARD+8
        elif name in ('pthread_mutex_lock','pthread_mutex_unlock','pthread_mutex_init','pthread_once','pthread_key_create','pthread_setspecific'):
            ret=0
        elif name in ('prctl','ptrace','sigemptyset','sigaction','signal'):
            ret=0
        elif name in ('sysconf','getpagesize'):
            ret=4096
        elif name=='getpid': ret=1234
        elif name=='time': ret=0
        elif name=='getenv': ret=0
        elif name=='__system_property_get':
            prop=read_cstr(x0)
            vals={'ro.build.version.sdk':'34','ro.build.version.release':'14','ro.product.cpu.abi':'arm64-v8a','ro.product.cpu.abilist':'arm64-v8a','ro.build.type':'user','ro.debuggable':'0','ro.secure':'1','ro.product.cpu.abilist32':'','ro.product.cpu.abilist64':'arm64-v8a'}
            val=vals.get(prop,'0')
            uc.mem_write(x1,val.encode()+b'\0'); ret=len(val); print('PROP',prop,'=',val,flush=True)
        elif name in ('open','access'):
            path=read_cstr(x0)
            print('CALL',name,path[:120],flush=True)
            ret=0 if (name=='access' and ('/system/lib/libart.so' in path or '/system/lib/libdvm.so' in path)) else -1
        elif name=='read': ret=0
        elif name=='write': ret=x2
        elif name=='close': ret=0
        elif name=='mmap': ret=alloc(x1)
        elif name=='dlopen':
            p=read_cstr(x0); print('DLOPEN',p,hex(x1),flush=True); ret=0x50000001
        elif name=='dlsym':
            sym=read_cstr(x1); a=get_stub(sym); print('DLSYM',read_cstr(x0) if x0 not in (0x50000001,) else 'libc',sym,'->',hex(a),flush=True); ret=a
        elif name=='fopen':
            path=read_cstr(x0); mode=read_cstr(x1); ret=make_file(path,mode)
        elif name=='fclose':
            fo=file_objs.get(x0)
            if fo: fo['closed']=True
            ret=0
        elif name=='rewind':
            fo=file_objs.get(x0)
            if fo: fo['pos']=0
            ret=0
        elif name=='ferror': ret=0
        elif name=='fread':
            # fread(ptr,size,nmemb,stream)
            fo=file_objs.get(x3); sz=x1; nm=x2; want=sz*nm
            if fo:
                data=fo['data'][fo['pos']:fo['pos']+want]; fo['pos']+=len(data)
                uc.mem_write(x0,bytes(data))
                ret=len(data)//sz if sz else 0
            else: ret=0
        elif name=='fwrite':
            # fwrite(ptr,size,nmemb,stream)
            fo=file_objs.get(x3); data=bytes(uc.mem_read(x0,x1*x2))
            if fo:
                fo['data'][fo['pos']:fo['pos']+len(data)]=data; fo['pos']+=len(data)
                if len(fo['data'])<fo['pos']: fo['data'].extend(b'\x00'*(fo['pos']-len(fo['data'])))
                if len(fo['data'])>fo['pos']: pass
                print('FWRITE',fo['path'],'bytes',len(data),flush=True)
            ret=x2
        elif name=='fgets':
            fo=file_objs.get(x2); n=x1
            if fo:
                data=fo['data'][fo['pos']:fo['pos']+max(0,n-1)]
                e=data.find(b'\n')
                if e>=0: data=data[:e+1]
                fo['pos']+=len(data)
                if data:
                    uc.mem_write(x0,bytes(data)+b'\x00'); ret=x0
                else: ret=0
            else: ret=0
        elif name=='fseek':
            fo=file_objs.get(x0); off=x1; whence=x2
            if fo:
                if whence==0: fo['pos']=off
                elif whence==1: fo['pos']+=off
                elif whence==2: fo['pos']=len(fo['data'])+off
                ret=0
            else: ret=-1
        elif name=='ftell':
            fo=file_objs.get(x0); ret=fo['pos'] if fo else 0
        elif name=='fgetc':
            fo=file_objs.get(x0)
            if fo and fo['pos']<len(fo['data']): ret=fo['data'][fo['pos']]; fo['pos']+=1
            else: ret=-1
        elif name in ('fputc','fputs'): ret=0
        elif name=='fdopen': ret=make_file('fd','r+')
        elif name=='popen':
            path=read_cstr(x0); mode=read_cstr(x1); ret=make_file(path,mode)
        elif name=='pclose': ret=0
        elif name=='fscanf':
            print('FSCANF',read_cstr(x1) if file_objs.get(x0) else read_cstr(x1),flush=True); ret=0
        elif name=='opendir': print('OPENDIR',read_cstr(x0),flush=True); ret=alloc(0x100)
        elif name=='readdir': ret=0
        elif name=='closedir': ret=0
        elif name in ('stat','lstat','lstat64'): ret=-1
        elif name=='readlink': ret=-1
        elif name in ('mkdir',): ret=0
        elif name in ('unlink','remove','rename'): ret=0
        elif name=='getppid': ret=1
        elif name=='isatty': ret=0
        elif name=='inflateInit2_':
            # x0=strm, x1=windowBits, x2=version, x3=stream_size
            wb=x1
            if wb & 0xffffffff >= 0x80000000: wb=wb-(1<<32)
            try: d=zlib.decompressobj(wb)
            except Exception as e:
                print('inflateInit2 err',wb,e); ret=-2
            else:
                zstreams[x0]={'d':d,'wb':wb,'total_in':0,'total_out':0,'eof':False}
                ret=0
        elif name=='inflate':
            # x0=strm, x1=flush
            st=zstreams.get(x0)
            if not st: ret=-2
            else:
                d=st['d']
                ni=struct.unpack('<Q',bytes(uc.mem_read(x0,8)))[0]
                ai=struct.unpack('<I',bytes(uc.mem_read(x0+8,4)))[0]
                no=struct.unpack('<Q',bytes(uc.mem_read(x0+24,8)))[0]
                ao=struct.unpack('<I',bytes(uc.mem_read(x0+32,4)))[0]
                inp=bytes(uc.mem_read(ni,ai)) if ai else b''
                try:
                    out=d.decompress(inp, ao if ao else 1)
                except Exception as e:
                    print('inflate err',e); out=b''
                consumed=len(inp)-len(d.unconsumed_tail)
                if out: uc.mem_write(no,out[:ao])
                # update struct
                uc.mem_write(x0,struct.pack('<Q',ni+consumed))
                uc.mem_write(x0+8,struct.pack('<I',ai-consumed))
                uc.mem_write(x0+24,struct.pack('<Q',no+len(out)))
                uc.mem_write(x0+32,struct.pack('<I',max(0,ao-len(out))))
                ti=struct.unpack('<Q',bytes(uc.mem_read(x0+16,8)))[0]+consumed
                to=struct.unpack('<Q',bytes(uc.mem_read(x0+40,8)))[0]+len(out)
                uc.mem_write(x0+16,struct.pack('<Q',ti))
                uc.mem_write(x0+40,struct.pack('<Q',to))
                if d.eof: ret=1
                elif len(out)==0 and consumed==0: ret=-5
                else: ret=0
        elif name=='inflateEnd':
            zstreams.pop(x0,None); ret=0
        elif name=='crc32':
            # crc32(crc, buf, len)
            try:
                b=bytes(uc.mem_read(x1,x2)) if x2 else b''
                ret=zlib.crc32(b,x0&0xffffffff)&0xffffffff
            except Exception: ret=0
        elif name=='get_crc_table': ret=0
        elif name=='deflateInit2_': ret=-2
        elif name=='deflate': ret=-2
        elif name=='deflateEnd': ret=0
        elif name=='AAssetManager_fromJava':
            ret=0x51000000
        elif name=='AAssetManager_open':
            nm=read_cstr(x1); ret=make_asset(nm)
        elif name=='AAsset_getLength':
            a=assets.get(x0); ret=len(a['data']) if a else 0
        elif name=='AAsset_getBuffer':
            a=assets.get(x0)
            if a:
                p=alloc(len(a['data'])); uc.mem_write(p,a['data']); ret=p
            else: ret=0
        elif name=='AAsset_close': ret=0
        elif name in ('__cxa_atexit','__cxa_finalize'): ret=0
        elif name in ('strdup',):
            a=read_cstr(x0); p=alloc(len(a)+1); write_cstr(p,a); ret=p
        else:
            print('UNIMPL',name,'x0',hex(x0),'x1',hex(x1),'x2',hex(x2),flush=True); ret=0
        uc.reg_write(UC_ARM64_REG_X0,ret&0xffffffffffffffff)
        uc.reg_write(UC_ARM64_REG_PC,uc.reg_read(UC_ARM64_REG_LR))
        return
    if JNI_STUB<=address<JNI_STUB+JNI_STUB_SIZE:
        idx=(address-JNI_STUB)//0x10
        args=[uc.reg_read(r) for r in (UC_ARM64_REG_X1,UC_ARM64_REG_X2,UC_ARM64_REG_X3,UC_ARM64_REG_X4)]
        ret=jni_call(idx,args)
        uc.reg_write(UC_ARM64_REG_X0,(ret or 0)&0xffffffffffffffff)
        uc.reg_write(UC_ARM64_REG_PC,uc.reg_read(UC_ARM64_REG_LR))
        return
    if VM_STUB<=address<VM_STUB+0x100:
        idx=(address-VM_STUB)//0x10
        if idx==6:
            vm,x1,x2=uc.reg_read(UC_ARM64_REG_X0),uc.reg_read(UC_ARM64_REG_X1),uc.reg_read(UC_ARM64_REG_X2)
            uc.mem_write(x1,struct.pack('<Q',ENVPTR))
            uc.reg_write(UC_ARM64_REG_X0,0)
            uc.reg_write(UC_ARM64_REG_PC,uc.reg_read(UC_ARM64_REG_LR))
            return
        print('VM call',idx); uc.reg_write(UC_ARM64_REG_X0,0); uc.reg_write(UC_ARM64_REG_PC,uc.reg_read(UC_ARM64_REG_LR)); return

def dump_dexes(label):
    import os
    end=heap_ptr[0]; idx=0
    print('DUMPDEX',label,flush=True)
    step=4*1024*1024
    seen=[]
    for base in range(HEAP,end,step):
        n=min(step,end-base)
        try: b=bytes(uc.mem_read(base,n))
        except: continue
        pos=0
        while True:
            i=b.find(b'dex\n',pos)
            if i<0: break
            addr=base+i
            if all(abs(addr-x)>4 for x in seen):
                seen.append(addr)
                try:
                    hdr=bytes(uc.mem_read(addr,0x70))
                    magic=hdr[:8]; fs=struct.unpack_from('<I',hdr,0x20)[0]; hs=struct.unpack_from('<I',hdr,0x24)[0]; et=struct.unpack_from('<I',hdr,0x28)[0]
                    if magic[:4]==b'dex\n' and hs==0x70 and et==0x12345678 and 0x70<fs<0x8000000:
                        data=bytes(uc.mem_read(addr,fs))
                        fn=f'dumped/dex_{idx}_{addr:x}.dex'
                        open(fn,'wb').write(data)
                        print('DEX',idx,hex(addr),'size',hex(fs),'strings',struct.unpack_from('<I',hdr,0x38)[0],'types',struct.unpack_from('<I',hdr,0x40)[0],'classes',struct.unpack_from('<I',hdr,0x60)[0],'->',fn,flush=True)
                        idx+=1
                except Exception as e:
                    print('DEXERR',hex(addr),e)
            pos=i+1
def scan_mem(label):
    end=heap_ptr[0]
    print('SCAN',label,'heap range',hex(HEAP),hex(end),flush=True)
    pats=[b'Lcom/yhwl/myapplication/zcom/App;',b'dex\n038\x00',b'dex\n035\x00',b'Lcom/yhwl/myapplication/',b'com.anythink',b'placementId']
    res={p:[] for p in pats}
    step=4*1024*1024
    for base in range(HEAP,end,step):
        n=min(step,end-base)
        try: b=bytes(uc.mem_read(base,n))
        except: continue
        for p in pats:
            pos=0
            while True:
                i=b.find(p,pos)
                if i<0: break
                res[p].append(base+i); pos=i+1
                if len(res[p])>=8: break
    for p,ls in res.items():
        if ls: print('PAT',p[:30],len(ls),[hex(x) for x in ls[:8]],flush=True)
uc.hook_add(UC_HOOK_CODE, hook_code)

def hook_mem_invalid(uc,access,address,size,value,user_data):
    print('MEM INVALID',access,hex(address),'size',size,'pc',hex(uc.reg_read(UC_ARM64_REG_PC)-B))
    return False
def hook_intr(uc, intno, user_data):
    x8=uc.reg_read(UC_ARM64_REG_X8)
    x0=uc.reg_read(UC_ARM64_REG_X0); x1=uc.reg_read(UC_ARM64_REG_X1); x2=uc.reg_read(UC_ARM64_REG_X2); x3=uc.reg_read(UC_ARM64_REG_X3)
    ret=0
    if x8==56: # openat
        path=read_cstr(x1); fd=raw_open(path,x2); ret=fd
    elif x8==63: # read
        fo=raw_fds.get(x0)
        if fo:
            data=fo['data'][fo['pos']:fo['pos']+x2]; fo['pos']+=len(data)
            uc.mem_write(x1,bytes(data)); ret=len(data)
        else: ret=-9
    elif x8==64: # write
        if x0 in (1,2): print('SYSWRITE',x0,bytes(uc.mem_read(x1,min(x2,200))),flush=True); ret=x2
        else:
            fo=raw_fds.get(x0)
            if fo:
                data=bytes(uc.mem_read(x1,x2))
                fo['data'][fo['pos']:fo['pos']+len(data)]=data; fo['pos']+=len(data)
                if len(fo['data'])<fo['pos']: fo['data'].extend(b'\x00'*(fo['pos']-len(fo['data'])))
                print('SYSWRITE',fo['path'],len(data),flush=True); ret=len(data)
            else: ret=-9
    elif x8==57: # close
        raw_fds.pop(x0,None); ret=0
    elif x8==62: # lseek
        fo=raw_fds.get(x0)
        if fo:
            if x2==0: fo['pos']=x1
            elif x2==1: fo['pos']+=x1
            elif x2==2: fo['pos']=len(fo['data'])+x1
            ret=fo['pos']
        else: ret=-9
    elif x8==222: # mmap
        ret=alloc(x1)
    elif x8==226: # mprotect
        ret=0
    elif x8==215: # munmap
        ret=0
    elif x8 in (93,94): # exit/exit_group
        print('SYSEXIT',x0); uc.emu_stop(); ret=0
    elif x8 in (172,178): # getpid/gettid
        ret=1234
    elif x8==173: ret=1
    elif x8 in (174,175): ret=10000
    elif x8 in (176,177): ret=10000
    elif x8==167: # prctl
        ret=0
    elif x8==113: # clock_gettime
        try: uc.mem_write(x1,b'\x00'*16)
        except: pass
        ret=0
    elif x8==278: # getrandom
        try: uc.mem_write(x0,b'\x00'*x1)
        except: pass
        ret=x1
    elif x8==80: # fstat
        try: uc.mem_write(x1,b'\x00'*128)
        except: pass
        ret=0
    elif x8==79: # newfstatat
        ret=-1
    elif x8==29: ret=-1
    elif x8==98: ret=0
    elif x8==233: ret=0
    elif x8==214: ret=0
    else:
        print('UNHANDLED SVC',x8,'pc',hex(uc.reg_read(UC_ARM64_REG_PC)-B),flush=True)
        ret=-1
    uc.reg_write(UC_ARM64_REG_X0,ret&0xffffffffffffffff)
    uc.reg_write(UC_ARM64_REG_PC,uc.reg_read(UC_ARM64_REG_PC)+4)
uc.hook_add(UC_HOOK_INTR, hook_intr)
uc.hook_add(UC_HOOK_MEM_INVALID, hook_mem_invalid)
# run initializer 0x1b228 then JNI_OnLoad
sp=STACK+STACK_SIZE-0x1000
uc.reg_write(UC_ARM64_REG_SP,sp)
uc.reg_write(UC_ARM64_REG_LR,SENT)
uc.reg_write(UC_ARM64_REG_X0,0)
print('=== preinit 0x1b228 ===',flush=True)
try:
    uc.emu_start(B+0x1b228,0,timeout=30*1000000)
except UcError as e:
    print('PREINIT ERR',e,'pc rel',hex(uc.reg_read(UC_ARM64_REG_PC)-B),'lr',hex(uc.reg_read(UC_ARM64_REG_LR)))
print('after preinit slot 0x134b90 =',hex(struct.unpack('<Q',bytes(uc.mem_read(B+0x134b90,8)))[0]), 'sp',hex(uc.reg_read(UC_ARM64_REG_SP)),'lr',hex(uc.reg_read(UC_ARM64_REG_LR)))
# reset stack and trace
uc.reg_write(UC_ARM64_REG_SP,sp)
uc.reg_write(UC_ARM64_REG_LR,SENT)
uc.reg_write(UC_ARM64_REG_X0,VM)
uc.reg_write(UC_ARM64_REG_X1,0)
trace.clear()
print('=== JNI_OnLoad ===',flush=True)
t=time.time()
try:
    uc.emu_start(B+0x3b5b0,0,timeout=60*1000000)
except UcError as e:
    print('UC ERR',e,'pc rel',hex(uc.reg_read(UC_ARM64_REG_PC)-B),'lr',hex(uc.reg_read(UC_ARM64_REG_LR)))
print('JNI_OnLoad done',time.time()-t,'ret',hex(uc.reg_read(UC_ARM64_REG_X0)),'pc',hex(uc.reg_read(UC_ARM64_REG_PC)),'lr',hex(uc.reg_read(UC_ARM64_REG_LR)),'sp',hex(uc.reg_read(UC_ARM64_REG_SP)))
scan_mem('after JNI_OnLoad')
dump_dexes('after JNI_OnLoad')
# call H.attach(JNIEnv*, jclass H, Application, Context)
h_cls=None
for hh,oo in objects.items():
    if oo.type=='Class' and oo.name=='com/SecShell/SecShell/H': h_cls=hh
if h_cls is None: h_cls=make_class('com/SecShell/SecShell/H')
app=make_obj('Application'); ctx=make_obj('Context',path='/data/user/0/com.yhwl.myapplication')
print('=== H.attach ===', 'cls',hex(h_cls),'app',hex(app),'ctx',hex(ctx),flush=True)
uc.reg_write(UC_ARM64_REG_SP,sp)
uc.reg_write(UC_ARM64_REG_LR,SENT)
uc.reg_write(UC_ARM64_REG_X0,ENVPTR)
uc.reg_write(UC_ARM64_REG_X1,h_cls)
uc.reg_write(UC_ARM64_REG_X2,app)
uc.reg_write(UC_ARM64_REG_X3,ctx)
trace.clear()
t=time.time()
try:
    uc.emu_start(B+0x2bddc,0,timeout=120*1000000)
except UcError as e:
    print('ATTACH UC ERR',e,'pc rel',hex(uc.reg_read(UC_ARM64_REG_PC)-B),'lr',hex(uc.reg_read(UC_ARM64_REG_LR)))
print('attach done',time.time()-t,'ret',hex(uc.reg_read(UC_ARM64_REG_X0)),'pc',hex(uc.reg_read(UC_ARM64_REG_PC)),'lr',hex(uc.reg_read(UC_ARM64_REG_LR)),'sp',hex(uc.reg_read(UC_ARM64_REG_SP)))
# call H.bb(JNIEnv*, jclass, Context, Application b, Application a)
app2=make_obj('Application')
print('=== H.bb ===', 'ctx',hex(ctx),'app',hex(app),'app2',hex(app2),flush=True)
uc.reg_write(UC_ARM64_REG_SP,sp)
uc.reg_write(UC_ARM64_REG_LR,SENT)
uc.reg_write(UC_ARM64_REG_X0,ENVPTR)
uc.reg_write(UC_ARM64_REG_X1,h_cls)
uc.reg_write(UC_ARM64_REG_X2,ctx)
uc.reg_write(UC_ARM64_REG_X3,app)
uc.reg_write(UC_ARM64_REG_X4,app2)
trace.clear()
t=time.time()
try:
    uc.emu_start(B+0x27484,0,timeout=240*1000000)
except UcError as e:
    print('BB UC ERR',e,'pc rel',hex(uc.reg_read(UC_ARM64_REG_PC)-B),'lr',hex(uc.reg_read(UC_ARM64_REG_LR)))
print('bb done',time.time()-t,'ret',hex(uc.reg_read(UC_ARM64_REG_X0)),'pc',hex(uc.reg_read(UC_ARM64_REG_PC)),'lr',hex(uc.reg_read(UC_ARM64_REG_LR)),'sp',hex(uc.reg_read(UC_ARM64_REG_SP)))
scan_mem('after H.bb')
print('last trace rel', [hex(x-B) if x>=B else hex(x) for x in trace])
for h,fo in file_objs.items():
    if fo['data']: print('FILEOBJ',fo['path'],len(fo['data']),fo['data'][:16].hex())
for fd,fo in raw_fds.items():
    if fo['data']: print('RAWFD',fd,fo['path'],len(fo['data']),fo['data'][:16].hex())

