package sn;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lsn/m;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;Leu/b;)Ljava/lang/Object;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final m f31676a = new m();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.camera.CameraHelper", f = "CameraHelper.kt", l = {13, 16, MotionEventCompat.AXIS_RUDDER}, m = "unbind")
    public static final class a extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f31677t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f31678u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f31679v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f31680w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f31682y;

        public a(eu.b<? super a> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f31680w = obj;
            this.f31682y |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return m.this.b(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.withpersona.sdk2.camera.CameraHelper$unbind$2", f = "CameraHelper.kt", l = {}, m = "invokeSuspend")
    public static final class b extends gu.m implements Function2<av.p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f31683t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ d1.k f31684u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d1.k kVar, eu.b<? super b> bVar) {
            super(2, bVar);
            this.f31684u = kVar;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new b(this.f31684u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(av.p0 p0Var, eu.b<? super Unit> bVar) {
            return ((b) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f31683t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zt.o.b(obj);
            try {
                this.f31684u.h();
            } catch (g0.h1 unused) {
            }
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lav/p0;", "Lpe/x;", "Ld1/k;", "<anonymous>", "(Lav/p0;)Lpe/x;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.withpersona.sdk2.camera.CameraHelper$unbind$future$1", f = "CameraHelper.kt", l = {}, m = "invokeSuspend")
    public static final class c extends gu.m implements Function2<av.p0, eu.b<? super pe.x<d1.k>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f31685t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ Context f31686u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, eu.b<? super c> bVar) {
            super(2, bVar);
            this.f31686u = context;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new c(this.f31686u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(av.p0 p0Var, eu.b<? super pe.x<d1.k>> bVar) {
            return ((c) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f31685t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zt.o.b(obj);
            return d1.k.INSTANCE.c(this.f31686u);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final d1.k c(pe.x xVar) {
        return (d1.k) xVar.get();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00bb, code lost:
    
        if (av.i.g(r5, r6, r0) == r1) goto L27;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(@org.jetbrains.annotations.NotNull android.content.Context r10, @org.jetbrains.annotations.NotNull eu.b<? super p001kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof sn.m.a
            if (r0 == 0) goto L13
            r0 = r11
            sn.m$a r0 = (sn.m.a) r0
            int r1 = r0.f31682y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31682y = r1
            goto L18
        L13:
            sn.m$a r0 = new sn.m$a
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f31680w
            java.lang.Object r1 = fu.c.e()
            int r2 = r0.f31682y
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L59
            if (r2 == r6) goto L51
            if (r2 == r5) goto L45
            if (r2 != r4) goto L3d
            java.lang.Object r10 = r0.f31679v
            d1.k r10 = (d1.k) r10
            java.lang.Object r10 = r0.f31678u
            pe.x r10 = (pe.x) r10
            java.lang.Object r10 = r0.f31677t
            android.content.Context r10 = (android.content.Context) r10
            zt.o.b(r11)
            goto Lbe
        L3d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L45:
            java.lang.Object r10 = r0.f31678u
            pe.x r10 = (pe.x) r10
            java.lang.Object r2 = r0.f31677t
            android.content.Context r2 = (android.content.Context) r2
            zt.o.b(r11)
            goto L98
        L51:
            java.lang.Object r10 = r0.f31677t
            android.content.Context r10 = (android.content.Context) r10
            zt.o.b(r11)
            goto L74
        L59:
            zt.o.b(r11)
            av.n2 r11 = av.g1.c()
            sn.m$c r2 = new sn.m$c
            r2.<init>(r10, r3)
            java.lang.Object r7 = gu.l.a(r10)
            r0.f31677t = r7
            r0.f31682y = r6
            java.lang.Object r11 = av.i.g(r11, r2, r0)
            if (r11 != r1) goto L74
            goto Lbd
        L74:
            pe.x r11 = (pe.x) r11
            av.l0 r2 = av.g1.b()
            sn.l r6 = new sn.l
            r6.<init>()
            java.lang.Object r7 = gu.l.a(r10)
            r0.f31677t = r7
            java.lang.Object r7 = gu.l.a(r11)
            r0.f31678u = r7
            r0.f31682y = r5
            java.lang.Object r2 = av.a2.b(r2, r6, r0)
            if (r2 != r1) goto L94
            goto Lbd
        L94:
            r8 = r2
            r2 = r10
            r10 = r11
            r11 = r8
        L98:
            d1.k r11 = (d1.k) r11
            av.n2 r5 = av.g1.c()
            sn.m$b r6 = new sn.m$b
            r6.<init>(r11, r3)
            java.lang.Object r2 = gu.l.a(r2)
            r0.f31677t = r2
            java.lang.Object r10 = gu.l.a(r10)
            r0.f31678u = r10
            java.lang.Object r10 = gu.l.a(r11)
            r0.f31679v = r10
            r0.f31682y = r4
            java.lang.Object r10 = av.i.g(r5, r6, r0)
            if (r10 != r1) goto Lbe
        Lbd:
            return r1
        Lbe:
            kotlin.Unit r10 = p001kotlin.Unit.f21539a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: sn.m.b(android.content.Context, eu.b):java.lang.Object");
    }
}
