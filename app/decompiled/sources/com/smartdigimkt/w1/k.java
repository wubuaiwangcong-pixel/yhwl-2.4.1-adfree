package com.smartdigimkt.w1;

import android.view.View;
import com.smartdigimkt.sdk.basead.ui.component.emdcardimprove.RedPacketPage;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class k implements View.OnClickListener {
    public final /* synthetic */ RedPacketPage a;

    public k(RedPacketPage redPacketPage) {
        this.a = redPacketPage;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.smartdigimkt.i2.k kVar = this.a.t;
        if (kVar != null) {
            kVar.a(14, 29);
        }
    }
}
