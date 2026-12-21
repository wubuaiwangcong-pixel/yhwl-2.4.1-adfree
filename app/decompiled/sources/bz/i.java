package bz;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import ao.f;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class i extends RecyclerView.Adapter {
    public final ArrayList e;
    public a f = null;
    public int g = 0;

    public interface a {
        void a(int i, x0.i iVar);
    }

    public static class b extends RecyclerView.ViewHolder {
        public final LinearLayoutCompat d;
        public final AppCompatImageView e;
        public final AppCompatTextView f;
        public final AppCompatTextView g;

        public b(View view) {
            super(view);
            this.d = view.findViewById(ao.e.S);
            this.e = view.findViewById(ao.e.f46bq);
            this.f = view.findViewById(ao.e.f3);
            this.g = view.findViewById(ao.e.G2);
        }
    }

    public i(ArrayList arrayList) {
        this.e = arrayList;
    }

    public static /* synthetic */ void a(i iVar, int i, x0.i iVar2, View view) {
        a aVar = iVar.f;
        if (aVar != null) {
            aVar.a(i, iVar2);
        }
    }

    public static /* synthetic */ void b(i iVar, int i, x0.i iVar2, View view) {
        a aVar = iVar.f;
        if (aVar != null) {
            aVar.a(i, iVar2);
        }
    }

    public final void c(AppCompatImageView appCompatImageView) {
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        int i = this.g;
        if (i <= 0) {
            i = -2;
        }
        if (layoutParams.height != i) {
            layoutParams.height = i;
            appCompatImageView.setLayoutParams(layoutParams);
        }
    }

    public void d(int i) {
        this.g = i;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, final int i) {
        final x0.i iVar = (x0.i) this.e.get(i);
        String strE = iVar.e();
        int iIndexOf = strE.indexOf(",");
        if (iIndexOf != -1) {
            strE = strE.substring(0, iIndexOf);
        }
        c(bVar.e);
        q0.g.g().f("https://advapi.icoreedu.com" + strE, bVar.e, 10);
        bVar.f.setText(iVar.d());
        bVar.g.setText(iVar.b() + "积分");
        bVar.d.setOnClickListener(new View.OnClickListener() { // from class: bz.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.a(this.b, i, iVar, view);
            }
        });
        bVar.e.setOnClickListener(new View.OnClickListener() { // from class: bz.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i.b(this.b, i, iVar, view);
            }
        });
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(f.f94bk, viewGroup, false));
    }

    public void g(a aVar) {
        this.f = aVar;
    }

    public int getItemCount() {
        return this.e.size();
    }
}
