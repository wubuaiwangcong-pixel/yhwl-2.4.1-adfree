package bz;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import ao.f;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.zcom.App;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class an extends RecyclerView.Adapter {
    public final ArrayList e;
    public a f = null;

    public interface a {
        void a(int i, x0.ab abVar);
    }

    public static class b extends RecyclerView.ViewHolder {
        public final AppCompatTextView d;
        public final AppCompatTextView e;
        public final CircleImageView f;
        public final AppCompatTextView g;
        public final AppCompatImageView h;
        public final AppCompatImageView i;
        public final AppCompatImageView j;
        public final LinearLayoutCompat k;
        public final View l;
        public final AppCompatTextView m;

        public b(View view) {
            super(view);
            this.k = view.findViewById(ao.e.R);
            this.d = view.findViewById(ao.e.f3);
            this.e = view.findViewById(ao.e.a3);
            this.f = (CircleImageView) view.findViewById(ao.e.f48bs);
            this.g = view.findViewById(ao.e.l2);
            this.m = view.findViewById(ao.e.f66s0);
            this.h = view.findViewById(ao.e.f47br);
            this.i = view.findViewById(ao.e.f42bm);
            this.j = view.findViewById(ao.e.B);
            this.l = view.findViewById(ao.e.I);
        }
    }

    public an(ArrayList arrayList) {
        this.e = arrayList;
    }

    public static /* synthetic */ void a(an anVar, int i, x0.ab abVar, View view) {
        a aVar = anVar.f;
        if (aVar != null) {
            aVar.a(i, abVar);
        }
    }

    public static /* synthetic */ void b(an anVar, int i, x0.ab abVar, View view) {
        a aVar = anVar.f;
        if (aVar != null) {
            aVar.a(i, abVar);
        }
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, final int i) {
        final x0.ab abVar = (x0.ab) this.e.get(i);
        bVar.d.setText(abVar.s());
        bVar.h.setVisibility(8);
        bVar.i.setVisibility(8);
        if (abVar.z()) {
            if (abVar.y()) {
                bVar.i.setVisibility(0);
                q0.g.g().c("https://advapi.icoreedu.com" + abVar.q(), bVar.i);
            } else {
                bVar.h.setVisibility(0);
                q0.g.g().c("https://advapi.icoreedu.com" + abVar.q(), bVar.h);
            }
        }
        if (abVar.l().intValue() == 0) {
            if (abVar.a() == null || abVar.a().equals("") || abVar.a().equals("0") || abVar.a().equals("0.00")) {
                bVar.g.setText(abVar.b());
                bVar.j.setImageResource(ao.g.ab);
            } else {
                bVar.g.setText(abVar.a());
                bVar.j.setImageResource(ao.g.a);
            }
        }
        if (!abVar.o().equals("")) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(App.get().dp2Px(7));
            gradientDrawable.setColor(Color.parseColor(abVar.o()));
            bVar.k.setBackground(gradientDrawable);
        }
        if (!abVar.f().equals("")) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setCornerRadius(App.get().dp2Px(9));
            gradientDrawable2.setColor(Color.parseColor(abVar.f()));
            bVar.m.setBackground(gradientDrawable2);
        }
        if (!abVar.h().equals("")) {
            bVar.m.setTextColor(Color.parseColor(abVar.h()));
        }
        if (abVar.e().equals(SdkVersion.MINI_VERSION)) {
            bVar.m.setText("去领取");
        } else if (abVar.e().equals("2")) {
            bVar.m.setText("去完成");
        } else if (abVar.e().equals("3")) {
            bVar.m.setText(abVar.g());
        }
        if (abVar.m().equals("")) {
            bVar.e.setText("完成可获得" + abVar.a() + "元现金红包");
        } else {
            bVar.e.setText(abVar.m());
        }
        q0.g.g().c("https://advapi.icoreedu.com" + abVar.p(), bVar.f);
        bVar.m.getRootView().setOnClickListener(new View.OnClickListener() { // from class: bz.al
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                an.b(this.b, i, abVar, view);
            }
        });
        bVar.m.setOnClickListener(new View.OnClickListener() { // from class: bz.am
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                an.a(this.b, i, abVar, view);
            }
        });
        if (i == getItemCount() - 1) {
            bVar.l.setVisibility(8);
        } else {
            bVar.l.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(f.f91bh, viewGroup, false));
    }

    public void g(a aVar) {
        this.f = aVar;
    }

    public int getItemCount() {
        return this.e.size();
    }
}
