package bz;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import ao.f;
import com.yhwl.myapplication.zcom.App;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class k extends BaseAdapter {
    public Context b;
    public List c;

    public k(Context context, List list) {
        this.b = context;
        this.c = list;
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
            view = LayoutInflater.from(this.b).inflate(f.be, viewGroup, false);
        }
        x0.ab abVar = (x0.ab) this.c.get(i);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(ao.e.T);
        if (abVar.o() == null || abVar.o().isEmpty()) {
            relativeLayout.setBackgroundResource(ao.d.ab);
        } else {
            relativeLayout.setBackgroundColor(Color.parseColor(abVar.o()));
        }
        LinearLayoutCompat linearLayoutCompatFindViewById = view.findViewById(ao.e.g);
        if (abVar.l().intValue() == 0) {
            linearLayoutCompatFindViewById.setVisibility(0);
        }
        TextView textView = (TextView) view.findViewById(ao.e.f34b1);
        ImageView imageView = (ImageView) view.findViewById(ao.e.f38bi);
        q0.g.g().f("https://advapi.icoreedu.com" + abVar.p(), imageView, App.get().dp2Px(34));
        textView.setText(abVar.a() + "元");
        return view;
    }
}
