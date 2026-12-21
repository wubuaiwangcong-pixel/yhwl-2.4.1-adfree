package com.yhwl.scan;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class PermissionTipFloatDialog extends DialogFragment {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private String tipDesc;

    public static PermissionTipFloatDialog newInstance(String str) {
        PermissionTipFloatDialog permissionTipFloatDialog = new PermissionTipFloatDialog();
        permissionTipFloatDialog.tipDesc = str;
        return permissionTipFloatDialog;
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        getDialog().requestWindowFeature(1);
        View viewInflate = layoutInflater.inflate(R.layout.permission_tip_layout, viewGroup, false);
        ((TextView) viewInflate.findViewById(R.id.tv_permission_desc)).setText(this.tipDesc);
        getDialog().setCancelable(false);
        getDialog().setCanceledOnTouchOutside(false);
        return viewInflate;
    }

    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || dialog.getWindow() == null) {
            return;
        }
        Window window = dialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 48;
        attributes.width = -1;
        attributes.height = -2;
        attributes.dimAmount = 0.0f;
        window.setAttributes(attributes);
        window.setBackgroundDrawableResource(android.R.color.transparent);
    }
}
