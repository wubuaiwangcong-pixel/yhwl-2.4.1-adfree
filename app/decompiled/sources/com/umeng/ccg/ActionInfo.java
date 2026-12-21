package com.umeng.ccg;

import android.content.Context;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public interface ActionInfo {
    String getModule(Context context);

    String[] getSupportAction(Context context);

    boolean getSwitchState(Context context, String str);

    void onCommand(Context context, String str, Object obj);
}
