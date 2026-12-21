package w0;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.cookie.CookieJarImpl;
import com.lzy.okgo.cookie.store.SPCookieStore;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.base.Request;
import com.umeng.analytics.pro.cl;
import com.yhwl.myapplication.zcom.App;
import java.io.File;
import java.net.SocketTimeoutException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;
import u0.t;
import x0.ae;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class a {
    public static volatile a p;
    public JSONObject n;
    public String a = "";
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public String j = "";
    public String k = "";
    public String l = "";
    public HttpParams m = null;
    public String o = "0";

    /* JADX INFO: renamed from: w0.a$a, reason: collision with other inner class name */
    public class C0050a extends StringCallback {
        public final /* synthetic */ y0.a a;

        public C0050a(y0.a aVar) {
            this.a = aVar;
        }

        public void onError(Response response) {
            super/*com.lzy.okgo.callback.AbsCallback*/.onError(response);
            y0.a aVar = this.a;
            if (aVar != null) {
                aVar.a(response.getException().getMessage());
            }
        }

        public void onFinish() {
            super/*com.lzy.okgo.callback.AbsCallback*/.onFinish();
        }

        public void onSuccess(Response response) {
            try {
                String str = (String) response.body();
                if (str == null) {
                    y0.a aVar = this.a;
                    if (aVar != null) {
                        aVar.a("Empty response");
                        return;
                    }
                    return;
                }
                x0.d dVar = new x0.d();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(cl.b)) {
                    dVar.e(jSONObject.getString(cl.b));
                }
                if (jSONObject.has("hasmore")) {
                    dVar.f(jSONObject.getBoolean("hasmore"));
                }
                if (jSONObject.has("page_total")) {
                    dVar.h(jSONObject.getInt("page_total"));
                }
                if (jSONObject.has(cl.g)) {
                    int i = jSONObject.getInt(cl.g);
                    dVar.d(i);
                    if (i == 200) {
                        y0.a aVar2 = this.a;
                        if (aVar2 != null) {
                            aVar2.b(str, dVar);
                            return;
                        }
                        return;
                    }
                    if (jSONObject.has(com.umeng.analytics.pro.g.U)) {
                        y0.a aVar3 = this.a;
                        if (aVar3 != null) {
                            aVar3.a(jSONObject.getString(com.umeng.analytics.pro.g.U));
                            return;
                        }
                        return;
                    }
                    y0.a aVar4 = this.a;
                    if (aVar4 != null) {
                        aVar4.a("empty");
                    }
                }
            } catch (Exception e) {
                y0.a aVar5 = this.a;
                if (aVar5 != null) {
                    aVar5.a(e.getMessage());
                }
            }
        }
    }

    public class d extends StringCallback {
        public final /* synthetic */ y0.a a;

        public d(y0.a aVar) {
            this.a = aVar;
        }

        public void onError(Response response) {
            super/*com.lzy.okgo.callback.AbsCallback*/.onError(response);
            String str = "HTTP GET_NEW Error - URL: " + a.this.j + ", Code: " + response.code() + ", Message: " + response.message();
            y0.a aVar = this.a;
            if (aVar != null) {
                aVar.a(str);
            }
        }

        public void onFinish() {
            super/*com.lzy.okgo.callback.AbsCallback*/.onFinish();
        }

        public void onSuccess(Response response) {
            try {
                String str = (String) response.body();
                x0.d dVar = new x0.d();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(cl.b)) {
                    dVar.e(jSONObject.getString(cl.b));
                }
                if (jSONObject.has(cl.g)) {
                    dVar.d(jSONObject.getInt(cl.g));
                }
                if (jSONObject.has(cl.h)) {
                    dVar.g(jSONObject.getString(cl.h));
                }
                this.a.b(str, dVar);
            } catch (Exception e) {
                y0.a aVar = this.a;
                if (aVar != null) {
                    aVar.a(e.getMessage());
                }
            }
        }
    }

    public class f extends StringCallback {
        public final /* synthetic */ y0.a a;

        public f(y0.a aVar) {
            this.a = aVar;
        }

        public void onError(Response response) {
            super/*com.lzy.okgo.callback.AbsCallback*/.onError(response);
            String str = "HTTP Error - URL: " + a.this.j + ", Code: " + response.code() + ", Message: " + response.message();
            if (response.code() == 401) {
                str = "未授权访问，请重新登录";
            }
            y0.a aVar = this.a;
            if (aVar != null) {
                aVar.a(str);
            }
        }

        public void onFinish() {
            super/*com.lzy.okgo.callback.AbsCallback*/.onFinish();
        }

        public void onStart(Request request) {
            super/*com.lzy.okgo.callback.AbsCallback*/.onStart(request);
        }

        public void onSuccess(Response response) {
            try {
                String str = (String) response.body();
                int iCode = response.code();
                if (iCode == 401) {
                    y0.a aVar = this.a;
                    if (aVar != null) {
                        aVar.a("401 Unauthorized - Authentication failed");
                        return;
                    }
                    return;
                }
                if (iCode == 403) {
                    y0.a aVar2 = this.a;
                    if (aVar2 != null) {
                        aVar2.a("403 Forbidden - Access denied");
                        return;
                    }
                    return;
                }
                if (iCode >= 400) {
                    y0.a aVar3 = this.a;
                    if (aVar3 != null) {
                        aVar3.a("HTTP Error " + iCode);
                        return;
                    }
                    return;
                }
                if (str == null) {
                    y0.a aVar4 = this.a;
                    if (aVar4 != null) {
                        aVar4.a("Empty response");
                        return;
                    }
                    return;
                }
                x0.d dVar = new x0.d();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(cl.g)) {
                    dVar.d(jSONObject.getInt(cl.g));
                }
                if (jSONObject.has(cl.b)) {
                    Object obj = jSONObject.get(cl.b);
                    if (obj instanceof JSONObject) {
                        JSONObject jSONObject2 = (JSONObject) obj;
                        if (jSONObject2.has("content")) {
                            dVar.e(jSONObject2.getJSONArray("content").toString());
                        } else {
                            dVar.e(jSONObject2.toString());
                        }
                    } else {
                        dVar.e(obj.toString());
                    }
                }
                if (jSONObject.has("hasmore")) {
                    dVar.f(jSONObject.getBoolean("hasmore"));
                }
                if (jSONObject.has("page_total")) {
                    dVar.h(jSONObject.getInt("page_total"));
                }
                String strB = dVar.b();
                if (!TextUtils.isEmpty(strB) && !strB.equals(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI) && !strB.equals("{}")) {
                    if (strB.length() <= 2) {
                        y0.a aVar5 = this.a;
                        if (aVar5 != null) {
                            aVar5.b(str, dVar);
                            return;
                        }
                        return;
                    }
                    y0.a aVar6 = this.a;
                    if (aVar6 != null) {
                        aVar6.b(str, dVar);
                        return;
                    }
                    return;
                }
                if (TextUtils.isEmpty(strB)) {
                    dVar.e(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                }
                y0.a aVar7 = this.a;
                if (aVar7 != null) {
                    aVar7.b(str, dVar);
                }
            } catch (Exception e) {
                y0.a aVar8 = this.a;
                if (aVar8 != null) {
                    aVar8.a(e.getMessage());
                }
            }
        }
    }

    public class g extends StringCallback {
        public final /* synthetic */ y0.a a;

        public g(y0.a aVar) {
            this.a = aVar;
        }

        public void onError(Response response) {
            super/*com.lzy.okgo.callback.AbsCallback*/.onError(response);
            y0.a aVar = this.a;
            if (aVar != null) {
                aVar.a(response.getException().getMessage());
            }
        }

        public void onSuccess(Response response) {
            try {
                String str = (String) response.body();
                Log.i("yokey_tag", "HttpPostResult:" + str);
                x0.d dVar = new x0.d();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(cl.b)) {
                    dVar.e(jSONObject.getString(cl.b));
                }
                if (jSONObject.has("hasmore")) {
                    dVar.f(jSONObject.getBoolean("hasmore"));
                }
                if (jSONObject.has("page_total")) {
                    dVar.h(jSONObject.getInt("page_total"));
                }
                if (jSONObject.has(cl.g)) {
                    int i = jSONObject.getInt(cl.g);
                    dVar.d(i);
                    if (i == 200) {
                        y0.a aVar = this.a;
                        if (aVar != null) {
                            aVar.b(str, dVar);
                            return;
                        }
                        return;
                    }
                    if (jSONObject.has(com.umeng.analytics.pro.g.U)) {
                        y0.a aVar2 = this.a;
                        if (aVar2 != null) {
                            aVar2.a(jSONObject.getString(com.umeng.analytics.pro.g.U));
                            return;
                        }
                        return;
                    }
                    if (jSONObject.has(cl.h)) {
                        y0.a aVar3 = this.a;
                        if (aVar3 != null) {
                            aVar3.a(jSONObject.getString(cl.h));
                            return;
                        }
                        return;
                    }
                    y0.a aVar4 = this.a;
                    if (aVar4 != null) {
                        aVar4.a("empty");
                    }
                }
            } catch (Exception e) {
                y0.a aVar5 = this.a;
                if (aVar5 != null) {
                    aVar5.a(e.getMessage());
                }
            }
        }
    }

    public class h extends StringCallback {
        public final /* synthetic */ y0.a a;

        public h(y0.a aVar) {
            this.a = aVar;
        }

        public void onError(Response response) {
            super/*com.lzy.okgo.callback.AbsCallback*/.onError(response);
            y0.a aVar = this.a;
            if (aVar != null) {
                aVar.a(response.getException().getMessage());
                if (((Exception) response.getException()) instanceof SocketTimeoutException) {
                    this.a.a("请求超时，请稍后重试");
                }
            }
        }

        public void onSuccess(Response response) {
            try {
                String str = (String) response.body();
                Log.i("yokey_tag", "HttpPostResult:" + str);
                x0.d dVar = new x0.d();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(cl.b)) {
                    dVar.e(jSONObject.getString(cl.b));
                }
                if (jSONObject.has("hasmore")) {
                    dVar.f(jSONObject.getBoolean("hasmore"));
                }
                if (jSONObject.has("page_total")) {
                    dVar.h(jSONObject.getInt("page_total"));
                }
                if (jSONObject.has(cl.g)) {
                    int i = jSONObject.getInt(cl.g);
                    dVar.d(i);
                    if (i == 0) {
                        y0.a aVar = this.a;
                        if (aVar != null) {
                            aVar.b(str, dVar);
                            return;
                        }
                        return;
                    }
                    if (jSONObject.has(com.umeng.analytics.pro.g.U)) {
                        y0.a aVar2 = this.a;
                        if (aVar2 != null) {
                            aVar2.a(jSONObject.getString(com.umeng.analytics.pro.g.U));
                            return;
                        }
                        return;
                    }
                    if (jSONObject.has(cl.h)) {
                        y0.a aVar3 = this.a;
                        if (aVar3 != null) {
                            aVar3.a(jSONObject.getString(cl.h));
                            return;
                        }
                        return;
                    }
                    y0.a aVar4 = this.a;
                    if (aVar4 != null) {
                        aVar4.a("empty");
                    }
                }
            } catch (Exception e) {
                y0.a aVar5 = this.a;
                if (aVar5 != null) {
                    aVar5.a(e.getMessage());
                }
            }
        }
    }

    public class i extends StringCallback {
        public final /* synthetic */ y0.a a;

        public i(y0.a aVar) {
            this.a = aVar;
        }

        public void onError(Response response) {
            super/*com.lzy.okgo.callback.AbsCallback*/.onError(response);
            y0.a aVar = this.a;
            if (aVar != null) {
                aVar.a(response.getException().getMessage());
            }
        }

        public void onSuccess(Response response) {
            try {
                String str = (String) response.body();
                Log.i("yokey_tag", "HttpPostResult:" + str);
                x0.d dVar = new x0.d();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(cl.b)) {
                    dVar.e(jSONObject.getString(cl.b));
                }
                if (jSONObject.has("hasmore")) {
                    dVar.f(jSONObject.getBoolean("hasmore"));
                }
                if (jSONObject.has("page_total")) {
                    dVar.h(jSONObject.getInt("page_total"));
                }
                if (jSONObject.has(cl.g)) {
                    int i = jSONObject.getInt(cl.g);
                    dVar.d(i);
                    if (i == 0) {
                        y0.a aVar = this.a;
                        if (aVar != null) {
                            aVar.b(str, dVar);
                            return;
                        }
                        return;
                    }
                    if (jSONObject.has(com.umeng.analytics.pro.g.U)) {
                        y0.a aVar2 = this.a;
                        if (aVar2 != null) {
                            aVar2.a(jSONObject.getString(com.umeng.analytics.pro.g.U));
                            return;
                        }
                        return;
                    }
                    if (jSONObject.has(cl.h)) {
                        y0.a aVar3 = this.a;
                        if (aVar3 != null) {
                            aVar3.a(jSONObject.getString(cl.h));
                            return;
                        }
                        return;
                    }
                    y0.a aVar4 = this.a;
                    if (aVar4 != null) {
                        aVar4.a("empty");
                    }
                }
            } catch (Exception e) {
                y0.a aVar5 = this.a;
                if (aVar5 != null) {
                    aVar5.a(e.getMessage());
                }
            }
        }
    }

    public class j extends StringCallback {
        public final /* synthetic */ y0.a a;

        public j(y0.a aVar) {
            this.a = aVar;
        }

        public void onError(Response response) {
            super/*com.lzy.okgo.callback.AbsCallback*/.onError(response);
            y0.a aVar = this.a;
            if (aVar != null) {
                aVar.a(response.getException().getMessage());
            }
        }

        public void onFinish() {
            super/*com.lzy.okgo.callback.AbsCallback*/.onFinish();
        }

        public void onSuccess(Response response) {
            try {
                String str = (String) response.body();
                if (str != null) {
                    x0.d dVar = new x0.d();
                    dVar.e(str);
                    this.a.b(str, dVar);
                } else {
                    y0.a aVar = this.a;
                    if (aVar != null) {
                        aVar.a("Empty response");
                    }
                }
            } catch (Exception e) {
                y0.a aVar2 = this.a;
                if (aVar2 != null) {
                    aVar2.a(e.getMessage());
                }
            }
        }
    }

    public static a q() {
        if (p == null) {
            synchronized (a.class) {
                try {
                    if (p == null) {
                        p = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return p;
    }

    public void ab(File file, y0.a aVar) {
        this.j = "https://advapi.icoreedu.com/api/localStorage/pictures";
        String str = this.g;
        if (str == null) {
            str = "";
        }
        if (!str.isEmpty() && !str.startsWith("Bearer ")) {
            str = "Bearer " + str;
        }
        OkGo.post(this.j).tag(this).params("file", file).headers("Authorization", z(str)).execute(new j(aVar));
    }

    public void ac(y0.a aVar) {
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), this.n.toString());
        q0.h.a().c("HttpPostRequest: url:" + this.j + "---RequestBody:" + this.n.toString() + "Authorization" + this.g);
        OkGo.post(this.j).tag(this).upRequestBody(requestBodyCreate).headers("Authorization", this.g).execute(new g(aVar));
    }

    public void ad(y0.a aVar) {
        o();
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), this.n.toString());
        q0.h.a().c("HttpPostRequest: url:" + this.k + "---RequestBody:" + this.n.toString() + "---Authorization:" + this.h);
        OkGo.post(this.k).tag(this).upRequestBody(requestBodyCreate).headers("Authorization", this.h).execute(new h(aVar));
    }

    public void ae(y0.a aVar, String str) {
        o();
        OkGo.post(this.k).tag(this).upRequestBody(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), this.n.toString())).headers("Authorization", str).execute(new i(aVar));
    }

    public void af(y0.a aVar) {
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), this.n.toString());
        String str = this.g;
        if (str == null) {
            str = "";
        }
        if (!str.isEmpty() && !str.startsWith("Bearer ")) {
            str = "Bearer " + str;
        }
        OkGo.put(this.j).tag(this).upRequestBody(requestBodyCreate).headers("Authorization", z(str)).execute(new C0050a(aVar));
    }

    public a ag(String str, String str2) {
        if (str2 == "") {
            this.j = this.c + this.d + str;
        } else {
            this.j = this.c + this.d + str + "/" + str2;
        }
        this.i = this.j;
        this.m = new HttpParams();
        return this;
    }

    public a ah(String str, String str2) {
        if (str.startsWith("http://") || str.startsWith("https://")) {
            this.k = str;
            this.i = str;
        } else {
            if (str2 == "") {
                this.j = this.c + str;
            } else {
                this.j = this.c + str + "/" + str2;
            }
            this.i = this.j;
        }
        this.n = new JSONObject();
        this.m = new HttpParams();
        return this;
    }

    public a ai(String str, String str2) {
        if (str2 == "") {
            this.j = this.c + str;
        } else {
            this.j = this.c + str + "/" + str2;
        }
        this.i = this.j;
        this.n = new JSONObject();
        this.m = new HttpParams();
        return this;
    }

    public a aj(String str, String str2) {
        if (str2 == "") {
            this.j = this.c + str;
        } else {
            this.j = this.c + str + "/" + str2;
        }
        this.i = this.j;
        this.n = new JSONObject();
        this.m = new HttpParams();
        return this;
    }

    public void ak(String str) {
        this.f = str;
    }

    public void al(String str) {
        this.o = str;
    }

    public void am(String str) {
        this.g = str;
        q0.i.a().d("usertoken", str);
    }

    public a b(String str, Integer num) {
        if (this.i.equals(this.j)) {
            this.i += "?";
        }
        this.i += str + "=" + num;
        this.m.put(str, num.intValue(), new boolean[0]);
        return this;
    }

    public a c(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        if (!"unionId".equals(str) && TextUtils.isEmpty(str2)) {
            return this;
        }
        if (this.i.equals(this.j)) {
            this.i += "?";
        }
        this.i += str + "=" + str2 + "&";
        this.m.put(str, str2, new boolean[0]);
        return this;
    }

    public a f(String str, int i2) {
        try {
            this.n.put(str, i2);
            return this;
        } catch (JSONException e) {
            e.printStackTrace();
            return this;
        }
    }

    public a g(String str, long j2) {
        try {
            this.n.put(str, j2);
            return this;
        } catch (JSONException e) {
            e.printStackTrace();
            return this;
        }
    }

    public a h(String str, String str2) {
        try {
            this.n.put(str, str2);
            return this;
        } catch (JSONException e) {
            e.printStackTrace();
            return this;
        }
    }

    public final String l() {
        ae userinfoBean = App.get().getUserinfoBean();
        String strH = userinfoBean != null ? userinfoBean.h() : null;
        String strS = s();
        if (TextUtils.isEmpty(strS)) {
            return "";
        }
        return "accTel=" + strH + "&timeStamp=" + strS + "&sign=" + u0.h.a("accTel=" + strH + "&timeStamp=" + strS + "&key=appYhznkjyxgs2505").toUpperCase(Locale.CHINA);
    }

    public final String m(String str, String str2) {
        if (t.a(str) || t.a(str2)) {
            return "";
        }
        return u0.h.a("accTel=" + str + "&timeStamp=" + str2 + "&key=appYhznkjyxgs2505").toUpperCase(Locale.CHINA);
    }

    public final String n() {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", Locale.CHINA);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
            return simpleDateFormat.format(new Date());
        } catch (Exception unused) {
            return "";
        }
    }

    public void o() {
        String strN = n();
        this.h = "accTel=" + this.o + "&timeStamp=" + strN + "&sign=" + m(this.o, strN);
    }

    public void r(y0.a aVar) {
        OkGo.get(this.j).tag(this).params(this.m).headers("Authorization", this.g).retryCount(1).execute(new f(aVar));
    }

    public final String s() {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", Locale.CHINA);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
            return simpleDateFormat.format(new Date());
        } catch (Exception unused) {
            return "";
        }
    }

    public String u() {
        return this.o;
    }

    public String v() {
        return this.c;
    }

    public void x(y0.a aVar) {
        o();
        RequestBody.create(MediaType.parse("application/json; charset=utf-8"), this.n.toString());
        OkGo.get(this.k).tag(this).params(this.m).headers("Authorization", this.h).execute(new d(aVar));
    }

    public void y(Application application, String str, String str2, String str3) {
        this.c = str;
        this.j = "";
        this.d = str2;
        this.l = str3;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.followRedirects(false).followSslRedirects(false);
        builder.cookieJar(new CookieJarImpl(new SPCookieStore(application)));
        OkGo.getInstance().init(application).setOkHttpClient(builder.build());
    }

    public final String z(String str) {
        String str2 = this.j;
        boolean z = str2 != null && str2.contains("advapi.icoreedu.com");
        if (z && !TextUtils.isEmpty(str) && str.contains("accTel=") && str.contains("&sign=")) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        if (!z || TextUtils.isEmpty(this.g) || this.g.contains("accTel=")) {
            if (z) {
                return "";
            }
            String strL = l();
            if (!TextUtils.isEmpty(strL)) {
                this.g = strL;
            }
            return strL;
        }
        if (this.g.startsWith("Bearer ")) {
            return this.g;
        }
        return "Bearer " + this.g;
    }
}
