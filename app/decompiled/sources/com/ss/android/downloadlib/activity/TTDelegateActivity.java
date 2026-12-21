package com.ss.android.downloadlib.activity;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.bn.l;
import com.byazt.gs.n;
import com.byazt.h.qg;
import com.byazt.ky.py;
import com.byazt.mx.s;
import com.byazt.rz.fs;
import com.byazt.rz.oa;
import com.byazt.s.tj;
import com.byazt.ug.d;
import com.byazt.ug.k;
import com.byazt.vl.w;
import com.byazt.wm.DownloadInfo;
import com.byazt.xv.Downloader;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.g;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class TTDelegateActivity extends Activity {
    private static n q;
    protected Intent n = null;
    private boolean qg;
    private qg s;

    public static void n(String str, String[] strArr) {
        Intent intent = new Intent(d.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(g.y, 1);
        intent.putExtra("permission_id_key", str);
        intent.putExtra("permission_content_key", strArr);
        if (d.getContext() != null) {
            d.getContext().startActivity(intent);
        }
    }

    public static void qg(String str, com.byazt.h.n nVar) {
        Intent intentS = s(nVar);
        intentS.addFlags(268435456);
        intentS.putExtra(g.y, 11);
        intentS.putExtra(bv.o, str);
        if (d.getContext() != null) {
            d.getContext().startActivity(intentS);
        }
    }

    private static Intent s(@NonNull com.byazt.h.n nVar) {
        return new Intent(d.getContext(), (Class<?>) TTDelegateActivity.class);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        qg();
        this.n = getIntent();
        d.qg(this);
        n();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.n = intent;
        d.qg(this);
        n();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        d.l().n(this, i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onStop() {
        qg qgVar;
        super.onStop();
        if (!this.qg || (qgVar = this.s) == null) {
            return;
        }
        DownloadInfo downloadInfoN = !TextUtils.isEmpty(qgVar.hf()) ? tj.n(d.getContext()).n(this.s.hf(), (String) null, true) : tj.n(d.getContext()).qg(this.s.n());
        if (downloadInfoN == null || downloadInfoN.getCurBytes() < downloadInfoN.getTotalBytes() || isFinishing()) {
            return;
        }
        finish();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0098  */
    private void s() {
        int iN;
        int i;
        int i2;
        String str;
        long longExtra = this.n.getLongExtra("model_id", 0L);
        String stringExtra = this.n.getStringExtra("message_text");
        String stringExtra2 = this.n.getStringExtra("positive_button_text");
        String stringExtra3 = this.n.getStringExtra("negative_button_text");
        String stringExtra4 = this.n.getStringExtra("delete_button_text");
        int intExtra = this.n.getIntExtra(g.y, 0);
        qg qgVarQ = w.n().q(longExtra);
        if (qgVarQ == null) {
            iN = -1;
            i = 0;
            i2 = 0;
        } else {
            DownloadInfo downloadInfoN = !TextUtils.isEmpty(qgVarQ.hf()) ? tj.n(d.getContext()).n(qgVarQ.hf(), (String) null, true) : tj.n(d.getContext()).qg(qgVarQ.n());
            if (downloadInfoN != null) {
                long curBytes = downloadInfoN.getCurBytes();
                long totalBytes = downloadInfoN.getTotalBytes();
                if (curBytes <= 0 || totalBytes <= 0) {
                    iN = -1;
                    i = 0;
                    i2 = 0;
                } else {
                    i2 = (int) (curBytes / 1048576);
                    i = (int) (totalBytes / 1048576);
                    iN = com.byazt.ug.tj.n(downloadInfoN.getId(), (int) ((curBytes * 100) / totalBytes));
                }
            } else {
                iN = -1;
                i = 0;
                i2 = 0;
            }
        }
        l.n nVarS = new l.n(this).n(false).n(stringExtra).qg(stringExtra2).s(stringExtra3);
        if (intExtra == 7) {
            if (com.byazt.mx.w.n() == null) {
                return;
            }
            nVarS.n(com.byazt.mx.w.n());
            nVarS.n().show();
            str = "download_percent";
        } else if (intExtra == 8) {
            if (com.byazt.mx.n.n() == null) {
                return;
            }
            nVarS.n(com.byazt.mx.n.n());
            nVarS.n().show();
            str = "apk_size";
        } else if (intExtra == 20) {
            if (s.n() == null || s.qg() == null) {
                return;
            }
            nVarS.n(s.n()).q(stringExtra4).n(s.qg());
            nVarS.n().show();
            str = "download_percent_cancel";
        } else if (intExtra != 21) {
            str = "";
        } else {
            if (com.byazt.mx.qg.n() == null || com.byazt.mx.qg.qg() == null) {
                return;
            }
            nVarS.n(com.byazt.mx.qg.n()).q(stringExtra4).n(com.byazt.mx.qg.qg());
            nVarS.n().show();
            str = "apk_size_cancel";
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.qg = true;
        this.s = qgVarQ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", str);
            jSONObject.putOpt("pause_optimise_action", "show_dialog");
            jSONObject.putOpt("download_percent", Integer.valueOf(iN));
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i2));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i));
        } catch (JSONException unused) {
        }
        if (TextUtils.equals(str, "download_percent") || TextUtils.equals(str, "apk_size")) {
            com.byazt.vj.n.n().n("pause_optimise", jSONObject, qgVarQ);
        } else if (TextUtils.equals(str, "download_percent_cancel") || TextUtils.equals(str, "apk_size_cancel")) {
            com.byazt.vj.n.n().n("pause_cancel_optimise", jSONObject, qgVarQ);
        }
    }

    public static void qg(String str, long j, String str2) {
        Intent intent = new Intent(d.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(g.y, 14);
        intent.putExtra(bv.o, str);
        intent.putExtra("model_id", j);
        intent.putExtra("market_app_id", str2);
        if (d.getContext() != null) {
            d.getContext().startActivity(intent);
        }
    }

    public static void n(String str, com.byazt.h.n nVar) {
        Intent intentS = s(nVar);
        intentS.addFlags(268435456);
        intentS.putExtra(g.y, 2);
        intentS.putExtra("open_url", str);
        if (d.getContext() != null) {
            d.getContext().startActivity(intentS);
        }
    }

    public static void n(com.byazt.h.n nVar) {
        Intent intentS = s(nVar);
        intentS.addFlags(268435456);
        intentS.putExtra(g.y, 4);
        intentS.putExtra("model_id", nVar.qg());
        if (d.getContext() != null) {
            d.getContext().startActivity(intentS);
        }
    }

    public static void qg(@NonNull com.byazt.h.n nVar) {
        n(nVar, 5, "", "", "", "");
    }

    public static void qg(@NonNull com.byazt.h.n nVar, String str, String str2, String str3) {
        n(nVar, 7, str, str2, str3, "");
    }

    public static void qg(@NonNull com.byazt.h.n nVar, String str, String str2, String str3, String str4) {
        n(nVar, 20, str, str2, str3, str4);
    }

    private void qg() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    public static void n(com.byazt.h.n nVar, n nVar2) {
        Intent intentS = s(nVar);
        intentS.addFlags(268435456);
        intentS.putExtra(g.y, 9);
        q = nVar2;
        if (d.getContext() != null) {
            d.getContext().startActivity(intentS);
        }
    }

    private void qg(final String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null && strArr.length > 0) {
            py pyVar = new py() { // from class: com.ss.android.downloadlib.activity.TTDelegateActivity.1
                public WeakReference<Activity> s;

                {
                    this.s = new WeakReference<>(TTDelegateActivity.this);
                }

                public void n() {
                    com.byazt.rz.tj.n(str);
                    com.byazt.e.s.n(this.s.get());
                }

                public void n(String str2) {
                    com.byazt.rz.tj.n(str, str2);
                    com.byazt.e.s.n(this.s.get());
                }
            };
            try {
                d.l().n(this, strArr, pyVar);
                return;
            } catch (Exception e) {
                d.a().n(e, "requestPermission");
                pyVar.n();
                return;
            }
        }
        com.byazt.e.s.n(this);
    }

    public static void n(long j) {
        Intent intent = new Intent(d.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(g.y, 10);
        intent.putExtra("app_info_id", j);
        if (d.getContext() != null) {
            d.getContext().startActivity(intent);
        }
    }

    private void qg(String str) {
        Intent intentX = oa.x(this, str);
        if (intentX == null) {
            com.byazt.e.s.n(this);
            return;
        }
        try {
            intentX.addFlags(268435456);
            intentX.putExtra("start_only_for_android", true);
            startActivity(intentX);
        } catch (Exception unused) {
        } finally {
            com.byazt.e.s.n(this);
        }
    }

    public static void n(String str, long j, String str2, @NonNull JSONObject jSONObject) {
        Intent intent = new Intent(d.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(g.y, 12);
        intent.putExtra(bv.o, str);
        intent.putExtra("model_id", j);
        intent.putExtra("param", str2);
        intent.putExtra("ext_json", jSONObject.toString());
        if (d.getContext() != null) {
            d.getContext().startActivity(intent);
        }
    }

    private void qg(long j) {
        final qg qgVarQ = w.n().q(j);
        if (qgVarQ == null) {
            com.byazt.ch.s.n().n("showOpenAppDialogInner nativeModel null");
            com.byazt.e.s.n(this);
        } else {
            d.s().qg(new com.byazt.os.qg.n(this).n("已安装完成").qg(String.format("%1$s已安装完成，是否立即打开？", TextUtils.isEmpty(qgVarQ.dg()) ? "刚刚下载的应用" : qgVarQ.dg())).s("打开").q("取消").n(false).n(oa.q(this, qgVarQ.l())).n(new com.byazt.os.qg.qg() { // from class: com.ss.android.downloadlib.activity.TTDelegateActivity.2
                public void n(DialogInterface dialogInterface) {
                    com.byazt.t.n.qg(qgVarQ);
                    TTDelegateActivity tTDelegateActivity = TTDelegateActivity.this;
                    if (tTDelegateActivity != null && !tTDelegateActivity.isFinishing()) {
                        dialogInterface.dismiss();
                    }
                    com.byazt.e.s.n(TTDelegateActivity.this);
                }

                public void qg(DialogInterface dialogInterface) {
                    com.byazt.vj.n.n().qg("market_openapp_cancel", qgVarQ);
                    TTDelegateActivity tTDelegateActivity = TTDelegateActivity.this;
                    if (tTDelegateActivity != null && !tTDelegateActivity.isFinishing()) {
                        dialogInterface.dismiss();
                    }
                    com.byazt.e.s.n(TTDelegateActivity.this);
                }

                public void s(DialogInterface dialogInterface) {
                    com.byazt.e.s.n(TTDelegateActivity.this);
                }
            }).n(2).n());
            com.byazt.vj.n.n().qg("market_openapp_window_show", qgVarQ);
        }
    }

    public static void n(String str, long j, String str2) {
        Intent intent = new Intent(d.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(g.y, 13);
        intent.putExtra(bv.o, str);
        intent.putExtra("model_id", j);
        intent.putExtra("need_comment", str2);
        if (d.getContext() != null) {
            d.getContext().startActivity(intent);
        }
    }

    public static void n(String str, long j) {
        Intent intent = new Intent(d.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(g.y, 15);
        intent.putExtra(bv.o, str);
        intent.putExtra("model_id", j);
        if (d.getContext() != null) {
            d.getContext().startActivity(intent);
        }
    }

    private void s(long j) {
        new com.byazt.su.n(this, j).show();
    }

    public static void n(@NonNull com.byazt.h.n nVar, String str) {
        n(nVar, 19, "", "", "", str);
    }

    public static void n(@NonNull com.byazt.h.n nVar, String str, String str2, String str3) {
        n(nVar, 8, str, str2, str3, "");
    }

    public static void n(@NonNull com.byazt.h.n nVar, String str, String str2, String str3, String str4) {
        n(nVar, 21, str, str2, str3, str4);
    }

    private static void n(@NonNull com.byazt.h.n nVar, int i, String str, String str2, String str3, String str4) {
        Intent intentS = s(nVar);
        intentS.addFlags(268435456);
        intentS.putExtra(g.y, i);
        if (!TextUtils.isEmpty(str2)) {
            intentS.putExtra("positive_button_text", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            intentS.putExtra("negative_button_text", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            intentS.putExtra("delete_button_text", str4);
        }
        if (!TextUtils.isEmpty(str)) {
            intentS.putExtra("message_text", str);
        }
        intentS.putExtra("model_id", nVar.qg());
        if (d.getContext() != null) {
            d.getContext().startActivity(intentS);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void n() {
        TTDelegateActivity tTDelegateActivity;
        Intent intent = this.n;
        if (intent != null) {
            switch (intent.getIntExtra(g.y, 0)) {
                case 1:
                    tTDelegateActivity = this;
                    qg(tTDelegateActivity.n.getStringExtra("permission_id_key"), tTDelegateActivity.n.getStringArrayExtra("permission_content_key"));
                    break;
                case 2:
                    tTDelegateActivity = this;
                    n(tTDelegateActivity.n.getStringExtra("open_url"));
                    break;
                case 3:
                case 6:
                case 17:
                case ConstantsAPI.COMMAND_SUBSCRIBE_MESSAGE /* 18 */:
                default:
                    tTDelegateActivity = this;
                    com.byazt.e.s.n(this);
                    break;
                case 4:
                    tTDelegateActivity = this;
                    qg(tTDelegateActivity.n.getLongExtra("model_id", 0L));
                    break;
                case 5:
                    tTDelegateActivity = this;
                    n(tTDelegateActivity.n.getLongExtra("model_id", 0L), "");
                    break;
                case 7:
                case 8:
                case 20:
                case ConstantsAPI.COMMAND_NON_TAX_PAY /* 21 */:
                    tTDelegateActivity = this;
                    s();
                    break;
                case 9:
                    tTDelegateActivity = this;
                    n nVar = q;
                    if (nVar != null) {
                        nVar.n();
                    }
                    com.byazt.e.s.n(this);
                    break;
                case 10:
                    tTDelegateActivity = this;
                    s(tTDelegateActivity.n.getLongExtra("app_info_id", 0L));
                    break;
                case 11:
                    tTDelegateActivity = this;
                    qg(tTDelegateActivity.n.getStringExtra(bv.o));
                    break;
                case 12:
                    tTDelegateActivity = this;
                    fs.n(tTDelegateActivity, this.n.getStringExtra(bv.o), this.n.getLongExtra("model_id", 0L), this.n.getStringExtra("param"), this.n.getStringExtra("ext_json"));
                    com.byazt.e.s.n(this);
                    break;
                case 13:
                    fs.n(this, this.n.getStringExtra(bv.o), this.n.getLongExtra("model_id", 0L), this.n.getStringExtra("need_comment"));
                    tTDelegateActivity = this;
                    com.byazt.e.s.n(this);
                    break;
                case 14:
                    fs.qg(this, this.n.getStringExtra(bv.o), this.n.getLongExtra("model_id", 0L), this.n.getStringExtra("market_app_id"));
                    tTDelegateActivity = this;
                    com.byazt.e.s.n(this);
                    break;
                case 15:
                    fs.n(this, this.n.getStringExtra(bv.o), this.n.getLongExtra("model_id", 0L));
                    tTDelegateActivity = this;
                    com.byazt.e.s.n(this);
                    break;
                case 16:
                    fs.n(this, this.n.getStringExtra(bv.o), this.n.getLongExtra("model_id", 0L));
                    tTDelegateActivity = this;
                    com.byazt.e.s.n(this);
                    break;
                case 19:
                    n(this.n.getLongExtra("model_id", 0L), this.n.getStringExtra("delete_button_text"));
                    tTDelegateActivity = this;
                    break;
            }
            tTDelegateActivity.n = null;
        }
    }

    private void n(long j, String str) {
        if (k.n() == null) {
            return;
        }
        qg qgVarQ = w.n().q(j);
        if (qgVarQ != null) {
            DownloadInfo downloadInfo = Downloader.getInstance(d.getContext()).getDownloadInfo(qgVarQ.um());
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("time_after_click", Long.valueOf(System.currentTimeMillis() - qgVarQ.rf()));
                jSONObject.putOpt("click_download_size", Long.valueOf(qgVarQ.dh()));
                if (downloadInfo != null) {
                    jSONObject.putOpt("download_length", Long.valueOf(downloadInfo.getCurBytes()));
                    jSONObject.putOpt("download_percent", Long.valueOf(downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()));
                    jSONObject.putOpt("download_apk_size", Long.valueOf(downloadInfo.getTotalBytes()));
                    jSONObject.putOpt("download_current_bytes", Integer.valueOf((int) (downloadInfo.getCurBytes() / 1048576)));
                    jSONObject.putOpt("download_total_bytes", Integer.valueOf((int) (downloadInfo.getTotalBytes() / 1048576)));
                }
            } catch (Exception unused) {
            }
            if (!TextUtils.isEmpty(str)) {
                com.byazt.vj.n.n().n("cancel_pause_reserve_wifi_dialog_show", jSONObject, qgVarQ);
            } else {
                com.byazt.vj.n.n().qg("pause_reserve_wifi_dialog_show", jSONObject, qgVarQ);
            }
        }
        l.n nVarN = new l.n(this).n(false).n(k.n());
        if (!TextUtils.isEmpty(str)) {
            nVarN.q(str).n(k.qg());
        }
        nVarN.n().show();
        this.qg = true;
        this.s = qgVarQ;
    }

    private void n(String str) {
        if (TextUtils.isEmpty(str)) {
            com.byazt.e.s.n(this);
            return;
        }
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.putExtra("open_url", str);
            intent.addFlags(268435456);
            if (com.byazt.f.n.s().n("fix_app_link_flag")) {
                intent.addFlags(67108864);
            }
            intent.putExtra("start_only_for_android", true);
            startActivity(intent);
        } catch (Exception unused) {
        } finally {
            com.byazt.e.s.n(this);
        }
    }
}
