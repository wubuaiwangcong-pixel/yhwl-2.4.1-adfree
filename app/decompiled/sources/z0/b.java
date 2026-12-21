package z0;

import android.text.TextUtils;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.yhwl.myapplication.zcom.App;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import okhttp3.HttpUrl;
import org.json.JSONObject;
import u0.t;
import x0.aa;
import x0.ae;
import x0.al;
import x0.am;
import x0.as;
import x0.w;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class b {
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
            try {
                this.a.b(str, dVar, u0.g.c(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), x0.q.class));
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: z0.b$b, reason: collision with other inner class name */
    public class C0054b implements y0.a {
        public final /* synthetic */ y0.b a;

        public C0054b(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            try {
                this.a.b(str, dVar, (aa) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), aa.class));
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
                this.a.b(str, dVar, (am) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), am.class));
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
                this.a.b(str, dVar, (al) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), al.class));
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
        }
    }

    public class e implements y0.a {
        public final /* synthetic */ y0.b a;

        public e(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            try {
                if (dVar.a() == 1) {
                    this.a.a("获取记录为空");
                }
                this.a.b(str, dVar, u0.g.c(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), x0.b.class));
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
                this.a.b(str, dVar, (am) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), am.class));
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
            try {
                this.a.b(str, dVar, (w) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), w.class));
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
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
                this.a.b(str, dVar, (am) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), am.class));
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
        }
    }

    public class i implements y0.a {
        public final /* synthetic */ y0.b a;

        public i(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            try {
                this.a.b(str, dVar, (am) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), am.class));
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
        }
    }

    public class j implements y0.a {
        public final /* synthetic */ y0.b a;

        public j(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            try {
                dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}");
                if (dVar.a() == 0) {
                    this.a.b(str, dVar, "验证码发送成功");
                }
            } catch (Exception e) {
                this.a.a(e.getMessage());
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
            try {
                this.a.b(str, dVar, (as) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), as.class));
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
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
            try {
                ae aeVar = (ae) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), ae.class);
                if (aeVar.l().intValue() != 0 && aeVar.l().intValue() != 1) {
                    this.a.a(aeVar.m());
                    return;
                }
                this.a.b(str, dVar, aeVar);
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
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
            try {
                ae aeVar = (ae) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), ae.class);
                if (aeVar.g().intValue() == 2) {
                    LiveEventBus.get("login_auto").post(Boolean.TRUE);
                    throw new RuntimeException("账户已销户");
                }
                if (aeVar.l().intValue() == 0) {
                    this.a.b(str, dVar, aeVar);
                } else {
                    this.a.a(aeVar.m());
                }
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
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
            this.a.b(str, dVar, (am) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), am.class));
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
            try {
                ae aeVar = (ae) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), ae.class);
                if (aeVar.g().intValue() == 2) {
                    LiveEventBus.get("login_auto").post(Boolean.TRUE);
                    throw new RuntimeException("账户已销户");
                }
                if (aeVar.l().intValue() == 0) {
                    this.a.b(str, dVar, aeVar);
                } else {
                    this.a.a(aeVar.m());
                }
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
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
            try {
                ae aeVar = (ae) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), ae.class);
                if (aeVar.g().intValue() == 2) {
                    LiveEventBus.get("login_auto").post(Boolean.TRUE);
                    throw new RuntimeException("账户已销户");
                }
                if (aeVar.l().intValue() == 0) {
                    this.a.b(str, dVar, aeVar);
                } else {
                    this.a.a(aeVar.m());
                }
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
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
            try {
                this.a.b(str, dVar, new JSONObject(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}")).getString("token"));
            } catch (Exception unused) {
                this.a.a("");
            }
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
                ae aeVar = (ae) u0.g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), ae.class);
                if (aeVar.l().intValue() == 0) {
                    this.a.b(str, dVar, aeVar);
                } else {
                    this.a.a(aeVar.m());
                }
            } catch (Exception e) {
                this.a.a(e.getMessage());
            }
        }
    }

    public static void a(String str, String str2, String str3, String str4, y0.b bVar) {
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
        w0.a.q().ah(a + "/appAdMoneyPay", "").f("ispId", Integer.parseInt(str)).f("accId", Integer.parseInt(str2)).g("accTel", Long.parseLong(str3)).f("adMoney", Integer.parseInt(str4)).ae(new d(bVar), "uId=" + strTrim + "&timeStamp=" + str5 + "&sign=" + u0.h.a("uId=" + strTrim + "&timeStamp=" + str5 + "&key=appYhznkjyxgs2505").toUpperCase(locale));
    }

    public static void b(String str, String str2, y0.b bVar) {
        w0.a.q().ah(a + "/appAdMoneyPayCancel?orderId=" + str2, "").c("unionId", str).x(new f(bVar));
    }

    public static void c(String str, y0.b bVar) {
        w0.a.q().ah(a + "/appAdMoneyPayQuery", "").c("orderId", str).x(new k(bVar));
    }

    public static void d(String str, String str2, String str3, y0.b bVar) {
        w0.a.q().ah(a + "/appCancelSqRst", "").f("ispId", Integer.parseInt(str)).f("accId", Integer.parseInt(str2)).h("rstDt", str3).ad(new h(bVar));
    }

    public static void e(String str, String str2, int i2, String str3, String str4, int i3, y0.b bVar) {
        w0.a.q().ah(a + "/appQryAdMoneyLst", "").f("ispId", Integer.parseInt(str)).f("accId", Integer.parseInt(str2)).f("typeId", i2).h("beginDt", str3).h("endDt", str4).f("curNum", i3).f("limitNum", 50).ad(new e(bVar));
    }

    public static void f(String str, String str2, String str3, int i2, String str4, y0.b bVar) {
        w0.a.q().ah(a + "/appSqRstMoney", "").f("ispId", Integer.parseInt(str)).f("accId", Integer.parseInt(str2)).g("accTel", Long.parseLong(str3)).f("sqMoney", i2).h("sqContent", str4).ad(new i(bVar));
    }

    public static void g(String str, String str2, int i2, String str3, y0.b bVar) {
        w0.a.q().ah(a + "/appBindCardSn", "").f("ispId", Integer.parseInt(str)).f("accId", Integer.parseInt(str2)).f("edtId", i2).h("SN", str3).ad(new c(bVar));
    }

    public static void h(String str, String str2, y0.b bVar) {
        w0.a.q().ah(a + "/appTelEditPwd", "").g("accTel", Long.parseLong(str)).h("accPwd", str2).ad(new n(bVar));
    }

    public static void i(String str, String str2, y0.b bVar) {
        if (str.equals("0")) {
            String strU = w0.a.q().u();
            w0.a.q().ah(a + "/appQryTelInfo", "").g("accTel", Long.parseLong(strU)).f("ispId", 0).f("accId", Integer.parseInt(str2)).ad(new o(bVar));
            return;
        }
        String strU2 = w0.a.q().u();
        w0.a.q().ah(a + "/appQryTelInfo", "").g("accTel", Long.parseLong(strU2)).f("ispId", Integer.parseInt(str)).f("accId", Integer.parseInt(str2)).ad(new p(bVar));
    }

    public static void j(String str, String str2, y0.b bVar) {
        w0.a.q().ah(a + "/getAppSqRst", "").f("ispId", Integer.parseInt(str)).f("accId", Integer.parseInt(str2)).ad(new g(bVar));
    }

    public static void k(String str, y0.b bVar) {
        w0.a.q().ah(a + "/getNoticeLst", "").f("ispId", Integer.parseInt(str)).ad(new a(bVar));
    }

    public static void l(String str, String str2, y0.b bVar) {
        String strU = w0.a.q().u();
        w0.a.q().ah(a + "/appQryTelInfo", "").g("accTel", Long.parseLong(strU)).f("ispId", Integer.parseInt(str)).f("accId", Integer.parseInt(str2)).f("isAdm", 1).ad(new m(bVar));
    }

    public static void m(String str, y0.b bVar) {
        w0.a.q().ah(a + "/getSysPara", "").f("ispId", Integer.parseInt(str)).ad(new C0054b(bVar));
    }

    public static void n(String str, y0.b bVar) {
        w0.a.q().ah("/auth/userInitialization", "").h("thirdId", str).ac(new q(bVar));
    }

    public static void o(String str, String str2, y0.b bVar) {
        if (!t.b(str)) {
            bVar.a("手机号不符合规则");
            return;
        }
        w0.a.q().ah(a + "/appTelLogin", "").g("accTel", Long.parseLong(str)).h("accPwd", q0.a.c().b(str2)).ad(new r(bVar));
    }

    public static void p(String str, String str2, y0.b bVar) {
        if (!t.b(str)) {
            bVar.a("手机号不符合规则");
            return;
        }
        w0.a.q().ah(a + "/appMsgLogin", "").g("accTel", Long.parseLong(str)).h("msgCode", str2).ad(new l(bVar));
    }

    public static void q(String str, y0.b bVar) {
        if (!t.b(str)) {
            bVar.a("手机号不符合规则");
            return;
        }
        w0.a.q().ah(a + "/aliMsgSend", "").g("accTel", Long.parseLong(str)).ad(new j(bVar));
    }
}
