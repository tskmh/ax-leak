package dv;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import av.g2;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001aG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0005\u001a0\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013\u001aG\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\u0014\u0010\f\u001a[\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0015*\b\u0012\u0004\u0012\u00028\u00000\u000120\b\u0001\u0010\u0017\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000e\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"T", "Ldv/h;", BuildConfig.FLAVOR, "count", "b", "(Ldv/h;I)Ldv/h;", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "predicate", "c", "(Ldv/h;Lkotlin/jvm/functions/Function2;)Ldv/h;", "e", "Ldv/i;", "value", "ownershipMarker", BuildConfig.FLAVOR, "d", "(Ldv/i;Ljava/lang/Object;Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "f", "R", "Lkotlin/Function3;", "transform", "g", "(Ldv/h;Lpu/n;)Ldv/h;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class w {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"dv/w$a", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements dv.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ dv.h f12921a;
        public final /* synthetic */ int b;

        public a(dv.h hVar, int i10) {
            this.f12921a = hVar;
            this.b = i10;
        }

        @Override // dv.h
        public Object collect(dv.i<? super T> iVar, eu.b<? super Unit> bVar) {
            Object objCollect = this.f12921a.collect(new b(new p001kotlin.jvm.internal.a0(), this.b, iVar), bVar);
            return objCollect == fu.c.e() ? objCollect : Unit.f21539a;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements dv.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p001kotlin.jvm.internal.a0 f12922a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ dv.i<T> f12923c;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @gu.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1", f = "Limit.kt", l = {MotionEventCompat.AXIS_GAS}, m = "emit")
        public static final class a extends gu.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public /* synthetic */ Object f12924t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ b<T> f12925u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public int f12926v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b<? super T> bVar, eu.b<? super a> bVar2) {
                super(bVar2);
                this.f12925u = bVar;
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                this.f12924t = obj;
                this.f12926v |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                return this.f12925u.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(p001kotlin.jvm.internal.a0 a0Var, int i10, dv.i<? super T> iVar) {
            this.f12922a = a0Var;
            this.b = i10;
            this.f12923c = iVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // dv.i
        public final Object emit(T t8, eu.b<? super Unit> bVar) {
            a aVar;
            if (bVar instanceof a) {
                aVar = (a) bVar;
                int i10 = aVar.f12926v;
                if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                    aVar.f12926v = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                } else {
                    aVar = new a(this, bVar);
                }
            } else {
                aVar = new a(this, bVar);
            }
            Object obj = aVar.f12924t;
            Object objE = fu.c.e();
            int i11 = aVar.f12926v;
            if (i11 == 0) {
                zt.o.b(obj);
                p001kotlin.jvm.internal.a0 a0Var = this.f12922a;
                int i12 = a0Var.f21605a;
                if (i12 < this.b) {
                    a0Var.f21605a = i12 + 1;
                    return Unit.f21539a;
                }
                dv.i<T> iVar = this.f12923c;
                aVar.f12926v = 1;
                if (iVar.emit(t8, aVar) == objE) {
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"dv/w$c", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements dv.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ dv.h f12927a;
        public final /* synthetic */ Function2 b;

        public c(dv.h hVar, Function2 function2) {
            this.f12927a = hVar;
            this.b = function2;
        }

        @Override // dv.h
        public Object collect(dv.i<? super T> iVar, eu.b<? super Unit> bVar) {
            Object objCollect = this.f12927a.collect(new d(new p001kotlin.jvm.internal.y(), iVar, this.b), bVar);
            return objCollect == fu.c.e() ? objCollect : Unit.f21539a;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d<T> implements dv.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p001kotlin.jvm.internal.y f12928a;
        public final /* synthetic */ dv.i<T> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function2<T, eu.b<? super Boolean>, Object> f12929c;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @gu.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", l = {MotionEventCompat.AXIS_GENERIC_3, 35, MotionEventCompat.AXIS_GENERIC_6}, m = "emit")
        public static final class a extends gu.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public Object f12930t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public Object f12931u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public /* synthetic */ Object f12932v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public final /* synthetic */ d<T> f12933w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public int f12934x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(d<? super T> dVar, eu.b<? super a> bVar) {
                super(bVar);
                this.f12933w = dVar;
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                this.f12932v = obj;
                this.f12934x |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                return this.f12933w.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(p001kotlin.jvm.internal.y yVar, dv.i<? super T> iVar, Function2<? super T, ? super eu.b<? super Boolean>, ? extends Object> function2) {
            this.f12928a = yVar;
            this.b = iVar;
            this.f12929c = function2;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0074  */
        /* JADX WARN: Code duplicated, block: B:36:0x008b  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r8.emit(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
        
            if (r8.emit(r7, r0) == r1) goto L33;
         */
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r7, eu.b<? super p001kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof dv.w.d.a
                if (r0 == 0) goto L13
                r0 = r8
                dv.w$d$a r0 = (dv.w.d.a) r0
                int r1 = r0.f12934x
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f12934x = r1
                goto L18
            L13:
                dv.w$d$a r0 = new dv.w$d$a
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.f12932v
                java.lang.Object r1 = fu.c.e()
                int r2 = r0.f12934x
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L45
                if (r2 == r5) goto L41
                if (r2 == r4) goto L37
                if (r2 != r3) goto L2f
                zt.o.b(r8)
                goto L88
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                java.lang.Object r7 = r0.f12931u
                java.lang.Object r2 = r0.f12930t
                dv.w$d r2 = (dv.w.d) r2
                zt.o.b(r8)
                goto L6c
            L41:
                zt.o.b(r8)
                goto L59
            L45:
                zt.o.b(r8)
                kotlin.jvm.internal.y r8 = r6.f12928a
                boolean r8 = r8.f21624a
                if (r8 == 0) goto L5c
                dv.i<T> r8 = r6.b
                r0.f12934x = r5
                java.lang.Object r7 = r8.emit(r7, r0)
                if (r7 != r1) goto L59
                goto L87
            L59:
                kotlin.Unit r7 = p001kotlin.Unit.f21539a
                return r7
            L5c:
                kotlin.jvm.functions.Function2<T, eu.b<? super java.lang.Boolean>, java.lang.Object> r8 = r6.f12929c
                r0.f12930t = r6
                r0.f12931u = r7
                r0.f12934x = r4
                java.lang.Object r8 = r8.invoke(r7, r0)
                if (r8 != r1) goto L6b
                goto L87
            L6b:
                r2 = r6
            L6c:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L8b
                kotlin.jvm.internal.y r8 = r2.f12928a
                r8.f21624a = r5
                dv.i<T> r8 = r2.b
                r2 = 0
                r0.f12930t = r2
                r0.f12931u = r2
                r0.f12934x = r3
                java.lang.Object r7 = r8.emit(r7, r0)
                if (r7 != r1) goto L88
            L87:
                return r1
            L88:
                kotlin.Unit r7 = p001kotlin.Unit.f21539a
                return r7
            L8b:
                kotlin.Unit r7 = p001kotlin.Unit.f21539a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: dv.w.d.emit(java.lang.Object, eu.b):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @gu.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt", f = "Limit.kt", l = {71}, m = "emitAbort$FlowKt__LimitKt")
    public static final class e<T> extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f12935t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f12936u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f12937v;

        public e(eu.b<? super e> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12936u = obj;
            this.f12937v |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return w.d(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"dv/w$f", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f<T> implements dv.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ dv.h f12938a;
        public final /* synthetic */ int b;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @gu.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", f = "Limit.kt", l = {112}, m = "collect")
        public static final class a extends gu.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public /* synthetic */ Object f12939t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public int f12940u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public Object f12942w;

            public a(eu.b bVar) {
                super(bVar);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                this.f12939t = obj;
                this.f12940u |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                return f.this.collect(null, this);
            }
        }

        public f(dv.h hVar, int i10) {
            this.f12938a = hVar;
            this.b = i10;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // dv.h
        public Object collect(dv.i<? super T> iVar, eu.b<? super Unit> bVar) {
            a aVar;
            kotlin.a e10;
            Object obj;
            if (bVar instanceof a) {
                aVar = (a) bVar;
                int i10 = aVar.f12940u;
                if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                    aVar.f12940u = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                } else {
                    aVar = new a(bVar);
                }
            } else {
                aVar = new a(bVar);
            }
            Object obj2 = aVar.f12939t;
            Object objE = fu.c.e();
            int i11 = aVar.f12940u;
            if (i11 == 0) {
                zt.o.b(obj2);
                Object obj3 = new Object();
                p001kotlin.jvm.internal.a0 a0Var = new p001kotlin.jvm.internal.a0();
                try {
                    dv.h hVar = this.f12938a;
                    g gVar = new g(a0Var, this.b, iVar, obj3);
                    aVar.f12942w = obj3;
                    aVar.f12940u = 1;
                    if (hVar.collect(gVar, aVar) == objE) {
                        return objE;
                    }
                } catch (kotlin.a e11) {
                    e10 = e11;
                    obj = obj3;
                    kotlin.p.a(e10, obj);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = aVar.f12942w;
                try {
                    zt.o.b(obj2);
                } catch (kotlin.a e12) {
                    e10 = e12;
                    kotlin.p.a(e10, obj);
                }
            }
            return Unit.f21539a;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g<T> implements dv.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p001kotlin.jvm.internal.a0 f12943a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ dv.i<T> f12944c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Object f12945d;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @gu.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", f = "Limit.kt", l = {59, 61}, m = "emit")
        public static final class a extends gu.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public /* synthetic */ Object f12946t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ g<T> f12947u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public int f12948v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(g<? super T> gVar, eu.b<? super a> bVar) {
                super(bVar);
                this.f12947u = gVar;
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                this.f12946t = obj;
                this.f12948v |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                return this.f12947u.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(p001kotlin.jvm.internal.a0 a0Var, int i10, dv.i<? super T> iVar, Object obj) {
            this.f12943a = a0Var;
            this.b = i10;
            this.f12944c = iVar;
            this.f12945d = obj;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        
            if (r7.emit(r6, r0) == r1) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
        
            if (dv.w.d(r7, r6, r2, r0) == r1) goto L25;
         */
        @Override // dv.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r6, eu.b<? super p001kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof dv.w.g.a
                if (r0 == 0) goto L13
                r0 = r7
                dv.w$g$a r0 = (dv.w.g.a) r0
                int r1 = r0.f12948v
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f12948v = r1
                goto L18
            L13:
                dv.w$g$a r0 = new dv.w$g$a
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f12946t
                java.lang.Object r1 = fu.c.e()
                int r2 = r0.f12948v
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                zt.o.b(r7)
                goto L61
            L2c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L34:
                zt.o.b(r7)
                goto L51
            L38:
                zt.o.b(r7)
                kotlin.jvm.internal.a0 r7 = r5.f12943a
                int r2 = r7.f21605a
                int r2 = r2 + r4
                r7.f21605a = r2
                int r7 = r5.b
                if (r2 >= r7) goto L54
                dv.i<T> r7 = r5.f12944c
                r0.f12948v = r4
                java.lang.Object r6 = r7.emit(r6, r0)
                if (r6 != r1) goto L51
                goto L60
            L51:
                kotlin.Unit r6 = p001kotlin.Unit.f21539a
                return r6
            L54:
                dv.i<T> r7 = r5.f12944c
                java.lang.Object r2 = r5.f12945d
                r0.f12948v = r3
                java.lang.Object r6 = dv.w.a(r7, r6, r2, r0)
                if (r6 != r1) goto L61
            L60:
                return r1
            L61:
                kotlin.Unit r6 = p001kotlin.Unit.f21539a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: dv.w.g.emit(java.lang.Object, eu.b):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"dv/w$h", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h<T> implements dv.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ dv.h f12949a;
        public final /* synthetic */ Function2 b;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @gu.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", f = "Limit.kt", l = {120}, m = "collect")
        public static final class a extends gu.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public /* synthetic */ Object f12950t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public int f12951u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public Object f12953w;

            public a(eu.b bVar) {
                super(bVar);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                this.f12950t = obj;
                this.f12951u |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                return h.this.collect(null, this);
            }
        }

        public h(dv.h hVar, Function2 function2) {
            this.f12949a = hVar;
            this.b = function2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // dv.h
        public Object collect(dv.i<? super T> iVar, eu.b<? super Unit> bVar) {
            a aVar;
            i iVar2;
            if (bVar instanceof a) {
                aVar = (a) bVar;
                int i10 = aVar.f12951u;
                if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                    aVar.f12951u = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                } else {
                    aVar = new a(bVar);
                }
            } else {
                aVar = new a(bVar);
            }
            Object obj = aVar.f12950t;
            Object objE = fu.c.e();
            int i11 = aVar.f12951u;
            if (i11 == 0) {
                zt.o.b(obj);
                dv.h hVar = this.f12949a;
                i iVar3 = new i(this.b, iVar);
                try {
                    aVar.f12953w = iVar3;
                    aVar.f12951u = 1;
                    if (hVar.collect(iVar3, aVar) == objE) {
                        return objE;
                    }
                } catch (kotlin.a e10) {
                    e = e10;
                    iVar2 = iVar3;
                    kotlin.p.a(e, iVar2);
                    g2.i(aVar.getContext());
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iVar2 = (i) aVar.f12953w;
                try {
                    zt.o.b(obj);
                } catch (kotlin.a e11) {
                    e = e11;
                    kotlin.p.a(e, iVar2);
                    g2.i(aVar.getContext());
                }
            }
            return Unit.f21539a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"dv/w$i", "Ldv/i;", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i<T> implements dv.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function2 f12954a;
        public final /* synthetic */ dv.i b;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @gu.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1", f = "Limit.kt", l = {132, 133}, m = "emit")
        public static final class a extends gu.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public Object f12955t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public /* synthetic */ Object f12956u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public int f12957v;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public Object f12959x;

            public a(eu.b bVar) {
                super(bVar);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                this.f12956u = obj;
                this.f12957v |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                return i.this.emit(null, this);
            }
        }

        public i(Function2 function2, dv.i iVar) {
            this.f12954a = function2;
            this.b = iVar;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0081  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
        
            if (r2.emit(r9, r0) == r1) goto L24;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // dv.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object emit(T r8, eu.b<? super p001kotlin.Unit> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof dv.w.i.a
                if (r0 == 0) goto L13
                r0 = r9
                dv.w$i$a r0 = (dv.w.i.a) r0
                int r1 = r0.f12957v
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f12957v = r1
                goto L18
            L13:
                dv.w$i$a r0 = new dv.w$i$a
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.f12956u
                java.lang.Object r1 = fu.c.e()
                int r2 = r0.f12957v
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r8 = r0.f12955t
                dv.w$i r8 = (dv.w.i) r8
                zt.o.b(r9)
                goto L7c
            L30:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L38:
                java.lang.Object r8 = r0.f12959x
                java.lang.Object r2 = r0.f12955t
                dv.w$i r2 = (dv.w.i) r2
                zt.o.b(r9)
                r6 = r9
                r9 = r8
                r8 = r2
                r2 = r6
                goto L63
            L46:
                zt.o.b(r9)
                kotlin.jvm.functions.Function2 r9 = r7.f12954a
                r0.f12955t = r7
                r0.f12959x = r8
                r0.f12957v = r4
                r2 = 6
                p001kotlin.jvm.internal.l.c(r2)
                java.lang.Object r9 = r9.invoke(r8, r0)
                r2 = 7
                p001kotlin.jvm.internal.l.c(r2)
                if (r9 != r1) goto L60
                goto L7a
            L60:
                r2 = r9
                r9 = r8
                r8 = r7
            L63:
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L7b
                dv.i r2 = r8.b
                r0.f12955t = r8
                r5 = 0
                r0.f12959x = r5
                r0.f12957v = r3
                java.lang.Object r9 = r2.emit(r9, r0)
                if (r9 != r1) goto L7c
            L7a:
                return r1
            L7b:
                r4 = 0
            L7c:
                if (r4 == 0) goto L81
                kotlin.Unit r8 = p001kotlin.Unit.f21539a
                return r8
            L81:
                ev.a r9 = new ev.a
                r9.<init>(r8)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: dv.w.i.emit(java.lang.Object, eu.b):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Ldv/i;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, k = 3, mv = {2, 1, 0})
    @gu.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1", f = "Limit.kt", l = {152}, m = "invokeSuspend")
    public static final class j<R> extends gu.m implements Function2<dv.i<? super R>, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f12960t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f12961u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ dv.h<T> f12962v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ pu.n<dv.i<? super R>, T, eu.b<? super Boolean>, Object> f12963w;

        /* JADX INFO: Add missing generic type declarations: [T] */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"dv/w$j$a", "Ldv/i;", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements dv.i<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ pu.n f12964a;
            public final /* synthetic */ dv.i b;

            /* JADX INFO: renamed from: dv.w$j$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @gu.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1", f = "Limit.kt", l = {132}, m = "emit")
            public static final class C0250a extends gu.d {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                public Object f12965t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                public /* synthetic */ Object f12966u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                public int f12967v;

                public C0250a(eu.b bVar) {
                    super(bVar);
                }

                @Override // gu.a
                public final Object invokeSuspend(Object obj) {
                    this.f12966u = obj;
                    this.f12967v |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                    return a.this.emit(null, this);
                }
            }

            public a(pu.n nVar, dv.i iVar) {
                this.f12964a = nVar;
                this.b = iVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // dv.i
            public Object emit(T t8, eu.b<? super Unit> bVar) {
                C0250a c0250a;
                a<T> aVar;
                if (bVar instanceof C0250a) {
                    c0250a = (C0250a) bVar;
                    int i10 = c0250a.f12967v;
                    if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                        c0250a.f12967v = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                    } else {
                        c0250a = new C0250a(bVar);
                    }
                } else {
                    c0250a = new C0250a(bVar);
                }
                Object objInvoke = c0250a.f12966u;
                Object objE = fu.c.e();
                int i11 = c0250a.f12967v;
                if (i11 == 0) {
                    zt.o.b(objInvoke);
                    pu.n nVar = this.f12964a;
                    dv.i iVar = this.b;
                    c0250a.f12965t = this;
                    c0250a.f12967v = 1;
                    p001kotlin.jvm.internal.l.c(6);
                    objInvoke = nVar.invoke(iVar, t8, c0250a);
                    p001kotlin.jvm.internal.l.c(7);
                    if (objInvoke == objE) {
                        return objE;
                    }
                    aVar = this;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (a) c0250a.f12965t;
                    zt.o.b(objInvoke);
                }
                if (((Boolean) objInvoke).booleanValue()) {
                    return Unit.f21539a;
                }
                throw new kotlin.a(aVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(dv.h<? extends T> hVar, pu.n<? super dv.i<? super R>, ? super T, ? super eu.b<? super Boolean>, ? extends Object> nVar, eu.b<? super j> bVar) {
            super(2, bVar);
            this.f12962v = hVar;
            this.f12963w = nVar;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            j jVar = new j(this.f12962v, this.f12963w, bVar);
            jVar.f12961u = obj;
            return jVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type eu.b to dv.w$j<R> for r5v1 'this'  eu.b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // gu.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = fu.c.e()
                int r1 = r5.f12960t
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r0 = r5.f12961u
                dv.w$j$a r0 = (dv.w.j.a) r0
                zt.o.b(r6)     // Catch: kotlin.a -> L13
                goto L44
            L13:
                r6 = move-exception
                goto L3a
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1d:
                zt.o.b(r6)
                java.lang.Object r6 = r5.f12961u
                dv.i r6 = (dv.i) r6
                dv.h<T> r1 = r5.f12962v
                pu.n<dv.i<? super R>, T, eu.b<? super java.lang.Boolean>, java.lang.Object> r3 = r5.f12963w
                dv.w$j$a r4 = new dv.w$j$a
                r4.<init>(r3, r6)
                r5.f12961u = r4     // Catch: kotlin.a -> L38
                r5.f12960t = r2     // Catch: kotlin.a -> L38
                java.lang.Object r6 = r1.collect(r4, r5)     // Catch: kotlin.a -> L38
                if (r6 != r0) goto L44
                return r0
            L38:
                r6 = move-exception
                r0 = r4
            L3a:
                kotlin.p.a(r6, r0)
                kotlin.coroutines.CoroutineContext r6 = r5.getContext()
                av.g2.i(r6)
            L44:
                kotlin.Unit r6 = p001kotlin.Unit.f21539a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: dv.w.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p001kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(dv.i<? super R> iVar, eu.b<? super Unit> bVar) {
            return ((j) create(iVar, bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @NotNull
    public static final <T> dv.h<T> b(@NotNull dv.h<? extends T> hVar, int i10) {
        if (i10 >= 0) {
            return new a(hVar, i10);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i10).toString());
    }

    @NotNull
    public static final <T> dv.h<T> c(@NotNull dv.h<? extends T> hVar, @NotNull Function2<? super T, ? super eu.b<? super Boolean>, ? extends Object> function2) {
        return new c(hVar, function2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object d(dv.i<? super T> iVar, T t8, Object obj, eu.b<? super Unit> bVar) {
        e eVar;
        if (bVar instanceof e) {
            eVar = (e) bVar;
            int i10 = eVar.f12937v;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                eVar.f12937v = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                eVar = new e(bVar);
            }
        } else {
            eVar = new e(bVar);
        }
        Object obj2 = eVar.f12936u;
        Object objE = fu.c.e();
        int i11 = eVar.f12937v;
        if (i11 == 0) {
            zt.o.b(obj2);
            eVar.f12935t = obj;
            eVar.f12937v = 1;
            if (iVar.emit(t8, eVar) == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = eVar.f12935t;
            zt.o.b(obj2);
        }
        throw new kotlin.a(obj);
    }

    @NotNull
    public static final <T> dv.h<T> e(@NotNull dv.h<? extends T> hVar, int i10) {
        if (i10 > 0) {
            return new f(hVar, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " should be positive").toString());
    }

    @NotNull
    public static final <T> dv.h<T> f(@NotNull dv.h<? extends T> hVar, @NotNull Function2<? super T, ? super eu.b<? super Boolean>, ? extends Object> function2) {
        return new h(hVar, function2);
    }

    @NotNull
    public static final <T, R> dv.h<R> g(@NotNull dv.h<? extends T> hVar, @NotNull pu.n<? super dv.i<? super R>, ? super T, ? super eu.b<? super Boolean>, ? extends Object> nVar) {
        return dv.j.w(new j(hVar, nVar, null));
    }
}
