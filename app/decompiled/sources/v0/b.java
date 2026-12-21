package v0;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import ao.j;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class b extends Dialog {
    public String b;
    public boolean c;
    public TextView d;

    public b(Context context) {
        super(context, j.b);
        this.b = "加载中...";
        this.c = false;
        setOwnerActivity((Activity) context);
    }

    public static /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return i == 4;
    }

    public void c(String str) {
        this.b = str;
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (getOwnerActivity() == null || getOwnerActivity().isFinishing()) {
            return;
        }
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ao.f.f81as);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
        TextView textView = (TextView) findViewById(ao.e.i2);
        this.d = textView;
        textView.setText(this.b);
        setCancelable(this.c);
        setCanceledOnTouchOutside(this.c);
        if (this.c) {
            return;
        }
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: v0.a
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return b.a(dialogInterface, i, keyEvent);
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        if (getOwnerActivity() == null || getOwnerActivity().isFinishing()) {
            return;
        }
        super.show();
    }

    public b(Context context, String str, boolean z) {
        super(context, j.b);
        this.b = str;
        this.c = z;
        setOwnerActivity((Activity) context);
    }
}
