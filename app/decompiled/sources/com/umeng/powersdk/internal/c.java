package com.umeng.powersdk.internal;

import android.content.SharedPreferences;
import com.efs.sdk.base.observer.IConfigCallback;
import com.umeng.powersdk.PowerConfigManager;
import java.util.Map;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class c implements IConfigCallback {
    public final /* synthetic */ PowerConfigManager a;

    public c(PowerConfigManager powerConfigManager) {
        this.a = powerConfigManager;
    }

    public final void onChange(Map<String, Object> map) {
        SharedPreferences.Editor editorEdit;
        try {
            SharedPreferences sharedPreferences = this.a.a.getSharedPreferences("efs_power", 0);
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || map == null) {
                return;
            }
            Object obj = map.get("apm_powerperf_sampling_rate");
            if (obj != null) {
                editorEdit.putInt("apm_powerperf_sampling_rate", Integer.parseInt(obj.toString()));
            }
            Object obj2 = map.get("apm_powerperf_collect_interval");
            if (obj2 != null) {
                editorEdit.putInt("apm_powerperf_collect_interval", Integer.parseInt(obj2.toString()));
            }
            Object obj3 = map.get("apm_powerperf_collect_max_period_sec");
            if (obj3 != null) {
                editorEdit.putInt("apm_powerperf_collect_max_period_sec", Integer.parseInt(obj3.toString()));
            }
            editorEdit.apply();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
