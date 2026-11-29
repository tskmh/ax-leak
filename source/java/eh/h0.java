package eh;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import av.g1;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.RobloxApplication;
import com.roblox.client.db.RobloxDatabase;
import org.jetbrains.annotations.NotNull;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Leh/h0;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "notificationId", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)V", "Luh/i;", "b", "()Luh/i;", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h0 f13566a = new h0();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.analytics.NotificationMonitoring$checkDuplicateNotificationId$1$1", f = "NotificationMonitoring.kt", l = {25, 31, MotionEventCompat.AXIS_GENERIC_2}, m = "invokeSuspend", v = 1)
    public static final class a extends gu.m implements Function2<av.p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public long f13567t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f13568u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f13569v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ uh.i f13570w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ String f13571x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(uh.i iVar, String str, eu.b<? super a> bVar) {
            super(2, bVar);
            this.f13570w = iVar;
            this.f13571x = str;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new a(this.f13570w, this.f13571x, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(av.p0 p0Var, eu.b<? super Unit> bVar) {
            return ((a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0097, code lost:
        
            if (r9 == r0) goto L25;
         */
        @Override // gu.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = fu.c.e()
                int r1 = r8.f13569v
                java.lang.String r2 = "NotificationMonitoring"
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2c
                if (r1 == r5) goto L26
                if (r1 == r4) goto L20
                if (r1 != r3) goto L18
                zt.o.b(r9)
                goto L9a
            L18:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L20:
                long r4 = r8.f13567t
                zt.o.b(r9)
                goto L83
            L26:
                long r5 = r8.f13567t
                zt.o.b(r9)
                goto L43
            L2c:
                zt.o.b(r9)
                long r6 = java.lang.System.currentTimeMillis()
                uh.i r9 = r8.f13570w
                java.lang.String r1 = r8.f13571x
                r8.f13567t = r6
                r8.f13569v = r5
                java.lang.Object r9 = r9.c(r1, r8)
                if (r9 != r0) goto L42
                goto L99
            L42:
                r5 = r6
            L43:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto L6a
                java.lang.String r9 = r8.f13571x
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r7 = "Duplicate notification id: "
                r1.append(r7)
                r1.append(r9)
                java.lang.String r9 = r1.toString()
                ok.q.h(r2, r9)
                dj.g r9 = dj.g.b()
                java.lang.String r1 = "Event-Upload-Received-Duplicate-Notification-Id"
                r9.q(r1)
            L6a:
                uh.i r9 = r8.f13570w
                vh.b r1 = new vh.b
                java.lang.String r7 = r8.f13571x
                r1.<init>(r7, r5)
                vh.b[] r1 = new vh.NotificationId[]{r1}
                r8.f13567t = r5
                r8.f13569v = r4
                java.lang.Object r9 = r9.e(r1, r8)
                if (r9 != r0) goto L82
                goto L99
            L82:
                r4 = r5
            L83:
                bi.i r9 = bi.h.a()
                int r9 = r9.n1()
                uh.i r1 = r8.f13570w
                r8.f13567t = r4
                r8.f13568u = r9
                r8.f13569v = r3
                java.lang.Object r9 = r1.a(r9, r8)
                if (r9 != r0) goto L9a
            L99:
                return r0
            L9a:
                java.lang.Number r9 = (java.lang.Number) r9
                int r9 = r9.intValue()
                if (r9 <= 0) goto Lbb
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Deleted "
                r0.append(r1)
                r0.append(r9)
                java.lang.String r9 = " oldest notification ids"
                r0.append(r9)
                java.lang.String r9 = r0.toString()
                ok.q.h(r2, r9)
            Lbb:
                kotlin.Unit r9 = p001kotlin.Unit.f21539a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: eh.h0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final void a(@NotNull String notificationId) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        uh.i iVarB = f13566a.b();
        if (iVarB != null) {
            av.k.d(av.q0.a(g1.b()), null, null, new a(iVarB, notificationId, null), 3, null);
        }
    }

    public final uh.i b() {
        th.c cVar = th.c.f32459a;
        Context contextF = RobloxApplication.f();
        Intrinsics.checkNotNullExpressionValue(contextF, "getAppContext(...)");
        RobloxDatabase robloxDatabaseB = cVar.b(contextF);
        if (robloxDatabaseB != null) {
            return robloxDatabaseB.Y();
        }
        return null;
    }
}
