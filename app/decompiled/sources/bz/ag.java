package bz;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import ao.f;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ag extends RecyclerView.Adapter {
    public ArrayList e;
    public a f = null;

    public interface a {
        void a(int i, x0.v vVar);
    }

    public static class b extends RecyclerView.ViewHolder {
        public final AppCompatTextView d;
        public final AppCompatTextView e;
        public final AppCompatTextView f;
        public final CircleImageView g;

        public b(View view) {
            super(view);
            this.d = view.findViewById(ao.e.J1);
            this.e = view.findViewById(ao.e.I1);
            this.f = view.findViewById(ao.e.i3);
            this.g = (CircleImageView) view.findViewById(ao.e.f48bs);
        }
    }

    public ag(ArrayList arrayList) {
        this.e = arrayList;
    }

    public static /* synthetic */ void a(ag agVar, int i, x0.v vVar, View view) {
        a aVar = agVar.f;
        if (aVar != null) {
            aVar.a(i, vVar);
        }
    }

    public final int b(String str) {
        if (str == null) {
            return ao.g.b;
        }
        switch (str) {
            case "1":
                return ao.g.b;
            case "2":
                return ao.g.c;
            case "3":
                return ao.g.d;
            case "4":
                return ao.g.e;
            case "5":
                return ao.g.f;
            case "6":
                return ao.g.g;
            case "7":
                return ao.g.h;
            default:
                return ao.g.b;
        }
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, final int i) {
        final x0.v vVar = (x0.v) this.e.get(i);
        bVar.d.setText(vVar.b());
        bVar.e.setText(vVar.a());
        bVar.f.setText("使用时间: " + vVar.f());
        q0.g.g().a(b(vVar.c()), bVar.g);
        ((RecyclerView.ViewHolder) bVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: bz.af
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ag.a(this.b, i, vVar, view);
            }
        });
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(f.f96bm, viewGroup, false));
    }

    public void f(a aVar) {
        this.f = aVar;
    }

    public int getItemCount() {
        return this.e.size();
    }
}
