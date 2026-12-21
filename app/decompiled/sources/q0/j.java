package q0;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class j {
    public static volatile j f;
    public Toast a = null;
    public Context b = null;
    public String c = "操作成功";
    public String d = "数据加载失败";
    public View e = null;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum b {
        SUCCESS,
        ERROR,
        WARNING,
        INFO
    }

    public static j c() {
        if (f == null) {
            synchronized (j.class) {
                try {
                    if (f == null) {
                        f = new j();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }

    public final View a(String str, b bVar) {
        int color;
        LinearLayout linearLayout = new LinearLayout(this.b);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        int iB = b(16.0f);
        int iB2 = b(12.0f);
        linearLayout.setPadding(iB, b(12.0f), iB, b(12.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(b(16.0f));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setElevation(b(8.0f));
        linearLayout.setClipToOutline(true);
        ImageView imageView = new ImageView(this.b);
        int iB3 = b(24.0f);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(iB3, iB3));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        int i = a.a[bVar.ordinal()];
        if (i == 1) {
            imageView.setImageResource(R.drawable.checkbox_on_background);
            imageView.setColorFilter(Color.parseColor("#4CAF50"));
            color = Color.parseColor("#2E7D32");
        } else if (i == 2) {
            imageView.setImageResource(R.drawable.stat_notify_error);
            imageView.setColorFilter(Color.parseColor("#F44336"));
            color = Color.parseColor("#C62828");
        } else if (i != 3) {
            imageView.setImageResource(R.drawable.ic_dialog_info);
            imageView.setColorFilter(Color.parseColor("#2196F3"));
            color = Color.parseColor("#1565C0");
        } else {
            imageView.setImageResource(R.drawable.ic_dialog_alert);
            imageView.setColorFilter(Color.parseColor("#FF9800"));
            color = Color.parseColor("#EF6C00");
        }
        TextView textView = new TextView(this.b);
        textView.setText(str);
        textView.setTextColor(color);
        textView.setTextSize(14.0f);
        textView.setMaxLines(4);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(null, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = iB2;
        textView.setLayoutParams(layoutParams);
        linearLayout.addView(imageView);
        linearLayout.addView(textView);
        return linearLayout;
    }

    public final int b(float f2) {
        Context context = this.b;
        return context == null ? (int) f2 : (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void d(Context context, String str, String str2) {
        this.b = context.getApplicationContext();
        if (str != null && !str.isEmpty()) {
            this.c = str;
        }
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        this.d = str2;
    }

    public void e(int i) {
        Context context = this.b;
        if (context == null) {
            return;
        }
        try {
            g(context.getString(i), b.INFO);
        } catch (Exception unused) {
            g("Resource ID not found", b.ERROR);
        }
    }

    public void f(String str) {
        if (this.b == null) {
            return;
        }
        g(str, b.INFO);
    }

    public final void g(String str, b bVar) {
        if (str == null) {
            str = "";
        }
        Toast toast = this.a;
        if (toast != null) {
            toast.cancel();
        }
        View viewA = a(str, bVar);
        Toast toast2 = new Toast(this.b);
        this.a = toast2;
        toast2.setDuration(0);
        this.a.setView(viewA);
        this.a.setGravity(81, 0, 150);
        this.a.show();
    }
}
