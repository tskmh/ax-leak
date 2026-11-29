package tj;

import androidx.core.view.inputmethod.EditorInfoCompat;
import av.g1;
import av.l0;
import av.p0;
import av.q0;
import av.z2;
import bh.z;
import com.github.luben.zstd.BuildConfig;
import com.roblox.platform.http.interfaces.NotificationsInterface;
import com.roblox.platform.util.DeviceUtils;
import gu.m;
import mv.i0;
import ok.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.functions.Function0;
import p001kotlin.jvm.functions.Function1;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.DefaultConstructorMarker;
import p001kotlin.jvm.internal.Intrinsics;
import rj.r;
import uj.PushNotificationMetadataResponse;
import uj.RegisterDeviceResponse;
import zt.o;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\\\u0010\u001a\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00152\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJR\u0010\"\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00130\u00112\u0014\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\u00130\u0011H\u0086@¢\u0006\u0004\b\"\u0010#JI\u0010$\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)JO\u0010*\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00130\u00112\u0014\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0004\b*\u0010+J/\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010.R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00100R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00101R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00103¨\u00065"}, d2 = {"Ltj/a;", BuildConfig.FLAVOR, "Lav/l0;", "ioDispatcher", "mainDispatcher", "Lcom/roblox/platform/http/interfaces/NotificationsInterface;", "notificationPlatform", "Lbh/z;", "implementations", BuildConfig.FLAVOR, "deviceName", "<init>", "(Lav/l0;Lav/l0;Lcom/roblox/platform/http/interfaces/NotificationsInterface;Lbh/z;Ljava/lang/String;)V", "token", "oldToken", BuildConfig.FLAVOR, "authorizeForPush", "Lkotlin/Function1;", "Luj/k0;", BuildConfig.FLAVOR, "onSuccess", "Lkotlin/Function0;", "onFailure", "Lsw/d;", "Lmv/i0;", "regCall", "g", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lsw/d;Leu/b;)Ljava/lang/Object;", "b", "(Lkotlin/jvm/functions/Function0;Leu/b;)Ljava/lang/Object;", "platform", "notificationId", "Luj/g0;", BuildConfig.FLAVOR, "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "f", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lrj/r$c;", "deregistrationListener", "a", "(Lrj/r$c;)V", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "c", "(Ljava/lang/String;ZLjava/lang/String;)Lsw/d;", "Lav/l0;", "Lcom/roblox/platform/http/interfaces/NotificationsInterface;", "Lbh/z;", "Ljava/lang/String;", "Lav/p0;", "Lav/p0;", "serviceScope", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final l0 mainDispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final NotificationsInterface notificationPlatform;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final z implementations;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final String deviceName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final p0 serviceScope;

    /* JADX INFO: renamed from: tj.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.pushnotification.http.PushNotificationService$deregisterCurrentDevice$1", f = "PushNotificationService.kt", l = {161}, m = "invokeSuspend", v = 1)
    public static final class C0651a extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f32484t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ r.c f32486v;

        /* JADX INFO: renamed from: tj.a$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class C0652a extends p001kotlin.jvm.internal.k implements Function0<Unit> {
            public C0652a(Object obj) {
                super(0, obj, r.c.class, "onSuccessfullyDeregistered", "onSuccessfullyDeregistered()V", 0);
            }

            public final void d() {
                ((r.c) this.receiver).a();
            }

            @Override // p001kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f21539a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0651a(r.c cVar, eu.b<? super C0651a> bVar) {
            super(2, bVar);
            this.f32486v = cVar;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return a.this.new C0651a(this.f32486v, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((C0651a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f32484t;
            if (i10 == 0) {
                o.b(obj);
                a aVar = a.this;
                C0652a c0652a = new C0652a(this.f32486v);
                this.f32484t = 1;
                if (aVar.b(c0652a, this) == objE) {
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.roblox.client.pushnotification.http.PushNotificationService", f = "PushNotificationService.kt", l = {84, 86}, m = "deregisterCurrentDeviceSuspend", v = 1)
    public static final class b extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f32487t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f32488u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f32489v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f32490w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f32492y;

        public b(eu.b<? super b> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f32490w = obj;
            this.f32492y |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return a.this.b(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.pushnotification.http.PushNotificationService$deregisterCurrentDeviceSuspend$3$1", f = "PushNotificationService.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class c extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f32493t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f32494u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0<Unit> function0, eu.b<? super c> bVar) {
            super(2, bVar);
            this.f32494u = function0;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new c(this.f32494u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((c) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f32493t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            this.f32494u.invoke();
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.pushnotification.http.PushNotificationService$makeNotificationMetadataApiCall$1", f = "PushNotificationService.kt", l = {181}, m = "invokeSuspend", v = 1)
    public static final class d extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f32495t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ String f32497v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ String f32498w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ String f32499x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ Function1<PushNotificationMetadataResponse, Unit> f32500y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final /* synthetic */ Function1<Integer, Unit> f32501z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, String str2, String str3, Function1<? super PushNotificationMetadataResponse, Unit> function1, Function1<? super Integer, Unit> function2, eu.b<? super d> bVar) {
            super(2, bVar);
            this.f32497v = str;
            this.f32498w = str2;
            this.f32499x = str3;
            this.f32500y = function1;
            this.f32501z = function2;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return a.this.new d(this.f32497v, this.f32498w, this.f32499x, this.f32500y, this.f32501z, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((d) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f32495t;
            if (i10 == 0) {
                o.b(obj);
                a aVar = a.this;
                String str = this.f32497v;
                String str2 = this.f32498w;
                String str3 = this.f32499x;
                Function1<PushNotificationMetadataResponse, Unit> function1 = this.f32500y;
                Function1<Integer, Unit> function2 = this.f32501z;
                this.f32495t = 1;
                if (aVar.e(str, str2, str3, function1, function2, this) == objE) {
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.roblox.client.pushnotification.http.PushNotificationService", f = "PushNotificationService.kt", l = {108, 116, 123}, m = "makeNotificationMetadataApiCallSuspend", v = 1)
    public static final class e extends gu.d {
        public Object A;
        public int B;
        public /* synthetic */ Object C;
        public int E;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f32502t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f32503u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f32504v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f32505w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Object f32506x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Object f32507y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public Object f32508z;

        public e(eu.b<? super e> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.C = obj;
            this.E |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return a.this.e(null, null, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.pushnotification.http.PushNotificationService$makeNotificationMetadataApiCallSuspend$3$1", f = "PushNotificationService.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class f extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f32509t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ Function1<PushNotificationMetadataResponse, Unit> f32510u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ PushNotificationMetadataResponse f32511v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super PushNotificationMetadataResponse, Unit> function1, PushNotificationMetadataResponse pushNotificationMetadataResponse, eu.b<? super f> bVar) {
            super(2, bVar);
            this.f32510u = function1;
            this.f32511v = pushNotificationMetadataResponse;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new f(this.f32510u, this.f32511v, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((f) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f32509t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            this.f32510u.invoke(this.f32511v);
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.pushnotification.http.PushNotificationService$makeNotificationMetadataApiCallSuspend$4$1", f = "PushNotificationService.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class g extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f32512t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ Function1<Integer, Unit> f32513u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Function1<? super Integer, Unit> function1, eu.b<? super g> bVar) {
            super(2, bVar);
            this.f32513u = function1;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new g(this.f32513u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((g) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f32512t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            this.f32513u.invoke(null);
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.pushnotification.http.PushNotificationService$sendNotificationTokenToRbx$1", f = "PushNotificationService.kt", l = {145}, m = "invokeSuspend", v = 1)
    public static final class h extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f32514t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ String f32516v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ String f32517w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ boolean f32518x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ Function1<RegisterDeviceResponse, Unit> f32519y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f32520z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(String str, String str2, boolean z10, Function1<? super RegisterDeviceResponse, Unit> function1, Function0<Unit> function0, eu.b<? super h> bVar) {
            super(2, bVar);
            this.f32516v = str;
            this.f32517w = str2;
            this.f32518x = z10;
            this.f32519y = function1;
            this.f32520z = function0;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return a.this.new h(this.f32516v, this.f32517w, this.f32518x, this.f32519y, this.f32520z, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((h) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f32514t;
            if (i10 == 0) {
                o.b(obj);
                a aVar = a.this;
                String str = this.f32516v;
                String str2 = this.f32517w;
                boolean z10 = this.f32518x;
                Function1<RegisterDeviceResponse, Unit> function1 = this.f32519y;
                Function0<Unit> function0 = this.f32520z;
                this.f32514t = 1;
                if (a.h(aVar, str, str2, z10, function1, function0, null, this, 32, null) == objE) {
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.roblox.client.pushnotification.http.PushNotificationService", f = "PushNotificationService.kt", l = {60, 68, 71, 75}, m = "sendNotificationTokenToRbxSuspend", v = 1)
    public static final class i extends gu.d {
        public Object A;
        public boolean B;
        public int C;
        public /* synthetic */ Object D;
        public int F;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f32521t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f32522u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f32523v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f32524w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Object f32525x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Object f32526y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public Object f32527z;

        public i(eu.b<? super i> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.D = obj;
            this.F |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return a.this.g(null, null, false, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.pushnotification.http.PushNotificationService$sendNotificationTokenToRbxSuspend$3$1", f = "PushNotificationService.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class j extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f32528t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ Function1<RegisterDeviceResponse, Unit> f32529u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ RegisterDeviceResponse f32530v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super RegisterDeviceResponse, Unit> function1, RegisterDeviceResponse registerDeviceResponse, eu.b<? super j> bVar) {
            super(2, bVar);
            this.f32529u = function1;
            this.f32530v = registerDeviceResponse;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new j(this.f32529u, this.f32530v, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((j) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f32528t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            this.f32529u.invoke(this.f32530v);
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.pushnotification.http.PushNotificationService$sendNotificationTokenToRbxSuspend$3$2", f = "PushNotificationService.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class k extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f32531t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f32532u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Function0<Unit> function0, eu.b<? super k> bVar) {
            super(2, bVar);
            this.f32532u = function0;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new k(this.f32532u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((k) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f32531t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            this.f32532u.invoke();
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.pushnotification.http.PushNotificationService$sendNotificationTokenToRbxSuspend$4$1", f = "PushNotificationService.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class l extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f32533t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f32534u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Function0<Unit> function0, eu.b<? super l> bVar) {
            super(2, bVar);
            this.f32534u = function0;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new l(this.f32534u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((l) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f32533t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            this.f32534u.invoke();
            return Unit.f21539a;
        }
    }

    public a() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object h(a aVar, String str, String str2, boolean z10, Function1 function1, Function0 function0, sw.d dVar, eu.b bVar, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            dVar = aVar.c(str, z10, str2);
        }
        return aVar.g(str, str2, z10, function1, function0, dVar, bVar);
    }

    public final void a(@NotNull r.c deregistrationListener) {
        Intrinsics.checkNotNullParameter(deregistrationListener, "deregistrationListener");
        av.k.d(this.serviceScope, null, null, new C0651a(deregistrationListener, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
    
        if (av.i.g(r2, r5, r0) == r1) goto L35;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00c0, please report this as an issue */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(@org.jetbrains.annotations.NotNull p001kotlin.jvm.functions.Function0<p001kotlin.Unit> r8, @org.jetbrains.annotations.NotNull eu.b<? super p001kotlin.Unit> r9) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tj.a.b(kotlin.jvm.functions.Function0, eu.b):java.lang.Object");
    }

    public final sw.d<i0> c(String token, boolean authorizeForPush, String oldToken) {
        kl.d dVar = new kl.d(token, authorizeForPush, oldToken, this.deviceName);
        sw.d<i0> dVarN = this.implementations.n(dVar);
        if (dVarN == null) {
            return t.g() ? this.notificationPlatform.registerPushAmazon(dVar) : this.notificationPlatform.registerPushAndroid(dVar);
        }
        return dVarN;
    }

    public final void d(@NotNull String platform, @NotNull String token, @NotNull String notificationId, @NotNull Function1<? super PushNotificationMetadataResponse, Unit> onSuccess, @NotNull Function1<? super Integer, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        av.k.d(this.serviceScope, null, null, new d(platform, token, notificationId, onSuccess, onFailure, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x011a A[Catch: all -> 0x016c, TryCatch #5 {all -> 0x016c, blocks: (B:50:0x0110, B:52:0x011a, B:57:0x016f), top: B:80:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x016a  */
    /* JADX WARN: Code duplicated, block: B:57:0x016f A[Catch: all -> 0x016c, TRY_LEAVE, TryCatch #5 {all -> 0x016c, blocks: (B:50:0x0110, B:52:0x011a, B:57:0x016f), top: B:80:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x018e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0198  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01ea, code lost:
    
        if (av.i.g(r5, r7, r2) == r3) goto L67;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x0198, please report this as an issue */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.NotNull java.lang.String r19, @org.jetbrains.annotations.NotNull p001kotlin.jvm.functions.Function1<? super uj.PushNotificationMetadataResponse, p001kotlin.Unit> r20, @org.jetbrains.annotations.NotNull p001kotlin.jvm.functions.Function1<? super java.lang.Integer, p001kotlin.Unit> r21, @org.jetbrains.annotations.NotNull eu.b<? super p001kotlin.Unit> r22) {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tj.a.e(java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, eu.b):java.lang.Object");
    }

    public final void f(@NotNull String token, @Nullable String oldToken, boolean authorizeForPush, @NotNull Function1<? super RegisterDeviceResponse, Unit> onSuccess, @NotNull Function0<Unit> onFailure) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        av.k.d(this.serviceScope, null, null, new h(token, oldToken, authorizeForPush, onSuccess, onFailure, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0131 A[Catch: all -> 0x018c, TryCatch #8 {all -> 0x018c, blocks: (B:60:0x0127, B:62:0x0131, B:68:0x0193), top: B:99:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0184  */
    /* JADX WARN: Code duplicated, block: B:65:0x0186  */
    /* JADX WARN: Code duplicated, block: B:68:0x0193 A[Catch: all -> 0x018c, TRY_LEAVE, TryCatch #8 {all -> 0x018c, blocks: (B:60:0x0127, B:62:0x0131, B:68:0x0193), top: B:99:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:98:0x022f A[ExcSplitCross -> B:79:0x022f, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x022d, code lost:
    
        if (av.i.g(r5, r7, r2) == r3) goto L79;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(@org.jetbrains.annotations.NotNull java.lang.String r19, @org.jetbrains.annotations.Nullable java.lang.String r20, boolean r21, @org.jetbrains.annotations.NotNull p001kotlin.jvm.functions.Function1<? super uj.RegisterDeviceResponse, p001kotlin.Unit> r22, @org.jetbrains.annotations.NotNull p001kotlin.jvm.functions.Function0<p001kotlin.Unit> r23, @org.jetbrains.annotations.NotNull sw.d<mv.i0> r24, @org.jetbrains.annotations.NotNull eu.b<? super p001kotlin.Unit> r25) {
        /*
            Method dump skipped, instruction units count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tj.a.g(java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, sw.d, eu.b):java.lang.Object");
    }

    public a(@NotNull l0 ioDispatcher, @NotNull l0 mainDispatcher, @NotNull NotificationsInterface notificationPlatform, @NotNull z implementations, @NotNull String deviceName) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(notificationPlatform, "notificationPlatform");
        Intrinsics.checkNotNullParameter(implementations, "implementations");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.mainDispatcher = mainDispatcher;
        this.notificationPlatform = notificationPlatform;
        this.implementations = implementations;
        this.deviceName = deviceName;
        this.serviceScope = q0.a(z2.b(null, 1, null).plus(ioDispatcher));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ a(l0 l0Var, l0 l0Var2, NotificationsInterface notificationsInterface, z zVar, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        l0Var = (i10 & 1) != 0 ? g1.b() : l0Var;
        l0Var2 = (i10 & 2) != 0 ? g1.c() : l0Var2;
        if ((i10 & 4) != 0) {
            notificationsInterface = cl.g.d().g();
            Intrinsics.checkNotNullExpressionValue(notificationsInterface, "notifications(...)");
        }
        if ((i10 & 8) != 0) {
            zVar = z.h();
            Intrinsics.checkNotNullExpressionValue(zVar, "getInstance(...)");
        }
        if ((i10 & 16) != 0) {
            str = DeviceUtils.getDeviceName(false);
            Intrinsics.checkNotNullExpressionValue(str, "getDeviceName(...)");
        }
        String str2 = str;
        this(l0Var, l0Var2, notificationsInterface, zVar, str2);
    }
}
