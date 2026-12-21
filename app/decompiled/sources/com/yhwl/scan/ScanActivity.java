package com.yhwl.scan;

import android.content.Context;
import android.content.Intent;
import android.media.Image;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.cl;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 42\u00020\u0001:\u000245B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020$H\u0014J\b\u0010(\u001a\u00020$H\u0002J\b\u0010)\u001a\u00020$H\u0002J\u0010\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020 H\u0002J\b\u0010,\u001a\u00020$H\u0002J\u0010\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020/H\u0002J\b\u00100\u001a\u00020$H\u0002J\b\u00101\u001a\u00020\u001cH\u0002J\u0010\u00102\u001a\u00020$2\u0006\u00103\u001a\u00020 H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010 0 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\"0\"0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/yhwl/scan/ScanActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "previewView", "Landroidx/camera/view/PreviewView;", "btnBack", "Landroid/view/View;", "btnAlbum", "btnFlash", "ivFlash", "Landroid/widget/ImageView;", "tvFlash", "Landroid/widget/TextView;", "camera", "Landroidx/camera/core/Camera;", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "analysisExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getAnalysisExecutor", "()Ljava/util/concurrent/ExecutorService;", "analysisExecutor$delegate", "Lkotlin/Lazy;", "permissionTipDialog", "Lcom/yhwl/scan/PermissionTipFloatDialog;", "hasResult", "", "flashEnabled", "cameraPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "pickImageLauncher", "Landroidx/activity/result/PickVisualMediaRequest;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "bindCamera", "unbindCamera", "onScanSuccess", "text", "openAlbum", "recognizeFromUri", "uri", "Landroid/net/Uri;", "toggleFlash", "hasCameraPermission", "toast", cl.h, "Companion", "BarcodeAnalyzer", "scan_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScanActivity extends AppCompatActivity {

    @NotNull
    public static final String EXTRA_RESULT = "scan_result";

    /* JADX INFO: renamed from: analysisExecutor$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy analysisExecutor = LazyKt.lazy(new Function0() { // from class: com.yhwl.scan.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Executors.newSingleThreadExecutor();
        }
    });
    private View btnAlbum;
    private View btnBack;
    private View btnFlash;

    @Nullable
    private Camera camera;

    @NotNull
    private final ActivityResultLauncher<String> cameraPermissionLauncher;

    @Nullable
    private ProcessCameraProvider cameraProvider;
    private volatile boolean flashEnabled;
    private volatile boolean hasResult;
    private ImageView ivFlash;

    @Nullable
    private PermissionTipFloatDialog permissionTipDialog;

    @NotNull
    private final ActivityResultLauncher<PickVisualMediaRequest> pickImageLauncher;
    private PreviewView previewView;
    private TextView tvFlash;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/yhwl/scan/ScanActivity$BarcodeAnalyzer;", "Landroidx/camera/core/ImageAnalysis$Analyzer;", "onSuccess", "Lkotlin/Function1;", "", "", "<init>", "(Lcom/yhwl/scan/ScanActivity;Lkotlin/jvm/functions/Function1;)V", "analyzing", "", "analyze", "image", "Landroidx/camera/core/ImageProxy;", "scan_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class BarcodeAnalyzer implements ImageAnalysis.Analyzer {
        private volatile boolean analyzing;

        @NotNull
        private final Function1<String, Unit> onSuccess;
        final /* synthetic */ ScanActivity this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public BarcodeAnalyzer(@NotNull ScanActivity scanActivity, Function1<? super String, Unit> onSuccess) {
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            this.this$0 = scanActivity;
            this.onSuccess = onSuccess;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit analyze$lambda$1(ScanActivity scanActivity, BarcodeAnalyzer barcodeAnalyzer, List list) {
            Intrinsics.checkNotNull(list);
            Barcode barcode = (Barcode) CollectionsKt.firstOrNull(list);
            String rawValue = barcode != null ? barcode.getRawValue() : null;
            if (rawValue != null && !scanActivity.hasResult) {
                barcodeAnalyzer.onSuccess.invoke(rawValue);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void analyze$lambda$3(ImageProxy imageProxy, BarcodeAnalyzer barcodeAnalyzer, Task it) {
            Intrinsics.checkNotNullParameter(it, "it");
            imageProxy.close();
            barcodeAnalyzer.analyzing = false;
        }

        public void analyze(@NotNull final ImageProxy image) {
            Intrinsics.checkNotNullParameter(image, "image");
            if (this.analyzing || this.this$0.hasResult) {
                image.close();
                return;
            }
            this.analyzing = true;
            Image image2 = image.getImage();
            if (image2 == null) {
                image.close();
                this.analyzing = false;
                return;
            }
            InputImage inputImageFromMediaImage = InputImage.fromMediaImage(image2, image.getImageInfo().getRotationDegrees());
            Intrinsics.checkNotNullExpressionValue(inputImageFromMediaImage, "fromMediaImage(...)");
            BarcodeScannerOptions barcodeScannerOptionsBuild = new BarcodeScannerOptions.Builder().setBarcodeFormats(bc.e, new int[0]).build();
            Intrinsics.checkNotNullExpressionValue(barcodeScannerOptionsBuild, "build(...)");
            BarcodeScanner client = BarcodeScanning.getClient(barcodeScannerOptionsBuild);
            Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
            Task taskProcess = client.process(inputImageFromMediaImage);
            final ScanActivity scanActivity = this.this$0;
            final Function1 function1 = new Function1() { // from class: com.yhwl.scan.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScanActivity.BarcodeAnalyzer.analyze$lambda$1(scanActivity, this, (List) obj);
                }
            };
            taskProcess.addOnSuccessListener(new OnSuccessListener() { // from class: com.yhwl.scan.j
                public final void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            }).addOnCompleteListener(new OnCompleteListener() { // from class: com.yhwl.scan.k
                public final void onComplete(Task task) {
                    ScanActivity.BarcodeAnalyzer.analyze$lambda$3(image, this, task);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.yhwl.scan.l
                public final void onFailure(Exception exc) {
                    Intrinsics.checkNotNullParameter(exc, "it");
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.yhwl.scan.ScanActivity$recognizeFromUri$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.yhwl.scan.ScanActivity$recognizeFromUri$1", f = "ScanActivity.kt", i = {1, 1, 1}, l = {229, 238}, m = "invokeSuspend", n = {"inputImage", "options", "scanner"}, s = {"L$0", "L$1", "L$2"})
    @SourceDebugExtension({"SMAP\nScanActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanActivity.kt\ncom/yhwl/scan/ScanActivity$recognizeFromUri$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,357:1\n1#2:358\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $uri;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Uri uri, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScanActivity.this.new AnonymousClass1(this.$uri, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x008e, code lost:
        
            if (r9 == r0) goto L19;
         */
        /* JADX WARN: Type inference failed for: r9v1, types: [android.content.Context, com.yhwl.scan.ScanActivity] */
        /* JADX WARN: Type inference failed for: r9v18, types: [android.content.Context, com.yhwl.scan.ScanActivity] */
        /* JADX WARN: Type inference failed for: r9v23, types: [android.content.Context, com.yhwl.scan.ScanActivity] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String str = null;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher io = Dispatchers.getIO();
                    ScanActivity$recognizeFromUri$1$inputImage$1 scanActivity$recognizeFromUri$1$inputImage$1 = new ScanActivity$recognizeFromUri$1$inputImage$1(ScanActivity.this, this.$uri, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(io, scanActivity$recognizeFromUri$1$inputImage$1, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                List list = (List) obj;
                if (list.isEmpty()) {
                    ?? r9 = ScanActivity.this;
                    String string = r9.getString(R.string.scan_no_qrcode_in_image);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    r9.toast(string);
                    if (ScanActivity.this.hasCameraPermission()) {
                        ScanActivity.this.bindCamera();
                    }
                } else {
                    Intrinsics.checkNotNull(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String rawValue = ((Barcode) it.next()).getRawValue();
                        if (rawValue != null) {
                            str = rawValue;
                            break;
                        }
                    }
                    if (str != null) {
                        ScanActivity.this.onScanSuccess(str);
                    } else {
                        ?? r10 = ScanActivity.this;
                        String string2 = r10.getString(R.string.scan_no_qrcode_in_image);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        r10.toast(string2);
                        if (ScanActivity.this.hasCameraPermission()) {
                            ScanActivity.this.bindCamera();
                        }
                    }
                }
                return Unit.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(obj, "withContext(...)");
                InputImage inputImage = (InputImage) obj;
                BarcodeScannerOptions barcodeScannerOptionsBuild = new BarcodeScannerOptions.Builder().setBarcodeFormats(bc.e, new int[0]).build();
                Intrinsics.checkNotNullExpressionValue(barcodeScannerOptionsBuild, "build(...)");
                BarcodeScanner client = BarcodeScanning.getClient(barcodeScannerOptionsBuild);
                Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
                CoroutineDispatcher io2 = Dispatchers.getIO();
                ScanActivity$recognizeFromUri$1$barcodes$1 scanActivity$recognizeFromUri$1$barcodes$1 = new ScanActivity$recognizeFromUri$1$barcodes$1(client, inputImage, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(inputImage);
                this.L$1 = SpillingKt.nullOutSpilledVariable(barcodeScannerOptionsBuild);
                this.L$2 = SpillingKt.nullOutSpilledVariable(client);
                this.label = 2;
                obj = BuildersKt.withContext(io2, scanActivity$recognizeFromUri$1$barcodes$1, this);
            } catch (Exception unused) {
                ?? r11 = ScanActivity.this;
                String string3 = r11.getString(R.string.scan_recognize_failed);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                r11.toast(string3);
                if (ScanActivity.this.hasCameraPermission()) {
                    ScanActivity.this.bindCamera();
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ScanActivity() {
        ActivityResultLauncher<String> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.yhwl.scan.d
            public final void onActivityResult(Object obj) {
                ScanActivity.cameraPermissionLauncher$lambda$1(this.a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.cameraPermissionLauncher = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), new ActivityResultCallback() { // from class: com.yhwl.scan.e
            public final void onActivityResult(Object obj) {
                ScanActivity.pickImageLauncher$lambda$2(this.a, (Uri) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.pickImageLauncher = activityResultLauncherRegisterForActivityResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void bindCamera() {
        final ListenableFuture processCameraProvider = ProcessCameraProvider.getInstance(this);
        Intrinsics.checkNotNullExpressionValue(processCameraProvider, "getInstance(...)");
        processCameraProvider.addListener(new Runnable() { // from class: com.yhwl.scan.b
            @Override // java.lang.Runnable
            public final void run() {
                ScanActivity.bindCamera$lambda$10(processCameraProvider, this);
            }
        }, ContextCompat.getMainExecutor(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void bindCamera$lambda$10(ListenableFuture listenableFuture, final ScanActivity scanActivity) {
        CameraInfo cameraInfo;
        try {
            ProcessCameraProvider processCameraProvider = (ProcessCameraProvider) listenableFuture.get();
            scanActivity.cameraProvider = processCameraProvider;
            UseCase useCaseBuild = new Preview.Builder().build();
            PreviewView previewView = scanActivity.previewView;
            View view = null;
            if (previewView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewView");
                previewView = null;
            }
            useCaseBuild.setSurfaceProvider(previewView.getSurfaceProvider());
            Intrinsics.checkNotNullExpressionValue(useCaseBuild, "also(...)");
            CameraSelector DEFAULT_BACK_CAMERA = CameraSelector.DEFAULT_BACK_CAMERA;
            Intrinsics.checkNotNullExpressionValue(DEFAULT_BACK_CAMERA, "DEFAULT_BACK_CAMERA");
            int i = 0;
            UseCase useCaseBuild2 = new ImageAnalysis.Builder().setBackpressureStrategy(0).build();
            useCaseBuild2.setAnalyzer(scanActivity.getAnalysisExecutor(), new BarcodeAnalyzer(scanActivity, new Function1() { // from class: com.yhwl.scan.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScanActivity.bindCamera$lambda$10$lambda$8$lambda$7(this.b, (String) obj);
                }
            }));
            Intrinsics.checkNotNullExpressionValue(useCaseBuild2, "also(...)");
            processCameraProvider.unbindAll();
            Camera cameraBindToLifecycle = processCameraProvider.bindToLifecycle(scanActivity, DEFAULT_BACK_CAMERA, new UseCase[]{useCaseBuild, useCaseBuild2});
            scanActivity.camera = cameraBindToLifecycle;
            if (cameraBindToLifecycle == null || (cameraInfo = cameraBindToLifecycle.getCameraInfo()) == null) {
                return;
            }
            boolean zHasFlashUnit = cameraInfo.hasFlashUnit();
            View view2 = scanActivity.btnFlash;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnFlash");
            } else {
                view = view2;
            }
            if (!zHasFlashUnit) {
                i = 8;
            }
            view.setVisibility(i);
        } catch (Exception unused) {
            String string = scanActivity.getString(R.string.scan_camera_open_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            scanActivity.toast(string);
            scanActivity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindCamera$lambda$10$lambda$8$lambda$7(ScanActivity scanActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        scanActivity.onScanSuccess(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void cameraPermissionLauncher$lambda$1(ScanActivity scanActivity, Boolean bool) {
        PermissionTipFloatDialog permissionTipFloatDialog = scanActivity.permissionTipDialog;
        if (permissionTipFloatDialog != null) {
            Intrinsics.checkNotNull(permissionTipFloatDialog);
            if (permissionTipFloatDialog.isVisible()) {
                PermissionTipFloatDialog permissionTipFloatDialog2 = scanActivity.permissionTipDialog;
                Intrinsics.checkNotNull(permissionTipFloatDialog2);
                permissionTipFloatDialog2.dismiss();
                scanActivity.permissionTipDialog = null;
            }
        }
        if (bool.booleanValue()) {
            scanActivity.bindCamera();
            return;
        }
        String string = scanActivity.getString(R.string.scan_perm_camera_denied);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        scanActivity.toast(string);
        scanActivity.finish();
    }

    private final ExecutorService getAnalysisExecutor() {
        return (ExecutorService) this.analysisExecutor.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean hasCameraPermission() {
        return ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onScanSuccess(String text) {
        if (this.hasResult) {
            return;
        }
        this.hasResult = true;
        unbindCamera();
        Intent intentPutExtra = new Intent().putExtra(EXTRA_RESULT, text);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        setResult(-1, intentPutExtra);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openAlbum() {
        this.pickImageLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickImageLauncher$lambda$2(ScanActivity scanActivity, Uri uri) {
        if (uri != null) {
            scanActivity.recognizeFromUri(uri);
        }
    }

    private final void recognizeFromUri(Uri uri) {
        unbindCamera();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(uri, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void toast(String msg) {
        Toast.makeText((Context) this, (CharSequence) msg, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void toggleFlash() {
        Camera camera = this.camera;
        if (camera == null) {
            return;
        }
        if (!camera.getCameraInfo().hasFlashUnit()) {
            String string = getString(R.string.scan_open_flash_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            toast(string);
            return;
        }
        try {
            this.flashEnabled = !this.flashEnabled;
            camera.getCameraControl().enableTorch(this.flashEnabled);
            ImageView imageView = this.ivFlash;
            TextView textView = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivFlash");
                imageView = null;
            }
            imageView.setAlpha(this.flashEnabled ? 1.0f : 0.6f);
            TextView textView2 = this.tvFlash;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvFlash");
            } else {
                textView = textView2;
            }
            textView.setText(getString(this.flashEnabled ? R.string.scan_flash_off : R.string.scan_flash_on));
        } catch (Exception unused) {
            String string2 = getString(R.string.scan_open_flash_failed);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            toast(string2);
        }
    }

    private final void unbindCamera() {
        ProcessCameraProvider processCameraProvider = this.cameraProvider;
        if (processCameraProvider != null) {
            processCameraProvider.unbindAll();
        }
        this.camera = null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scan);
        PreviewView previewViewFindViewById = findViewById(R.id.previewView);
        Intrinsics.checkNotNullExpressionValue(previewViewFindViewById, "findViewById(...)");
        this.previewView = previewViewFindViewById;
        View viewFindViewById = findViewById(R.id.btnBack);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.btnBack = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.btnAlbum);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.btnAlbum = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.btnFlash);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.btnFlash = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ivFlash);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivFlash = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.tvFlash);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvFlash = (TextView) viewFindViewById5;
        View view = this.btnBack;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnBack");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.yhwl.scan.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.b.finish();
            }
        });
        View view3 = this.btnAlbum;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnAlbum");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: com.yhwl.scan.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                this.b.openAlbum();
            }
        });
        View view4 = this.btnFlash;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnFlash");
        } else {
            view2 = view4;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.yhwl.scan.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                this.b.toggleFlash();
            }
        });
        if (hasCameraPermission()) {
            bindCamera();
            return;
        }
        if (this.permissionTipDialog == null) {
            this.permissionTipDialog = PermissionTipFloatDialog.newInstance("为了识别二维码，保存扫码结果和截图，需要使用相机和访问存储空间！");
        }
        PermissionTipFloatDialog permissionTipFloatDialog = this.permissionTipDialog;
        if (permissionTipFloatDialog != null) {
            permissionTipFloatDialog.show(getSupportFragmentManager(), "PermissionTip");
        }
        this.cameraPermissionLauncher.launch("android.permission.CAMERA");
    }

    public void onDestroy() {
        unbindCamera();
        if (!getAnalysisExecutor().isShutdown()) {
            getAnalysisExecutor().shutdown();
        }
        super.onDestroy();
    }
}
