package com.umeng.crash.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.LinkedList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class c implements Application.ActivityLifecycleCallbacks {
    public static final c f = new c();
    public boolean b;
    public int d;
    public boolean e;
    public String c = "";
    public final LinkedList<Activity> a = new LinkedList<>();

    public final void a(Application application) {
        application.registerActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.a.addFirst(activity);
        if (this.a.size() > 10) {
            this.a.removeLast();
        }
        this.c = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.a.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.c = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.c = activity.getComponentName().flattenToShortString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int i = this.d + 1;
        this.d = i;
        if (i == 1 && !this.e) {
            this.b = true;
        }
        this.c = activity.getComponentName().flattenToShortString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        this.e = zIsChangingConfigurations;
        int i = this.d - 1;
        this.d = i;
        if (i == 0 && !zIsChangingConfigurations) {
            this.b = false;
        }
        this.c = "";
    }
}
