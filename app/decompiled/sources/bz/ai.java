package bz;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import ao.f;
import java.util.ArrayList;
import x0.x;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ai extends RecyclerView.Adapter {
    public final ArrayList e;

    public static class b extends RecyclerView.ViewHolder {
        public final AppCompatTextView d;
        public final AppCompatTextView e;
        public final AppCompatTextView f;
        public final AppCompatTextView g;
        public final AppCompatTextView h;

        public b(View view) {
            super(view);
            this.d = view.findViewById(ao.e.d3);
            this.e = view.findViewById(ao.e.f3);
            this.f = view.findViewById(ao.e.C1);
            this.g = view.findViewById(ao.e.O2);
            this.h = view.findViewById(ao.e.P2);
        }
    }

    public ai(ArrayList arrayList) {
        this.e = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        bVar.d.setText(((x) this.e.get(i)).d());
        bVar.e.setText(((x) this.e.get(i)).e());
        bVar.f.setText(((x) this.e.get(i)).c());
        bVar.g.setText(((x) this.e.get(i)).b());
        bVar.h.setText(((x) this.e.get(i)).a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(f.f103bt, viewGroup, false));
    }

    public int getItemCount() {
        return this.e.size();
    }
}
