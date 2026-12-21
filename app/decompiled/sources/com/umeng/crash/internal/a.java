package com.umeng.crash.internal;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class a {
    public static volatile ScheduledThreadPoolExecutor a;
    public static final ThreadFactoryC0030a b = new ThreadFactoryC0030a();

    /* JADX INFO: renamed from: com.umeng.crash.internal.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0030a implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "UCrash #" + this.a.addAndGet(1));
        }
    }

    public static ScheduledThreadPoolExecutor a() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new ScheduledThreadPoolExecutor(2, b);
                        a.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }
}
