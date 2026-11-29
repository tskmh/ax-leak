package vo;

import androidx.camera.view.PreviewView;
import com.github.luben.zstd.BuildConfig;
import p001kotlin.Metadata;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\u000e\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lvo/y3$b;", "Landroid/content/Context;", "context", "Lsn/t;", "cameraPreview", "Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;", "camera2Preview", "Landroidx/camera/view/PreviewView;", "cameraXPreview", "Lsn/h0;", "governmentIdFeed", BuildConfig.FLAVOR, "useCameraXForVideo", "Lsn/i;", "a", "(Lvo/y3$b;Landroid/content/Context;Lsn/t;Lcom/withpersona/sdk2/camera/camera2/Camera2PreviewView;Landroidx/camera/view/PreviewView;Lsn/h0;Z)Lsn/i;", "government-id_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class d {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34550a;

        static {
            int[] iArr = new int[zn.a.values().length];
            try {
                iArr[zn.a.Stream.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[zn.a.Upload.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[zn.a.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f34550a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"vo/d$b", "Lsn/z;", BuildConfig.FLAVOR, "a", "()V", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements sn.z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y3.b f34551a;
        public final /* synthetic */ sn.t b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PreviewView f34552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ sn.h0 f34553d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f34554e;

        public b(y3.b bVar, sn.t tVar, PreviewView previewView, sn.h0 h0Var, boolean z10) {
            this.f34551a = bVar;
            this.b = tVar;
            this.f34552c = previewView;
            this.f34553d = h0Var;
            this.f34554e = z10;
        }

        @Override // sn.z
        public void a() {
            this.b.f(this.f34552c, sn.t.a.BACK, this.f34553d, true, this.f34554e, this.f34551a.D());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        if (r14 == false) goto L12;
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final sn.i a(@org.jetbrains.annotations.NotNull vo.y3.b r8, @org.jetbrains.annotations.NotNull android.content.Context r9, @org.jetbrains.annotations.NotNull sn.t r10, @org.jetbrains.annotations.NotNull com.withpersona.sdk2.camera.camera2.Camera2PreviewView r11, @org.jetbrains.annotations.NotNull androidx.camera.view.PreviewView r12, @org.jetbrains.annotations.NotNull sn.h0 r13, boolean r14) throws android.hardware.camera2.CameraAccessException {
        /*
            java.lang.String r0 = "<this>"
            p001kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "context"
            p001kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "cameraPreview"
            p001kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "camera2Preview"
            p001kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "cameraXPreview"
            p001kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "governmentIdFeed"
            p001kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            zn.a r0 = r8.getVideoCaptureMethod()
            int[] r1 = vo.d.a.f34550a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L3c
            r2 = 2
            if (r0 == r2) goto L3a
            r9 = 3
            if (r0 != r9) goto L34
            goto L3e
        L34:
            zt.l r8 = new zt.l
            r8.<init>()
            throw r8
        L3a:
            if (r14 != 0) goto L3e
        L3c:
            r12 = r13
            goto L61
        L3e:
            zn.a r9 = r8.getVideoCaptureMethod()
            zn.a r11 = zn.a.Upload
            if (r9 != r11) goto L47
            goto L48
        L47:
            r1 = 0
        L48:
            sn.a0$a r14 = r8.getCameraXControllerFactory()
            r9 = r8
            vo.d$b r8 = new vo.d$b
            r11 = r12
            r12 = r13
            r13 = r1
            r8.<init>(r9, r10, r11, r12, r13)
            r7 = r9
            r9 = r8
            r8 = r7
            boolean r8 = r8.getIsAudioRequired()
            sn.a0 r8 = r14.a(r10, r11, r9, r8)
            return r8
        L61:
            android.content.Context r9 = r9.getApplicationContext()
            java.lang.String r10 = "getApplicationContext(...)"
            p001kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)
            un.m0 r10 = un.m0.BACK
            un.k0 r1 = un.f0.b(r9, r10)
            if (r1 != 0) goto L84
            kotlin.jvm.functions.Function1 r8 = r8.D()
            sn.v0 r9 = new sn.v0
            r9.<init>()
            r8.invoke(r9)
            sn.u0 r8 = new sn.u0
            r8.<init>(r11)
            return r8
        L84:
            un.c$a r0 = r8.getCamera2ControllerFactory()
            zn.a r4 = r8.getVideoCaptureMethod()
            ks.a r5 = r8.getWebRtcManager()
            boolean r6 = r8.getIsAudioRequired()
            r2 = r11
            r3 = r12
            un.c r8 = r0.a(r1, r2, r3, r4, r5, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: vo.d.a(vo.y3$b, android.content.Context, sn.t, com.withpersona.sdk2.camera.camera2.Camera2PreviewView, androidx.camera.view.PreviewView, sn.h0, boolean):sn.i");
    }
}
