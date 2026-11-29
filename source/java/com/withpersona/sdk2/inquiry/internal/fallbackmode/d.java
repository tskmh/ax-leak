package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import androidx.core.app.NotificationCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import av.g1;
import av.l0;
import av.p0;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.NetworkCallResult;
import com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt;
import com.withpersona.sdk2.inquiry.network.dto.InquiryFieldMap;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import gu.l;
import gu.m;
import hn.w;
import java.util.List;
import mv.b0;
import mv.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.functions.Function1;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.Intrinsics;
import sw.x;
import up.InquiryAttributes;
import zt.n;
import zt.o;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ,\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/d;", "Lrp/a;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService;", NotificationCompat.CATEGORY_SERVICE, "Lhn/w;", "moshi", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i$a;", "staticTemplateSessionFactory", "<init>", "(Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService;Lhn/w;Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i$a;)V", "Lup/e;", "attributes", "Lzt/n;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i;", "b", "(Lup/e;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "sessionToken", "Lmv/g0;", "body", "Lsw/x;", "a", "(Ljava/lang/String;Lmv/g0;Leu/b;)Ljava/lang/Object;", "c", BuildConfig.FLAVOR, "f", "()I", "Lrp/h;", "endpoint", "h", "(Ljava/lang/String;Lmv/g0;Lrp/h;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService;", "g", "()Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService;", "Lhn/w;", "getMoshi", "()Lhn/w;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i$a;", "getStaticTemplateSessionFactory", "()Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i$a;", "d", "I", "requestCount", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements rp.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final FallbackModeService service;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final w moshi;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final i.a staticTemplateSessionFactory;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int requestCount;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController", f = "ApiController.kt", l = {84, 120}, m = "createSession-gIAlu-s")
    public static final class a extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f10433t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f10434u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f10435v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public /* synthetic */ Object f10436w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f10438y;

        public a(eu.b<? super a> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10436w = obj;
            this.f10438y |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            Object objB = d.this.b(null, this);
            return objB == fu.c.e() ? objB : n.a(objB);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lav/p0;", "Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService$StatusResponse;", "<anonymous>", "(Lav/p0;)Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$createSession$response$1", f = "ApiController.kt", l = {85}, m = "invokeSuspend")
    public static final class b extends m implements Function2<p0, eu.b<? super NetworkCallResult<FallbackModeService.StatusResponse>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f10439t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ InquiryAttributes f10440u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ d f10441v;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lsw/x;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService$StatusResponse;", "<anonymous>", "()Lsw/x;"}, k = 3, mv = {2, 2, 0})
        @gu.f(c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$createSession$response$1$1", f = "ApiController.kt", l = {88}, m = "invokeSuspend")
        public static final class a extends m implements Function1<eu.b<? super x<FallbackModeService.StatusResponse>>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public Object f10442t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public int f10443u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ InquiryAttributes f10444v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public final /* synthetic */ d f10445w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InquiryAttributes inquiryAttributes, d dVar, eu.b<? super a> bVar) {
                super(1, bVar);
                this.f10444v = inquiryAttributes;
                this.f10445w = dVar;
            }

            @Override // gu.a
            public final eu.b<Unit> create(eu.b<?> bVar) {
                return new a(this.f10444v, this.f10445w, bVar);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                String str;
                Object objE = fu.c.e();
                int i10 = this.f10443u;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o.b(obj);
                    return obj;
                }
                o.b(obj);
                String sessionToken = this.f10444v.getSessionToken();
                if (sessionToken == null || sessionToken.length() == 0) {
                    str = null;
                } else {
                    str = "Bearer " + com.withpersona.sdk2.inquiry.internal.h.INSTANCE.a(this.f10444v.getSessionToken());
                }
                FallbackModeService service = this.f10445w.getService();
                FallbackModeService.StatusRequest statusRequest = new FallbackModeService.StatusRequest(this.f10444v.getTemplateId());
                this.f10442t = l.a(str);
                this.f10443u = 1;
                Object objC = service.c(str, statusRequest, this);
                return objC == objE ? objE : objC;
            }

            @Override // p001kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(eu.b<? super x<FallbackModeService.StatusResponse>> bVar) {
                return ((a) create(bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InquiryAttributes inquiryAttributes, d dVar, eu.b<? super b> bVar) {
            super(2, bVar);
            this.f10440u = inquiryAttributes;
            this.f10441v = dVar;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new b(this.f10440u, this.f10441v, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super NetworkCallResult<FallbackModeService.StatusResponse>> bVar) {
            return ((b) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f10439t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
                return obj;
            }
            o.b(obj);
            a aVar = new a(this.f10440u, this.f10441v, null);
            this.f10439t = 1;
            Object objEnqueueRetriableRequestWithRetry = NetworkUtilsKt.enqueueRetriableRequestWithRetry(aVar, this);
            return objEnqueueRetriableRequestWithRetry == objE ? objE : objEnqueueRetriableRequestWithRetry;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lav/p0;", "Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService$SessionIdResponse;", "<anonymous>", "(Lav/p0;)Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$createSession$sessionIdResponse$1", f = "ApiController.kt", l = {121}, m = "invokeSuspend")
    public static final class c extends m implements Function2<p0, eu.b<? super NetworkCallResult<FallbackModeService.SessionIdResponse>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f10446t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ InquiryAttributes f10448v;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lsw/x;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService$SessionIdResponse;", "<anonymous>", "()Lsw/x;"}, k = 3, mv = {2, 2, 0})
        @gu.f(c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$createSession$sessionIdResponse$1$1", f = "ApiController.kt", l = {122}, m = "invokeSuspend")
        public static final class a extends m implements Function1<eu.b<? super x<FallbackModeService.SessionIdResponse>>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f10449t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ d f10450u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ InquiryAttributes f10451v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar, InquiryAttributes inquiryAttributes, eu.b<? super a> bVar) {
                super(1, bVar);
                this.f10450u = dVar;
                this.f10451v = inquiryAttributes;
            }

            @Override // gu.a
            public final eu.b<Unit> create(eu.b<?> bVar) {
                return new a(this.f10450u, this.f10451v, bVar);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                Object objE = fu.c.e();
                int i10 = this.f10449t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o.b(obj);
                    return obj;
                }
                o.b(obj);
                FallbackModeService service = this.f10450u.getService();
                FallbackModeService.SessionIdRequest sessionIdRequest = new FallbackModeService.SessionIdRequest(this.f10451v.getTemplateId(), this.f10451v.getTemplateVersion(), this.f10451v.getInquiryId(), this.f10451v.getReferenceId(), this.f10451v.getAccountId(), up.b.a(this.f10451v.getEnvironment()), this.f10451v.getEnvironmentId(), this.f10451v.d() != null ? new InquiryFieldMap(up.a.t(this.f10451v.d())) : null, this.f10451v.getThemeSetId());
                this.f10449t = 1;
                Object objB = service.b(sessionIdRequest, this);
                return objB == objE ? objE : objB;
            }

            @Override // p001kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(eu.b<? super x<FallbackModeService.SessionIdResponse>> bVar) {
                return ((a) create(bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InquiryAttributes inquiryAttributes, eu.b<? super c> bVar) {
            super(2, bVar);
            this.f10448v = inquiryAttributes;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return d.this.new c(this.f10448v, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super NetworkCallResult<FallbackModeService.SessionIdResponse>> bVar) {
            return ((c) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f10446t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
                return obj;
            }
            o.b(obj);
            a aVar = new a(d.this, this.f10448v, null);
            this.f10446t = 1;
            Object objEnqueueRetriableRequestWithRetry = NetworkUtilsKt.enqueueRetriableRequestWithRetry(aVar, this);
            return objEnqueueRetriableRequestWithRetry == objE ? objE : objEnqueueRetriableRequestWithRetry;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.d$d, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController", f = "ApiController.kt", l = {175, 210}, m = "transition")
    public static final class C0182d extends gu.d {
        public int A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f10452t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f10453u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f10454v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f10455w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Object f10456x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public /* synthetic */ Object f10457y;

        public C0182d(eu.b<? super C0182d> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10457y = obj;
            this.A |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return d.this.h(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lav/p0;", "Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService$UploadUrlResponse;", "<anonymous>", "(Lav/p0;)Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$transition$result$1", f = "ApiController.kt", l = {176}, m = "invokeSuspend")
    public static final class e extends m implements Function2<p0, eu.b<? super NetworkCallResult<FallbackModeService.UploadUrlResponse>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f10459t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ String f10461v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ rp.h f10462w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ g0 f10463x;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lsw/x;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService$UploadUrlResponse;", "<anonymous>", "()Lsw/x;"}, k = 3, mv = {2, 2, 0})
        @gu.f(c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$transition$result$1$1", f = "ApiController.kt", l = {177}, m = "invokeSuspend")
        public static final class a extends m implements Function1<eu.b<? super x<FallbackModeService.UploadUrlResponse>>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f10464t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ d f10465u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ String f10466v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public final /* synthetic */ rp.h f10467w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public final /* synthetic */ g0 f10468x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar, String str, rp.h hVar, g0 g0Var, eu.b<? super a> bVar) {
                super(1, bVar);
                this.f10465u = dVar;
                this.f10466v = str;
                this.f10467w = hVar;
                this.f10468x = g0Var;
            }

            @Override // gu.a
            public final eu.b<Unit> create(eu.b<?> bVar) {
                return new a(this.f10465u, this.f10466v, this.f10467w, this.f10468x, bVar);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                String mediaType;
                Object objE = fu.c.e();
                int i10 = this.f10464t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o.b(obj);
                    return obj;
                }
                o.b(obj);
                FallbackModeService service = this.f10465u.getService();
                String str = this.f10466v;
                rp.h hVar = this.f10467w;
                int iF = this.f10465u.f();
                long jA = this.f10468x.a();
                b0 f24639c = this.f10468x.getF24639c();
                if (f24639c == null || (mediaType = f24639c.getMediaType()) == null) {
                    mediaType = "application/json";
                }
                FallbackModeService.UploadUrlRequest uploadUrlRequest = new FallbackModeService.UploadUrlRequest(jA, mediaType);
                this.f10464t = 1;
                Object objA = service.a(str, hVar, iF, uploadUrlRequest, this);
                return objA == objE ? objE : objA;
            }

            @Override // p001kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(eu.b<? super x<FallbackModeService.UploadUrlResponse>> bVar) {
                return ((a) create(bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, rp.h hVar, g0 g0Var, eu.b<? super e> bVar) {
            super(2, bVar);
            this.f10461v = str;
            this.f10462w = hVar;
            this.f10463x = g0Var;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return d.this.new e(this.f10461v, this.f10462w, this.f10463x, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super NetworkCallResult<FallbackModeService.UploadUrlResponse>> bVar) {
            return ((e) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f10459t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
                return obj;
            }
            o.b(obj);
            a aVar = new a(d.this, this.f10461v, this.f10462w, this.f10463x, null);
            this.f10459t = 1;
            Object objEnqueueRetriableRequestWithRetry = NetworkUtilsKt.enqueueRetriableRequestWithRetry(aVar, this);
            return objEnqueueRetriableRequestWithRetry == objE ? objE : objEnqueueRetriableRequestWithRetry;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lav/p0;", "Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$transition$uploadResult$1", f = "ApiController.kt", l = {211}, m = "invokeSuspend")
    public static final class f extends m implements Function2<p0, eu.b<? super NetworkCallResult<Object>>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f10469t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ String f10471v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ g0 f10472w;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lsw/x;", BuildConfig.FLAVOR, "<anonymous>", "()Lsw/x;"}, k = 3, mv = {2, 2, 0})
        @gu.f(c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$transition$uploadResult$1$1", f = "ApiController.kt", l = {212}, m = "invokeSuspend")
        public static final class a extends m implements Function1<eu.b<? super x<Object>>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f10473t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ d f10474u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ String f10475v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public final /* synthetic */ g0 f10476w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar, String str, g0 g0Var, eu.b<? super a> bVar) {
                super(1, bVar);
                this.f10474u = dVar;
                this.f10475v = str;
                this.f10476w = g0Var;
            }

            @Override // gu.a
            public final eu.b<Unit> create(eu.b<?> bVar) {
                return new a(this.f10474u, this.f10475v, this.f10476w, bVar);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                Object objE = fu.c.e();
                int i10 = this.f10473t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o.b(obj);
                    return obj;
                }
                o.b(obj);
                FallbackModeService service = this.f10474u.getService();
                String str = this.f10475v;
                g0 g0Var = this.f10476w;
                this.f10473t = 1;
                Object objD = service.d(str, g0Var, this);
                return objD == objE ? objE : objD;
            }

            @Override // p001kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(eu.b<? super x<Object>> bVar) {
                return ((a) create(bVar)).invokeSuspend(Unit.f21539a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, g0 g0Var, eu.b<? super f> bVar) {
            super(2, bVar);
            this.f10471v = str;
            this.f10472w = g0Var;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return d.this.new f(this.f10471v, this.f10472w, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super NetworkCallResult<Object>> bVar) {
            return ((f) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objE = fu.c.e();
            int i10 = this.f10469t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
                return obj;
            }
            o.b(obj);
            a aVar = new a(d.this, this.f10471v, this.f10472w, null);
            this.f10469t = 1;
            Object objEnqueueRetriableRequestWithRetry = NetworkUtilsKt.enqueueRetriableRequestWithRetry(aVar, this);
            return objEnqueueRetriableRequestWithRetry == objE ? objE : objEnqueueRetriableRequestWithRetry;
        }
    }

    public d(@NotNull FallbackModeService service, @NotNull w moshi, @NotNull i.a staticTemplateSessionFactory) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        Intrinsics.checkNotNullParameter(staticTemplateSessionFactory, "staticTemplateSessionFactory");
        this.service = service;
        this.moshi = moshi;
        this.staticTemplateSessionFactory = staticTemplateSessionFactory;
    }

    @Override // rp.a
    @Nullable
    public Object a(@NotNull String str, @NotNull g0 g0Var, @NotNull eu.b<? super x<?>> bVar) {
        return h(str, g0Var, rp.h.Transition, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0111  */
    /* JADX WARN: Code duplicated, block: B:65:0x0115  */
    /* JADX WARN: Code duplicated, block: B:67:0x011f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0125  */
    /* JADX WARN: Code duplicated, block: B:71:0x0137  */
    /* JADX WARN: Code duplicated, block: B:73:0x0144  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // rp.a
    @Nullable
    public Object b(@NotNull InquiryAttributes inquiryAttributes, @NotNull eu.b<? super n<i>> bVar) {
        a aVar;
        String sessionToken;
        List<NextStep> list;
        FallbackModeService.StaticTemplate staticInquiryTemplate;
        NetworkCallResult networkCallResult;
        FallbackModeService.SessionIdResponse sessionIdResponse;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i10 = aVar.f10438y;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                aVar.f10438y = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                aVar = new a(bVar);
            }
        } else {
            aVar = new a(bVar);
        }
        Object objG = aVar.f10436w;
        Object objE = fu.c.e();
        int i11 = aVar.f10438y;
        String token = null;
        if (i11 == 0) {
            o.b(objG);
            String templateId = inquiryAttributes.getTemplateId();
            if ((templateId == null || templateId.length() == 0) && ((sessionToken = inquiryAttributes.getSessionToken()) == null || sessionToken.length() == 0)) {
                n.Companion companion = n.INSTANCE;
                return n.b(o.a(new rp.b("Expected templateId or session token to be non-null")));
            }
            l0 l0VarA = g1.a();
            b bVar2 = new b(inquiryAttributes, this, null);
            aVar.f10433t = inquiryAttributes;
            aVar.f10438y = 1;
            objG = av.i.g(l0VarA, bVar2, aVar);
            if (objG != objE) {
            }
            return objE;
        }
        if (i11 == 1) {
            inquiryAttributes = (InquiryAttributes) aVar.f10433t;
            o.b(objG);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) aVar.f10435v;
            o.b(objG);
        }
        networkCallResult = (NetworkCallResult) objG;
        if (!(networkCallResult instanceof NetworkCallResult.Failure)) {
            if (networkCallResult instanceof NetworkCallResult.Success) {
                throw new zt.l();
            }
            sessionIdResponse = (FallbackModeService.SessionIdResponse) ((NetworkCallResult.Success) networkCallResult).getResponse();
            if (sessionIdResponse != null) {
                token = sessionIdResponse.getToken();
            }
        }
        if (token == null) {
            n.Companion companion2 = n.INSTANCE;
            return n.b(o.a(new rp.b("Failed to create session")));
        }
        n.Companion companion3 = n.INSTANCE;
        return n.b(this.staticTemplateSessionFactory.a(list, token));
        NetworkCallResult networkCallResult2 = (NetworkCallResult) objG;
        if (networkCallResult2 instanceof NetworkCallResult.Failure) {
            n.Companion companion4 = n.INSTANCE;
            return n.b(o.a(new rp.b("Failed to check status")));
        }
        if (!(networkCallResult2 instanceof NetworkCallResult.Success)) {
            throw new zt.l();
        }
        FallbackModeService.StatusResponse statusResponse = (FallbackModeService.StatusResponse) ((NetworkCallResult.Success) networkCallResult2).getResponse();
        List<NextStep> listA = (statusResponse == null || (staticInquiryTemplate = statusResponse.getStaticInquiryTemplate()) == null) ? null : staticInquiryTemplate.a();
        if (listA == null || listA.isEmpty()) {
            n.Companion companion5 = n.INSTANCE;
            return n.b(o.a(new rp.b("Expected steps to contain at least one step")));
        }
        if (inquiryAttributes.getSessionToken() != null) {
            String strA = com.withpersona.sdk2.inquiry.internal.h.INSTANCE.a(inquiryAttributes.getSessionToken());
            if (strA == null) {
                strA = inquiryAttributes.getSessionToken();
            }
            n.Companion companion6 = n.INSTANCE;
            return n.b(this.staticTemplateSessionFactory.a(listA, strA));
        }
        String templateId2 = inquiryAttributes.getTemplateId();
        if (templateId2 == null || templateId2.length() == 0) {
            n.Companion companion7 = n.INSTANCE;
            return n.b(o.a(new rp.b("Template ID is required to create a fallback session without an existing session token")));
        }
        l0 l0VarA2 = g1.a();
        c cVar = new c(inquiryAttributes, null);
        aVar.f10433t = l.a(inquiryAttributes);
        aVar.f10434u = l.a(networkCallResult2);
        aVar.f10435v = listA;
        aVar.f10438y = 2;
        objG = av.i.g(l0VarA2, cVar, aVar);
        if (objG != objE) {
            list = listA;
            networkCallResult = (NetworkCallResult) objG;
            if (!(networkCallResult instanceof NetworkCallResult.Failure)) {
                if (networkCallResult instanceof NetworkCallResult.Success) {
                    throw new zt.l();
                }
                sessionIdResponse = (FallbackModeService.SessionIdResponse) ((NetworkCallResult.Success) networkCallResult).getResponse();
                if (sessionIdResponse != null) {
                    token = sessionIdResponse.getToken();
                }
            }
            if (token == null) {
                n.Companion companion8 = n.INSTANCE;
                return n.b(o.a(new rp.b("Failed to create session")));
            }
            n.Companion companion9 = n.INSTANCE;
            return n.b(this.staticTemplateSessionFactory.a(list, token));
        }
        return objE;
    }

    @Override // rp.a
    @Nullable
    public Object c(@NotNull String str, @NotNull g0 g0Var, @NotNull eu.b<? super x<?>> bVar) {
        return h(str, g0Var, rp.h.TransitionBack, bVar);
    }

    public final int f() {
        int i10 = this.requestCount + 1;
        this.requestCount = i10;
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final FallbackModeService getService() {
        return this.service;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0136, code lost:
    
        if (r0 == r7) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(java.lang.String r17, mv.g0 r18, rp.h r19, eu.b<? super sw.x<?>> r20) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.withpersona.sdk2.inquiry.internal.fallbackmode.d.h(java.lang.String, mv.g0, rp.h, eu.b):java.lang.Object");
    }
}
