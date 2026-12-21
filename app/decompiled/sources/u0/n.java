package u0;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.AppCompatButton;
import com.yhwl.myapplication.zcom.App;
import x0.ae;
import x0.aj;
import y0.b;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class n {

    public class a implements b {
        public final /* synthetic */ AppCompatButton a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ Context e;

        /* JADX INFO: renamed from: u0.n$a$a, reason: collision with other inner class name */
        public class C0049a implements b {
            public C0049a() {
            }

            @Override // y0.b
            public void a(String str) {
                String strR = App.get().getUserinfoBean().r();
                String str2 = TextUtils.isEmpty(str) ? "创建支付订单失败" : str;
                q0.h.a().c(str2);
                if (TextUtils.isEmpty(strR) || str.equals("微信未授权获取appId")) {
                    App.get().showAuthDialog(a.this.e);
                } else {
                    q0.j.c().f(str2);
                }
                a.this.a.setEnabled(true);
                a.this.a.setText("支付");
            }

            @Override // y0.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(String str, x0.d dVar, aj ajVar) {
                a.this.a.setEnabled(true);
                a.this.a.setText("支付");
                if (ajVar == null) {
                    q0.j.c().f("获取支付参数失败");
                } else {
                    if (u.a(ajVar)) {
                        return;
                    }
                    q0.j.c().f("发起支付失败");
                }
            }
        }

        public a(AppCompatButton appCompatButton, String str, String str2, String str3, Context context) {
            this.a = appCompatButton;
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = context;
        }

        @Override // y0.b
        public void a(String str) {
            this.a.setEnabled(true);
            this.a.setText("支付");
            if (TextUtils.isEmpty(str)) {
                str = "获取订单号失败";
            }
            q0.j.c().f(str);
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, String str2) {
            if (!TextUtils.isEmpty(str2)) {
                this.a.setText("正在创建订单...");
                z0.e.g(this.b, this.c, this.d, str2, new C0049a());
            } else {
                this.a.setEnabled(true);
                this.a.setText("支付");
                q0.j.c().f("获取订单号失败");
            }
        }
    }

    public static void a(ae aeVar, AppCompatButton appCompatButton, String str, Context context, Integer num, Integer num2) {
        String str2 = aeVar.k() + "";
        String str3 = aeVar.b() + "";
        appCompatButton.setEnabled(false);
        appCompatButton.setText("正在获取订单号...");
        z0.e.o(num.intValue(), num2.intValue(), new a(appCompatButton, str2, str3, str, context));
    }
}
