package u0;

import android.content.Context;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class s {
    public static int a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int b(Context context) {
        return context.getApplicationContext().getResources().getDisplayMetrics().widthPixels;
    }
}
