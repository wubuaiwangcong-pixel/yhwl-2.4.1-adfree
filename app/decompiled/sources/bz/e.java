package bz;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import ao.f;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class e extends RecyclerView.Adapter {
    public final List e;
    public a f = null;

    public interface a {
        void a(int i, x0.ab abVar);
    }

    public static class b extends RecyclerView.ViewHolder {
        public AppCompatTextView d;
        public ImageView e;

        public b(View view) {
            super(view);
            this.e = (ImageView) view.findViewById(ao.e.f46bq);
            this.d = view.findViewById(ao.e.z1);
        }
    }

    public e(List list) {
        this.e = list;
    }

    public static /* synthetic */ void a(e eVar, int i, x0.ab abVar, View view) {
        a aVar = eVar.f;
        if (aVar != null) {
            aVar.a(i, abVar);
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, final int i) {
        final x0.ab abVar = (x0.ab) this.e.get(i);
        bVar.d.setText(abVar.a());
        q0.g.g().e("https://advapi.icoreedu.com" + abVar.r(), bVar.e, 20);
        bVar.e.setOnClickListener(new View.OnClickListener() { // from class: bz.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.a(this.b, i, abVar, view);
            }
        });
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(f.f99bp, viewGroup, false));
    }

    public void e(a aVar) {
        this.f = aVar;
    }

    public int getItemCount() {
        return this.e.size();
    }
}
