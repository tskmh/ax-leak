package q6;

import androidx.core.view.inputmethod.EditorInfoCompat;
import av.p0;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import f7.d0;
import f7.h0;
import f7.u;
import gu.l;
import gu.m;
import java.util.concurrent.CancellationException;
import l6.j;
import l6.n;
import l6.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.coroutines.CoroutineContext;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.Intrinsics;
import p001kotlin.jvm.internal.c0;
import p6.SourceFetchResult;
import p6.i;
import y6.ImageRequest;
import y6.Options;
import y6.SuccessResult;
import y6.k;
import y6.r;
import z6.Size;
import zt.o;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 02\u00020\u0001:\u0002&\u000fB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J0\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ8\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u001f\u0010 J@\u0010#\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Lq6/a;", "Lq6/d;", "Ll6/s;", "imageLoader", "Lf7/d0;", "systemCallbacks", "Ly6/r;", "requestService", "Lf7/u;", "logger", "<init>", "(Ll6/s;Lf7/d0;Ly6/r;Lf7/u;)V", "Lq6/d$a;", "chain", "Ly6/k;", "a", "(Lq6/d$a;Leu/b;)Ljava/lang/Object;", "Ly6/g;", "request", BuildConfig.FLAVOR, "mappedData", "Ly6/p;", "options", "Ll6/j;", "eventListener", "Lq6/a$b;", "h", "(Ly6/g;Ljava/lang/Object;Ly6/p;Ll6/j;Leu/b;)Ljava/lang/Object;", "Ll6/h;", "components", "Lp6/i;", "i", "(Ll6/h;Ly6/g;Ljava/lang/Object;Ly6/p;Ll6/j;Leu/b;)Ljava/lang/Object;", "Lp6/o;", "fetchResult", "g", "(Lp6/o;Ll6/h;Ly6/g;Ljava/lang/Object;Ly6/p;Ll6/j;Leu/b;)Ljava/lang/Object;", "Ll6/s;", "b", "Lf7/d0;", "c", "Ly6/r;", "d", "Lf7/u;", "Lt6/e;", "e", "Lt6/e;", "memoryCacheService", "f", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements q6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final s imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final d0 systemCallbacks;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final r requestService;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public final u logger;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final t6.e memoryCacheService;

    /* JADX INFO: renamed from: q6.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ:\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u000f¨\u0006\""}, d2 = {"Lq6/a$b;", BuildConfig.FLAVOR, "Ll6/n;", "image", BuildConfig.FLAVOR, "isSampled", "Ln6/f;", "dataSource", BuildConfig.FLAVOR, "diskCacheKey", "<init>", "(Ll6/n;ZLn6/f;Ljava/lang/String;)V", "a", "(Ll6/n;ZLn6/f;Ljava/lang/String;)Lq6/a$b;", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ll6/n;", "e", "()Ll6/n;", "b", "Z", "f", "()Z", "c", "Ln6/f;", "()Ln6/f;", "d", "Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ExecuteResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        @NotNull
        public final n image;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isSampled;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        @NotNull
        public final n6.f dataSource;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        @Nullable
        public final String diskCacheKey;

        public ExecuteResult(@NotNull n nVar, boolean z10, @NotNull n6.f fVar, @Nullable String str) {
            this.image = nVar;
            this.isSampled = z10;
            this.dataSource = fVar;
            this.diskCacheKey = str;
        }

        public static /* synthetic */ ExecuteResult b(ExecuteResult executeResult, n nVar, boolean z10, n6.f fVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                nVar = executeResult.image;
            }
            if ((i10 & 2) != 0) {
                z10 = executeResult.isSampled;
            }
            if ((i10 & 4) != 0) {
                fVar = executeResult.dataSource;
            }
            if ((i10 & 8) != 0) {
                str = executeResult.diskCacheKey;
            }
            return executeResult.a(nVar, z10, fVar, str);
        }

        @NotNull
        public final ExecuteResult a(@NotNull n image, boolean isSampled, @NotNull n6.f dataSource, @Nullable String diskCacheKey) {
            return new ExecuteResult(image, isSampled, dataSource, diskCacheKey);
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final n6.f getDataSource() {
            return this.dataSource;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDiskCacheKey() {
            return this.diskCacheKey;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final n getImage() {
            return this.image;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExecuteResult)) {
                return false;
            }
            ExecuteResult executeResult = (ExecuteResult) other;
            return Intrinsics.c(this.image, executeResult.image) && this.isSampled == executeResult.isSampled && this.dataSource == executeResult.dataSource && Intrinsics.c(this.diskCacheKey, executeResult.diskCacheKey);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsSampled() {
            return this.isSampled;
        }

        public int hashCode() {
            int iHashCode = ((((this.image.hashCode() * 31) + Boolean.hashCode(this.isSampled)) * 31) + this.dataSource.hashCode()) * 31;
            String str = this.diskCacheKey;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ExecuteResult(image=" + this.image + ", isSampled=" + this.isSampled + ", dataSource=" + this.dataSource + ", diskCacheKey=" + this.diskCacheKey + ')';
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE}, m = "decode")
    public static final class c extends gu.d {
        public Object A;
        public int B;
        public /* synthetic */ Object C;
        public int E;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f29909t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f29910u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f29911v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f29912w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Object f29913x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Object f29914y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public Object f29915z;

        public c(eu.b<? super c> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.C = obj;
            this.E |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return a.this.g(null, null, null, null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {126, 130, 148}, m = "execute")
    public static final class d extends gu.d {
        public Object A;
        public /* synthetic */ Object B;
        public int D;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f29916t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f29917u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f29918v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f29919w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Object f29920x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Object f29921y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public Object f29922z;

        public d(eu.b<? super d> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.B = obj;
            this.D |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return a.this.h(null, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", "Lq6/a$b;", "<anonymous>", "(Lav/p0;)Lq6/a$b;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "coil3.intercept.EngineInterceptor$execute$executeResult$1", f = "EngineInterceptor.kt", l = {131}, m = "invokeSuspend")
    public static final class e extends m implements Function2<p0, eu.b<? super ExecuteResult>, Object> {
        public final /* synthetic */ j A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f29923t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ c0<i> f29925v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ c0<l6.h> f29926w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ ImageRequest f29927x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ Object f29928y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final /* synthetic */ c0<Options> f29929z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(c0<i> c0Var, c0<l6.h> c0Var2, ImageRequest imageRequest, Object obj, c0<Options> c0Var3, j jVar, eu.b<? super e> bVar) {
            super(2, bVar);
            this.f29925v = c0Var;
            this.f29926w = c0Var2;
            this.f29927x = imageRequest;
            this.f29928y = obj;
            this.f29929z = c0Var3;
            this.A = jVar;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return a.this.new e(this.f29925v, this.f29926w, this.f29927x, this.f29928y, this.f29929z, this.A, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super ExecuteResult> bVar) {
            return ((e) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f29923t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
                return obj;
            }
            o.b(obj);
            a aVar = a.this;
            SourceFetchResult sourceFetchResult = (SourceFetchResult) this.f29925v.f21608a;
            l6.h hVar = this.f29926w.f21608a;
            ImageRequest imageRequest = this.f29927x;
            Object obj2 = this.f29928y;
            Options options = this.f29929z.f21608a;
            j jVar = this.A;
            this.f29923t = 1;
            Object objG = aVar.g(sourceFetchResult, hVar, imageRequest, obj2, options, jVar, this);
            return objG == objE ? objE : objG;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {169}, m = "fetch")
    public static final class f extends gu.d {
        public int A;
        public /* synthetic */ Object B;
        public int D;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f29930t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f29931u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f29932v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f29933w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Object f29934x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Object f29935y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public Object f29936z;

        public f(eu.b<? super f> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.B = obj;
            this.D |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return a.this.i(null, null, null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {75}, m = "intercept")
    public static final class g extends gu.d {
        public Object A;
        public Object B;
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f29937t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f29938u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f29939v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f29940w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Object f29941x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Object f29942y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public Object f29943z;

        public g(eu.b<? super g> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.D = obj;
            this.F |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return a.this.a(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", "Ly6/t;", "<anonymous>", "(Lav/p0;)Ly6/t;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "coil3.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", l = {77}, m = "invokeSuspend")
    public static final class h extends m implements Function2<p0, eu.b<? super SuccessResult>, Object> {
        public final /* synthetic */ q6.d.a A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f29944t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ ImageRequest f29946v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ Object f29947w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ Options f29948x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ j f29949y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final /* synthetic */ t6.d.Key f29950z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(ImageRequest imageRequest, Object obj, Options options, j jVar, t6.d.Key key, q6.d.a aVar, eu.b<? super h> bVar) {
            super(2, bVar);
            this.f29946v = imageRequest;
            this.f29947w = obj;
            this.f29948x = options;
            this.f29949y = jVar;
            this.f29950z = key;
            this.A = aVar;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return a.this.new h(this.f29946v, this.f29947w, this.f29948x, this.f29949y, this.f29950z, this.A, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super SuccessResult> bVar) {
            return ((h) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objH;
            Object objE = fu.c.e();
            int i10 = this.f29944t;
            if (i10 == 0) {
                o.b(obj);
                a aVar = a.this;
                ImageRequest imageRequest = this.f29946v;
                Object obj2 = this.f29947w;
                Options options = this.f29948x;
                j jVar = this.f29949y;
                this.f29944t = 1;
                objH = aVar.h(imageRequest, obj2, options, jVar, this);
                if (objH == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
                objH = obj;
            }
            ExecuteResult executeResult = (ExecuteResult) objH;
            a.this.systemCallbacks.a();
            boolean zH = a.this.memoryCacheService.h(this.f29950z, this.f29946v, executeResult);
            n image = executeResult.getImage();
            ImageRequest imageRequest2 = this.f29946v;
            n6.f dataSource = executeResult.getDataSource();
            t6.d.Key key = this.f29950z;
            if (!zH) {
                key = null;
            }
            return new SuccessResult(image, imageRequest2, dataSource, key, executeResult.getDiskCacheKey(), executeResult.getIsSampled(), h0.p(this.A));
        }
    }

    public a(@NotNull s sVar, @NotNull d0 d0Var, @NotNull r rVar, @Nullable u uVar) {
        this.imageLoader = sVar;
        this.systemCallbacks = d0Var;
        this.requestService = rVar;
        this.logger = uVar;
        this.memoryCacheService = new t6.e(sVar, rVar, uVar);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // q6.d
    @Nullable
    public Object a(@NotNull q6.d.a aVar, @NotNull eu.b<? super k> bVar) throws Throwable {
        g gVar;
        q6.d.a aVar2 = aVar;
        if (bVar instanceof g) {
            gVar = (g) bVar;
            int i10 = gVar.F;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                gVar.F = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                gVar = new g(bVar);
            }
        } else {
            gVar = new g(bVar);
        }
        g gVar2 = gVar;
        Object obj = gVar2.D;
        Object objE = fu.c.e();
        int i11 = gVar2.F;
        if (i11 == 0) {
            o.b(obj);
            try {
                ImageRequest imageRequestA = aVar2.getRequest();
                Object data = imageRequestA.getData();
                Size sizeI = aVar2.getSize();
                j jVarM = h0.m(aVar2);
                Options optionsC = this.requestService.c(imageRequestA, sizeI);
                z6.f scale = optionsC.getScale();
                jVarM.l(imageRequestA, data);
                Object objJ = this.imageLoader.getComponents().j(data, optionsC);
                jVarM.k(imageRequestA, objJ);
                t6.d.Key keyF = this.memoryCacheService.f(imageRequestA, objJ, optionsC, jVarM);
                t6.d.Value valueA = keyF != null ? this.memoryCacheService.a(imageRequestA, keyF, sizeI, scale) : null;
                if (valueA != null) {
                    return this.memoryCacheService.g(aVar2, imageRequestA, keyF, valueA);
                }
                CoroutineContext fetcherCoroutineContext = imageRequestA.getFetcherCoroutineContext();
                h hVar = new h(imageRequestA, objJ, optionsC, jVarM, keyF, aVar2, null);
                gVar2.f29937t = aVar2;
                gVar2.f29938u = l.a(imageRequestA);
                gVar2.f29939v = l.a(data);
                gVar2.f29940w = l.a(sizeI);
                gVar2.f29941x = l.a(jVarM);
                gVar2.f29942y = l.a(optionsC);
                gVar2.f29943z = l.a(scale);
                gVar2.A = l.a(objJ);
                gVar2.B = l.a(keyF);
                gVar2.C = l.a(valueA);
                gVar2.F = 1;
                Object objG = av.i.g(fetcherCoroutineContext, hVar, gVar2);
                return objG == objE ? objE : objG;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q6.d.a aVar3 = (q6.d.a) gVar2.f29937t;
            try {
                o.b(obj);
                return obj;
            } catch (Throwable th3) {
                th = th3;
                aVar2 = aVar3;
            }
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        return h0.c(aVar2.getRequest(), th);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:19:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0099  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0099 -> B:21:0x009c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(p6.SourceFetchResult r7, l6.h r8, y6.ImageRequest r9, java.lang.Object r10, y6.Options r11, l6.j r12, eu.b<? super q6.a.ExecuteResult> r13) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q6.a.g(p6.o, l6.h, y6.g, java.lang.Object, y6.p, l6.j, eu.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x023f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0244  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0226, code lost:
    
        if (r0 == r9) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15, types: [T, l6.h] */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, l6.h] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, y6.p] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(y6.ImageRequest r18, java.lang.Object r19, y6.Options r20, l6.j r21, eu.b<? super q6.a.ExecuteResult> r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q6.a.h(y6.g, java.lang.Object, y6.p, l6.j, eu.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:19:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x009b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0090 -> B:20:0x0093). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object i(l6.h r7, y6.ImageRequest r8, java.lang.Object r9, y6.Options r10, l6.j r11, eu.b<? super p6.i> r12) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q6.a.i(l6.h, y6.g, java.lang.Object, y6.p, l6.j, eu.b):java.lang.Object");
    }
}
