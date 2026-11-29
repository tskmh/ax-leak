package gm;

import android.util.Log;
import androidx.core.view.inputmethod.EditorInfoCompat;
import av.g1;
import av.p0;
import av.w0;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lgm/w;", BuildConfig.FLAVOR, "Lgm/b;", "local", "Lgm/v;", "remote", "<init>", "(Lgm/b;Lgm/v;)V", "Ljava/io/Serializable;", "d", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "c", "a", "Lgm/b;", "b", "Lgm/v;", "universalapp_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final gm.b local;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final v remote;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)I"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.universalapp.achievement.Replicator$syncLocalToRemote$2", f = "Replicator.kt", l = {41, 82}, m = "invokeSuspend", v = 1)
    public static final class b extends gu.m implements Function2<p0, eu.b<? super Integer>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f17842t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f17843u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f17844v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f17845w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public /* synthetic */ Object f17846x;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lav/p0;", "Lzt/n;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Lzt/n;"}, k = 3, mv = {2, 2, 0})
        @gu.f(c = "com.roblox.universalapp.achievement.Replicator$syncLocalToRemote$2$2$1$1", f = "Replicator.kt", l = {54}, m = "invokeSuspend", v = 1)
        public static final class a extends gu.m implements Function2<p0, eu.b<? super zt.n<? extends String>>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f17848t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ w f17849u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ Achievement f17850v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(w wVar, Achievement achievement, eu.b<? super a> bVar) {
                super(2, bVar);
                this.f17849u = wVar;
                this.f17850v = achievement;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                return new a(this.f17849u, this.f17850v, bVar);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(p0 p0Var, eu.b<? super zt.n<String>> bVar) {
                return ((a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                Object objA;
                Object objB;
                Object objE = fu.c.e();
                int i10 = this.f17848t;
                if (i10 == 0) {
                    zt.o.b(obj);
                    v vVar = this.f17849u.remote;
                    Achievement achievement = this.f17850v;
                    this.f17848t = 1;
                    objA = vVar.a(achievement, this);
                    if (objA == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zt.o.b(obj);
                    objA = ((zt.n) obj).getValue();
                }
                Achievement achievement2 = this.f17850v;
                if (zt.n.h(objA)) {
                    boolean zBooleanValue = ((Boolean) objA).booleanValue();
                    if (!zBooleanValue) {
                        Log.w("rbx.achievement.replicator", "remote grant of " + achievement2.getCodeName() + " failed");
                    }
                    if (bi.h.a().C()) {
                        t.f17831a.n("remote", achievement2.getCodeName(), zBooleanValue);
                    }
                    String codeName = achievement2.getCodeName();
                    if (!zBooleanValue) {
                        codeName = null;
                    }
                    objB = zt.n.b(codeName);
                } else {
                    objB = zt.n.b(objA);
                }
                Achievement achievement3 = this.f17850v;
                Throwable thE = zt.n.e(objB);
                if (thE != null) {
                    Log.w("rbx.achievement.replicator", "granting " + achievement3.getCodeName() + " failed exceptionally", thE);
                    objB = zt.n.b(null);
                }
                return zt.n.a(objB);
            }

            @Override // p001kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(p0 p0Var, eu.b<? super zt.n<? extends String>> bVar) {
                return invoke2(p0Var, (eu.b<? super zt.n<String>>) bVar);
            }
        }

        /* JADX INFO: renamed from: gm.w$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0325b implements dv.h<List<? extends Achievement>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ dv.h f17851a;

            /* JADX INFO: renamed from: gm.w$b$b$a */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class a<T> implements dv.i {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ dv.i f17852a;

                /* JADX INFO: renamed from: gm.w$b$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @gu.f(c = "com.roblox.universalapp.achievement.Replicator$syncLocalToRemote$2$invokeSuspend$$inlined$filter$1$2", f = "Replicator.kt", l = {RequestError.RESPONSE_CODE_FAILURE}, m = "emit", v = 1)
                public static final class C0326a extends gu.d {
                    public int A;

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    public /* synthetic */ Object f17853t;

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    public int f17854u;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    public Object f17855v;

                    /* JADX INFO: renamed from: w, reason: collision with root package name */
                    public Object f17856w;

                    /* JADX INFO: renamed from: y, reason: collision with root package name */
                    public Object f17858y;

                    /* JADX INFO: renamed from: z, reason: collision with root package name */
                    public Object f17859z;

                    public C0326a(eu.b bVar) {
                        super(bVar);
                    }

                    @Override // gu.a
                    public final Object invokeSuspend(Object obj) {
                        this.f17853t = obj;
                        this.f17854u |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                        return a.this.emit(null, this);
                    }
                }

                public a(dv.i iVar) {
                    this.f17852a = iVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // dv.i
                public final Object emit(Object obj, eu.b bVar) {
                    C0326a c0326a;
                    if (bVar instanceof C0326a) {
                        c0326a = (C0326a) bVar;
                        int i10 = c0326a.f17854u;
                        if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                            c0326a.f17854u = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                        } else {
                            c0326a = new C0326a(bVar);
                        }
                    } else {
                        c0326a = new C0326a(bVar);
                    }
                    Object obj2 = c0326a.f17853t;
                    Object objE = fu.c.e();
                    int i11 = c0326a.f17854u;
                    if (i11 == 0) {
                        zt.o.b(obj2);
                        dv.i iVar = this.f17852a;
                        if (!((List) obj).isEmpty()) {
                            c0326a.f17855v = gu.l.a(obj);
                            c0326a.f17856w = gu.l.a(c0326a);
                            c0326a.f17858y = gu.l.a(obj);
                            c0326a.f17859z = gu.l.a(iVar);
                            c0326a.A = 0;
                            c0326a.f17854u = 1;
                            if (iVar.emit(obj, c0326a) == objE) {
                                return objE;
                            }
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

            public C0325b(dv.h hVar) {
                this.f17851a = hVar;
            }

            @Override // dv.h
            public Object collect(dv.i<? super List<? extends Achievement>> iVar, eu.b bVar) {
                Object objCollect = this.f17851a.collect(new a(iVar), bVar);
                return objCollect == fu.c.e() ? objCollect : Unit.f21539a;
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c implements dv.h<List<? extends w0<? extends zt.n<? extends String>>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ dv.h f17860a;
            public final /* synthetic */ p0 b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ w f17861c;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class a<T> implements dv.i {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ dv.i f17862a;
                public final /* synthetic */ p0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ w f17863c;

                /* JADX INFO: renamed from: gm.w$b$c$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @gu.f(c = "com.roblox.universalapp.achievement.Replicator$syncLocalToRemote$2$invokeSuspend$$inlined$map$1$2", f = "Replicator.kt", l = {RequestError.RESPONSE_CODE_FAILURE}, m = "emit", v = 1)
                public static final class C0327a extends gu.d {
                    public int A;

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    public /* synthetic */ Object f17864t;

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    public int f17865u;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    public Object f17866v;

                    /* JADX INFO: renamed from: x, reason: collision with root package name */
                    public Object f17868x;

                    /* JADX INFO: renamed from: y, reason: collision with root package name */
                    public Object f17869y;

                    /* JADX INFO: renamed from: z, reason: collision with root package name */
                    public Object f17870z;

                    public C0327a(eu.b bVar) {
                        super(bVar);
                    }

                    @Override // gu.a
                    public final Object invokeSuspend(Object obj) {
                        this.f17864t = obj;
                        this.f17865u |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                        return a.this.emit(null, this);
                    }
                }

                public a(dv.i iVar, p0 p0Var, w wVar) {
                    this.f17862a = iVar;
                    this.b = p0Var;
                    this.f17863c = wVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // dv.i
                public final Object emit(Object obj, eu.b bVar) {
                    C0327a c0327a;
                    if (bVar instanceof C0327a) {
                        c0327a = (C0327a) bVar;
                        int i10 = c0327a.f17865u;
                        if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                            c0327a.f17865u = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                        } else {
                            c0327a = new C0327a(bVar);
                        }
                    } else {
                        c0327a = new C0327a(bVar);
                    }
                    Object obj2 = c0327a.f17864t;
                    Object objE = fu.c.e();
                    int i11 = c0327a.f17865u;
                    if (i11 == 0) {
                        zt.o.b(obj2);
                        dv.i iVar = this.f17862a;
                        List list = (List) obj;
                        Log.i("rbx.achievement.replicator", "Syncing " + list + " achievements to remote");
                        List list2 = list;
                        ArrayList arrayList = new ArrayList(p001kotlin.collections.q.u(list2, 10));
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(av.k.b(this.b, null, null, new a(this.f17863c, (Achievement) it.next(), null), 3, null));
                        }
                        c0327a.f17866v = gu.l.a(obj);
                        c0327a.f17868x = gu.l.a(c0327a);
                        c0327a.f17869y = gu.l.a(obj);
                        c0327a.f17870z = gu.l.a(iVar);
                        c0327a.A = 0;
                        c0327a.f17865u = 1;
                        if (iVar.emit(arrayList, c0327a) == objE) {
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

            public c(dv.h hVar, p0 p0Var, w wVar) {
                this.f17860a = hVar;
                this.b = p0Var;
                this.f17861c = wVar;
            }

            @Override // dv.h
            public Object collect(dv.i<? super List<? extends w0<? extends zt.n<? extends String>>>> iVar, eu.b bVar) {
                Object objCollect = this.f17860a.collect(new a(iVar, this.b, this.f17861c), bVar);
                return objCollect == fu.c.e() ? objCollect : Unit.f21539a;
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d implements dv.h<zt.n<? extends Unit>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ dv.h f17871a;
            public final /* synthetic */ p0 b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ w f17872c;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class a<T> implements dv.i {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ dv.i f17873a;
                public final /* synthetic */ p0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ w f17874c;

                /* JADX INFO: renamed from: gm.w$b$d$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @gu.f(c = "com.roblox.universalapp.achievement.Replicator$syncLocalToRemote$2$invokeSuspend$$inlined$map$2$2", f = "Replicator.kt", l = {52, 67, RequestError.RESPONSE_CODE_FAILURE}, m = "emit", v = 1)
                public static final class C0328a extends gu.d {
                    public Object A;
                    public Object B;
                    public Object C;
                    public Object D;
                    public Object E;
                    public int F;
                    public int G;
                    public int H;

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    public /* synthetic */ Object f17875t;

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    public int f17876u;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    public Object f17877v;

                    /* JADX INFO: renamed from: x, reason: collision with root package name */
                    public Object f17879x;

                    /* JADX INFO: renamed from: y, reason: collision with root package name */
                    public Object f17880y;

                    /* JADX INFO: renamed from: z, reason: collision with root package name */
                    public Object f17881z;

                    public C0328a(eu.b bVar) {
                        super(bVar);
                    }

                    @Override // gu.a
                    public final Object invokeSuspend(Object obj) {
                        this.f17875t = obj;
                        this.f17876u |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
                        return a.this.emit(null, this);
                    }
                }

                public a(dv.i iVar, p0 p0Var, w wVar) {
                    this.f17873a = iVar;
                    this.b = p0Var;
                    this.f17874c = wVar;
                }

                /* JADX WARN: Code duplicated, block: B:51:0x01c3 A[Catch: all -> 0x006f, TryCatch #3 {all -> 0x006f, blocks: (B:18:0x006a, B:49:0x01b4, B:51:0x01c3, B:52:0x01cb), top: B:71:0x006a }] */
                /* JADX WARN: Code duplicated, block: B:59:0x01eb  */
                /* JADX WARN: Code duplicated, block: B:8:0x0018  */
                /* JADX WARN: Code restructure failed: missing block: B:61:0x0220, code lost:
                
                    if (r4.emit(r0, r6) == r2) goto L62;
                 */
                @Override // dv.i
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r21, eu.b r22) {
                    /*
                        Method dump skipped, instruction units count: 550
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: gm.w.b.d.a.emit(java.lang.Object, eu.b):java.lang.Object");
                }
            }

            public d(dv.h hVar, p0 p0Var, w wVar) {
                this.f17871a = hVar;
                this.b = p0Var;
                this.f17872c = wVar;
            }

            @Override // dv.h
            public Object collect(dv.i<? super zt.n<? extends Unit>> iVar, eu.b bVar) {
                Object objCollect = this.f17871a.collect(new a(iVar, this.b, this.f17872c), bVar);
                return objCollect == fu.c.e() ? objCollect : Unit.f21539a;
            }
        }

        public b(eu.b<? super b> bVar) {
            super(2, bVar);
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            b bVar2 = w.this.new b(bVar);
            bVar2.f17846x = obj;
            return bVar2;
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Integer> bVar) {
            return ((b) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x00f5, code lost:
        
            if (dv.j.i(r5, r11) == r1) goto L35;
         */
        @Override // gu.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 259
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: gm.w.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", "Ljava/io/Serializable;", "<anonymous>", "(Lav/p0;)Ljava/io/Serializable;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.universalapp.achievement.Replicator$syncRemoteToLocal$2", f = "Replicator.kt", l = {25, 31}, m = "invokeSuspend", v = 1)
    public static final class c extends gu.m implements Function2<p0, eu.b<? super Serializable>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f17882t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f17883u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f17884v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f17885w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f17886x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public /* synthetic */ Object f17887y;

        public c(eu.b<? super c> bVar) {
            super(2, bVar);
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            c cVar = w.this.new c(bVar);
            cVar.f17887y = obj;
            return cVar;
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Serializable> bVar) {
            return ((c) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
        
            if (r2.d(r7, r6) == r1) goto L22;
         */
        @Override // gu.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.f17887y
                av.p0 r0 = (av.p0) r0
                java.lang.Object r1 = fu.c.e()
                int r2 = r6.f17886x
                java.lang.String r3 = "rbx.achievement.replicator"
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L34
                if (r2 == r5) goto L2a
                if (r2 != r4) goto L22
                java.lang.Object r0 = r6.f17883u
                av.p0 r0 = (av.p0) r0
                java.lang.Object r0 = r6.f17882t
                java.util.List r0 = (java.util.List) r0
                zt.o.b(r7)     // Catch: java.lang.Throwable -> L20
                goto L76
            L20:
                r7 = move-exception
                goto L7d
            L22:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L2a:
                zt.o.b(r7)
                zt.n r7 = (zt.n) r7
                java.lang.Object r7 = r7.getValue()
                goto L48
            L34:
                zt.o.b(r7)
                gm.w r7 = gm.w.this
                gm.v r7 = gm.w.b(r7)
                r6.f17887y = r0
                r6.f17886x = r5
                java.lang.Object r7 = r7.b(r6)
                if (r7 != r1) goto L48
                goto L75
            L48:
                gm.w r2 = gm.w.this
                java.lang.Throwable r5 = zt.n.e(r7)
                if (r5 != 0) goto L97
                java.util.List r7 = (java.util.List) r7
                gm.b r2 = gm.w.a(r2)     // Catch: java.lang.Throwable -> L20
                java.lang.Object r5 = gu.l.a(r0)     // Catch: java.lang.Throwable -> L20
                r6.f17887y = r5     // Catch: java.lang.Throwable -> L20
                java.lang.Object r5 = gu.l.a(r7)     // Catch: java.lang.Throwable -> L20
                r6.f17882t = r5     // Catch: java.lang.Throwable -> L20
                java.lang.Object r0 = gu.l.a(r0)     // Catch: java.lang.Throwable -> L20
                r6.f17883u = r0     // Catch: java.lang.Throwable -> L20
                r0 = 0
                r6.f17884v = r0     // Catch: java.lang.Throwable -> L20
                r6.f17885w = r0     // Catch: java.lang.Throwable -> L20
                r6.f17886x = r4     // Catch: java.lang.Throwable -> L20
                java.lang.Object r7 = r2.d(r7, r6)     // Catch: java.lang.Throwable -> L20
                if (r7 != r1) goto L76
            L75:
                return r1
            L76:
                kotlin.Unit r7 = p001kotlin.Unit.f21539a     // Catch: java.lang.Throwable -> L20
                java.lang.Object r7 = zt.n.b(r7)     // Catch: java.lang.Throwable -> L20
                goto L87
            L7d:
                zt.n$a r0 = zt.n.INSTANCE
                java.lang.Object r7 = zt.o.a(r7)
                java.lang.Object r7 = zt.n.b(r7)
            L87:
                java.lang.Throwable r0 = zt.n.e(r7)
                if (r0 == 0) goto L92
                java.lang.String r1 = "Unable to replicate remote achievements locally"
                android.util.Log.w(r3, r1, r0)
            L92:
                zt.n r7 = zt.n.a(r7)
                return r7
            L97:
                java.lang.String r7 = "Unable to gather remote achievements"
                int r7 = android.util.Log.w(r3, r7, r5)
                java.lang.Integer r7 = gu.b.c(r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: gm.w.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public w(@NotNull gm.b local, @NotNull v remote) {
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remote, "remote");
        this.local = local;
        this.remote = remote;
    }

    @Nullable
    public final Object c(@NotNull eu.b<? super Integer> bVar) {
        return av.i.g(g1.b(), new b(null), bVar);
    }

    @Nullable
    public final Object d(@NotNull eu.b<? super Serializable> bVar) {
        return av.i.g(g1.b(), new c(null), bVar);
    }
}
