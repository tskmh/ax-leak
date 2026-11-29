package hq;

import androidx.core.view.MotionEventCompat;
import av.p0;
import com.github.luben.zstd.BuildConfig;
import fq.PermissionState;
import fq.n1;
import org.jetbrains.annotations.NotNull;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.Intrinsics;
import zt.o;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0013\u0010B\u001b\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012¨\u0006\u0014"}, d2 = {"Lhq/i;", "Lls/j;", "Lhq/i$b;", "Lhq/m;", "permissionsHelper", "Lfq/n1$c;", "props", "<init>", "(Lhq/m;Lfq/n1$c;)V", "Ldv/h;", "run", "()Ldv/h;", "otherWorker", BuildConfig.FLAVOR, "c", "(Lls/j;)Z", "b", "Lhq/m;", "Lfq/n1$c;", "a", "permissions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i implements ls.j<b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final m permissionsHelper;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final n1.Props props;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lhq/i$a;", BuildConfig.FLAVOR, "Lfq/n1$c;", "props", "Lhq/i;", "a", "(Lfq/n1$c;)Lhq/i;", "permissions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        @NotNull
        i a(@NotNull n1.Props props);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lhq/i$b;", BuildConfig.FLAVOR, "Lfq/t1;", "permissionState", "<init>", "(Lfq/t1;)V", "a", "Lfq/t1;", "()Lfq/t1;", "permissions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        public final PermissionState permissionState;

        public b(@NotNull PermissionState permissionState) {
            Intrinsics.checkNotNullParameter(permissionState, "permissionState");
            this.permissionState = permissionState;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final PermissionState getPermissionState() {
            return this.permissionState;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldv/i;", "Lhq/i$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.withpersona.sdk2.inquiry.permissions.permissionRequest.PermissionRequestWorker$run$1", f = "PermissionRequestWorker.kt", l = {MotionEventCompat.AXIS_DISTANCE, 29, 32}, m = "invokeSuspend")
    public static final class c extends gu.m implements Function2<dv.i<? super b>, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f18543t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f18544u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f18545v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f18546w;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
        @gu.f(c = "com.withpersona.sdk2.inquiry.permissions.permissionRequest.PermissionRequestWorker$run$1$1", f = "PermissionRequestWorker.kt", l = {}, m = "invokeSuspend")
        public static final class a extends gu.m implements Function2<p0, eu.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f18548t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ i f18549u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ String f18550v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(i iVar, String str, eu.b<? super a> bVar) {
                super(2, bVar);
                this.f18549u = iVar;
                this.f18550v = str;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                return new a(this.f18549u, this.f18550v, bVar);
            }

            @Override // p001kotlin.jvm.functions.Function2
            public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
                return ((a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                fu.c.e();
                if (this.f18548t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
                this.f18549u.permissionsHelper.c(this.f18550v, this.f18549u.props);
                return Unit.f21539a;
            }
        }

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lhq/c$d;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Lhq/c$d;)Z"}, k = 3, mv = {2, 2, 0})
        @gu.f(c = "com.withpersona.sdk2.inquiry.permissions.permissionRequest.PermissionRequestWorker$run$1$result$1", f = "PermissionRequestWorker.kt", l = {}, m = "invokeSuspend")
        public static final class b extends gu.m implements Function2<hq.c.d, eu.b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f18551t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public /* synthetic */ Object f18552u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ String f18553v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, eu.b<? super b> bVar) {
                super(2, bVar);
                this.f18553v = str;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                b bVar2 = new b(this.f18553v, bVar);
                bVar2.f18552u = obj;
                return bVar2;
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                hq.c.d dVar = (hq.c.d) this.f18552u;
                fu.c.e();
                if (this.f18551t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
                return gu.b.a(Intrinsics.c(dVar.getRequestId(), this.f18553v));
            }

            @Override // p001kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(hq.c.d dVar, eu.b<? super Boolean> bVar) {
                return ((b) create(dVar, bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        public c(eu.b<? super c> bVar) {
            super(2, bVar);
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            c cVar = i.this.new c(bVar);
            cVar.f18546w = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00a2, code lost:
        
            if (r0.emit(r3, r9) == r1) goto L21;
         */
        @Override // gu.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = r9.f18546w
                dv.i r0 = (dv.i) r0
                java.lang.Object r1 = fu.c.e()
                int r2 = r9.f18545v
                r3 = 0
                r4 = 3
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L3b
                if (r2 == r6) goto L33
                if (r2 == r5) goto L2b
                if (r2 != r4) goto L23
                java.lang.Object r0 = r9.f18544u
                hq.c$d r0 = (hq.c.d) r0
                java.lang.Object r0 = r9.f18543t
                java.lang.String r0 = (java.lang.String) r0
                zt.o.b(r10)
                goto La5
            L23:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L2b:
                java.lang.Object r2 = r9.f18543t
                java.lang.String r2 = (java.lang.String) r2
                zt.o.b(r10)
                goto L7f
            L33:
                java.lang.Object r2 = r9.f18543t
                java.lang.String r2 = (java.lang.String) r2
                zt.o.b(r10)
                goto L64
            L3b:
                zt.o.b(r10)
                java.util.UUID r10 = java.util.UUID.randomUUID()
                java.lang.String r10 = r10.toString()
                java.lang.String r2 = "toString(...)"
                p001kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r2)
                av.n2 r2 = av.g1.c()
                hq.i$c$a r7 = new hq.i$c$a
                hq.i r8 = hq.i.this
                r7.<init>(r8, r10, r3)
                r9.f18546w = r0
                r9.f18543t = r10
                r9.f18545v = r6
                java.lang.Object r2 = av.i.g(r2, r7, r9)
                if (r2 != r1) goto L63
                goto La4
            L63:
                r2 = r10
            L64:
                hq.e r10 = new hq.e
                r10.<init>()
                hq.i$c$b r6 = new hq.i$c$b
                r6.<init>(r2, r3)
                r9.f18546w = r0
                java.lang.Object r3 = gu.l.a(r2)
                r9.f18543t = r3
                r9.f18545v = r5
                java.lang.Object r10 = dv.j.u(r10, r6, r9)
                if (r10 != r1) goto L7f
                goto La4
            L7f:
                hq.c$d r10 = (hq.c.d) r10
                hq.i$b r3 = new hq.i$b
                fq.t1 r5 = r10.getPermissionState()
                r3.<init>(r5)
                java.lang.Object r5 = gu.l.a(r0)
                r9.f18546w = r5
                java.lang.Object r2 = gu.l.a(r2)
                r9.f18543t = r2
                java.lang.Object r10 = gu.l.a(r10)
                r9.f18544u = r10
                r9.f18545v = r4
                java.lang.Object r10 = r0.emit(r3, r9)
                if (r10 != r1) goto La5
            La4:
                return r1
            La5:
                kotlin.Unit r10 = p001kotlin.Unit.f21539a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: hq.i.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p001kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(dv.i<? super b> iVar, eu.b<? super Unit> bVar) {
            return ((c) create(iVar, bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    public i(@NotNull m permissionsHelper, @NotNull n1.Props props) {
        Intrinsics.checkNotNullParameter(permissionsHelper, "permissionsHelper");
        Intrinsics.checkNotNullParameter(props, "props");
        this.permissionsHelper = permissionsHelper;
        this.props = props;
    }

    @Override // ls.j
    public boolean b(@NotNull ls.j<?> jVar) {
        return super.b(jVar);
    }

    @Override // ls.j
    public boolean c(@NotNull ls.j<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return super.c(otherWorker) && this.props.getPermission() == ((i) otherWorker).props.getPermission();
    }

    @Override // ls.j
    @NotNull
    public dv.h<b> run() {
        return dv.j.w(new c(null));
    }
}
