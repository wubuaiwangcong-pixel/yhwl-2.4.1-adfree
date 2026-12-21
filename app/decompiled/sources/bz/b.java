package bz;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import x0.f;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class b extends RecyclerView.Adapter {
    public final ArrayList e;
    public a f = null;

    public interface a {
        void a(int i);
    }

    /* JADX INFO: renamed from: bz.b$b, reason: collision with other inner class name */
    public static class C0008b extends RecyclerView.ViewHolder {
        public final AppCompatTextView d;
        public final AppCompatTextView e;

        public C0008b(View view) {
            super(view);
            this.d = view.findViewById(ao.e.y1);
            this.e = view.findViewById(ao.e.T1);
        }
    }

    public b(ArrayList arrayList) {
        this.e = arrayList;
    }

    public static /* synthetic */ void a(b bVar, int i, View view) {
        a aVar = bVar.f;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0008b c0008b, final int i) {
        c0008b.d.setText("卡" + (i + 1) + ": " + ((f) this.e.get(i)).a());
        c0008b.e.setOnClickListener(new View.OnClickListener() { // from class: bz.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.a(this.b, i, view);
            }
        });
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0008b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0008b(LayoutInflater.from(viewGroup.getContext()).inflate(ao.f.f98bo, viewGroup, false));
    }

    public void e(a aVar) {
        this.f = aVar;
    }

    public int getItemCount() {
        return this.e.size();
    }
}
