package q0;

import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestOptions;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class g {
    public static volatile g e;
    public String a = "";
    public int b = 0;
    public int c = 0;
    public Context d = null;

    public static g g() {
        if (e == null) {
            synchronized (g.class) {
                try {
                    if (e == null) {
                        e = new g();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public void a(int i, ImageView imageView) {
        new RequestOptions().placeholder(imageView.getDrawable());
        Glide.with(this.d).load(Integer.valueOf(i)).apply(RequestOptions.noAnimation()).dontAnimate().placeholder(imageView.getDrawable()).into(imageView);
    }

    public void b(Uri uri, ImageView imageView) {
        new RequestOptions().placeholder(imageView.getDrawable());
        Glide.with(this.d).load(uri).apply(RequestOptions.noAnimation()).dontAnimate().placeholder(imageView.getDrawable()).into(imageView);
    }

    public void c(String str, ImageView imageView) {
        new RequestOptions().placeholder(imageView.getDrawable());
        Glide.with(this.d).load(str).apply(RequestOptions.noAnimation()).dontAnimate().placeholder(imageView.getDrawable()).into(imageView);
    }

    public void e(String str, ImageView imageView, int i) {
        new RequestOptions().placeholder(imageView.getDrawable());
        Glide.with(this.d).load(str).apply(RequestOptions.noAnimation().transform(new Transformation[]{new CenterCrop(), new RoundedCorners(i)})).dontAnimate().placeholder(imageView.getDrawable()).into(imageView);
    }

    public void f(String str, ImageView imageView, int i) {
        new RequestOptions().placeholder(imageView.getDrawable());
        Glide.with(this.d).load(str).apply(RequestOptions.noAnimation().transform(new Transformation[]{new CenterInside(), new RoundedCorners(i)})).dontAnimate().placeholder(imageView.getDrawable()).into(imageView);
    }

    public void i(Context context, String str, int i, int i2) {
        this.d = context;
        this.a = str;
        this.b = i;
        this.c = i2;
    }
}
