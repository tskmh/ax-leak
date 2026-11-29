package com.roblox.client.ossearch;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import av.g1;
import av.k;
import av.p0;
import av.q0;
import av.z2;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.shortcuts.PinShortcutHandler;
import gu.f;
import gu.m;
import ok.q;
import org.jetbrains.annotations.NotNull;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.Intrinsics;
import zt.n;
import zt.o;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\bJ\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\rJ\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\bR(\u0010\u001f\u001a\u00020\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\f\u0010\u0019\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/roblox/client/ossearch/b;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "h", "(Landroid/content/Context;)V", "f", BuildConfig.FLAVOR, PinShortcutHandler.EXTRA_PLACE_ID, "b", "(Landroid/content/Context;J)V", "Landroid/content/Intent;", "intent", "c", "(Landroid/content/Context;Landroid/content/Intent;)V", "g", "d", "(Landroid/content/Context;)J", "timestampMs", "e", "a", "Lav/p0;", "Lav/p0;", "getCoroutineScope$NativeShell_googleProdRelease", "()Lav/p0;", "setCoroutineScope$NativeShell_googleProdRelease", "(Lav/p0;)V", "getCoroutineScope$NativeShell_googleProdRelease$annotations", "coroutineScope", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f9072a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static p0 coroutineScope = q0.a(g1.b().plus(z2.b(null, 1, null)));

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @f(c = "com.roblox.client.ossearch.OSSearchManager$onSearchShortcutLaunch$1", f = "OSSearchManager.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f9073t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public /* synthetic */ Object f9074u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ Context f9075v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ Intent f9076w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Intent intent, eu.b<? super a> bVar) {
            super(2, bVar);
            this.f9075v = context;
            this.f9076w = intent;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            a aVar = new a(this.f9075v, this.f9076w, bVar);
            aVar.f9074u = obj;
            return aVar;
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((a) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            fu.c.e();
            if (this.f9073t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            Context context = this.f9075v;
            Intent intent = this.f9076w;
            try {
                n.Companion companion = n.INSTANCE;
                d.Companion companion2 = d.INSTANCE;
                Intrinsics.checkNotNull(context);
                companion2.a(context).a(context, intent);
                objB = n.b(Unit.f21539a);
            } catch (Throwable th2) {
                n.Companion companion3 = n.INSTANCE;
                objB = n.b(o.a(th2));
            }
            Throwable thE = n.e(objB);
            if (thE != null) {
                q.k("OSSearchManager", "Could not replace used search shortcut: " + thE.getMessage());
            }
            return Unit.f21539a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ossearch.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @f(c = "com.roblox.client.ossearch.OSSearchManager$stopSyncAndDeleteIndex$1", f = "OSSearchManager.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class C0151b extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f9077t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ Context f9078u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0151b(Context context, eu.b<? super C0151b> bVar) {
            super(2, bVar);
            this.f9078u = context;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new C0151b(this.f9078u, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((C0151b) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f9077t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            e.INSTANCE.a().f();
            m2.e.i(this.f9078u);
            b bVar = b.f9072a;
            Context context = this.f9078u;
            Intrinsics.checkNotNull(context);
            bVar.a(context);
            return Unit.f21539a;
        }
    }

    public static final void b(@NotNull Context context, long placeId) {
        Intrinsics.checkNotNullParameter(context, "context");
        q.h("OSSearchManager", "Scheduling search result fetch for placeId: " + placeId);
        OSSearchSingleResultFetchWorker.INSTANCE.b(context, placeId);
    }

    public static final void c(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        k.d(coroutineScope, null, null, new a(context.getApplicationContext(), new Intent(intent), null), 3, null);
    }

    public static final void f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        q.h("OSSearchManager", "Scheduling periodic OS search index sync");
        OSSearchIndexSyncWorker.INSTANCE.d(context);
    }

    public static final void g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        q.h("OSSearchManager", "Stopping OS search sync and deleting index");
        OSSearchIndexSyncWorker.Companion aVar = OSSearchIndexSyncWorker.INSTANCE;
        aVar.a(context);
        aVar.b(context);
        OSSearchSingleResultFetchWorker.INSTANCE.a(context);
        k.d(coroutineScope, null, null, new C0151b(context.getApplicationContext(), null), 3, null);
    }

    public static final void h(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        q.h("OSSearchManager", "Triggering OS search index sync on login");
        OSSearchIndexSyncWorker.INSTANCE.c(context);
    }

    public final void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("os_search_sync", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.remove("os_search_next_sync_timestamp_ms");
        editorEdit.apply();
    }

    public final long d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences("os_search_sync", 0).getLong("os_search_next_sync_timestamp_ms", 0L);
    }

    public final void e(@NotNull Context context, long timestampMs) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("os_search_sync", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong("os_search_next_sync_timestamp_ms", timestampMs);
        editorEdit.apply();
    }
}
