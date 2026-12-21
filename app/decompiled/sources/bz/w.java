package bz;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import ao.f;
import com.umeng.umcrash.custom_exception.UMCustomLogInfoBuilder;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class w extends RecyclerView.Adapter {
    public final ArrayList e;
    public a f = null;

    public interface a {
        void a(int i);
    }

    public static class b extends RecyclerView.ViewHolder {
        public final AppCompatTextView d;
        public final AppCompatTextView e;
        public final AppCompatTextView f;
        public final AppCompatTextView g;

        public b(View view) {
            super(view);
            this.d = view.findViewById(ao.e.d3);
            this.e = view.findViewById(ao.e.f3);
            this.g = view.findViewById(ao.e.C1);
            this.f = view.findViewById(ao.e.H1);
        }
    }

    public w(ArrayList arrayList) {
        this.e = arrayList;
    }

    public static /* synthetic */ void a(w wVar, int i, View view) {
        a aVar = wVar.f;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, final int i) {
        bVar.d.setText(((x0.q) this.e.get(i)).b());
        bVar.e.setText(((x0.q) this.e.get(i)).c());
        bVar.g.setText(((x0.q) this.e.get(i)).a().replace("<br>", UMCustomLogInfoBuilder.LINE_SEP));
        bVar.f.setOnClickListener(new View.OnClickListener() { // from class: bz.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w.a(this.b, i, view);
            }
        });
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(f.f100bq, viewGroup, false));
    }

    public void e(a aVar) {
        this.f = aVar;
    }

    public int getItemCount() {
        return this.e.size();
    }
}
