package rp;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.withpersona.sdk2.inquiry.FallbackMode;
import com.withpersona.sdk2.inquiry.internal.network.TransitionBackRequest;
import com.withpersona.sdk2.inquiry.network.core.ErrorResponse;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import gu.l;
import hn.w;
import mv.b0;
import mv.g0;
import mv.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.jvm.internal.Intrinsics;
import sw.x;
import up.InquiryAttributes;
import zt.n;
import zt.o;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R(\u0010%\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b\u001f\u0010$R\u0014\u0010(\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010'¨\u0006)"}, d2 = {"Lrp/i;", "Lso/a;", "Lcom/withpersona/sdk2/inquiry/FallbackMode;", "fallbackMode", "Lrp/a;", "apiController", "Lnp/h;", "environment", "Lhn/w;", "moshi", "<init>", "(Lcom/withpersona/sdk2/inquiry/FallbackMode;Lrp/a;Lnp/h;Lhn/w;)V", "Lup/e;", "attributes", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo$NetworkErrorInfo;", "c", "(Lup/e;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "sessionToken", BuildConfig.FLAVOR, "body", "Lsw/x;", "a", "(Ljava/lang/String;Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "f", "Lcom/withpersona/sdk2/inquiry/FallbackMode;", "e", "()Lcom/withpersona/sdk2/inquiry/FallbackMode;", "b", "Lrp/a;", "Lnp/h;", "d", "Lhn/w;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i;", "value", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i;", "()Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i;", "currentSession", BuildConfig.FLAVOR, "()Z", "isFallbackModeActive", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i implements so.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final FallbackMode fallbackMode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final rp.a apiController;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final np.h environment;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final w moshi;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public com.withpersona.sdk2.inquiry.internal.fallbackmode.i currentSession;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.RealFallbackModeManager", f = "RealFallbackModeManager.kt", l = {49}, m = "createFallbackSession")
    public static final class a extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f30883t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f30884u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f30886w;

        public a(eu.b<? super a> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f30884u = obj;
            this.f30886w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return i.this.c(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.RealFallbackModeManager", f = "RealFallbackModeManager.kt", l = {68, 89, MlKitException.NOT_ENOUGH_SPACE}, m = "transition")
    public static final class b extends gu.d {
        public int A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f30887t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f30888u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f30889v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f30890w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Object f30891x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public /* synthetic */ Object f30892y;

        public b(eu.b<? super b> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f30892y = obj;
            this.A |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return i.this.a(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.RealFallbackModeManager", f = "RealFallbackModeManager.kt", l = {125, 137}, m = "transitionBack")
    public static final class c extends gu.d {
        public int A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f30894t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f30895u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f30896v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f30897w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Object f30898x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public /* synthetic */ Object f30899y;

        public c(eu.b<? super c> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f30899y = obj;
            this.A |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return i.this.f(null, null, this);
        }
    }

    public i(@NotNull FallbackMode fallbackMode, @NotNull rp.a apiController, @NotNull np.h environment, @NotNull w moshi) {
        Intrinsics.checkNotNullParameter(fallbackMode, "fallbackMode");
        Intrinsics.checkNotNullParameter(apiController, "apiController");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        this.fallbackMode = fallbackMode;
        this.apiController = apiController;
        this.environment = environment;
        this.moshi = moshi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0166, code lost:
    
        if (r1 == r3) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // so.a
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r24, @org.jetbrains.annotations.NotNull java.lang.Object r25, @org.jetbrains.annotations.NotNull eu.b<? super sw.x<?>> r26) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rp.i.a(java.lang.String, java.lang.Object, eu.b):java.lang.Object");
    }

    @Override // so.a
    public boolean b() {
        return getFallbackMode() == FallbackMode.ALWAYS;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object c(@NotNull InquiryAttributes eVar, @NotNull eu.b<? super InternalErrorInfo.NetworkErrorInfo> bVar) {
        a aVar;
        Object objB;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i10 = aVar.f30886w;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                aVar.f30886w = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                aVar = new a(bVar);
            }
        } else {
            aVar = new a(bVar);
        }
        Object obj = aVar.f30884u;
        Object objE = fu.c.e();
        int i11 = aVar.f30886w;
        if (i11 == 0) {
            o.b(obj);
            rp.a aVar2 = this.apiController;
            aVar.f30883t = l.a(eVar);
            aVar.f30886w = 1;
            objB = aVar2.b(eVar, aVar);
            if (objB == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            objB = ((n) obj).getValue();
        }
        if (n.h(objB)) {
            this.currentSession = (com.withpersona.sdk2.inquiry.internal.fallbackmode.i) objB;
        }
        if (n.e(objB) != null) {
            return new InternalErrorInfo.NetworkErrorInfo(0, "Failed to create fallback session.", false, null, 8, null);
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final com.withpersona.sdk2.inquiry.internal.fallbackmode.i getCurrentSession() {
        return this.currentSession;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public FallbackMode getFallbackMode() {
        return this.fallbackMode;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public Object f(@NotNull String str, @NotNull Object obj, @NotNull eu.b<? super x<?>> bVar) {
        c cVar;
        String str2;
        Object obj2 = obj;
        if (bVar instanceof c) {
            cVar = (c) bVar;
            int i10 = cVar.A;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                cVar.A = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                cVar = new c(bVar);
            }
        } else {
            cVar = new c(bVar);
        }
        Object obj3 = cVar.f30899y;
        Object objE = fu.c.e();
        int i11 = cVar.A;
        if (i11 == 0) {
            o.b(obj3);
            if (!(obj2 instanceof TransitionBackRequest)) {
                i0.Companion companion = i0.INSTANCE;
                String json = this.moshi.c(ErrorResponse.class).toJson(ErrorResponse.Companion.create("Body is not a TransitionBackRequest"));
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                x xVarC = x.c(0, companion.c(json, b0.INSTANCE.a("application/json")));
                Intrinsics.checkNotNullExpressionValue(xVarC, "error(...)");
                return xVarC;
            }
            if (this.currentSession == null) {
                str2 = str;
                InquiryAttributes eVar = new InquiryAttributes(null, null, null, str2, this.environment, null, null, null, null, null, null, null, 4071, null);
                cVar.f30894t = str2;
                cVar.f30895u = obj2;
                cVar.A = 1;
                if (c(eVar, cVar) != objE) {
                }
            }
            str2 = str;
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj3);
                return obj3;
            }
            obj2 = cVar.f30895u;
            String str3 = (String) cVar.f30894t;
            o.b(obj3);
            str2 = str3;
        }
        com.withpersona.sdk2.inquiry.internal.fallbackmode.i iVar = this.currentSession;
        if (iVar != null) {
            iVar.g();
        }
        hn.h hVarC = this.moshi.c(TransitionBackRequest.class);
        String json2 = hVarC.toJson(obj2);
        g0.Companion aVar = g0.INSTANCE;
        Intrinsics.checkNotNull(json2);
        g0 g0VarC = aVar.c(json2, b0.INSTANCE.a("application/json"));
        rp.a aVar2 = this.apiController;
        cVar.f30894t = l.a(str2);
        cVar.f30895u = l.a(obj2);
        cVar.f30896v = l.a(hVarC);
        cVar.f30897w = l.a(json2);
        cVar.f30898x = l.a(g0VarC);
        cVar.A = 2;
        Object objC = aVar2.c(str2, g0VarC, cVar);
        return objC == objE ? objE : objC;
    }
}
