package com.smartdigimkt.y1;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.sdk.basead.ui.guidetoclickv2.PuzzleV2G2CV2View;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class u0 implements com.smartdigimkt.i3.l {
    public final /* synthetic */ PuzzleV2G2CV2View a;

    public u0(PuzzleV2G2CV2View puzzleV2G2CV2View) {
        this.a = puzzleV2G2CV2View;
    }

    public final void a() {
    }

    public final void a(String str, Bitmap bitmap) {
        ImageView imageView = this.a.j;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
