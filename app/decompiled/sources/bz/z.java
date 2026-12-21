package bz;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import ao.f;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class z extends RecyclerView.Adapter {
    public final ArrayList e;
    public a f = null;

    public interface a {
        void a(int i);
    }

    public static class b extends RecyclerView.ViewHolder {
        public final AppCompatTextView d;

        public b(View view) {
            super(view);
            this.d = view.findViewById(ao.e.f3);
        }
    }

    public z(ArrayList arrayList) {
        this.e = arrayList;
    }

    public static /* synthetic */ void a(z zVar, int i, View view) {
        a aVar = zVar.f;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, final int i) {
        bVar.d.setText((CharSequence) this.e.get(i));
        bVar.d.getRootView().setOnClickListener(new View.OnClickListener() { // from class: bz.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z.a(this.b, i, view);
            }
        });
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(f.f101br, viewGroup, false));
    }

    public void e(a aVar) {
        this.f = aVar;
    }

    public int getItemCount() {
        return this.e.size();
    }
}
