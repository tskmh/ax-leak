package li;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.p000lifecycle.h0;
import androidx.p000lifecycle.j0;
import androidx.p000lifecycle.s;
import av.d2;
import av.g1;
import av.l0;
import av.p0;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import com.roblox.client.RobloxApplication;
import f4.v;
import gm.Achievement;
import gm.t;
import gm.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import ok.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.collections.CollectionsKt;
import p001kotlin.collections.q;
import p001kotlin.jvm.functions.Function0;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.Intrinsics;
import zt.n;
import zt.o;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0087@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\"2\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\tH\u0082@¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\tH\u0082@¢\u0006\u0004\b)\u0010&J\u0012\u0010*\u001a\u0004\u0018\u00010\tH\u0082@¢\u0006\u0004\b*\u0010&R!\u00101\u001a\u00020+8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010\u0003\u001a\u0004\b.\u0010/R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, d2 = {"Lli/i;", "Landroidx/lifecycle/f;", "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "l", "(Landroid/content/Context;)Z", BuildConfig.FLAVOR, "q", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "btid", "n", "(Landroid/content/Context;J)V", "m", "Lf4/v;", "activity", "o", "(Lf4/v;)V", "p", "Landroidx/lifecycle/s;", "owner", "onCreate", "(Landroidx/lifecycle/s;)V", "onStop", "Lgm/w;", "replicator", BuildConfig.FLAVOR, "r", "(Lgm/w;Leu/b;)Ljava/lang/Object;", "Lea/g;", "signInClient", "Lzt/n;", "k", "(Lea/g;Leu/b;)Ljava/lang/Object;", "t", "(Leu/b;)Ljava/lang/Object;", "s", "()Z", "i", "v", "Lli/m;", "b", "Lzt/h;", "j", "()Lli/m;", "getStreakTracker$annotations", "streakTracker", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasUnlockedAllStreaks", "d", "Z", "observerAttached", "Lav/d2;", "e", "Lav/d2;", "achievementsInitJob", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i implements androidx.p000lifecycle.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f22201a = new i();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final zt.h streakTracker = zt.i.a(new Function0() { // from class: li.h
        @Override // p001kotlin.jvm.functions.Function0
        public final Object invoke() {
            return i.u();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static AtomicBoolean hasUnlockedAllStreaks = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static volatile boolean observerAttached;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public static d2 achievementsInitJob;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration$checkUnlockedAllStreaks$2", f = "PlayGamesIntegration.kt", l = {258}, m = "invokeSuspend", v = 1)
    public static final class a extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f22205t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f22206u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f22207v;

        public a(eu.b<? super a> bVar) {
            super(2, bVar);
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new a(bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f22207v;
            if (i10 == 0) {
                o.b(obj);
                if (i.hasUnlockedAllStreaks.get()) {
                    Log.i("rbx.achievements.playgames", "Already unlocked all streak achievements, skipping check");
                    return Unit.f21539a;
                }
                gm.b bVarA = com.roblox.universalapp.achievement.b.f9829a.a();
                if (bVarA != null) {
                    this.f22205t = gu.l.a(bVarA);
                    this.f22206u = 0;
                    this.f22207v = 1;
                    obj = bVarA.c(this);
                    if (obj == objE) {
                        return objE;
                    }
                }
                return Unit.f21539a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(q.u(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((Achievement) it.next()).getCodeName());
            }
            Set setQ0 = CollectionsKt.Q0(arrayList);
            List<Achievement> listA = li.b.a();
            ArrayList arrayList2 = new ArrayList(q.u(listA, 10));
            Iterator<T> it2 = listA.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Achievement) it2.next()).getRobloxId());
            }
            List listU0 = CollectionsKt.u0(arrayList2, setQ0);
            Log.i("rbx.achievements.playgames", "Locked streak achievements: " + listU0);
            i.hasUnlockedAllStreaks.set(listU0.isEmpty());
            return Unit.f21539a;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration", f = "PlayGamesIntegration.kt", l = {231}, m = "isPgsAuthenticated-gIAlu-s", v = 1)
    public static final class b extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f22208t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f22209u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f22211w;

        public b(eu.b<? super b> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22209u = obj;
            this.f22211w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            Object objK = i.this.k(null, this);
            return objK == fu.c.e() ? objK : n.a(objK);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lav/p0;", "Lzt/n;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Lzt/n;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration$isPgsAuthenticated$2", f = "PlayGamesIntegration.kt", l = {233}, m = "invokeSuspend", v = 1)
    public static final class c extends gu.m implements Function2<p0, eu.b<? super n<? extends Boolean>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f22212t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f22213u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f22214v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f22215w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ ea.g f22216x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ea.g gVar, eu.b<? super c> bVar) {
            super(2, bVar);
            this.f22216x = gVar;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            c cVar = new c(this.f22216x, bVar);
            cVar.f22215w = obj;
            return cVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(p0 p0Var, eu.b<? super n<Boolean>> bVar) {
            return ((c) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            p0 p0Var = (p0) this.f22215w;
            Object objE = fu.c.e();
            int i10 = this.f22214v;
            try {
                if (i10 == 0) {
                    o.b(obj);
                    ea.g gVar = this.f22216x;
                    n.Companion companion = n.INSTANCE;
                    Task<ea.c> taskA = gVar.a();
                    Intrinsics.checkNotNullExpressionValue(taskA, "isAuthenticated(...)");
                    this.f22215w = gu.l.a(p0Var);
                    this.f22212t = gu.l.a(p0Var);
                    this.f22213u = 0;
                    this.f22214v = 1;
                    obj = lv.b.a(taskA, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o.b(obj);
                }
                objB = n.b(gu.b.a(((ea.c) obj).a()));
            } catch (Throwable th2) {
                n.Companion companion2 = n.INSTANCE;
                objB = n.b(o.a(th2));
            }
            n nVarA = n.a(objB);
            Object value = nVarA.getValue();
            if (n.g(value)) {
                value = null;
            }
            Boolean bool = (Boolean) value;
            Log.i("rbx.achievements.playgames", "PGS isAuthenticated: " + (bool != null ? bool.booleanValue() : false));
            return nVarA;
        }

        @Override // p001kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(p0 p0Var, eu.b<? super n<? extends Boolean>> bVar) {
            return invoke2(p0Var, (eu.b<? super n<Boolean>>) bVar);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onAppCreate$1", f = "PlayGamesIntegration.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class d extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f22217t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ Context f22218u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, eu.b<? super d> bVar) {
            super(2, bVar);
            this.f22218u = context;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new d(this.f22218u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((d) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f22217t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            Context context = this.f22218u;
            Intrinsics.checkNotNull(context);
            com.roblox.universalapp.achievement.b.b(context);
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onCreate$1", f = "PlayGamesIntegration.kt", l = {163}, m = "invokeSuspend", v = 1)
    public static final class e extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f22219t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ j.b f22220u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ gm.b f22221v;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
        @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onCreate$1$1", f = "PlayGamesIntegration.kt", l = {164, 197}, m = "invokeSuspend", v = 1)
        public static final class a extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {
            public final /* synthetic */ j.b A;
            public final /* synthetic */ gm.b B;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public Object f22222t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public Object f22223u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public Object f22224v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public boolean f22225w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public int f22226x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public int f22227y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            public /* synthetic */ Object f22228z;

            /* JADX INFO: renamed from: li.i$e$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
            @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onCreate$1$1$1$1", f = "PlayGamesIntegration.kt", l = {182, 193}, m = "invokeSuspend", v = 1)
            public static final class C0431a extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                public Object f22229t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                public Object f22230u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                public int f22231v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                public int f22232w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public /* synthetic */ Object f22233x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                public final /* synthetic */ w f22234y;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0431a(w wVar, eu.b<? super C0431a> bVar) {
                    super(2, bVar);
                    this.f22234y = wVar;
                }

                @Override // gu.a
                public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                    C0431a c0431a = new C0431a(this.f22234y, bVar);
                    c0431a.f22233x = obj;
                    return c0431a;
                }

                @Override // p001kotlin.jvm.functions.Function2
                public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
                    return ((C0431a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:32:0x00b5, code lost:
                
                    if (r5.i(r9) == r1) goto L33;
                 */
                @Override // gu.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                    /*
                        r9 = this;
                        java.lang.Object r0 = r9.f22233x
                        av.p0 r0 = (av.p0) r0
                        java.lang.Object r1 = fu.c.e()
                        int r2 = r9.f22232w
                        r3 = 2
                        r4 = 0
                        java.lang.String r5 = "rbx.achievements.playgames"
                        r6 = 1
                        if (r2 == 0) goto L30
                        if (r2 == r6) goto L26
                        if (r2 != r3) goto L1e
                        java.lang.Object r0 = r9.f22230u
                        java.io.Serializable r0 = (java.io.Serializable) r0
                        zt.o.b(r10)
                        goto Lb8
                    L1e:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r0)
                        throw r10
                    L26:
                        java.lang.Object r2 = r9.f22229t
                        av.p0 r2 = (av.p0) r2
                        zt.o.b(r10)     // Catch: java.lang.Throwable -> L2e
                        goto L53
                    L2e:
                        r10 = move-exception
                        goto L5a
                    L30:
                        zt.o.b(r10)
                        java.lang.String r10 = "starting one time remote to local sync"
                        android.util.Log.i(r5, r10)
                        gm.w r10 = r9.f22234y
                        zt.n$a r2 = zt.n.INSTANCE     // Catch: java.lang.Throwable -> L2e
                        java.lang.Object r2 = gu.l.a(r0)     // Catch: java.lang.Throwable -> L2e
                        r9.f22233x = r2     // Catch: java.lang.Throwable -> L2e
                        java.lang.Object r2 = gu.l.a(r0)     // Catch: java.lang.Throwable -> L2e
                        r9.f22229t = r2     // Catch: java.lang.Throwable -> L2e
                        r9.f22231v = r4     // Catch: java.lang.Throwable -> L2e
                        r9.f22232w = r6     // Catch: java.lang.Throwable -> L2e
                        java.lang.Object r10 = r10.d(r9)     // Catch: java.lang.Throwable -> L2e
                        if (r10 != r1) goto L53
                        goto Lb7
                    L53:
                        java.io.Serializable r10 = (java.io.Serializable) r10     // Catch: java.lang.Throwable -> L2e
                        java.lang.Object r10 = zt.n.b(r10)     // Catch: java.lang.Throwable -> L2e
                        goto L64
                    L5a:
                        zt.n$a r2 = zt.n.INSTANCE
                        java.lang.Object r10 = zt.o.a(r10)
                        java.lang.Object r10 = zt.n.b(r10)
                    L64:
                        java.lang.Throwable r2 = zt.n.e(r10)
                        java.lang.String r7 = "local"
                        if (r2 == 0) goto L80
                        java.lang.String r8 = "unable to sync remote to local"
                        android.util.Log.w(r5, r8, r2)
                        bi.i r2 = bi.h.a()
                        boolean r2 = r2.C()
                        if (r2 == 0) goto L80
                        gm.t r2 = gm.t.f17831a
                        r2.o(r7, r4)
                    L80:
                        boolean r2 = zt.n.h(r10)
                        if (r2 == 0) goto Lb8
                        r2 = r10
                        java.io.Serializable r2 = (java.io.Serializable) r2
                        java.lang.String r8 = "remote to local sync completed"
                        android.util.Log.i(r5, r8)
                        bi.i r5 = bi.h.a()
                        boolean r5 = r5.C()
                        if (r5 == 0) goto L9d
                        gm.t r5 = gm.t.f17831a
                        r5.o(r7, r6)
                    L9d:
                        li.i r5 = li.i.f22201a
                        java.lang.Object r0 = gu.l.a(r0)
                        r9.f22233x = r0
                        r9.f22229t = r10
                        java.lang.Object r10 = gu.l.a(r2)
                        r9.f22230u = r10
                        r9.f22231v = r4
                        r9.f22232w = r3
                        java.lang.Object r10 = li.i.b(r5, r9)
                        if (r10 != r1) goto Lb8
                    Lb7:
                        return r1
                    Lb8:
                        kotlin.Unit r10 = p001kotlin.Unit.f21539a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: li.i.e.a.C0431a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
            @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onCreate$1$1$1$2", f = "PlayGamesIntegration.kt", l = {}, m = "invokeSuspend", v = 1)
            public static final class b extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                public int f22235t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                public /* synthetic */ Object f22236u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                public final /* synthetic */ w f22237v;

                /* JADX INFO: renamed from: li.i$e$a$b$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
                @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onCreate$1$1$1$2$1", f = "PlayGamesIntegration.kt", l = {198}, m = "invokeSuspend", v = 1)
                public static final class C0432a extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    public int f22238t;

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    public final /* synthetic */ w f22239u;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0432a(w wVar, eu.b<? super C0432a> bVar) {
                        super(2, bVar);
                        this.f22239u = wVar;
                    }

                    @Override // gu.a
                    public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                        return new C0432a(this.f22239u, bVar);
                    }

                    @Override // p001kotlin.jvm.functions.Function2
                    public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
                        return ((C0432a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
                    }

                    @Override // gu.a
                    public final Object invokeSuspend(Object obj) {
                        Object objE = fu.c.e();
                        int i10 = this.f22238t;
                        if (i10 == 0) {
                            o.b(obj);
                            i iVar = i.f22201a;
                            w wVar = this.f22239u;
                            this.f22238t = 1;
                            if (iVar.r(wVar, this) == objE) {
                                return objE;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            o.b(obj);
                        }
                        return Unit.f21539a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(w wVar, eu.b<? super b> bVar) {
                    super(2, bVar);
                    this.f22237v = wVar;
                }

                @Override // gu.a
                public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                    b bVar2 = new b(this.f22237v, bVar);
                    bVar2.f22236u = obj;
                    return bVar2;
                }

                @Override // p001kotlin.jvm.functions.Function2
                public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
                    return ((b) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
                }

                @Override // gu.a
                public final Object invokeSuspend(Object obj) {
                    p0 p0Var = (p0) this.f22236u;
                    fu.c.e();
                    if (this.f22235t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o.b(obj);
                    av.k.d(p0Var, null, null, new C0432a(this.f22237v, null), 3, null);
                    return Unit.f21539a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(j.b bVar, gm.b bVar2, eu.b<? super a> bVar3) {
                super(2, bVar3);
                this.A = bVar;
                this.B = bVar2;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                a aVar = new a(this.A, this.B, bVar);
                aVar.f22228z = obj;
                return aVar;
            }

            @Override // p001kotlin.jvm.functions.Function2
            public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
                return ((a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
            }

            /* JADX WARN: Code duplicated, block: B:27:0x00d2  */
            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                Object objK;
                Object obj2;
                Throwable thE;
                p0 p0Var = (p0) this.f22228z;
                Object objE = fu.c.e();
                int i10 = this.f22227y;
                if (i10 == 0) {
                    o.b(obj);
                    i iVar = i.f22201a;
                    ea.g gVarB = ea.i.b(this.A);
                    Intrinsics.checkNotNullExpressionValue(gVarB, "getGamesSignInClient(...)");
                    this.f22228z = p0Var;
                    this.f22227y = 1;
                    objK = iVar.k(gVarB, this);
                    if (objK != objE) {
                    }
                    return objE;
                }
                if (i10 == 1) {
                    o.b(obj);
                    objK = ((n) obj).getValue();
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.f22222t;
                    o.b(obj);
                }
                objK = obj2;
                thE = n.e(objK);
                if (thE != null) {
                    Log.w("rbx.achievements.playgames", "GooglePlayGames signIn failed exceptionally", thE);
                }
                return Unit.f21539a;
                j.b bVar = this.A;
                gm.b bVar2 = this.B;
                if (n.h(objK)) {
                    boolean zBooleanValue = ((Boolean) objK).booleanValue();
                    if (bi.h.a().C()) {
                        t.f17831a.m(zBooleanValue, li.g.a());
                    }
                    if (zBooleanValue) {
                        ea.a aVarA = ea.i.a(bVar);
                        Intrinsics.checkNotNullExpressionValue(aVarA, "getAchievementsClient(...)");
                        li.k kVar = new li.k(aVarA);
                        w wVar = new w(bVar2, kVar);
                        av.k.d(p0Var, null, null, new C0431a(wVar, null), 3, null);
                        androidx.lifecycle.l.b bVar3 = androidx.lifecycle.l.b.RESUMED;
                        b bVar4 = new b(wVar, null);
                        this.f22228z = gu.l.a(p0Var);
                        this.f22222t = objK;
                        this.f22223u = gu.l.a(kVar);
                        this.f22224v = gu.l.a(wVar);
                        this.f22225w = zBooleanValue;
                        this.f22226x = 0;
                        this.f22227y = 2;
                        if (j0.b(bVar, bVar3, bVar4, this) != objE) {
                            obj2 = objK;
                            objK = obj2;
                        }
                        return objE;
                    }
                    gu.b.c(Log.w("rbx.achievements.playgames", "PGS is not authenticated."));
                }
                thE = n.e(objK);
                if (thE != null) {
                    Log.w("rbx.achievements.playgames", "GooglePlayGames signIn failed exceptionally", thE);
                }
                return Unit.f21539a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(j.b bVar, gm.b bVar2, eu.b<? super e> bVar3) {
            super(2, bVar3);
            this.f22220u = bVar;
            this.f22221v = bVar2;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new e(this.f22220u, this.f22221v, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((e) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f22219t;
            if (i10 == 0) {
                o.b(obj);
                j.b bVar = this.f22220u;
                androidx.lifecycle.l.b bVar2 = androidx.lifecycle.l.b.CREATED;
                a aVar = new a(bVar, this.f22221v, null);
                this.f22219t = 1;
                if (j0.b(bVar, bVar2, aVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
            }
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onHomePageInteractive$1", f = "PlayGamesIntegration.kt", l = {124}, m = "invokeSuspend", v = 1)
    public static final class f extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f22240t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ v f22241u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(v vVar, eu.b<? super f> bVar) {
            super(2, bVar);
            this.f22241u = vVar;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new f(this.f22241u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((f) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f22240t;
            if (i10 == 0) {
                o.b(obj);
                d2 d2Var = i.achievementsInitJob;
                if (d2Var != null) {
                    this.f22240t = 1;
                    if (d2Var.z(this) == objE) {
                        return objE;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
            }
            this.f22241u.a().a(i.f22201a);
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onHomePageLoaded$1", f = "PlayGamesIntegration.kt", l = {148}, m = "invokeSuspend", v = 1)
    public static final class g extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f22242t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ v f22243u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(v vVar, eu.b<? super g> bVar) {
            super(2, bVar);
            this.f22243u = vVar;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new g(this.f22243u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((g) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f22242t;
            if (i10 == 0) {
                o.b(obj);
                d2 d2Var = i.achievementsInitJob;
                if (d2Var != null) {
                    this.f22242t = 1;
                    if (d2Var.z(this) == objE) {
                        return objE;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
            }
            this.f22243u.a().a(i.f22201a);
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration$onStop$1", f = "PlayGamesIntegration.kt", l = {212}, m = "invokeSuspend", v = 1)
    public static final class h extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f22244t;

        public h(eu.b<? super h> bVar) {
            super(2, bVar);
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new h(bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((h) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f22244t;
            if (i10 == 0) {
                o.b(obj);
                m mVarJ = i.f22201a.j();
                this.f22244t = 1;
                if (mVarJ.l(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
            }
            return Unit.f21539a;
        }
    }

    /* JADX INFO: renamed from: li.i$i, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration$repeatOnResumed$2", f = "PlayGamesIntegration.kt", l = {219, 220}, m = "invokeSuspend", v = 1)
    public static final class C0433i extends gu.m implements Function2<p0, eu.b<? super Object>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f22245t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ w f22246u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0433i(w wVar, eu.b<? super C0433i> bVar) {
            super(2, bVar);
            this.f22246u = wVar;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new C0433i(this.f22246u, bVar);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(p0 p0Var, eu.b<Object> bVar) {
            return ((C0433i) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f22245t;
            try {
                if (i10 == 0) {
                    o.b(obj);
                    i iVar = i.f22201a;
                    this.f22245t = 1;
                    if (iVar.t(this) == objE) {
                    }
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o.b(obj);
                    return obj;
                }
                o.b(obj);
                w wVar = this.f22246u;
                this.f22245t = 2;
                Object objC = wVar.c(this);
                return objC == objE ? objE : objC;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception e11) {
                Log.w("rbx.achievements.playgames", "unable to continue achievement sync", e11);
                if (bi.h.a().C()) {
                    t.f17831a.o("remote", false);
                }
                return Unit.f21539a;
            }
        }

        @Override // p001kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(p0 p0Var, eu.b<? super Object> bVar) {
            return invoke2(p0Var, (eu.b<Object>) bVar);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration", f = "PlayGamesIntegration.kt", l = {241, 244}, m = "startStreakTracker", v = 1)
    public static final class j extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public long f22247t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f22248u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f22250w;

        public j(eu.b<? super j> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22248u = obj;
            this.f22250w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return i.this.t(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.googleplaygames.PlayGamesIntegration$updateAndGrantStreak$2", f = "PlayGamesIntegration.kt", l = {273, 275, 279, 283, 287}, m = "invokeSuspend", v = 1)
    public static final class k extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f22251t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f22252u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f22253v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f22254w;

        public k(eu.b<? super k> bVar) {
            super(2, bVar);
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new k(bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((k) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:37:0x00da  */
        /* JADX WARN: Code duplicated, block: B:40:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:42:0x00ff A[PHI: r1 r4 r5
          0x00ff: PHI (r1v9 int) = (r1v8 int), (r1v10 int) binds: [B:36:0x00d8, B:41:0x00fd] A[DONT_GENERATE, DONT_INLINE]
          0x00ff: PHI (r4v5 int) = (r4v3 int), (r4v7 int) binds: [B:36:0x00d8, B:41:0x00fd] A[DONT_GENERATE, DONT_INLINE]
          0x00ff: PHI (r5v4 gm.b) = (r5v3 gm.b), (r5v5 gm.b) binds: [B:36:0x00d8, B:41:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:44:0x0103  */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00d1, code lost:
        
            if (r1.e(r9, r12) == r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0125, code lost:
        
            if (r5.e(r13, r12) == r0) goto L46;
         */
        @Override // gu.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 299
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: li.i.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final boolean l(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (bi.h.a().P5()) {
            return true;
        }
        if (bi.h.a().L1() && li.f.f22200a.b()) {
            return true;
        }
        if (bi.h.a().C0() && bi.h.a().x3()) {
            return li.d.e(context);
        }
        return false;
    }

    public static final void m(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!l(context)) {
            Log.i("rbx.achievements.playgames", "PGS is not enabled - onAppCreate");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        achievementsInitJob = av.k.d(androidx.p000lifecycle.t.a(h0.INSTANCE.a()), g1.b(), null, new d(applicationContext, null), 2, null);
        ea.j.a(applicationContext);
    }

    public static final void n(@NotNull Context context, long btid) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!l(context)) {
            Log.i("rbx.achievements.playgames", "PGS is not enabled - onBtidObtained");
        } else if (bi.h.a().C0()) {
            li.d.f(context, btid);
        }
    }

    public static final void o(@NotNull v activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!l(activity)) {
            Log.i("rbx.achievements.playgames", "PGS is not enabled - onHomePageInteractive");
        } else {
            observerAttached = true;
            av.k.d(androidx.p000lifecycle.t.a(activity), null, null, new f(activity, null), 3, null);
        }
    }

    public static final void p(@NotNull v activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!l(activity)) {
            Log.i("rbx.achievements.playgames", "PGS is not enabled - onHomePageLoaded");
        } else if (observerAttached) {
            av.k.d(androidx.p000lifecycle.t.a(activity), null, null, new g(activity, null), 3, null);
        }
    }

    public static final void q(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!l(context)) {
            Log.i("rbx.achievements.playgames", "PGS is not enabled - onSettingsLoaded");
            return;
        }
        if (bi.h.a().C0()) {
            li.d.g(context);
        }
        m(context);
    }

    public static final m u() {
        SharedPreferences sharedPreferences = RobloxApplication.f().getSharedPreferences("play_games_streak", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return new m(sharedPreferences, g1.b(), bi.h.a().w2() ? 60000L : 86400000L, new d0());
    }

    public final Object i(eu.b<? super Unit> bVar) {
        return av.i.g(g1.b(), new a(null), bVar);
    }

    @NotNull
    public final m j() {
        return (m) streakTracker.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(ea.g gVar, eu.b<? super n<Boolean>> bVar) {
        b bVar2;
        if (bVar instanceof b) {
            bVar2 = (b) bVar;
            int i10 = bVar2.f22211w;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                bVar2.f22211w = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                bVar2 = new b(bVar);
            }
        } else {
            bVar2 = new b(bVar);
        }
        Object objG = bVar2.f22209u;
        Object objE = fu.c.e();
        int i11 = bVar2.f22211w;
        if (i11 == 0) {
            o.b(objG);
            l0 l0VarB = g1.b();
            c cVar = new c(gVar, null);
            bVar2.f22208t = gu.l.a(gVar);
            bVar2.f22211w = 1;
            objG = av.i.g(l0VarB, cVar, bVar2);
            if (objG == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(objG);
        }
        return ((n) objG).getValue();
    }

    @Override // androidx.p000lifecycle.f
    public void onCreate(@NotNull s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        j.b bVar = owner instanceof j.b ? (j.b) owner : null;
        if (bVar == null) {
            return;
        }
        gm.b bVarA = com.roblox.universalapp.achievement.b.f9829a.a();
        if (bVarA == null) {
            Log.w("rbx.achievements.playgames", "no local achievement storage - google play games disabled");
        } else {
            av.k.d(androidx.p000lifecycle.t.a(bVar), null, null, new e(bVar, bVarA, null), 3, null);
        }
    }

    @Override // androidx.p000lifecycle.f
    public /* bridge */ void onDestroy(@NotNull s sVar) {
        super.onDestroy(sVar);
    }

    @Override // androidx.p000lifecycle.f
    public /* bridge */ void onPause(@NotNull s sVar) {
        super.onPause(sVar);
    }

    @Override // androidx.p000lifecycle.f
    public /* bridge */ void onResume(@NotNull s sVar) {
        super.onResume(sVar);
    }

    @Override // androidx.p000lifecycle.f
    public /* bridge */ void onStart(@NotNull s sVar) {
        super.onStart(sVar);
    }

    @Override // androidx.p000lifecycle.f
    public void onStop(@NotNull s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        av.k.d(androidx.p000lifecycle.t.a(owner), null, null, new h(null), 3, null);
    }

    @Nullable
    public final Object r(@NotNull w wVar, @NotNull eu.b<Object> bVar) {
        return av.i.g(g1.b(), new C0433i(wVar, null), bVar);
    }

    public final boolean s() {
        return !hasUnlockedAllStreaks.get() && nk.e.f25843a.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(eu.b<? super Unit> bVar) {
        j jVar;
        if (bVar instanceof j) {
            jVar = (j) bVar;
            int i10 = jVar.f22250w;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                jVar.f22250w = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                jVar = new j(bVar);
            }
        } else {
            jVar = new j(bVar);
        }
        Object objA = jVar.f22248u;
        Object objE = fu.c.e();
        int i11 = jVar.f22250w;
        if (i11 == 0) {
            o.b(objA);
            Log.i("rbx.achievements.playgames", "Waiting for valid user id to update streak");
            nk.e eVar = nk.e.f25843a;
            jVar.f22250w = 1;
            objA = eVar.a(jVar);
            if (objA != objE) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(objA);
            return objA;
        }
        o.b(objA);
        long jLongValue = ((Number) objA).longValue();
        Log.i("rbx.achievements.playgames", "User id " + jLongValue + " signed in, updating streak");
        jVar.f22247t = jLongValue;
        jVar.f22250w = 2;
        Object objV = v(jVar);
        return objV == objE ? objE : objV;
    }

    public final Object v(eu.b<? super Unit> bVar) {
        return av.i.g(g1.b(), new k(null), bVar);
    }
}
