package ay;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import ao.d;
import ao.e;
import ao.f;
import ao.j;
import com.umeng.umcrash.custom_exception.UMCustomLogInfoBuilder;
import com.yhwl.myapplication.zcom.App;
import x0.q;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class c extends Dialog {
    public final q b;

    public c(Context context, q qVar) {
        super(context);
        this.b = qVar;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(f.f82at);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(d.ae);
            window.setLayout(App.get().dp2Px(321), -2);
            window.setWindowAnimations(j.c);
        }
        AppCompatTextView appCompatTextViewFindViewById = findViewById(e.t2);
        AppCompatTextView appCompatTextViewFindViewById2 = findViewById(e.s2);
        AppCompatTextView appCompatTextViewFindViewById3 = findViewById(e.r2);
        appCompatTextViewFindViewById.setText(this.b.c());
        appCompatTextViewFindViewById2.setText(this.b.b());
        appCompatTextViewFindViewById3.setText((this.b.a() == null ? "" : this.b.a()).replace("<br>", UMCustomLogInfoBuilder.LINE_SEP));
        findViewById(e.q2).setOnClickListener(new View.OnClickListener() { // from class: ay.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.b.dismiss();
            }
        });
    }
}
