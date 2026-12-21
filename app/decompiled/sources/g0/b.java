package g0;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import ao.e;
import ao.f;
import java.util.ArrayList;
import q0.g;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class b extends RecyclerView.Adapter {
    public final ArrayList e;
    public a f = null;

    public interface a {
        void a(int i, Uri uri);
    }

    /* JADX INFO: renamed from: g0.b$b, reason: collision with other inner class name */
    public static class C0035b extends RecyclerView.ViewHolder {
        public final AppCompatImageView d;
        public final AppCompatImageView e;

        public C0035b(View view) {
            super(view);
            this.d = view.findViewById(e.f51bv);
            this.e = view.findViewById(e.f43bn);
        }
    }

    public b(ArrayList arrayList) {
        this.e = arrayList;
    }

    public static /* synthetic */ void a(b bVar, int i, Uri uri, View view) {
        a aVar = bVar.f;
        if (aVar != null) {
            aVar.a(i, uri);
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0035b c0035b, final int i) {
        final Uri uri = (Uri) this.e.get(i);
        g.g().b(uri, c0035b.d);
        c0035b.e.setOnClickListener(new View.OnClickListener() { // from class: g0.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.a(this.b, i, uri, view);
            }
        });
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0035b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0035b(LayoutInflater.from(viewGroup.getContext()).inflate(f.f107bx, viewGroup, false));
    }

    public void e(a aVar) {
        this.f = aVar;
    }

    public int getItemCount() {
        return this.e.size();
    }
}
