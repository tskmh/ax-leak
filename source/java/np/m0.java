package np;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.internal.network.UpdateInquirySessionRequest;
import java.util.concurrent.CancellationException;
import nr.SilentNetworkAuthConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u001fB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0016*\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010#¨\u0006$"}, d2 = {"Lnp/m0;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lnr/b$a;", "silentNetworkAuthWorkerFactory", "Lup/w;", NotificationCompat.CATEGORY_SERVICE, "<init>", "(Landroid/content/Context;Lnr/b$a;Lup/w;)V", BuildConfig.FLAVOR, "sessionToken", "checkUrl", BuildConfig.FLAVOR, "timeoutSeconds", BuildConfig.FLAVOR, "c", "(Ljava/lang/String;Ljava/lang/String;ILeu/b;)Ljava/lang/Object;", "Lzt/n;", "Lnr/d$b;", "d", "(Ljava/lang/String;ILeu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest;", "g", "(Lnr/d$b;)Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest;", BuildConfig.FLAVOR, "f", "(Ljava/lang/Throwable;)Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest;", "request", "e", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest;Leu/b;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "b", "Lnr/b$a;", "Lup/w;", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final nr.b.a silentNetworkAuthWorkerFactory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final up.w service;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.SilentNetworkAuthenticationOrchestrator", f = "SilentNetworkAuthenticationOrchestrator.kt", l = {29, MotionEventCompat.AXIS_GENERIC_3}, m = "perform")
    public static final class b extends gu.d {
        public int A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f26395t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f26396u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f26397v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f26398w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f26399x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public /* synthetic */ Object f26400y;

        public b(eu.b<? super b> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f26400y = obj;
            this.A |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return m0.this.c(null, null, 0, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.SilentNetworkAuthenticationOrchestrator", f = "SilentNetworkAuthenticationOrchestrator.kt", l = {MotionEventCompat.AXIS_GENERIC_12}, m = "runSna-0E7RQCE")
    public static final class c extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f26402t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f26403u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f26404v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f26405w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f26407y;

        public c(eu.b<? super c> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f26405w = obj;
            this.f26407y |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            Object objD = m0.this.d(null, 0, this);
            return objD == fu.c.e() ? objD : zt.n.a(objD);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.SilentNetworkAuthenticationOrchestrator", f = "SilentNetworkAuthenticationOrchestrator.kt", l = {70}, m = "sendUpdate")
    public static final class d extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f26408t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f26409u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f26410v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f26412x;

        public d(eu.b<? super d> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f26410v = obj;
            this.f26412x |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return m0.this.e(null, null, this);
        }
    }

    public m0(@NotNull Context applicationContext, @NotNull nr.b.a silentNetworkAuthWorkerFactory, @NotNull up.w service) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(silentNetworkAuthWorkerFactory, "silentNetworkAuthWorkerFactory");
        Intrinsics.checkNotNullParameter(service, "service");
        this.applicationContext = applicationContext;
        this.silentNetworkAuthWorkerFactory = silentNetworkAuthWorkerFactory;
        this.service = service;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009d, code lost:
    
        if (e(r6, r2, r0) == r1) goto L25;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7, int r8, @org.jetbrains.annotations.NotNull eu.b<? super p001kotlin.Unit> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof np.m0.b
            if (r0 == 0) goto L13
            r0 = r9
            np.m0$b r0 = (np.m0.b) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            np.m0$b r0 = new np.m0$b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f26400y
            java.lang.Object r1 = fu.c.e()
            int r2 = r0.A
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L55
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.f26398w
            com.withpersona.sdk2.inquiry.internal.network.UpdateInquirySessionRequest r6 = (com.withpersona.sdk2.inquiry.internal.network.UpdateInquirySessionRequest) r6
            java.lang.Object r6 = r0.f26396u
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.f26395t
            java.lang.String r6 = (java.lang.String) r6
            zt.o.b(r9)
            goto La0
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            int r8 = r0.f26399x
            java.lang.Object r6 = r0.f26396u
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.f26395t
            java.lang.String r6 = (java.lang.String) r6
            zt.o.b(r9)
            zt.n r9 = (zt.n) r9
            java.lang.Object r9 = r9.getValue()
            goto L6b
        L55:
            zt.o.b(r9)
            r0.f26395t = r6
            java.lang.Object r9 = gu.l.a(r7)
            r0.f26396u = r9
            r0.f26399x = r8
            r0.A = r4
            java.lang.Object r9 = r5.d(r7, r8, r0)
            if (r9 != r1) goto L6b
            goto L9f
        L6b:
            java.lang.Throwable r2 = zt.n.e(r9)
            if (r2 != 0) goto L79
            r2 = r9
            nr.d$b r2 = (nr.d.b) r2
            com.withpersona.sdk2.inquiry.internal.network.UpdateInquirySessionRequest r2 = r5.g(r2)
            goto L7d
        L79:
            com.withpersona.sdk2.inquiry.internal.network.UpdateInquirySessionRequest r2 = r5.f(r2)
        L7d:
            java.lang.Object r4 = gu.l.a(r6)
            r0.f26395t = r4
            java.lang.Object r7 = gu.l.a(r7)
            r0.f26396u = r7
            java.lang.Object r7 = gu.l.a(r9)
            r0.f26397v = r7
            java.lang.Object r7 = gu.l.a(r2)
            r0.f26398w = r7
            r0.f26399x = r8
            r0.A = r3
            java.lang.Object r6 = r5.e(r6, r2, r0)
            if (r6 != r1) goto La0
        L9f:
            return r1
        La0:
            kotlin.Unit r6 = p001kotlin.Unit.f21539a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: np.m0.c(java.lang.String, java.lang.String, int, eu.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, int i10, eu.b<? super zt.n<? extends nr.d.b>> bVar) {
        c cVar;
        if (bVar instanceof c) {
            cVar = (c) bVar;
            int i11 = cVar.f26407y;
            if ((i11 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                cVar.f26407y = i11 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                cVar = new c(bVar);
            }
        } else {
            cVar = new c(bVar);
        }
        Object objT = cVar.f26405w;
        Object objE = fu.c.e();
        int i12 = cVar.f26407y;
        try {
            if (i12 == 0) {
                zt.o.b(objT);
                nr.b bVarA = this.silentNetworkAuthWorkerFactory.a(this.applicationContext, new SilentNetworkAuthConfig(str, 0, 0L, 6, null), i10);
                zt.n.Companion companion = zt.n.INSTANCE;
                dv.h<nr.d.b> hVarRun = bVarA.run();
                cVar.f26402t = gu.l.a(str);
                cVar.f26403u = gu.l.a(bVarA);
                cVar.f26404v = i10;
                cVar.f26407y = 1;
                objT = dv.j.t(hVarRun, cVar);
                if (objT == objE) {
                    return objE;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(objT);
            }
            return zt.n.b(objT);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th2) {
            zt.n.Companion companion2 = zt.n.INSTANCE;
            return zt.n.b(zt.o.a(th2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, UpdateInquirySessionRequest updateInquirySessionRequest, eu.b<? super Unit> bVar) {
        d dVar;
        if (bVar instanceof d) {
            dVar = (d) bVar;
            int i10 = dVar.f26412x;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                dVar.f26412x = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                dVar = new d(bVar);
            }
        } else {
            dVar = new d(bVar);
        }
        Object obj = dVar.f26410v;
        Object objE = fu.c.e();
        int i11 = dVar.f26412x;
        try {
            if (i11 == 0) {
                zt.o.b(obj);
                up.w wVar = this.service;
                dVar.f26408t = gu.l.a(str);
                dVar.f26409u = gu.l.a(updateInquirySessionRequest);
                dVar.f26412x = 1;
                if (wVar.e(str, updateInquirySessionRequest, dVar) == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
            }
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable unused) {
        }
        return Unit.f21539a;
    }

    public final UpdateInquirySessionRequest f(Throwable th2) {
        return UpdateInquirySessionRequest.Companion.c(UpdateInquirySessionRequest.INSTANCE, null, "sdk_error", th2.getClass().getSimpleName(), 1, null);
    }

    public final UpdateInquirySessionRequest g(nr.d.b bVar) {
        if (bVar instanceof nr.d.b.C0534b) {
            return UpdateInquirySessionRequest.Companion.c(UpdateInquirySessionRequest.INSTANCE, ((nr.d.b.C0534b) bVar).a(), null, null, 6, null);
        }
        if (!(bVar instanceof nr.d.b.Error)) {
            throw new zt.l();
        }
        nr.d.b.Error error = (nr.d.b.Error) bVar;
        return UpdateInquirySessionRequest.Companion.c(UpdateInquirySessionRequest.INSTANCE, null, error.getErrorName(), error.getErrorMessage(), 1, null);
    }
}
