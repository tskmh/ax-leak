package com.roblox.protocols.calling;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.Keep;
import androidx.core.app.FrameMetricsAggregator;
import androidx.core.app.NotificationCompat;
import av.d2;
import av.g1;
import av.g3;
import av.h2;
import av.k;
import av.p0;
import av.q0;
import av.w0;
import av.z0;
import av.z2;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.calling.CallingHandler;
import com.roblox.protocols.callingplatforminterface.generated.CallingState;
import com.roblox.protocols.callingplatforminterface.generated.CallingStatus;
import com.roblox.protocols.callingplatforminterface.generated.ICallingCoreListener;
import com.roblox.protocols.callingplatforminterface.generated.IPlatformCalling;
import dv.i;
import gu.l;
import gu.m;
import ok.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.functions.Function0;
import p001kotlin.jvm.functions.Function1;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.Intrinsics;
import p001kotlin.text.StringsKt;
import pu.n;
import rj.b0;
import ul.ActiveCall;
import ul.j;
import ul.n0;
import zt.o;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Keep
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0013\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\u000bJ+\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u000bJ\u001f\u0010\u001f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u0014J\u001d\u0010\"\u001a\u00020\t2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0 H\u0002¢\u0006\u0004\b\"\u0010#J'\u0010(\u001a\u00020\t2\b\b\u0002\u0010%\u001a\u00020$2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0 H\u0002¢\u0006\u0004\b&\u0010'J:\u00102\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020)2\u001e\u0010/\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010-0,\u0012\u0006\u0012\u0004\u0018\u00010.0+H\u0081@¢\u0006\u0004\b0\u00101J\u001f\u00107\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u00104\u001a\u000203H\u0001¢\u0006\u0004\b5\u00106J\u0017\u0010:\u001a\u00020\t2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010@\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010=\u001a\u00020<H\u0000¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\bA\u0010\u001aJ\u0017\u0010C\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0000¢\u0006\u0004\bB\u0010\u001aJ\u0017\u0010E\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0000¢\u0006\u0004\bD\u0010\u001aJ!\u0010I\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r2\b\u0010F\u001a\u0004\u0018\u00010-H\u0001¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0000¢\u0006\u0004\bJ\u0010\u001aJ\u0017\u0010M\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0000¢\u0006\u0004\bL\u0010\u001aJ\u0017\u0010O\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0000¢\u0006\u0004\bN\u0010\u001aJ\u000f\u0010Q\u001a\u00020\tH\u0001¢\u0006\u0004\bP\u0010\u0003R\u0014\u0010R\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010T\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bT\u0010SR\u0014\u0010U\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bU\u0010SR \u0010V\u001a\u00020$8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bV\u0010W\u0012\u0004\bZ\u0010\u0003\u001a\u0004\bX\u0010YR\u0014\u0010[\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u001b\u0010e\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001b\u0010h\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010b\u001a\u0004\bg\u0010dR\u0018\u0010j\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR6\u0010l\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010^0+8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bl\u0010m\u0012\u0004\br\u0010\u0003\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qRN\u0010u\u001a(\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020t\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0004\u0012\u00020\t0+\u0012\u0004\u0012\u00020\t0s8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bu\u0010v\u0012\u0004\b{\u0010\u0003\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR0\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0000@\u0000X\u0081\u000e¢\u0006\u001a\n\u0004\b|\u0010}\u0012\u0005\b\u0081\u0001\u0010\u0003\u001a\u0004\b~\u0010\u007f\"\u0005\b\u0080\u0001\u0010#R(\u0010\u0082\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\b\u0084\u0001\u0010\u0006\"\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u0087\u0001"}, d2 = {"Lcom/roblox/protocols/calling/CallingHandler;", "Lcom/roblox/protocols/callingplatforminterface/generated/IPlatformCalling;", "<init>", "()V", BuildConfig.FLAVOR, "isCallingEnabled", "()Z", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "setup", "(Landroid/content/Context;)V", "setupAsync", BuildConfig.FLAVOR, "callData", "callerName", "onIncomingCallPush", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "callId", "ring", "(Landroid/content/Context;Ljava/lang/String;)V", BuildConfig.FLAVOR, "record", "onTelecomTimeout", "(Ljava/lang/String;I)V", "alertIfReady", "(Ljava/lang/String;)V", "startOngoingCall", "cause", "endCall", "followCalls", "loadAvatar", "Lkotlin/Function0;", "block", "onMainThread", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/time/a;", "after", "postToMain-VtjQ1oo", "(JLkotlin/jvm/functions/Function0;)V", "postToMain", "Lav/p0;", "scope", "Lkotlin/Function1;", "Leu/b;", "Landroid/graphics/Bitmap;", BuildConfig.FLAVOR, "load", "loadAvatarWithTimeout$NativeShell_googleProdRelease", "(Lav/p0;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "loadAvatarWithTimeout", "Lcom/roblox/protocols/calling/b;", NotificationCompat.CATEGORY_CALL, "forwardIncomingCallToEngine$NativeShell_googleProdRelease", "(Landroid/content/Context;Lcom/roblox/protocols/calling/b;)V", "forwardIncomingCallToEngine", "Lcom/roblox/protocols/callingplatforminterface/generated/CallingState;", "state", "onCallingStateChange", "(Lcom/roblox/protocols/callingplatforminterface/generated/CallingState;)V", "Lcom/roblox/protocols/callingplatforminterface/generated/CallingStatus;", NotificationCompat.CATEGORY_STATUS, "onCallingStatus$NativeShell_googleProdRelease", "(Ljava/lang/String;Lcom/roblox/protocols/callingplatforminterface/generated/CallingStatus;)V", "onCallingStatus", "onCallingRemoved", "showRing$NativeShell_googleProdRelease", "showRing", "onTelecomRefused$NativeShell_googleProdRelease", "onTelecomRefused", "avatar", "onAvatarLoaded$NativeShell_googleProdRelease", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "onAvatarLoaded", "answerCall$NativeShell_googleProdRelease", "answerCall", "declineCall$NativeShell_googleProdRelease", "declineCall", "failCall$NativeShell_googleProdRelease", "failCall", "resetForTest$NativeShell_googleProdRelease", "resetForTest", "TAG", "Ljava/lang/String;", "END_REASON_USER", "END_REASON_FAILED", "AVATAR_TIMEOUT", "J", "getAVATAR_TIMEOUT-UwyO8pc$NativeShell_googleProdRelease", "()J", "getAVATAR_TIMEOUT-UwyO8pc$NativeShell_googleProdRelease$annotations", "TELECOM_TIMEOUT", "appContext", "Landroid/content/Context;", "Lcom/roblox/protocols/callingplatforminterface/generated/ICallingCoreListener;", "coreListener", "Lcom/roblox/protocols/callingplatforminterface/generated/ICallingCoreListener;", "mainScope$delegate", "Lzt/h;", "getMainScope", "()Lav/p0;", "mainScope", "ioScope$delegate", "getIoScope", "ioScope", "Lav/d2;", "surfaces", "Lav/d2;", "coreListenerFactory", "Lkotlin/jvm/functions/Function1;", "getCoreListenerFactory$NativeShell_googleProdRelease", "()Lkotlin/jvm/functions/Function1;", "setCoreListenerFactory$NativeShell_googleProdRelease", "(Lkotlin/jvm/functions/Function1;)V", "getCoreListenerFactory$NativeShell_googleProdRelease$annotations", "Lkotlin/Function3;", BuildConfig.FLAVOR, "fetchAvatar", "Lpu/n;", "getFetchAvatar$NativeShell_googleProdRelease", "()Lpu/n;", "setFetchAvatar$NativeShell_googleProdRelease", "(Lpu/n;)V", "getFetchAvatar$NativeShell_googleProdRelease$annotations", "engineFlagsLoaded", "Lkotlin/jvm/functions/Function0;", "getEngineFlagsLoaded$NativeShell_googleProdRelease", "()Lkotlin/jvm/functions/Function0;", "setEngineFlagsLoaded$NativeShell_googleProdRelease", "getEngineFlagsLoaded$NativeShell_googleProdRelease$annotations", "debugForceCallingEnabled", "Z", "getDebugForceCallingEnabled", "setDebugForceCallingEnabled", "(Z)V", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CallingHandler extends IPlatformCalling {
    private static final long AVATAR_TIMEOUT;

    @NotNull
    private static final String END_REASON_FAILED = "NativeTransitFailure";

    @NotNull
    private static final String END_REASON_USER = "NativeEndAction";

    @NotNull
    public static final CallingHandler INSTANCE = new CallingHandler();

    @NotNull
    private static final String TAG = "CallingHandler";
    private static final long TELECOM_TIMEOUT;

    @Nullable
    private static volatile Context appContext;

    @Nullable
    private static volatile ICallingCoreListener coreListener;

    @NotNull
    private static Function1<? super IPlatformCalling, ? extends ICallingCoreListener> coreListenerFactory;
    private static volatile boolean debugForceCallingEnabled;

    @NotNull
    private static Function0<Boolean> engineFlagsLoaded;

    @NotNull
    private static n<? super Context, ? super Long, ? super Function1<? super Bitmap, Unit>, Unit> fetchAvatar;

    /* JADX INFO: renamed from: ioScope$delegate, reason: from kotlin metadata */
    @NotNull
    private static final zt.h ioScope;

    /* JADX INFO: renamed from: mainScope$delegate, reason: from kotlin metadata */
    @NotNull
    private static final zt.h mainScope;

    @Nullable
    private static d2 surfaces;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9702a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[CallingStatus.values().length];
            try {
                iArr[CallingStatus.RINGING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallingStatus.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CallingStatus.CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CallingStatus.MISSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CallingStatus.DECLINED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CallingStatus.CANCELED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CallingStatus.ENDED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CallingStatus.SUPPRESSED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CallingStatus.FAILED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CallingStatus.ANSWERED_ELSEWHERE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[CallingStatus.DIALING_ELSEWHERE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[CallingStatus.DECLINED_ELSEWHERE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[CallingStatus.MISSED_ELSEWHERE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[CallingStatus.CANCELED_ELSEWHERE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            f9702a = iArr;
            int[] iArr2 = new int[com.roblox.protocols.calling.a.EnumC0160a.values().length];
            try {
                iArr2[com.roblox.protocols.calling.a.EnumC0160a.WAITING.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[com.roblox.protocols.calling.a.EnumC0160a.REFUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[com.roblox.protocols.calling.a.EnumC0160a.UNAVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            b = iArr2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.protocols.calling.CallingHandler$fetchAvatar$1$1", f = "CallingHandler.kt", l = {69}, m = "invokeSuspend", v = 1)
    public static final class b extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f9703t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f9704u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ Function1<Bitmap, Unit> f9705v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ Context f9706w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ long f9707x;

        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @gu.f(c = "com.roblox.protocols.calling.CallingHandler$fetchAvatar$1$1$1", f = "CallingHandler.kt", l = {69}, m = "invokeSuspend", v = 1)
        public static final class a extends m implements Function1<eu.b<? super Bitmap>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f9708t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ Context f9709u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ long f9710v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, long j10, eu.b<? super a> bVar) {
                super(1, bVar);
                this.f9709u = context;
                this.f9710v = j10;
            }

            @Override // gu.a
            public final eu.b<Unit> create(eu.b<?> bVar) {
                return new a(this.f9709u, this.f9710v, bVar);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                Object objE = fu.c.e();
                int i10 = this.f9708t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o.b(obj);
                    return obj;
                }
                o.b(obj);
                b0 b0Var = b0.f30772a;
                Context context = this.f9709u;
                long j10 = this.f9710v;
                this.f9708t = 1;
                Object objD = b0Var.d(context, j10, this);
                return objD == objE ? objE : objD;
            }

            @Override // p001kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(eu.b<? super Bitmap> bVar) {
                return ((a) create(bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super Bitmap, Unit> function1, Context context, long j10, eu.b<? super b> bVar) {
            super(2, bVar);
            this.f9705v = function1;
            this.f9706w = context;
            this.f9707x = j10;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new b(this.f9705v, this.f9706w, this.f9707x, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((b) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            Object objE = fu.c.e();
            int i10 = this.f9704u;
            if (i10 == 0) {
                o.b(obj);
                Function1<Bitmap, Unit> function2 = this.f9705v;
                CallingHandler callingHandler = CallingHandler.INSTANCE;
                p0 ioScope = callingHandler.getIoScope();
                a aVar = new a(this.f9706w, this.f9707x, null);
                this.f9703t = function2;
                this.f9704u = 1;
                Object objLoadAvatarWithTimeout$NativeShell_googleProdRelease = callingHandler.loadAvatarWithTimeout$NativeShell_googleProdRelease(ioScope, aVar, this);
                if (objLoadAvatarWithTimeout$NativeShell_googleProdRelease == objE) {
                    return objE;
                }
                function1 = function2;
                obj = objLoadAvatarWithTimeout$NativeShell_googleProdRelease;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function1 = (Function1) this.f9703t;
                o.b(obj);
            }
            function1.invoke(obj);
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.protocols.calling.CallingHandler$followCalls$1", f = "CallingHandler.kt", l = {278}, m = "invokeSuspend", v = 1)
    public static final class c extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f9711t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ Context f9712u;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a<T> implements i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Context f9713a;

            public a(Context context) {
                this.f9713a = context;
            }

            @Override // dv.i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(ActiveCall activeCall, eu.b<? super Unit> bVar) {
                ul.i.f33565a.j(this.f9713a, activeCall);
                com.roblox.protocols.calling.a.f9728a.i(activeCall);
                if (activeCall.n()) {
                    ul.d.f33530a.e(activeCall.getCallId());
                }
                return Unit.f21539a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, eu.b<? super c> bVar) {
            super(2, bVar);
            this.f9712u = context;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new c(this.f9712u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((c) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f9711t;
            if (i10 == 0) {
                o.b(obj);
                dv.h<ActiveCall> hVarI = ul.d.f33530a.i();
                a aVar = new a(this.f9712u);
                this.f9711t = 1;
                if (hVarI.collect(aVar, this) == objE) {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lav/p0;)Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.protocols.calling.CallingHandler$loadAvatarWithTimeout$2", f = "CallingHandler.kt", l = {79}, m = "invokeSuspend", v = 1)
    public static final class d extends m implements Function2<p0, eu.b<? super Bitmap>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f9714t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ w0<Bitmap> f9715u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(w0<Bitmap> w0Var, eu.b<? super d> bVar) {
            super(2, bVar);
            this.f9715u = w0Var;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new d(this.f9715u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Bitmap> bVar) {
            return ((d) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f9714t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
                return obj;
            }
            o.b(obj);
            w0<Bitmap> w0Var = this.f9715u;
            this.f9714t = 1;
            Object objY = w0Var.y(this);
            return objY == objE ? objE : objY;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lav/p0;)Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.protocols.calling.CallingHandler$loadAvatarWithTimeout$avatar$1", f = "CallingHandler.kt", l = {78}, m = "invokeSuspend", v = 1)
    public static final class e extends m implements Function2<p0, eu.b<? super Bitmap>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f9716t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f9717u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f9718v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f9719w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ Function1<eu.b<? super Bitmap>, Object> f9720x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super eu.b<? super Bitmap>, ? extends Object> function1, eu.b<? super e> bVar) {
            super(2, bVar);
            this.f9720x = function1;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            e eVar = new e(this.f9720x, bVar);
            eVar.f9719w = obj;
            return eVar;
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Bitmap> bVar) {
            return ((e) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            p0 p0Var = (p0) this.f9719w;
            Object objE = fu.c.e();
            int i10 = this.f9718v;
            try {
                if (i10 == 0) {
                    o.b(obj);
                    Function1<eu.b<? super Bitmap>, Object> function1 = this.f9720x;
                    zt.n.Companion companion = zt.n.INSTANCE;
                    this.f9719w = l.a(p0Var);
                    this.f9716t = l.a(p0Var);
                    this.f9717u = 0;
                    this.f9718v = 1;
                    obj = function1.invoke(this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o.b(obj);
                }
                objB = zt.n.b((Bitmap) obj);
            } catch (Throwable th2) {
                zt.n.Companion companion2 = zt.n.INSTANCE;
                objB = zt.n.b(o.a(th2));
            }
            if (zt.n.g(objB)) {
                return null;
            }
            return objB;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.protocols.calling.CallingHandler$onMainThread$1", f = "CallingHandler.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class f extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f9721t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f9722u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0<Unit> function0, eu.b<? super f> bVar) {
            super(2, bVar);
            this.f9722u = function0;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new f(this.f9722u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((f) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f9721t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            this.f9722u.invoke();
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.protocols.calling.CallingHandler$postToMain$1", f = "CallingHandler.kt", l = {335}, m = "invokeSuspend", v = 1)
    public static final class g extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f9723t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ long f9724u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f9725v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j10, Function0<Unit> function0, eu.b<? super g> bVar) {
            super(2, bVar);
            this.f9724u = j10;
            this.f9725v = function0;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new g(this.f9724u, this.f9725v, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((g) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f9723t;
            if (i10 == 0) {
                o.b(obj);
                long j10 = this.f9724u;
                this.f9723t = 1;
                if (z0.c(j10, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
            }
            this.f9725v.invoke();
            return Unit.f21539a;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.protocols.calling.CallingHandler$setupAsync$1", f = "CallingHandler.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class h extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f9726t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ Context f9727u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context, eu.b<? super h> bVar) {
            super(2, bVar);
            this.f9727u = context;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new h(this.f9727u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((h) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f9726t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            Context context = this.f9727u;
            Intrinsics.checkNotNull(context);
            CallingHandler.setup(context);
            return Unit.f21539a;
        }
    }

    static {
        p001kotlin.time.a.Companion c0411a = p001kotlin.time.a.INSTANCE;
        zu.b bVar = zu.b.SECONDS;
        AVATAR_TIMEOUT = p001kotlin.time.b.p(2, bVar);
        TELECOM_TIMEOUT = p001kotlin.time.b.p(5, bVar);
        mainScope = zt.i.a(new Function0() { // from class: ul.v
            @Override // p001kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CallingHandler.mainScope_delegate$lambda$0();
            }
        });
        ioScope = zt.i.a(new Function0() { // from class: ul.w
            @Override // p001kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CallingHandler.ioScope_delegate$lambda$0();
            }
        });
        coreListenerFactory = new Function1() { // from class: ul.x
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.coreListenerFactory$lambda$0((IPlatformCalling) obj);
            }
        };
        fetchAvatar = new n() { // from class: ul.z
            @Override // pu.n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CallingHandler.fetchAvatar$lambda$0((Context) obj, ((Long) obj2).longValue(), (Function1) obj3);
            }
        };
        engineFlagsLoaded = new Function0() { // from class: ul.a0
            @Override // p001kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(com.roblox.client.startup.a.m());
            }
        };
        debugForceCallingEnabled = true;
    }

    private CallingHandler() {
    }

    private final void alertIfReady(String callId) {
        ul.d.f33530a.n(callId, new Function1() { // from class: ul.g0
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CallingHandler.alertIfReady$lambda$0((ActiveCall) obj));
            }
        }, new Function1() { // from class: ul.h0
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.alertIfReady$lambda$1((ActiveCall) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean alertIfReady$lambda$0(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m(n0.WAITING_FOR_AVATAR) && it.getAvatarLoad() == ul.e.DONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall alertIfReady$lambda$1(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.b(it, null, 0, 0, null, null, null, n0.ALERTING, 0, null, null, 959, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ICallingCoreListener coreListenerFactory$lambda$0(IPlatformCalling it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ICallingCoreListener.setPlatformImpl(it);
    }

    private final void endCall(String callId, final int cause) {
        ul.d.f33530a.f(callId, new Function1() { // from class: ul.f0
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.endCall$lambda$0(cause, (ActiveCall) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall endCall$lambda$0(int i10, ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.b(it, null, 0, 0, null, null, (i10 != 5 || it.getPhase() == j.ONGOING) ? j.ENDED : j.MISSED, null, i10, null, null, 863, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchAvatar$lambda$0(Context context, long j10, Function1 onResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        k.d(INSTANCE.getIoScope(), null, null, new b(onResult, context, j10, null), 3, null);
        return Unit.f21539a;
    }

    private final void followCalls(Context context) {
        d2 d2Var = surfaces;
        if (d2Var == null || !d2Var.b()) {
            surfaces = k.d(getMainScope(), null, null, new c(context, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: getAVATAR_TIMEOUT-UwyO8pc$NativeShell_googleProdRelease$annotations, reason: not valid java name */
    public static /* synthetic */ void m71x38eccc24() {
    }

    public static /* synthetic */ void getCoreListenerFactory$NativeShell_googleProdRelease$annotations() {
    }

    public static /* synthetic */ void getEngineFlagsLoaded$NativeShell_googleProdRelease$annotations() {
    }

    public static /* synthetic */ void getFetchAvatar$NativeShell_googleProdRelease$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p0 getIoScope() {
        return (p0) ioScope.getValue();
    }

    private final p0 getMainScope() {
        return (p0) mainScope.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p0 ioScope_delegate$lambda$0() {
        return q0.a(z2.b(null, 1, null).plus(g1.b()));
    }

    @Keep
    public static final boolean isCallingEnabled() {
        return false;
    }

    private final void loadAvatar(Context context, final String callId) {
        Long callerUserId;
        ActiveCall activeCallN = ul.d.f33530a.n(callId, new Function1() { // from class: ul.i0
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CallingHandler.loadAvatar$lambda$0((ActiveCall) obj));
            }
        }, new Function1() { // from class: ul.j0
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.loadAvatar$lambda$1((ActiveCall) obj);
            }
        });
        if (activeCallN == null || (callerUserId = activeCallN.getCallerUserId()) == null) {
            return;
        }
        fetchAvatar.invoke(context, callerUserId, new Function1() { // from class: ul.o
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.loadAvatar$lambda$2(callId, (Bitmap) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean loadAvatar$lambda$0(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getAvatarLoad() == ul.e.NOT_STARTED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall loadAvatar$lambda$1(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.b(it, null, 0, 0, null, null, null, null, 0, null, it.getCallerUserId() != null ? ul.e.LOADING : ul.e.DONE, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadAvatar$lambda$2(final String str, final Bitmap bitmap) {
        INSTANCE.onMainThread(new Function0() { // from class: ul.b0
            @Override // p001kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CallingHandler.loadAvatar$lambda$2$0(str, bitmap);
            }
        });
        return Unit.f21539a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadAvatar$lambda$2$0(String str, Bitmap bitmap) {
        INSTANCE.onAvatarLoaded$NativeShell_googleProdRelease(str, bitmap);
        return Unit.f21539a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p0 mainScope_delegate$lambda$0() {
        return q0.a(z2.b(null, 1, null).plus(g1.c().getImmediate()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall onAvatarLoaded$lambda$0(Bitmap bitmap, ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.b(it, null, 0, 0, null, null, null, null, 0, bitmap, ul.e.DONE, 255, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCallingRemoved$lambda$0(String str) {
        INSTANCE.endCall(str, 2);
        return Unit.f21539a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCallingStatus$lambda$0(CallingStatus callingStatus, String str) {
        Context context = appContext;
        if (context == null) {
            return Unit.f21539a;
        }
        switch (a.f9702a[callingStatus.ordinal()]) {
            case 1:
                INSTANCE.ring(context, ul.d.f33530a.j(str).getCallId());
                break;
            case 2:
            case 3:
                INSTANCE.startOngoingCall(ul.d.f33530a.j(str).getCallId());
                break;
            case 4:
                INSTANCE.endCall(str, 5);
                break;
            case 5:
                INSTANCE.endCall(str, 6);
                break;
            case 6:
                INSTANCE.endCall(str, 4);
                break;
            case 7:
            case 8:
            case 9:
                INSTANCE.endCall(str, 3);
                break;
            case 10:
            case 11:
                INSTANCE.endCall(str, 11);
                break;
            case 12:
                INSTANCE.endCall(str, 6);
                break;
            case 13:
            case 14:
                INSTANCE.endCall(str, 4);
                break;
        }
        return Unit.f21539a;
    }

    public static final void onIncomingCallPush(@NotNull Context context, @Nullable String callData, @Nullable String callerName) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isCallingEnabled()) {
            q.h(TAG, "calling is off; dropping call push");
            return;
        }
        IncomingCall bVarB = callData != null ? IncomingCall.INSTANCE.b(StringsKt.n1(callData).toString(), callerName) : null;
        if (bVarB == null) {
            q.e(TAG, "call push has no callId; dropping");
        } else if (engineFlagsLoaded.invoke().booleanValue()) {
            INSTANCE.forwardIncomingCallToEngine$NativeShell_googleProdRelease(context, bVarB);
        } else {
            q.k(TAG, "engine flags not loaded; dropping call push");
        }
    }

    private final void onMainThread(Function0<Unit> block) {
        k.d(getMainScope(), null, null, new f(block, null), 3, null);
    }

    private final void onTelecomTimeout(String callId, int record) {
        ActiveCall activeCallH = ul.d.f33530a.h(callId);
        if (activeCallH == null) {
            q.h(TAG, "Telecom timeout: " + callId + " is gone");
            return;
        }
        if (activeCallH.getRecord() != record) {
            q.h(TAG, "Telecom timeout: " + callId + " was placed again since");
            return;
        }
        if (!activeCallH.m(n0.WAITING_FOR_TELECOM)) {
            q.h(TAG, "Telecom timeout: " + callId + " is past waiting for Telecom");
            return;
        }
        com.roblox.protocols.calling.a aVar = com.roblox.protocols.calling.a.f9728a;
        if (aVar.d(callId)) {
            q.h(TAG, "Telecom timeout: Telecom has " + callId + "'s connection; leaving it on Telecom");
            return;
        }
        q.k(TAG, "Telecom didn't ask for " + callId + "'s ring; ringing it app-managed");
        aVar.a(callId);
        showRing$NativeShell_googleProdRelease(callId);
    }

    /* JADX INFO: renamed from: postToMain-VtjQ1oo, reason: not valid java name */
    private final void m72postToMainVtjQ1oo(long after, Function0<Unit> block) {
        k.d(getMainScope(), g1.c(), null, new g(after, block, null), 2, null);
    }

    /* JADX INFO: renamed from: postToMain-VtjQ1oo$default, reason: not valid java name */
    public static /* synthetic */ void m73postToMainVtjQ1oo$default(CallingHandler callingHandler, long j10, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = p001kotlin.time.a.INSTANCE.b();
        }
        callingHandler.m72postToMainVtjQ1oo(j10, function0);
    }

    private final void ring(Context context, final String callId) {
        final ActiveCall activeCallN = ul.d.f33530a.n(callId, new Function1() { // from class: ul.p
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CallingHandler.ring$lambda$0((ActiveCall) obj));
            }
        }, new Function1() { // from class: ul.q
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.ring$lambda$1((ActiveCall) obj);
            }
        });
        if (activeCallN == null) {
            return;
        }
        loadAvatar(context, callId);
        int i10 = a.b[com.roblox.protocols.calling.a.f9728a.g(context, activeCallN).ordinal()];
        if (i10 == 1) {
            m72postToMainVtjQ1oo(TELECOM_TIMEOUT, new Function0() { // from class: ul.r
                @Override // p001kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallingHandler.ring$lambda$2(callId, activeCallN);
                }
            });
        } else if (i10 == 2) {
            m73postToMainVtjQ1oo$default(this, 0L, new Function0() { // from class: ul.s
                @Override // p001kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallingHandler.ring$lambda$3(callId);
                }
            }, 1, null);
        } else {
            if (i10 != 3) {
                throw new zt.l();
            }
            showRing$NativeShell_googleProdRelease(callId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ring$lambda$0(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m(n0.WAITING_FOR_TURN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall ring$lambda$1(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.b(it, null, 0, 0, null, null, null, n0.WAITING_FOR_TELECOM, 0, null, null, 959, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ring$lambda$2(String str, ActiveCall activeCall) {
        INSTANCE.onTelecomTimeout(str, activeCall.getRecord());
        return Unit.f21539a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ring$lambda$3(String str) {
        INSTANCE.failCall$NativeShell_googleProdRelease(str);
        return Unit.f21539a;
    }

    public static final synchronized void setup(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isCallingEnabled()) {
            Context applicationContext = context.getApplicationContext();
            appContext = applicationContext;
            ul.i iVar = ul.i.f33565a;
            Intrinsics.checkNotNull(applicationContext);
            iVar.d(applicationContext);
            com.roblox.protocols.calling.a.f9728a.h(applicationContext);
            CallingHandler callingHandler = INSTANCE;
            callingHandler.followCalls(applicationContext);
            if (coreListener == null) {
                coreListener = coreListenerFactory.invoke(callingHandler);
            }
        }
    }

    public static final void setupAsync(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        k.d(INSTANCE.getIoScope(), null, null, new h(context.getApplicationContext(), null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showRing$lambda$0(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m(n0.WAITING_FOR_TELECOM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall showRing$lambda$1(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.b(it, null, 0, 0, null, null, null, n0.WAITING_FOR_AVATAR, 0, null, null, 959, null);
    }

    private final void startOngoingCall(String callId) {
        ul.d.f33530a.n(callId, new Function1() { // from class: ul.c0
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CallingHandler.startOngoingCall$lambda$0((ActiveCall) obj));
            }
        }, new Function1() { // from class: ul.d0
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.startOngoingCall$lambda$1((ActiveCall) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startOngoingCall$lambda$0(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPhase() == j.RINGING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall startOngoingCall$lambda$1(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.b(it, null, 0, 0, null, null, j.ONGOING, null, 0, null, null, 991, null);
    }

    public final void answerCall$NativeShell_googleProdRelease(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        ICallingCoreListener iCallingCoreListener = coreListener;
        if (iCallingCoreListener == null) {
            return;
        }
        iCallingCoreListener.answerIncomingCall(callId);
        startOngoingCall(callId);
    }

    public final void declineCall$NativeShell_googleProdRelease(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        ICallingCoreListener iCallingCoreListener = coreListener;
        if (iCallingCoreListener != null) {
            iCallingCoreListener.endCall(callId, END_REASON_USER);
        }
    }

    public final void failCall$NativeShell_googleProdRelease(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        endCall(callId, 1);
        ICallingCoreListener iCallingCoreListener = coreListener;
        if (iCallingCoreListener == null) {
            return;
        }
        q.k(TAG, "failCall(" + callId + "): reporting FAILED to the engine");
        iCallingCoreListener.endCall(callId, END_REASON_FAILED);
    }

    public final void forwardIncomingCallToEngine$NativeShell_googleProdRelease(@NotNull Context context, @NotNull IncomingCall call) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(call, "call");
        setup(context);
        ICallingCoreListener iCallingCoreListener = coreListener;
        if (iCallingCoreListener == null) {
            return;
        }
        ul.d dVar = ul.d.f33530a;
        ActiveCall activeCallB = dVar.b(dVar.k(call.getCallId(), call.getCallerUserId(), call.getCallerName()));
        if (activeCallB == null) {
            q.h(TAG, "duplicate push for live call " + call.getCallId() + "; dropping");
            return;
        }
        try {
            iCallingCoreListener.receiveIncomingCall(call.getCallData());
        } catch (RuntimeException e10) {
            q.e(TAG, "engine didn't take call " + call.getCallId() + ": " + e10.getMessage());
            ul.d.f33530a.d(activeCallB);
        }
    }

    /* JADX INFO: renamed from: getAVATAR_TIMEOUT-UwyO8pc$NativeShell_googleProdRelease, reason: not valid java name */
    public final long m74getAVATAR_TIMEOUTUwyO8pc$NativeShell_googleProdRelease() {
        return AVATAR_TIMEOUT;
    }

    @NotNull
    public final Function1<IPlatformCalling, ICallingCoreListener> getCoreListenerFactory$NativeShell_googleProdRelease() {
        return coreListenerFactory;
    }

    public final boolean getDebugForceCallingEnabled() {
        return debugForceCallingEnabled;
    }

    @NotNull
    public final Function0<Boolean> getEngineFlagsLoaded$NativeShell_googleProdRelease() {
        return engineFlagsLoaded;
    }

    @NotNull
    public final n<Context, Long, Function1<? super Bitmap, Unit>, Unit> getFetchAvatar$NativeShell_googleProdRelease() {
        return fetchAvatar;
    }

    @Nullable
    public final Object loadAvatarWithTimeout$NativeShell_googleProdRelease(@NotNull p0 p0Var, @NotNull Function1<? super eu.b<? super Bitmap>, ? extends Object> function1, @NotNull eu.b<? super Bitmap> bVar) {
        return g3.f(AVATAR_TIMEOUT, new d(k.b(p0Var, null, null, new e(function1, null), 3, null), null), bVar);
    }

    public final void onAvatarLoaded$NativeShell_googleProdRelease(@NotNull String callId, @Nullable final Bitmap avatar) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        if (ul.d.o(ul.d.f33530a, callId, null, new Function1() { // from class: ul.n
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.onAvatarLoaded$lambda$0(avatar, (ActiveCall) obj);
            }
        }, 2, null) == null) {
            return;
        }
        alertIfReady(callId);
    }

    @Override // com.roblox.protocols.callingplatforminterface.generated.IPlatformCalling
    public void onCallingRemoved(@NotNull final String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        onMainThread(new Function0() { // from class: ul.e0
            @Override // p001kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CallingHandler.onCallingRemoved$lambda$0(callId);
            }
        });
    }

    @Override // com.roblox.protocols.callingplatforminterface.generated.IPlatformCalling
    public void onCallingStateChange(@NotNull CallingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        String callId = state.getCallId();
        Intrinsics.checkNotNullExpressionValue(callId, "getCallId(...)");
        CallingStatus status = state.getStatus();
        Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
        onCallingStatus$NativeShell_googleProdRelease(callId, status);
    }

    public final void onCallingStatus$NativeShell_googleProdRelease(@NotNull final String callId, @NotNull final CallingStatus status) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(status, "status");
        onMainThread(new Function0() { // from class: ul.y
            @Override // p001kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CallingHandler.onCallingStatus$lambda$0(status, callId);
            }
        });
    }

    public final void onTelecomRefused$NativeShell_googleProdRelease(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        ActiveCall activeCallH = ul.d.f33530a.h(callId);
        if (activeCallH == null || !activeCallH.m(n0.WAITING_FOR_TELECOM)) {
            return;
        }
        failCall$NativeShell_googleProdRelease(callId);
    }

    public final void resetForTest$NativeShell_googleProdRelease() {
        appContext = null;
        coreListener = null;
        h2.f(getMainScope().getCoroutineContext(), null, 1, null);
        surfaces = null;
        ul.d.f33530a.c();
        ul.i.f33565a.i();
        debugForceCallingEnabled = true;
    }

    public final void setCoreListenerFactory$NativeShell_googleProdRelease(@NotNull Function1<? super IPlatformCalling, ? extends ICallingCoreListener> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        coreListenerFactory = function1;
    }

    public final void setDebugForceCallingEnabled(boolean z10) {
        debugForceCallingEnabled = z10;
    }

    public final void setEngineFlagsLoaded$NativeShell_googleProdRelease(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        engineFlagsLoaded = function0;
    }

    public final void setFetchAvatar$NativeShell_googleProdRelease(@NotNull n<? super Context, ? super Long, ? super Function1<? super Bitmap, Unit>, Unit> nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<set-?>");
        fetchAvatar = nVar;
    }

    public final void showRing$NativeShell_googleProdRelease(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        if (ul.d.f33530a.n(callId, new Function1() { // from class: ul.t
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CallingHandler.showRing$lambda$0((ActiveCall) obj));
            }
        }, new Function1() { // from class: ul.u
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.showRing$lambda$1((ActiveCall) obj);
            }
        }) == null) {
            return;
        }
        alertIfReady(callId);
    }
}
