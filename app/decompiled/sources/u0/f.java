package u0;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import java.util.function.Consumer;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class f {
    public static /* synthetic */ void a(Consumer consumer, Dialog dialog, View view) {
        if (consumer != null) {
            consumer.accept(dialog);
        } else {
            dialog.dismiss();
        }
    }

    public static /* synthetic */ void b(Consumer consumer, Dialog dialog, View view) {
        if (consumer != null) {
            consumer.accept(dialog);
        } else {
            dialog.dismiss();
        }
    }

    public static void e(Context context, String str, String str2, String str3, final Consumer consumer, String str4, final Consumer consumer2, boolean z, boolean z2) {
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(context).inflate(ao.f.f79aq, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            dialog.getWindow().setGravity(17);
            dialog.getWindow().setWindowAnimations(ao.j.a);
        }
        dialog.setCancelable(z);
        dialog.setCanceledOnTouchOutside(z2);
        TextView textView = (TextView) viewInflate.findViewById(ao.e.f20an);
        TextView textView2 = (TextView) viewInflate.findViewById(ao.e.ak);
        AppCompatButton appCompatButtonFindViewById = viewInflate.findViewById(ao.e.f19am);
        AppCompatButton appCompatButtonFindViewById2 = viewInflate.findViewById(ao.e.f18al);
        if (str == null || str.isEmpty()) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
        if (str2 == null || str2.isEmpty()) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(str2);
            textView2.setVisibility(0);
        }
        if (str3 == null || str3.isEmpty()) {
            appCompatButtonFindViewById.setVisibility(8);
        } else {
            appCompatButtonFindViewById.setText(str3);
            appCompatButtonFindViewById.setVisibility(0);
            appCompatButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: u0.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f.b(consumer, dialog, view);
                }
            });
        }
        if (str4 == null || str4.isEmpty()) {
            appCompatButtonFindViewById2.setVisibility(8);
        } else {
            appCompatButtonFindViewById2.setText(str4);
            appCompatButtonFindViewById2.setVisibility(0);
            appCompatButtonFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: u0.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f.a(consumer2, dialog, view);
                }
            });
        }
        dialog.show();
    }
}
