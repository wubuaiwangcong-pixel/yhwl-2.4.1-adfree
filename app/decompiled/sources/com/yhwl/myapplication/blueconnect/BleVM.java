package com.yhwl.myapplication.blueconnect;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class BleVM extends n0.g {
    private final MutableLiveData<BleCreateXfOrderBean> BleCreateXfOrderData;
    private final MutableLiveData<BleRandomRsnBean> BleRandomRsnData;
    private final MutableLiveData<x0.d> BleUpdateData;

    public BleVM(@NonNull Application application) {
        super(application);
        this.BleCreateXfOrderData = new MutableLiveData<>();
        this.BleRandomRsnData = new MutableLiveData<>();
        this.BleUpdateData = new MutableLiveData<>();
    }

    public void e(String str, String str2, String str3, Integer num, String str4, Integer num2) {
        z0.e.f(str, str2, str4, str3, num, num2, new y0.b() { // from class: com.yhwl.myapplication.blueconnect.BleVM.1
            @Override // y0.b
            public void a(String str5) {
                BleVM.this.a().setValue(new n0.e(500, str5));
            }

            @Override // y0.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(String str5, x0.d dVar, BleCreateXfOrderBean bleCreateXfOrderBean) {
                BleVM.this.BleCreateXfOrderData.setValue(bleCreateXfOrderBean);
            }
        });
    }

    public MutableLiveData f() {
        return this.BleCreateXfOrderData;
    }

    public MutableLiveData g() {
        return this.BleRandomRsnData;
    }

    public MutableLiveData h() {
        return this.BleUpdateData;
    }

    public void i(String str, String str2, String str3, String str4, Integer num, String str5) {
        z0.e.k(str, str2, str4, str3, num, str5, new y0.b() { // from class: com.yhwl.myapplication.blueconnect.BleVM.2
            @Override // y0.b
            public void a(String str6) {
                BleVM.this.a().setValue(new n0.e(500, str6));
            }

            @Override // y0.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(String str6, x0.d dVar, BleRandomRsnBean bleRandomRsnBean) {
                BleVM.this.BleRandomRsnData.setValue(bleRandomRsnBean);
            }
        });
    }

    public void j(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        z0.e.r(str, str2, str3, str4, str5, str6, str7, new y0.b() { // from class: com.yhwl.myapplication.blueconnect.BleVM.3
            @Override // y0.b
            public void a(String str8) {
                BleVM.this.a().setValue(new n0.e(500, str8));
            }

            @Override // y0.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(String str8, x0.d dVar, x0.d dVar2) {
                BleVM.this.BleUpdateData.setValue(dVar2);
            }
        });
    }
}
