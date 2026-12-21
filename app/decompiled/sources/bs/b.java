package bs;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import ao.f;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.youth.banner.adapter.BannerAdapter;
import com.youth.banner.util.BannerUtils;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class b extends BannerAdapter {
    public Context e;

    public b(Context context, List list) {
        super(list);
        this.e = context;
    }

    @Override // com.youth.banner.holder.IViewHolder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindView(a aVar, String str, int i, int i2) {
        Glide.with(this.e).load(str).skipMemoryCache(true).diskCacheStrategy(DiskCacheStrategy.NONE).into(aVar.d);
    }

    @Override // com.youth.banner.holder.IViewHolder
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateHolder(ViewGroup viewGroup, int i) {
        ImageView imageView = (ImageView) BannerUtils.getView(viewGroup, f.f76an);
        BannerUtils.setBannerRound(imageView, 20.0f);
        return new a(imageView);
    }
}
