package com.yhwl.myapplication.zcom.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class FixedViewPager extends ViewPager {
    public boolean b;

    public FixedViewPager(Context context) {
        super(context);
        this.b = false;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.b && super.onInterceptTouchEvent(motionEvent);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.b && super.onTouchEvent(motionEvent);
    }

    public void setScanScroll(boolean z) {
        this.b = z;
    }

    public FixedViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = false;
    }
}
