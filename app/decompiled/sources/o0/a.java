package o0;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import ao.d;
import ao.e;
import ao.f;
import ao.i;
import ao.j;
import com.yhwl.myapplication.main.activity.SplashActivity;
import com.yhwl.myapplication.zcom.App;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class a implements View.OnClickListener {
    public Context b;
    public Dialog c;
    public AppCompatTextView d;
    public View.OnClickListener e;

    /* JADX INFO: renamed from: o0.a$a, reason: collision with other inner class name */
    public class C0043a extends ClickableSpan {
        public C0043a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            App.get().start("/web/show", "data_url", "https://yhiot.szyhznkj.net/IOTPlatform/static/xcxhelp/protocol.html");
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor("#ff0099cc"));
        }
    }

    public class b extends ClickableSpan {
        public b() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            App.get().start("/web/show", "data_url", "https://yhiot.szyhznkj.net/IOTPlatform/static/xcxhelp/privacy.html");
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor("#ff0099cc"));
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((SplashActivity) a.this.b).ad();
        }
    }

    public a(Context context, View.OnClickListener onClickListener) {
        this.b = context;
        this.e = onClickListener;
    }

    public void b() {
        Dialog dialog = this.c;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final void c() {
        View viewInflate = LayoutInflater.from(this.b).inflate(f.f78ap, (ViewGroup) null);
        viewInflate.findViewById(e.S1).setOnClickListener(this);
        viewInflate.findViewById(e.k1).setOnClickListener(this);
        this.d = viewInflate.findViewById(e.c3);
        Dialog dialog = new Dialog(this.b);
        this.c = dialog;
        dialog.requestWindowFeature(1);
        this.c.setContentView(viewInflate);
        this.c.getWindow().setLayout(App.get().dp2Px(321), -2);
        this.c.getWindow().setWindowAnimations(j.c);
        this.c.getWindow().setBackgroundDrawableResource(d.ae);
        this.c.setCanceledOnTouchOutside(false);
        this.c.setCancelable(false);
        e();
    }

    public Dialog d() {
        if (this.c == null) {
            c();
        }
        this.c.show();
        return this.c;
    }

    public final void e() {
        String string = this.b.getString(i.g);
        SpannableString spannableString = new SpannableString(string);
        C0043a c0043a = new C0043a();
        b bVar = new b();
        int iIndexOf = string.indexOf("服务协议");
        spannableString.setSpan(c0043a, iIndexOf, iIndexOf + 4, 33);
        int iIndexOf2 = string.indexOf("隐私政策");
        spannableString.setSpan(bVar, iIndexOf2, iIndexOf2 + 4, 33);
        this.d.setText(spannableString);
        this.d.setMovementMethod(LinkMovementMethod.getInstance());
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
            new o0.b(this.b, new c()).c();
        } else if (id == e.k1) {
            this.e.onClick(view);
        }
        b();
    }
}
