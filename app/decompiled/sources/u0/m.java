package u0;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatButton;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class m {

    public class a implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public interface b {
        void onCancel();

        void onSuccess(String str);
    }

    public static /* synthetic */ void a(EditText editText, EditText editText2, b bVar, AlertDialog alertDialog, View view) {
        String strTrim = editText.getText().toString().trim();
        String strTrim2 = editText2.getText().toString().trim();
        boolean zMatches = strTrim.matches("^(?=(.*[a-z])?(.*[A-Z])?(.*[0-9])?(.*[@#$%^&+=!])?)(?:(?=.*[a-z])(?=.*[A-Z])|(?=.*[a-z])(?=.*[0-9])|(?=.*[a-z])(?=.*[`~!@#$%^&*()\\-_=+\\[\\]{}|;:'\",.<>/?])|(?=.*[A-Z])(?=.*[0-9])|(?=.*[A-Z])(?=.*[`~!@#$%^&*()\\-_=+\\[\\]{}|;:'\",.<>/?])|(?=.*[0-9])(?=.*[`~!@#$%^&*()\\-_=+\\[\\]{}|;:'\",.<>/?])).{8,}$");
        boolean z = strTrim.equals(strTrim2) && !strTrim.isEmpty();
        if (strTrim.isEmpty()) {
            q0.j.c().f("密码不能为空");
            return;
        }
        if (!zMatches) {
            q0.j.c().f("密码至少8位，且不可为纯数字、纯特殊字符、纯大小写字母");
        } else {
            if (!z) {
                q0.j.c().f("两次输入的密码不一致");
                return;
            }
            if (bVar != null) {
                bVar.onSuccess(strTrim);
            }
            alertDialog.dismiss();
        }
    }

    public static /* synthetic */ void b(boolean[] zArr, EditText editText, ImageView imageView, View view) {
        boolean z = zArr[0];
        zArr[0] = !z;
        if (z) {
            editText.setInputType(129);
            imageView.setImageResource(ao.d.i);
        } else {
            editText.setInputType(144);
            imageView.setImageResource(ao.d.h);
        }
        editText.setSelection(editText.getText().length());
    }

    public static /* synthetic */ boolean c(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return i == 4;
    }

    public static /* synthetic */ void d(b bVar, View view) {
        if (bVar != null) {
            bVar.onCancel();
        }
    }

    public static void i(final EditText editText, final ImageView imageView) {
        final boolean[] zArr = {false};
        imageView.setImageResource(ao.d.i);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: u0.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.b(zArr, editText, imageView, view);
            }
        });
    }

    public static void j(Context context, final b bVar, Boolean bool) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View viewInflate = LayoutInflater.from(context).inflate(ao.f.f85aw, (ViewGroup) null);
        final EditText editText = (EditText) viewInflate.findViewById(ao.e.f22ap);
        final EditText editText2 = (EditText) viewInflate.findViewById(ao.e.f23aq);
        ImageView imageView = (ImageView) viewInflate.findViewById(ao.e.f39bj);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(ao.e.f40bk);
        Button button = (Button) viewInflate.findViewById(ao.e.j);
        AppCompatButton appCompatButtonFindViewById = viewInflate.findViewById(ao.e.h);
        final AlertDialog alertDialogCreate = builder.setView(viewInflate).setCancelable(bool.booleanValue()).create();
        i(editText, imageView);
        i(editText2, imageView2);
        a aVar = new a();
        editText.addTextChangedListener(aVar);
        editText2.addTextChangedListener(aVar);
        appCompatButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: u0.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.d(bVar, view);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: u0.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.a(editText, editText2, bVar, alertDialogCreate, view);
            }
        });
        alertDialogCreate.show();
        alertDialogCreate.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: u0.k
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return m.c(dialogInterface, i, keyEvent);
            }
        });
    }
}
