package com.smartdigimkt.sdk.basead.ui.component;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.smartdigimkt.a3.a;
import com.smartdigimkt.b3.c;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class LargeCTAButtonLayout extends CTAButtonLayout {
    public LargeCTAButtonLayout(Context context) {
        this(context, null);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.component.CTAButtonLayout
    public final int a(c cVar, a aVar, boolean z) {
        return 2;
    }

    public LargeCTAButtonLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LargeCTAButtonLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
