package q0;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import ao.e;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zsdk.bean.a;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import q0.f;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class f {
    public final Activity a;
    public final String b;
    public Dialog c;

    public class a implements y0.a {
        public a() {
        }

        public static /* synthetic */ boolean a(com.yhwl.myapplication.zsdk.bean.a aVar) {
            return aVar.b() != null && aVar.b().intValue() == 1;
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            try {
                ArrayList arrayListC = u0.g.c(dVar.b(), com.yhwl.myapplication.zsdk.bean.a.class);
                if (arrayListC != null && !arrayListC.isEmpty()) {
                    List list = (List) arrayListC.stream().filter(new Predicate() { // from class: az.d
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return f.a.a((a) obj);
                        }
                    }).collect(Collectors.toList());
                    if (list.isEmpty()) {
                        return;
                    }
                    f.this.h((com.yhwl.myapplication.zsdk.bean.a) list.get(0));
                }
            } catch (Exception e) {
                Log.e("ForceUpdateHelper", "checkUpdate parse error", e);
            }
        }

        @Override // y0.a
        public void a(String str) {
            Log.d("ForceUpdateHelper", "checkUpdate onFailure: " + str);
        }
    }

    public f(Activity activity, String str) {
        this.a = activity;
        this.b = str;
    }

    public static /* synthetic */ void a(f fVar, View view) {
        fVar.getClass();
        i.a().d("app_update_skip_until", String.valueOf(System.currentTimeMillis() + 345600000));
        Dialog dialog = fVar.c;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        fVar.c.dismiss();
    }

    public static int e(String str, String str2) {
        int i;
        int i2;
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
        for (int i3 = 0; i3 < iMax; i3++) {
            if (i3 < strArrSplit.length) {
                try {
                    i = Integer.parseInt(strArrSplit[i3]);
                } catch (NumberFormatException unused) {
                    i = 0;
                }
            } else {
                i = 0;
            }
            if (i3 < strArrSplit2.length) {
                try {
                    i2 = Integer.parseInt(strArrSplit2[i3]);
                } catch (NumberFormatException unused2) {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            if (i != i2) {
                return Integer.compare(i, i2);
            }
        }
        return 0;
    }

    public final Dialog d(com.yhwl.myapplication.zsdk.bean.a aVar, boolean z, final String str) {
        View viewInflate = LayoutInflater.from(this.a).inflate(ao.f.f106bw, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(e.R0);
        TextView textView2 = (TextView) viewInflate.findViewById(e.P0);
        TextView textView3 = (TextView) viewInflate.findViewById(e.O0);
        View viewFindViewById = viewInflate.findViewById(e.ag);
        TextView textView4 = (TextView) viewInflate.findViewById(e.Q0);
        textView.setText("发现新版本 V" + aVar.e());
        if (z) {
            textView2.setText("当前版本已不可用，请立即更新以继续使用。");
        } else {
            textView2.setText("优化体验，提升性能和稳定性，解决了大量用户反馈的问题！");
        }
        textView4.setOnClickListener(new View.OnClickListener() { // from class: q0.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.b.i(str);
            }
        });
        if (z) {
            textView3.setVisibility(8);
            viewFindViewById.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            viewFindViewById.setVisibility(0);
            textView3.setOnClickListener(new View.OnClickListener() { // from class: q0.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f.a(this.b, view);
                }
            });
        }
        Dialog dialog = new Dialog(this.a);
        dialog.requestWindowFeature(1);
        dialog.setContentView(viewInflate);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            dialog.getWindow().setGravity(17);
            dialog.getWindow().setLayout(App.get().dp2Px(280), -2);
        }
        dialog.setCancelable(!z);
        dialog.setCanceledOnTouchOutside(!z);
        return dialog;
    }

    public void f() {
        Dialog dialog = this.c;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.c.dismiss();
        this.c = null;
    }

    public void g() {
        w0.a.q().ai("/api/app/upgrade/all", "").r(new a());
    }

    public final void h(com.yhwl.myapplication.zsdk.bean.a aVar) {
        if (aVar == null) {
            return;
        }
        String strE = aVar.e();
        String strA = aVar.a();
        Integer numC = aVar.c();
        String strD = aVar.d();
        if (strE == null || strD == null || strD.isEmpty()) {
            return;
        }
        String strTrim = strD.replace("`", "").trim();
        int iE = e(this.b, strE);
        int iE2 = (strA == null || strA.isEmpty()) ? 1 : e(this.b, strA);
        if (iE >= 0) {
            return;
        }
        if ((numC != null && numC.intValue() == 1) || iE2 <= 0) {
            j(aVar, strTrim);
            return;
        }
        String strB = i.a().b("app_update_skip_until");
        if (strB != null && !strB.isEmpty()) {
            try {
                long j = Long.parseLong(strB);
                if (System.currentTimeMillis() < j) {
                    Log.d("ForceUpdateHelper", "skip update until " + j);
                    return;
                }
            } catch (NumberFormatException unused) {
            }
        }
        k(aVar, strTrim);
    }

    public final void i(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            this.a.startActivity(intent);
        } catch (Exception e) {
            Log.e("ForceUpdateHelper", "openDownload failed", e);
        }
    }

    public final void j(com.yhwl.myapplication.zsdk.bean.a aVar, String str) {
        if (this.a.isFinishing() || this.a.isDestroyed()) {
            return;
        }
        Dialog dialogD = d(aVar, true, str);
        this.c = dialogD;
        dialogD.show();
    }

    public final void k(com.yhwl.myapplication.zsdk.bean.a aVar, String str) {
        if (this.a.isFinishing() || this.a.isDestroyed()) {
            return;
        }
        Dialog dialogD = d(aVar, false, str);
        this.c = dialogD;
        dialogD.show();
    }
}
