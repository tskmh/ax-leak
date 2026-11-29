package com.roblox.client.ossearch;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import av.g1;
import av.l0;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.shortcuts.PinShortcutHandler;
import com.roblox.platform.http.postbody.notifications.SearchResultRequestItem;
import com.roblox.platform.http.postbody.notifications.SingleOSSearchResultPostBody;
import com.roblox.platform.http.returntypes.ossearch.SearchIndexItem;
import com.roblox.platform.http.returntypes.ossearch.SearchResultIdentifier;
import gu.f;
import gu.m;
import hj.ThumbnailResult;
import ok.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Pair;
import p001kotlin.Unit;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.DefaultConstructorMarker;
import p001kotlin.jvm.internal.Intrinsics;
import y5.j;
import y5.p0;
import y5.x;
import y5.z;
import zt.o;
import zt.s;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00182\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR(\u0010\u0017\u001a\u00020\u000e8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/roblox/client/ossearch/OSSearchSingleResultFetchWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", "Lcom/roblox/platform/http/postbody/notifications/SingleOSSearchResultPostBody;", "c", "()Lcom/roblox/platform/http/postbody/notifications/SingleOSSearchResultPostBody;", "Lav/l0;", "a", "Lav/l0;", "d", "()Lav/l0;", "setIoDispatcher$NativeShell_googleProdRelease", "(Lav/l0;)V", "getIoDispatcher$NativeShell_googleProdRelease$annotations", "()V", "ioDispatcher", "b", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OSSearchSingleResultFetchWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public l0 ioDispatcher;

    /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/roblox/client/ossearch/OSSearchSingleResultFetchWorker$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, PinShortcutHandler.EXTRA_PLACE_ID, BuildConfig.FLAVOR, "b", "(Landroid/content/Context;J)V", "a", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "WORK_NAME", "Ljava/lang/String;", "TAG", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            p0.Companion companion = p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.a(applicationContext).b("fetch_unique_search_result");
        }

        public final void b(@NotNull Context context, long placeId) {
            Intrinsics.checkNotNullParameter(context, "context");
            q.h("OSSearchSingleResultFetchWorker", "Scheduling immediate OS search index sync");
            p0.Companion companion = p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            p0 p0VarA = companion.a(applicationContext);
            j jVar = j.APPEND_OR_REPLACE;
            z.a aVar = new z.a(OSSearchSingleResultFetchWorker.class);
            Pair[] pairArr = {s.a("place_id", Long.valueOf(placeId))};
            androidx.work.b.a aVar2 = new androidx.work.b.a();
            Pair pair = pairArr[0];
            aVar2.b((String) pair.c(), pair.d());
            p0VarA.g("fetch_unique_search_result", jVar, aVar.o(aVar2.a()).k(new y5.d(x.CONNECTED, false, false, true, 6, null)).b());
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @f(c = "com.roblox.client.ossearch.OSSearchSingleResultFetchWorker", f = "OSSearchSingleResultFetchWorker.kt", l = {32, 35}, m = "doWork", v = 1)
    public static final class b extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f9050t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f9051u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f9053w;

        public b(eu.b<? super b> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9051u = obj;
            this.f9053w |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return OSSearchSingleResultFetchWorker.this.doWork(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lav/p0;", "Landroidx/work/c$a;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lav/p0;)Landroidx/work/c$a;"}, k = 3, mv = {2, 2, 0})
    @f(c = "com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$doWork$2", f = "OSSearchSingleResultFetchWorker.kt", l = {MotionEventCompat.AXIS_GENERIC_11, MotionEventCompat.AXIS_GENERIC_13, MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", v = 1)
    public static final class c extends m implements Function2<av.p0, eu.b<? super androidx.work.c.a>, Object> {
        public Object A;
        public Object B;
        public Object C;
        public int D;
        public int E;
        public /* synthetic */ Object F;
        public final /* synthetic */ e H;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f9054t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f9055u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f9056v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f9057w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Object f9058x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Object f9059y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public Object f9060z;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
        @f(c = "com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$doWork$2$1$1", f = "OSSearchSingleResultFetchWorker.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class a extends m implements Function2<av.p0, eu.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f9061t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ OSSearchSingleResultFetchWorker f9062u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ SearchIndexItem f9063v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public final /* synthetic */ ThumbnailResult f9064w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OSSearchSingleResultFetchWorker oSSearchSingleResultFetchWorker, SearchIndexItem searchIndexItem, ThumbnailResult thumbnailResult, eu.b<? super a> bVar) {
                super(2, bVar);
                this.f9062u = oSSearchSingleResultFetchWorker;
                this.f9063v = searchIndexItem;
                this.f9064w = thumbnailResult;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                return new a(this.f9062u, this.f9063v, this.f9064w, bVar);
            }

            @Override // p001kotlin.jvm.functions.Function2
            public final Object invoke(av.p0 p0Var, eu.b<? super Unit> bVar) {
                return ((a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                fu.c.e();
                if (this.f9061t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
                com.roblox.client.ossearch.d.Companion companion = com.roblox.client.ossearch.d.INSTANCE;
                Context applicationContext = this.f9062u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                com.roblox.client.ossearch.d dVarA = companion.a(applicationContext);
                Context applicationContext2 = this.f9062u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                dVarA.d(applicationContext2, this.f9063v, this.f9064w.getBitmap());
                return Unit.f21539a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(e eVar, eu.b<? super c> bVar) {
            super(2, bVar);
            this.H = eVar;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            c cVar = OSSearchSingleResultFetchWorker.this.new c(this.H, bVar);
            cVar.F = obj;
            return cVar;
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(av.p0 p0Var, eu.b<? super androidx.work.c.a> bVar) {
            return ((c) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0125 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:8:0x0042, B:40:0x01b5, B:30:0x011f, B:32:0x0125, B:36:0x0170, B:41:0x01c8, B:15:0x0084, B:18:0x00b1, B:29:0x0115, B:25:0x00df), top: B:107:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x0166  */
        /* JADX WARN: Code duplicated, block: B:35:0x0167  */
        /* JADX WARN: Code duplicated, block: B:39:0x01ad  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x01ad -> B:40:0x01b5). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.a
        public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            /*
                Method dump skipped, instruction units count: 813
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.roblox.client.ossearch.OSSearchSingleResultFetchWorker.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", "Lcom/roblox/client/ossearch/e;", "<anonymous>", "(Lav/p0;)Lcom/roblox/client/ossearch/e;"}, k = 3, mv = {2, 2, 0})
    @f(c = "com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$doWork$thumbnailCache$1", f = "OSSearchSingleResultFetchWorker.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class d extends m implements Function2<av.p0, eu.b<? super e>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f9065t;

        public d(eu.b<? super d> bVar) {
            super(2, bVar);
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new d(bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(av.p0 p0Var, eu.b<? super e> bVar) {
            return ((d) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f9065t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            return e.INSTANCE.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OSSearchSingleResultFetchWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.ioDispatcher = g1.b();
    }

    public final SingleOSSearchResultPostBody c() {
        Long lValueOf = Long.valueOf(getInputData().f("place_id", -1L));
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return new SingleOSSearchResultPostBody(p001kotlin.collections.o.d(new SearchResultRequestItem(new SearchResultIdentifier(lValueOf))));
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final l0 getIoDispatcher() {
        return this.ioDispatcher;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r7 == r1) goto L21;
     */
    @Override // androidx.work.CoroutineWorker
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(@org.jetbrains.annotations.NotNull eu.b<? super androidx.work.c.a> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.roblox.client.ossearch.OSSearchSingleResultFetchWorker.b
            if (r0 == 0) goto L13
            r0 = r7
            com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$b r0 = (com.roblox.client.ossearch.OSSearchSingleResultFetchWorker.b) r0
            int r1 = r0.f9053w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9053w = r1
            goto L18
        L13:
            com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$b r0 = new com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f9051u
            java.lang.Object r1 = fu.c.e()
            int r2 = r0.f9053w
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r0 = r0.f9050t
            com.roblox.client.ossearch.e r0 = (com.roblox.client.ossearch.e) r0
            zt.o.b(r7)
            goto L6d
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L39:
            zt.o.b(r7)
            goto L57
        L3d:
            zt.o.b(r7)
            java.lang.String r7 = "OSSearchSingleResultFetchWorker"
            java.lang.String r2 = "Starting OS search result fetch"
            ok.q.h(r7, r2)
            av.l0 r7 = r6.ioDispatcher
            com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$d r2 = new com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$d
            r2.<init>(r3)
            r0.f9053w = r5
            java.lang.Object r7 = av.i.g(r7, r2, r0)
            if (r7 != r1) goto L57
            goto L6c
        L57:
            com.roblox.client.ossearch.e r7 = (com.roblox.client.ossearch.e) r7
            com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$c r2 = new com.roblox.client.ossearch.OSSearchSingleResultFetchWorker$c
            r2.<init>(r7, r3)
            java.lang.Object r7 = gu.l.a(r7)
            r0.f9050t = r7
            r0.f9053w = r4
            java.lang.Object r7 = av.q0.g(r2, r0)
            if (r7 != r1) goto L6d
        L6c:
            return r1
        L6d:
            java.lang.String r0 = "coroutineScope(...)"
            p001kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.roblox.client.ossearch.OSSearchSingleResultFetchWorker.doWork(eu.b):java.lang.Object");
    }
}
