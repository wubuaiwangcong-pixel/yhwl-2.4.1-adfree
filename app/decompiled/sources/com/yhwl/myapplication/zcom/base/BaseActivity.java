package com.yhwl.myapplication.zcom.base;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.yhwl.myapplication.blueconnect.BleDeviceInfo;
import com.yhwl.myapplication.blueconnect.BleRecoderData;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import r0.e;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class BaseActivity extends AppCompatActivity {
    public Button aa;
    public boolean z = false;

    public class a extends s0.a {
        public a(long j, long j2) {
            super(j, j2);
        }

        @Override // s0.a, android.os.CountDownTimer
        public void onFinish() {
            super.onFinish();
            BaseActivity.this.z = false;
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseActivity.this.finish();
        }
    }

    public static /* synthetic */ void h(BaseActivity baseActivity, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        baseActivity.getClass();
        int height = App.get().getHeight() / 3;
        if (i8 != 0 && i4 != 0 && i8 - i4 > height) {
            baseActivity.z = true;
        } else {
            if (i8 == 0 || i4 == 0 || i4 - i8 <= height) {
                return;
            }
            baseActivity.new a(200L, 100L).start();
        }
    }

    public static int i(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static byte[] k(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEvent(keyEvent);
        }
        t(true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Activity f() {
        return this;
    }

    public BleDeviceInfo g(String str) {
        return new BleDeviceInfo().e(str);
    }

    public abstract void initData();

    public abstract void initView();

    public ViewModel j(Class cls) {
        return ViewModelProviders.of(this).get(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void l() {
        this.z = false;
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(getWindow().peekDecorView().getWindowToken(), 0);
    }

    public abstract void m();

    public abstract void n();

    public boolean o() {
        return this.z;
    }

    public void onCreate(Bundle bundle) {
        getLifecycle().addObserver(new BaseLifecycle(this));
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        e.f(this);
        super.onDestroy();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getAction() != 1) {
            return super.onKeyDown(i, keyEvent);
        }
        t(true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r() {
        View viewFindViewById = findViewById(ao.e.L0);
        if (viewFindViewById != null) {
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop() + i(this), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        }
        Button button = (Button) findViewById(ao.e.f42bm);
        this.aa = button;
        if (button != null) {
            button.setOnClickListener(new b());
        }
    }

    public void s(int i) {
        findViewById(i).addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: n0.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                BaseActivity.h(this.a, view, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void t(boolean z) {
        if (!z || !this.z) {
            finish();
        } else {
            this.z = false;
            l();
        }
    }

    public Integer u(Integer num) {
        return num.intValue() % 10 != 0 ? Integer.valueOf(((num.intValue() / 10) + 1) * 10) : num;
    }

    public BleRecoderData h(String str) {
        return new BleRecoderData().c(str);
    }
}
