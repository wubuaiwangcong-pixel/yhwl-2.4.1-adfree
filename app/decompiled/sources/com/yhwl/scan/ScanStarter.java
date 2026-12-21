package com.yhwl.scan;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/yhwl/scan/ScanStarter;", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "successCallback", "Lcom/yhwl/scan/OnScanSuccessListener;", "cancelCallback", "Lcom/yhwl/scan/OnScanCancelListener;", "onSuccess", "callback", "onCancel", "open", "", "Companion", "scan_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScanStarter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final FragmentActivity activity;

    @Nullable
    private OnScanCancelListener cancelCallback;

    @Nullable
    private OnScanSuccessListener successCallback;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/yhwl/scan/ScanStarter$Companion;", "", "<init>", "()V", "with", "Lcom/yhwl/scan/ScanStarter;", "activity", "Landroidx/fragment/app/FragmentActivity;", "scan_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ScanStarter with(@NotNull FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return new ScanStarter(activity, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ ScanStarter(FragmentActivity fragmentActivity, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity);
    }

    @JvmStatic
    @NotNull
    public static final ScanStarter with(@NotNull FragmentActivity fragmentActivity) {
        return INSTANCE.with(fragmentActivity);
    }

    @NotNull
    public final ScanStarter onCancel(@NotNull OnScanCancelListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.cancelCallback = callback;
        return this;
    }

    @NotNull
    public final ScanStarter onSuccess(@NotNull OnScanSuccessListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.successCallback = callback;
        return this;
    }

    public final void open() {
        FragmentManager supportFragmentManager = this.activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ScanResultFragment scanResultFragment = new ScanResultFragment();
        scanResultFragment.setSuccessCallback(this.successCallback);
        scanResultFragment.setCancelCallback(this.cancelCallback);
        supportFragmentManager.beginTransaction().add(scanResultFragment, ScanResultFragment.TAG).commitNowAllowingStateLoss();
    }

    private ScanStarter(FragmentActivity fragmentActivity) {
        this.activity = fragmentActivity;
    }
}
