package com.yhwl.myapplication.zcom.arouter;

import android.content.Context;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Interceptor;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.yhwl.myapplication.zcom.App;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Interceptor(priority = 2)
public class SellerInterceptor implements IInterceptor {
    public String[] a = null;
    public Context b = null;

    private boolean a(String str) {
        for (String str2 : this.a) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public void init(Context context) {
        this.b = context;
        this.a = new String[]{"/seller/address", "/seller/chat", "/seller/deliver", "/seller/express", "/seller/index", "/seller/message", "/seller/order", "/seller/setting"};
    }

    public void process(Postcard postcard, InterceptorCallback interceptorCallback) {
        if (!a(postcard.getPath())) {
            interceptorCallback.onContinue(postcard);
        } else if (App.get().isSellerLogin()) {
            interceptorCallback.onContinue(postcard);
        } else {
            App.get().startSellerLogin();
        }
    }
}
