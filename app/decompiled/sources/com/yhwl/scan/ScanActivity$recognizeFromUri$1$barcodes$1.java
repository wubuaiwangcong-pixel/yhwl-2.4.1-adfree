package com.yhwl.scan;

import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.tasks.TasksKt;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lcom/google/mlkit/vision/barcode/common/Barcode;", "kotlin.jvm.PlatformType", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.yhwl.scan.ScanActivity$recognizeFromUri$1$barcodes$1", f = "ScanActivity.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
public final class ScanActivity$recognizeFromUri$1$barcodes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<Barcode>>, Object> {
    final /* synthetic */ InputImage $inputImage;
    final /* synthetic */ BarcodeScanner $scanner;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanActivity$recognizeFromUri$1$barcodes$1(BarcodeScanner barcodeScanner, InputImage inputImage, Continuation<? super ScanActivity$recognizeFromUri$1$barcodes$1> continuation) {
        super(2, continuation);
        this.$scanner = barcodeScanner;
        this.$inputImage = inputImage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScanActivity$recognizeFromUri$1$barcodes$1(this.$scanner, this.$inputImage, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        Task taskProcess = this.$scanner.process(this.$inputImage);
        Intrinsics.checkNotNullExpressionValue(taskProcess, "process(...)");
        this.label = 1;
        Object objAwait = TasksKt.await(taskProcess, this);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<Barcode>> continuation) {
        return ((ScanActivity$recognizeFromUri$1$barcodes$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
