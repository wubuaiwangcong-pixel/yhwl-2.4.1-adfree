package bz;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import ao.f;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class aq extends RecyclerView.Adapter {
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
            this.e = view.findViewById(ao.e.t1);
            this.f = view.findViewById(ao.e.l2);
            this.g = view.findViewById(ao.e.u2);
        }
    }

    public aq(ArrayList arrayList) {
        this.e = arrayList;
    }

    public static /* synthetic */ void a(aq aqVar, int i, View view) {
        a aVar = aqVar.f;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, final int i) {
        if (i == 0) {
            bVar.d.setText("时间");
            bVar.e.setText("状态");
            bVar.f.setText("提现金额");
            bVar.g.setVisibility(8);
            return;
        }
        bVar.d.setText(((x0.b) this.e.get(i)).b());
        bVar.e.setText(((x0.b) this.e.get(i)).d());
        bVar.f.setText((((double) Integer.parseInt(((x0.b) this.e.get(i)).a())) / 100.0d) + "元");
        if (((x0.b) this.e.get(i)).e().intValue() == 0) {
            bVar.g.setVisibility(0);
        } else {
            bVar.g.setVisibility(8);
        }
        bVar.g.setOnClickListener(new View.OnClickListener() { // from class: bz.ap
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                aq.a(this.b, i, view);
            }
        });
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(f.f104bu, viewGroup, false));
    }

    public void e(a aVar) {
        this.f = aVar;
    }

    public int getItemCount() {
        return this.e.size();
    }
}
