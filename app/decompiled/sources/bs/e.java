package bs;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import ao.f;
import java.util.ArrayList;
import q0.g;
import x0.s;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class e extends RecyclerView.Adapter {
    public final ArrayList e;
    public a f = null;

    public interface a {
        void a(int i, s sVar);
    }

    public static class b extends RecyclerView.ViewHolder {
        public final LinearLayout d;
        public final AppCompatTextView e;
        public final AppCompatTextView f;
        public final AppCompatTextView g;
        public final AppCompatTextView h;
        public final AppCompatImageView i;
        public final Button j;

        public b(View view) {
            super(view);
            this.d = (LinearLayout) view.findViewById(ao.e.S);
            this.e = view.findViewById(ao.e.v2);
            this.f = view.findViewById(ao.e.w2);
            this.g = view.findViewById(ao.e.f3);
            this.h = view.findViewById(ao.e.G2);
            this.i = view.findViewById(ao.e.f46bq);
            this.j = (Button) view.findViewById(ao.e.r);
        }
    }

    public e(ArrayList arrayList) {
        this.e = arrayList;
    }

    public static /* synthetic */ void a(e eVar, int i, s sVar, View view) {
        a aVar = eVar.f;
        if (aVar != null) {
            aVar.a(i, sVar);
        }
    }

    public static /* synthetic */ void b(e eVar, int i, s sVar, View view) {
        a aVar = eVar.f;
        if (aVar != null) {
            aVar.a(i, sVar);
        }
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, final int i) {
        int i2;
        final s sVar = (s) this.e.get(i);
        bVar.e.setText("兑换编号：" + sVar.f());
        bVar.f.setText(sVar.g());
        bVar.g.setText(sVar.d());
        String str = "兑换支付积分：" + sVar.a();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#757575")), 0, 6, 18);
        int iIndexOf = str.indexOf("：");
        if (iIndexOf != -1 && (i2 = iIndexOf + 1) < str.length()) {
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF818D")), i2, str.length(), 18);
        }
        bVar.h.setText(spannableString);
        String strE = sVar.e();
        if (strE.indexOf(",") != -1) {
            String[] strArrSplit = strE.split(",");
            strE = strArrSplit.length > 0 ? strArrSplit[0] : "";
        }
        g.g().c("https://advapi.icoreedu.com" + strE, bVar.i);
        bVar.j.setOnClickListener(new View.OnClickListener() { // from class: bs.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.b(this.b, i, sVar, view);
            }
        });
        bVar.d.setOnClickListener(new View.OnClickListener() { // from class: bs.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.a(this.b, i, sVar, view);
            }
        });
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(f.f95bl, viewGroup, false));
    }

    public void g(a aVar) {
        this.f = aVar;
    }

    public int getItemCount() {
        return this.e.size();
    }
}
