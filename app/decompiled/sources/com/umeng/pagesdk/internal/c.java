package com.umeng.pagesdk.internal;

import android.content.SharedPreferences;
import com.efs.sdk.base.observer.IConfigCallback;
import com.umeng.pagesdk.PageConfigManger;
import java.util.Map;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class c implements IConfigCallback {
    public final /* synthetic */ PageConfigManger a;

    public c(PageConfigManger pageConfigManger) {
        this.a = pageConfigManger;
    }

    public final void onChange(Map<String, Object> map) {
        SharedPreferences.Editor editorEdit;
        try {
            SharedPreferences sharedPreferences = this.a.a.getSharedPreferences("efs_page", 0);
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || map == null) {
                return;
            }
            Object obj = map.get("apm_pageperf_sampling_rate");
            if (obj != null) {
                editorEdit.putInt("apm_pageperf_sampling_rate", Integer.parseInt(obj.toString()));
            }
            Object obj2 = map.get(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL);
            if (obj2 != null) {
                editorEdit.putFloat(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL, Float.parseFloat(obj2.toString()) * 1000.0f);
            }
            Object obj3 = map.get(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL_TOGETHER);
            if (obj3 != null) {
                editorEdit.putInt(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL_TOGETHER, Integer.parseInt(obj3.toString()));
            }
            Object obj4 = map.get(PageConfigManger.APM_FPSPERF_COLLECT_MAX_PERIOD_SEC);
            if (obj4 != null) {
                editorEdit.putLong(PageConfigManger.APM_FPSPERF_COLLECT_MAX_PERIOD_SEC, Long.parseLong(obj4.toString()) * 1000);
            }
            editorEdit.commit();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
