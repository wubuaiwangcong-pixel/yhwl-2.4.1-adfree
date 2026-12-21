package com.smartdigimkt.sdk.basead.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.smartdigimkt.r4.k;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class FeedbackTextView extends AutoResizeTextView {
    public FeedbackTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackgroundResource(k.a(context, "myoffer_bg_feedback_textview", "drawable"));
    }
}
