package m0;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class b extends FragmentPagerAdapter {
    public List a;

    public b(FragmentManager fragmentManager, List list) {
        super(fragmentManager);
        this.a = list;
    }

    public int getCount() {
        return this.a.size();
    }

    public Fragment getItem(int i) {
        return (Fragment) this.a.get(i);
    }
}
