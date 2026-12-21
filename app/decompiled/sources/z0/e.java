package z0;

import android.text.TextUtils;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import com.yhwl.myapplication.blueconnect.BleCreateXfOrderBean;
import com.yhwl.myapplication.blueconnect.BleRandomRsnBean;
import com.yhwl.myapplication.zcom.App;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import okhttp3.HttpUrl;
import org.json.JSONObject;
import x0.ae;
import x0.aj;
import x0.am;
import x0.an;
import x0.ap;
import x0.aq;
import x0.ar;
import x0.x;
import x0.y;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class e {
    public static final String a = App.get().getBASE_URL_APP();

    public class a implements y0.a {
        public final /* synthetic */ y0.b a;

        public a(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, dVar.b());
        }
    }

    public class b implements y0.a {
        public final /* synthetic */ y0.b a;

        public b(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            try {
                this.a.b(str, dVar, new JSONObject(str).getString(cl.h));
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
        }
    }

    public class c implements y0.a {
        public final /* synthetic */ y0.b a;

        public c(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            try {
                this.a.b(str, dVar, (x0.h) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), x0.h.class));
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
        }
    }

    public class d implements y0.a {
        public final /* synthetic */ y0.b a;

        public d(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            try {
                am amVar = (am) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), am.class);
                if (amVar == null) {
                    amVar = new am();
                    amVar.c(0);
                    amVar.d(dVar.c());
                }
                this.a.b(str, dVar, amVar);
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: z0.e$e, reason: collision with other inner class name */
    public class C0055e implements y0.a {
        public final /* synthetic */ y0.b a;

        public C0055e(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            try {
                this.a.b(str, dVar, u0.g.c(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), y.class));
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
        }
    }

    public class f implements y0.a {
        public final /* synthetic */ y0.b a;

        public f(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            try {
                this.a.b(str, dVar, u0.g.c(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), x.class));
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
        }
    }

    public class g implements y0.a {
        public final /* synthetic */ y0.b a;

        public g(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, (aq) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), aq.class));
        }
    }

    public class h implements y0.a {
        public final /* synthetic */ y0.b a;

        public h(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            try {
                String strB = dVar.b();
                if (!TextUtils.isEmpty(strB) && !"null".equalsIgnoreCase(strB)) {
                    String strReplace = strB.replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}");
                    JSONObject jSONObject = new JSONObject(strReplace);
                    if (jSONObject.has("orderId")) {
                        strReplace = String.valueOf(jSONObject.get("orderId"));
                    } else if (jSONObject.has("xfOrderId")) {
                        strReplace = String.valueOf(jSONObject.get("xfOrderId"));
                    } else if (jSONObject.has("id")) {
                        strReplace = String.valueOf(jSONObject.get("id"));
                    } else if (jSONObject.has("orderNo")) {
                        strReplace = String.valueOf(jSONObject.get("orderNo"));
                    }
                    if (!TextUtils.isEmpty(strReplace) && !"null".equalsIgnoreCase(strReplace)) {
                        this.a.b(str, dVar, strReplace);
                        return;
                    }
                    this.a.a("订单号为空");
                    return;
                }
                this.a.a("获取订单号失败");
            } catch (Exception e) {
                this.a.a("解析订单号失败: " + e.getMessage());
            }
        }
    }

    public class j implements y0.a {
        public final /* synthetic */ y0.b a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;

        public j(y0.b bVar, String str, String str2, String str3) {
            this.a = bVar;
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        @Override // y0.a
        public void a(String str) {
            q0.h.a().c("reason:" + str);
            if (TextUtils.isEmpty(str) || str.equals("创建支付订单失败：") || str.equals("创建支付订单失败")) {
                try {
                    str = "创建支付订单失败（错误代码：500）\n\n可能的原因：\n1. 后端微信支付配置问题（商户号、API密钥等）\n2. 订单号状态异常（订单号：" + this.c + "）\n3. 账户状态异常（账户ID：" + this.d + "）\n4. 充值金额：" + String.format("%.2f", Double.valueOf(Long.parseLong(this.b) / 1000.0d)) + "元\n5. 后端服务异常\n\n建议：\n• 请检查后端服务器日志\n• 联系后端开发人员查看详细错误\n• 确认微信支付配置是否正确";
                } catch (Exception unused) {
                    str = "创建支付订单失败（错误代码：500）\n\n后端返回的错误信息不完整，请：\n1. 检查后端服务器日志\n2. 联系后端开发人员\n3. 确认微信支付配置是否正确";
                }
            }
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            String strOptString;
            try {
                String strB = dVar.b();
                if (!TextUtils.isEmpty(strB) && !"null".equalsIgnoreCase(strB)) {
                    JSONObject jSONObject = new JSONObject(strB.replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"));
                    if (jSONObject.has("prepayId")) {
                        strOptString = jSONObject.optString("prepayId", "");
                    } else if (jSONObject.has("prepay_id")) {
                        strOptString = jSONObject.optString("prepay_id", "");
                    } else {
                        strOptString = jSONObject.has("prepayid") ? jSONObject.optString("prepayid", "") : null;
                    }
                    if (TextUtils.isEmpty(strOptString)) {
                        this.a.a("后端返回的支付参数缺少prepayid字段");
                        return;
                    }
                    jSONObject.put("package", "PREPAY_ID:" + strOptString);
                    aj ajVar = (aj) u0.g.d(jSONObject.toString(), aj.class);
                    if (ajVar == null) {
                        this.a.a("解析支付参数失败");
                        return;
                    }
                    if (!ajVar.c().startsWith("PREPAY_ID:")) {
                        ajVar.g("PREPAY_ID:" + strOptString);
                    }
                    this.a.b(str, dVar, ajVar);
                    return;
                }
                this.a.a("获取支付参数失败");
            } catch (Exception e) {
                this.a.a("解析支付参数失败: " + e.getMessage());
            }
        }
    }

    public class k implements y0.a {
        public final /* synthetic */ y0.b a;

        public k(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, dVar);
        }
    }

    public class l implements y0.a {
        public final /* synthetic */ y0.b a;

        public l(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, (BleCreateXfOrderBean) u0.g.d(dVar.b(), BleCreateXfOrderBean.class));
        }
    }

    public class m implements y0.a {
        public final /* synthetic */ y0.b a;

        public m(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, dVar);
        }
    }

    public class n implements y0.a {
        public final /* synthetic */ y0.b a;

        public n(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, (BleRandomRsnBean) u0.g.d(dVar.b(), BleRandomRsnBean.class));
        }
    }

    public class o implements y0.a {
        public final /* synthetic */ y0.b a;

        public o(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, (an) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), an.class));
        }
    }

    public class p implements y0.a {
        public final /* synthetic */ y0.b a;

        public p(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, (ae) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), ae.class));
        }
    }

    public class q implements y0.a {
        public final /* synthetic */ y0.b a;

        public q(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, (ar) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), ar.class));
        }
    }

    public class r implements y0.a {
        public final /* synthetic */ y0.b a;

        public r(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            try {
                this.a.b(str, dVar, (ap) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), ap.class));
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
        }
    }

    public class s implements y0.a {
        public final /* synthetic */ y0.b a;

        public s(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, (x0.g) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), x0.g.class));
        }
    }

    public class t implements y0.a {
        public final /* synthetic */ y0.b a;

        public t(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, dVar.b());
        }
    }

    public static void a(String str, String str2, y0.b bVar) {
        String strU = w0.a.q().u();
        w0.a.q().ah(a + "/appBindIsp", "").g("accTel", Long.parseLong(strU)).f("ispId", Integer.parseInt(str)).f("accId", Integer.parseInt(str2)).ad(new p(bVar));
    }

    public static void b(String str, y0.b bVar) {
        w0.a.q().ah(a + "/appGetErrDesc", "").f("ispId", Integer.parseInt(str)).ad(new C0055e(bVar));
    }

    public static void c(String str, String str2, String str3, String str4, String str5, y0.b bVar) {
        String strT = t();
        if (TextUtils.isEmpty(strT)) {
            bVar.a("未找到手机号信息，请重新登录");
            return;
        }
        w0.a.q().ah(a + "/cancelXfOrder", "").g("accTel", Long.parseLong(strT)).h("devMac", str).f("ispId", Integer.parseInt(str2)).f("devId", Integer.parseInt(str3)).f("orderId", Integer.parseInt(str4)).h("qxid", str5).ad(new a(bVar));
    }

    public static void d(String str, String str2, String str3, String str4, y0.b bVar) {
        String strT = t();
        if (TextUtils.isEmpty(strT)) {
            bVar.a("未找到手机号信息，请重新登录");
            return;
        }
        w0.a.q().ah(a + "/cancelXfOrder", "").g("accTel", Long.parseLong(strT)).h("devMac", str).f("ispId", Integer.parseInt(str2)).f("devId", Integer.parseInt(str3)).f("orderId", Integer.parseInt(str4)).ad(new t(bVar));
    }

    public static void e(Integer num, String str, Integer num2, y0.b bVar) {
        w0.a.q().ah(a + "/appCheckXfOrder", "").f("ispId", num.intValue()).f("devId", Integer.parseInt(str)).f("accId", num2.intValue()).ad(new s(bVar));
    }

    public static void f(String str, String str2, String str3, String str4, Integer num, Integer num2, y0.b bVar) {
        w0.a.q().ah(a + "/createXfOrderLy", "").h("devMac", str).f("ispId", Integer.parseInt(str2)).f("devId", Integer.parseInt(str3)).f("accId", Integer.parseInt(str4)).f("yhMoney", num.intValue()).f("chooseIdx", num2.intValue()).ad(new l(bVar));
    }

    public static void g(String str, String str2, String str3, String str4, y0.b bVar) {
        String strR = App.get().getUserinfoBean().r();
        if (TextUtils.isEmpty(strR)) {
            bVar.a("uid为空，请检查登陆状态或联系管理员");
            return;
        }
        String strTrim = strR.trim();
        Locale locale = Locale.CHINA;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", locale);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        String str5 = simpleDateFormat.format(new Date());
        String str6 = "uId=" + strTrim + "&timeStamp=" + str5 + "&sign=" + u0.h.a("uId=" + strTrim + "&timeStamp=" + str5 + "&key=appYhznkjyxgs2505").toUpperCase(locale);
        if (TextUtils.isEmpty(str) || "0".equals(str) || "null".equalsIgnoreCase(str)) {
            bVar.a("项目ID无效");
            return;
        }
        if (TextUtils.isEmpty(str2) || "0".equals(str2) || "null".equalsIgnoreCase(str2)) {
            bVar.a("账户ID无效");
            return;
        }
        if (TextUtils.isEmpty(str3) || "0".equals(str3) || "null".equalsIgnoreCase(str3)) {
            q0.h.a().c(str3);
            bVar.a("充值金额无效");
            return;
        }
        try {
            if (Long.parseLong(str3) < 10) {
                str3 = "10";
            }
            if (TextUtils.isEmpty(str4) || "null".equalsIgnoreCase(str4)) {
                bVar.a("订单号无效");
                return;
            }
            w0.a.q().ah(a + "/doAppSaveOrder", "").h("appId", App.APP_ID).f("ispId", Integer.parseInt(str)).f("accId", Integer.parseInt(str2)).f(DeepLinkPresetEvent.UMEventParamPrice, Integer.parseInt(str3)).h("orderId", str4).ae(new j(bVar, str3, str4, str2), str6);
        } catch (NumberFormatException unused) {
            bVar.a("充值金额格式错误");
        }
    }

    public static void h(String str, String str2, String str3, String str4, String str5, y0.b bVar) {
        q0.h.a().c("devMac:" + str + ";ispId:" + str2 + ";accId:" + str3 + ";devId:" + str4 + ";chooseIdx:" + str5);
        w0.a aVarQ = w0.a.q();
        StringBuilder sb = new StringBuilder();
        sb.append(a);
        sb.append("/createXfOrder");
        aVarQ.ah(sb.toString(), "").h("devMac", str).f("ispId", Integer.parseInt(str2)).f("accId", Integer.parseInt(str3)).f("devId", Integer.parseInt(str4)).f("chooseIdx", Integer.parseInt(str5)).ad(new r(bVar));
    }

    public static void i(String str, String str2, String str3, y0.b bVar) {
        w0.a.q().ah(a + "/downQueryCmd", "").f("ispId", Integer.parseInt(str)).f("devId", Integer.parseInt(str2)).h("devMac", str3).ad(new k(bVar));
    }

    public static void j(String str, String str2, y0.b bVar) {
        w0.a.q().ah(a + "/getAppErrReport", "").f("ispId", Integer.parseInt(str)).f("accId", Integer.parseInt(str2)).ad(new f(bVar));
    }

    public static void k(String str, String str2, String str3, String str4, Integer num, String str5, y0.b bVar) {
        w0.a.q().ah(a + "/getUserRsnLy", "").h("devMac", str).f("ispId", Integer.parseInt(str2)).f("devId", Integer.parseInt(str3)).f("accId", Integer.parseInt(str4)).f("orderId", num.intValue()).h("RSN", str5).ad(new n(bVar));
    }

    public static void l(String str, String str2, y0.b bVar) {
        w0.a.q().ah(a + "/getCurXfDesc", "").f("ispId", Integer.parseInt(str)).f("orderId", Integer.parseInt(str2)).ad(new c(bVar));
    }

    public static void m(String str, String str2, String str3, String str4, y0.b bVar) {
        w0.a.q().ah(a + "/getDevLastXfOrder", "").f("ispId", Integer.parseInt(str)).f("accId", Integer.parseInt(str2)).h("xfDt", str3).f("devId", Integer.parseInt(str4)).ad(new g(bVar));
    }

    public static void o(int i, int i2, y0.b bVar) {
        w0.a.q().ah(a + "/getXfOrderId", "").f("payType", i).f("xfType", i2).ad(new h(bVar));
    }

    public static void p(String str, String str2, y0.b bVar) {
        String strU = w0.a.q().u();
        w0.a.q().ah(a + "/getDevParaByMac", "").g("accTel", Long.parseLong(strU)).f("ispId", Integer.parseInt(str)).h("devMac", str2).ad(new o(bVar));
    }

    public static void q(String str, String str2, y0.b bVar) {
        String strU = w0.a.q().u();
        w0.a.q().ah(a + "/getDeviceStatus", "").g("accTel", Long.parseLong(strU)).f("ispId", Integer.parseInt(str)).h("devMac", str2).ad(new q(bVar));
    }

    public static void r(String str, String str2, String str3, String str4, String str5, String str6, String str7, y0.b bVar) {
        w0.a.q().ah(a + "/upSaveXfOrder", "").h("devMac", str).f("ispId", Integer.parseInt(str2)).f("devId", Integer.parseInt(str3)).f("accId", Integer.parseInt(str4)).f("orderId", Integer.parseInt(str5)).f("stopId", Integer.parseInt(str6)).f("leaveMoney", Integer.parseInt(str7)).ad(new m(bVar));
    }

    public static void s(String str, String str2, String str3, String str4, String str5, y0.b bVar) {
        w0.a.q().ah(a + "/reportErrDev", "").f("ispId", Integer.parseInt(str)).f("accId", Integer.parseInt(str2)).f("devId", Integer.parseInt(str3)).h("repTitle", str4).h("repContent", str5).ad(new d(bVar));
    }

    public static String t() {
        return w0.a.q().u();
    }

    public static void u(String str, String str2, String str3, String str4, y0.b bVar) {
        String strT = t();
        if (TextUtils.isEmpty(strT)) {
            bVar.a("未找到手机号信息，请重新登录");
            return;
        }
        w0.a.q().ah(a + "/stopXfOrder", "").g("accTel", Long.parseLong(strT)).h("devMac", str).f("ispId", Integer.parseInt(str2)).f("devId", Integer.parseInt(str3)).f("orderId", Integer.parseInt(str4)).ad(new b(bVar));
    }
}
