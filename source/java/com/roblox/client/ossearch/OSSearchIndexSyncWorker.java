package com.roblox.client.ossearch;

import android.content.Context;
import androidx.core.text.HtmlCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import av.g1;
import av.l0;
import cl.g;
import com.github.luben.zstd.BuildConfig;
import com.roblox.platform.http.interfaces.NotificationsInterface;
import com.roblox.platform.http.returntypes.ossearch.SearchIndexItem;
import com.roblox.platform.http.returntypes.ossearch.SearchIndexItemsResult;
import gu.l;
import gu.m;
import hj.ThumbnailResult;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import ok.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Pair;
import p001kotlin.Unit;
import p001kotlin.collections.CollectionsKt;
import p001kotlin.collections.p;
import p001kotlin.jvm.functions.Function0;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.DefaultConstructorMarker;
import p001kotlin.jvm.internal.Intrinsics;
import p001kotlin.jvm.internal.k;
import y5.g0;
import y5.i;
import y5.j;
import y5.p0;
import y5.x;
import y5.z;
import zt.n;
import zt.o;
import zt.s;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 \u000e2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR(\u0010\u0014\u001a\u00020\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\f\u0010\r\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R.\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/roblox/client/ossearch/OSSearchIndexSyncWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", "Lav/l0;", "a", "Lav/l0;", "c", "()Lav/l0;", "setIoDispatcher$NativeShell_googleProdRelease", "(Lav/l0;)V", "getIoDispatcher$NativeShell_googleProdRelease$annotations", "()V", "ioDispatcher", "Lkotlin/Function0;", BuildConfig.FLAVOR, "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "setClock$NativeShell_googleProdRelease", "(Lkotlin/jvm/functions/Function0;)V", "getClock$NativeShell_googleProdRelease$annotations", "clock", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OSSearchIndexSyncWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public l0 ioDispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Function0<Long> clock;

    /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchIndexSyncWorker$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/roblox/client/ossearch/OSSearchIndexSyncWorker$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "c", "(Landroid/content/Context;)V", "d", "b", "a", BuildConfig.FLAVOR, "PERIODIC_SYNC_WORK_NAME", "Ljava/lang/String;", "IMMEDIATE_SYNC_WORK_NAME", "TAG", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            p0.Companion companion = p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.a(applicationContext).b("fetch_search_results");
        }

        public final void b(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            p0.Companion companion = p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.a(applicationContext).b("periodic_fetch_search_results");
        }

        public final void c(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            q.h("OSSearchIndexSyncWorker", "Scheduling immediate OS search index sync");
            p0.Companion companion = p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.a(applicationContext).g("fetch_search_results", j.KEEP, new z.a(OSSearchIndexSyncWorker.class).k(new y5.d(x.CONNECTED, false, true, true, 2, null)).b());
        }

        public final void d(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            q.h("OSSearchIndexSyncWorker", "Scheduling periodic OS search index sync");
            Duration durationOfDays = Duration.ofDays(1L);
            p0.Companion companion = p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            p0 p0VarA = companion.a(applicationContext);
            i iVar = i.KEEP;
            Intrinsics.checkNotNull(durationOfDays);
            p0VarA.e("periodic_fetch_search_results", iVar, new g0.a(OSSearchIndexSyncWorker.class, durationOfDays).k(new y5.d(x.CONNECTED, false, true, true, 2, null)).b());
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b extends k implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f9021a = new b();

        public b() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // p001kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker", f = "OSSearchIndexSyncWorker.kt", l = {MotionEventCompat.AXIS_GENERIC_3, MotionEventCompat.AXIS_GENERIC_11, MotionEventCompat.AXIS_GENERIC_14}, m = "doWork", v = 1)
    public static final class c extends gu.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public long f9022t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f9023u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public /* synthetic */ Object f9024v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f9026x;

        public c(eu.b<? super c> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9024v = obj;
            this.f9026x |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return OSSearchIndexSyncWorker.this.doWork(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lav/p0;", "Landroidx/work/c$a;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lav/p0;)Landroidx/work/c$a;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$2", f = "OSSearchIndexSyncWorker.kt", l = {48, 49, 52, HtmlCompat.FROM_HTML_MODE_COMPACT, 64}, m = "invokeSuspend", v = 1)
    public static final class d extends m implements Function2<av.p0, eu.b<? super androidx.work.c.a>, Object> {
        public /* synthetic */ Object A;
        public final /* synthetic */ com.roblox.client.ossearch.e C;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f9027t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f9028u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f9029v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f9030w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f9031x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f9032y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f9033z;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
        @gu.f(c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$2$1$1", f = "OSSearchIndexSyncWorker.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class a extends m implements Function2<av.p0, eu.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f9034t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ OSSearchIndexSyncWorker f9035u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OSSearchIndexSyncWorker oSSearchIndexSyncWorker, eu.b<? super a> bVar) {
                super(2, bVar);
                this.f9035u = oSSearchIndexSyncWorker;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                return new a(this.f9035u, bVar);
            }

            @Override // p001kotlin.jvm.functions.Function2
            public final Object invoke(av.p0 p0Var, eu.b<? super Unit> bVar) {
                return ((a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                fu.c.e();
                if (this.f9034t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
                com.roblox.client.ossearch.d.Companion companion = com.roblox.client.ossearch.d.INSTANCE;
                Context applicationContext = this.f9035u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                com.roblox.client.ossearch.d dVarA = companion.a(applicationContext);
                Context applicationContext2 = this.f9035u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                dVarA.b(applicationContext2);
                return Unit.f21539a;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
        @gu.f(c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$2$1$2", f = "OSSearchIndexSyncWorker.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class b extends m implements Function2<av.p0, eu.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f9036t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ OSSearchIndexSyncWorker f9037u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ List<Pair<SearchIndexItem, ThumbnailResult>> f9038v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public final /* synthetic */ SearchIndexItemsResult f9039w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OSSearchIndexSyncWorker oSSearchIndexSyncWorker, List<Pair<SearchIndexItem, ThumbnailResult>> list, SearchIndexItemsResult searchIndexItemsResult, eu.b<? super b> bVar) {
                super(2, bVar);
                this.f9037u = oSSearchIndexSyncWorker;
                this.f9038v = list;
                this.f9039w = searchIndexItemsResult;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                return new b(this.f9037u, this.f9038v, this.f9039w, bVar);
            }

            @Override // p001kotlin.jvm.functions.Function2
            public final Object invoke(av.p0 p0Var, eu.b<? super Unit> bVar) {
                return ((b) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                fu.c.e();
                if (this.f9036t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
                com.roblox.client.ossearch.d.Companion companion = com.roblox.client.ossearch.d.INSTANCE;
                Context applicationContext = this.f9037u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                com.roblox.client.ossearch.d dVarA = companion.a(applicationContext);
                Context applicationContext2 = this.f9037u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                List<Pair<SearchIndexItem, ThumbnailResult>> list = this.f9038v;
                ArrayList arrayList = new ArrayList(p001kotlin.collections.q.u(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    arrayList.add(s.a((SearchIndexItem) pair.a(), ((ThumbnailResult) pair.b()).getBitmap()));
                }
                dVarA.c(applicationContext2, arrayList);
                com.roblox.client.ossearch.b bVar = com.roblox.client.ossearch.b.f9072a;
                Context applicationContext3 = this.f9037u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                bVar.e(applicationContext3, this.f9037u.b().invoke().longValue() + (((long) this.f9039w.getRefreshIntervalSeconds()) * 1000));
                return Unit.f21539a;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)I"}, k = 3, mv = {2, 2, 0})
        @gu.f(c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$2$1$availableShortcuts$1", f = "OSSearchIndexSyncWorker.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class c extends m implements Function2<av.p0, eu.b<? super Integer>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f9040t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ OSSearchIndexSyncWorker f9041u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(OSSearchIndexSyncWorker oSSearchIndexSyncWorker, eu.b<? super c> bVar) {
                super(2, bVar);
                this.f9041u = oSSearchIndexSyncWorker;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                return new c(this.f9041u, bVar);
            }

            @Override // p001kotlin.jvm.functions.Function2
            public final Object invoke(av.p0 p0Var, eu.b<? super Integer> bVar) {
                return ((c) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                fu.c.e();
                if (this.f9040t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
                Context applicationContext = this.f9041u.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return gu.b.c(hj.c.b(applicationContext));
            }
        }

        /* JADX INFO: renamed from: com.roblox.client.ossearch.OSSearchIndexSyncWorker$d$d, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lav/p0;", "Lkotlin/Pair;", "Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;", "Lhj/h;", "<anonymous>", "(Lav/p0;)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
        @gu.f(c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$2$1$indexResults$1$1", f = "OSSearchIndexSyncWorker.kt", l = {59}, m = "invokeSuspend", v = 1)
        public static final class C0149d extends m implements Function2<av.p0, eu.b<? super Pair<? extends SearchIndexItem, ? extends ThumbnailResult>>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public int f9042t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final /* synthetic */ SearchIndexItem f9043u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final /* synthetic */ com.roblox.client.ossearch.e f9044v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public final /* synthetic */ OSSearchIndexSyncWorker f9045w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0149d(SearchIndexItem searchIndexItem, com.roblox.client.ossearch.e eVar, OSSearchIndexSyncWorker oSSearchIndexSyncWorker, eu.b<? super C0149d> bVar) {
                super(2, bVar);
                this.f9043u = searchIndexItem;
                this.f9044v = eVar;
                this.f9045w = oSSearchIndexSyncWorker;
            }

            @Override // gu.a
            public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
                return new C0149d(this.f9043u, this.f9044v, this.f9045w, bVar);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(av.p0 p0Var, eu.b<? super Pair<SearchIndexItem, ThumbnailResult>> bVar) {
                return ((C0149d) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
            }

            @Override // gu.a
            public final Object invokeSuspend(Object obj) {
                Object objE = fu.c.e();
                int i10 = this.f9042t;
                if (i10 == 0) {
                    o.b(obj);
                    SearchIndexItem searchIndexItem = this.f9043u;
                    com.roblox.client.ossearch.e eVar = this.f9044v;
                    l0 ioDispatcher = this.f9045w.getIoDispatcher();
                    Context applicationContext = this.f9045w.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    this.f9042t = 1;
                    obj = hj.c.d(searchIndexItem, eVar, ioDispatcher, applicationContext, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o.b(obj);
                }
                return s.a(this.f9043u, (ThumbnailResult) obj);
            }

            @Override // p001kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(av.p0 p0Var, eu.b<? super Pair<? extends SearchIndexItem, ? extends ThumbnailResult>> bVar) {
                return invoke2(p0Var, (eu.b<? super Pair<SearchIndexItem, ThumbnailResult>>) bVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(com.roblox.client.ossearch.e eVar, eu.b<? super d> bVar) {
            super(2, bVar);
            this.C = eVar;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            d dVar = OSSearchIndexSyncWorker.this.new d(this.C, bVar);
            dVar.A = obj;
            return dVar;
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(av.p0 p0Var, eu.b<? super androidx.work.c.a> bVar) {
            return ((d) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        /* JADX WARN: Code duplicated, block: B:105:0x02d6  */
        /* JADX WARN: Code duplicated, block: B:108:0x02e1  */
        /* JADX WARN: Code duplicated, block: B:114:0x031a  */
        /* JADX WARN: Code duplicated, block: B:116:0x031e  */
        /* JADX WARN: Code duplicated, block: B:117:0x0328  */
        /* JADX WARN: Code duplicated, block: B:122:0x02f3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:125:0x02db A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:128:0x02bd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:132:0x02a5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:135:0x026f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:140:0x0257 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:145:0x0237 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:148:0x0221 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:39:0x0119  */
        /* JADX WARN: Code duplicated, block: B:40:0x011b  */
        /* JADX WARN: Code duplicated, block: B:44:0x0144 A[Catch: all -> 0x0030, LOOP:4: B:42:0x013e->B:44:0x0144, LOOP_END, TryCatch #0 {all -> 0x0030, blocks: (B:10:0x002b, B:53:0x01b7, B:17:0x004b, B:49:0x018c, B:20:0x0064, B:41:0x011d, B:42:0x013e, B:44:0x0144, B:45:0x0167, B:23:0x0081, B:37:0x00f8, B:26:0x0094, B:33:0x00cf, B:29:0x00a9), top: B:119:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0186  */
        /* JADX WARN: Code duplicated, block: B:48:0x0187  */
        /* JADX WARN: Code duplicated, block: B:52:0x01b5  */
        /* JADX WARN: Code duplicated, block: B:58:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:63:0x021c  */
        /* JADX WARN: Code duplicated, block: B:66:0x0227  */
        /* JADX WARN: Code duplicated, block: B:77:0x0252  */
        /* JADX WARN: Code duplicated, block: B:80:0x025d  */
        /* JADX WARN: Code duplicated, block: B:92:0x02a0  */
        /* JADX WARN: Code duplicated, block: B:95:0x02ab  */
        /* JADX WARN: Instruction removed from duplicated block: B:117:0x0328, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:58:0x01d2, please report this as an issue */
        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            Throwable thE;
            List<SearchIndexItem> searchIndexItems;
            Iterator<T> it;
            int i10;
            List<Pair> list;
            boolean z10;
            int i11;
            Iterator it2;
            int i12;
            Iterator it3;
            int i13;
            Object objFetchOSSearchResults;
            OSSearchIndexSyncWorker oSSearchIndexSyncWorker;
            int i14;
            com.roblox.client.ossearch.e eVar;
            av.p0 p0Var;
            SearchIndexItemsResult searchIndexItemsResult;
            av.p0 p0Var2;
            com.roblox.client.ossearch.e eVar2;
            OSSearchIndexSyncWorker oSSearchIndexSyncWorker2;
            Object objG;
            com.roblox.client.ossearch.e eVar3;
            OSSearchIndexSyncWorker oSSearchIndexSyncWorker3;
            int iIntValue;
            ArrayList arrayList;
            Iterator it4;
            Object objA;
            int i15;
            int i16;
            SearchIndexItemsResult searchIndexItemsResult2;
            av.p0 p0Var3;
            OSSearchIndexSyncWorker oSSearchIndexSyncWorker4;
            List list2;
            l0 ioDispatcher;
            b bVar;
            List list3;
            SearchIndexItemsResult searchIndexItemsResult3;
            av.p0 p0Var4 = (av.p0) this.A;
            Object objE = fu.c.e();
            int i17 = this.f9033z;
            try {
                if (i17 == 0) {
                    o.b(obj);
                    com.roblox.client.ossearch.a.f9066a.e();
                    OSSearchIndexSyncWorker oSSearchIndexSyncWorker5 = OSSearchIndexSyncWorker.this;
                    com.roblox.client.ossearch.e eVar4 = this.C;
                    n.Companion companion = n.INSTANCE;
                    NotificationsInterface notificationsInterfaceG = g.d().g();
                    this.A = l.a(p0Var4);
                    this.f9027t = oSSearchIndexSyncWorker5;
                    this.f9028u = eVar4;
                    this.f9029v = p0Var4;
                    this.f9031x = 0;
                    this.f9033z = 1;
                    objFetchOSSearchResults = notificationsInterfaceG.fetchOSSearchResults(this);
                    if (objFetchOSSearchResults != objE) {
                        oSSearchIndexSyncWorker = oSSearchIndexSyncWorker5;
                        i14 = 0;
                        eVar = eVar4;
                        p0Var = p0Var4;
                    }
                    return objE;
                }
                if (i17 == 1) {
                    i14 = this.f9031x;
                    av.p0 p0Var5 = (av.p0) this.f9029v;
                    com.roblox.client.ossearch.e eVar5 = (com.roblox.client.ossearch.e) this.f9028u;
                    OSSearchIndexSyncWorker oSSearchIndexSyncWorker6 = (OSSearchIndexSyncWorker) this.f9027t;
                    o.b(obj);
                    oSSearchIndexSyncWorker = oSSearchIndexSyncWorker6;
                    eVar = eVar5;
                    p0Var = p0Var5;
                    objFetchOSSearchResults = obj;
                } else {
                    if (i17 == 2) {
                        i14 = this.f9031x;
                        searchIndexItemsResult = (SearchIndexItemsResult) this.f9030w;
                        p0Var2 = (av.p0) this.f9029v;
                        eVar2 = (com.roblox.client.ossearch.e) this.f9028u;
                        oSSearchIndexSyncWorker2 = (OSSearchIndexSyncWorker) this.f9027t;
                        o.b(obj);
                        l0 ioDispatcher2 = oSSearchIndexSyncWorker2.getIoDispatcher();
                        c cVar = new c(oSSearchIndexSyncWorker2, null);
                        this.A = l.a(p0Var4);
                        this.f9027t = oSSearchIndexSyncWorker2;
                        this.f9028u = eVar2;
                        this.f9029v = p0Var2;
                        this.f9030w = searchIndexItemsResult;
                        this.f9031x = i14;
                        this.f9033z = 3;
                        objG = av.i.g(ioDispatcher2, cVar, this);
                        if (objG == objE) {
                            eVar3 = eVar2;
                            oSSearchIndexSyncWorker3 = oSSearchIndexSyncWorker2;
                            iIntValue = ((Number) objG).intValue();
                            List listH0 = CollectionsKt.H0(searchIndexItemsResult.getSearchIndexItems(), iIntValue);
                            arrayList = new ArrayList(p001kotlin.collections.q.u(listH0, 10));
                            it4 = listH0.iterator();
                            while (it4.hasNext()) {
                                ArrayList arrayList2 = arrayList;
                                arrayList2.add(av.k.b(p0Var2, null, null, new C0149d((SearchIndexItem) it4.next(), eVar3, oSSearchIndexSyncWorker3, null), 3, null));
                                arrayList = arrayList2;
                                eVar3 = eVar3;
                            }
                            this.A = l.a(p0Var4);
                            this.f9027t = oSSearchIndexSyncWorker3;
                            this.f9028u = l.a(p0Var2);
                            this.f9029v = searchIndexItemsResult;
                            this.f9030w = null;
                            this.f9031x = i14;
                            this.f9032y = iIntValue;
                            this.f9033z = 4;
                            objA = av.f.a(arrayList, this);
                            if (objA != objE) {
                                i15 = i14;
                                i16 = iIntValue;
                                searchIndexItemsResult2 = searchIndexItemsResult;
                                p0Var3 = p0Var2;
                                oSSearchIndexSyncWorker4 = oSSearchIndexSyncWorker3;
                                list2 = (List) objA;
                                ioDispatcher = oSSearchIndexSyncWorker4.getIoDispatcher();
                                bVar = new b(oSSearchIndexSyncWorker4, list2, searchIndexItemsResult2, null);
                                this.A = l.a(p0Var4);
                                this.f9027t = l.a(p0Var3);
                                this.f9028u = searchIndexItemsResult2;
                                this.f9029v = list2;
                                this.f9031x = i15;
                                this.f9032y = i16;
                                this.f9033z = 5;
                                if (av.i.g(ioDispatcher, bVar, this) != objE) {
                                    list3 = list2;
                                    searchIndexItemsResult3 = searchIndexItemsResult2;
                                }
                            }
                        }
                        return objE;
                    }
                    if (i17 == 3) {
                        i14 = this.f9031x;
                        SearchIndexItemsResult searchIndexItemsResult4 = (SearchIndexItemsResult) this.f9030w;
                        av.p0 p0Var6 = (av.p0) this.f9029v;
                        com.roblox.client.ossearch.e eVar6 = (com.roblox.client.ossearch.e) this.f9028u;
                        OSSearchIndexSyncWorker oSSearchIndexSyncWorker7 = (OSSearchIndexSyncWorker) this.f9027t;
                        o.b(obj);
                        eVar3 = eVar6;
                        oSSearchIndexSyncWorker3 = oSSearchIndexSyncWorker7;
                        p0Var2 = p0Var6;
                        searchIndexItemsResult = searchIndexItemsResult4;
                        objG = obj;
                        iIntValue = ((Number) objG).intValue();
                        List listH1 = CollectionsKt.H0(searchIndexItemsResult.getSearchIndexItems(), iIntValue);
                        arrayList = new ArrayList(p001kotlin.collections.q.u(listH1, 10));
                        it4 = listH1.iterator();
                        while (it4.hasNext()) {
                            ArrayList arrayList3 = arrayList;
                            arrayList3.add(av.k.b(p0Var2, null, null, new C0149d((SearchIndexItem) it4.next(), eVar3, oSSearchIndexSyncWorker3, null), 3, null));
                            arrayList = arrayList3;
                            eVar3 = eVar3;
                        }
                        this.A = l.a(p0Var4);
                        this.f9027t = oSSearchIndexSyncWorker3;
                        this.f9028u = l.a(p0Var2);
                        this.f9029v = searchIndexItemsResult;
                        this.f9030w = null;
                        this.f9031x = i14;
                        this.f9032y = iIntValue;
                        this.f9033z = 4;
                        objA = av.f.a(arrayList, this);
                        if (objA != objE) {
                            i15 = i14;
                            i16 = iIntValue;
                            searchIndexItemsResult2 = searchIndexItemsResult;
                            p0Var3 = p0Var2;
                            oSSearchIndexSyncWorker4 = oSSearchIndexSyncWorker3;
                            list2 = (List) objA;
                            ioDispatcher = oSSearchIndexSyncWorker4.getIoDispatcher();
                            bVar = new b(oSSearchIndexSyncWorker4, list2, searchIndexItemsResult2, null);
                            this.A = l.a(p0Var4);
                            this.f9027t = l.a(p0Var3);
                            this.f9028u = searchIndexItemsResult2;
                            this.f9029v = list2;
                            this.f9031x = i15;
                            this.f9032y = i16;
                            this.f9033z = 5;
                            if (av.i.g(ioDispatcher, bVar, this) != objE) {
                                list3 = list2;
                                searchIndexItemsResult3 = searchIndexItemsResult2;
                            }
                        }
                        return objE;
                    }
                    if (i17 == 4) {
                        i16 = this.f9032y;
                        i15 = this.f9031x;
                        searchIndexItemsResult2 = (SearchIndexItemsResult) this.f9029v;
                        p0Var3 = (av.p0) this.f9028u;
                        oSSearchIndexSyncWorker4 = (OSSearchIndexSyncWorker) this.f9027t;
                        o.b(obj);
                        objA = obj;
                        list2 = (List) objA;
                        ioDispatcher = oSSearchIndexSyncWorker4.getIoDispatcher();
                        bVar = new b(oSSearchIndexSyncWorker4, list2, searchIndexItemsResult2, null);
                        this.A = l.a(p0Var4);
                        this.f9027t = l.a(p0Var3);
                        this.f9028u = searchIndexItemsResult2;
                        this.f9029v = list2;
                        this.f9031x = i15;
                        this.f9032y = i16;
                        this.f9033z = 5;
                        if (av.i.g(ioDispatcher, bVar, this) != objE) {
                            list3 = list2;
                            searchIndexItemsResult3 = searchIndexItemsResult2;
                        }
                        return objE;
                    }
                    if (i17 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list3 = (List) this.f9029v;
                    searchIndexItemsResult3 = (SearchIndexItemsResult) this.f9028u;
                    o.b(obj);
                }
                objB = n.b(s.a(searchIndexItemsResult3, list3));
                thE = n.e(objB);
                if (thE == null) {
                    if (thE instanceof CancellationException) {
                        androidx.work.c.a aVarA = androidx.work.c.a.a();
                        Intrinsics.checkNotNullExpressionValue(aVarA, "failure(...)");
                        return aVarA;
                    }
                    q.e("OSSearchIndexSyncWorker", "Error syncing OS search results: " + thE.getMessage());
                    androidx.work.c.a aVarC = androidx.work.c.a.c();
                    Intrinsics.checkNotNullExpressionValue(aVarC, "retry(...)");
                    return aVarC;
                }
                Pair pair = (Pair) objB;
                SearchIndexItemsResult searchIndexItemsResult5 = (SearchIndexItemsResult) pair.a();
                List list4 = (List) pair.b();
                q.h("OSSearchIndexSyncWorker", "OS search index sync completed. Set " + list4.size() + " shortcuts.");
                com.roblox.client.ossearch.a aVar = com.roblox.client.ossearch.a.f9066a;
                int size = searchIndexItemsResult5.getSearchIndexItems().size();
                searchIndexItems = searchIndexItemsResult5.getSearchIndexItems();
                if ((searchIndexItems instanceof Collection) || !searchIndexItems.isEmpty()) {
                    it = searchIndexItems.iterator();
                    int i18 = 0;
                    while (it.hasNext()) {
                        if (((SearchIndexItem) it.next()).getThumbnailUrl().length() <= 0 && (i18 = i18 + 1) < 0) {
                            p.s();
                        }
                    }
                    i10 = i18;
                } else {
                    i10 = 0;
                }
                list = list4;
                z10 = list instanceof Collection;
                if (z10 || !list.isEmpty()) {
                    i11 = 0;
                    for (Pair pair2 : list) {
                        if (((ThumbnailResult) pair2.d()).getFromCache() && ((ThumbnailResult) pair2.d()).getBitmap() != null && (i11 = i11 + 1) < 0) {
                            p.s();
                        }
                    }
                } else {
                    i11 = 0;
                }
                com.roblox.client.ossearch.a.SyncMetrics syncMetrics = new com.roblox.client.ossearch.a.SyncMetrics(size, i10, i11, null, null, list4.size(), 24, null);
                if (z10 || !list.isEmpty()) {
                    it2 = list.iterator();
                    i12 = 0;
                    while (it2.hasNext()) {
                        if (!((ThumbnailResult) ((Pair) it2.next()).d()).getFromCache() && (i12 = i12 + 1) < 0) {
                            p.s();
                        }
                    }
                } else {
                    i12 = 0;
                }
                Integer numC = gu.b.c(i12);
                if (z10 || !list.isEmpty()) {
                    it3 = list.iterator();
                    i13 = 0;
                    while (it3.hasNext()) {
                        if (((ThumbnailResult) ((Pair) it3.next()).d()).getBitmap() != null && (i13 = i13 + 1) < 0) {
                            p.s();
                        }
                    }
                } else {
                    i13 = 0;
                }
                aVar.d(com.roblox.client.ossearch.a.SyncMetrics.b(syncMetrics, 0, 0, 0, numC, gu.b.c(i13), 0, 39, null));
                androidx.work.c.a aVarD = androidx.work.c.a.d();
                Intrinsics.checkNotNull(aVarD);
                return aVarD;
                SearchIndexItemsResult searchIndexItemsResult6 = (SearchIndexItemsResult) objFetchOSSearchResults;
                l0 ioDispatcher3 = oSSearchIndexSyncWorker.getIoDispatcher();
                a aVar2 = new a(oSSearchIndexSyncWorker, null);
                this.A = l.a(p0Var4);
                this.f9027t = oSSearchIndexSyncWorker;
                this.f9028u = eVar;
                this.f9029v = p0Var;
                this.f9030w = searchIndexItemsResult6;
                this.f9031x = i14;
                this.f9033z = 2;
                if (av.i.g(ioDispatcher3, aVar2, this) != objE) {
                    searchIndexItemsResult = searchIndexItemsResult6;
                    p0Var2 = p0Var;
                    eVar2 = eVar;
                    oSSearchIndexSyncWorker2 = oSSearchIndexSyncWorker;
                    l0 ioDispatcher4 = oSSearchIndexSyncWorker2.getIoDispatcher();
                    c cVar2 = new c(oSSearchIndexSyncWorker2, null);
                    this.A = l.a(p0Var4);
                    this.f9027t = oSSearchIndexSyncWorker2;
                    this.f9028u = eVar2;
                    this.f9029v = p0Var2;
                    this.f9030w = searchIndexItemsResult;
                    this.f9031x = i14;
                    this.f9033z = 3;
                    objG = av.i.g(ioDispatcher4, cVar2, this);
                    if (objG == objE) {
                        eVar3 = eVar2;
                        oSSearchIndexSyncWorker3 = oSSearchIndexSyncWorker2;
                        iIntValue = ((Number) objG).intValue();
                        List listH2 = CollectionsKt.H0(searchIndexItemsResult.getSearchIndexItems(), iIntValue);
                        arrayList = new ArrayList(p001kotlin.collections.q.u(listH2, 10));
                        it4 = listH2.iterator();
                        while (it4.hasNext()) {
                            ArrayList arrayList4 = arrayList;
                            arrayList4.add(av.k.b(p0Var2, null, null, new C0149d((SearchIndexItem) it4.next(), eVar3, oSSearchIndexSyncWorker3, null), 3, null));
                            arrayList = arrayList4;
                            eVar3 = eVar3;
                        }
                        this.A = l.a(p0Var4);
                        this.f9027t = oSSearchIndexSyncWorker3;
                        this.f9028u = l.a(p0Var2);
                        this.f9029v = searchIndexItemsResult;
                        this.f9030w = null;
                        this.f9031x = i14;
                        this.f9032y = iIntValue;
                        this.f9033z = 4;
                        objA = av.f.a(arrayList, this);
                        if (objA != objE) {
                            i15 = i14;
                            i16 = iIntValue;
                            searchIndexItemsResult2 = searchIndexItemsResult;
                            p0Var3 = p0Var2;
                            oSSearchIndexSyncWorker4 = oSSearchIndexSyncWorker3;
                            list2 = (List) objA;
                            ioDispatcher = oSSearchIndexSyncWorker4.getIoDispatcher();
                            bVar = new b(oSSearchIndexSyncWorker4, list2, searchIndexItemsResult2, null);
                            this.A = l.a(p0Var4);
                            this.f9027t = l.a(p0Var3);
                            this.f9028u = searchIndexItemsResult2;
                            this.f9029v = list2;
                            this.f9031x = i15;
                            this.f9032y = i16;
                            this.f9033z = 5;
                            if (av.i.g(ioDispatcher, bVar, this) != objE) {
                                list3 = list2;
                                searchIndexItemsResult3 = searchIndexItemsResult2;
                                objB = n.b(s.a(searchIndexItemsResult3, list3));
                                thE = n.e(objB);
                                if (thE == null) {
                                    if (thE instanceof CancellationException) {
                                        androidx.work.c.a aVarA2 = androidx.work.c.a.a();
                                        Intrinsics.checkNotNullExpressionValue(aVarA2, "failure(...)");
                                        return aVarA2;
                                    }
                                    q.e("OSSearchIndexSyncWorker", "Error syncing OS search results: " + thE.getMessage());
                                    androidx.work.c.a aVarC2 = androidx.work.c.a.c();
                                    Intrinsics.checkNotNullExpressionValue(aVarC2, "retry(...)");
                                    return aVarC2;
                                }
                                Pair pair3 = (Pair) objB;
                                SearchIndexItemsResult searchIndexItemsResult7 = (SearchIndexItemsResult) pair3.a();
                                List list5 = (List) pair3.b();
                                q.h("OSSearchIndexSyncWorker", "OS search index sync completed. Set " + list5.size() + " shortcuts.");
                                com.roblox.client.ossearch.a aVar3 = com.roblox.client.ossearch.a.f9066a;
                                int size2 = searchIndexItemsResult7.getSearchIndexItems().size();
                                searchIndexItems = searchIndexItemsResult7.getSearchIndexItems();
                                if (searchIndexItems instanceof Collection) {
                                    it = searchIndexItems.iterator();
                                    int i19 = 0;
                                    while (it.hasNext()) {
                                        if (((SearchIndexItem) it.next()).getThumbnailUrl().length() <= 0) {
                                        }
                                    }
                                    i10 = i19;
                                } else {
                                    it = searchIndexItems.iterator();
                                    int i110 = 0;
                                    while (it.hasNext()) {
                                        if (((SearchIndexItem) it.next()).getThumbnailUrl().length() <= 0) {
                                        }
                                    }
                                    i10 = i110;
                                }
                                list = list5;
                                z10 = list instanceof Collection;
                                if (z10) {
                                    i11 = 0;
                                    while (r5.hasNext()) {
                                        if (((ThumbnailResult) pair2.d()).getFromCache()) {
                                        }
                                    }
                                } else {
                                    i11 = 0;
                                    while (r5.hasNext()) {
                                        if (((ThumbnailResult) pair2.d()).getFromCache()) {
                                        }
                                    }
                                }
                                com.roblox.client.ossearch.a.SyncMetrics syncMetrics2 = new com.roblox.client.ossearch.a.SyncMetrics(size2, i10, i11, null, null, list5.size(), 24, null);
                                if (z10) {
                                    it2 = list.iterator();
                                    i12 = 0;
                                    while (it2.hasNext()) {
                                        if (!((ThumbnailResult) ((Pair) it2.next()).d()).getFromCache()) {
                                        }
                                    }
                                } else {
                                    it2 = list.iterator();
                                    i12 = 0;
                                    while (it2.hasNext()) {
                                        if (!((ThumbnailResult) ((Pair) it2.next()).d()).getFromCache()) {
                                        }
                                    }
                                }
                                Integer numC2 = gu.b.c(i12);
                                if (z10) {
                                    it3 = list.iterator();
                                    i13 = 0;
                                    while (it3.hasNext()) {
                                        if (((ThumbnailResult) ((Pair) it3.next()).d()).getBitmap() != null) {
                                        }
                                    }
                                } else {
                                    it3 = list.iterator();
                                    i13 = 0;
                                    while (it3.hasNext()) {
                                        if (((ThumbnailResult) ((Pair) it3.next()).d()).getBitmap() != null) {
                                        }
                                    }
                                }
                                aVar3.d(com.roblox.client.ossearch.a.SyncMetrics.b(syncMetrics2, 0, 0, 0, numC2, gu.b.c(i13), 0, 39, null));
                                androidx.work.c.a aVarD2 = androidx.work.c.a.d();
                                Intrinsics.checkNotNull(aVarD2);
                                return aVarD2;
                            }
                        }
                    }
                }
                return objE;
            } catch (Throwable th2) {
                n.Companion companion2 = n.INSTANCE;
                objB = n.b(o.a(th2));
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)J"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$nextAllowedSync$1", f = "OSSearchIndexSyncWorker.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class e extends m implements Function2<av.p0, eu.b<? super Long>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f9046t;

        public e(eu.b<? super e> bVar) {
            super(2, bVar);
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return OSSearchIndexSyncWorker.this.new e(bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(av.p0 p0Var, eu.b<? super Long> bVar) {
            return ((e) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f9046t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            com.roblox.client.ossearch.b bVar = com.roblox.client.ossearch.b.f9072a;
            Context applicationContext = OSSearchIndexSyncWorker.this.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return gu.b.d(bVar.d(applicationContext));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", "Lcom/roblox/client/ossearch/e;", "<anonymous>", "(Lav/p0;)Lcom/roblox/client/ossearch/e;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.ossearch.OSSearchIndexSyncWorker$doWork$thumbnailCache$1", f = "OSSearchIndexSyncWorker.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class f extends m implements Function2<av.p0, eu.b<? super com.roblox.client.ossearch.e>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f9048t;

        public f(eu.b<? super f> bVar) {
            super(2, bVar);
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new f(bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(av.p0 p0Var, eu.b<? super com.roblox.client.ossearch.e> bVar) {
            return ((f) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f9048t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            return com.roblox.client.ossearch.e.INSTANCE.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OSSearchIndexSyncWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.ioDispatcher = g1.b();
        this.clock = b.f9021a;
    }

    @NotNull
    public final Function0<Long> b() {
        return this.clock;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final l0 getIoDispatcher() {
        return this.ioDispatcher;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ae, code lost:
    
        if (r12 == r1) goto L31;
     */
    @Override // androidx.work.CoroutineWorker
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(@org.jetbrains.annotations.NotNull eu.b<? super androidx.work.c.a> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.roblox.client.ossearch.OSSearchIndexSyncWorker.c
            if (r0 == 0) goto L13
            r0 = r12
            com.roblox.client.ossearch.OSSearchIndexSyncWorker$c r0 = (com.roblox.client.ossearch.OSSearchIndexSyncWorker.c) r0
            int r1 = r0.f9026x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9026x = r1
            goto L18
        L13:
            com.roblox.client.ossearch.OSSearchIndexSyncWorker$c r0 = new com.roblox.client.ossearch.OSSearchIndexSyncWorker$c
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f9024v
            java.lang.Object r1 = fu.c.e()
            int r2 = r0.f9026x
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L47
            if (r2 == r5) goto L43
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r0 = r0.f9023u
            com.roblox.client.ossearch.e r0 = (com.roblox.client.ossearch.e) r0
            zt.o.b(r12)
            goto Lb1
        L35:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L3d:
            long r4 = r0.f9022t
            zt.o.b(r12)
            goto L99
        L43:
            zt.o.b(r12)
            goto L5a
        L47:
            zt.o.b(r12)
            av.l0 r12 = r11.ioDispatcher
            com.roblox.client.ossearch.OSSearchIndexSyncWorker$e r2 = new com.roblox.client.ossearch.OSSearchIndexSyncWorker$e
            r2.<init>(r6)
            r0.f9026x = r5
            java.lang.Object r12 = av.i.g(r12, r2, r0)
            if (r12 != r1) goto L5a
            goto Lb0
        L5a:
            java.lang.Number r12 = (java.lang.Number) r12
            long r7 = r12.longValue()
            kotlin.jvm.functions.Function0<java.lang.Long> r12 = r11.clock
            java.lang.Object r12 = r12.invoke()
            java.lang.Number r12 = (java.lang.Number) r12
            long r9 = r12.longValue()
            int r12 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            java.lang.String r2 = "OSSearchIndexSyncWorker"
            if (r12 >= 0) goto L81
            java.lang.String r12 = "Skipping OS search sync, not yet due"
            ok.q.h(r2, r12)
            androidx.work.c$a r12 = androidx.work.c.a.d()
            java.lang.String r0 = "success(...)"
            p001kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)
            return r12
        L81:
            java.lang.String r12 = "Starting OS search index sync"
            ok.q.h(r2, r12)
            av.l0 r12 = r11.ioDispatcher
            com.roblox.client.ossearch.OSSearchIndexSyncWorker$f r2 = new com.roblox.client.ossearch.OSSearchIndexSyncWorker$f
            r2.<init>(r6)
            r0.f9022t = r7
            r0.f9026x = r4
            java.lang.Object r12 = av.i.g(r12, r2, r0)
            if (r12 != r1) goto L98
            goto Lb0
        L98:
            r4 = r7
        L99:
            com.roblox.client.ossearch.e r12 = (com.roblox.client.ossearch.e) r12
            com.roblox.client.ossearch.OSSearchIndexSyncWorker$d r2 = new com.roblox.client.ossearch.OSSearchIndexSyncWorker$d
            r2.<init>(r12, r6)
            java.lang.Object r12 = gu.l.a(r12)
            r0.f9023u = r12
            r0.f9022t = r4
            r0.f9026x = r3
            java.lang.Object r12 = av.q0.g(r2, r0)
            if (r12 != r1) goto Lb1
        Lb0:
            return r1
        Lb1:
            java.lang.String r0 = "coroutineScope(...)"
            p001kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.roblox.client.ossearch.OSSearchIndexSyncWorker.doWork(eu.b):java.lang.Object");
    }
}
