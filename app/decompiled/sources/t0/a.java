package t0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class a extends RecyclerView.ItemDecoration {
    public int e;
    public Paint f;
    public boolean g;

    public a(int i, boolean z) {
        this.f = null;
        this.g = false;
        this.e = i;
        Paint paint = new Paint();
        this.f = paint;
        this.g = z;
        paint.setColor(0);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        if (this.g) {
            rect.bottom = this.e;
            if (recyclerView.getChildAdapterPosition(view) == 0) {
                rect.top = this.e;
                return;
            }
            return;
        }
        rect.bottom = this.e;
        if (recyclerView.getChildAdapterPosition(view) == recyclerView.getAdapter().getItemCount() - 1) {
            rect.bottom = 0;
        }
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int childCount = recyclerView.getChildCount();
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        for (int i = 0; i < childCount - 1; i++) {
            View childAt = recyclerView.getChildAt(i);
            canvas.drawRect(paddingLeft, childAt.getBottom(), width, childAt.getBottom() + this.e, this.f);
        }
    }
}
