package dv;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001aG\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0005¢\u0006\u0004\b\t\u0010\n\u001a]\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u000b*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\f\u001a\u00028\u00012*\b\u0001\u0010\u000e\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {BuildConfig.FLAVOR, "T", "Ldv/h;", "a", "(Ldv/h;)Ldv/h;", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "action", "b", "(Ldv/h;Lkotlin/jvm/functions/Function2;)Ldv/h;", "R", "initial", "Lkotlin/Function3;", "operation", "c", "(Ldv/h;Ljava/lang/Object;Lpu/n;)Ldv/h;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class a0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f12734a;

        /* JADX INFO: renamed from: dv.a0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0238a<T> implements i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ i f12735a;

            /* JADX INFO: renamed from: dv.a0$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @gu.f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {RequestError.RESPONSE_CODE_FAILURE}, m = "emit")
            public static final class C0239a extends gu.d {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                public /* synthetic */ Object f12736t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                public int f12737u;

                public C0239a(eu.b bVar) {
                    super(bVar);
                }

                @Override // gu.a
                public final Object invokeSuspend(Object obj) {
                    this.f12736t = obj;
                    this.f12737u |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                    return C0238a.this.emit(null, this);
                }
            }

            public C0238a(i iVar) {
                this.f12735a = iVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // dv.i
            public final Object emit(T t8, eu.b<? super Unit> bVar) {
                C0239a c0239a;
                if (bVar instanceof C0239a) {
                    c0239a = (C0239a) bVar;
                    int i10 = c0239a.f12737u;
                    if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                        c0239a.f12737u = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                    } else {
                        c0239a = new C0239a(bVar);
                    }
                } else {
                    c0239a = new C0239a(bVar);
                }
                Object obj = c0239a.f12736t;
                Object objE = fu.c.e();
                int i11 = c0239a.f12737u;
                if (i11 == 0) {
                    zt.o.b(obj);
                    i iVar = this.f12735a;
                    if (t8 != null) {
                        c0239a.f12737u = 1;
                        if (iVar.emit(t8, c0239a) == objE) {
                            return objE;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zt.o.b(obj);
                }
                return Unit.f21539a;
            }
        }

        public a(h hVar) {
            this.f12734a = hVar;
        }

        @Override // dv.h
        public Object collect(i iVar, eu.b bVar) {
            Object objCollect = this.f12734a.collect(new C0238a(iVar), bVar);
            return objCollect == fu.c.e() ? objCollect : Unit.f21539a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f12739a;
        public final /* synthetic */ Function2 b;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ i f12740a;
            public final /* synthetic */ Function2 b;

            /* JADX INFO: renamed from: dv.a0$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @gu.f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {RequestError.RESPONSE_CODE_FAILURE, 51}, m = "emit")
            public static final class C0240a extends gu.d {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                public /* synthetic */ Object f12741t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                public int f12742u;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                public Object f12744w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public Object f12745x;

                public C0240a(eu.b bVar) {
                    super(bVar);
                }

                @Override // gu.a
                public final Object invokeSuspend(Object obj) {
                    this.f12741t = obj;
                    this.f12742u |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                    return a.this.emit(null, this);
                }
            }

            public a(i iVar, Function2 function2) {
                this.f12740a = iVar;
                this.b = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
            
                if (r6.emit(r2, r0) == r1) goto L22;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // dv.i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r6, eu.b<? super p001kotlin.Unit> r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof dv.a0.b.a.C0240a
                    if (r0 == 0) goto L13
                    r0 = r7
                    dv.a0$b$a$a r0 = (dv.a0.b.a.C0240a) r0
                    int r1 = r0.f12742u
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f12742u = r1
                    goto L18
                L13:
                    dv.a0$b$a$a r0 = new dv.a0$b$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f12741t
                    java.lang.Object r1 = fu.c.e()
                    int r2 = r0.f12742u
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3e
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    zt.o.b(r7)
                    goto L6a
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.f12745x
                    dv.i r6 = (dv.i) r6
                    java.lang.Object r2 = r0.f12744w
                    zt.o.b(r7)
                    goto L5c
                L3e:
                    zt.o.b(r7)
                    dv.i r7 = r5.f12740a
                    kotlin.jvm.functions.Function2 r2 = r5.b
                    r0.f12744w = r6
                    r0.f12745x = r7
                    r0.f12742u = r4
                    r4 = 6
                    p001kotlin.jvm.internal.l.c(r4)
                    java.lang.Object r2 = r2.invoke(r6, r0)
                    r4 = 7
                    p001kotlin.jvm.internal.l.c(r4)
                    if (r2 != r1) goto L5a
                    goto L69
                L5a:
                    r2 = r6
                    r6 = r7
                L5c:
                    r7 = 0
                    r0.f12744w = r7
                    r0.f12745x = r7
                    r0.f12742u = r3
                    java.lang.Object r6 = r6.emit(r2, r0)
                    if (r6 != r1) goto L6a
                L69:
                    return r1
                L6a:
                    kotlin.Unit r6 = p001kotlin.Unit.f21539a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: dv.a0.b.a.emit(java.lang.Object, eu.b):java.lang.Object");
            }
        }

        public b(h hVar, Function2 function2) {
            this.f12739a = hVar;
            this.b = function2;
        }

        @Override // dv.h
        public Object collect(i iVar, eu.b bVar) {
            Object objCollect = this.f12739a.collect(new a(iVar, this.b), bVar);
            return objCollect == fu.c.e() ? objCollect : Unit.f21539a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"dv/a0$c", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c<R> implements h<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f12746a;
        public final /* synthetic */ h b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ pu.n f12747c;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @gu.f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1", f = "Transform.kt", l = {110, 111}, m = "collect")
        public static final class a extends gu.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public /* synthetic */ Object f12748t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public int f12749u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public Object f12751w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public Object f12752x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public Object f12753y;

            public a(eu.b bVar) {
                super(bVar);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                this.f12748t = obj;
                this.f12749u |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                return c.this.collect(null, this);
            }
        }

        public c(Object obj, h hVar, pu.n nVar) {
            this.f12746a = obj;
            this.b = hVar;
            this.f12747c = nVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0078, code lost:
        
            if (r8.collect(r5, r0) == r1) goto L22;
         */
        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
        @Override // dv.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(dv.i<? super R> r7, eu.b<? super p001kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof dv.a0.c.a
                if (r0 == 0) goto L13
                r0 = r8
                dv.a0$c$a r0 = (dv.a0.c.a) r0
                int r1 = r0.f12749u
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f12749u = r1
                goto L18
            L13:
                dv.a0$c$a r0 = new dv.a0$c$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f12748t
                java.lang.Object r1 = fu.c.e()
                int r2 = r0.f12749u
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L44
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                zt.o.b(r8)
                goto L7b
            L2c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L34:
                java.lang.Object r7 = r0.f12753y
                kotlin.jvm.internal.c0 r7 = (p001kotlin.jvm.internal.c0) r7
                java.lang.Object r2 = r0.f12752x
                dv.i r2 = (dv.i) r2
                java.lang.Object r4 = r0.f12751w
                dv.a0$c r4 = (dv.a0.c) r4
                zt.o.b(r8)
                goto L62
            L44:
                zt.o.b(r8)
                kotlin.jvm.internal.c0 r8 = new kotlin.jvm.internal.c0
                r8.<init>()
                java.lang.Object r2 = r6.f12746a
                r8.f21608a = r2
                r0.f12751w = r6
                r0.f12752x = r7
                r0.f12753y = r8
                r0.f12749u = r4
                java.lang.Object r2 = r7.emit(r2, r0)
                if (r2 != r1) goto L5f
                goto L7a
            L5f:
                r4 = r6
                r2 = r7
                r7 = r8
            L62:
                dv.h r8 = r4.b
                dv.a0$d r5 = new dv.a0$d
                pu.n r4 = r4.f12747c
                r5.<init>(r7, r4, r2)
                r7 = 0
                r0.f12751w = r7
                r0.f12752x = r7
                r0.f12753y = r7
                r0.f12749u = r3
                java.lang.Object r7 = r8.collect(r5, r0)
                if (r7 != r1) goto L7b
            L7a:
                return r1
            L7b:
                kotlin.Unit r7 = p001kotlin.Unit.f21539a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: dv.a0.c.collect(dv.i, eu.b):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d<T> implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p001kotlin.jvm.internal.c0<R> f12754a;
        public final /* synthetic */ pu.n<R, T, eu.b<? super R>, Object> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i<R> f12755c;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @gu.f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1", f = "Transform.kt", l = {105, 106}, m = "emit")
        public static final class a extends gu.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public Object f12756t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public Object f12757u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public /* synthetic */ Object f12758v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public final /* synthetic */ d<T> f12759w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public int f12760x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(d<? super T> dVar, eu.b<? super a> bVar) {
                super(bVar);
                this.f12759w = dVar;
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                this.f12758v = obj;
                this.f12760x |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                return this.f12759w.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(p001kotlin.jvm.internal.c0<R> c0Var, pu.n<? super R, ? super T, ? super eu.b<? super R>, ? extends Object> nVar, i<? super R> iVar) {
            this.f12754a = c0Var;
            this.b = nVar;
            this.f12755c = iVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
        
            if (r7.emit((R) r8, r0) == r1) goto L22;
         */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // dv.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r7, eu.b<? super p001kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof dv.a0.d.a
                if (r0 == 0) goto L13
                r0 = r8
                dv.a0$d$a r0 = (dv.a0.d.a) r0
                int r1 = r0.f12760x
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f12760x = r1
                goto L18
            L13:
                dv.a0$d$a r0 = new dv.a0$d$a
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.f12758v
                java.lang.Object r1 = fu.c.e()
                int r2 = r0.f12760x
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L40
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                zt.o.b(r8)
                goto L70
            L2c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L34:
                java.lang.Object r7 = r0.f12757u
                kotlin.jvm.internal.c0 r7 = (p001kotlin.jvm.internal.c0) r7
                java.lang.Object r2 = r0.f12756t
                dv.a0$d r2 = (dv.a0.d) r2
                zt.o.b(r8)
                goto L5a
            L40:
                zt.o.b(r8)
                kotlin.jvm.internal.c0<R> r8 = r6.f12754a
                pu.n<R, T, eu.b<? super R>, java.lang.Object> r2 = r6.b
                T r5 = r8.f21608a
                r0.f12756t = r6
                r0.f12757u = r8
                r0.f12760x = r4
                java.lang.Object r7 = r2.invoke(r5, r7, r0)
                if (r7 != r1) goto L56
                goto L6f
            L56:
                r2 = r8
                r8 = r7
                r7 = r2
                r2 = r6
            L5a:
                r7.f21608a = r8
                dv.i<R> r7 = r2.f12755c
                kotlin.jvm.internal.c0<R> r8 = r2.f12754a
                T r8 = r8.f21608a
                r2 = 0
                r0.f12756t = r2
                r0.f12757u = r2
                r0.f12760x = r3
                java.lang.Object r7 = r7.emit(r8, r0)
                if (r7 != r1) goto L70
            L6f:
                return r1
            L70:
                kotlin.Unit r7 = p001kotlin.Unit.f21539a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: dv.a0.d.emit(java.lang.Object, eu.b):java.lang.Object");
        }
    }

    @NotNull
    public static final <T> h<T> a(@NotNull h<? extends T> hVar) {
        return new a(hVar);
    }

    @NotNull
    public static final <T> h<T> b(@NotNull h<? extends T> hVar, @NotNull Function2<? super T, ? super eu.b<? super Unit>, ? extends Object> function2) {
        return new b(hVar, function2);
    }

    @NotNull
    public static final <T, R> h<R> c(@NotNull h<? extends T> hVar, R r10, @NotNull pu.n<? super R, ? super T, ? super eu.b<? super R>, ? extends Object> nVar) {
        return new c(r10, hVar, nVar);
    }
}
