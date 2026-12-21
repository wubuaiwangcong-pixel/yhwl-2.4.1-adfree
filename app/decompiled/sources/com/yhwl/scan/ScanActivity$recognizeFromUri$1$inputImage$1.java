package com.yhwl.scan;

import android.net.Uri;
import com.google.mlkit.vision.common.InputImage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/google/mlkit/vision/common/InputImage;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.yhwl.scan.ScanActivity$recognizeFromUri$1$inputImage$1", f = "ScanActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ScanActivity$recognizeFromUri$1$inputImage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InputImage>, Object> {
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ ScanActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanActivity$recognizeFromUri$1$inputImage$1(ScanActivity scanActivity, Uri uri, Continuation<? super ScanActivity$recognizeFromUri$1$inputImage$1> continuation) {
        super(2, continuation);
        this.this$0 = scanActivity;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScanActivity$recognizeFromUri$1$inputImage$1(this.this$0, this.$uri, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return InputImage.fromFilePath(this.this$0, this.$uri);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InputImage> continuation) {
        return ((ScanActivity$recognizeFromUri$1$inputImage$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
