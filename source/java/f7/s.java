package f7;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.p000lifecycle.InterfaceC0798r;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/lifecycle/l;", BuildConfig.FLAVOR, "a", "(Landroidx/lifecycle/l;Leu/b;)Ljava/lang/Object;", "Landroidx/lifecycle/r;", "observer", "b", "(Landroidx/lifecycle/l;Landroidx/lifecycle/r;)V", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class s {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "coil3.util.LifecyclesKt", f = "lifecycles.kt", l = {MotionEventCompat.AXIS_GENERIC_11}, m = "awaitStarted")
    public static final class a extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f15688t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f15689u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f15690v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f15691w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f15692x;

        public a(eu.b<? super a> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f15691w = obj;
            this.f15692x |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return s.a(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"f7/s$b", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onStart", "(Landroidx/lifecycle/s;)V", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements androidx.p000lifecycle.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ av.n<Unit> f15693a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(av.n<? super Unit> nVar) {
            this.f15693a = nVar;
        }

        @Override // androidx.p000lifecycle.f
        public void onStart(androidx.p000lifecycle.s owner) {
            av.n<Unit> nVar = this.f15693a;
            zt.n.Companion companion = zt.n.INSTANCE;
            nVar.resumeWith(zt.n.b(Unit.f21539a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, f7.s$b, java.lang.Object] */
    @Nullable
    public static final Object a(@NotNull androidx.p000lifecycle.l lVar, @NotNull eu.b<? super Unit> bVar) throws Throwable {
        a aVar;
        androidx.p000lifecycle.l lVar2;
        p001kotlin.jvm.internal.c0 c0Var;
        Throwable th2;
        InterfaceC0798r interfaceC0798r;
        InterfaceC0798r interfaceC0798r2;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i10 = aVar.f15692x;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                aVar.f15692x = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                aVar = new a(bVar);
            }
        } else {
            aVar = new a(bVar);
        }
        Object obj = aVar.f15691w;
        Object objE = fu.c.e();
        int i11 = aVar.f15692x;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = (p001kotlin.jvm.internal.c0) aVar.f15689u;
            lVar2 = (androidx.p000lifecycle.l) aVar.f15688t;
            try {
                zt.o.b(obj);
                interfaceC0798r2 = (InterfaceC0798r) c0Var.f21608a;
                if (interfaceC0798r2 != null) {
                    lVar2.d(interfaceC0798r2);
                }
                return Unit.f21539a;
            } catch (Throwable th3) {
                th2 = th3;
                interfaceC0798r = (InterfaceC0798r) c0Var.f21608a;
                if (interfaceC0798r != null) {
                    lVar2.d(interfaceC0798r);
                }
                throw th2;
            }
        }
        zt.o.b(obj);
        if (lVar.getState().b(androidx.lifecycle.l.b.STARTED)) {
            return Unit.f21539a;
        }
        p001kotlin.jvm.internal.c0 c0Var2 = new p001kotlin.jvm.internal.c0();
        try {
            aVar.f15688t = lVar;
            aVar.f15689u = c0Var2;
            aVar.f15690v = 0;
            aVar.f15692x = 1;
            av.p pVar = new av.p(fu.b.c(aVar), 1);
            pVar.G();
            ?? bVar2 = new b(pVar);
            c0Var2.f21608a = bVar2;
            Intrinsics.checkNotNull(bVar2);
            lVar.a((InterfaceC0798r) bVar2);
            Object objY = pVar.y();
            if (objY == fu.c.e()) {
                gu.h.c(aVar);
            }
            if (objY == objE) {
                return objE;
            }
            lVar2 = lVar;
            c0Var = c0Var2;
            interfaceC0798r2 = (InterfaceC0798r) c0Var.f21608a;
            if (interfaceC0798r2 != null) {
                lVar2.d(interfaceC0798r2);
            }
            return Unit.f21539a;
        } catch (Throwable th4) {
            lVar2 = lVar;
            c0Var = c0Var2;
            th2 = th4;
            interfaceC0798r = (InterfaceC0798r) c0Var.f21608a;
            if (interfaceC0798r != null) {
                lVar2.d(interfaceC0798r);
            }
            throw th2;
        }
    }

    public static final void b(@NotNull androidx.p000lifecycle.l lVar, @NotNull InterfaceC0798r interfaceC0798r) {
        lVar.d(interfaceC0798r);
        lVar.a(interfaceC0798r);
    }
}
