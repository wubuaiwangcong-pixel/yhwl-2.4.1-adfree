package v0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.youth.banner.indicator.BaseIndicator;
import com.youth.banner.util.BannerUtils;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class c extends BaseIndicator {
    public int b;
    public int c;
    public int d;

    public c(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int indicatorSize = this.config.getIndicatorSize();
        if (indicatorSize < 1) {
            return;
        }
        RectF rectF = new RectF(0.0f, 0.0f, this.b, this.c);
        this.mPaint.setColor(Color.parseColor("#70000000"));
        int i = this.d;
        canvas.drawRoundRect(rectF, i, i, this.mPaint);
        String str = (this.config.getCurrentPosition() + 1) + "/" + indicatorSize;
        this.mPaint.setColor(-1);
        canvas.drawText(str, this.b / 2, (float) (((double) this.c) * 0.7d), this.mPaint);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.config.getIndicatorSize() < 1) {
            return;
        }
        setMeasuredDimension(this.b, this.c);
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public c(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaint.setTextSize(BannerUtils.dp2px(16.0f));
        this.mPaint.setTextAlign(Paint.Align.CENTER);
        this.b = BannerUtils.dp2px(48.0f);
        this.c = BannerUtils.dp2px(24.0f);
        this.d = BannerUtils.dp2px(12.0f);
    }
}
