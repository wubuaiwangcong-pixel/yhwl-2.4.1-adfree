package com.yhwl.myapplication.main.activity.bluetool;

import android.bluetooth.BluetoothAdapter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import b0.f;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseDeviceActivity;
import com.yhwl.scan.PermissionTipFloatDialog;
import q0.h;
import q0.j;
import r0.e;
import x0.ae;
import x0.d;
import y0.b;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class BleBaseActivity extends BaseDeviceActivity {

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public static final Integer f343ao = 114514;
    public PermissionTipFloatDialog L;
    public AppCompatButton ak;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public Runnable f346an;
    public boolean aj = false;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public boolean f344al = false;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public Handler f345am = new Handler(Looper.getMainLooper());

    public class a implements b {
        public a() {
        }

        @Override // y0.b
        public void a(String str) {
            h.a().c("refreshUserInfoAfterCollect: getUserInfo 失败 " + str);
            e.e();
        }

        @Override // y0.b
        public void b(String str, d dVar, ae aeVar) {
            e.e();
            if (aeVar == null) {
                h.a().c("refreshUserInfoAfterCollect: 返回 bean 为 null");
                return;
            }
            h.a().c("refreshUserInfoAfterCollect: 获取余额 accMr=" + aeVar.d());
            App.get().setUserinfoBean(aeVar);
            LiveEventBus.get("balance_change", Boolean.TYPE).post(Boolean.TRUE);
        }
    }

    public static /* synthetic */ void q(BleBaseActivity bleBaseActivity, Runnable runnable) {
        bleBaseActivity.f346an = null;
        runnable.run();
    }

    public static /* synthetic */ void v(BleBaseActivity bleBaseActivity, f fVar) {
        bleBaseActivity.getClass();
        h.a().c("refreshUserInfoAfterCollect: 开始调用 getUserInfo");
        fVar.ai(bleBaseActivity.new a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ag() {
        if (ak()) {
            aj();
            return;
        }
        j.c().f("该功能需要开启蓝牙");
        e.e();
        finish();
    }

    public abstract void ah();

    public void ai() {
        Runnable runnable;
        Handler handler = this.f345am;
        if (handler == null || (runnable = this.f346an) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.f346an = null;
    }

    public void aj() {
        if (al()) {
            ah();
        } else {
            an();
        }
    }

    public boolean ak() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        return defaultAdapter != null && defaultAdapter.isEnabled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean al() {
        if (Build.VERSION.SDK_INT >= 31) {
            return ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_CONNECT") == 0 && ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") == 0;
        }
        return ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void an() {
        PermissionTipFloatDialog permissionTipFloatDialogNewInstance = PermissionTipFloatDialog.newInstance("为了获取附近蓝牙设备信息，需要允许本APP使用位置权限以及本APP访问附近的设备，否则将无法使用附近设备服务！");
        this.L = permissionTipFloatDialogNewInstance;
        permissionTipFloatDialogNewInstance.show(getSupportFragmentManager(), "PermissionTipFloat");
        if (Build.VERSION.SDK_INT >= 31) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.ACCESS_FINE_LOCATION"}, f343ao.intValue());
        } else {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, f343ao.intValue());
        }
    }

    public void ao(final Runnable runnable) {
        ai();
        Runnable runnable2 = new Runnable() { // from class: bv.a
            @Override // java.lang.Runnable
            public final void run() {
                BleBaseActivity.q(this.b, runnable);
            }
        };
        this.f346an = runnable2;
        this.f345am.postDelayed(runnable2, 10000L);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void onDestroy() {
        super.onDestroy();
        ai();
    }

    public void onPause() {
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == f343ao.intValue()) {
            PermissionTipFloatDialog permissionTipFloatDialog = this.L;
            if (permissionTipFloatDialog != null && permissionTipFloatDialog.isVisible()) {
                this.L.dismiss();
                this.L = null;
            }
            for (int i2 : iArr) {
                if (i2 != 0) {
                    j.c().f("需要开启蓝牙和定位并授予权限才能使用蓝牙设备");
                    return;
                }
            }
            ah();
        }
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
    }

    public void w() {
        final f fVarJ = j(f.class);
        h.a().c("refreshUserInfoAfterCollect: 即将刷新用户信息");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: as.b
            @Override // java.lang.Runnable
            public final void run() {
                BleBaseActivity.v(this.b, fVarJ);
            }
        }, 1000L);
    }
}
