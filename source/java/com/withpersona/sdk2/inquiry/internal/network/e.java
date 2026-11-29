package com.withpersona.sdk2.inquiry.internal.network;

import android.content.Context;
import android.location.Location;
import androidx.core.app.NotificationCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt;
import com.withpersona.sdk2.inquiry.network.dto.CheckInquiryResponse;
import com.withpersona.sdk2.inquiry.network.dto.Included;
import com.withpersona.sdk2.inquiry.network.dto.InquirySessionData;
import com.withpersona.sdk2.inquiry.network.dto.InquirySessionDataWrapper;
import com.withpersona.sdk2.inquiry.network.dto.Relationship;
import com.withpersona.sdk2.inquiry.network.dto.RelationshipData;
import com.withpersona.sdk2.inquiry.network.dto.Relationships;
import hr.GpsData;
import hr.InquirySessionConfig;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lo.ThreatEventState;
import mo.DeviceMetrics;
import mv.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.collections.CollectionsKt;
import p001kotlin.jvm.functions.Function1;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.Intrinsics;
import p001kotlin.jvm.internal.c0;
import sw.x;
import up.w;
import up.y;
import xq.b0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\"\u0010#J\u0018\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b&\u0010#J \u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(H\u0086@¢\u0006\u0004\b+\u0010,J \u0010/\u001a\u00020*2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010.\u001a\u00020-H\u0086@¢\u0006\u0004\b/\u00100J:\u00104\u001a\u0002032\u0006\u0010'\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\b\u00102\u001a\u0004\u0018\u00010\u0019H\u0080@¢\u0006\u0004\b4\u00105J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u000206H\u0000¢\u0006\u0004\b9\u0010:J \u0010<\u001a\u00020;2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(H\u0082@¢\u0006\u0004\b<\u0010,J\"\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(H\u0082@¢\u0006\u0004\b>\u0010,J6\u0010D\u001a\u0004\u0018\u00010=2\"\u0010C\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0A0@\u0012\u0006\u0012\u0004\u0018\u00010\u00010?H\u0082@¢\u0006\u0004\bD\u0010EJ:\u0010F\u001a\u0002032\u0006\u0010'\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\b\u00102\u001a\u0004\u0018\u00010\u0019H\u0082@¢\u0006\u0004\bF\u00105J \u0010G\u001a\u0002032\u0006\u0010'\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u0019H\u0082@¢\u0006\u0004\bG\u0010HJ\u0019\u0010K\u001a\u0004\u0018\u00010\u001b2\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010[¨\u0006\\"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/e;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lup/w;", NotificationCompat.CATEGORY_SERVICE, "Lup/y;", "relayService", "Lrp/i;", "fallbackModeManager", "Lkq/c;", "sandboxFlags", "Lmo/a;", "deviceIdProvider", "Lsp/a;", "playIntegrityHelper", BuildConfig.FLAVOR, "redactAppIdentifyingInformation", "<init>", "(Landroid/content/Context;Lup/w;Lup/y;Lrp/i;Lkq/c;Lmo/a;Lsp/a;Z)V", "Lup/e;", "attributes", "Lcom/withpersona/sdk2/inquiry/internal/network/a;", "h", "(Lup/e;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "inquiryId", "Lcom/withpersona/sdk2/inquiry/network/dto/InquirySessionDataWrapper;", "inquirySessionDataWrapper", "Lcom/withpersona/sdk2/inquiry/internal/network/b;", "i", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/InquirySessionDataWrapper;Leu/b;)Ljava/lang/Object;", "oneTimeLinkCode", "Lcom/withpersona/sdk2/inquiry/internal/network/d;", "k", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "relaySessionToken", "Lcom/withpersona/sdk2/inquiry/internal/network/g;", "m", "sessionToken", "Lhr/g;", "inquirySessionConfig", "Lcom/withpersona/sdk2/inquiry/internal/network/i;", "r", "(Ljava/lang/String;Lhr/g;Leu/b;)Ljava/lang/Object;", "Lmo/c;", "metrics", "s", "(Ljava/lang/String;Lmo/c;Leu/b;)Ljava/lang/Object;", "fromStep", "trackingEventsUrl", "Lcom/withpersona/sdk2/inquiry/internal/network/h;", "p", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lhr/g;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/network/dto/InquirySessionData;", "inquirySessionData", BuildConfig.FLAVOR, "q", "(Lcom/withpersona/sdk2/inquiry/network/dto/InquirySessionData;)V", "Lcom/withpersona/sdk2/inquiry/internal/network/j;", "u", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "t", "Lkotlin/Function1;", "Leu/b;", "Lsw/x;", "Lmv/i0;", "inquiryCall", "l", "(Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "o", "n", "(Ljava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/network/dto/CheckInquiryResponse;", "checkInquiryResponse", "j", "(Lcom/withpersona/sdk2/inquiry/network/dto/CheckInquiryResponse;)Lcom/withpersona/sdk2/inquiry/network/dto/InquirySessionDataWrapper;", "a", "Landroid/content/Context;", "b", "Lup/w;", "c", "Lup/y;", "d", "Lrp/i;", "e", "Lkq/c;", "f", "Lmo/a;", "g", "Lsp/a;", "Z", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final w service;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final y relayService;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final rp.i fallbackModeManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final kq.c sandboxFlags;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final mo.a deviceIdProvider;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final sp.a playIntegrityHelper;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final boolean redactAppIdentifyingInformation;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", f = "InquiryApiHelper.kt", l = {64, 80}, m = "createInquiry")
    public static final class a extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f10815t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f10816u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f10818w;

        public a(eu.b<? super a> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10816u = obj;
            this.f10818w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return e.this.h(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", f = "InquiryApiHelper.kt", l = {138}, m = "createInquirySession")
    public static final class b extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f10819t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f10820u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f10821v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f10822w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f10824y;

        public b(eu.b<? super b> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10822w = obj;
            this.f10824y |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return e.this.i(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", f = "InquiryApiHelper.kt", l = {162}, m = "exchangeOneTimeLinkCode")
    public static final class c extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f10825t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f10826u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f10828w;

        public c(eu.b<? super c> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10826u = obj;
            this.f10828w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return e.this.k(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", f = "InquiryApiHelper.kt", l = {397}, m = "makeInquiryCallWithRetry")
    public static final class d extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f10829t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f10830u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f10831v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f10833x;

        public d(eu.b<? super d> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10831v = obj;
            this.f10833x |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return e.this.l(null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "attempt", BuildConfig.FLAVOR}, k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper$makeInquiryCallWithRetry$2", f = "InquiryApiHelper.kt", l = {399, 403}, m = "invokeSuspend")
    public static final class C0189e extends gu.m implements Function2<Integer, eu.b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f10834t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ int f10835u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ Function1<eu.b<? super x<i0>>, Object> f10836v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ c0<InternalErrorInfo> f10837w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0189e(Function1<? super eu.b<? super x<i0>>, ? extends Object> function1, c0<InternalErrorInfo> c0Var, eu.b<? super C0189e> bVar) {
            super(2, bVar);
            this.f10836v = function1;
            this.f10837w = c0Var;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            C0189e c0189e = new C0189e(this.f10836v, this.f10837w, bVar);
            c0189e.f10835u = ((Number) obj).intValue();
            return c0189e;
        }

        @Override // p001kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, eu.b<? super Boolean> bVar) {
            return m(num.intValue(), bVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        
            if (r13 == r1) goto L20;
         */
        /* JADX WARN: Type inference failed for: r13v11, types: [T, com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo$NetworkErrorInfo] */
        /* JADX WARN: Type inference failed for: r5v0, types: [T, com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo$NetworkErrorInfo] */
        @Override // gu.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                int r0 = r12.f10835u
                java.lang.Object r1 = fu.c.e()
                int r2 = r12.f10834t
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L23
                if (r2 == r4) goto L1f
                if (r2 != r3) goto L17
                zt.o.b(r13)     // Catch: java.io.IOException -> L14
                goto L42
            L14:
                r0 = move-exception
                r13 = r0
                goto L66
            L17:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L1f:
                zt.o.b(r13)
                goto L35
            L23:
                zt.o.b(r13)
                if (r0 <= 0) goto L35
                r12.f10835u = r0
                r12.f10834t = r4
                r5 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r13 = av.z0.b(r5, r12)
                if (r13 != r1) goto L35
                goto L41
            L35:
                kotlin.jvm.functions.Function1<eu.b<? super sw.x<mv.i0>>, java.lang.Object> r13 = r12.f10836v     // Catch: java.io.IOException -> L14
                r12.f10835u = r0     // Catch: java.io.IOException -> L14
                r12.f10834t = r3     // Catch: java.io.IOException -> L14
                java.lang.Object r13 = r13.invoke(r12)     // Catch: java.io.IOException -> L14
                if (r13 != r1) goto L42
            L41:
                return r1
            L42:
                sw.x r13 = (sw.x) r13     // Catch: java.io.IOException -> L14
                boolean r0 = r13.g()
                if (r0 != 0) goto L5b
                com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo$NetworkErrorInfo r13 = com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt.toErrorInfo(r13)
                kotlin.jvm.internal.c0<com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo> r0 = r12.f10837w
                r0.f21608a = r13
                boolean r13 = r13.isRecoverable()
                java.lang.Boolean r13 = gu.b.a(r13)
                return r13
            L5b:
                kotlin.jvm.internal.c0<com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo> r13 = r12.f10837w
                r0 = 0
                r13.f21608a = r0
                r13 = 0
                java.lang.Boolean r13 = gu.b.a(r13)
                return r13
            L66:
                kotlin.jvm.internal.c0<com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo> r0 = r12.f10837w
                com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo$NetworkErrorInfo r5 = new com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo$NetworkErrorInfo
                java.lang.String r7 = r13.getMessage()
                r10 = 8
                r11 = 0
                r6 = 0
                r8 = 1
                r9 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r0.f21608a = r5
                java.lang.Boolean r13 = gu.b.a(r4)
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.withpersona.sdk2.inquiry.internal.network.e.C0189e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object m(int i10, eu.b<? super Boolean> bVar) {
            return ((C0189e) create(Integer.valueOf(i10), bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", f = "InquiryApiHelper.kt", l = {211}, m = "redeemRelaySession")
    public static final class f extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f10838t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f10839u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f10841w;

        public f(eu.b<? super f> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10839u = obj;
            this.f10841w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return e.this.m(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", f = "InquiryApiHelper.kt", l = {465}, m = "runFallbackTransitionBack")
    public static final class g extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f10842t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f10843u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f10844v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f10846x;

        public g(eu.b<? super g> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10844v = obj;
            this.f10846x |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return e.this.n(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", f = "InquiryApiHelper.kt", l = {435}, m = "runTransitionBack")
    public static final class h extends gu.d {
        public int A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f10847t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f10848u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f10849v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f10850w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Object f10851x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public /* synthetic */ Object f10852y;

        public h(eu.b<? super h> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10852y = obj;
            this.A |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return e.this.o(null, null, null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", f = "InquiryApiHelper.kt", l = {243, 251}, m = "updateInquiry")
    public static final class i extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f10854t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f10855u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f10856v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f10857w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f10859y;

        public i(eu.b<? super i> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10857w = obj;
            this.f10859y |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return e.this.r(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", f = "InquiryApiHelper.kt", l = {269}, m = "updateInquiryDeviceMetrics")
    public static final class j extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f10860t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f10861u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f10862v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f10864x;

        public j(eu.b<? super j> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10862v = obj;
            this.f10864x |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return e.this.s(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lsw/x;", "Lmv/i0;", "<anonymous>", "()Lsw/x;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper$updateInquiryDeviceMetrics$updateInquiryError$1", f = "InquiryApiHelper.kt", l = {270}, m = "invokeSuspend")
    public static final class k extends gu.m implements Function1<eu.b<? super x<i0>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f10865t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ String f10867v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ DeviceMetrics f10868w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, DeviceMetrics deviceMetrics, eu.b<? super k> bVar) {
            super(1, bVar);
            this.f10867v = str;
            this.f10868w = deviceMetrics;
        }

        @Override // gu.a
        public final eu.b<Unit> create(eu.b<?> bVar) {
            return e.this.new k(this.f10867v, this.f10868w, bVar);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f10865t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
                return obj;
            }
            zt.o.b(obj);
            w wVar = e.this.service;
            String str = this.f10867v;
            UpdateInquirySessionRequest.Companion companion = UpdateInquirySessionRequest.INSTANCE;
            Long timeSinceBootMs = this.f10868w.getTimeSinceBootMs();
            Long totalMemoryBytes = this.f10868w.getTotalMemoryBytes();
            Long availableStorageBytes = this.f10868w.getAvailableStorageBytes();
            mo.n phoneCallStatus = this.f10868w.getPhoneCallStatus();
            UpdateInquirySessionRequest updateInquirySessionRequestA = companion.a(timeSinceBootMs, totalMemoryBytes, availableStorageBytes, phoneCallStatus != null ? phoneCallStatus.getSerializedValue() : null);
            this.f10865t = 1;
            Object objE2 = wVar.e(str, updateInquirySessionRequestA, this);
            return objE2 == objE ? objE : objE2;
        }

        @Override // p001kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(eu.b<? super x<i0>> bVar) {
            return ((k) create(bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", f = "InquiryApiHelper.kt", l = {362, 367, 373}, m = "updateInquiryInternal")
    public static final class l extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f10869t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f10870u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f10871v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f10872w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public /* synthetic */ Object f10873x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f10875z;

        public l(eu.b<? super l> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10873x = obj;
            this.f10875z |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return e.this.t(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lsw/x;", "Lmv/i0;", "<anonymous>", "()Lsw/x;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper$updateInquiryInternal$updateInquiryError$1", f = "InquiryApiHelper.kt", l = {374}, m = "invokeSuspend")
    public static final class m extends gu.m implements Function1<eu.b<? super x<i0>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f10876t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ String f10878v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ GpsData f10879w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ ThreatEventState f10880x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, GpsData gpsData, ThreatEventState threatEventState, eu.b<? super m> bVar) {
            super(1, bVar);
            this.f10878v = str;
            this.f10879w = gpsData;
            this.f10880x = threatEventState;
        }

        @Override // gu.a
        public final eu.b<Unit> create(eu.b<?> bVar) {
            return e.this.new m(this.f10878v, this.f10879w, this.f10880x, bVar);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Map<String, ThreatEventState.EventMetadata> mapB;
            hr.c precision;
            Location location;
            Location location2;
            Object objE = fu.c.e();
            int i10 = this.f10876t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
                return obj;
            }
            zt.o.b(obj);
            w wVar = e.this.service;
            String str = this.f10878v;
            UpdateInquirySessionRequest.Companion companion = UpdateInquirySessionRequest.INSTANCE;
            GpsData gpsData = this.f10879w;
            ArrayList arrayList = null;
            Double dB = (gpsData == null || (location2 = gpsData.getLocation()) == null) ? null : gu.b.b(location2.getLatitude());
            GpsData gpsData2 = this.f10879w;
            Double dB2 = (gpsData2 == null || (location = gpsData2.getLocation()) == null) ? null : gu.b.b(location.getLongitude());
            GpsData gpsData3 = this.f10879w;
            String strA = (gpsData3 == null || (precision = gpsData3.getPrecision()) == null) ? null : hr.d.a(precision);
            ThreatEventState threatEventState = this.f10880x;
            if (threatEventState != null && (mapB = threatEventState.b()) != null) {
                arrayList = new ArrayList(mapB.size());
                for (Map.Entry<String, ThreatEventState.EventMetadata> entry : mapB.entrySet()) {
                    String key = entry.getKey();
                    String timestamp = entry.getValue().getTimestamp();
                    String str2 = BuildConfig.FLAVOR;
                    if (timestamp == null) {
                        timestamp = BuildConfig.FLAVOR;
                    }
                    String reasonData = entry.getValue().getReasonData();
                    if (reasonData != null) {
                        str2 = reasonData;
                    }
                    arrayList.add(new UpdateInquirySessionRequest.AppdomeThreatEvent(key, timestamp, str2));
                }
            }
            UpdateInquirySessionRequest updateInquirySessionRequestD = companion.d(dB2, dB, strA, arrayList);
            this.f10876t = 1;
            Object objE2 = wVar.e(str, updateInquirySessionRequestD, this);
            return objE2 == objE ? objE : objE2;
        }

        @Override // p001kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(eu.b<? super x<i0>> bVar) {
            return ((m) create(bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", f = "InquiryApiHelper.kt", l = {332, 335, 349}, m = "verifyDeviceIntegrity")
    public static final class n extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f10881t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f10882u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f10883v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f10884w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public /* synthetic */ Object f10885x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f10887z;

        public n(eu.b<? super n> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10885x = obj;
            this.f10887z |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return e.this.u(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lsw/x;", "Lmv/i0;", "<anonymous>", "()Lsw/x;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper$verifyDeviceIntegrity$verifyDeviceIntegrityError$1", f = "InquiryApiHelper.kt", l = {336}, m = "invokeSuspend")
    public static final class o extends gu.m implements Function1<eu.b<? super x<i0>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f10888t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ String f10890v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ String f10891w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str, String str2, eu.b<? super o> bVar) {
            super(1, bVar);
            this.f10890v = str;
            this.f10891w = str2;
        }

        @Override // gu.a
        public final eu.b<Unit> create(eu.b<?> bVar) {
            return e.this.new o(this.f10890v, this.f10891w, bVar);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f10888t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(obj);
                return obj;
            }
            zt.o.b(obj);
            w wVar = e.this.service;
            String str = this.f10890v;
            VerifyDeviceIntegrityRequest verifyDeviceIntegrityRequest = new VerifyDeviceIntegrityRequest(new VerifyDeviceIntegrityRequest.Meta(e.this.applicationContext.getPackageName(), this.f10891w));
            this.f10888t = 1;
            Object objA = wVar.a(str, verifyDeviceIntegrityRequest, this);
            return objA == objE ? objE : objA;
        }

        @Override // p001kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(eu.b<? super x<i0>> bVar) {
            return ((o) create(bVar)).invokeSuspend(Unit.f21539a);
        }
    }

    public e(@NotNull Context applicationContext, @NotNull w service, @NotNull y relayService, @NotNull rp.i fallbackModeManager, @NotNull kq.c sandboxFlags, @NotNull mo.a deviceIdProvider, @NotNull sp.a playIntegrityHelper, boolean z10) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(relayService, "relayService");
        Intrinsics.checkNotNullParameter(fallbackModeManager, "fallbackModeManager");
        Intrinsics.checkNotNullParameter(sandboxFlags, "sandboxFlags");
        Intrinsics.checkNotNullParameter(deviceIdProvider, "deviceIdProvider");
        Intrinsics.checkNotNullParameter(playIntegrityHelper, "playIntegrityHelper");
        this.applicationContext = applicationContext;
        this.service = service;
        this.relayService = relayService;
        this.fallbackModeManager = fallbackModeManager;
        this.sandboxFlags = sandboxFlags;
        this.deviceIdProvider = deviceIdProvider;
        this.playIntegrityHelper = playIntegrityHelper;
        this.redactAppIdentifyingInformation = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a7, code lost:
    
        if (r0 == r3) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x012f, code lost:
    
        if (r0 == r3) goto L54;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(@org.jetbrains.annotations.NotNull up.InquiryAttributes r18, @org.jetbrains.annotations.NotNull eu.b<? super com.withpersona.sdk2.inquiry.internal.network.a> r19) {
        /*
            Method dump skipped, instruction units count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.withpersona.sdk2.inquiry.internal.network.e.h(up.e, eu.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object i(@NotNull String str, @Nullable InquirySessionDataWrapper inquirySessionDataWrapper, @NotNull eu.b<? super com.withpersona.sdk2.inquiry.internal.network.b> bVar) {
        b bVar2;
        if (bVar instanceof b) {
            bVar2 = (b) bVar;
            int i10 = bVar2.f10824y;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                bVar2.f10824y = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                bVar2 = new b(bVar);
            }
        } else {
            bVar2 = new b(bVar);
        }
        Object objK = bVar2.f10822w;
        Object objE = fu.c.e();
        int i11 = bVar2.f10824y;
        if (i11 == 0) {
            zt.o.b(objK);
            com.withpersona.sdk2.inquiry.internal.fallbackmode.i currentSession = this.fallbackModeManager.getCurrentSession();
            if (currentSession != null) {
                return new com.withpersona.sdk2.inquiry.internal.network.b.Success(currentSession.getAuthorization(), InquirySessionConfig.INSTANCE.a(), null, 4, null);
            }
            if (inquirySessionDataWrapper != null) {
                q(inquirySessionDataWrapper.getInquirySessionData());
                return new com.withpersona.sdk2.inquiry.internal.network.b.Success("Bearer " + inquirySessionDataWrapper.getAccessToken(), up.c.a(inquirySessionDataWrapper.getInquirySessionData().getAttributes()), inquirySessionDataWrapper.getTrackingEventsUrl());
            }
            w wVar = this.service;
            CreateInquirySessionRequest createInquirySessionRequestA = CreateInquirySessionRequest.INSTANCE.a(str);
            String strB = this.deviceIdProvider.b();
            bVar2.f10819t = gu.l.a(str);
            bVar2.f10820u = gu.l.a(inquirySessionDataWrapper);
            bVar2.f10821v = gu.l.a(currentSession);
            bVar2.f10824y = 1;
            objK = wVar.k(createInquirySessionRequestA, strB, bVar2);
            if (objK == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zt.o.b(objK);
        }
        x xVar = (x) objK;
        if (!xVar.g()) {
            return new com.withpersona.sdk2.inquiry.internal.network.b.Error(NetworkUtilsKt.toErrorInfo(xVar));
        }
        String strA = xVar.f().a("persona-device-id");
        if (strA != null) {
            this.deviceIdProvider.a(strA);
        }
        Object objA = xVar.a();
        Intrinsics.checkNotNull(objA);
        CreateInquirySessionResponse createInquirySessionResponse = (CreateInquirySessionResponse) objA;
        q(createInquirySessionResponse.getData());
        return new com.withpersona.sdk2.inquiry.internal.network.b.Success("Bearer " + createInquirySessionResponse.getMeta().getAccessToken(), up.c.a(createInquirySessionResponse.getData().getAttributes()), createInquirySessionResponse.getMeta().getTrackingEventsUrl());
    }

    public final InquirySessionDataWrapper j(CheckInquiryResponse checkInquiryResponse) {
        String accessToken;
        List<Included> included;
        CheckInquiryResponse.Meta meta = checkInquiryResponse.getMeta();
        if (meta == null || (accessToken = meta.getAccessToken()) == null || (included = checkInquiryResponse.getIncluded()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : included) {
            if (obj instanceof InquirySessionData) {
                arrayList.add(obj);
            }
        }
        InquirySessionData inquirySessionData = (InquirySessionData) CollectionsKt.firstOrNull(arrayList);
        if (inquirySessionData != null) {
            return new InquirySessionDataWrapper(accessToken, inquirySessionData, meta.getTrackingEventsUrl());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object k(@NotNull String str, @NotNull eu.b<? super com.withpersona.sdk2.inquiry.internal.network.d> bVar) {
        c cVar;
        Relationships relationships;
        Relationship inquiry;
        RelationshipData data;
        if (bVar instanceof c) {
            cVar = (c) bVar;
            int i10 = cVar.f10828w;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                cVar.f10828w = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                cVar = new c(bVar);
            }
        } else {
            cVar = new c(bVar);
        }
        Object objD = cVar.f10826u;
        Object objE = fu.c.e();
        int i11 = cVar.f10828w;
        if (i11 == 0) {
            zt.o.b(objD);
            w wVar = this.service;
            ExchangeOneTimeLinkCodeRequest exchangeOneTimeLinkCodeRequest = new ExchangeOneTimeLinkCodeRequest(new ExchangeOneTimeLinkCodeRequest.Data(new ExchangeOneTimeLinkCodeRequest.Attributes(str), null, 2, null));
            cVar.f10825t = str;
            cVar.f10828w = 1;
            objD = wVar.d(exchangeOneTimeLinkCodeRequest, cVar);
            if (objD == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) cVar.f10825t;
            zt.o.b(objD);
        }
        x xVar = (x) objD;
        if (!xVar.g()) {
            return NetworkUtilsKt.toErrorInfo(xVar).getCode() == 404 ? new com.withpersona.sdk2.inquiry.internal.network.d.Error(new InternalErrorInfo.InvalidOneTimeLinkCode(str)) : new com.withpersona.sdk2.inquiry.internal.network.d.Error(NetworkUtilsKt.toErrorInfo(xVar));
        }
        String strA = xVar.f().a("persona-device-id");
        if (strA != null) {
            this.deviceIdProvider.a(strA);
        }
        Object objA = xVar.a();
        Intrinsics.checkNotNull(objA);
        ExchangeOneTimeLinkCodeResponse exchangeOneTimeLinkCodeResponse = (ExchangeOneTimeLinkCodeResponse) objA;
        InquirySessionData data2 = exchangeOneTimeLinkCodeResponse.getData();
        String id2 = (data2 == null || (relationships = data2.getRelationships()) == null || (inquiry = relationships.getInquiry()) == null || (data = inquiry.getData()) == null) ? null : data.getId();
        if (data2 != null) {
            q(data2);
        }
        if (id2 == null) {
            return new com.withpersona.sdk2.inquiry.internal.network.d.Error(new InternalErrorInfo.UnknownErrorInfo("Error exchanging one-time-code."));
        }
        ExchangeOneTimeLinkCodeResponse.Metadata meta = exchangeOneTimeLinkCodeResponse.getMeta();
        String str2 = "Bearer " + (meta != null ? meta.getAccessToken() : null);
        InquirySessionConfig inquirySessionConfigA = up.c.a(data2.getAttributes());
        ExchangeOneTimeLinkCodeResponse.Metadata meta2 = exchangeOneTimeLinkCodeResponse.getMeta();
        return new com.withpersona.sdk2.inquiry.internal.network.d.Success(id2, str2, inquirySessionConfigA, meta2 != null ? meta2.getTrackingEventsUrl() : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(Function1<? super eu.b<? super x<i0>>, ? extends Object> function1, eu.b<? super InternalErrorInfo> bVar) {
        d dVar;
        c0 c0Var;
        if (bVar instanceof d) {
            dVar = (d) bVar;
            int i10 = dVar.f10833x;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                dVar.f10833x = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                dVar = new d(bVar);
            }
        } else {
            dVar = new d(bVar);
        }
        Object obj = dVar.f10831v;
        Object objE = fu.c.e();
        int i11 = dVar.f10833x;
        if (i11 == 0) {
            zt.o.b(obj);
            c0 c0Var2 = new c0();
            C0189e c0189e = new C0189e(function1, c0Var2, null);
            dVar.f10829t = gu.l.a(function1);
            dVar.f10830u = c0Var2;
            dVar.f10833x = 1;
            if (b0.a(5, c0189e, dVar) == objE) {
                return objE;
            }
            c0Var = c0Var2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = (c0) dVar.f10830u;
            zt.o.b(obj);
        }
        return c0Var.f21608a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object m(@NotNull String str, @NotNull eu.b<? super com.withpersona.sdk2.inquiry.internal.network.g> bVar) {
        f fVar;
        CurrentRelaySessionResponse.Metadata meta;
        CurrentRelaySessionResponse.Data data;
        Relationships relationships;
        Relationship inquiry;
        RelationshipData data2;
        if (bVar instanceof f) {
            fVar = (f) bVar;
            int i10 = fVar.f10841w;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                fVar.f10841w = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                fVar = new f(bVar);
            }
        } else {
            fVar = new f(bVar);
        }
        Object objA = fVar.f10839u;
        Object objE = fu.c.e();
        int i11 = fVar.f10841w;
        if (i11 == 0) {
            zt.o.b(objA);
            fVar.f10838t = gu.l.a(str);
            fVar.f10841w = 1;
            objA = this.relayService.a("Bearer " + str, fVar);
            if (objA == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zt.o.b(objA);
        }
        x xVar = (x) objA;
        if (!xVar.g()) {
            return new com.withpersona.sdk2.inquiry.internal.network.g.Error(NetworkUtilsKt.toErrorInfo(xVar));
        }
        String strA = xVar.f().a("persona-device-id");
        if (strA != null) {
            this.deviceIdProvider.a(strA);
        }
        CurrentRelaySessionResponse currentRelaySessionResponse = (CurrentRelaySessionResponse) xVar.a();
        String inquirySessionToken = null;
        String id2 = (currentRelaySessionResponse == null || (data = currentRelaySessionResponse.getData()) == null || (relationships = data.getRelationships()) == null || (inquiry = relationships.getInquiry()) == null || (data2 = inquiry.getData()) == null) ? null : data2.getId();
        if (currentRelaySessionResponse != null && (meta = currentRelaySessionResponse.getMeta()) != null) {
            inquirySessionToken = meta.getInquirySessionToken();
        }
        if (id2 == null || inquirySessionToken == null) {
            return new com.withpersona.sdk2.inquiry.internal.network.g.Error(new InternalErrorInfo.UnknownErrorInfo("Error resolving relay session."));
        }
        return new com.withpersona.sdk2.inquiry.internal.network.g.Success(id2, "Bearer " + inquirySessionToken, InquirySessionConfig.INSTANCE.a());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(String str, String str2, eu.b<? super com.withpersona.sdk2.inquiry.internal.network.h> bVar) {
        g gVar;
        if (bVar instanceof g) {
            gVar = (g) bVar;
            int i10 = gVar.f10846x;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                gVar.f10846x = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                gVar = new g(bVar);
            }
        } else {
            gVar = new g(bVar);
        }
        Object objF = gVar.f10844v;
        Object objE = fu.c.e();
        int i11 = gVar.f10846x;
        try {
            if (i11 == 0) {
                zt.o.b(objF);
                rp.i iVar = this.fallbackModeManager;
                TransitionBackRequest transitionBackRequestA = TransitionBackRequest.INSTANCE.a(str2);
                gVar.f10842t = gu.l.a(str);
                gVar.f10843u = gu.l.a(str2);
                gVar.f10846x = 1;
                objF = iVar.f(str, transitionBackRequestA, gVar);
                if (objF == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zt.o.b(objF);
            }
            x xVar = (x) objF;
            com.withpersona.sdk2.inquiry.internal.fallbackmode.i currentSession = this.fallbackModeManager.getCurrentSession();
            if (xVar.g()) {
                return currentSession == null ? new com.withpersona.sdk2.inquiry.internal.network.h.Error(new InternalErrorInfo.UnknownErrorInfo("Current fallback session is unexpectedly null.")) : new com.withpersona.sdk2.inquiry.internal.network.h.Success(currentSession.a());
            }
            return new com.withpersona.sdk2.inquiry.internal.network.h.Error(NetworkUtilsKt.toErrorInfo(xVar));
        } catch (SocketTimeoutException e10) {
            return new com.withpersona.sdk2.inquiry.internal.network.h.Error(NetworkUtilsKt.toSocketTimeoutErrorInfo(e10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, String str2, String str3, InquirySessionConfig inquirySessionConfig, String str4, eu.b<? super com.withpersona.sdk2.inquiry.internal.network.h> bVar) {
        h hVar;
        if (bVar instanceof h) {
            hVar = (h) bVar;
            int i10 = hVar.A;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                hVar.A = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                hVar = new h(bVar);
            }
        } else {
            hVar = new h(bVar);
        }
        Object objH = hVar.f10852y;
        Object objE = fu.c.e();
        int i11 = hVar.A;
        try {
            if (i11 == 0) {
                zt.o.b(objH);
                w wVar = this.service;
                TransitionBackRequest transitionBackRequestA = TransitionBackRequest.INSTANCE.a(str3);
                hVar.f10847t = str;
                hVar.f10848u = gu.l.a(str2);
                hVar.f10849v = gu.l.a(str3);
                hVar.f10850w = inquirySessionConfig;
                hVar.f10851x = str4;
                hVar.A = 1;
                objH = wVar.h(str, str2, transitionBackRequestA, hVar);
                if (objH == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) hVar.f10851x;
                inquirySessionConfig = (InquirySessionConfig) hVar.f10850w;
                str = (String) hVar.f10847t;
                zt.o.b(objH);
            }
            x xVar = (x) objH;
            if (!xVar.g()) {
                return new com.withpersona.sdk2.inquiry.internal.network.h.Error(NetworkUtilsKt.toErrorInfo(xVar));
            }
            Object objA = xVar.a();
            Intrinsics.checkNotNull(objA);
            return new com.withpersona.sdk2.inquiry.internal.network.h.Success(up.a.w((CheckInquiryResponse) objA, str, inquirySessionConfig, str4));
        } catch (SocketTimeoutException e10) {
            return new com.withpersona.sdk2.inquiry.internal.network.h.Error(NetworkUtilsKt.toSocketTimeoutErrorInfo(e10));
        }
    }

    @Nullable
    public final Object p(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull InquirySessionConfig inquirySessionConfig, @Nullable String str4, @NotNull eu.b<? super com.withpersona.sdk2.inquiry.internal.network.h> bVar) {
        return this.fallbackModeManager.b() ? n(str, str3, bVar) : o(str, str2, str3, inquirySessionConfig, str4, bVar);
    }

    public final void q(@NotNull InquirySessionData inquirySessionData) {
        Relationship device;
        RelationshipData data;
        String id2;
        Intrinsics.checkNotNullParameter(inquirySessionData, "inquirySessionData");
        Relationships relationships = inquirySessionData.getRelationships();
        if (relationships != null && (device = relationships.getDevice()) != null && (data = device.getData()) != null && (id2 = data.getId()) != null) {
            this.deviceIdProvider.a(id2);
        }
        String playIntegrityProjectId = inquirySessionData.getAttributes().getPlayIntegrityProjectId();
        if (playIntegrityProjectId != null) {
            this.playIntegrityHelper.h(playIntegrityProjectId);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object r(@NotNull String str, @NotNull InquirySessionConfig inquirySessionConfig, @NotNull eu.b<? super com.withpersona.sdk2.inquiry.internal.network.i> bVar) {
        i iVar;
        InquirySessionConfig inquirySessionConfig2;
        if (bVar instanceof i) {
            iVar = (i) bVar;
            int i10 = iVar.f10859y;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                iVar.f10859y = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                iVar = new i(bVar);
            }
        } else {
            iVar = new i(bVar);
        }
        Object objU = iVar.f10857w;
        Object objE = fu.c.e();
        int i11 = iVar.f10859y;
        if (i11 == 0) {
            zt.o.b(objU);
            iVar.f10854t = str;
            iVar.f10855u = inquirySessionConfig;
            iVar.f10859y = 1;
            objU = u(str, inquirySessionConfig, iVar);
            if (objU != objE) {
            }
            return objE;
        }
        if (i11 == 1) {
            inquirySessionConfig = (InquirySessionConfig) iVar.f10855u;
            str = (String) iVar.f10854t;
            zt.o.b(objU);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            inquirySessionConfig2 = (InquirySessionConfig) iVar.f10855u;
            zt.o.b(objU);
        }
        InternalErrorInfo internalErrorInfo = (InternalErrorInfo) objU;
        return (internalErrorInfo == null && inquirySessionConfig2.k()) ? new com.withpersona.sdk2.inquiry.internal.network.i.Error(internalErrorInfo) : com.withpersona.sdk2.inquiry.internal.network.i.b.f10902a;
        com.withpersona.sdk2.inquiry.internal.network.j jVar = (com.withpersona.sdk2.inquiry.internal.network.j) objU;
        if (jVar instanceof com.withpersona.sdk2.inquiry.internal.network.j.Error) {
            return new com.withpersona.sdk2.inquiry.internal.network.i.Error(((com.withpersona.sdk2.inquiry.internal.network.j.Error) jVar).getCause());
        }
        iVar.f10854t = gu.l.a(str);
        iVar.f10855u = inquirySessionConfig;
        iVar.f10856v = gu.l.a(jVar);
        iVar.f10859y = 2;
        objU = t(str, inquirySessionConfig, iVar);
        if (objU != objE) {
            inquirySessionConfig2 = inquirySessionConfig;
            InternalErrorInfo internalErrorInfo2 = (InternalErrorInfo) objU;
            if (internalErrorInfo2 == null) {
            }
        }
        return objE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object s(@NotNull String str, @NotNull DeviceMetrics deviceMetrics, @NotNull eu.b<? super com.withpersona.sdk2.inquiry.internal.network.i> bVar) {
        j jVar;
        if (bVar instanceof j) {
            jVar = (j) bVar;
            int i10 = jVar.f10864x;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                jVar.f10864x = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                jVar = new j(bVar);
            }
        } else {
            jVar = new j(bVar);
        }
        Object objL = jVar.f10862v;
        Object objE = fu.c.e();
        int i11 = jVar.f10864x;
        if (i11 == 0) {
            zt.o.b(objL);
            Function1<? super eu.b<? super x<i0>>, ? extends Object> kVar = new k(str, deviceMetrics, null);
            jVar.f10860t = gu.l.a(str);
            jVar.f10861u = gu.l.a(deviceMetrics);
            jVar.f10864x = 1;
            objL = l(kVar, jVar);
            if (objL == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zt.o.b(objL);
        }
        InternalErrorInfo internalErrorInfo = (InternalErrorInfo) objL;
        return internalErrorInfo == null ? com.withpersona.sdk2.inquiry.internal.network.i.b.f10902a : new com.withpersona.sdk2.inquiry.internal.network.i.Error(internalErrorInfo);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f5, code lost:
    
        if (r0 == r7) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.String r13, hr.InquirySessionConfig r14, eu.b<? super com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo> r15) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.withpersona.sdk2.inquiry.internal.network.e.t(java.lang.String, hr.g, eu.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00db, code lost:
    
        if (r4.i(r0) == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(java.lang.String r8, hr.InquirySessionConfig r9, eu.b<? super com.withpersona.sdk2.inquiry.internal.network.j> r10) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.withpersona.sdk2.inquiry.internal.network.e.u(java.lang.String, hr.g, eu.b):java.lang.Object");
    }
}
