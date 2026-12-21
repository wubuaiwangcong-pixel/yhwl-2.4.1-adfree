package bz;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import ao.f;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class l extends BaseAdapter {
    public Context b;
    public List c;
    public int d;
    public int e;

    public static class a {
        public AppCompatTextView a;
        public ImageView b;
    }

    public l(Context context, List list, int i, int i2) {
        this.b = context;
        this.c = list;
        this.d = i;
        this.e = i2;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public x0.e getItem(int i) {
        return (x0.e) this.c.get(i + (this.d * this.e));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int size = this.c.size();
        int i = this.d + 1;
        int i2 = this.e;
        return size > i * i2 ? i2 : this.c.size() - (this.d * this.e);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i + (this.d * this.e);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate;
        a aVar;
        if (view == null) {
            aVar = new a();
            viewInflate = View.inflate(this.b, f.bc, null);
            aVar.a = viewInflate.findViewById(ao.e.f34b1);
            aVar.b = (ImageView) viewInflate.findViewById(ao.e.f38bi);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = view;
            aVar = (a) view.getTag();
        }
        int i2 = i + (this.d * this.e);
        aVar.a.setText(((x0.e) this.c.get(i2)).j() + "");
        q0.g.g().e("https://advapi.icoreedu.com" + ((x0.e) this.c.get(i2)).e(), aVar.b, 20);
        return viewInflate;
    }
}
