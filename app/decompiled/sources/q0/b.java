package q0;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import ao.e;
import com.bytedance.sdk.openadsdk.DislikeInfo;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.TTDislikeListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class b extends TTDislikeDialogAbstract {
    public final DislikeInfo b;
    public final List c;
    public c d;

    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            FilterWord filterWord;
            b.this.dismiss();
            if (b.this.d != null) {
                try {
                    filterWord = (FilterWord) adapterView.getAdapter().getItem(i);
                } catch (Throwable unused) {
                    filterWord = null;
                }
                b.this.d.a(filterWord);
            }
        }
    }

    /* JADX INFO: renamed from: q0.b$b, reason: collision with other inner class name */
    public class C0046b extends BaseAdapter {
        public C0046b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List list = b.this.c;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            List list = b.this.c;
            if (list == null) {
                return null;
            }
            return list.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            FilterWord filterWord = (FilterWord) getItem(i);
            TextView textView = new TextView(b.this.getContext());
            textView.setPadding(40, 40, 40, 40);
            textView.setTextColor(-16777216);
            textView.setGravity(17);
            textView.setText(filterWord.getName());
            notifyDataSetChanged();
            return textView;
        }
    }

    public interface c {
        void a(FilterWord filterWord);
    }

    public b(Context context, DislikeInfo dislikeInfo) {
        super(context);
        this.b = dislikeInfo;
        this.c = b(dislikeInfo.getFilterWords());
    }

    public final List b(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                FilterWord filterWord = (FilterWord) it.next();
                if (filterWord.hasSecondOptions()) {
                    arrayList.addAll(b(filterWord.getOptions()));
                } else {
                    arrayList.add(filterWord);
                }
            }
        }
        return arrayList;
    }

    public void c(c cVar) {
        this.d = cVar;
    }

    public int getLayoutId() {
        return ao.f.f86ax;
    }

    public ViewGroup.LayoutParams getLayoutParams() {
        return null;
    }

    public int[] getTTDislikeListViewIds() {
        return new int[]{e.i0};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TTDislikeListView tTDislikeListViewFindViewById = findViewById(e.i0);
        tTDislikeListViewFindViewById.setAdapter(new C0046b());
        tTDislikeListViewFindViewById.setOnItemClickListener(new a());
    }
}
