package com.umeng.logsdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.observer.IConfigCallback;
import com.umeng.logsdk.internal.b;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ULogConfigManager {
    public final Context a;
    public final Vector<com.umeng.logsdk.internal.a> b = new Vector<>();

    public class a implements IConfigCallback {
        public a() {
        }

        public final void onChange(Map<String, Object> map) {
            SharedPreferences.Editor editorEdit;
            String string;
            String strB;
            StringBuilder sb;
            if (map != null) {
                try {
                    Log.i("ULogConfigManager", "[log register] call back config.");
                    SharedPreferences sharedPreferences = ULogConfigManager.this.a.getSharedPreferences("efs_ulog", 0);
                    if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
                        return;
                    }
                    Object obj = map.get("apm_codelog_did");
                    String str = "";
                    if (obj != null) {
                        string = obj.toString();
                        editorEdit.putString("apm_codelog_did", string);
                        Log.i("ULogConfigManager", "[log register] save did is " + string);
                    } else {
                        string = "";
                    }
                    Object obj2 = map.get("apm_codelog_uid");
                    if (obj2 != null) {
                        String string2 = obj2.toString();
                        Log.i("ULogConfigManager", "[log register] save uid before base64 is " + string2);
                        strB = b.b(string2.getBytes());
                        editorEdit.putString("apm_codelog_uid", strB);
                        Log.i("ULogConfigManager", "[log register] save uid after base64 is ".concat(strB));
                    } else {
                        strB = "";
                    }
                    Object obj3 = map.get("apm_codelog_task");
                    if (obj3 != null && strB.equals(ULogManager.getUserID()) && string.equals(ULogManager.getDeviceID())) {
                        String string3 = obj3.toString();
                        if (!TextUtils.isEmpty(string3)) {
                            JSONArray jSONArray = new JSONArray(string3);
                            for (int i = 0; i < jSONArray.length(); i++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i);
                                if (jSONObject != null) {
                                    String str2 = null;
                                    String strOptString = jSONObject.optString("task_id", null);
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        if (TextUtils.isEmpty(str)) {
                                            sb = new StringBuilder();
                                        } else {
                                            sb = new StringBuilder();
                                            sb.append(str);
                                            str = "_";
                                        }
                                        sb.append(str);
                                        sb.append(strOptString);
                                        String string4 = sb.toString();
                                        editorEdit.putString(strOptString, jSONObject.toString());
                                        Log.i("ULogConfigManager", "[log register] save task id is " + strOptString + ", task is " + jSONObject.toString());
                                        com.umeng.logsdk.internal.a aVar = new com.umeng.logsdk.internal.a();
                                        int iOptInt = jSONObject.optInt("task_type", -1);
                                        int iOptInt2 = jSONObject.optInt("target_type", -1);
                                        if (iOptInt == 0) {
                                            if (iOptInt2 == 0) {
                                                str2 = strB;
                                            } else if (iOptInt2 == 1) {
                                                str2 = string;
                                            }
                                            if (!TextUtils.isEmpty(str2)) {
                                                aVar.a = strOptString;
                                                aVar.b = iOptInt;
                                                aVar.c = iOptInt2;
                                                aVar.d = str2;
                                                aVar.e = jSONObject.optLong("task_btime", 0L);
                                                aVar.f = jSONObject.optLong("task_etime", 0L);
                                                Log.i("ULogConfigManager", "[log register] add mem task id is " + strOptString);
                                                ULogConfigManager.this.b.add(aVar);
                                            }
                                        }
                                        str = string4;
                                    }
                                }
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(str)) {
                        editorEdit.putString("apm_codelog_task_id_set", str);
                        Log.i("ULogConfigManager", "[log register] save task id set is " + str);
                    }
                    editorEdit.commit();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    public ULogConfigManager(Context context, EfsReporter efsReporter) {
        this.a = context.getApplicationContext();
        if (efsReporter != null) {
            Log.i("ULogConfigManager", "[log register] begin.");
            efsReporter.getAllSdkConfig(new String[]{"apm_codelog_did", "apm_codelog_uid", "apm_codelog_task"}, new a());
        }
    }

    public List<com.umeng.logsdk.internal.a> getTaskList() {
        return this.b;
    }

    public void reMoveTaskFroSP(String str) {
        String[] strArrSplit;
        StringBuilder sb;
        try {
            Log.i("ULogConfigManager", "[log remove] remove sp. delete task id is " + str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            SharedPreferences sharedPreferences = this.a.getSharedPreferences("efs_ulog", 0);
            if (sharedPreferences == null || sharedPreferences.edit() == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            String string = sharedPreferences.getString("apm_codelog_did", "");
            String string2 = sharedPreferences.getString("apm_codelog_uid", "");
            String string3 = sharedPreferences.getString("apm_codelog_task_id_set", "");
            if (!string2.equals(ULogManager.getUserID()) || !string.equals(ULogManager.getDeviceID()) || TextUtils.isEmpty(string3) || (strArrSplit = string3.split("_")) == null) {
                return;
            }
            for (int i = 0; i < strArrSplit.length; i++) {
                String str2 = strArrSplit[i];
                if (!TextUtils.isEmpty(str2) && str2.equals(str)) {
                    Log.i("ULogConfigManager", "[log remove] taskId is " + str2);
                    if (string3.equals(str2)) {
                        string3 = "";
                    } else {
                        if (i == strArrSplit.length - 1) {
                            sb = new StringBuilder();
                            sb.append("_");
                            sb.append(str2);
                        } else {
                            sb = new StringBuilder();
                            sb.append(str2);
                            sb.append("_");
                        }
                        string3 = string3.replaceFirst(sb.toString(), "");
                    }
                    Log.i("ULogConfigManager", "[log remove] put id set is " + string3);
                    editorEdit.putString("apm_codelog_task_id_set", string3);
                    editorEdit.remove(str2);
                    editorEdit.commit();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void removeTask(com.umeng.logsdk.internal.a aVar) {
        Vector<com.umeng.logsdk.internal.a> vector = this.b;
        if (vector == null || !vector.contains(aVar)) {
            return;
        }
        Log.i("ULogConfigManager", "[log remove] remove mem. task id is " + aVar.a);
        this.b.remove(aVar);
    }
}
