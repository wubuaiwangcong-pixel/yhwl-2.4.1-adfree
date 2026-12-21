package com.yhwl.myapplication.main.activity;

import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import bz.ak;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.main.activity.ReportActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import com.yhwl.scan.OnScanCancelListener;
import com.yhwl.scan.OnScanSuccessListener;
import com.yhwl.scan.ScanStarter;
import java.util.ArrayList;
import q0.j;
import x0.ae;
import x0.am;
import x0.an;
import x0.y;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/service/report")
public class ReportActivity extends BaseActivity {
    public GridView ab;
    public AppCompatTextView ac;
    public AppCompatTextView ae;
    public AppCompatEditText af;
    public AppCompatTextView ag;
    public AppCompatTextView ah;
    public b0.b ai;
    public ae aj;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public ak f315al;
    public ArrayList ak = new ArrayList();

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public an f316am = null;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public String f317an = "";

    public class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: com.yhwl.myapplication.main.activity.ReportActivity$a$a, reason: collision with other inner class name */
        public class RunnableC0034a implements Runnable {
            public RunnableC0034a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ReportActivity.this.f315al.notifyDataSetChanged();
            }
        }

        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            ReportActivity.this.f315al.a(i);
            ReportActivity reportActivity = ReportActivity.this;
            reportActivity.f317an = ((y) reportActivity.ak.get(i)).a();
            new Handler().postDelayed(new RunnableC0034a(), 500L);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ReportActivity.this.aj();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ReportActivity.this.ae.getText().toString().equals("当前未获取到故障设备")) {
                j.c().f("请扫描设备码获取设备名称");
                return;
            }
            String str = ReportActivity.this.af.getText().toString() + "\n 手机号:" + ReportActivity.this.aj.h();
            ReportActivity reportActivity = ReportActivity.this;
            reportActivity.ai.as(reportActivity.aj.k().toString(), ReportActivity.this.aj.b().toString(), ReportActivity.this.f316am.d(), ReportActivity.this.f317an, str);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/service/reportlist");
        }
    }

    public class e implements OnScanCancelListener {
        public e() {
        }

        @Override // com.yhwl.scan.OnScanCancelListener
        public void onCancel() {
            Log.d("MainHomeFragment", "Scan cancelled");
        }
    }

    public class f implements OnScanSuccessListener {
        public f() {
        }

        @Override // com.yhwl.scan.OnScanSuccessListener
        public void onSuccess(String str) {
            if (!str.contains("name=")) {
                j.c().f("请扫码正确的设备码");
                return;
            }
            String strSubstring = str.substring(str.indexOf("name=") + 5);
            Log.d("MainHomeFragment", "Extracted device ID: " + strSubstring);
            ReportActivity reportActivity = ReportActivity.this;
            reportActivity.ai.ag(reportActivity.aj.k().toString(), strSubstring);
        }
    }

    private void ak() {
        ScanStarter.with(this).onSuccess(new f()).onCancel(new e()).open();
    }

    public static /* synthetic */ void p(ReportActivity reportActivity, an anVar) {
        reportActivity.f316am = anVar;
        reportActivity.ae.setText(anVar.e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void v(ReportActivity reportActivity, am amVar) {
        reportActivity.getClass();
        if (amVar.a().intValue() != 0) {
            j.c().f(amVar.b());
        } else {
            j.c().f("上报成功");
            reportActivity.finish();
        }
    }

    public static /* synthetic */ void w(ReportActivity reportActivity, ArrayList arrayList) {
        reportActivity.ak.clear();
        reportActivity.ak.addAll(arrayList);
        reportActivity.f315al.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void aj() {
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") != 0) {
            requestPermissions(new String[]{"android.permission.CAMERA"}, 100);
        } else {
            ak();
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        r();
        this.ai = j(b0.b.class);
        ae userinfoBean = App.get().getUserinfoBean();
        this.aj = userinfoBean;
        this.ai.q(userinfoBean.k().toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.w);
        this.ab = (GridView) findViewById(ao.e.be);
        this.ac = findViewById(ao.e.S2);
        this.ae = findViewById(ao.e.J1);
        this.af = findViewById(ao.e.u3);
        this.ah = findViewById(ao.e.Y2);
        this.ag = findViewById(ao.e.o3);
        ak akVar = new ak(this, this.ak);
        this.f315al = akVar;
        this.ab.setAdapter((ListAdapter) akVar);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ab.setOnItemClickListener(new a());
        this.ac.setOnClickListener(new b());
        this.ah.setOnClickListener(new c());
        this.ag.setOnClickListener(new d());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.ai.am().observe(this, new Observer() { // from class: bu.at
            public final void onChanged(Object obj) {
                ReportActivity.p(this.a, (x0.an) obj);
            }
        });
        this.ai.z().observe(this, new Observer() { // from class: bu.au
            public final void onChanged(Object obj) {
                ReportActivity.w(this.a, (ArrayList) obj);
            }
        });
        this.ai.aq().observe(this, new Observer() { // from class: bu.av
            public final void onChanged(Object obj) {
                ReportActivity.v(this.a, (x0.am) obj);
            }
        });
        this.ai.a().observe(this, new Observer() { // from class: bu.aw
            public final void onChanged(Object obj) {
                q0.j.c().f(((n0.e) obj).b());
            }
        });
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 100) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            j.c().f("需要相机权限才能扫码");
        } else {
            ak();
        }
    }
}
