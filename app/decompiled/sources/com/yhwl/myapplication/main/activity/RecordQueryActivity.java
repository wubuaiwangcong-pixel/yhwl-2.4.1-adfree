package com.yhwl.myapplication.main.activity;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/device/queryrecord")
public class RecordQueryActivity extends BaseActivity {

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public static final String f306an = App.get().getBASE_URL_APP();
    public TextView aa;
    public TextView ab;
    public TextView ac;
    public View ae;
    public RecyclerView af;
    public LinearLayout ag;
    public i ah;
    public final List ai = new ArrayList();
    public int aj = 0;
    public int ak = 1;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public boolean f307al = false;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public boolean f308am = true;
    public ImageView z;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            LinearLayoutManager layoutManager;
            super.onScrolled(recyclerView, i, i2);
            if (i2 <= 0 || (layoutManager = recyclerView.getLayoutManager()) == null) {
                return;
            }
            int itemCount = layoutManager.getItemCount();
            int iFindLastVisibleItemPosition = layoutManager.findLastVisibleItemPosition();
            if (RecordQueryActivity.this.f307al || !RecordQueryActivity.this.f308am || iFindLastVisibleItemPosition < itemCount - 5) {
                return;
            }
            RecordQueryActivity.this.ab();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecordQueryActivity.this.finish();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecordQueryActivity.this.af(1);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecordQueryActivity.this.af(0);
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecordQueryActivity.this.af(2);
        }
    }

    public class f implements y0.a {
        public f() {
        }

        @Override // y0.a
        public void a(String str) {
            RecordQueryActivity.this.f307al = false;
            RecordQueryActivity.this.ak--;
            q0.j jVarC = q0.j.c();
            if (TextUtils.isEmpty(str)) {
                str = "获取充值记录失败";
            }
            jVarC.f(str);
            if (RecordQueryActivity.this.ai.isEmpty()) {
                RecordQueryActivity.this.ad();
            } else {
                RecordQueryActivity.this.ae();
            }
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            RecordQueryActivity.this.f307al = false;
            String strB = dVar.b();
            int size = RecordQueryActivity.this.ai.size();
            RecordQueryActivity.this.y(strB);
            if (RecordQueryActivity.this.ai.size() - size < 50) {
                RecordQueryActivity.this.f308am = false;
            }
        }
    }

    public class g implements y0.a {
        public g() {
        }

        @Override // y0.a
        public void a(String str) {
            RecordQueryActivity.this.f307al = false;
            RecordQueryActivity.this.ak--;
            q0.j jVarC = q0.j.c();
            if (TextUtils.isEmpty(str)) {
                str = "获取退款记录失败";
            }
            jVarC.f(str);
            if (RecordQueryActivity.this.ai.isEmpty()) {
                RecordQueryActivity.this.ad();
            } else {
                RecordQueryActivity.this.ae();
            }
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            RecordQueryActivity.this.f307al = false;
            String strB = dVar.b();
            int size = RecordQueryActivity.this.ai.size();
            RecordQueryActivity.this.z(strB);
            if (RecordQueryActivity.this.ai.size() - size < 50) {
                RecordQueryActivity.this.f308am = false;
            }
        }
    }

    public class h implements y0.a {
        public h() {
        }

        @Override // y0.a
        public void a(String str) {
            RecordQueryActivity.this.f307al = false;
            RecordQueryActivity.this.ak--;
            q0.j jVarC = q0.j.c();
            if (TextUtils.isEmpty(str)) {
                str = "获取消费记录失败";
            }
            jVarC.f(str);
            if (RecordQueryActivity.this.ai.isEmpty()) {
                RecordQueryActivity.this.ad();
            } else {
                RecordQueryActivity.this.ae();
            }
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            RecordQueryActivity.this.f307al = false;
            String strB = dVar.b();
            int size = RecordQueryActivity.this.ai.size();
            RecordQueryActivity.this.x(strB);
            if (RecordQueryActivity.this.ai.size() - size < 50) {
                RecordQueryActivity.this.f308am = false;
            }
        }
    }

    public static class i extends RecyclerView.Adapter {
        public final List e;

        public class a extends RecyclerView.ViewHolder {
            public TextView d;
            public TextView e;
            public TextView f;
            public TextView g;
            public TextView h;
            public TextView i;
            public TextView j;

            public a(View view) {
                super(view);
                this.d = (TextView) view.findViewById(ao.e.d3);
                this.e = (TextView) view.findViewById(ao.e.g3);
                this.f = (TextView) view.findViewById(ao.e.G1);
                this.g = (TextView) view.findViewById(ao.e.Z1);
                this.h = (TextView) view.findViewById(ao.e.l1);
                this.i = (TextView) view.findViewById(ao.e.N1);
                this.j = (TextView) view.findViewById(ao.e.K1);
            }
        }

        public i(List list) {
            this.e = list;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(a aVar, int i) {
            j jVar = (j) this.e.get(i);
            String str = jVar.b;
            if (str != null) {
                String str2 = "消费";
                if (str.contains("消费")) {
                    if (!TextUtils.isEmpty(jVar.c)) {
                        str2 = "消费 (" + jVar.c + ")";
                    }
                    aVar.e.setText(str2);
                    aVar.h.setText(jVar.d);
                    aVar.h.setTextColor(((RecyclerView.ViewHolder) aVar).itemView.getContext().getResources().getColor(ao.c.a));
                    aVar.d.setText(jVar.a);
                    if (TextUtils.isEmpty(jVar.g)) {
                        aVar.f.setVisibility(8);
                    } else {
                        aVar.f.setText(jVar.g);
                        aVar.f.setVisibility(0);
                    }
                    aVar.g.setVisibility(8);
                    aVar.i.setVisibility(8);
                    aVar.j.setVisibility(8);
                    return;
                }
            }
            String str3 = jVar.b;
            if (str3 != null && str3.contains("充值")) {
                aVar.e.setText(jVar.b);
                aVar.h.setText(jVar.d);
                try {
                    aVar.h.setTextColor(((RecyclerView.ViewHolder) aVar).itemView.getContext().getResources().getColor(ao.c.f));
                } catch (Exception unused) {
                    aVar.h.setTextColor(-11346283);
                }
                aVar.d.setText(jVar.a);
                if (TextUtils.isEmpty(jVar.h)) {
                    aVar.g.setVisibility(8);
                    aVar.f.setVisibility(8);
                } else {
                    aVar.g.setText(jVar.h);
                    aVar.g.setVisibility(0);
                    aVar.f.setVisibility(8);
                }
                aVar.i.setVisibility(8);
                aVar.j.setVisibility(8);
                return;
            }
            String str4 = jVar.b;
            if (str4 != null && str4.contains("退款")) {
                aVar.e.setText("退款");
                aVar.h.setText(jVar.d);
                try {
                    aVar.h.setTextColor(((RecyclerView.ViewHolder) aVar).itemView.getContext().getResources().getColor(ao.c.j));
                } catch (Exception unused2) {
                    aVar.h.setTextColor(-1179648);
                }
                aVar.d.setText(jVar.a);
                if (TextUtils.isEmpty(jVar.f)) {
                    aVar.f.setVisibility(8);
                } else {
                    aVar.f.setText(jVar.f);
                    aVar.f.setVisibility(0);
                }
                aVar.g.setVisibility(8);
                aVar.i.setVisibility(8);
                aVar.j.setVisibility(8);
                return;
            }
            aVar.e.setText(jVar.b);
            aVar.h.setText(jVar.d);
            aVar.d.setText(jVar.a);
            aVar.f.setVisibility(8);
            aVar.i.setVisibility(0);
            TextView textView = aVar.i;
            StringBuilder sb = new StringBuilder();
            sb.append("设备类型：");
            sb.append(TextUtils.isEmpty(jVar.e) ? "--" : jVar.e);
            textView.setText(sb.toString());
            aVar.j.setVisibility(0);
            TextView textView2 = aVar.j;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("设备编号：");
            sb2.append(TextUtils.isEmpty(jVar.f) ? "--" : jVar.f);
            textView2.setText(sb2.toString());
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(ao.f.f97bn, viewGroup, false));
        }

        public int getItemCount() {
            return this.e.size();
        }
    }

    public static class j {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;

        public j() {
        }
    }

    public final void ab() {
        if (!this.f308am || this.f307al) {
            return;
        }
        this.ak++;
        int i2 = this.aj;
        if (i2 == 0) {
            t(false);
        } else if (i2 == 1) {
            u(false);
        } else if (i2 == 2) {
            v(false);
        }
    }

    public final void ac(int i2) {
        if (i2 == 0) {
            t(true);
            return;
        }
        if (i2 == 1) {
            u(true);
        } else {
            if (i2 == 2) {
                v(true);
                return;
            }
            this.ai.clear();
            this.ah.notifyDataSetChanged();
            ad();
        }
    }

    public final void ad() {
        this.af.setVisibility(8);
        this.ag.setVisibility(0);
    }

    public final void ae() {
        this.af.setVisibility(0);
        this.ag.setVisibility(8);
    }

    public final void af(int i2) {
        this.aj = i2;
        this.ak = 1;
        this.f308am = true;
        ag();
        ac(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ag() {
        this.aa.setTextColor(getResources().getColor(ao.c.n));
        this.ab.setTextColor(getResources().getColor(ao.c.n));
        this.ac.setTextColor(getResources().getColor(ao.c.n));
        int i2 = this.aj;
        if (i2 == 0) {
            this.ab.setTextColor(getResources().getColor(ao.c.a));
        } else if (i2 == 1) {
            this.aa.setTextColor(getResources().getColor(ao.c.a));
        } else if (i2 == 2) {
            this.ac.setTextColor(getResources().getColor(ao.c.a));
        }
        int width = getWindowManager().getDefaultDisplay().getWidth() / 3;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.ae.getLayoutParams();
        layoutParams.width = width;
        layoutParams.setMargins(width * this.aj, 0, 0, 0);
        this.ae.setLayoutParams(layoutParams);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        ac(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.u);
        this.z = (ImageView) findViewById(ao.e.n);
        this.aa = (TextView) findViewById(ao.e.W0);
        this.ab = (TextView) findViewById(ao.e.U0);
        this.ac = (TextView) findViewById(ao.e.X0);
        this.ae = findViewById(ao.e.V0);
        this.af = findViewById(ao.e.A0);
        this.ag = (LinearLayout) findViewById(ao.e.f21ao);
        this.af.setLayoutManager(new LinearLayoutManager(this));
        i iVar = new i(this.ai);
        this.ah = iVar;
        this.af.setAdapter(iVar);
        this.af.addOnScrollListener(new a());
    }

    public final String q() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -2);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        return simpleDateFormat.format(calendar.getTime());
    }

    public final String r() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        return simpleDateFormat.format(new Date());
    }

    public final String s() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd 23:59:59", Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        return simpleDateFormat.format(new Date());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public final void t(boolean z) {
        if (this.f307al) {
            return;
        }
        if (App.get().getUserinfoBean() == null) {
            q0.j.c().f("未获取到账户信息，请先登录");
            ad();
            return;
        }
        String strB = q0.i.a().b("ispId");
        String strB2 = q0.i.a().b("accId");
        int i2 = Integer.parseInt(strB);
        int i3 = Integer.parseInt(strB2);
        String strR = r();
        String strQ = q();
        if (z) {
            this.ak = 1;
            this.ai.clear();
            this.ah.notifyDataSetChanged();
        }
        this.f307al = true;
        ad();
        w0.a.q().ah(f306an + "/getRptAccXf", "").f("ispId", i2).f("accId", i3).h("beginDt", strQ).h("endDt", strR).f("xfStatusId", -1).f("curPage", this.ak).f("limitNum", 50).ad(new h());
    }

    public final void u(boolean z) {
        if (this.f307al) {
            return;
        }
        if (App.get().getUserinfoBean() == null) {
            q0.j.c().f("未获取到账户信息，请先登录");
            ad();
            return;
        }
        String strB = q0.i.a().b("ispId");
        String strB2 = q0.i.a().b("accId");
        int i2 = Integer.parseInt(strB);
        int i3 = Integer.parseInt(strB2);
        String strS = s();
        String strQ = q();
        if (z) {
            this.ak = 1;
            this.ai.clear();
            this.ah.notifyDataSetChanged();
        }
        this.f307al = true;
        ad();
        w0.a.q().ah(f306an + "/getRptAccSave", "").f("ispId", i2).f("accId", i3).h("beginDt", strQ).h("endDt", strS).f("limitNum", 50).f("curPage", this.ak).ad(new f());
    }

    public final void v(boolean z) {
        if (this.f307al) {
            return;
        }
        App.get().getUserinfoBean();
        String strB = q0.i.a().b("ispId");
        String strB2 = q0.i.a().b("accId");
        int i2 = Integer.parseInt(strB);
        int i3 = Integer.parseInt(strB2);
        String strS = s();
        String strQ = q();
        if (z) {
            this.ak = 1;
            this.ai.clear();
            this.ah.notifyDataSetChanged();
        }
        this.f307al = true;
        ad();
        w0.a.q().ah(f306an + "/getRptAccDif", "").f("ispId", i2).f("accId", i3).h("beginDt", strQ).h("endDt", strS).f("limitNum", 50).f("curPage", this.ak).ad(new g());
    }

    public final String w(JSONObject jSONObject, String... strArr) {
        if (jSONObject != null && strArr != null) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    String strOptString = jSONObject.optString(str, "");
                    if (!TextUtils.isEmpty(strOptString) && !"null".equalsIgnoreCase(strOptString)) {
                        return strOptString;
                    }
                }
            }
        }
        return "";
    }

    public final void x(String str) {
        if (TextUtils.isEmpty(str) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str.trim())) {
            if (this.ai.isEmpty()) {
                ad();
                return;
            } else {
                ae();
                return;
            }
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                ad();
                return;
            }
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                j jVar = new j();
                String strOptString = jSONObject.optString("xfDt", jSONObject.optString("upDt", ""));
                jVar.a = strOptString;
                if (TextUtils.isEmpty(strOptString)) {
                    jVar.a = jSONObject.optString("createTime", "");
                }
                jVar.b = "消费";
                String strOptString2 = jSONObject.optString("xfStatusId", jSONObject.optString("xfStatus", ""));
                String strOptString3 = jSONObject.optString("xfStatusName", "");
                if (!TextUtils.isEmpty(strOptString3)) {
                    jVar.c = strOptString3;
                } else if (SdkVersion.MINI_VERSION.equals(strOptString2)) {
                    jVar.c = "已完结";
                } else if ("2".equals(strOptString2) || "0".equals(strOptString2)) {
                    jVar.c = "已撤销";
                } else {
                    jVar.c = "已完结";
                }
                try {
                    double d2 = Double.parseDouble(jSONObject.optString("xfMoney", jSONObject.optString("perMoney", jSONObject.optString("ykMoney", "0"))));
                    if (!"已撤销".equals(jVar.c) || d2 <= 0.0d) {
                        jVar.d = String.format(Locale.getDefault(), "-%.3f元", Double.valueOf(d2));
                    } else {
                        jVar.d = "-0元";
                    }
                } catch (NumberFormatException unused) {
                    jVar.d = "-0元";
                }
                jVar.f = w(jSONObject, "devMac", "devNo", "devNum", "devSn", "devCode");
                jVar.e = w(jSONObject, "devTypeName", "devType", "devName", "deviceType");
                String strW = w(jSONObject, "areaName", "devAreaName", "area", "devArea");
                if (TextUtils.isEmpty(strW)) {
                    jVar.g = "";
                } else {
                    jVar.g = strW + w(jSONObject, "devName");
                }
                this.ai.add(jVar);
            }
            this.ah.notifyDataSetChanged();
            ae();
        } catch (Exception unused2) {
            q0.j.c().f("解析消费记录失败");
            ad();
        }
    }

    public final void y(String str) {
        JSONArray jSONArray;
        if (!TextUtils.isEmpty(str) && !HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str.trim())) {
            try {
                if (!"null".equalsIgnoreCase(str.trim())) {
                    try {
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            if (jSONObject.has(cl.b)) {
                                Object obj = jSONObject.get(cl.b);
                                jSONArray = obj instanceof JSONArray ? (JSONArray) obj : obj instanceof String ? new JSONArray((String) obj) : new JSONArray(obj.toString());
                            } else {
                                jSONArray = new JSONArray(str);
                            }
                        } catch (JSONException e2) {
                            q0.j.c().f("解析充值记录失败: " + e2.getMessage());
                            ad();
                            return;
                        }
                    } catch (JSONException unused) {
                        jSONArray = new JSONArray(str);
                    }
                    if (jSONArray.length() == 0) {
                        if (this.ai.isEmpty()) {
                            ad();
                            return;
                        } else {
                            ae();
                            return;
                        }
                    }
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                        j jVar = new j();
                        jVar.a = jSONObject2.optString("saveDt", jSONObject2.optString("czDt", jSONObject2.optString("createTime", "")));
                        jVar.b = "充值 (" + jSONObject2.optString("typeName", "充值") + ")";
                        jVar.d = "+" + String.format(Locale.getDefault(), "%.3f", Double.valueOf(jSONObject2.optDouble("saveMoney", 0.0d))) + "元";
                        jVar.h = "赠送金额 ¥" + String.format(Locale.getDefault(), "%.2f", Double.valueOf(jSONObject2.optDouble("givenMoney", 0.0d)));
                        jVar.f = "";
                        jVar.e = "";
                        this.ai.add(jVar);
                    }
                    this.ah.notifyDataSetChanged();
                    ae();
                    return;
                }
            } catch (Exception e3) {
                q0.j.c().f("解析充值记录失败: " + e3.getMessage());
                ad();
                return;
            }
        }
        if (this.ai.isEmpty()) {
            ad();
        } else {
            ae();
        }
    }

    public final void z(String str) {
        if (TextUtils.isEmpty(str) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str.trim()) || "null".equalsIgnoreCase(str.trim())) {
            if (this.ai.isEmpty()) {
                ad();
                return;
            } else {
                ae();
                return;
            }
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                ad();
                return;
            }
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                j jVar = new j();
                jVar.a = jSONObject.optString("tkDt", jSONObject.optString("saveDt", jSONObject.optString("createTime", "")));
                String strOptString = jSONObject.optString("typeName", "现金退款");
                jVar.b = "退款";
                jVar.d = "+" + String.format(Locale.getDefault(), "%.3f", Double.valueOf(Math.abs(jSONObject.optDouble("saveMoney", 0.0d)))) + "元";
                jVar.f = strOptString;
                jVar.e = "";
                this.ai.add(jVar);
            }
            this.ah.notifyDataSetChanged();
            ae();
        } catch (Exception e2) {
            q0.j.c().f("解析退款记录失败: " + e2.getMessage());
            ad();
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.z.setOnClickListener(new b());
        this.aa.setOnClickListener(new c());
        this.ab.setOnClickListener(new d());
        this.ac.setOnClickListener(new e());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
    }
}
