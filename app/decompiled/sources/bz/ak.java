package bz;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import ao.f;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ak extends BaseAdapter {
    public Context b;
    public List c;
    public int d = -1;

    public ak(Context context, List list) {
        this.b = context;
        this.c = list;
    }

    public void a(int i) {
        this.d = i;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.c.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(this.b).inflate(f.f90bg, viewGroup, false);
        }
        x0.y yVar = (x0.y) this.c.get(i);
        TextView textView = (TextView) view.findViewById(ao.e.f34b1);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(ao.e.J0);
        textView.setText(yVar.a());
        if (i == this.d) {
            relativeLayout.setBackgroundResource(ao.d.y);
            return view;
        }
        relativeLayout.setBackgroundResource(ao.d.aa);
        return view;
    }
}
