#!/usr/bin/env python3
"""一合物联 2.4.1 直装版补丁记录。

在 apktool 解码后的工程目录 project/ 上执行。工程应由原始 APK 的资源 + 6 个
脱壳真实 DEX 构建，并把原始壳 smali 放入 smali_classes7/（去除 com/SecShell）。
本脚本只记录补丁点，不包含 apktool 解码和签名流程。
"""
import os
import re
import shutil
import pathlib

root = pathlib.Path('project')

# 0) 删除壳类（真实代码需要的 androidx/firebase 类仍保留在 smali_classes7）
shell_dir = root / 'smali_classes7/com/SecShell'
if shell_dir.exists():
    shutil.rmtree(shell_dir)

# 1) 清单：真实 Application、去掉壳 appComponentFactory 与壳 ContentProvider
p = root / 'AndroidManifest.xml'
s = p.read_text(encoding='utf-8')
s = s.replace('android:appComponentFactory="com.SecShell.SecShell.AP" ', '')
s = s.replace('android:name="com.SecShell.SecShell.AW"',
              'android:name="com.yhwl.myapplication.zcom.App"')
provider = '        <provider android:authorities="com.yhwl.myapplication.CP" android:exported="false" android:initOrder="2147483647" android:name="com.SecShell.SecShell.CP"/>\n'
if provider in s:
    s = s.replace(provider, '')
p.write_text(s, encoding='utf-8')

# 2) aapt2 不接受以 $ 开头的资源文件名：去掉 $，同步更新 XML 引用和 public.xml
for dp, dn, fn in os.walk(root / 'res'):
    for n in fn:
        if n.startswith('$'):
            old = os.path.join(dp, n)
            new = os.path.join(dp, n[1:])
            os.rename(old, new)
for dp, dn, fn in os.walk(root / 'res'):
    for n in fn:
        if n.endswith('.xml'):
            fp = os.path.join(dp, n)
            t = open(fp, encoding='utf-8').read()
            t2 = t.replace('@drawable/$', '@drawable/')
            t2 = re.sub(r'name="\$([^"]+)"', r'name="\1"', t2)
            if t2 != t:
                open(fp, 'w', encoding='utf-8').write(t2)

# 3) 布局隐藏
def patch_attr(path, old, new, count=1):
    f = root / 'res/layout' / path
    s = f.read_text(encoding='utf-8')
    assert s.count(old) == count, (path, old, s.count(old))
    f.write_text(s.replace(old, new, count), encoding='utf-8')

patch_attr('fragment_main_home.xml',
           '<LinearLayout android:gravity="center_horizontal" android:layout_gravity="center_horizontal" android:orientation="vertical" android:background="@drawable/gradient_home_money"',
           '<LinearLayout android:visibility="gone" android:gravity="center_horizontal" android:layout_gravity="center_horizontal" android:orientation="vertical" android:background="@drawable/gradient_home_money"')
patch_attr('fragment_main_home.xml', 'android:id="@id/mainTabLayout"',
           'android:visibility="gone" android:id="@id/mainTabLayout"')
patch_attr('fragment_main_home.xml', 'android:id="@id/mainViewPager"',
           'android:visibility="gone" android:id="@id/mainViewPager"')
patch_attr('activity_main_main.xml', 'android:id="@id/taskRelativeLayout"',
           'android:visibility="gone" android:id="@id/taskRelativeLayout"')
patch_attr('activity_main_main.xml', 'android:id="@id/exchangeRelativeLayout"',
           'android:visibility="gone" android:id="@id/exchangeRelativeLayout"')
patch_attr('fragment_main_mine.xml',
           '<RelativeLayout android:background="@drawable/rounded_corners_mine_withdraw"',
           '<RelativeLayout android:visibility="gone" android:background="@drawable/rounded_corners_mine_withdraw"')
patch_attr('fragment_main_mine.xml', 'android:id="@id/ll_mytask"',
           'android:visibility="gone" android:id="@id/ll_mytask"')
patch_attr('fragment_main_mine.xml', 'android:id="@id/ll_orderlist"',
           'android:visibility="gone" android:id="@id/ll_orderlist"')
patch_attr('fragment_main_exchange.xml',
           '<androidx.core.widget.NestedScrollView android:scrollbars="none"',
           '<androidx.core.widget.NestedScrollView android:visibility="gone" android:scrollbars="none"')
patch_attr('fragment_main_task.xml',
           '<androidx.core.widget.NestedScrollView android:id="@id/rootLayout"',
           '<androidx.core.widget.NestedScrollView android:visibility="gone" android:id="@id/rootLayout"')
patch_attr('include_goods_bottom.xml', '<RelativeLayout android:background="#f0f0f0"',
           '<RelativeLayout android:visibility="gone" android:background="#f0f0f0"')

# 4) smali：广告入口直接 return；开屏直接跳主界面；自建广告列表为空
def add_early_return(relpath, method_name):
    f = root / relpath
    s = f.read_text(encoding='utf-8')
    lines = s.splitlines(keepends=True)
    out, inside, patched = [], False, 0
    for line in lines:
        out.append(line)
        if (line.startswith('.method ')
                and re.search(r'\b' + re.escape(method_name) + r'\(', line)
                and line.rstrip().endswith('V')):
            inside = True
            continue
        if inside and line.strip().startswith('.locals '):
            out.append('    return-void\n')
            inside = False
            patched += 1
    f.write_text(''.join(out), encoding='utf-8')
    assert patched >= 1, (relpath, method_name)

for name in ['k', 'ar', 'as', 'at', 'aq', 'aw', 'ap', 'au', 'av', 'ay']:
    add_early_return('smali/r0/g.smali', name)
add_early_return('smali/a0/ab.smali', 'V')

# App.getArrayAdvList() -> new ArrayList()
p = root / 'smali/com/yhwl/myapplication/zcom/App.smali'
s = p.read_text(encoding='utf-8')
old = '    iget-object v0, p0, Lcom/yhwl/myapplication/zcom/App;->arrayAdvList:Ljava/util/ArrayList;\n\n    return-object v0'
new = '    new-instance v0, Ljava/util/ArrayList;\n\n    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V\n\n    return-object v0'
assert s.count(old) == 1
p.write_text(s.replace(old, new), encoding='utf-8')

# SplashActivity.p(...) -> aj(); SplashActivity.ai() -> aj()
p = root / 'smali/com/yhwl/myapplication/main/activity/SplashActivity.smali'
s = p.read_text(encoding='utf-8')
start = s.index('.method public static synthetic p(Lcom/yhwl/myapplication/main/activity/SplashActivity;Ljava/util/ArrayList;)V')
end = s.index('.end method', start) + len('.end method')
block = s[start:end]
m = re.search(r'(\.locals \d+\n)', block)
assert m
newblock = (block[:m.end()] + '\n    invoke-virtual {p0}, '
            'Lcom/yhwl/myapplication/main/activity/SplashActivity;->aj()V\n\n'
            '    return-void\n.end method')
s = s[:start] + newblock + s[end:]

start = s.index('.method public final ai()V')
end = s.index('.end method', start) + len('.end method')
block = s[start:end]
m = re.search(r'(\.locals \d+\n)', block)
assert m
newblock = (block[:m.end()] + '\n    invoke-virtual {p0}, '
            'Lcom/yhwl/myapplication/main/activity/SplashActivity;->aj()V\n\n'
            '    return-void\n.end method')
s = s[:start] + newblock + s[end:]
p.write_text(s, encoding='utf-8')

print('direct patches applied')
