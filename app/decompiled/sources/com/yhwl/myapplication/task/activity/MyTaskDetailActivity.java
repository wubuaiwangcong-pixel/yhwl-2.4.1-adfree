package com.yhwl.myapplication.task.activity;

import android.app.DownloadManager;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Environment;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import ao.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.task.activity.MyTaskDetailActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.io.File;
import n0.e;
import org.json.JSONException;
import org.json.JSONObject;
import q0.j;
import u0.g;
import u0.t;
import x0.ab;
import x0.ac;
import x0.o;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/task/mydetail")
public class MyTaskDetailActivity extends BaseActivity {
    public AppCompatTextView ab;
    public AppCompatTextView ac;
    public AppCompatTextView ae;
    public AppCompatTextView af;
    public AppCompatImageView ag;
    public RelativeLayout ah;
    public RelativeLayout ai;
    public WebView aj;
    public o ak;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public ab f647al;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public h0.a f649an;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public boolean f648am = false;

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public ac f650ao = null;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public String f651ap = "";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!App.get().isLogin()) {
                App.get().startMemberLogin();
                return;
            }
            if (!MyTaskDetailActivity.this.f650ao.d()) {
                MyTaskDetailActivity.this.f649an.g(MyTaskDetailActivity.this.f650ao.a());
                return;
            }
            if (MyTaskDetailActivity.this.ak.f().indexOf("http") != -1) {
                MyTaskDetailActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(MyTaskDetailActivity.this.ak.f())));
                return;
            }
            try {
                JSONObject jSONObjectE = g.e(MyTaskDetailActivity.this.ak.f());
                WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
                req.userName = jSONObjectE.getString("oldId");
                req.path = jSONObjectE.getString("path");
                req.miniprogramType = 0;
                App.mWXApi.sendReq(req);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!App.get().isLogin()) {
                App.get().startMemberLogin();
            } else if (MyTaskDetailActivity.this.f650ao.d()) {
                App.get().start("/task/submit", "data_json", g.f(MyTaskDetailActivity.this.ak));
            } else {
                MyTaskDetailActivity.this.f649an.g(MyTaskDetailActivity.this.f650ao.a());
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MyTaskDetailActivity myTaskDetailActivity = MyTaskDetailActivity.this;
            myTaskDetailActivity.showArrowPopWindow(myTaskDetailActivity.ag);
        }
    }

    public class d implements MenuItem.OnMenuItemClickListener {
        public final /* synthetic */ WebView.HitTestResult a;

        public d(WebView.HitTestResult hitTestResult) {
            this.a = hitTestResult;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            String extra = this.a.getExtra();
            if (!URLUtil.isValidUrl(extra)) {
                j.c().f("下载失败");
                return false;
            }
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(extra));
            request.allowScanningByMediaScanner();
            request.setDestinationUri(Uri.fromFile(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "temp.jpg")));
            ((DownloadManager) MyTaskDetailActivity.this.getSystemService("download")).enqueue(request);
            j.c().f("下载成功");
            return false;
        }
    }

    public static final String ag(String str) {
        return "<html><head> <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=yes\"> <style>img{max-width: 100%; width:100%; height:auto;}</style> </head><body>" + str + "</body></html>";
    }

    public static /* synthetic */ void p(MyTaskDetailActivity myTaskDetailActivity, Boolean bool) {
        myTaskDetailActivity.getClass();
        if (bool.booleanValue()) {
            myTaskDetailActivity.f649an.n(myTaskDetailActivity.f650ao.a());
        }
    }

    public static /* synthetic */ void q(MyTaskDetailActivity myTaskDetailActivity, o oVar) {
        String str;
        myTaskDetailActivity.ak = oVar;
        myTaskDetailActivity.ai.setVisibility(0);
        myTaskDetailActivity.af.setText(myTaskDetailActivity.ak.a());
        myTaskDetailActivity.aa(myTaskDetailActivity.ak.e());
        if (myTaskDetailActivity.ak.f() == null || myTaskDetailActivity.ak.f().equals("")) {
            myTaskDetailActivity.ab.setVisibility(8);
        } else {
            myTaskDetailActivity.ab.setVisibility(0);
        }
        if (oVar.c().equals("3")) {
            myTaskDetailActivity.ae.setText("收益已发放");
            if (myTaskDetailActivity.f647al.x()) {
                myTaskDetailActivity.ac.setText("上传");
            } else {
                myTaskDetailActivity.ac.setText("任务完成");
            }
        } else if (myTaskDetailActivity.ak.g().equals(SdkVersion.MINI_VERSION)) {
            SpannableString spannableString = new SpannableString("当前状态：待提交");
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#444444")), 0, 4, 18);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#1E7E00")), 5, 8, 18);
            myTaskDetailActivity.ae.setText(spannableString);
        } else if (myTaskDetailActivity.ak.g().equals("2")) {
            SpannableString spannableString2 = new SpannableString("当前状态：审核中");
            spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#444444")), 0, 4, 18);
            spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#1E7E00")), 5, 8, 18);
            myTaskDetailActivity.ae.setText(spannableString2);
        } else if (myTaskDetailActivity.ak.g().equals("3")) {
            SpannableString spannableString3 = new SpannableString("当前状态：审核未过");
            spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#444444")), 0, 4, 18);
            spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#F60404")), 5, 9, 18);
            myTaskDetailActivity.ae.setText(spannableString3);
            myTaskDetailActivity.ag.setVisibility(0);
        } else if (myTaskDetailActivity.ak.g().equals("4") && (myTaskDetailActivity.ak.c().equals(SdkVersion.MINI_VERSION) || myTaskDetailActivity.ak.c().equals("2"))) {
            if (myTaskDetailActivity.ak.d().equals(SdkVersion.MINI_VERSION) || myTaskDetailActivity.ak.d().equals("2")) {
                str = "（1天）";
            } else if (myTaskDetailActivity.ak.d().equals("3")) {
                str = "(下个工作日)";
            } else if (myTaskDetailActivity.ak.d().equals("4")) {
                str = "(一周)";
            } else if (myTaskDetailActivity.ak.d().equals("5")) {
                str = "(次月)";
            } else if (myTaskDetailActivity.ak.d().equals("6")) {
                str = "(30天)";
            } else {
                str = myTaskDetailActivity.ak.d().equals("7") ? "(每月10号)" : "（一周）";
            }
            String str2 = "收益结算等待" + str;
            SpannableString spannableString4 = new SpannableString(str2);
            spannableString4.setSpan(new ForegroundColorSpan(Color.parseColor("#444444")), 0, 5, 18);
            spannableString4.setSpan(new ForegroundColorSpan(Color.parseColor("#F60404")), 6, str2.length(), 18);
            myTaskDetailActivity.ae.setText(spannableString4);
        }
        if (myTaskDetailActivity.f648am) {
            App.get().start("/task/submit", "data_json", g.f(myTaskDetailActivity.ak));
            myTaskDetailActivity.f648am = false;
        }
    }

    public static /* synthetic */ void v(e eVar) {
        if (eVar.a() != 1 && eVar.a() == 2) {
            j.c().f(eVar.b());
        }
    }

    public static /* synthetic */ void w(MyTaskDetailActivity myTaskDetailActivity, String str) {
        myTaskDetailActivity.f648am = true;
        myTaskDetailActivity.f650ao.f(true);
        myTaskDetailActivity.f649an.n(myTaskDetailActivity.f650ao.a());
    }

    public static /* synthetic */ void x(MyTaskDetailActivity myTaskDetailActivity, ab abVar) {
        myTaskDetailActivity.f647al = abVar;
        myTaskDetailActivity.af.setText(abVar.s());
        myTaskDetailActivity.aa(myTaskDetailActivity.f647al.n());
        if (myTaskDetailActivity.f647al.u() == null || myTaskDetailActivity.f647al.u().equals("")) {
            myTaskDetailActivity.ab.setVisibility(8);
        } else {
            myTaskDetailActivity.ab.setVisibility(0);
        }
    }

    public final void aa(String str) {
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase();
        if (!lowerCase.contains("<html") && !lowerCase.contains("<!doctype")) {
            str = ag(str);
        }
        this.aj.loadDataWithBaseURL(null, str, "text/html", "UTF-8", null);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.f650ao = t.a(this.f651ap) ? new ac() : (ac) g.d(this.f651ap, ac.class);
        this.f649an = j(h0.a.class);
        if (this.f650ao.b().intValue() == 1) {
            this.ac.setVisibility(8);
            this.ab.setVisibility(8);
        }
        if (!this.f650ao.d()) {
            this.f649an.m(this.f650ao.a());
        } else if (this.f650ao.c()) {
            this.f649an.o(this.f650ao.a());
        } else {
            this.f649an.n(this.f650ao.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.ag);
        this.af = findViewById(ao.e.b3);
        this.ab = findViewById(ao.e.B1);
        this.ac = findViewById(ao.e.Y2);
        this.ae = findViewById(ao.e.X2);
        this.ah = (RelativeLayout) findViewById(ao.e.K);
        this.ag = findViewById(ao.e.f49bt);
        this.ai = (RelativeLayout) findViewById(ao.e.K0);
        WebView webView = (WebView) findViewById(ao.e.y3);
        this.aj = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.aj.getSettings().setLoadWithOverviewMode(true);
        this.aj.getSettings().setUseWideViewPort(true);
        this.aj.loadUrl("javascript:(function(){var images = document.getElementsByTagName('img');for (var i = 0; i < images.length; i++) {images[i].style.display = 'block';images[i].style.margin = '0 auto';images[i].style.maxWidth = '100%';images[i].style.height = 'auto';}})()");
        registerForContextMenu(this.aj);
        r();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        LiveEventBus.get("login_wx", Boolean.TYPE).observe(this, new Observer() { // from class: f0.e
            public final void onChanged(Object obj) {
                MyTaskDetailActivity.p(this.a, (Boolean) obj);
            }
        });
        this.ab.setOnClickListener(new a());
        this.ac.setOnClickListener(new b());
        this.ag.setOnClickListener(new c());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.f649an.h().observe(this, new Observer() { // from class: f0.a
            public final void onChanged(Object obj) {
                MyTaskDetailActivity.w(this.a, (String) obj);
            }
        });
        this.f649an.j().observe(this, new Observer() { // from class: f0.b
            public final void onChanged(Object obj) {
                MyTaskDetailActivity.q(this.a, (x0.o) obj);
            }
        });
        this.f649an.i().observe(this, new Observer() { // from class: f0.c
            public final void onChanged(Object obj) {
                MyTaskDetailActivity.x(this.a, (ab) obj);
            }
        });
        this.f649an.a().observe(this, new Observer() { // from class: f0.d
            public final void onChanged(Object obj) {
                MyTaskDetailActivity.v((n0.e) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super/*android.app.Activity*/.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        WebView.HitTestResult hitTestResult = this.aj.getHitTestResult();
        if (hitTestResult.getType() == 5 || hitTestResult.getType() == 8) {
            contextMenu.setHeaderTitle("网页中下载图片");
            contextMenu.add(0, 1, 0, "点击保存").setOnMenuItemClickListener(new d(hitTestResult));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showArrowPopWindow(View view) {
        View viewInflate = LayoutInflater.from(this).inflate(f.f77ao, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        viewInflate.findViewById(ao.e.I2).setText("上传图片不符合规范,请按照要求重新做任务留好证据，再点击 修改上传!");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        popupWindow.showAtLocation(view, 0, iArr[0] - 500, iArr[1] - 300);
    }
}
