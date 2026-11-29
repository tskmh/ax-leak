package com.roblox.client.ossearch;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;
import bi.h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.platform.http.returntypes.ossearch.SearchIndexItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import ok.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Pair;
import p001kotlin.Unit;
import p001kotlin.collections.j0;
import p001kotlin.collections.o;
import p001kotlin.collections.q;
import p001kotlin.jvm.functions.Function1;
import p001kotlin.jvm.internal.Intrinsics;
import zt.s;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r0\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\t\u0012\u00070\u001c¢\u0006\u0002\b\u001d0\u001b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010\"\u001a\u00020!*\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010(R\u0018\u0010$\u001a\u00020\u001c*\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/roblox/client/ossearch/c;", "Lcom/roblox/client/ossearch/d;", "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "i", "(Landroid/content/Context;)Z", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "Lkotlin/Pair;", "Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;", "Landroid/graphics/Bitmap;", "items", "c", "(Landroid/content/Context;Ljava/util/List;)V", "item", "thumbnail", "d", "(Landroid/content/Context;Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/graphics/Bitmap;)V", "Landroid/content/Intent;", "intent", "a", "(Landroid/content/Context;Landroid/content/Intent;)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lkotlin/jvm/internal/EnhancedNullability;", "f", "(Landroid/content/Context;)Ljava/util/Map;", "currentIds", "Lm2/c;", "j", "(Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/util/Map;)Lm2/c;", "experienceId", "g", "(Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "Ljava/lang/Object;", "lock", "h", "(Lm2/c;)Ljava/lang/String;", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements d {

    @NotNull
    public static final c b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Object lock = new Object();

    public static final Unit k(Context context, SearchIndexItem searchIndexItem, Intent toShortcut) {
        Intrinsics.checkNotNullParameter(toShortcut, "$this$toShortcut");
        toShortcut.setClass(context, ActivityOSSearchShortcut.class);
        toShortcut.putExtra("com.roblox.client.ossearch.EXPERIENCE_ID", searchIndexItem.getId());
        toShortcut.putExtra("com.roblox.client.ossearch.THUMBNAIL_CACHE_KEY", searchIndexItem.getThumbnailCacheKey());
        return Unit.f21539a;
    }

    @Override // com.roblox.client.ossearch.d
    public void a(@NotNull Context context, @NotNull Intent intent) {
        Object next;
        Bitmap bitmapI;
        m2.c cVar;
        c cVar2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("com.roblox.client.ossearch.EXPERIENCE_ID");
        if (stringExtra == null) {
            return;
        }
        synchronized (lock) {
            try {
                List<m2.c> listF = m2.e.f(context, 2);
                Intrinsics.checkNotNullExpressionValue(listF, "getShortcuts(...)");
                Iterator<T> it = listF.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    cVar = (m2.c) next;
                    cVar2 = b;
                    Intrinsics.checkNotNull(cVar);
                } while (!Intrinsics.c(cVar2.h(cVar), stringExtra));
                m2.c cVar3 = (m2.c) next;
                if (cVar3 == null) {
                    return;
                }
                String stringExtra2 = cVar3.g().getStringExtra("com.roblox.client.ossearch.THUMBNAIL_CACHE_KEY");
                if (stringExtra2 == null || (bitmapI = e.INSTANCE.a().i(stringExtra2)) == null) {
                    return;
                }
                m2.c cVarA = new m2.c.b(context, b.g(stringExtra)).h(cVar3.m()).g(cVar3.l()).d(cVar3.g()).f(true).c(IconCompat.b(bitmapI)).a();
                Intrinsics.checkNotNullExpressionValue(cVarA, "build(...)");
                m2.e.k(context, o.d(cVar3.f()));
                m2.e.h(context, cVarA);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.roblox.client.ossearch.d
    public void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.roblox.client.ossearch.d
    public void c(@NotNull Context context, @NotNull List<Pair<SearchIndexItem, Bitmap>> items) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        synchronized (lock) {
            try {
                Map<String, String> mapF = b.f(context);
                List<Pair<SearchIndexItem, Bitmap>> list = items;
                ArrayList arrayList = new ArrayList(q.u(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    arrayList.add(b.j((SearchIndexItem) pair.a(), context, (Bitmap) pair.b(), mapF));
                }
                m2.e.o(context, arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.roblox.client.ossearch.d
    public void d(@NotNull Context context, @NotNull SearchIndexItem item, @Nullable Bitmap thumbnail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        synchronized (lock) {
            c cVar = b;
            m2.e.h(context, cVar.j(item, context, thumbnail, cVar.f(context)));
        }
    }

    public final Map<String, String> f(Context context) {
        List<m2.c> listF = m2.e.f(context, 2);
        Intrinsics.checkNotNullExpressionValue(listF, "getShortcuts(...)");
        List<m2.c> list = listF;
        LinkedHashMap linkedHashMap = new LinkedHashMap(p001kotlin.ranges.d.c(j0.f(q.u(list, 10)), 16));
        for (m2.c cVar : list) {
            c cVar2 = b;
            Intrinsics.checkNotNull(cVar);
            Pair pairA = s.a(cVar2.h(cVar), cVar.f());
            linkedHashMap.put(pairA.c(), pairA.d());
        }
        return linkedHashMap;
    }

    public final String g(String experienceId) {
        return experienceId + ":pixel:" + UUID.randomUUID();
    }

    public final String h(m2.c cVar) {
        String stringExtra = cVar.g().getStringExtra("com.roblox.client.ossearch.EXPERIENCE_ID");
        if (stringExtra != null) {
            return stringExtra;
        }
        String strF = cVar.f();
        Intrinsics.checkNotNullExpressionValue(strF, "getId(...)");
        return strF;
    }

    public final boolean i(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 30 || !h.a().O2()) {
            return false;
        }
        Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME");
        Intrinsics.checkNotNullExpressionValue(intentAddCategory, "addCategory(...)");
        return Intrinsics.c(t.c(context, intentAddCategory), "com.google.android.apps.nexuslauncher");
    }

    public final m2.c j(final SearchIndexItem searchIndexItem, final Context context, Bitmap bitmap, Map<String, String> map) {
        String strG = map.get(searchIndexItem.getId());
        if (strG == null) {
            strG = g(searchIndexItem.getId());
        }
        return hj.c.e(searchIndexItem, context, bitmap, strG, new Function1() { // from class: hj.d
            @Override // p001kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.roblox.client.ossearch.c.k(context, searchIndexItem, (Intent) obj);
            }
        });
    }
}
