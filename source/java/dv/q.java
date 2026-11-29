package dv;

import androidx.core.view.inputmethod.EditorInfoCompat;
import av.e3;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.withpersona.sdk2.inquiry.network.core.HttpStatusCode;
import org.jetbrains.annotations.NotNull;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.functions.Function1;
import p001kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a9\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\u0005\u001a-\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0005¨\u0006\u000e"}, d2 = {"T", "Ldv/h;", BuildConfig.FLAVOR, "timeoutMillis", "b", "(Ldv/h;J)Ldv/h;", "Lkotlin/Function1;", "timeoutMillisSelector", "d", "(Ldv/h;Lkotlin/jvm/functions/Function1;)Ldv/h;", "Lkotlin/time/a;", "timeout", "e", "f", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lav/p0;", "Ldv/i;", "downstream", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;Ldv/i;)V"}, k = 3, mv = {2, 1, 0})
    @gu.f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", l = {215, 415}, m = "invokeSuspend")
    public static final class a<T> extends gu.m implements pu.n<av.p0, i<? super T>, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f12837t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f12838u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f12839v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f12840w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public /* synthetic */ Object f12841x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ Function1<T, Long> f12842y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final /* synthetic */ h<T> f12843z;

        /* JADX INFO: renamed from: dv.q$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR}, k = 3, mv = {2, 1, 0}, xi = 48)
        @gu.f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", f = "Delay.kt", l = {226}, m = "invokeSuspend")
        public static final class C0245a extends gu.m implements Function1<eu.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f12844t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ i<T> f12845u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ p001kotlin.jvm.internal.c0<Object> f12846v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0245a(i<? super T> iVar, p001kotlin.jvm.internal.c0<Object> c0Var, eu.b<? super C0245a> bVar) {
                super(1, bVar);
                this.f12845u = iVar;
                this.f12846v = c0Var;
            }

            @Override // gu.a
            public final eu.b<Unit> create(eu.b<?> bVar) {
                return new C0245a(this.f12845u, this.f12846v, bVar);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                Object objE = fu.c.e();
                int i10 = this.f12844t;
                if (i10 == 0) {
                    zt.o.b(obj);
                    i<T> iVar = this.f12845u;
                    gv.e0 e0Var = kotlin.t.f14784a;
                    T t8 = this.f12846v.f21608a;
                    if (t8 == e0Var) {
                        t8 = null;
                    }
                    this.f12844t = 1;
                    if (iVar.emit(t8, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zt.o.b(obj);
                }
                this.f12846v.f21608a = null;
                return Unit.f21539a;
            }

            @Override // p001kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(eu.b<? super Unit> bVar) {
                return ((C0245a) create(bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcv/k;", BuildConfig.FLAVOR, "value", BuildConfig.FLAVOR, "<anonymous>", "(Lcv/k;)V"}, k = 3, mv = {2, 1, 0})
        @gu.f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", l = {236}, m = "invokeSuspend")
        public static final class b extends gu.m implements Function2<cv.k<? extends Object>, eu.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public Object f12847t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public int f12848u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public /* synthetic */ Object f12849v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public final /* synthetic */ p001kotlin.jvm.internal.c0<Object> f12850w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public final /* synthetic */ i<T> f12851x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(p001kotlin.jvm.internal.c0<Object> c0Var, i<? super T> iVar, eu.b<? super b> bVar) {
                super(2, bVar);
                this.f12850w = c0Var;
                this.f12851x = iVar;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                b bVar2 = new b(this.f12850w, this.f12851x, bVar);
                bVar2.f12849v = obj;
                return bVar2;
            }

            @Override // p001kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(cv.k<? extends Object> kVar, eu.b<? super Unit> bVar) {
                return m(kVar.getHolder(), bVar);
            }

            /* JADX WARN: Type inference failed for: r7v6, types: [T, gv.e0] */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type eu.b to dv.q$a$b for r6v1 'this'  eu.b
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // gu.a
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = fu.c.e()
                    int r1 = r6.f12848u
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r0 = r6.f12847t
                    kotlin.jvm.internal.c0 r0 = (p001kotlin.jvm.internal.c0) r0
                    zt.o.b(r7)
                    goto L4f
                L13:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L1b:
                    zt.o.b(r7)
                    java.lang.Object r7 = r6.f12849v
                    cv.k r7 = (cv.k) r7
                    java.lang.Object r7 = r7.getHolder()
                    kotlin.jvm.internal.c0<java.lang.Object> r1 = r6.f12850w
                    boolean r3 = r7 instanceof cv.k.c
                    if (r3 != 0) goto L2e
                    r1.f21608a = r7
                L2e:
                    dv.i<T> r4 = r6.f12851x
                    if (r3 == 0) goto L56
                    java.lang.Throwable r3 = cv.k.e(r7)
                    if (r3 != 0) goto L55
                    T r3 = r1.f21608a
                    if (r3 == 0) goto L50
                    gv.e0 r5 = kotlin.t.f14784a
                    if (r3 != r5) goto L41
                    r3 = 0
                L41:
                    r6.f12849v = r7
                    r6.f12847t = r1
                    r6.f12848u = r2
                    java.lang.Object r7 = r4.emit(r3, r6)
                    if (r7 != r0) goto L4e
                    return r0
                L4e:
                    r0 = r1
                L4f:
                    r1 = r0
                L50:
                    gv.e0 r7 = kotlin.t.f14785c
                    r1.f21608a = r7
                    goto L56
                L55:
                    throw r3
                L56:
                    kotlin.Unit r7 = p001kotlin.Unit.f21539a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: dv.q.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object m(Object obj, eu.b<? super Unit> bVar) {
                return ((b) create(cv.k.b(obj), bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcv/v;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "<anonymous>", "(Lcv/v;)V"}, k = 3, mv = {2, 1, 0})
        @gu.f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", f = "Delay.kt", l = {MlKitException.CODE_SCANNER_TASK_IN_PROGRESS}, m = "invokeSuspend")
        public static final class c extends gu.m implements Function2<cv.v<? super Object>, eu.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f12852t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public /* synthetic */ Object f12853u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ h<T> f12854v;

            /* JADX INFO: renamed from: dv.q$a$c$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0246a<T> implements i {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ cv.v<Object> f12855a;

                /* JADX INFO: renamed from: dv.q$a$c$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @gu.f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", f = "Delay.kt", l = {MlKitException.CODE_SCANNER_TASK_IN_PROGRESS}, m = "emit")
                public static final class C0247a extends gu.d {

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    public /* synthetic */ Object f12856t;

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    public final /* synthetic */ C0246a<T> f12857u;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    public int f12858v;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0247a(C0246a<? super T> c0246a, eu.b<? super C0247a> bVar) {
                        super(bVar);
                        this.f12857u = c0246a;
                    }

                    @Override // gu.a
                    public final Object invokeSuspend(Object obj) {
                        this.f12856t = obj;
                        this.f12858v |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                        return this.f12857u.emit(null, this);
                    }
                }

                public C0246a(cv.v<Object> vVar) {
                    this.f12855a = vVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // dv.i
                public final Object emit(T t8, eu.b<? super Unit> bVar) {
                    C0247a c0247a;
                    if (bVar instanceof C0247a) {
                        c0247a = (C0247a) bVar;
                        int i10 = c0247a.f12858v;
                        if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                            c0247a.f12858v = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                        } else {
                            c0247a = new C0247a(this, bVar);
                        }
                    } else {
                        c0247a = new C0247a(this, bVar);
                    }
                    Object obj = c0247a.f12856t;
                    Object objE = fu.c.e();
                    int i11 = c0247a.f12858v;
                    if (i11 == 0) {
                        zt.o.b(obj);
                        cv.v<Object> vVar = this.f12855a;
                        if (t8 == null) {
                            t8 = (T) kotlin.t.f14784a;
                        }
                        c0247a.f12858v = 1;
                        if (vVar.m(t8, c0247a) == objE) {
                            return objE;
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(h<? extends T> hVar, eu.b<? super c> bVar) {
                super(2, bVar);
                this.f12854v = hVar;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                c cVar = new c(this.f12854v, bVar);
                cVar.f12853u = obj;
                return cVar;
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                Object objE = fu.c.e();
                int i10 = this.f12852t;
                if (i10 == 0) {
                    zt.o.b(obj);
                    cv.v vVar = (cv.v) this.f12853u;
                    h<T> hVar = this.f12854v;
                    C0246a c0246a = new C0246a(vVar);
                    this.f12852t = 1;
                    if (hVar.collect(c0246a, this) == objE) {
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
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(cv.v<Object> vVar, eu.b<? super Unit> bVar) {
                return ((c) create(vVar, bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super T, Long> function1, h<? extends T> hVar, eu.b<? super a> bVar) {
            super(3, bVar);
            this.f12842y = function1;
            this.f12843z = hVar;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0066  */
        /* JADX WARN: Code duplicated, block: B:16:0x006f  */
        /* JADX WARN: Code duplicated, block: B:18:0x0075  */
        /* JADX WARN: Code duplicated, block: B:21:0x0088  */
        /* JADX WARN: Code duplicated, block: B:23:0x008c  */
        /* JADX WARN: Code duplicated, block: B:25:0x0090  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a4 A[PHI: r1 r5 r6 r7
          0x00a4: PHI (r1v3 kotlin.jvm.internal.b0) = (r1v5 kotlin.jvm.internal.b0), (r1v7 kotlin.jvm.internal.b0), (r1v7 kotlin.jvm.internal.b0) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
          0x00a4: PHI (r5v3 kotlin.jvm.internal.c0) = (r5v5 kotlin.jvm.internal.c0), (r5v6 kotlin.jvm.internal.c0), (r5v6 kotlin.jvm.internal.c0) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
          0x00a4: PHI (r6v2 cv.x) = (r6v4 cv.x), (r6v5 cv.x), (r6v5 cv.x) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
          0x00a4: PHI (r7v2 dv.i) = (r7v4 dv.i), (r7v5 dv.i), (r7v5 dv.i) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:35:0x00be  */
        /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
        
            if (r7.emit(r15, r14) == r0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00e2, code lost:
        
            if (r7.o(r14) == r0) goto L38;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00e2 -> B:7:0x001e). Please report as a decompilation issue!!! */
        @Override // gu.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: dv.q.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // pu.n
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(av.p0 p0Var, i<? super T> iVar, eu.b<? super Unit> bVar) {
            a aVar = new a(this.f12842y, this.f12843z, bVar);
            aVar.f12840w = p0Var;
            aVar.f12841x = iVar;
            return aVar.invokeSuspend(Unit.f21539a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lav/p0;", "Ldv/i;", "downStream", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;Ldv/i;)V"}, k = 3, mv = {2, 1, 0})
    @gu.f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1", f = "Delay.kt", l = {HttpStatusCode.PAYLOAD_TOO_LARGE_413}, m = "invokeSuspend")
    public static final class b<T> extends gu.m implements pu.n<av.p0, i<? super T>, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public long f12859t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f12860u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f12861v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f12862w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ long f12863x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ h<T> f12864y;

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lcv/k;", "value", BuildConfig.FLAVOR, "<anonymous>", "(Lcv/k;)Z"}, k = 3, mv = {2, 1, 0})
        @gu.f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1", f = "Delay.kt", l = {395}, m = "invokeSuspend")
        public static final class a extends gu.m implements Function2<cv.k<? extends T>, eu.b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f12865t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public /* synthetic */ Object f12866u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ i<T> f12867v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(i<? super T> iVar, eu.b<? super a> bVar) {
                super(2, bVar);
                this.f12867v = iVar;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                a aVar = new a(this.f12867v, bVar);
                aVar.f12866u = obj;
                return aVar;
            }

            @Override // p001kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, eu.b<? super Boolean> bVar) {
                return m(((cv.k) obj).getHolder(), bVar);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type eu.b to dv.q$b$a for r4v1 'this'  eu.b
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // gu.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = fu.c.e()
                    int r1 = r4.f12865t
                    r2 = 1
                    if (r1 == 0) goto L19
                    if (r1 != r2) goto L11
                    java.lang.Object r0 = r4.f12866u
                    zt.o.b(r5)
                    goto L36
                L11:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L19:
                    zt.o.b(r5)
                    java.lang.Object r5 = r4.f12866u
                    cv.k r5 = (cv.k) r5
                    java.lang.Object r5 = r5.getHolder()
                    dv.i<T> r1 = r4.f12867v
                    boolean r3 = r5 instanceof cv.k.c
                    if (r3 != 0) goto L37
                    r4.f12866u = r5
                    r4.f12865t = r2
                    java.lang.Object r1 = r1.emit(r5, r4)
                    if (r1 != r0) goto L35
                    return r0
                L35:
                    r0 = r5
                L36:
                    r5 = r0
                L37:
                    boolean r0 = r5 instanceof cv.k.Closed
                    if (r0 == 0) goto L49
                    java.lang.Throwable r5 = cv.k.e(r5)
                    if (r5 != 0) goto L48
                    r5 = 0
                    java.lang.Boolean r5 = gu.b.a(r5)
                    return r5
                L48:
                    throw r5
                L49:
                    java.lang.Boolean r5 = gu.b.a(r2)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: dv.q.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object m(Object obj, eu.b<? super Boolean> bVar) {
                return ((a) create(cv.k.b(obj), bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        /* JADX INFO: renamed from: dv.q$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0001\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR}, k = 3, mv = {2, 1, 0}, xi = 48)
        @gu.f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2", f = "Delay.kt", l = {}, m = "invokeSuspend")
        public static final class C0248b extends gu.m implements Function1<eu.b<?>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f12868t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ long f12869u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0248b(long j10, eu.b<? super C0248b> bVar) {
                super(1, bVar);
                this.f12869u = j10;
            }

            @Override // gu.a
            public final eu.b<Unit> create(eu.b<?> bVar) {
                return new C0248b(this.f12869u, bVar);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                fu.c.e();
                if (this.f12868t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
                throw new e3("Timed out waiting for " + ((Object) p001kotlin.time.a.R(this.f12869u)));
            }

            @Override // p001kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(eu.b<?> bVar) {
                return ((C0248b) create(bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(long j10, h<? extends T> hVar, eu.b<? super b> bVar) {
            super(3, bVar);
            this.f12863x = j10;
            this.f12864y = hVar;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0076 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x007f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0074 -> B:14:0x0077). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = fu.c.e()
                int r1 = r9.f12860u
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L22
                if (r1 != r2) goto L1a
                long r4 = r9.f12859t
                java.lang.Object r1 = r9.f12862w
                cv.x r1 = (cv.x) r1
                java.lang.Object r6 = r9.f12861v
                dv.i r6 = (dv.i) r6
                zt.o.b(r10)
                goto L77
            L1a:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L22:
                zt.o.b(r10)
                java.lang.Object r10 = r9.f12861v
                av.p0 r10 = (av.p0) r10
                java.lang.Object r1 = r9.f12862w
                dv.i r1 = (dv.i) r1
                long r4 = r9.f12863x
                kotlin.time.a$a r6 = p001kotlin.time.a.INSTANCE
                long r6 = r6.b()
                int r4 = p001kotlin.time.a.k(r4, r6)
                if (r4 <= 0) goto L82
                dv.h<T> r4 = r9.f12864y
                r5 = 0
                r6 = 2
                dv.h r4 = dv.j.c(r4, r5, r3, r6, r3)
                cv.x r10 = dv.j.G(r4, r10)
                long r4 = r9.f12863x
                r6 = r1
                r1 = r10
            L4b:
                jv.k r10 = new jv.k
                kotlin.coroutines.CoroutineContext r7 = r9.getContext()
                r10.<init>(r7)
                jv.h r7 = r1.B()
                dv.q$b$a r8 = new dv.q$b$a
                r8.<init>(r6, r3)
                r10.b(r7, r8)
                dv.q$b$b r7 = new dv.q$b$b
                r7.<init>(r4, r3)
                jv.c.b(r10, r4, r7)
                r9.f12861v = r6
                r9.f12862w = r1
                r9.f12859t = r4
                r9.f12860u = r2
                java.lang.Object r10 = r10.o(r9)
                if (r10 != r0) goto L77
                return r0
            L77:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 != 0) goto L4b
                kotlin.Unit r10 = p001kotlin.Unit.f21539a
                return r10
            L82:
                av.e3 r10 = new av.e3
                java.lang.String r0 = "Timed out immediately"
                r10.<init>(r0)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: dv.q.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // pu.n
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(av.p0 p0Var, i<? super T> iVar, eu.b<? super Unit> bVar) {
            b bVar2 = new b(this.f12863x, this.f12864y, bVar);
            bVar2.f12861v = p0Var;
            bVar2.f12862w = iVar;
            return bVar2.invokeSuspend(Unit.f21539a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> h<T> b(@NotNull h<? extends T> hVar, final long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? hVar : d(hVar, new Function1() { // from class: dv.p
                @Override // p001kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Long.valueOf(q.c(j10, obj));
                }
            });
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative");
    }

    public static final long c(long j10, Object obj) {
        return j10;
    }

    public static final <T> h<T> d(h<? extends T> hVar, Function1<? super T, Long> function1) {
        return kotlin.o.b(new a(function1, hVar, null));
    }

    @NotNull
    public static final <T> h<T> e(@NotNull h<? extends T> hVar, long j10) {
        return f(hVar, j10);
    }

    public static final <T> h<T> f(h<? extends T> hVar, long j10) {
        return kotlin.o.b(new b(j10, hVar, null));
    }
}
