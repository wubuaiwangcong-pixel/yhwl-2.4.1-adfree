package bz;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import ao.f;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.zcom.App;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import x0.p;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class o extends RecyclerView.Adapter {
    public final ArrayList e;
    public a f = null;

    public interface a {
        void a(int i, p pVar);
    }

    public static class b extends RecyclerView.ViewHolder {
        public final AppCompatTextView d;
        public final AppCompatTextView e;
        public final CircleImageView f;
        public final AppCompatTextView g;
        public final AppCompatTextView h;
        public final LinearLayoutCompat i;

        public b(View view) {
            super(view);
            this.d = view.findViewById(ao.e.f3);
            this.e = view.findViewById(ao.e.a3);
            this.f = (CircleImageView) view.findViewById(ao.e.f48bs);
            this.g = view.findViewById(ao.e.l2);
            this.h = view.findViewById(ao.e.f66s0);
            this.i = view.findViewById(ao.e.R);
        }
    }

    public o(ArrayList arrayList) {
        this.e = arrayList;
    }

    public static /* synthetic */ void a(o oVar, int i, p pVar, View view) {
        a aVar = oVar.f;
        if (aVar != null) {
            aVar.a(i, pVar);
        }
    }

    public static /* synthetic */ void b(o oVar, int i, p pVar, View view) {
        a aVar = oVar.f;
        if (aVar != null) {
            aVar.a(i, pVar);
        }
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, final int i) {
        final p pVar = (p) this.e.get(i);
        bVar.d.setText(pVar.b());
        if (pVar.e().equals(SdkVersion.MINI_VERSION)) {
            bVar.e.setText("待截图");
        } else if (pVar.e().equals("2")) {
            bVar.e.setText("审核中");
        } else if (pVar.e().equals("3")) {
            bVar.e.setText("审核不通过");
        } else if (pVar.e().equals("4")) {
            bVar.e.setText("通过-已完成");
        }
        q0.g.g().c("https://advapi.icoreedu.com" + pVar.d(), bVar.f);
        if (pVar.a() != null) {
            if (!pVar.a().o().equals("")) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(App.get().dp2Px(7));
                gradientDrawable.setColor(Color.parseColor(pVar.a().o()));
                bVar.i.setBackground(gradientDrawable);
            }
            if (!pVar.a().f().equals("")) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(App.get().dp2Px(9));
                gradientDrawable2.setColor(Color.parseColor(pVar.a().f()));
                bVar.h.setBackground(gradientDrawable2);
            }
            if (!pVar.a().h().equals("")) {
                bVar.h.setTextColor(Color.parseColor(pVar.a().h()));
            }
            if (pVar.a().e().equals(SdkVersion.MINI_VERSION)) {
                bVar.h.setText("去领取");
            } else if (pVar.a().e().equals("2")) {
                bVar.h.setText("去完成");
            } else if (pVar.a().e().equals("3")) {
                bVar.h.setText(pVar.a().g());
            }
        }
        bVar.h.setOnClickListener(new View.OnClickListener() { // from class: bz.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o.b(this.b, i, pVar, view);
            }
        });
        bVar.h.getRootView().setOnClickListener(new View.OnClickListener() { // from class: bz.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o.a(this.b, i, pVar, view);
            }
        });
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
