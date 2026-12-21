package com.yhwl.myapplication.main.activity.bluetool;

import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.launcher.ARouter;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class HairdryerBleDeviceDirectActivity$$ARouter$$Autowired implements ISyringe {
    private SerializationService serializationService;

    /* JADX WARN: Type inference failed for: r4v1, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.HairdryerBleDeviceDirectActivity] */
    public void inject(Object obj) {
        this.serializationService = (SerializationService) ARouter.getInstance().navigation(SerializationService.class);
        ?? r4 = (HairdryerBleDeviceDirectActivity) obj;
        r4.f377bz = r4.getIntent().getExtras() == null ? r4.f377bz : r4.getIntent().getExtras().getString("data_json", r4.f377bz);
    }
}
