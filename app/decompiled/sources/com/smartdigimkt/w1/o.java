package com.smartdigimkt.w1;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.sdk.basead.ui.component.emdcardimprove.SecondEndCardView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class o implements com.smartdigimkt.i3.l {
    public final /* synthetic */ SecondEndCardView a;

    public o(SecondEndCardView secondEndCardView) {
        this.a = secondEndCardView;
    }

    public final void a() {
    }

    public final void a(String str, Bitmap bitmap) {
        ImageView imageView = this.a.c;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
