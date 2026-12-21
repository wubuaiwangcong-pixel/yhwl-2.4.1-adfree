package com.yhwl.scan;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J&\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/yhwl/scan/ScanResultFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "successCallback", "Lcom/yhwl/scan/OnScanSuccessListener;", "getSuccessCallback", "()Lcom/yhwl/scan/OnScanSuccessListener;", "setSuccessCallback", "(Lcom/yhwl/scan/OnScanSuccessListener;)V", "cancelCallback", "Lcom/yhwl/scan/OnScanCancelListener;", "getCancelCallback", "()Lcom/yhwl/scan/OnScanCancelListener;", "setCancelCallback", "(Lcom/yhwl/scan/OnScanCancelListener;)V", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "Companion", "scan_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScanResultFragment extends Fragment {

    @NotNull
    public static final String TAG = "ScanResultFragment";

    @Nullable
    private OnScanCancelListener cancelCallback;
    private ActivityResultLauncher<Intent> launcher;

    @Nullable
    private OnScanSuccessListener successCallback;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(final ScanResultFragment scanResultFragment, ActivityResult activityResult) {
        OnScanSuccessListener onScanSuccessListener;
        if (activityResult.getResultCode() == -1) {
            Intent data = activityResult.getData();
            String stringExtra = data != null ? data.getStringExtra(ScanActivity.EXTRA_RESULT) : null;
            if (stringExtra != null && (onScanSuccessListener = scanResultFragment.successCallback) != null) {
                onScanSuccessListener.onSuccess(stringExtra);
            }
        } else {
            OnScanCancelListener onScanCancelListener = scanResultFragment.cancelCallback;
            if (onScanCancelListener != null) {
                onScanCancelListener.onCancel();
            }
        }
        scanResultFragment.successCallback = null;
        scanResultFragment.cancelCallback = null;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.yhwl.scan.m
            @Override // java.lang.Runnable
            public final void run() {
                ScanResultFragment.onCreate$lambda$1$lambda$0(this.b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1$lambda$0(ScanResultFragment scanResultFragment) {
        if (scanResultFragment.getParentFragmentManager().isDestroyed()) {
            return;
        }
        scanResultFragment.getParentFragmentManager().beginTransaction().remove(scanResultFragment).commitAllowingStateLoss();
    }

    @Nullable
    public final OnScanCancelListener getCancelCallback() {
        return this.cancelCallback;
    }

    @Nullable
    public final OnScanSuccessListener getSuccessCallback() {
        return this.successCallback;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.yhwl.scan.n
            public final void onActivityResult(Object obj) {
                ScanResultFragment.onCreate$lambda$1(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.launcher = activityResultLauncherRegisterForActivityResult;
        if (activityResultLauncherRegisterForActivityResult == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launcher");
            activityResultLauncherRegisterForActivityResult = null;
        }
        activityResultLauncherRegisterForActivityResult.launch(new Intent(requireContext(), (Class<?>) ScanActivity.class));
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return null;
    }

    public final void setCancelCallback(@Nullable OnScanCancelListener onScanCancelListener) {
        this.cancelCallback = onScanCancelListener;
    }

    public final void setSuccessCallback(@Nullable OnScanSuccessListener onScanSuccessListener) {
        this.successCallback = onScanSuccessListener;
    }
}
