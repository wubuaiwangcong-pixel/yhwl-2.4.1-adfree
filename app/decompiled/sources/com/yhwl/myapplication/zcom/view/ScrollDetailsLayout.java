package com.yhwl.myapplication.zcom.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ScrollDetailsLayout extends LinearLayout {
    public int b;
    public int c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public boolean k;
    public View l;
    public View m;
    public View n;
    public Scroller o;
    public VelocityTracker p;
    public a r;

    public enum a {
        UPSTAIRS,
        DOWNSTAIRS
    }

    public interface b {
    }

    public ScrollDetailsLayout(Context context) {
        this(context, null);
    }

    private View getCurrentTargetView() {
        return this.r == a.UPSTAIRS ? this.l : this.m;
    }

    public final void a(MotionEvent motionEvent) {
        if ((this.r != a.UPSTAIRS || motionEvent.getY() <= this.g) && (this.r != a.DOWNSTAIRS || motionEvent.getY() >= this.g)) {
            return;
        }
        this.h = motionEvent.getX();
        this.g = motionEvent.getY();
    }

    public boolean b(int i, MotionEvent motionEvent) {
        View currentTargetView = getCurrentTargetView();
        this.n = currentTargetView;
        return c(currentTargetView, -i, motionEvent);
    }

    public final boolean c(View view, int i, MotionEvent motionEvent) {
        if (!this.k && !g(motionEvent, view)) {
            return false;
        }
        if (ViewCompat.canScrollVertically(view, i)) {
            this.k = true;
            return true;
        }
        if (view instanceof ViewPager) {
            return d((ViewPager) view, i, motionEvent);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                if (c(viewGroup.getChildAt(i2), i, motionEvent)) {
                    this.k = true;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.o.computeScrollOffset()) {
            scrollTo(0, this.o.getCurrY());
            postInvalidate();
        }
    }

    public final boolean d(ViewPager viewPager, int i, MotionEvent motionEvent) {
        viewPager.getAdapter();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.o.isFinished()) {
            requestDisallowInterceptTouchEvent(false);
            return super.dispatchTouchEvent(motionEvent);
        }
        j(motionEvent);
        return true;
    }

    public final boolean e(MotionEvent motionEvent) {
        float x = motionEvent.getX() - this.h;
        float y = motionEvent.getY() - this.g;
        if (b((int) y, motionEvent)) {
            return false;
        }
        this.i = (int) motionEvent.getY();
        if (Math.abs(y) <= this.f || Math.abs(y) < Math.abs(x)) {
            return false;
        }
        a aVar = this.r;
        if (aVar != a.UPSTAIRS || y <= 0.0f) {
            return aVar != a.DOWNSTAIRS || y >= 0.0f;
        }
        return false;
    }

    public final void f() {
        int scrollY;
        int measuredHeight = this.l.getMeasuredHeight();
        int i = (int) (measuredHeight * this.j);
        a aVar = a.UPSTAIRS;
        a aVar2 = this.r;
        float scrollY2 = 0.0f;
        if (aVar == aVar2) {
            if (getScrollY() > 0) {
                if (getScrollY() > i || h()) {
                    scrollY2 = measuredHeight - getScrollY();
                    this.r = a.DOWNSTAIRS;
                } else {
                    scrollY = -getScrollY();
                    scrollY2 = scrollY;
                }
            }
        } else if (a.DOWNSTAIRS == aVar2 && measuredHeight > getScrollY()) {
            if (measuredHeight - getScrollY() >= i || h()) {
                scrollY2 = -getScrollY();
                this.r = aVar;
            } else {
                scrollY = measuredHeight - getScrollY();
                scrollY2 = scrollY;
            }
        }
        this.o.startScroll(0, getScrollY(), 0, (int) scrollY2, this.e);
        postInvalidate();
    }

    public boolean g(MotionEvent motionEvent, View view) {
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        float f = rawX - iArr[0];
        float f2 = rawY - iArr[1];
        return f >= 0.0f && f < ((float) (view.getRight() - view.getLeft())) && f2 >= 0.0f && f2 < ((float) (view.getBottom() - view.getTop()));
    }

    public final boolean h() {
        this.p.computeCurrentVelocity(1000, this.b);
        if (this.r == a.UPSTAIRS) {
            return (-this.p.getYVelocity()) > ((float) this.c);
        }
        return this.p.getYVelocity() > ((float) this.c);
    }

    public final void i() {
        VelocityTracker velocityTracker = this.p;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.p.recycle();
            this.p = null;
        }
    }

    public final void j(MotionEvent motionEvent) {
        this.h = motionEvent.getX();
        this.g = motionEvent.getY();
        if (this.p == null) {
            this.p = VelocityTracker.obtain();
        }
        this.p.clear();
        this.k = false;
        this.i = (int) motionEvent.getY();
    }

    public final void k(MotionEvent motionEvent) {
        if (this.r == a.UPSTAIRS) {
            if (getScrollY() <= 0 && motionEvent.getY() >= this.i) {
                this.i = (int) motionEvent.getY();
            }
            scrollTo(0, this.i - motionEvent.getY() >= 0.0f ? (int) (this.i - motionEvent.getY()) : 0);
        } else {
            if (getScrollY() >= this.l.getMeasuredHeight() && motionEvent.getY() <= this.i) {
                this.i = (int) motionEvent.getY();
            }
            float y = motionEvent.getY();
            float f = this.i;
            scrollTo(0, y <= f ? this.l.getMeasuredHeight() : (int) ((f - motionEvent.getY()) + this.l.getMeasuredHeight()));
        }
        this.p.addMovement(motionEvent);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (1 >= getChildCount()) {
            throw new RuntimeException("SlideDetailsLayout only accept childs more than 1!!");
        }
        this.l = getChildAt(0);
        this.m = getChildAt(1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            j(motionEvent);
            return false;
        }
        if (actionMasked != 2) {
            return false;
        }
        a(motionEvent);
        return e(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChildren(i, i2);
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            f();
            i();
        } else if (actionMasked == 2) {
            k(motionEvent);
        } else if (actionMasked == 3) {
            f();
            i();
        }
        return true;
    }

    public void setOnSlideDetailsListener(b bVar) {
    }

    public void setPercent(float f) {
        this.j = f;
    }

    public ScrollDetailsLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrollDetailsLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 300;
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.3f;
        this.r = a.UPSTAIRS;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bp.a.b, i, 0);
        this.j = typedArrayObtainStyledAttributes.getFloat(bp.a.e, 0.3f);
        this.e = typedArrayObtainStyledAttributes.getInt(bp.a.d, 300);
        this.d = typedArrayObtainStyledAttributes.getInt(bp.a.c, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.o = new Scroller(getContext(), new DecelerateInterpolator());
        this.f = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.b = ViewConfiguration.get(getContext()).getScaledMaximumFlingVelocity();
        this.c = ViewConfiguration.get(getContext()).getScaledMinimumFlingVelocity();
        setOrientation(1);
    }
}
