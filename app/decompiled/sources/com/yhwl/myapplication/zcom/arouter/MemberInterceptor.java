package com.yhwl.myapplication.zcom.arouter;

import android.content.Context;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Interceptor;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.yhwl.myapplication.zcom.App;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Interceptor(priority = 1)
public class MemberInterceptor implements IInterceptor {
    public String[] a = null;
    public Context b = null;

    public final boolean a(String str) {
        for (String str2 : this.a) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public void init(Context context) {
        this.b = context;
        this.a = new String[]{"/distribu/account", "/distribu/add", "/distribu/bill", "/distribu/cash/apply", "/distribu/cash/info", "/distribu/cash/log", "/distribu/deposit", "/distribu/goods", "/distribu/index", "/distribu/order", "/distribu/share", "/goods/buy", "/main/sign", "/member/address", "/member/address/add", "/member/address/modify", "/member/center", "/member/chat", "/member/coupon", "/member/email", "/member/favorite", "/member/feedback", "/member/footprint", "/member/invite", "/member/invite/income", "/member/invoice", "/member/invoice/add", "/member/message", "/member/mobile", "/member/mobile/bind", "/member/mobile/untying", "/member/password", "/member/pay/password", "/member/point", "/member/pre/deposit", "/member/pre/deposit/cash", "/member/pre/deposit/cash/deltailed", "/member/pre/deposit/log", "/member/pre/deposit/pay", "/member/recharge/card", "/member/red/packet", "/member/setting", "/member/voucher", "/order/detailed", "/order/evaluate", "/order/evaluate/again", "/order/list", "/order/logistics", "/order/pay", "/order/pin/gou", "/point/point", "/point/buy", "/point/list", "/point/order", "/point/order/list", "/retreat/list", "/retreat/refund", "/retreat/refund/all", "/retreat/refund/info", "/retreat/return", "/retreat/return/deliver", "/retreat/return/info"};
    }

    public void process(Postcard postcard, InterceptorCallback interceptorCallback) {
        if (!a(postcard.getPath())) {
            interceptorCallback.onContinue(postcard);
        } else if (App.get().isMemberLogin()) {
            interceptorCallback.onContinue(postcard);
        } else {
            App.get().startMemberLogin();
        }
    }
}
