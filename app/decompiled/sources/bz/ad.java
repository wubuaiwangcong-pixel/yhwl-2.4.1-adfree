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
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.zcom.App;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ad extends RecyclerView.Adapter {
    public final ArrayList e;
    public a f = null;

    public interface a {
        void a(int i, x0.ab abVar);
    }

    public static class b extends RecyclerView.ViewHolder {
        public final AppCompatTextView d;
        public final AppCompatTextView e;
        public final AppCompatTextView f;
        public final CircleImageView g;
        public final AppCompatTextView h;
        public final LinearProgressIndicator i;
        public final AppCompatTextView j;
        public final AppCompatImageView k;
        public final AppCompatImageView l;
        public final LinearLayoutCompat m;
        public final View n;

        public b(View view) {
            super(view);
            this.m = view.findViewById(ao.e.R);
            this.d = view.findViewById(ao.e.f3);
            this.e = view.findViewById(ao.e.a3);
            this.f = view.findViewById(ao.e.e3);
            this.g = (CircleImageView) view.findViewById(ao.e.f48bs);
            this.h = view.findViewById(ao.e.l2);
            this.j = view.findViewById(ao.e.f66s0);
            this.i = view.findViewById(ao.e.f70w0);
            this.l = view.findViewById(ao.e.f42bm);
            this.k = view.findViewById(ao.e.f47br);
            this.n = view.findViewById(ao.e.I);
        }
    }

    public ad(ArrayList arrayList) {
        this.e = arrayList;
    }

    public static /* synthetic */ void a(ad adVar, int i, x0.ab abVar, View view) {
        a aVar = adVar.f;
        if (aVar != null) {
            aVar.a(i, abVar);
        }
    }

    public static /* synthetic */ void b(ad adVar, int i, x0.ab abVar, View view) {
        a aVar = adVar.f;
        if (aVar != null) {
            aVar.a(i, abVar);
        }
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, final int i) {
        final x0.ab abVar = (x0.ab) this.e.get(i);
        bVar.d.setText(abVar.s());
        bVar.k.setVisibility(8);
        bVar.l.setVisibility(8);
        if (abVar.z()) {
            if (abVar.y()) {
                bVar.l.setVisibility(0);
                q0.g.g().c("https://advapi.icoreedu.com" + abVar.q(), bVar.l);
            } else {
                bVar.k.setVisibility(0);
                q0.g.g().c("https://advapi.icoreedu.com" + abVar.q(), bVar.k);
            }
        }
        if (!abVar.f().equals("")) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(App.get().dp2Px(9));
            gradientDrawable.setColor(Color.parseColor(abVar.f()));
            bVar.j.setBackground(gradientDrawable);
        }
        if (!abVar.h().equals("")) {
            bVar.j.setTextColor(Color.parseColor(abVar.h()));
        }
        if (abVar.e().equals(SdkVersion.MINI_VERSION)) {
            bVar.j.setText("去领取");
        } else if (abVar.e().equals("2")) {
            bVar.j.setText("去完成");
        } else if (abVar.e().equals("3")) {
            bVar.j.setText(abVar.g());
        }
        if (abVar.m().equals("")) {
            bVar.e.setText("完成可获得" + abVar.a() + "元现金红包");
        } else {
            bVar.e.setText(abVar.m());
        }
        if (!abVar.o().equals("")) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setCornerRadius(9.0f);
            gradientDrawable2.setColor(Color.parseColor(abVar.o()));
            bVar.m.setBackground(gradientDrawable2);
        }
        if (abVar.c().equals(SdkVersion.MINI_VERSION)) {
            bVar.f.setText(abVar.k() + "元/" + abVar.j());
        } else if (abVar.c().equals("2")) {
            bVar.f.setText(abVar.k() + "积分/" + abVar.j());
        }
        if (i < getItemCount() - 1) {
            bVar.n.setVisibility(0);
        } else {
            bVar.n.setVisibility(8);
        }
        if (abVar.v().equals("") || abVar.i().equals("") || Integer.parseInt(abVar.v()) == 0) {
            bVar.i.setProgress(0);
        } else {
            bVar.i.setProgress((Integer.parseInt(abVar.i()) * 100) / Integer.parseInt(abVar.v()));
        }
        q0.g.g().c("https://advapi.icoreedu.com" + abVar.p(), bVar.g);
        bVar.j.setOnClickListener(new View.OnClickListener() { // from class: bz.ab
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ad.a(this.b, i, abVar, view);
            }
        });
        bVar.j.getRootView().setOnClickListener(new View.OnClickListener() { // from class: bz.ac
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ad.b(this.b, i, abVar, view);
            }
        });
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(f.f102bs, viewGroup, false));
    }

    public void g(a aVar) {
        this.f = aVar;
    }

    public int getItemCount() {
        return this.e.size();
    }
}
