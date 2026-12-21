package com.yhwl.myapplication.main.activity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.VideoView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.Observer;
import ao.e;
import ao.h;
import b0.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.main.activity.HuaWeiAuthActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import okhttp3.HttpUrl;
import q0.i;
import q0.j;
import u0.g;
import x0.ae;
import x0.d;
import x0.r;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/huawei/auth")
public class HuaWeiAuthActivity extends BaseActivity {
    public static final String ah = App.get().getBASE_URL_APP();
    public Button L;
    public LinearLayoutCompat M;
    public FrameLayout N;
    public FrameLayout O;
    public VideoView P;
    public ImageView Q;
    public AppCompatEditText ab;
    public AppCompatTextView ac;
    public AppCompatTextView ae;
    public AppCompatTextView af;
    public f ag;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean zIsEmpty = TextUtils.isEmpty(editable.toString().trim());
            HuaWeiAuthActivity.this.ac.setEnabled(!zIsEmpty);
            HuaWeiAuthActivity.this.ac.setAlpha(zIsEmpty ? 0.5f : 1.0f);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class b implements y0.a {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // y0.a
        public void a(String str) {
            j.c().f(str);
        }

        @Override // y0.a
        public void b(String str, d dVar) {
            try {
                r rVar = (r) g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), r.class);
                if (rVar != null) {
                    if (rVar.a().intValue() != -1 && rVar.a().intValue() != Integer.parseInt(this.a)) {
                        i.a().d("ispId", String.valueOf(rVar.b()));
                        i.a().d("accId", String.valueOf(rVar.a()));
                    }
                    j.c().f("授权成功");
                    j.c().f("授权成功");
                    HuaWeiAuthActivity.this.ah(true);
                    HuaWeiAuthActivity.this.ag.ah();
                    LiveEventBus.get("update_SYSPARAM", Boolean.TYPE).post(Boolean.TRUE);
                }
            } catch (Exception e) {
                j.c().f(e.getMessage());
            }
        }
    }

    public static /* synthetic */ void ad(HuaWeiAuthActivity huaWeiAuthActivity, int i, int i2) {
        int width = huaWeiAuthActivity.O.getWidth();
        if (width <= 0) {
            width = huaWeiAuthActivity.getResources().getDisplayMetrics().widthPixels - huaWeiAuthActivity.ae(32);
        }
        int iRound = (int) Math.round(((double) width) * (((double) i) / ((double) i2)));
        int i3 = (int) (huaWeiAuthActivity.getResources().getDisplayMetrics().heightPixels * 0.8f);
        if (iRound > i3) {
            iRound = i3;
        }
        Log.d("HuaWeiAuthActivity", "resize: containerW=" + width + " video=" + i2 + "x" + i + " → targetH=" + iRound + " (max=" + i3 + ")");
        ViewGroup.LayoutParams layoutParams = huaWeiAuthActivity.O.getLayoutParams();
        layoutParams.height = iRound;
        huaWeiAuthActivity.O.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ boolean p(HuaWeiAuthActivity huaWeiAuthActivity, MediaPlayer mediaPlayer, int i, int i2) {
        huaWeiAuthActivity.getClass();
        Log.e("HuaWeiAuthActivity", "video error: what=" + i + ", extra=" + i2);
        j.c().f("视频播放失败，请稍后再试");
        huaWeiAuthActivity.aq();
        return true;
    }

    public static /* synthetic */ void q(HuaWeiAuthActivity huaWeiAuthActivity, MediaPlayer mediaPlayer) {
        huaWeiAuthActivity.getClass();
        int videoWidth = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        Log.d("HuaWeiAuthActivity", "onPrepared: videoW=" + videoWidth + " videoH=" + videoHeight + " duration=" + mediaPlayer.getDuration());
        if (videoWidth <= 0 || videoHeight <= 0) {
            return;
        }
        huaWeiAuthActivity.ar(videoWidth, videoHeight);
    }

    public static /* synthetic */ void w(HuaWeiAuthActivity huaWeiAuthActivity, View view) {
        String strTrim = huaWeiAuthActivity.ab.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            j.c().f("请输入授权码");
        } else {
            huaWeiAuthActivity.ad(strTrim);
        }
    }

    public static /* synthetic */ void x(HuaWeiAuthActivity huaWeiAuthActivity) {
        huaWeiAuthActivity.aw();
        i.a().d("hw_auth_video_shown", SdkVersion.MINI_VERSION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void y(HuaWeiAuthActivity huaWeiAuthActivity, ae aeVar) {
        huaWeiAuthActivity.getClass();
        App.get().setUserinfoBean(aeVar);
        LiveEventBus.get("get_userinfo_ok", Boolean.TYPE).post(Boolean.TRUE);
        huaWeiAuthActivity.finish();
    }

    public final int ae(int i) {
        return (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void ah(boolean z) {
        if (!z) {
            this.af.setText("当前状态：未绑定");
            this.af.setTextColor(-6710887);
            this.ab.setVisibility(0);
            this.ac.setVisibility(0);
            this.ae.setVisibility(0);
            this.M.setVisibility(0);
            return;
        }
        this.af.setText("当前状态：已绑定");
        this.af.setTextColor(-14247951);
        this.ab.setText("");
        this.ab.setVisibility(8);
        this.ac.setVisibility(8);
        this.ae.setVisibility(8);
        this.M.setVisibility(8);
    }

    public final void aq() {
        this.P.stopPlayback();
        this.N.setVisibility(8);
    }

    public final void ar(final int i, final int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.O.post(new Runnable() { // from class: ar.b
            @Override // java.lang.Runnable
            public final void run() {
                HuaWeiAuthActivity.ad(this.b, i2, i);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void as() {
        this.P.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" + h.a));
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(this.P);
        mediaController.setMediaPlayer(this.P);
        this.P.setMediaController(mediaController);
        this.P.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: bu.s
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                HuaWeiAuthActivity.q(this.b, mediaPlayer);
            }
        });
        this.P.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: bu.t
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                this.b.aq();
            }
        });
        this.P.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: bu.u
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                return HuaWeiAuthActivity.p(this.b, mediaPlayer, i, i2);
            }
        });
        this.Q.setOnClickListener(new View.OnClickListener() { // from class: ar.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.b.aq();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void aw() {
        this.N.setVisibility(0);
        this.P.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" + h.a));
        this.P.start();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.ag = j(f.class);
        if (!SdkVersion.MINI_VERSION.equals(i.a().b("hw_auth_video_shown"))) {
            this.N.postDelayed(new Runnable() { // from class: ar.e
                @Override // java.lang.Runnable
                public final void run() {
                    HuaWeiAuthActivity.x(this.b);
                }
            }, 300L);
        }
        this.M.setOnClickListener(new View.OnClickListener() { // from class: ar.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.b.aw();
            }
        });
        this.ae.setOnClickListener(new View.OnClickListener() { // from class: ar.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HuaWeiAuthActivity.ab(this.b, view);
            }
        });
        this.ac.setOnClickListener(new View.OnClickListener() { // from class: ar.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HuaWeiAuthActivity.w(this.b, view);
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.g);
        this.ab = findViewById(e.f24ar);
        this.ac = findViewById(e.u1);
        this.ae = findViewById(e.x2);
        this.af = findViewById(e.X2);
        this.L = (Button) findViewById(e.f42bm);
        this.M = findViewById(e.f57g0);
        this.N = (FrameLayout) findViewById(e.f32az);
        this.O = (FrameLayout) findViewById(e.f31ay);
        this.P = (VideoView) findViewById(e.v3);
        this.Q = (ImageView) findViewById(e.f44bo);
        this.ab.addTextChangedListener(new a());
        this.ac.setEnabled(false);
        this.ac.setAlpha(0.5f);
        as();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.L.setOnClickListener(new View.OnClickListener() { // from class: ar.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.b.finish();
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.ag.ai().observe(this, new Observer() { // from class: ar.i
            public final void onChanged(Object obj) {
                HuaWeiAuthActivity.y(this.a, (x0.ae) obj);
            }
        });
    }

    public void onPause() {
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
        VideoView videoView = this.P;
        if (videoView == null || !videoView.isPlaying()) {
            return;
        }
        this.P.pause();
    }

    public void onStop() {
        super.onStop();
        VideoView videoView = this.P;
        if (videoView != null) {
            videoView.stopPlayback();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ab(HuaWeiAuthActivity huaWeiAuthActivity, View view) {
        ClipboardManager clipboardManager = (ClipboardManager) huaWeiAuthActivity.getSystemService("clipboard");
        if (clipboardManager == null || clipboardManager.getPrimaryClip() == null) {
            j.c().f("剪贴板为空");
            return;
        }
        ClipData.Item itemAt = clipboardManager.getPrimaryClip().getItemAt(0);
        if (itemAt == null || itemAt.getText() == null) {
            j.c().f("剪贴板内容为空");
            return;
        }
        String strTrim = itemAt.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            j.c().f("剪贴板内容为空");
            return;
        }
        huaWeiAuthActivity.ab.setText(strTrim);
        huaWeiAuthActivity.ab.setSelection(strTrim.length());
        j.c().f("已粘贴");
    }

    public final void ad(String str) {
        String strU = w0.a.q().u();
        String strB = i.a().b("ispId");
        String strB2 = i.a().b("accId");
        w0.a.q().ah(ah + "/authWeCatByHuaWei", "").h(cl.g, str).h("appid", App.APP_ID).g("accTel", Long.parseLong(strU)).f("ispId", Integer.parseInt(strB)).f("accId", Integer.parseInt(strB2)).ad(new b(strB2));
        j.c().f("绑定请求已提交");
    }
}
