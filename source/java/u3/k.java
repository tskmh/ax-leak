package u3;

import androidx.core.app.NotificationCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import av.d2;
import av.p0;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Pair;
import p001kotlin.Unit;
import p001kotlin.collections.CollectionsKt;
import p001kotlin.coroutines.CoroutineContext;
import p001kotlin.jvm.functions.Function0;
import p001kotlin.jvm.functions.Function1;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 f*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u00136Ba\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u00120\b\u0002\u0010\u000b\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00060\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J4\u0010\u0013\u001a\u00028\u00002\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0080@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u001d\u0010\u001cJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010\u001e\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b \u0010!J\u001e\u0010$\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0082@¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\tH\u0082@¢\u0006\u0004\b&\u0010\u001cJ\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010\u001e\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b'\u0010!J\u0010\u0010(\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b(\u0010\u001cJ<\u0010+\u001a\u00028\u00002\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\b+\u0010,J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.2\u0006\u0010-\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b/\u0010!JI\u00103\u001a\u00028\u0001\"\u0004\b\u0001\u001002\u0006\u0010-\u001a\u00020\u00162\u001c\u00102\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n01H\u0082@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b3\u00104R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00105R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001e\u0010R\u001a\f0OR\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR \u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000T0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010V\u001a\u0004\bZ\u0010[R \u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R!\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00000T8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\ba\u0010b*\u0004\bc\u0010d¨\u0006g"}, d2 = {"Lu3/k;", "T", "Lu3/i;", "Lu3/e0;", "storage", BuildConfig.FLAVOR, "Lkotlin/Function2;", "Lu3/s;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "initTasksList", "Lu3/e;", "corruptionHandler", "Lav/p0;", "scope", "<init>", "(Lu3/e0;Ljava/util/List;Lu3/e;Lav/p0;)V", "transform", "a", "(Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "newData", BuildConfig.FLAVOR, "updateCache", BuildConfig.FLAVOR, "B", "(Ljava/lang/Object;ZLeu/b;)Ljava/lang/Object;", "u", "(Leu/b;)Ljava/lang/Object;", "p", "requireLock", "Lu3/d0;", "z", "(ZLeu/b;)Ljava/lang/Object;", "Lu3/w$a;", "update", "t", "(Lu3/w$a;Leu/b;)Ljava/lang/Object;", "v", "w", "x", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "A", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;Leu/b;)Ljava/lang/Object;", "hasWriteFileLock", "Lu3/f;", "y", "R", "Lkotlin/Function1;", "block", "q", "(ZLkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "Lu3/e0;", "b", "Lu3/e;", "c", "Lav/p0;", "Ldv/h;", "d", "Ldv/h;", "getData", "()Ldv/h;", "data", "Lkv/a;", "e", "Lkv/a;", "collectorMutex", "f", "I", "collectorCounter", "Lav/d2;", "g", "Lav/d2;", "collectorJob", "Lu3/l;", "h", "Lu3/l;", "inMemoryCache", "Lu3/k$b;", "i", "Lu3/k$b;", "readAndInit", "Lzt/h;", "Lu3/f0;", "j", "Lzt/h;", "storageConnectionDelegate", "Lu3/t;", "k", "r", "()Lu3/t;", "coordinator", "Lu3/b0;", "l", "Lu3/b0;", "writeActor", "s", "()Lu3/f0;", "getStorageConnection$datastore_core_release$delegate", "(Lu3/k;)Ljava/lang/Object;", "storageConnection", "m", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class k<T> implements u3.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final e0<T> storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final u3.e<T> corruptionHandler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final p0 scope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final dv.h<T> data;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final kv.a collectorMutex;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int collectorCounter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public d2 collectorJob;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final u3.l<T> inMemoryCache;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final k<T>.b readAndInit;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final zt.h<f0<T>> storageConnectionDelegate;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final zt.h coordinator;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final b0<u3.w.a<T>> writeActor;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B7\u0012.\u0010\b\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0094@¢\u0006\u0004\b\u000b\u0010\fR@\u0010\u000f\u001a,\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lu3/k$b;", "Lu3/z;", BuildConfig.FLAVOR, "Lkotlin/Function2;", "Lu3/s;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "initTasksList", "<init>", "(Lu3/k;Ljava/util/List;)V", "b", "(Leu/b;)Ljava/lang/Object;", "c", "Ljava/util/List;", "initTasks", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class b extends z {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @Nullable
        public List<? extends Function2<? super u3.s<T>, ? super eu.b<? super Unit>, ? extends Object>> initTasks;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ k<T> f33010d;

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @gu.f(c = "androidx.datastore.core.DataStoreImpl$InitDataStore", f = "DataStoreImpl.kt", l = {430, 434}, m = "doRun")
        public static final class a extends gu.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public Object f33011t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public /* synthetic */ Object f33012u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ k<T>.b f33013v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public int f33014w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(k<T>.b bVar, eu.b<? super a> bVar2) {
                super(bVar2);
                this.f33013v = bVar;
            }

            @Override // gu.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f33012u = obj;
                this.f33014w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                return this.f33013v.b(this);
            }
        }

        /* JADX INFO: renamed from: u3.k$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lu3/f;", "<anonymous>", "()Lu3/f;"}, k = 3, mv = {1, 8, 0})
        @gu.f(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", l = {437, 458, 546, 468}, m = "invokeSuspend")
        public static final class C0665b extends gu.m implements Function1<eu.b<? super u3.f<T>>, Object> {
            public final /* synthetic */ k<T> A;
            public final /* synthetic */ k<T>.b B;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public Object f33015t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public Object f33016u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public Object f33017v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public Object f33018w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public Object f33019x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public int f33020y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            public int f33021z;

            /* JADX INFO: renamed from: u3.k$b$b$a */
            @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J4\u0010\u0006\u001a\u00028\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"u3/k$b$b$a", "Lu3/s;", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "transform", "a", "(Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class a implements u3.s<T> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ kv.a f33022a;
                public final /* synthetic */ p001kotlin.jvm.internal.y b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p001kotlin.jvm.internal.c0<T> f33023c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ k<T> f33024d;

                /* JADX INFO: renamed from: u3.k$b$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @gu.f(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1$api$1", f = "DataStoreImpl.kt", l = {544, 447, 449}, m = "updateData")
                public static final class C0666a extends gu.d {
                    public int A;

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    public Object f33025t;

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    public Object f33026u;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    public Object f33027v;

                    /* JADX INFO: renamed from: w, reason: collision with root package name */
                    public Object f33028w;

                    /* JADX INFO: renamed from: x, reason: collision with root package name */
                    public Object f33029x;

                    /* JADX INFO: renamed from: y, reason: collision with root package name */
                    public /* synthetic */ Object f33030y;

                    public C0666a(eu.b bVar) {
                        super(bVar);
                    }

                    @Override // gu.a
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f33030y = obj;
                        this.A |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                        return a.this.a(null, this);
                    }
                }

                public a(kv.a aVar, p001kotlin.jvm.internal.y yVar, p001kotlin.jvm.internal.c0<T> c0Var, k<T> kVar) {
                    this.f33022a = aVar;
                    this.b = yVar;
                    this.f33023c = c0Var;
                    this.f33024d = kVar;
                }

                /* JADX WARN: Code duplicated, block: B:38:0x00ba A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:21:0x0052, B:36:0x00b2, B:38:0x00ba), top: B:53:0x0052 }] */
                /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
                /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // u3.s
                @Nullable
                public Object a(@NotNull Function2<? super T, ? super eu.b<? super T>, ? extends Object> function2, @NotNull eu.b<? super T> bVar) throws Throwable {
                    C0666a c0666a;
                    kv.a aVar;
                    k kVar;
                    p001kotlin.jvm.internal.y yVar;
                    p001kotlin.jvm.internal.c0<T> c0Var;
                    kv.a aVar2;
                    kv.a aVar3;
                    k kVar2;
                    T t8;
                    p001kotlin.jvm.internal.c0<T> c0Var2;
                    if (bVar instanceof C0666a) {
                        c0666a = (C0666a) bVar;
                        int i10 = c0666a.A;
                        if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                            c0666a.A = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                        } else {
                            c0666a = new C0666a(bVar);
                        }
                    } else {
                        c0666a = new C0666a(bVar);
                    }
                    Object obj = c0666a.f33030y;
                    Object objE = fu.c.e();
                    int i11 = c0666a.A;
                    try {
                        if (i11 == 0) {
                            zt.o.b(obj);
                            aVar = this.f33022a;
                            p001kotlin.jvm.internal.y yVar2 = this.b;
                            p001kotlin.jvm.internal.c0<T> c0Var3 = this.f33023c;
                            kVar = this.f33024d;
                            c0666a.f33025t = function2;
                            c0666a.f33026u = aVar;
                            c0666a.f33027v = yVar2;
                            c0666a.f33028w = c0Var3;
                            c0666a.f33029x = kVar;
                            c0666a.A = 1;
                            if (aVar.d(null, c0666a) != objE) {
                                yVar = yVar2;
                                c0Var = c0Var3;
                            }
                            return objE;
                        }
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                t8 = (T) c0666a.f33027v;
                                c0Var2 = (p001kotlin.jvm.internal.c0) c0666a.f33026u;
                                aVar2 = (kv.a) c0666a.f33025t;
                                try {
                                    zt.o.b(obj);
                                    c0Var2.f21608a = t8;
                                    c0Var = c0Var2;
                                    T t10 = c0Var.f21608a;
                                    aVar2.f(null);
                                    return t10;
                                } catch (Throwable th2) {
                                    th = th2;
                                    aVar2.f(null);
                                    throw th;
                                }
                            }
                            k kVar3 = (k) c0666a.f33027v;
                            c0Var = (p001kotlin.jvm.internal.c0) c0666a.f33026u;
                            aVar3 = (kv.a) c0666a.f33025t;
                            try {
                                zt.o.b(obj);
                                kVar2 = kVar3;
                                if (!Intrinsics.c(obj, c0Var.f21608a)) {
                                    c0666a.f33025t = aVar3;
                                    c0666a.f33026u = c0Var;
                                    c0666a.f33027v = obj;
                                    c0666a.A = 3;
                                    if (kVar2.B(obj, false, c0666a) != objE) {
                                        t8 = (T) obj;
                                        c0Var2 = c0Var;
                                        aVar2 = aVar3;
                                        c0Var2.f21608a = t8;
                                        c0Var = c0Var2;
                                    }
                                    return objE;
                                }
                                aVar2 = aVar3;
                                T t11 = c0Var.f21608a;
                                aVar2.f(null);
                                return t11;
                            } catch (Throwable th3) {
                                th = th3;
                                aVar2 = aVar3;
                                aVar2.f(null);
                                throw th;
                            }
                        }
                        k kVar4 = (k) c0666a.f33029x;
                        c0Var = (p001kotlin.jvm.internal.c0) c0666a.f33028w;
                        yVar = (p001kotlin.jvm.internal.y) c0666a.f33027v;
                        kv.a aVar4 = (kv.a) c0666a.f33026u;
                        Function2<? super T, ? super eu.b<? super T>, ? extends Object> function3 = (Function2) c0666a.f33025t;
                        zt.o.b(obj);
                        kVar = kVar4;
                        function2 = function3;
                        aVar = aVar4;
                        if (yVar.f21624a) {
                            throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                        }
                        T t12 = c0Var.f21608a;
                        c0666a.f33025t = aVar;
                        c0666a.f33026u = c0Var;
                        c0666a.f33027v = kVar;
                        c0666a.f33028w = null;
                        c0666a.f33029x = null;
                        c0666a.A = 2;
                        Object objInvoke = function2.invoke(t12, c0666a);
                        if (objInvoke != objE) {
                            aVar3 = aVar;
                            obj = objInvoke;
                            kVar2 = kVar;
                            if (!Intrinsics.c(obj, c0Var.f21608a)) {
                                c0666a.f33025t = aVar3;
                                c0666a.f33026u = c0Var;
                                c0666a.f33027v = obj;
                                c0666a.A = 3;
                                if (kVar2.B(obj, false, c0666a) != objE) {
                                    t8 = (T) obj;
                                    c0Var2 = c0Var;
                                    aVar2 = aVar3;
                                    c0Var2.f21608a = t8;
                                    c0Var = c0Var2;
                                }
                            } else {
                                aVar2 = aVar3;
                            }
                            T t13 = c0Var.f21608a;
                            aVar2.f(null);
                            return t13;
                        }
                        return objE;
                    } catch (Throwable th4) {
                        th = th4;
                        aVar2 = aVar;
                        aVar2.f(null);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0665b(k<T> kVar, k<T>.b bVar, eu.b<? super C0665b> bVar2) {
                super(1, bVar2);
                this.A = kVar;
                this.B = bVar;
            }

            @Override // gu.a
            @NotNull
            public final eu.b<Unit> create(@NotNull eu.b<?> bVar) {
                return new C0665b(this.A, this.B, bVar);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:39:0x010f  */
            /* JADX WARN: Code duplicated, block: B:48:0x010e A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00ab->B:50:?, LOOP_END, SYNTHETIC] */
            @Override // gu.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws u3.d, IllegalAccessException, InvocationTargetException {
                kv.a aVarB;
                p001kotlin.jvm.internal.y yVar;
                p001kotlin.jvm.internal.c0 c0Var;
                p001kotlin.jvm.internal.c0 c0Var2;
                p001kotlin.jvm.internal.y yVar2;
                kv.a aVar;
                Iterator<T> it;
                kv.a aVar2;
                p001kotlin.jvm.internal.y yVar3;
                p001kotlin.jvm.internal.c0 c0Var3;
                a aVar3;
                p001kotlin.jvm.internal.c0 c0Var4;
                Function2 function2;
                Object obj2;
                int iHashCode;
                int i10;
                Object objE = fu.c.e();
                int i11 = this.f33021z;
                if (i11 == 0) {
                    zt.o.b(obj);
                    aVarB = kv.g.b(false, 1, null);
                    yVar = new p001kotlin.jvm.internal.y();
                    c0Var = new p001kotlin.jvm.internal.c0();
                    k<T> kVar = this.A;
                    this.f33015t = aVarB;
                    this.f33016u = yVar;
                    this.f33017v = c0Var;
                    this.f33018w = c0Var;
                    this.f33021z = 1;
                    obj = kVar.y(true, this);
                    if (obj != objE) {
                        c0Var2 = c0Var;
                    }
                    return objE;
                }
                if (i11 == 1) {
                    c0Var = (p001kotlin.jvm.internal.c0) this.f33018w;
                    c0Var2 = (p001kotlin.jvm.internal.c0) this.f33017v;
                    yVar = (p001kotlin.jvm.internal.y) this.f33016u;
                    aVarB = (kv.a) this.f33015t;
                    zt.o.b(obj);
                } else {
                    if (i11 == 2) {
                        it = (Iterator) this.f33019x;
                        aVar3 = (a) this.f33018w;
                        c0Var3 = (p001kotlin.jvm.internal.c0) this.f33017v;
                        yVar3 = (p001kotlin.jvm.internal.y) this.f33016u;
                        aVar2 = (kv.a) this.f33015t;
                        zt.o.b(obj);
                        while (it.hasNext()) {
                            function2 = (Function2) it.next();
                            this.f33015t = aVar2;
                            this.f33016u = yVar3;
                            this.f33017v = c0Var3;
                            this.f33018w = aVar3;
                            this.f33019x = it;
                            this.f33021z = 2;
                            if (function2.invoke(aVar3, this) == objE) {
                                return objE;
                            }
                        }
                        c0Var2 = c0Var3;
                        yVar2 = yVar3;
                        aVar = aVar2;
                        this.B.initTasks = null;
                        this.f33015t = yVar2;
                        this.f33016u = c0Var2;
                        this.f33017v = aVar;
                        this.f33018w = null;
                        this.f33019x = null;
                        this.f33021z = 3;
                        if (aVar.d(null, this) != objE) {
                            c0Var4 = c0Var2;
                            yVar2.f21624a = true;
                            Unit unit = Unit.f21539a;
                            aVar.f(null);
                            obj2 = c0Var4.f21608a;
                            if (obj2 != null) {
                            }
                            u3.t tVarR = this.A.r();
                            this.f33015t = obj2;
                            this.f33016u = null;
                            this.f33017v = null;
                            this.f33020y = iHashCode;
                            this.f33021z = 4;
                            obj = tVarR.a(this);
                            if (obj != objE) {
                                i10 = iHashCode;
                            }
                        }
                        return objE;
                    }
                    if (i11 == 3) {
                        aVar = (kv.a) this.f33017v;
                        c0Var4 = (p001kotlin.jvm.internal.c0) this.f33016u;
                        yVar2 = (p001kotlin.jvm.internal.y) this.f33015t;
                        zt.o.b(obj);
                        try {
                            yVar2.f21624a = true;
                            Unit unit2 = Unit.f21539a;
                            aVar.f(null);
                            obj2 = c0Var4.f21608a;
                            iHashCode = obj2 != null ? obj2.hashCode() : 0;
                            u3.t tVarR2 = this.A.r();
                            this.f33015t = obj2;
                            this.f33016u = null;
                            this.f33017v = null;
                            this.f33020y = iHashCode;
                            this.f33021z = 4;
                            obj = tVarR2.a(this);
                            if (obj != objE) {
                                i10 = iHashCode;
                            }
                            return objE;
                        } catch (Throwable th2) {
                            aVar.f(null);
                            throw th2;
                        }
                    }
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.f33020y;
                    obj2 = this.f33015t;
                    zt.o.b(obj);
                }
                return new u3.f(obj2, i10, ((Number) obj).intValue());
                c0Var.f21608a = (T) ((u3.f) obj).c();
                a aVar4 = new a(aVarB, yVar, c0Var2, this.A);
                List list = this.B.initTasks;
                if (list != null) {
                    it = list.iterator();
                    aVar2 = aVarB;
                    yVar3 = yVar;
                    c0Var3 = c0Var2;
                    aVar3 = aVar4;
                    while (it.hasNext()) {
                        function2 = (Function2) it.next();
                        this.f33015t = aVar2;
                        this.f33016u = yVar3;
                        this.f33017v = c0Var3;
                        this.f33018w = aVar3;
                        this.f33019x = it;
                        this.f33021z = 2;
                        if (function2.invoke(aVar3, this) == objE) {
                            return objE;
                        }
                    }
                    c0Var2 = c0Var3;
                    yVar2 = yVar3;
                    aVar = aVar2;
                } else {
                    yVar2 = yVar;
                    aVar = aVarB;
                }
                this.B.initTasks = null;
                this.f33015t = yVar2;
                this.f33016u = c0Var2;
                this.f33017v = aVar;
                this.f33018w = null;
                this.f33019x = null;
                this.f33021z = 3;
                if (aVar.d(null, this) != objE) {
                    c0Var4 = c0Var2;
                    yVar2.f21624a = true;
                    Unit unit3 = Unit.f21539a;
                    aVar.f(null);
                    obj2 = c0Var4.f21608a;
                    if (obj2 != null) {
                    }
                    u3.t tVarR3 = this.A.r();
                    this.f33015t = obj2;
                    this.f33016u = null;
                    this.f33017v = null;
                    this.f33020y = iHashCode;
                    this.f33021z = 4;
                    obj = tVarR3.a(this);
                    if (obj != objE) {
                        i10 = iHashCode;
                        return new u3.f(obj2, i10, ((Number) obj).intValue());
                    }
                }
                return objE;
            }

            @Override // p001kotlin.jvm.functions.Function1
            @Nullable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@Nullable eu.b<? super u3.f<T>> bVar) {
                return ((C0665b) create(bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        public b(@NotNull k kVar, List<? extends Function2<? super u3.s<T>, ? super eu.b<? super Unit>, ? extends Object>> initTasksList) {
            Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
            this.f33010d = kVar;
            this.initTasks = CollectionsKt.M0(initTasksList);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x006e  */
        /* JADX WARN: Code duplicated, block: B:29:0x007c  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // u3.z
        @Nullable
        public Object b(@NotNull eu.b<? super Unit> bVar) throws u3.d, IllegalAccessException, InvocationTargetException {
            a aVar;
            b bVar2;
            u3.f fVar;
            if (bVar instanceof a) {
                aVar = (a) bVar;
                int i10 = aVar.f33014w;
                if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                    aVar.f33014w = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                } else {
                    aVar = new a(this, bVar);
                }
            } else {
                aVar = new a(this, bVar);
            }
            Object objY = aVar.f33012u;
            Object objE = fu.c.e();
            int i11 = aVar.f33014w;
            if (i11 == 0) {
                zt.o.b(objY);
                List<? extends Function2<? super u3.s<T>, ? super eu.b<? super Unit>, ? extends Object>> list = this.initTasks;
                if (list != null) {
                    Intrinsics.checkNotNull(list);
                    if (list.isEmpty()) {
                        k<T> kVar = this.f33010d;
                        aVar.f33011t = this;
                        aVar.f33014w = 1;
                        objY = kVar.y(false, aVar);
                        if (objY != objE) {
                            bVar2 = this;
                            fVar = (u3.f) objY;
                        }
                    } else {
                        u3.t tVarR = this.f33010d.r();
                        C0665b c0665b = new C0665b(this.f33010d, this, null);
                        aVar.f33011t = this;
                        aVar.f33014w = 2;
                        objY = tVarR.e(c0665b, aVar);
                        if (objY != objE) {
                            bVar2 = this;
                            fVar = (u3.f) objY;
                        }
                    }
                } else {
                    k<T> kVar2 = this.f33010d;
                    aVar.f33011t = this;
                    aVar.f33014w = 1;
                    objY = kVar2.y(false, aVar);
                    if (objY != objE) {
                        bVar2 = this;
                        fVar = (u3.f) objY;
                    }
                }
                return objE;
            }
            if (i11 == 1) {
                bVar2 = (b) aVar.f33011t;
                zt.o.b(objY);
                fVar = (u3.f) objY;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar2 = (b) aVar.f33011t;
                zt.o.b(objY);
                fVar = (u3.f) objY;
            }
            bVar2.f33010d.inMemoryCache.c(fVar);
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lu3/t;", "b", "()Lu3/t;"}, k = 3, mv = {1, 8, 0})
    public static final class c extends p001kotlin.jvm.internal.m implements Function0<u3.t> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ k<T> f33032i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(k<T> kVar) {
            super(0);
            this.f33032i = kVar;
        }

        @Override // p001kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final u3.t invoke() {
            return this.f33032i.s().getCoordinator();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Ldv/i;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, k = 3, mv = {1, 8, 0})
    @gu.f(c = "androidx.datastore.core.DataStoreImpl$data$1", f = "DataStoreImpl.kt", l = {72, 74, MlKitException.MODEL_INCOMPATIBLE_WITH_TFLITE}, m = "invokeSuspend")
    public static final class d extends gu.m implements Function2<dv.i<? super T>, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33033t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f33034u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f33035v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ k<T> f33036w;

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Ldv/i;", "Lu3/d0;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, k = 3, mv = {1, 8, 0})
        @gu.f(c = "androidx.datastore.core.DataStoreImpl$data$1$1", f = "DataStoreImpl.kt", l = {MlKitException.MODEL_HASH_MISMATCH}, m = "invokeSuspend")
        public static final class a extends gu.m implements Function2<dv.i<? super d0<T>>, eu.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f33037t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ k<T> f33038u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(k<T> kVar, eu.b<? super a> bVar) {
                super(2, bVar);
                this.f33038u = kVar;
            }

            @Override // gu.a
            @NotNull
            public final eu.b<Unit> create(@Nullable Object obj, @NotNull eu.b<?> bVar) {
                return new a(this.f33038u, bVar);
            }

            @Override // gu.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objE = fu.c.e();
                int i10 = this.f33037t;
                if (i10 == 0) {
                    zt.o.b(obj);
                    k<T> kVar = this.f33038u;
                    this.f33037t = 1;
                    if (kVar.u(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zt.o.b(obj);
                }
                return Unit.f21539a;
            }

            @Override // p001kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull dv.i<? super d0<T>> iVar, @Nullable eu.b<? super Unit> bVar) {
                return ((a) create(iVar, bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lu3/d0;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Lu3/d0;)Z"}, k = 3, mv = {1, 8, 0})
        @gu.f(c = "androidx.datastore.core.DataStoreImpl$data$1$2", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
        public static final class b extends gu.m implements Function2<d0<T>, eu.b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f33039t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public /* synthetic */ Object f33040u;

            public b(eu.b<? super b> bVar) {
                super(2, bVar);
            }

            @Override // gu.a
            @NotNull
            public final eu.b<Unit> create(@Nullable Object obj, @NotNull eu.b<?> bVar) {
                b bVar2 = new b(bVar);
                bVar2.f33040u = obj;
                return bVar2;
            }

            @Override // gu.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                fu.c.e();
                if (this.f33039t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
                return gu.b.a(!(((d0) this.f33040u) instanceof u3.r));
            }

            @Override // p001kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull d0<T> d0Var, @Nullable eu.b<? super Boolean> bVar) {
                return ((b) create(d0Var, bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lu3/d0;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Lu3/d0;)Z"}, k = 3, mv = {1, 8, 0})
        @gu.f(c = "androidx.datastore.core.DataStoreImpl$data$1$3", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
        public static final class c extends gu.m implements Function2<d0<T>, eu.b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f33041t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public /* synthetic */ Object f33042u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ d0<T> f33043v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(d0<T> d0Var, eu.b<? super c> bVar) {
                super(2, bVar);
                this.f33043v = d0Var;
            }

            @Override // gu.a
            @NotNull
            public final eu.b<Unit> create(@Nullable Object obj, @NotNull eu.b<?> bVar) {
                c cVar = new c(this.f33043v, bVar);
                cVar.f33042u = obj;
                return cVar;
            }

            @Override // gu.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                fu.c.e();
                if (this.f33041t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
                d0 d0Var = (d0) this.f33042u;
                return gu.b.a((d0Var instanceof u3.f) && d0Var.getVersion() <= this.f33043v.getVersion());
            }

            @Override // p001kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull d0<T> d0Var, @Nullable eu.b<? super Boolean> bVar) {
                return ((c) create(d0Var, bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        /* JADX INFO: renamed from: u3.k$d$d, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Ldv/i;", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
        @gu.f(c = "androidx.datastore.core.DataStoreImpl$data$1$5", f = "DataStoreImpl.kt", l = {116}, m = "invokeSuspend")
        public static final class C0667d extends gu.m implements pu.n<dv.i<? super T>, Throwable, eu.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f33044t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ k<T> f33045u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0667d(k<T> kVar, eu.b<? super C0667d> bVar) {
                super(3, bVar);
                this.f33045u = kVar;
            }

            @Override // gu.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objE = fu.c.e();
                int i10 = this.f33044t;
                if (i10 == 0) {
                    zt.o.b(obj);
                    k<T> kVar = this.f33045u;
                    this.f33044t = 1;
                    if (kVar.p(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zt.o.b(obj);
                }
                return Unit.f21539a;
            }

            @Override // pu.n
            @Nullable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull dv.i<? super T> iVar, @Nullable Throwable th2, @Nullable eu.b<? super Unit> bVar) {
                return new C0667d(this.f33045u, bVar).invokeSuspend(Unit.f21539a);
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class e implements dv.h<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ dv.h f33046a;

            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            public static final class a<T> implements dv.i {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ dv.i f33047a;

                /* JADX INFO: renamed from: u3.k$d$e$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @gu.f(c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", f = "DataStoreImpl.kt", l = {223}, m = "emit")
                public static final class C0668a extends gu.d {

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    public /* synthetic */ Object f33048t;

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    public int f33049u;

                    public C0668a(eu.b bVar) {
                        super(bVar);
                    }

                    @Override // gu.a
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f33048t = obj;
                        this.f33049u |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                        return a.this.emit(null, this);
                    }
                }

                public a(dv.i iVar) {
                    this.f33047a = iVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // dv.i
                @Nullable
                public final Object emit(Object obj, @NotNull eu.b bVar) throws Throwable {
                    C0668a c0668a;
                    if (bVar instanceof C0668a) {
                        c0668a = (C0668a) bVar;
                        int i10 = c0668a.f33049u;
                        if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                            c0668a.f33049u = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                        } else {
                            c0668a = new C0668a(bVar);
                        }
                    } else {
                        c0668a = new C0668a(bVar);
                    }
                    Object obj2 = c0668a.f33048t;
                    Object objE = fu.c.e();
                    int i11 = c0668a.f33049u;
                    if (i11 == 0) {
                        zt.o.b(obj2);
                        dv.i iVar = this.f33047a;
                        d0 d0Var = (d0) obj;
                        if (d0Var instanceof u3.x) {
                            throw ((u3.x) d0Var).getReadException();
                        }
                        if (!(d0Var instanceof u3.f)) {
                            if (d0Var instanceof u3.r ? true : d0Var instanceof h0) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new zt.l();
                        }
                        Object objC = ((u3.f) d0Var).c();
                        c0668a.f33049u = 1;
                        if (iVar.emit(objC, c0668a) == objE) {
                            return objE;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        zt.o.b(obj2);
                    }
                    return Unit.f21539a;
                }
            }

            public e(dv.h hVar) {
                this.f33046a = hVar;
            }

            @Override // dv.h
            @Nullable
            public Object collect(@NotNull dv.i iVar, @NotNull eu.b bVar) {
                Object objCollect = this.f33046a.collect(new a(iVar), bVar);
                return objCollect == fu.c.e() ? objCollect : Unit.f21539a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(k<T> kVar, eu.b<? super d> bVar) {
            super(2, bVar);
            this.f33036w = kVar;
        }

        @Override // gu.a
        @NotNull
        public final eu.b<Unit> create(@Nullable Object obj, @NotNull eu.b<?> bVar) {
            d dVar = new d(this.f33036w, bVar);
            dVar.f33035v = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
        
            if (dv.j.q(r1, r9, r8) == r0) goto L33;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [dv.i, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v6, types: [dv.i] */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v5 */
        @Override // gu.a
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 208
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: u3.k.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p001kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull dv.i<? super T> iVar, @Nullable eu.b<? super Unit> bVar) {
            return ((d) create(iVar, bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @gu.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {544}, m = "decrementCollector")
    public static final class e extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33051t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f33052u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f33053v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ k<T> f33054w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f33055x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(k<T> kVar, eu.b<? super e> bVar) {
            super(bVar);
            this.f33054w = kVar;
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33053v = obj;
            this.f33055x |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return this.f33054w.p(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "R", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @gu.f(c = "androidx.datastore.core.DataStoreImpl$doWithWriteFileLock$3", f = "DataStoreImpl.kt", l = {416}, m = "invokeSuspend")
    public static final class f<R> extends gu.m implements Function1<eu.b<? super R>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f33056t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ Function1<eu.b<? super R>, Object> f33057u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super eu.b<? super R>, ? extends Object> function1, eu.b<? super f> bVar) {
            super(1, bVar);
            this.f33057u = function1;
        }

        @Override // gu.a
        @NotNull
        public final eu.b<Unit> create(@NotNull eu.b<?> bVar) {
            return new f(this.f33057u, bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f33056t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
                return obj;
            }
            zt.o.b(obj);
            Function1<eu.b<? super R>, Object> function1 = this.f33057u;
            this.f33056t = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == objE ? objE : objInvoke;
        }

        @Override // p001kotlin.jvm.functions.Function1
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable eu.b<? super R> bVar) {
            return ((f) create(bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @gu.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {237, 243, 246}, m = "handleUpdate")
    public static final class g extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33058t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f33059u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f33060v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f33061w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ k<T> f33062x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f33063y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(k<T> kVar, eu.b<? super g> bVar) {
            super(bVar);
            this.f33062x = kVar;
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33061w = obj;
            this.f33063y |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return this.f33062x.t(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @gu.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {544}, m = "incrementCollector")
    public static final class h extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33064t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f33065u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f33066v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ k<T> f33067w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f33068x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(k<T> kVar, eu.b<? super h> bVar) {
            super(bVar);
            this.f33067w = kVar;
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33066v = obj;
            this.f33068x |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return this.f33067w.u(this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {1, 8, 0})
    @gu.f(c = "androidx.datastore.core.DataStoreImpl$incrementCollector$2$1", f = "DataStoreImpl.kt", l = {134, 135}, m = "invokeSuspend")
    public static final class i extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f33069t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ k<T> f33070u;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", BuildConfig.FLAVOR, "it", "b", "(Lkotlin/Unit;Leu/b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        public static final class a<T> implements dv.i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ k<T> f33071a;

            public a(k<T> kVar) {
                this.f33071a = kVar;
            }

            @Override // dv.i
            @Nullable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull Unit unit, @NotNull eu.b<? super Unit> bVar) {
                Object objW;
                return ((this.f33071a.inMemoryCache.a() instanceof u3.r) || (objW = this.f33071a.w(true, bVar)) != fu.c.e()) ? Unit.f21539a : objW;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(k<T> kVar, eu.b<? super i> bVar) {
            super(2, bVar);
            this.f33070u = kVar;
        }

        @Override // gu.a
        @NotNull
        public final eu.b<Unit> create(@Nullable Object obj, @NotNull eu.b<?> bVar) {
            return new i(this.f33070u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable eu.b<? super Unit> bVar) {
            return ((i) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r5.collect(r1, r4) == r0) goto L15;
         */
        @Override // gu.a
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = fu.c.e()
                int r1 = r4.f33069t
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                zt.o.b(r5)
                goto L4e
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                zt.o.b(r5)
                goto L30
            L1e:
                zt.o.b(r5)
                u3.k<T> r5 = r4.f33070u
                u3.k$b r5 = u3.k.e(r5)
                r4.f33069t = r3
                java.lang.Object r5 = r5.a(r4)
                if (r5 != r0) goto L30
                goto L4d
            L30:
                u3.k<T> r5 = r4.f33070u
                u3.t r5 = u3.k.c(r5)
                dv.h r5 = r5.b()
                dv.h r5 = dv.j.k(r5)
                u3.k$i$a r1 = new u3.k$i$a
                u3.k<T> r3 = r4.f33070u
                r1.<init>(r3)
                r4.f33069t = r2
                java.lang.Object r5 = r5.collect(r1, r4)
                if (r5 != r0) goto L4e
            L4d:
                return r0
            L4e:
                kotlin.Unit r5 = p001kotlin.Unit.f21539a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: u3.k.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @gu.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {264, 266}, m = "readAndInitOrPropagateAndThrowFailure")
    public static final class j extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33072t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f33073u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f33074v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ k<T> f33075w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f33076x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(k<T> kVar, eu.b<? super j> bVar) {
            super(bVar);
            this.f33075w = kVar;
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33074v = obj;
            this.f33076x |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return this.f33075w.v(this);
        }
    }

    /* JADX INFO: renamed from: u3.k$k, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @gu.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {287, 296, 304}, m = "readDataAndUpdateCache")
    public static final class C0669k extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33077t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f33078u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public boolean f33079v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f33080w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ k<T> f33081x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f33082y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0669k(k<T> kVar, eu.b<? super C0669k> bVar) {
            super(bVar);
            this.f33081x = kVar;
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33080w = obj;
            this.f33082y |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return this.f33081x.w(false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlin/Pair;", "Lu3/d0;", BuildConfig.FLAVOR, "<anonymous>", "()Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
    @gu.f(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", l = {298, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE}, m = "invokeSuspend")
    public static final class l extends gu.m implements Function1<eu.b<? super Pair<? extends d0<T>, ? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33083t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f33084u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ k<T> f33085v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(k<T> kVar, eu.b<? super l> bVar) {
            super(1, bVar);
            this.f33085v = kVar;
        }

        @Override // gu.a
        @NotNull
        public final eu.b<Unit> create(@NotNull eu.b<?> bVar) {
            return new l(this.f33085v, bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Throwable th2;
            d0 xVar;
            Object objE = fu.c.e();
            int i10 = this.f33084u;
            try {
                if (i10 == 0) {
                    zt.o.b(obj);
                    k<T> kVar = this.f33085v;
                    this.f33084u = 1;
                    obj = kVar.y(true, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th2 = (Throwable) this.f33083t;
                        zt.o.b(obj);
                        xVar = new u3.x(th2, ((Number) obj).intValue());
                        return zt.s.a(xVar, gu.b.a(true));
                    }
                    zt.o.b(obj);
                }
                xVar = (d0) obj;
            } catch (Throwable th3) {
                u3.t tVarR = this.f33085v.r();
                this.f33083t = th3;
                this.f33084u = 2;
                Object objA = tVarR.a(this);
                if (objA != objE) {
                    th2 = th3;
                    obj = objA;
                }
                return objE;
            }
            return zt.s.a(xVar, gu.b.a(true));
        }

        @Override // p001kotlin.jvm.functions.Function1
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable eu.b<? super Pair<? extends d0<T>, Boolean>> bVar) {
            return ((l) create(bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", BuildConfig.FLAVOR, "locked", "Lkotlin/Pair;", "Lu3/d0;", "<anonymous>", "(Z)Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
    @gu.f(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", l = {306, 309}, m = "invokeSuspend")
    public static final class m extends gu.m implements Function2<Boolean, eu.b<? super Pair<? extends d0<T>, ? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33086t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f33087u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ boolean f33088v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ k<T> f33089w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ int f33090x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(k<T> kVar, int i10, eu.b<? super m> bVar) {
            super(2, bVar);
            this.f33089w = kVar;
            this.f33090x = i10;
        }

        @Override // gu.a
        @NotNull
        public final eu.b<Unit> create(@Nullable Object obj, @NotNull eu.b<?> bVar) {
            m mVar = new m(this.f33089w, this.f33090x, bVar);
            mVar.f33088v = ((Boolean) obj).booleanValue();
            return mVar;
        }

        @Override // p001kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Object obj) {
            return m(bool.booleanValue(), (eu.b) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r4v0 */
        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Throwable th2;
            int iIntValue;
            ?? r10;
            ?? r11;
            d0 d0Var;
            ?? r12;
            Object objE = fu.c.e();
            ?? r13 = this.f33087u;
            try {
                if (r13 == 0) {
                    zt.o.b(obj);
                    boolean z10 = this.f33088v;
                    k<T> kVar = this.f33089w;
                    this.f33088v = z10;
                    this.f33087u = 1;
                    obj = kVar.y(z10, this);
                    r13 = z10;
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (r13 != 1) {
                        if (r13 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z11 = this.f33088v;
                        th2 = (Throwable) this.f33086t;
                        zt.o.b(obj);
                        r11 = z11;
                        iIntValue = ((Number) obj).intValue();
                        r10 = r11;
                        u3.x xVar = new u3.x(th2, iIntValue);
                        r12 = r10;
                        d0Var = xVar;
                        return zt.s.a(d0Var, gu.b.a(r12));
                    }
                    boolean z12 = this.f33088v;
                    zt.o.b(obj);
                    r13 = z12;
                }
                d0Var = (d0) obj;
                r12 = r13;
            } catch (Throwable th3) {
                if (r13 != 0) {
                    u3.t tVarR = this.f33089w.r();
                    this.f33086t = th3;
                    this.f33088v = r13;
                    this.f33087u = 2;
                    Object objA = tVarR.a(this);
                    if (objA != objE) {
                        r11 = r13;
                        th2 = th3;
                        obj = objA;
                    }
                    return objE;
                }
                ?? r14 = r13;
                th2 = th3;
                iIntValue = this.f33090x;
                r10 = r14 == true ? 1 : 0;
            }
            return zt.s.a(d0Var, gu.b.a(r12));
        }

        @Nullable
        public final Object m(boolean z10, @Nullable eu.b<? super Pair<? extends d0<T>, Boolean>> bVar) {
            return ((m) create(Boolean.valueOf(z10), bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @gu.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {365, 366, 368, 369, 380, 384}, m = "readDataOrHandleCorruption")
    public static final class n extends gu.d {
        public final /* synthetic */ k<T> A;
        public int B;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33091t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f33092u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f33093v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f33094w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f33095x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f33096y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public /* synthetic */ Object f33097z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(k<T> kVar, eu.b<? super n> bVar) {
            super(bVar);
            this.A = kVar;
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33097z = obj;
            this.B |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return this.A.y(false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", BuildConfig.FLAVOR, "locked", "Lu3/f;", "<anonymous>", "(Z)Lu3/f;"}, k = 3, mv = {1, 8, 0})
    @gu.f(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", l = {370, 371}, m = "invokeSuspend")
    public static final class o extends gu.m implements Function2<Boolean, eu.b<? super u3.f<T>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33098t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f33099u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ boolean f33100v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ k<T> f33101w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ int f33102x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(k<T> kVar, int i10, eu.b<? super o> bVar) {
            super(2, bVar);
            this.f33101w = kVar;
            this.f33102x = i10;
        }

        @Override // gu.a
        @NotNull
        public final eu.b<Unit> create(@Nullable Object obj, @NotNull eu.b<?> bVar) {
            o oVar = new o(this.f33101w, this.f33102x, bVar);
            oVar.f33100v = ((Boolean) obj).booleanValue();
            return oVar;
        }

        @Override // p001kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Object obj) {
            return m(bool.booleanValue(), (eu.b) obj);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0059  */
        /* JADX WARN: Code duplicated, block: B:23:0x005e  */
        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            boolean z10;
            Object obj2;
            int iIntValue;
            int iHashCode;
            Object objE = fu.c.e();
            int i10 = this.f33099u;
            if (i10 == 0) {
                zt.o.b(obj);
                z10 = this.f33100v;
                k<T> kVar = this.f33101w;
                this.f33100v = z10;
                this.f33099u = 1;
                obj = kVar.x(this);
                if (obj != objE) {
                }
                return objE;
            }
            if (i10 == 1) {
                z10 = this.f33100v;
                zt.o.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f33098t;
                zt.o.b(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new u3.f(obj2, iHashCode, iIntValue);
            if (z10) {
                u3.t tVarR = this.f33101w.r();
                this.f33098t = obj;
                this.f33099u = 2;
                Object objA = tVarR.a(this);
                if (objA != objE) {
                    obj2 = obj;
                    obj = objA;
                    iIntValue = ((Number) obj).intValue();
                }
                return objE;
            }
            obj2 = obj;
            iIntValue = this.f33102x;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new u3.f(obj2, iHashCode, iIntValue);
        }

        @Nullable
        public final Object m(boolean z10, @Nullable eu.b<? super u3.f<T>> bVar) {
            return ((o) create(Boolean.valueOf(z10), bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @gu.f(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", l = {387, 388, 390}, m = "invokeSuspend")
    public static final class p extends gu.m implements Function1<eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33103t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f33104u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ p001kotlin.jvm.internal.c0<T> f33105v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ k<T> f33106w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ p001kotlin.jvm.internal.a0 f33107x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(p001kotlin.jvm.internal.c0<T> c0Var, k<T> kVar, p001kotlin.jvm.internal.a0 a0Var, eu.b<? super p> bVar) {
            super(1, bVar);
            this.f33105v = c0Var;
            this.f33106w = kVar;
            this.f33107x = a0Var;
        }

        @Override // gu.a
        @NotNull
        public final eu.b<Unit> create(@NotNull eu.b<?> bVar) {
            return new p(this.f33105v, this.f33106w, this.f33107x, bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            p001kotlin.jvm.internal.a0 a0Var;
            p001kotlin.jvm.internal.c0<T> c0Var;
            p001kotlin.jvm.internal.a0 a0Var2;
            Object objE = fu.c.e();
            int i10 = this.f33104u;
            try {
                if (i10 == 0) {
                    zt.o.b(obj);
                    c0Var = this.f33105v;
                    k<T> kVar = this.f33106w;
                    this.f33103t = c0Var;
                    this.f33104u = 1;
                    obj = (T) kVar.x(this);
                    if (obj == objE) {
                    }
                    return objE;
                }
                if (i10 == 1) {
                    c0Var = (p001kotlin.jvm.internal.c0) this.f33103t;
                    zt.o.b(obj);
                } else {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        a0Var = (p001kotlin.jvm.internal.a0) this.f33103t;
                        zt.o.b(obj);
                        a0Var.f21605a = ((Number) obj).intValue();
                        return Unit.f21539a;
                    }
                    a0Var2 = (p001kotlin.jvm.internal.a0) this.f33103t;
                    zt.o.b(obj);
                }
                a0Var2.f21605a = ((Number) obj).intValue();
                return Unit.f21539a;
                c0Var.f21608a = (T) obj;
                a0Var2 = this.f33107x;
                u3.t tVarR = this.f33106w.r();
                this.f33103t = a0Var2;
                this.f33104u = 2;
                obj = (T) tVarR.a(this);
                if (obj == objE) {
                    return objE;
                }
                a0Var2.f21605a = ((Number) obj).intValue();
            } catch (u3.d unused) {
                p001kotlin.jvm.internal.a0 a0Var3 = this.f33107x;
                k<T> kVar2 = this.f33106w;
                T t8 = this.f33105v.f21608a;
                this.f33103t = a0Var3;
                this.f33104u = 3;
                Object objB = kVar2.B(t8, true, this);
                if (objB != objE) {
                    a0Var = a0Var3;
                    obj = (T) objB;
                }
                return objE;
            }
            return Unit.f21539a;
        }

        @Override // p001kotlin.jvm.functions.Function1
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable eu.b<? super Unit> bVar) {
            return ((p) create(bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lav/p0;", "Lu3/d0;", "<anonymous>", "(Lav/p0;)Lu3/d0;"}, k = 3, mv = {1, 8, 0})
    @gu.f(c = "androidx.datastore.core.DataStoreImpl$readState$2", f = "DataStoreImpl.kt", l = {218, 226}, m = "invokeSuspend")
    public static final class q extends gu.m implements Function2<p0, eu.b<? super d0<T>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f33108t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ k<T> f33109u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ boolean f33110v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(k<T> kVar, boolean z10, eu.b<? super q> bVar) {
            super(2, bVar);
            this.f33109u = kVar;
            this.f33110v = z10;
        }

        @Override // gu.a
        @NotNull
        public final eu.b<Unit> create(@Nullable Object obj, @NotNull eu.b<?> bVar) {
            return new q(this.f33109u, this.f33110v, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable eu.b<? super d0<T>> bVar) {
            return ((q) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
        
            if (r5 == r0) goto L22;
         */
        @Override // gu.a
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = fu.c.e()
                int r1 = r4.f33108t
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                zt.o.b(r5)
                goto L54
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                zt.o.b(r5)     // Catch: java.lang.Throwable -> L1e
                goto L47
            L1e:
                r5 = move-exception
                goto L57
            L20:
                zt.o.b(r5)
                u3.k<T> r5 = r4.f33109u
                u3.l r5 = u3.k.d(r5)
                u3.d0 r5 = r5.a()
                boolean r5 = r5 instanceof u3.r
                if (r5 == 0) goto L3c
                u3.k<T> r5 = r4.f33109u
                u3.l r5 = u3.k.d(r5)
                u3.d0 r5 = r5.a()
                return r5
            L3c:
                u3.k<T> r5 = r4.f33109u     // Catch: java.lang.Throwable -> L1e
                r4.f33108t = r3     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r5 = u3.k.k(r5, r4)     // Catch: java.lang.Throwable -> L1e
                if (r5 != r0) goto L47
                goto L53
            L47:
                u3.k<T> r5 = r4.f33109u
                boolean r1 = r4.f33110v
                r4.f33108t = r2
                java.lang.Object r5 = u3.k.l(r5, r1, r4)
                if (r5 != r0) goto L54
            L53:
                return r0
            L54:
                u3.d0 r5 = (u3.d0) r5
                return r5
            L57:
                u3.x r0 = new u3.x
                r1 = -1
                r0.<init>(r5, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: u3.k.q.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lu3/f0;", "b", "()Lu3/f0;"}, k = 3, mv = {1, 8, 0})
    public static final class r extends p001kotlin.jvm.internal.m implements Function0<f0<T>> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ k<T> f33111i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(k<T> kVar) {
            super(0);
            this.f33111i = kVar;
        }

        @Override // p001kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final f0<T> invoke() {
            return this.f33111i.storage.a();
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\u008a@"}, d2 = {"<anonymous>", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @gu.f(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", l = {330, 331, 337}, m = "invokeSuspend")
    public static final class s extends gu.m implements Function1<eu.b<? super T>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33112t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f33113u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ k<T> f33114v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ CoroutineContext f33115w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ Function2<T, eu.b<? super T>, Object> f33116x;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lav/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @gu.f(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", l = {331}, m = "invokeSuspend")
        public static final class a extends gu.m implements Function2<p0, eu.b<? super T>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f33117t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ Function2<T, eu.b<? super T>, Object> f33118u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ u3.f<T> f33119v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super T, ? super eu.b<? super T>, ? extends Object> function2, u3.f<T> fVar, eu.b<? super a> bVar) {
                super(2, bVar);
                this.f33118u = function2;
                this.f33119v = fVar;
            }

            @Override // gu.a
            @NotNull
            public final eu.b<Unit> create(@Nullable Object obj, @NotNull eu.b<?> bVar) {
                return new a(this.f33118u, this.f33119v, bVar);
            }

            @Override // p001kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull p0 p0Var, @Nullable eu.b<? super T> bVar) {
                return ((a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to u3.k$s$a for r3v1 'this'  java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // gu.a
            @org.jetbrains.annotations.Nullable
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
                /*
                    r3 = this;
                    java.lang.Object r0 = fu.c.e()
                    int r1 = r3.f33117t
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    zt.o.b(r4)
                    return r4
                Lf:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r0)
                    throw r4
                L17:
                    zt.o.b(r4)
                    kotlin.jvm.functions.Function2<T, eu.b<? super T>, java.lang.Object> r4 = r3.f33118u
                    u3.f<T> r1 = r3.f33119v
                    java.lang.Object r1 = r1.c()
                    r3.f33117t = r2
                    java.lang.Object r4 = r4.invoke(r1, r3)
                    if (r4 != r0) goto L2b
                    return r0
                L2b:
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: u3.k.s.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public s(k<T> kVar, CoroutineContext coroutineContext, Function2<? super T, ? super eu.b<? super T>, ? extends Object> function2, eu.b<? super s> bVar) {
            super(1, bVar);
            this.f33114v = kVar;
            this.f33115w = coroutineContext;
            this.f33116x = function2;
        }

        @Override // gu.a
        @NotNull
        public final eu.b<Unit> create(@NotNull eu.b<?> bVar) {
            return new s(this.f33114v, this.f33115w, this.f33116x, bVar);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type eu.b to u3.k$s for r8v1 'this'  eu.b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // gu.a
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = fu.c.e()
                int r1 = r8.f33113u
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r0 = r8.f33112t
                zt.o.b(r9)
                return r0
            L17:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1f:
                java.lang.Object r1 = r8.f33112t
                u3.f r1 = (u3.f) r1
                zt.o.b(r9)
                goto L51
            L27:
                zt.o.b(r9)
                goto L39
            L2b:
                zt.o.b(r9)
                u3.k<T> r9 = r8.f33114v
                r8.f33113u = r4
                java.lang.Object r9 = u3.k.n(r9, r4, r8)
                if (r9 != r0) goto L39
                goto L6a
            L39:
                r1 = r9
                u3.f r1 = (u3.f) r1
                kotlin.coroutines.CoroutineContext r9 = r8.f33115w
                u3.k$s$a r5 = new u3.k$s$a
                kotlin.jvm.functions.Function2<T, eu.b<? super T>, java.lang.Object> r6 = r8.f33116x
                r7 = 0
                r5.<init>(r6, r1, r7)
                r8.f33112t = r1
                r8.f33113u = r3
                java.lang.Object r9 = av.i.g(r9, r5, r8)
                if (r9 != r0) goto L51
                goto L6a
            L51:
                r1.b()
                java.lang.Object r1 = r1.c()
                boolean r1 = p001kotlin.jvm.internal.Intrinsics.c(r1, r9)
                if (r1 != 0) goto L6b
                u3.k<T> r1 = r8.f33114v
                r8.f33112t = r9
                r8.f33113u = r2
                java.lang.Object r1 = r1.B(r9, r4, r8)
                if (r1 != r0) goto L6b
            L6a:
                return r0
            L6b:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: u3.k.s.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p001kotlin.jvm.functions.Function1
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable eu.b<? super T> bVar) {
            return ((s) create(bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lav/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @gu.f(c = "androidx.datastore.core.DataStoreImpl$updateData$2", f = "DataStoreImpl.kt", l = {169}, m = "invokeSuspend")
    public static final class t extends gu.m implements Function2<p0, eu.b<? super T>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f33120t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f33121u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ k<T> f33122v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ Function2<T, eu.b<? super T>, Object> f33123w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t(k<T> kVar, Function2<? super T, ? super eu.b<? super T>, ? extends Object> function2, eu.b<? super t> bVar) {
            super(2, bVar);
            this.f33122v = kVar;
            this.f33123w = function2;
        }

        @Override // gu.a
        @NotNull
        public final eu.b<Unit> create(@Nullable Object obj, @NotNull eu.b<?> bVar) {
            t tVar = new t(this.f33122v, this.f33123w, bVar);
            tVar.f33121u = obj;
            return tVar;
        }

        @Override // p001kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable eu.b<? super T> bVar) {
            return ((t) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objE = fu.c.e();
            int i10 = this.f33120t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
                return obj;
            }
            zt.o.b(obj);
            p0 p0Var = (p0) this.f33121u;
            av.x xVarC = av.z.c(null, 1, null);
            this.f33122v.writeActor.e(new u3.w.a(this.f33123w, xVarC, this.f33122v.inMemoryCache.a(), p0Var.getCoroutineContext()));
            this.f33120t = 1;
            Object objY = xVarC.y(this);
            return objY == objE ? objE : objY;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
    public static final class u extends p001kotlin.jvm.internal.m implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ k<T> f33124i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(k<T> kVar) {
            super(1);
            this.f33124i = kVar;
        }

        public final void a(@Nullable Throwable th2) {
            if (th2 != null) {
                this.f33124i.inMemoryCache.c(new u3.r(th2));
            }
            if (this.f33124i.storageConnectionDelegate.isInitialized()) {
                this.f33124i.s().close();
            }
        }

        @Override // p001kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            a(th2);
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Lu3/w$a;", NotificationCompat.CATEGORY_MESSAGE, BuildConfig.FLAVOR, "ex", BuildConfig.FLAVOR, "a", "(Lu3/w$a;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
    public static final class v extends p001kotlin.jvm.internal.m implements Function2<u3.w.a<T>, Throwable, Unit> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final v f33125i = new v();

        public v() {
            super(2);
        }

        public final void a(@NotNull u3.w.a<T> msg, @Nullable Throwable th2) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            av.x<T> xVarA = msg.a();
            if (th2 == null) {
                th2 = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            xVarA.r(th2);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Object obj, Throwable th2) {
            a((u3.w.a) obj, th2);
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lu3/w$a;", NotificationCompat.CATEGORY_MESSAGE, BuildConfig.FLAVOR, "<anonymous>", "(Lu3/w$a;)V"}, k = 3, mv = {1, 8, 0})
    @gu.f(c = "androidx.datastore.core.DataStoreImpl$writeActor$3", f = "DataStoreImpl.kt", l = {MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD}, m = "invokeSuspend")
    public static final class w extends gu.m implements Function2<u3.w.a<T>, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f33126t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f33127u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ k<T> f33128v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(k<T> kVar, eu.b<? super w> bVar) {
            super(2, bVar);
            this.f33128v = kVar;
        }

        @Override // gu.a
        @NotNull
        public final eu.b<Unit> create(@Nullable Object obj, @NotNull eu.b<?> bVar) {
            w wVar = new w(this.f33128v, bVar);
            wVar.f33127u = obj;
            return wVar;
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f33126t;
            if (i10 == 0) {
                zt.o.b(obj);
                u3.w.a aVar = (u3.w.a) this.f33127u;
                k<T> kVar = this.f33128v;
                this.f33126t = 1;
                if (kVar.t(aVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
            }
            return Unit.f21539a;
        }

        @Override // p001kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull u3.w.a<T> aVar, @Nullable eu.b<? super Unit> bVar) {
            return ((w) create(aVar, bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @gu.f(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {348}, m = "writeData$datastore_core_release")
    public static final class x extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33129t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f33130u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ k<T> f33131v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f33132w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(k<T> kVar, eu.b<? super x> bVar) {
            super(bVar);
            this.f33131v = kVar;
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33130u = obj;
            this.f33132w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return this.f33131v.B(null, false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lu3/k0;", BuildConfig.FLAVOR, "<anonymous>", "(Lu3/k0;)V"}, k = 3, mv = {1, 8, 0})
    @gu.f(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", l = {352, 353}, m = "invokeSuspend")
    public static final class y extends gu.m implements Function2<k0<T>, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f33133t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f33134u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f33135v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ p001kotlin.jvm.internal.a0 f33136w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ k<T> f33137x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ T f33138y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final /* synthetic */ boolean f33139z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(p001kotlin.jvm.internal.a0 a0Var, k<T> kVar, T t8, boolean z10, eu.b<? super y> bVar) {
            super(2, bVar);
            this.f33136w = a0Var;
            this.f33137x = kVar;
            this.f33138y = t8;
            this.f33139z = z10;
        }

        @Override // gu.a
        @NotNull
        public final eu.b<Unit> create(@Nullable Object obj, @NotNull eu.b<?> bVar) {
            y yVar = new y(this.f33136w, this.f33137x, this.f33138y, this.f33139z, bVar);
            yVar.f33135v = obj;
            return yVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
        
            if (r3.e(r7, r6) == r0) goto L16;
         */
        @Override // gu.a
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = fu.c.e()
                int r1 = r6.f33134u
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                zt.o.b(r7)
                goto L5d
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.f33133t
                kotlin.jvm.internal.a0 r1 = (p001kotlin.jvm.internal.a0) r1
                java.lang.Object r3 = r6.f33135v
                u3.k0 r3 = (u3.k0) r3
                zt.o.b(r7)
                goto L45
            L26:
                zt.o.b(r7)
                java.lang.Object r7 = r6.f33135v
                u3.k0 r7 = (u3.k0) r7
                kotlin.jvm.internal.a0 r1 = r6.f33136w
                u3.k<T> r4 = r6.f33137x
                u3.t r4 = u3.k.c(r4)
                r6.f33135v = r7
                r6.f33133t = r1
                r6.f33134u = r3
                java.lang.Object r3 = r4.d(r6)
                if (r3 != r0) goto L42
                goto L5c
            L42:
                r5 = r3
                r3 = r7
                r7 = r5
            L45:
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                r1.f21605a = r7
                T r7 = r6.f33138y
                r1 = 0
                r6.f33135v = r1
                r6.f33133t = r1
                r6.f33134u = r2
                java.lang.Object r7 = r3.e(r7, r6)
                if (r7 != r0) goto L5d
            L5c:
                return r0
            L5d:
                boolean r7 = r6.f33139z
                if (r7 == 0) goto L7d
                u3.k<T> r7 = r6.f33137x
                u3.l r7 = u3.k.d(r7)
                u3.f r0 = new u3.f
                T r1 = r6.f33138y
                if (r1 == 0) goto L72
                int r2 = r1.hashCode()
                goto L73
            L72:
                r2 = 0
            L73:
                kotlin.jvm.internal.a0 r3 = r6.f33136w
                int r3 = r3.f21605a
                r0.<init>(r1, r2, r3)
                r7.c(r0)
            L7d:
                kotlin.Unit r7 = p001kotlin.Unit.f21539a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: u3.k.y.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p001kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull k0<T> k0Var, @Nullable eu.b<? super Unit> bVar) {
            return ((y) create(k0Var, bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    public k(@NotNull e0<T> storage, @NotNull List<? extends Function2<? super u3.s<T>, ? super eu.b<? super Unit>, ? extends Object>> initTasksList, @NotNull u3.e<T> corruptionHandler, @NotNull p0 scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
        Intrinsics.checkNotNullParameter(corruptionHandler, "corruptionHandler");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.storage = storage;
        this.corruptionHandler = corruptionHandler;
        this.scope = scope;
        this.data = dv.j.w(new d(this, null));
        this.collectorMutex = kv.g.b(false, 1, null);
        this.inMemoryCache = new u3.l<>();
        this.readAndInit = new b(this, initTasksList);
        this.storageConnectionDelegate = zt.i.a(new r(this));
        this.coordinator = zt.i.a(new c(this));
        this.writeActor = new b0<>(scope, new u(this), v.f33125i, new w(this, null));
    }

    public final Object A(Function2<? super T, ? super eu.b<? super T>, ? extends Object> function2, CoroutineContext coroutineContext, eu.b<? super T> bVar) {
        return r().e(new s(this, coroutineContext, function2, null), bVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object B(T t8, boolean z10, @NotNull eu.b<? super Integer> bVar) {
        x xVar;
        p001kotlin.jvm.internal.a0 a0Var;
        if (bVar instanceof x) {
            xVar = (x) bVar;
            int i10 = xVar.f33132w;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                xVar.f33132w = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                xVar = new x(this, bVar);
            }
        } else {
            xVar = new x(this, bVar);
        }
        Object obj = xVar.f33130u;
        Object objE = fu.c.e();
        int i11 = xVar.f33132w;
        if (i11 == 0) {
            zt.o.b(obj);
            p001kotlin.jvm.internal.a0 a0Var2 = new p001kotlin.jvm.internal.a0();
            f0<T> f0VarS = s();
            y yVar = new y(a0Var2, this, t8, z10, null);
            xVar.f33129t = a0Var2;
            xVar.f33132w = 1;
            if (f0VarS.b(yVar, xVar) == objE) {
                return objE;
            }
            a0Var = a0Var2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a0Var = (p001kotlin.jvm.internal.a0) xVar.f33129t;
            zt.o.b(obj);
        }
        return gu.b.c(a0Var.f21605a);
    }

    @Override // u3.i
    @Nullable
    public Object a(@NotNull Function2<? super T, ? super eu.b<? super T>, ? extends Object> function2, @NotNull eu.b<? super T> bVar) {
        j0 j0Var = (j0) bVar.getContext().get(j0.Companion.C0664a.f32996a);
        if (j0Var != null) {
            j0Var.a(this);
        }
        return av.i.g(new j0(j0Var, this), new t(this, function2, null), bVar);
    }

    @Override // u3.i
    @NotNull
    public dv.h<T> getData() {
        return this.data;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(eu.b<? super Unit> bVar) {
        e eVar;
        k<T> kVar;
        kv.a aVar;
        if (bVar instanceof e) {
            eVar = (e) bVar;
            int i10 = eVar.f33055x;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                eVar.f33055x = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                eVar = new e(this, bVar);
            }
        } else {
            eVar = new e(this, bVar);
        }
        Object obj = eVar.f33053v;
        Object objE = fu.c.e();
        int i11 = eVar.f33055x;
        if (i11 == 0) {
            zt.o.b(obj);
            kv.a aVar2 = this.collectorMutex;
            eVar.f33051t = this;
            eVar.f33052u = aVar2;
            eVar.f33055x = 1;
            if (aVar2.d(null, eVar) == objE) {
                return objE;
            }
            kVar = this;
            aVar = aVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (kv.a) eVar.f33052u;
            kVar = (k) eVar.f33051t;
            zt.o.b(obj);
        }
        try {
            int i12 = kVar.collectorCounter - 1;
            kVar.collectorCounter = i12;
            if (i12 == 0) {
                d2 d2Var = kVar.collectorJob;
                if (d2Var != null) {
                    d2.a.a(d2Var, null, 1, null);
                }
                kVar.collectorJob = null;
            }
            Unit unit = Unit.f21539a;
            return Unit.f21539a;
        } finally {
            aVar.f(null);
        }
    }

    public final <R> Object q(boolean z10, Function1<? super eu.b<? super R>, ? extends Object> function1, eu.b<? super R> bVar) {
        return z10 ? function1.invoke(bVar) : r().e(new f(function1, null), bVar);
    }

    public final u3.t r() {
        return (u3.t) this.coordinator.getValue();
    }

    @NotNull
    public final f0<T> s() {
        return this.storageConnectionDelegate.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b4, code lost:
    
        if (r9 == r1) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [u3.k] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, u3.k, u3.k<T>] */
    /* JADX WARN: Type inference failed for: r9v3, types: [av.x] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(u3.w.a<T> r9, eu.b<? super p001kotlin.Unit> r10) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.k.t(u3.w$a, eu.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(eu.b<? super Unit> bVar) {
        h hVar;
        k<T> kVar;
        kv.a aVar;
        if (bVar instanceof h) {
            hVar = (h) bVar;
            int i10 = hVar.f33068x;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                hVar.f33068x = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                hVar = new h(this, bVar);
            }
        } else {
            hVar = new h(this, bVar);
        }
        Object obj = hVar.f33066v;
        Object objE = fu.c.e();
        int i11 = hVar.f33068x;
        if (i11 == 0) {
            zt.o.b(obj);
            kv.a aVar2 = this.collectorMutex;
            hVar.f33064t = this;
            hVar.f33065u = aVar2;
            hVar.f33068x = 1;
            if (aVar2.d(null, hVar) == objE) {
                return objE;
            }
            kVar = this;
            aVar = aVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (kv.a) hVar.f33065u;
            kVar = (k) hVar.f33064t;
            zt.o.b(obj);
        }
        try {
            int i12 = kVar.collectorCounter + 1;
            kVar.collectorCounter = i12;
            if (i12 == 1) {
                kVar.collectorJob = av.k.d(kVar.scope, null, null, new i(kVar, null), 3, null);
            }
            Unit unit = Unit.f21539a;
            return Unit.f21539a;
        } finally {
            aVar.f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        if (r4.c(r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(eu.b<? super p001kotlin.Unit> r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof u3.k.j
            if (r0 == 0) goto L13
            r0 = r6
            u3.k$j r0 = (u3.k.j) r0
            int r1 = r0.f33076x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33076x = r1
            goto L18
        L13:
            u3.k$j r0 = new u3.k$j
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f33074v
            java.lang.Object r1 = fu.c.e()
            int r2 = r0.f33076x
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            int r1 = r0.f33073u
            java.lang.Object r0 = r0.f33072t
            u3.k r0 = (u3.k) r0
            zt.o.b(r6)     // Catch: java.lang.Throwable -> L32
            goto L6c
        L32:
            r6 = move-exception
            goto L73
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3c:
            java.lang.Object r2 = r0.f33072t
            u3.k r2 = (u3.k) r2
            zt.o.b(r6)
            goto L57
        L44:
            zt.o.b(r6)
            u3.t r6 = r5.r()
            r0.f33072t = r5
            r0.f33076x = r4
            java.lang.Object r6 = r6.a(r0)
            if (r6 != r1) goto L56
            goto L6b
        L56:
            r2 = r5
        L57:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            u3.k<T>$b r4 = r2.readAndInit     // Catch: java.lang.Throwable -> L6f
            r0.f33072t = r2     // Catch: java.lang.Throwable -> L6f
            r0.f33073u = r6     // Catch: java.lang.Throwable -> L6f
            r0.f33076x = r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r6 = r4.c(r0)     // Catch: java.lang.Throwable -> L6f
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r6 = p001kotlin.Unit.f21539a
            return r6
        L6f:
            r0 = move-exception
            r1 = r6
            r6 = r0
            r0 = r2
        L73:
            u3.l<T> r0 = r0.inMemoryCache
            u3.x r2 = new u3.x
            r2.<init>(r6, r1)
            r0.c(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.k.v(eu.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c0, code lost:
    
        if (r11 == r1) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w(boolean r10, eu.b<? super u3.d0<T>> r11) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.k.w(boolean, eu.b):java.lang.Object");
    }

    public final Object x(eu.b<? super T> bVar) {
        return g0.a(s(), bVar);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:60:0x010d  */
    /* JADX WARN: Code duplicated, block: B:66:0x012c  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0155  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:84:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object, u3.k] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r6v10, types: [u3.k] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, u3.k] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, u3.k] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2, types: [u3.k] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, u3.k, u3.k<T>] */
    public final Object y(boolean z10, eu.b<? super u3.f<T>> bVar) throws u3.d, IllegalAccessException, InvocationTargetException {
        n nVar;
        ?? r10;
        p001kotlin.jvm.internal.c0 c0Var;
        Object objA;
        u3.d dVar;
        p001kotlin.jvm.internal.c0 c0Var2;
        ?? r11;
        p001kotlin.jvm.internal.a0 a0Var;
        u3.d dVar2;
        p pVar;
        p001kotlin.jvm.internal.a0 a0Var2;
        p001kotlin.jvm.internal.c0 c0Var3;
        ?? r12;
        ?? r13;
        int iHashCode;
        Object objA2;
        boolean z11;
        int i10;
        Object obj;
        ?? r14;
        ?? r15;
        if (bVar instanceof n) {
            nVar = (n) bVar;
            int i11 = nVar.B;
            if ((i11 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                nVar.B = i11 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                nVar = new n(this, bVar);
            }
        } else {
            nVar = new n(this, bVar);
        }
        Object obj2 = (T) nVar.f33097z;
        Object objE = fu.c.e();
        ?? r16 = nVar.B;
        try {
            switch (r16) {
                case 0:
                    zt.o.b(obj2);
                    try {
                        if (z10) {
                            nVar.f33091t = this;
                            nVar.f33095x = z10;
                            nVar.B = 1;
                            obj2 = (T) x(nVar);
                            if (obj2 != objE) {
                                r13 = this;
                                if (obj2 != null) {
                                    try {
                                        iHashCode = obj2.hashCode();
                                    } catch (u3.d e10) {
                                        e = e10;
                                        r14 = r13;
                                        r10 = r14;
                                        c0Var = new p001kotlin.jvm.internal.c0();
                                        u3.e<T> eVar = r10.corruptionHandler;
                                        nVar.f33091t = r10;
                                        nVar.f33092u = e;
                                        nVar.f33093v = c0Var;
                                        nVar.f33094w = c0Var;
                                        nVar.f33095x = z10;
                                        nVar.B = 5;
                                        objA = eVar.a(e, nVar);
                                        if (objA != objE) {
                                            dVar = e;
                                            obj2 = (T) objA;
                                            c0Var2 = c0Var;
                                            r11 = r10;
                                            c0Var2.f21608a = (T) obj2;
                                            a0Var = new p001kotlin.jvm.internal.a0();
                                            try {
                                                pVar = new p(c0Var, r11, a0Var, null);
                                                nVar.f33091t = dVar;
                                                nVar.f33092u = c0Var;
                                                nVar.f33093v = a0Var;
                                                nVar.f33094w = null;
                                                nVar.B = 6;
                                                if (r11.q(z10, pVar, nVar) != objE) {
                                                    a0Var2 = a0Var;
                                                    c0Var3 = c0Var;
                                                    T t8 = c0Var3.f21608a;
                                                    return new u3.f(t8, t8 != null ? t8.hashCode() : 0, a0Var2.f21605a);
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                dVar2 = dVar;
                                                zt.a.a(dVar2, th);
                                                throw dVar2;
                                            }
                                        }
                                    }
                                } else {
                                    iHashCode = 0;
                                }
                                u3.t tVarR = r13.r();
                                nVar.f33091t = r13;
                                nVar.f33092u = obj2;
                                nVar.f33095x = z10;
                                nVar.f33096y = iHashCode;
                                nVar.B = 2;
                                objA2 = tVarR.a(nVar);
                                if (objA2 != objE) {
                                    int i12 = iHashCode;
                                    z11 = z10;
                                    i10 = i12;
                                    obj = obj2;
                                    obj2 = (T) objA2;
                                    r15 = r13;
                                    return new u3.f(obj, i10, ((Number) obj2).intValue());
                                }
                            }
                        } else {
                            u3.t tVarR2 = r();
                            nVar.f33091t = this;
                            nVar.f33095x = z10;
                            nVar.B = 3;
                            obj2 = (T) tVarR2.a(nVar);
                            if (obj2 != objE) {
                                r12 = this;
                                int iIntValue = ((Number) obj2).intValue();
                                u3.t tVarR3 = r12.r();
                                o oVar = new o(r12, iIntValue, null);
                                nVar.f33091t = r12;
                                nVar.f33095x = z10;
                                nVar.B = 4;
                                obj2 = (T) tVarR3.c(oVar, nVar);
                                if (obj2 == objE) {
                                }
                                return (u3.f) obj2;
                            }
                        }
                    } catch (u3.d e11) {
                        e = e11;
                        r10 = this;
                        c0Var = new p001kotlin.jvm.internal.c0();
                        u3.e<T> eVar2 = r10.corruptionHandler;
                        nVar.f33091t = r10;
                        nVar.f33092u = e;
                        nVar.f33093v = c0Var;
                        nVar.f33094w = c0Var;
                        nVar.f33095x = z10;
                        nVar.B = 5;
                        objA = eVar2.a(e, nVar);
                        if (objA != objE) {
                            dVar = e;
                            obj2 = (T) objA;
                            c0Var2 = c0Var;
                            r11 = r10;
                            c0Var2.f21608a = (T) obj2;
                            a0Var = new p001kotlin.jvm.internal.a0();
                            pVar = new p(c0Var, r11, a0Var, null);
                            nVar.f33091t = dVar;
                            nVar.f33092u = c0Var;
                            nVar.f33093v = a0Var;
                            nVar.f33094w = null;
                            nVar.B = 6;
                            if (r11.q(z10, pVar, nVar) != objE) {
                                a0Var2 = a0Var;
                                c0Var3 = c0Var;
                                T t10 = c0Var3.f21608a;
                                return new u3.f(t10, t10 != null ? t10.hashCode() : 0, a0Var2.f21605a);
                            }
                        }
                    }
                    return objE;
                case 1:
                    z10 = nVar.f33095x;
                    k kVar = (k) nVar.f33091t;
                    zt.o.b(obj2);
                    r13 = kVar;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    u3.t tVarR4 = r13.r();
                    nVar.f33091t = r13;
                    nVar.f33092u = obj2;
                    nVar.f33095x = z10;
                    nVar.f33096y = iHashCode;
                    nVar.B = 2;
                    objA2 = tVarR4.a(nVar);
                    if (objA2 != objE) {
                        int i13 = iHashCode;
                        z11 = z10;
                        i10 = i13;
                        obj = obj2;
                        obj2 = (T) objA2;
                        r15 = r13;
                        return new u3.f(obj, i10, ((Number) obj2).intValue());
                    }
                    return objE;
                case 2:
                    i10 = nVar.f33096y;
                    z11 = nVar.f33095x;
                    obj = nVar.f33092u;
                    r15 = (k) nVar.f33091t;
                    try {
                        zt.o.b(obj2);
                        r15 = r15;
                        return new u3.f(obj, i10, ((Number) obj2).intValue());
                    } catch (u3.d e12) {
                        e = e12;
                        z10 = z11;
                        r14 = r15;
                        r10 = r14;
                        c0Var = new p001kotlin.jvm.internal.c0();
                        u3.e<T> eVar3 = r10.corruptionHandler;
                        nVar.f33091t = r10;
                        nVar.f33092u = e;
                        nVar.f33093v = c0Var;
                        nVar.f33094w = c0Var;
                        nVar.f33095x = z10;
                        nVar.B = 5;
                        objA = eVar3.a(e, nVar);
                        if (objA != objE) {
                            dVar = e;
                            obj2 = (T) objA;
                            c0Var2 = c0Var;
                            r11 = r10;
                            c0Var2.f21608a = (T) obj2;
                            a0Var = new p001kotlin.jvm.internal.a0();
                            pVar = new p(c0Var, r11, a0Var, null);
                            nVar.f33091t = dVar;
                            nVar.f33092u = c0Var;
                            nVar.f33093v = a0Var;
                            nVar.f33094w = null;
                            nVar.B = 6;
                            if (r11.q(z10, pVar, nVar) != objE) {
                                a0Var2 = a0Var;
                                c0Var3 = c0Var;
                                T t11 = c0Var3.f21608a;
                                return new u3.f(t11, t11 != null ? t11.hashCode() : 0, a0Var2.f21605a);
                            }
                        }
                        return objE;
                    }
                case 3:
                    z10 = nVar.f33095x;
                    k kVar2 = (k) nVar.f33091t;
                    zt.o.b(obj2);
                    r12 = kVar2;
                    int iIntValue2 = ((Number) obj2).intValue();
                    u3.t tVarR5 = r12.r();
                    o oVar2 = new o(r12, iIntValue2, null);
                    nVar.f33091t = r12;
                    nVar.f33095x = z10;
                    nVar.B = 4;
                    obj2 = (T) tVarR5.c(oVar2, nVar);
                    if (obj2 == objE) {
                        return objE;
                    }
                    return (u3.f) obj2;
                case 4:
                    boolean z12 = nVar.f33095x;
                    zt.o.b(obj2);
                    return (u3.f) obj2;
                case 5:
                    z10 = nVar.f33095x;
                    p001kotlin.jvm.internal.c0 c0Var4 = (p001kotlin.jvm.internal.c0) nVar.f33094w;
                    p001kotlin.jvm.internal.c0 c0Var5 = (p001kotlin.jvm.internal.c0) nVar.f33093v;
                    dVar = (u3.d) nVar.f33092u;
                    k kVar3 = (k) nVar.f33091t;
                    zt.o.b(obj2);
                    c0Var2 = c0Var4;
                    c0Var = c0Var5;
                    r11 = kVar3;
                    c0Var2.f21608a = (T) obj2;
                    a0Var = new p001kotlin.jvm.internal.a0();
                    pVar = new p(c0Var, r11, a0Var, null);
                    nVar.f33091t = dVar;
                    nVar.f33092u = c0Var;
                    nVar.f33093v = a0Var;
                    nVar.f33094w = null;
                    nVar.B = 6;
                    if (r11.q(z10, pVar, nVar) != objE) {
                        a0Var2 = a0Var;
                        c0Var3 = c0Var;
                        T t12 = c0Var3.f21608a;
                        return new u3.f(t12, t12 != null ? t12.hashCode() : 0, a0Var2.f21605a);
                    }
                    return objE;
                case 6:
                    a0Var2 = (p001kotlin.jvm.internal.a0) nVar.f33093v;
                    c0Var3 = (p001kotlin.jvm.internal.c0) nVar.f33092u;
                    dVar2 = (u3.d) nVar.f33091t;
                    try {
                        zt.o.b(obj2);
                        T t13 = c0Var3.f21608a;
                        return new u3.f(t13, t13 != null ? t13.hashCode() : 0, a0Var2.f21605a);
                    } catch (Throwable th3) {
                        th = th3;
                        zt.a.a(dVar2, th);
                        throw dVar2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (u3.d e13) {
            e = e13;
            r10 = r16;
        }
    }

    public final Object z(boolean z10, eu.b<? super d0<T>> bVar) {
        return av.i.g(this.scope.getCoroutineContext(), new q(this, z10, null), bVar);
    }
}
