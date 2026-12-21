package n0;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class f extends Fragment {
    public static int a(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public ViewModel b(Class cls) {
        return ViewModelProviders.of(this).get(cls);
    }

    public abstract void c();

    public abstract void d();

    public abstract void e();

    public abstract View f();

    public void g() {
    }

    public void h() {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewF = f();
        View viewFindViewById = viewF.findViewById(ao.e.L0);
        if (viewFindViewById != null) {
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop() + a(getActivity()), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        }
        c();
        d();
        e();
        return viewF;
    }
}
