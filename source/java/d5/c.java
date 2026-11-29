package d5;

import a5.q;
import a5.r;
import androidx.core.view.inputmethod.EditorInfoCompat;
import av.p0;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.coroutines.CoroutineContext;
import p001kotlin.jvm.functions.Function1;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.Intrinsics;
import y4.c0;
import y4.f0;
import y4.g0;
import y4.u;
import y4.v;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001aB\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0087@¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a<\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0006H\u0087@¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001c\u0010\u0012\u001a\u00020\u0011*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0003H\u0080@¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"R", "Ly4/u;", "db", BuildConfig.FLAVOR, "isReadOnly", "inTransaction", "Lkotlin/Function1;", "Lg5/b;", "block", "d", "(Ly4/u;ZZLkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "b", "(Ly4/u;ZZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Leu/b;", BuildConfig.FLAVOR, "c", "(Ly4/u;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "a", "(Ly4/u;ZLeu/b;)Ljava/lang/Object;", "Ljava/io/File;", "databaseFile", BuildConfig.FLAVOR, "e", "(Ljava/io/File;)I", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/util/DBUtil")
public final /* synthetic */ class c {

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lav/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1", f = "DBUtil.android.kt", l = {72}, m = "invokeSuspend")
    public static final class a<R> extends gu.m implements Function2<p0, eu.b<? super R>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f11887t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ CoroutineContext f11888u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ u f11889v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ boolean f11890w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ boolean f11891x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ Function1<g5.b, R> f11892y;

        /* JADX INFO: renamed from: d5.c$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lav/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1", f = "DBUtil.android.kt", l = {260}, m = "invokeSuspend")
        public static final class C0213a extends gu.m implements Function2<p0, eu.b<? super R>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f11893t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ u f11894u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ boolean f11895v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public final /* synthetic */ boolean f11896w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public final /* synthetic */ Function1<g5.b, R> f11897x;

            /* JADX INFO: renamed from: d5.c$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Ly4/g0;", "transactor", "<anonymous>"}, k = 3, mv = {2, 1, 0})
            @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1", f = "DBUtil.android.kt", l = {56, 57, 59, 60}, m = "invokeSuspend")
            public static final class C0214a extends gu.m implements Function2<g0, eu.b<? super R>, Object> {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                public Object f11898t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                public int f11899u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                public /* synthetic */ Object f11900v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                public final /* synthetic */ boolean f11901w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public final /* synthetic */ boolean f11902x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                public final /* synthetic */ u f11903y;

                /* JADX INFO: renamed from: z, reason: collision with root package name */
                public final /* synthetic */ Function1 f11904z;

                /* JADX INFO: renamed from: d5.c$a$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Ly4/f0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
                @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", l = {}, m = "invokeSuspend")
                public static final class C0215a extends gu.m implements Function2<f0<R>, eu.b<? super R>, Object> {

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    public int f11905t;

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    public /* synthetic */ Object f11906u;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    public final /* synthetic */ Function1 f11907v;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0215a(eu.b bVar, Function1 function1) {
                        super(2, bVar);
                        this.f11907v = function1;
                    }

                    @Override // gu.a
                    public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                        C0215a c0215a = new C0215a(bVar, this.f11907v);
                        c0215a.f11906u = obj;
                        return c0215a;
                    }

                    @Override // gu.a
                    public final Object invokeSuspend(Object obj) {
                        fu.c.e();
                        if (this.f11905t != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        zt.o.b(obj);
                        f0 f0Var = (f0) this.f11906u;
                        Intrinsics.d(f0Var, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                        return this.f11907v.invoke(((q) f0Var).getDelegate());
                    }

                    @Override // p001kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(f0<R> f0Var, eu.b<? super R> bVar) {
                        return ((C0215a) create(f0Var, bVar)).invokeSuspend(Unit.f21539a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0214a(boolean z10, boolean z11, u uVar, eu.b bVar, Function1 function1) {
                    super(2, bVar);
                    this.f11901w = z10;
                    this.f11902x = z11;
                    this.f11903y = uVar;
                    this.f11904z = function1;
                }

                @Override // gu.a
                public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                    C0214a c0214a = new C0214a(this.f11901w, this.f11902x, this.f11903y, bVar, this.f11904z);
                    c0214a.f11900v = obj;
                    return c0214a;
                }

                /* JADX WARN: Code duplicated, block: B:37:0x00a2 A[PHI: r1 r8
                  0x00a2: PHI (r1v11 y4.g0) = (r1v8 y4.g0), (r1v18 y4.g0) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]
                  0x00a2: PHI (r8v15 java.lang.Object) = (r8v14 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
                /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
                /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
                /* JADX WARN: Code duplicated, block: B:47:0x00c5 A[RETURN] */
                @Override // gu.a
                public final Object invokeSuspend(Object obj) {
                    g0.a aVar;
                    g0 g0Var;
                    g0 g0Var2;
                    g0.a aVar2;
                    g0 g0Var3;
                    Object objB;
                    Object obj2;
                    Object objE = fu.c.e();
                    int i10 = this.f11899u;
                    if (i10 == 0) {
                        zt.o.b(obj);
                        g0 g0Var4 = (g0) this.f11900v;
                        if (!this.f11901w) {
                            Intrinsics.d(g0Var4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                            return this.f11904z.invoke(((q) g0Var4).getDelegate());
                        }
                        boolean z10 = this.f11902x;
                        aVar = z10 ? g0.a.DEFERRED : g0.a.IMMEDIATE;
                        if (z10) {
                            g0Var = g0Var4;
                            C0215a c0215a = new C0215a(null, this.f11904z);
                            this.f11900v = g0Var;
                            this.f11898t = null;
                            this.f11899u = 3;
                            obj = g0Var.c(aVar, c0215a, this);
                            if (obj != objE) {
                                if (this.f11902x) {
                                    return obj;
                                }
                                this.f11900v = obj;
                                this.f11899u = 4;
                                objB = g0Var.b(this);
                                if (objB != objE) {
                                    obj2 = obj;
                                    obj = objB;
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.f11903y.t().u();
                                    }
                                    return obj2;
                                }
                            }
                        } else {
                            this.f11900v = g0Var4;
                            this.f11898t = aVar;
                            this.f11899u = 1;
                            Object objB2 = g0Var4.b(this);
                            if (objB2 != objE) {
                                g0Var2 = g0Var4;
                                obj = objB2;
                                aVar2 = aVar;
                            }
                        }
                        return objE;
                    }
                    if (i10 == 1) {
                        aVar2 = (g0.a) this.f11898t;
                        g0Var2 = (g0) this.f11900v;
                        zt.o.b(obj);
                    } else {
                        if (i10 == 2) {
                            aVar2 = (g0.a) this.f11898t;
                            g0Var3 = (g0) this.f11900v;
                            zt.o.b(obj);
                            aVar = aVar2;
                            g0Var = g0Var3;
                            C0215a c0215a2 = new C0215a(null, this.f11904z);
                            this.f11900v = g0Var;
                            this.f11898t = null;
                            this.f11899u = 3;
                            obj = g0Var.c(aVar, c0215a2, this);
                            if (obj != objE) {
                                if (this.f11902x) {
                                    return obj;
                                }
                                this.f11900v = obj;
                                this.f11899u = 4;
                                objB = g0Var.b(this);
                                if (objB != objE) {
                                    obj2 = obj;
                                    obj = objB;
                                }
                            }
                            return objE;
                        }
                        if (i10 == 3) {
                            g0Var = (g0) this.f11900v;
                            zt.o.b(obj);
                            if (this.f11902x) {
                                return obj;
                            }
                            this.f11900v = obj;
                            this.f11899u = 4;
                            objB = g0Var.b(this);
                            if (objB != objE) {
                                obj2 = obj;
                                obj = objB;
                            }
                            return objE;
                        }
                        if (i10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj2 = this.f11900v;
                        zt.o.b(obj);
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        this.f11903y.t().u();
                    }
                    return obj2;
                    if (((Boolean) obj).booleanValue()) {
                        aVar = aVar2;
                        g0Var = g0Var2;
                        C0215a c0215a3 = new C0215a(null, this.f11904z);
                        this.f11900v = g0Var;
                        this.f11898t = null;
                        this.f11899u = 3;
                        obj = g0Var.c(aVar, c0215a3, this);
                        if (obj != objE) {
                            if (this.f11902x) {
                                return obj;
                            }
                            this.f11900v = obj;
                            this.f11899u = 4;
                            objB = g0Var.b(this);
                            if (objB != objE) {
                                obj2 = obj;
                                obj = objB;
                                if (!((Boolean) obj).booleanValue()) {
                                    this.f11903y.t().u();
                                }
                                return obj2;
                            }
                        }
                    } else {
                        androidx.room.c cVarT = this.f11903y.t();
                        this.f11900v = g0Var2;
                        this.f11898t = aVar2;
                        this.f11899u = 2;
                        if (cVarT.A(this) != objE) {
                            g0Var3 = g0Var2;
                            aVar = aVar2;
                            g0Var = g0Var3;
                            C0215a c0215a4 = new C0215a(null, this.f11904z);
                            this.f11900v = g0Var;
                            this.f11898t = null;
                            this.f11899u = 3;
                            obj = g0Var.c(aVar, c0215a4, this);
                            if (obj != objE) {
                                if (this.f11902x) {
                                    return obj;
                                }
                                this.f11900v = obj;
                                this.f11899u = 4;
                                objB = g0Var.b(this);
                                if (objB != objE) {
                                    obj2 = obj;
                                    obj = objB;
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.f11903y.t().u();
                                    }
                                    return obj2;
                                }
                            }
                        }
                    }
                    return objE;
                }

                @Override // p001kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(g0 g0Var, eu.b<? super R> bVar) {
                    return ((C0214a) create(g0Var, bVar)).invokeSuspend(Unit.f21539a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0213a(u uVar, boolean z10, boolean z11, Function1<? super g5.b, ? extends R> function1, eu.b<? super C0213a> bVar) {
                super(2, bVar);
                this.f11894u = uVar;
                this.f11895v = z10;
                this.f11896w = z11;
                this.f11897x = function1;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                return new C0213a(this.f11894u, this.f11895v, this.f11896w, this.f11897x, bVar);
            }

            @Override // p001kotlin.jvm.functions.Function2
            public final Object invoke(p0 p0Var, eu.b<? super R> bVar) {
                return ((C0213a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                Object objE = fu.c.e();
                int i10 = this.f11893t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zt.o.b(obj);
                    return obj;
                }
                zt.o.b(obj);
                boolean z10 = !(this.f11894u.F() && this.f11894u.G()) && this.f11895v;
                u uVar = this.f11894u;
                boolean z11 = this.f11896w;
                C0214a c0214a = new C0214a(z10, z11, uVar, null, this.f11897x);
                this.f11893t = 1;
                Object objW = uVar.W(z11, c0214a, this);
                return objW == objE ? objE : objW;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(CoroutineContext coroutineContext, u uVar, boolean z10, boolean z11, Function1<? super g5.b, ? extends R> function1, eu.b<? super a> bVar) {
            super(2, bVar);
            this.f11888u = coroutineContext;
            this.f11889v = uVar;
            this.f11890w = z10;
            this.f11891x = z11;
            this.f11892y = function1;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new a(this.f11888u, this.f11889v, this.f11890w, this.f11891x, this.f11892y, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super R> bVar) {
            return ((a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f11887t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
                return obj;
            }
            zt.o.b(obj);
            CoroutineContext coroutineContext = this.f11888u;
            C0213a c0213a = new C0213a(this.f11889v, this.f11890w, this.f11891x, this.f11892y, null);
            this.f11887t = 1;
            Object objG = av.i.g(coroutineContext, c0213a, this);
            return objG == objE ? objE : objG;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lav/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", f = "DBUtil.android.kt", l = {261}, m = "invokeSuspend")
    public static final class b<R> extends gu.m implements Function2<p0, eu.b<? super R>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f11908t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ u f11909u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ Function1 f11910v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(eu.b bVar, u uVar, Function1 function1) {
            super(2, bVar);
            this.f11909u = uVar;
            this.f11910v = function1;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new b(bVar, this.f11909u, this.f11910v);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super R> bVar) {
            return ((b) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f11908t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
                return obj;
            }
            zt.o.b(obj);
            u uVar = this.f11909u;
            e eVar = new e(true, false, uVar, null, this.f11910v);
            this.f11908t = 1;
            Object objW = uVar.W(false, eVar, this);
            return objW == objE ? objE : objW;
        }
    }

    /* JADX INFO: renamed from: d5.c$c, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt", f = "DBUtil.android.kt", l = {97, 262, 264, 264}, m = "performInTransactionSuspending")
    public static final class C0216c<R> extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f11911t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f11912u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f11913v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f11914w;

        public C0216c(eu.b<? super C0216c> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11913v = obj;
            this.f11914w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return d5.a.d(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", "R"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2", f = "DBUtil.android.kt", l = {260}, m = "invokeSuspend")
    public static final class d<R> extends gu.m implements Function1<eu.b<? super R>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f11915t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ u f11916u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ Function1<eu.b<? super R>, Object> f11917v;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Ly4/g0;", "transactor", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1", f = "DBUtil.android.kt", l = {56, 57, 59, 60, 172}, m = "invokeSuspend")
        public static final class a extends gu.m implements Function2<g0, eu.b<? super R>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public Object f11918t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public int f11919u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public /* synthetic */ Object f11920v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public final /* synthetic */ boolean f11921w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public final /* synthetic */ boolean f11922x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public final /* synthetic */ u f11923y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            public final /* synthetic */ Function1 f11924z;

            /* JADX INFO: renamed from: d5.c$d$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Ly4/f0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
            @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", l = {60}, m = "invokeSuspend")
            public static final class C0217a extends gu.m implements Function2<f0<R>, eu.b<? super R>, Object> {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                public int f11925t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                public /* synthetic */ Object f11926u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                public final /* synthetic */ Function1 f11927v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0217a(eu.b bVar, Function1 function1) {
                    super(2, bVar);
                    this.f11927v = function1;
                }

                @Override // gu.a
                public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                    C0217a c0217a = new C0217a(bVar, this.f11927v);
                    c0217a.f11926u = obj;
                    return c0217a;
                }

                @Override // gu.a
                public final Object invokeSuspend(Object obj) {
                    Object objE = fu.c.e();
                    int i10 = this.f11925t;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        zt.o.b(obj);
                        return obj;
                    }
                    zt.o.b(obj);
                    Function1 function1 = this.f11927v;
                    this.f11925t = 1;
                    p001kotlin.jvm.internal.l.c(6);
                    Object objInvoke = function1.invoke(this);
                    p001kotlin.jvm.internal.l.c(7);
                    return objInvoke == objE ? objE : objInvoke;
                }

                @Override // p001kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(f0<R> f0Var, eu.b<? super R> bVar) {
                    return ((C0217a) create(f0Var, bVar)).invokeSuspend(Unit.f21539a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z10, boolean z11, u uVar, eu.b bVar, Function1 function1) {
                super(2, bVar);
                this.f11921w = z10;
                this.f11922x = z11;
                this.f11923y = uVar;
                this.f11924z = function1;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                a aVar = new a(this.f11921w, this.f11922x, this.f11923y, bVar, this.f11924z);
                aVar.f11920v = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:38:0x00a8 A[PHI: r1 r9
              0x00a8: PHI (r1v12 y4.g0) = (r1v9 y4.g0), (r1v19 y4.g0) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
              0x00a8: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
            /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
            /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
            /* JADX WARN: Code duplicated, block: B:48:0x00cb A[RETURN] */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
            
                if (r9.A(r8) == r0) goto L51;
             */
            @Override // gu.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    Method dump skipped, instruction units count: 224
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: d5.c.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // p001kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(g0 g0Var, eu.b<? super R> bVar) {
                return ((a) create(g0Var, bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(u uVar, Function1<? super eu.b<? super R>, ? extends Object> function1, eu.b<? super d> bVar) {
            super(1, bVar);
            this.f11916u = uVar;
            this.f11917v = function1;
        }

        @Override // gu.a
        public final eu.b<Unit> create(eu.b<?> bVar) {
            return new d(this.f11916u, this.f11917v, bVar);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f11915t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
                return obj;
            }
            zt.o.b(obj);
            u uVar = this.f11916u;
            a aVar = new a(true, false, uVar, null, this.f11917v);
            this.f11915t = 1;
            Object objW = uVar.W(false, aVar, this);
            return objW == objE ? objE : objW;
        }

        @Override // p001kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(eu.b<? super R> bVar) {
            return ((d) create(bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Ly4/g0;", "transactor", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1", f = "DBUtil.android.kt", l = {56, 57, 59, 60, 172}, m = "invokeSuspend")
    public static final class e<R> extends gu.m implements Function2<g0, eu.b<? super R>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f11928t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f11929u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f11930v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ boolean f11931w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ boolean f11932x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ u f11933y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final /* synthetic */ Function1 f11934z;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Ly4/f0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", l = {60}, m = "invokeSuspend")
        public static final class a extends gu.m implements Function2<f0<R>, eu.b<? super R>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f11935t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public /* synthetic */ Object f11936u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ Function1 f11937v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(eu.b bVar, Function1 function1) {
                super(2, bVar);
                this.f11937v = function1;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                a aVar = new a(bVar, this.f11937v);
                aVar.f11936u = obj;
                return aVar;
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                Object objE = fu.c.e();
                int i10 = this.f11935t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zt.o.b(obj);
                    return obj;
                }
                zt.o.b(obj);
                Function1 function1 = this.f11937v;
                this.f11935t = 1;
                p001kotlin.jvm.internal.l.c(6);
                Object objInvoke = function1.invoke(this);
                p001kotlin.jvm.internal.l.c(7);
                return objInvoke == objE ? objE : objInvoke;
            }

            @Override // p001kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(f0<R> f0Var, eu.b<? super R> bVar) {
                return ((a) create(f0Var, bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z10, boolean z11, u uVar, eu.b bVar, Function1 function1) {
            super(2, bVar);
            this.f11931w = z10;
            this.f11932x = z11;
            this.f11933y = uVar;
            this.f11934z = function1;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            e eVar = new e(this.f11931w, this.f11932x, this.f11933y, bVar, this.f11934z);
            eVar.f11930v = obj;
            return eVar;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00a8 A[PHI: r1 r9
          0x00a8: PHI (r1v12 y4.g0) = (r1v9 y4.g0), (r1v19 y4.g0) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
          0x00a8: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:48:0x00cb A[RETURN] */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
        
            if (r9.A(r8) == r0) goto L51;
         */
        @Override // gu.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 224
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: d5.c.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p001kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(g0 g0Var, eu.b<? super R> bVar) {
            return ((e) create(g0Var, bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lav/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", f = "DBUtil.android.kt", l = {261}, m = "invokeSuspend")
    public static final class f<R> extends gu.m implements Function2<p0, eu.b<? super R>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f11938t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ u f11939u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ boolean f11940v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ boolean f11941w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ Function1 f11942x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(eu.b bVar, u uVar, boolean z10, boolean z11, Function1 function1) {
            super(2, bVar);
            this.f11939u = uVar;
            this.f11940v = z10;
            this.f11941w = z11;
            this.f11942x = function1;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new f(bVar, this.f11939u, this.f11940v, this.f11941w, this.f11942x);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super R> bVar) {
            return ((f) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f11938t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
                return obj;
            }
            zt.o.b(obj);
            u uVar = this.f11939u;
            boolean z10 = this.f11940v;
            h hVar = new h(this.f11941w, z10, uVar, null, this.f11942x);
            this.f11938t = 1;
            Object objW = uVar.W(z10, hVar, this);
            return objW == objE ? objE : objW;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt", f = "DBUtil.android.kt", l = {262, 264, 264}, m = "performSuspending")
    public static final class g<R> extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f11943t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f11944u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public boolean f11945v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public boolean f11946w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public /* synthetic */ Object f11947x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f11948y;

        public g(eu.b<? super g> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11947x = obj;
            this.f11948y |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return d5.a.e(null, false, false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Ly4/g0;", "transactor", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1", f = "DBUtil.android.kt", l = {56, 57, 59, 60}, m = "invokeSuspend")
    public static final class h<R> extends gu.m implements Function2<g0, eu.b<? super R>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f11949t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f11950u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f11951v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ boolean f11952w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ boolean f11953x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ u f11954y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final /* synthetic */ Function1 f11955z;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Ly4/f0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @gu.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", l = {}, m = "invokeSuspend")
        public static final class a extends gu.m implements Function2<f0<R>, eu.b<? super R>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f11956t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public /* synthetic */ Object f11957u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ Function1 f11958v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(eu.b bVar, Function1 function1) {
                super(2, bVar);
                this.f11958v = function1;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                a aVar = new a(bVar, this.f11958v);
                aVar.f11957u = obj;
                return aVar;
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                fu.c.e();
                if (this.f11956t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
                f0 f0Var = (f0) this.f11957u;
                Intrinsics.d(f0Var, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return this.f11958v.invoke(((q) f0Var).getDelegate());
            }

            @Override // p001kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(f0<R> f0Var, eu.b<? super R> bVar) {
                return ((a) create(f0Var, bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z10, boolean z11, u uVar, eu.b bVar, Function1 function1) {
            super(2, bVar);
            this.f11952w = z10;
            this.f11953x = z11;
            this.f11954y = uVar;
            this.f11955z = function1;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            h hVar = new h(this.f11952w, this.f11953x, this.f11954y, bVar, this.f11955z);
            hVar.f11951v = obj;
            return hVar;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00a2 A[PHI: r1 r8
          0x00a2: PHI (r1v11 y4.g0) = (r1v8 y4.g0), (r1v18 y4.g0) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x00a2: PHI (r8v15 java.lang.Object) = (r8v14 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:47:0x00c5 A[RETURN] */
        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            g0.a aVar;
            g0 g0Var;
            g0 g0Var2;
            g0.a aVar2;
            g0 g0Var3;
            Object objB;
            Object obj2;
            Object objE = fu.c.e();
            int i10 = this.f11950u;
            if (i10 == 0) {
                zt.o.b(obj);
                g0 g0Var4 = (g0) this.f11951v;
                if (!this.f11952w) {
                    Intrinsics.d(g0Var4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return this.f11955z.invoke(((q) g0Var4).getDelegate());
                }
                boolean z10 = this.f11953x;
                aVar = z10 ? g0.a.DEFERRED : g0.a.IMMEDIATE;
                if (z10) {
                    g0Var = g0Var4;
                    a aVar3 = new a(null, this.f11955z);
                    this.f11951v = g0Var;
                    this.f11949t = null;
                    this.f11950u = 3;
                    obj = g0Var.c(aVar, aVar3, this);
                    if (obj != objE) {
                        if (this.f11953x) {
                            return obj;
                        }
                        this.f11951v = obj;
                        this.f11950u = 4;
                        objB = g0Var.b(this);
                        if (objB != objE) {
                            obj2 = obj;
                            obj = objB;
                            if (!((Boolean) obj).booleanValue()) {
                                this.f11954y.t().u();
                            }
                            return obj2;
                        }
                    }
                } else {
                    this.f11951v = g0Var4;
                    this.f11949t = aVar;
                    this.f11950u = 1;
                    Object objB2 = g0Var4.b(this);
                    if (objB2 != objE) {
                        g0Var2 = g0Var4;
                        obj = objB2;
                        aVar2 = aVar;
                    }
                }
                return objE;
            }
            if (i10 == 1) {
                aVar2 = (g0.a) this.f11949t;
                g0Var2 = (g0) this.f11951v;
                zt.o.b(obj);
            } else {
                if (i10 == 2) {
                    aVar2 = (g0.a) this.f11949t;
                    g0Var3 = (g0) this.f11951v;
                    zt.o.b(obj);
                    aVar = aVar2;
                    g0Var = g0Var3;
                    a aVar4 = new a(null, this.f11955z);
                    this.f11951v = g0Var;
                    this.f11949t = null;
                    this.f11950u = 3;
                    obj = g0Var.c(aVar, aVar4, this);
                    if (obj != objE) {
                        if (this.f11953x) {
                            return obj;
                        }
                        this.f11951v = obj;
                        this.f11950u = 4;
                        objB = g0Var.b(this);
                        if (objB != objE) {
                            obj2 = obj;
                            obj = objB;
                        }
                    }
                    return objE;
                }
                if (i10 == 3) {
                    g0Var = (g0) this.f11951v;
                    zt.o.b(obj);
                    if (this.f11953x) {
                        return obj;
                    }
                    this.f11951v = obj;
                    this.f11950u = 4;
                    objB = g0Var.b(this);
                    if (objB != objE) {
                        obj2 = obj;
                        obj = objB;
                    }
                    return objE;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f11951v;
                zt.o.b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.f11954y.t().u();
            }
            return obj2;
            if (((Boolean) obj).booleanValue()) {
                aVar = aVar2;
                g0Var = g0Var2;
                a aVar5 = new a(null, this.f11955z);
                this.f11951v = g0Var;
                this.f11949t = null;
                this.f11950u = 3;
                obj = g0Var.c(aVar, aVar5, this);
                if (obj != objE) {
                    if (this.f11953x) {
                        return obj;
                    }
                    this.f11951v = obj;
                    this.f11950u = 4;
                    objB = g0Var.b(this);
                    if (objB != objE) {
                        obj2 = obj;
                        obj = objB;
                        if (!((Boolean) obj).booleanValue()) {
                            this.f11954y.t().u();
                        }
                        return obj2;
                    }
                }
            } else {
                androidx.room.c cVarT = this.f11954y.t();
                this.f11951v = g0Var2;
                this.f11949t = aVar2;
                this.f11950u = 2;
                if (cVarT.A(this) != objE) {
                    g0Var3 = g0Var2;
                    aVar = aVar2;
                    g0Var = g0Var3;
                    a aVar6 = new a(null, this.f11955z);
                    this.f11951v = g0Var;
                    this.f11949t = null;
                    this.f11950u = 3;
                    obj = g0Var.c(aVar, aVar6, this);
                    if (obj != objE) {
                        if (this.f11953x) {
                            return obj;
                        }
                        this.f11951v = obj;
                        this.f11950u = 4;
                        objB = g0Var.b(this);
                        if (objB != objE) {
                            obj2 = obj;
                            obj = objB;
                            if (!((Boolean) obj).booleanValue()) {
                                this.f11954y.t().u();
                            }
                            return obj2;
                        }
                    }
                }
            }
            return objE;
        }

        @Override // p001kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(g0 g0Var, eu.b<? super R> bVar) {
            return ((h) create(g0Var, bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Nullable
    public static final Object a(@NotNull u uVar, boolean z10, @NotNull eu.b<? super CoroutineContext> bVar) {
        c0 c0Var = (c0) bVar.getContext().get(c0.INSTANCE);
        CoroutineContext transactionDispatcher = c0Var != null ? c0Var.getTransactionDispatcher() : null;
        if (uVar.F()) {
            if (transactionDispatcher != null) {
                return uVar.v().plus(transactionDispatcher);
            }
            return z10 ? uVar.C() : uVar.v();
        }
        CoroutineContext coroutineContextV = uVar.v();
        if (transactionDispatcher == null) {
            transactionDispatcher = p001kotlin.coroutines.e.f21581a;
        }
        return coroutineContextV.plus(transactionDispatcher);
    }

    public static final <R> R b(@NotNull u db2, boolean z10, boolean z11, @NotNull Function1<? super g5.b, ? extends R> block) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(block, "block");
        db2.g();
        db2.h();
        CoroutineContext coroutineContext = db2.B().get();
        if (coroutineContext == null) {
            coroutineContext = p001kotlin.coroutines.e.f21581a;
        }
        return (R) r.a(new a(coroutineContext, db2, z11, z10, block, null));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public static final <R> Object c(@NotNull u uVar, @NotNull Function1<? super eu.b<? super R>, ? extends Object> function1, @NotNull eu.b<? super R> bVar) {
        C0216c c0216c;
        u uVar2;
        Function1<? super eu.b<? super R>, ? extends Object> function2;
        if (bVar instanceof C0216c) {
            c0216c = (C0216c) bVar;
            int i10 = c0216c.f11914w;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                c0216c.f11914w = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                c0216c = new C0216c(bVar);
            }
        } else {
            c0216c = new C0216c(bVar);
        }
        C0216c c0216c2 = c0216c;
        Object objB = c0216c2.f11913v;
        Object objE = fu.c.e();
        int i11 = c0216c2.f11914w;
        if (i11 == 0) {
            zt.o.b(objB);
            if (uVar.F()) {
                d dVar = new d(uVar, function1, null);
                c0216c2.f11914w = 1;
                Object objE2 = v.e(uVar, dVar, c0216c2);
                if (objE2 != objE) {
                    return objE2;
                }
            } else if (uVar.F() && uVar.M() && uVar.G()) {
                e eVar = new e(true, false, uVar, null, function1);
                c0216c2.f11914w = 2;
                Object objW = uVar.W(false, eVar, c0216c2);
                if (objW != objE) {
                    return objW;
                }
            } else {
                c0216c2.f11911t = uVar;
                c0216c2.f11912u = function1;
                c0216c2.f11914w = 3;
                objB = d5.a.b(uVar, true, c0216c2);
                if (objB != objE) {
                    uVar2 = uVar;
                    function2 = function1;
                }
            }
        }
        if (i11 == 1) {
            zt.o.b(objB);
            return objB;
        }
        if (i11 == 2) {
            zt.o.b(objB);
            return objB;
        }
        if (i11 != 3) {
            if (i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zt.o.b(objB);
            return objB;
        }
        function2 = (Function1) c0216c2.f11912u;
        uVar2 = (u) c0216c2.f11911t;
        zt.o.b(objB);
        b bVar2 = new b(null, uVar2, function2);
        c0216c2.f11911t = null;
        c0216c2.f11912u = null;
        c0216c2.f11914w = 4;
        Object objG = av.i.g((CoroutineContext) objB, bVar2, c0216c2);
        return objG == objE ? objE : objG;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Nullable
    public static final <R> Object d(@NotNull u uVar, boolean z10, boolean z11, @NotNull Function1<? super g5.b, ? extends R> function1, @NotNull eu.b<? super R> bVar) {
        g gVar;
        u uVar2;
        boolean z12;
        Function1<? super g5.b, ? extends R> function2;
        if (bVar instanceof g) {
            gVar = (g) bVar;
            int i10 = gVar.f11948y;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                gVar.f11948y = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                gVar = new g(bVar);
            }
        } else {
            gVar = new g(bVar);
        }
        g gVar2 = gVar;
        Object obj = gVar2.f11947x;
        Object objE = fu.c.e();
        int i11 = gVar2.f11948y;
        if (i11 == 0) {
            zt.o.b(obj);
            if (uVar.F() && uVar.M() && uVar.G()) {
                h hVar = new h(z11, z10, uVar, null, function1);
                gVar2.f11948y = 1;
                Object objW = uVar.W(z10, hVar, gVar2);
                if (objW != objE) {
                    return objW;
                }
            } else {
                gVar2.f11943t = uVar;
                gVar2.f11944u = function1;
                gVar2.f11945v = z10;
                gVar2.f11946w = z11;
                gVar2.f11948y = 2;
                Object objB = d5.a.b(uVar, z11, gVar2);
                if (objB != objE) {
                    uVar2 = uVar;
                    obj = objB;
                    z12 = z11;
                    function2 = function1;
                }
            }
        }
        if (i11 == 1) {
            zt.o.b(obj);
            return obj;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zt.o.b(obj);
            return obj;
        }
        boolean z13 = gVar2.f11946w;
        z10 = gVar2.f11945v;
        Function1<? super g5.b, ? extends R> function3 = (Function1) gVar2.f11944u;
        u uVar3 = (u) gVar2.f11943t;
        zt.o.b(obj);
        z12 = z13;
        function2 = function3;
        uVar2 = uVar3;
        f fVar = new f(null, uVar2, z10, z12, function2);
        gVar2.f11943t = null;
        gVar2.f11944u = null;
        gVar2.f11948y = 3;
        Object objG = av.i.g((CoroutineContext) obj, fVar, gVar2);
        return objG == objE ? objE : objG;
    }

    public static final int e(@NotNull File databaseFile) {
        Intrinsics.checkNotNullParameter(databaseFile, "databaseFile");
        FileChannel channel = new FileInputStream(databaseFile).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i10 = byteBufferAllocate.getInt();
            lu.c.a(channel, null);
            return i10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                lu.c.a(channel, th2);
                throw th3;
            }
        }
    }
}
