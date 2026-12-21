package com.umeng.logsdk;

import android.text.TextUtils;
import com.efs.sdk.base.core.cache.CacheManager;
import com.efs.sdk.base.core.cache.IFileFilter;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.umeng.logsdk.internal.a;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class UploadFileFilterCodeLog implements IFileFilter {
    public ULogConfigManager a;
    public a b;
    public String c;
    public String e;
    public long g;
    public long h;
    public int d = -1;
    public int f = -1;

    public boolean filter(File file) {
        StringBuilder sb;
        String string;
        StringBuilder sb2;
        List<a> taskList;
        if (this.b == null) {
            ULogConfigManager uLogConfigManager = ULogManager.getULogConfigManager();
            this.a = uLogConfigManager;
            if (uLogConfigManager != null && (taskList = uLogConfigManager.getTaskList()) != null && !taskList.isEmpty()) {
                for (int i = 0; i < taskList.size(); i++) {
                    a aVar = taskList.get(i);
                    this.b = aVar;
                    if (aVar != null) {
                        int i2 = aVar.b;
                        this.d = i2;
                        if (i2 == 0) {
                            this.c = aVar.a;
                            this.e = aVar.d;
                            this.f = aVar.c;
                            this.g = aVar.e;
                            this.h = aVar.f;
                            break;
                        }
                        Log.i("UploadFileFilterCodeLog", "reset task.");
                        this.b = null;
                        this.c = null;
                        this.d = -1;
                        this.e = null;
                        this.f = -1;
                        this.g = 0L;
                        this.h = 0L;
                    }
                }
            }
        }
        if (this.b != null && this.d == 0) {
            Log.i("UploadFileFilterCodeLog", "" + this.c + ", " + this.e + ", " + this.f + ", " + this.g + ", " + this.h);
            String name = file.getName();
            LogDto logDtoCreateLogDtoByName = (TextUtils.isEmpty(name) || !name.startsWith("codelogperf")) ? FileUtil.createLogDtoByName(name) : FileUtil.createCodeLogDtoByName(name);
            if (logDtoCreateLogDtoByName == null) {
                CacheManager.getInstance().onChangeDtoError(file);
                return true;
            }
            long beginTime = logDtoCreateLogDtoByName.getBeginTime();
            logDtoCreateLogDtoByName.getEndTime();
            String did = logDtoCreateLogDtoByName.getDid();
            String uid = logDtoCreateLogDtoByName.getUid();
            if (beginTime >= this.g && beginTime <= this.h) {
                Log.i("UploadFileFilterCodeLog", "task target type is " + this.f);
                int i3 = this.f;
                if (i3 == 1) {
                    if (TextUtils.isEmpty(this.e) || TextUtils.isEmpty(did) || !this.e.equals(did)) {
                        string = "taskTarget is " + this.e + ", did is " + did;
                        Log.i("UploadFileFilterCodeLog", string);
                    } else {
                        sb2 = new StringBuilder("task is ");
                    }
                } else if (i3 == 0) {
                    if (TextUtils.isEmpty(this.e) || TextUtils.isEmpty(uid) || !this.e.equals(uid)) {
                        sb = new StringBuilder("taskTarget is ");
                        sb.append(this.e);
                        sb.append(", uid is ");
                        sb.append(uid);
                    } else {
                        sb2 = new StringBuilder("task is ");
                    }
                }
                sb2.append(this.c);
                sb2.append(", target is ");
                sb2.append(this.e);
                sb2.append(", file time is ");
                sb2.append(beginTime);
                Log.i("UploadFileFilterCodeLog", sb2.toString());
                return false;
            }
            sb = new StringBuilder("time is ");
            sb.append(beginTime >= this.g);
            sb.append(", is ");
            sb.append(beginTime <= this.h);
            string = sb.toString();
            Log.i("UploadFileFilterCodeLog", string);
        }
        return true;
    }

    public void finish(boolean z, boolean z2) {
    }

    public boolean hasTask() {
        List<a> taskList;
        ULogConfigManager uLogConfigManager = ULogManager.getULogConfigManager();
        if (uLogConfigManager != null && (taskList = uLogConfigManager.getTaskList()) != null && !taskList.isEmpty()) {
            for (int i = 0; i < taskList.size(); i++) {
                a aVar = taskList.get(i);
                if (aVar != null && aVar.b == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public void finish() {
        ULogConfigManager uLogConfigManager;
        Log.i("UploadFileFilterCodeLog", "clear task.");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.i("UploadFileFilterCodeLog", "taskEndTime is " + this.h + ", current time is " + jCurrentTimeMillis);
        if (this.h > jCurrentTimeMillis) {
            Log.i("UploadFileFilterCodeLog", "future task. not remove.");
            uLogConfigManager = this.a;
            if (uLogConfigManager != null) {
                uLogConfigManager.removeTask(this.b);
            }
        } else {
            ULogConfigManager uLogConfigManager2 = this.a;
            if (uLogConfigManager2 != null) {
                uLogConfigManager2.reMoveTaskFroSP(this.c);
                uLogConfigManager = this.a;
                uLogConfigManager.removeTask(this.b);
            }
        }
        Log.i("UploadFileFilterCodeLog", "reset task.");
        this.b = null;
        this.c = null;
        this.d = -1;
        this.e = null;
        this.f = -1;
        this.g = 0L;
        this.h = 0L;
    }
}
