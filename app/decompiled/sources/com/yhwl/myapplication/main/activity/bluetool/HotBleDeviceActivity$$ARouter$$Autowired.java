package com.yhwl.myapplication.main.activity.bluetool;

import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.launcher.ARouter;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class HotBleDeviceActivity$$ARouter$$Autowired implements ISyringe {
    private SerializationService serializationService;

    /* JADX WARN: Type inference failed for: r4v1, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.HotBleDeviceActivity] */
    public void inject(Object obj) {
        this.serializationService = (SerializationService) ARouter.getInstance().navigation(SerializationService.class);
        ?? r4 = (HotBleDeviceActivity) obj;
        r4.f435bu = r4.getIntent().getExtras() == null ? r4.f435bu : r4.getIntent().getExtras().getString("data_json", r4.f435bu);
    }
}
