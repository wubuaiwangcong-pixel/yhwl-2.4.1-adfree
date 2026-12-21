package o0;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import ao.d;
import ao.e;
import ao.f;
import ao.j;
import com.yhwl.myapplication.zcom.App;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class b implements View.OnClickListener {
    public Context b;
    public Dialog c;
    public View.OnClickListener d;

    public b(Context context, View.OnClickListener onClickListener) {
        this.b = context;
        this.d = onClickListener;
    }

    public void a() {
        Dialog dialog = this.c;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final void b() {
        View viewInflate = LayoutInflater.from(this.b).inflate(f.f80ar, (ViewGroup) null);
        viewInflate.findViewById(e.k3).setOnClickListener(this);
        viewInflate.findViewById(e.H2).setOnClickListener(this);
        viewInflate.findViewById(e.S1).setOnClickListener(this);
        viewInflate.findViewById(e.k1).setOnClickListener(this);
        Dialog dialog = new Dialog(this.b);
        this.c = dialog;
        dialog.requestWindowFeature(1);
        this.c.setContentView(viewInflate);
        this.c.getWindow().setLayout(App.get().dp2Px(321), -2);
        this.c.getWindow().setWindowAnimations(j.c);
        this.c.getWindow().setBackgroundDrawableResource(d.ae);
        this.c.setCanceledOnTouchOutside(false);
        this.c.setCancelable(false);
    }

    public Dialog c() {
        if (this.c == null) {
            b();
        }
        this.c.show();
        return this.c;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == e.k3) {
            App.get().start("/web/show", "data_url", "https://yhiot.szyhznkj.net/IOTPlatform/static/xcxhelp/protocol.html");
            return;
        }
        if (id == e.H2) {
            App.get().start("/web/show", "data_url", "https://yhiot.szyhznkj.net/IOTPlatform/static/xcxhelp/privacy.html");
            return;
        }
        if (id == e.S1) {
            System.exit(0);
        }
        if (id == e.k1) {
            this.d.onClick(view);
        }
        a();
    }
}
