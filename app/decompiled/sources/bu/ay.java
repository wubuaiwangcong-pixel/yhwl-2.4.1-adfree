package bu;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import com.yhwl.myapplication.zcom.App;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ay extends Dialog {
    public Context b;
    public x0.a c;
    public AppCompatImageView d;
    public AppCompatImageView e;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().clickAdvJump(ay.this.c, ay.this.b);
            ay.this.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ay.this.dismiss();
        }
    }

    public ay(Context context, x0.a aVar) {
        super(context);
        this.b = context;
        this.c = aVar;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ao.f.f84av);
        this.d = findViewById(ao.e.f41bl);
        this.e = findViewById(ao.e.f43bn);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        this.d.setOnClickListener(new a());
        this.e.setOnClickListener(new b());
        q0.g.g().c("https://advapi.icoreedu.com" + this.c.a(), this.d);
    }
}
