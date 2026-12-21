package u0;

import android.text.TextUtils;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.yhwl.myapplication.zcom.App;
import x0.aj;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class u {
    /* JADX WARN: Code duplicated, block: B:50:0x00dc  */
    public static boolean a(aj ajVar) {
        if (ajVar == null) {
            q0.j.c().f("支付参数为空");
            return false;
        }
        App.get();
        IWXAPI iwxapi = App.mWXApi;
        if (iwxapi == null) {
            q0.j.c().f("微信API未初始化");
            return false;
        }
        if (!iwxapi.isWXAppInstalled()) {
            q0.j.c().f("手机未安装微信客户端");
            return false;
        }
        if (TextUtils.isEmpty(ajVar.a())) {
            q0.j.c().f("支付参数appId为空");
            return false;
        }
        if (TextUtils.isEmpty(ajVar.b())) {
            q0.j.c().f("支付参数nonceStr为空");
            return false;
        }
        if (TextUtils.isEmpty(ajVar.f())) {
            q0.j.c().f("支付参数timeStamp为空");
            return false;
        }
        if (TextUtils.isEmpty(ajVar.c())) {
            q0.j.c().f("支付参数package为空");
            return false;
        }
        if (TextUtils.isEmpty(ajVar.e())) {
            q0.j.c().f("支付参数paySign为空");
            return false;
        }
        try {
            PayReq payReq = new PayReq();
            payReq.appId = ajVar.a();
            payReq.partnerId = ajVar.d();
            String strC = ajVar.c();
            if (TextUtils.isEmpty(strC)) {
                strC = null;
            } else if (strC.startsWith("PREPAY_ID:") || strC.startsWith("prepay_id=")) {
                strC = strC.substring(10);
            } else if (!strC.startsWith("wx") || strC.length() <= 20) {
                strC = null;
            }
            if (!TextUtils.isEmpty(strC) && strC.startsWith("wx")) {
                payReq.prepayId = strC;
                payReq.packageValue = "Sign=WXPay";
                payReq.nonceStr = ajVar.b();
                payReq.timeStamp = ajVar.f();
                payReq.sign = ajVar.e();
                boolean zSendReq = iwxapi.sendReq(payReq);
                if (!zSendReq) {
                    q0.j.c().f("发起支付失败");
                }
                return zSendReq;
            }
            q0.j.c().f("支付参数prepayId无效，请检查后端返回数据");
            return false;
        } catch (Exception e) {
            q0.j.c().f("发起支付异常: " + e.getMessage());
            return false;
        }
    }
}
