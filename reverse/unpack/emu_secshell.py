import os
import struct, time, sys
from unicorn import *
from unicorn.arm64_const import *

PATH=os.environ.get('LIBSEC_PATH','decoded/lib/arm64-v8a/libSecShell.so')
data=open(PATH,'rb').read()
B=0x10000000
IMG_SIZE=0x160000
STACK=0x70000000
STACK_SIZE=0x200000
SENTINEL=0x40000000
BUMP_START=0x30000000
uc=Uc(UC_ARCH_ARM64, UC_MODE_ARM)
uc.mem_map(B, IMG_SIZE)
# map segments
def seg(vaddr, off, size):
    uc.mem_write(B+vaddr, data[off:off+size])
seg(0,0,0x119b20)
seg(0x12a170,0x11a170,0xa118)
seg(0x14a078,0x125078,0xa54)
uc.mem_map(STACK, STACK_SIZE)
uc.mem_map(SENTINEL, 0x1000)
uc.mem_map(BUMP_START, 0x2000000)  # 32MB for our buffers
bump=[BUMP_START]
count=[0]
t0=time.time()

def ret(uc, retval=None):
    if retval is not None: uc.reg_write(UC_ARM64_REG_X0, retval & 0xffffffffffffffff)
    lr=uc.reg_read(UC_ARM64_REG_LR)
    uc.reg_write(UC_ARM64_REG_PC, lr)

def hook_code(uc, address, size, user_data):
    if address==SENTINEL:
        print('reached sentinel', time.time()-t0); uc.emu_stop(); return
    if address==B+0x14a18c:
        x0=uc.reg_read(UC_ARM64_REG_X0); x1=uc.reg_read(UC_ARM64_REG_X1)
        x2=uc.reg_read(UC_ARM64_REG_X2); x3=uc.reg_read(UC_ARM64_REG_X3)
        print(f'mmap(addr={x0:x}, len={x1:x}, prot={x2}, flags={x3:x}) at {time.time()-t0:.1f}s', flush=True)
        if x0==0:
            sz=(x1+0xfff)&~0xfff
            addr=bump[0]; bump[0]+=sz
            if bump[0] > BUMP_START+0x2000000:
                print('bump overflow'); uc.emu_stop(); return
            ret(uc, addr)
        elif x0==B:
            # MAP_FIXED: zero the region (already mapped)
            # avoid giant alloc: write zeros in chunks
            chunk=0x100000
            for o in range(0, x1, chunk):
                uc.mem_write(x0+o, b'\0'*min(chunk, x1-o))
            ret(uc, x0)
        else:
            ret(uc, x0)
        return
    if address in (B+0x14a1a0, B+0x14a180): # mprotect/munmap
        print(f'sys {address-B:x} called at {time.time()-t0:.1f}s', flush=True)
        ret(uc, 0); return
    if address==B+0x14a224:  # cache flush
        ret(uc); return
    if address==B+0x14a2a8:
        print('skip anti-debug proc scan', flush=True)
        ret(uc); return
    if address == B+0x14a3ac:
        print('enter reloc/init', time.time()-t0, flush=True)

uc.hook_add(UC_HOOK_CODE, hook_code)
def hook_intr(uc, intno, user_data):
    x8=uc.reg_read(UC_ARM64_REG_X8)
    print(f'INT {intno} syscall {x8} pc={uc.reg_read(UC_ARM64_REG_PC)-B:x}', flush=True)
    # handle write/read/openat/close/mmap/mprotect/munmap/exit
    if x8==64: # write
        fd=uc.reg_read(UC_ARM64_REG_X0); buf=uc.reg_read(UC_ARM64_REG_X1); n=uc.reg_read(UC_ARM64_REG_X2)
        try: s=bytes(uc.mem_read(buf, n)).decode('utf-8','replace')
        except Exception as e: s=str(e)
        print('WRITE',fd,repr(s[:300]), flush=True); ret(uc,n); return
    if x8==94: # exit_group
        print('exit_group', uc.reg_read(UC_ARM64_REG_X0)); uc.emu_stop(); return
    if x8==222:
        # mmap from wrapper
        x0=uc.reg_read(UC_ARM64_REG_X0); x1=uc.reg_read(UC_ARM64_REG_X1)
        print('svc mmap',hex(x0),hex(x1)); ret(uc, x0 if x0 else bump[0]); return
    print('unhandled syscall', x8, flush=True)
    uc.emu_stop()
uc.hook_add(UC_HOOK_INTR, hook_intr)

uc.reg_write(UC_ARM64_REG_SP, STACK+STACK_SIZE-0x1000)
uc.reg_write(UC_ARM64_REG_LR, SENTINEL)
uc.reg_write(UC_ARM64_REG_X0, B+0x14a098)
uc.reg_write(UC_ARM64_REG_PC, B+0x14a098)
try:
    uc.emu_start(B+0x14a098, 0, timeout=300*1000000, count=0)
except UcError as e:
    print('UC ERR', e, 'pc', hex(uc.reg_read(UC_ARM64_REG_PC)), 'lr', hex(uc.reg_read(UC_ARM64_REG_LR)))
    print('pc rel', hex(uc.reg_read(UC_ARM64_REG_PC)-B))
print('emu done', time.time()-t0)
img=bytes(uc.mem_read(B, IMG_SIZE))
open('libSecShell.unpacked.bin','wb').write(img)
print('dumped', len(img), 'first bytes', img[:16].hex(), 'strings?', img.find(b'JNI_OnLoad'))
