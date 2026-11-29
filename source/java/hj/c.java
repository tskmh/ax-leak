package hj;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.text.HtmlCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import av.i;
import av.l0;
import av.p0;
import bh.q0;
import com.github.luben.zstd.BuildConfig;
import com.roblox.platform.http.returntypes.ossearch.SearchIndexItem;
import gu.l;
import gu.m;
import java.util.List;
import ok.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.functions.Function1;
import p001kotlin.jvm.functions.Function2;
import p001kotlin.jvm.internal.Intrinsics;
import rj.b0;
import zt.o;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001aC\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a,\u0010\u0016\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "thumbnail", BuildConfig.FLAVOR, "shortcutId", "Lkotlin/Function1;", "Landroid/content/Intent;", BuildConfig.FLAVOR, "configureIntent", "Lm2/c;", "e", "(Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lm2/c;", "Landroidx/core/graphics/drawable/IconCompat;", "c", "(Landroid/content/Context;)Landroidx/core/graphics/drawable/IconCompat;", "Lcom/roblox/client/ossearch/e;", "cache", "Lav/l0;", "ioDispatcher", "Lhj/h;", "d", "(Lcom/roblox/platform/http/returntypes/ossearch/SearchIndexItem;Lcom/roblox/client/ossearch/e;Lav/l0;Landroid/content/Context;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;)I", "NativeShell_googleProdRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class c {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @gu.f(c = "com.roblox.client.ossearch.OSSearchUtilKt", f = "OSSearchUtil.kt", l = {61, HtmlCompat.FROM_HTML_MODE_COMPACT, 64}, m = "getThumbnail", v = 1)
    public static final class a extends gu.d {
        public int A;
        public /* synthetic */ Object B;
        public int C;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public Object f18291t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Object f18292u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Object f18293v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public Object f18294w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public Object f18295x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public Object f18296y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public Object f18297z;

        public a(eu.b<? super a> bVar) {
            super(bVar);
        }

        @Override // gu.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.B = obj;
            this.C |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            return c.d(null, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lav/p0;)Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.ossearch.OSSearchUtilKt$getThumbnail$cached$1", f = "OSSearchUtil.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class b extends m implements Function2<p0, eu.b<? super Bitmap>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f18298t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ com.roblox.client.ossearch.e f18299u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ SearchIndexItem f18300v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(com.roblox.client.ossearch.e eVar, SearchIndexItem searchIndexItem, eu.b<? super b> bVar) {
            super(2, bVar);
            this.f18299u = eVar;
            this.f18300v = searchIndexItem;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new b(this.f18299u, this.f18300v, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Bitmap> bVar) {
            return ((b) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f18298t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            return this.f18299u.i(this.f18300v.getThumbnailCacheKey());
        }
    }

    /* JADX INFO: renamed from: hj.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, k = 3, mv = {2, 2, 0})
    @gu.f(c = "com.roblox.client.ossearch.OSSearchUtilKt$getThumbnail$fetched$1$1", f = "OSSearchUtil.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class C0350c extends m implements Function2<p0, eu.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f18301t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final /* synthetic */ com.roblox.client.ossearch.e f18302u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ SearchIndexItem f18303v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final /* synthetic */ Bitmap f18304w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0350c(com.roblox.client.ossearch.e eVar, SearchIndexItem searchIndexItem, Bitmap bitmap, eu.b<? super C0350c> bVar) {
            super(2, bVar);
            this.f18302u = eVar;
            this.f18303v = searchIndexItem;
            this.f18304w = bitmap;
        }

        @Override // gu.a
        public final eu.b<Unit> create(Object obj, eu.b<?> bVar) {
            return new C0350c(this.f18302u, this.f18303v, this.f18304w, bVar);
        }

        @Override // p001kotlin.jvm.functions.Function2
        public final Object invoke(p0 p0Var, eu.b<? super Unit> bVar) {
            return ((C0350c) create(p0Var, bVar)).invokeSuspend(Unit.f21539a);
        }

        @Override // gu.a
        public final Object invokeSuspend(Object obj) {
            fu.c.e();
            if (this.f18301t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            this.f18302u.k(this.f18303v.getThumbnailCacheKey(), this.f18304w);
            return Unit.f21539a;
        }
    }

    public static final int b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iB = m2.e.b(context);
        List<m2.c> listF = m2.e.f(context, 1);
        Intrinsics.checkNotNullExpressionValue(listF, "getShortcuts(...)");
        return iB - listF.size();
    }

    public static final IconCompat c(Context context) {
        IconCompat iconCompatD = IconCompat.d(context, q0.f4221a);
        Intrinsics.checkNotNullExpressionValue(iconCompatD, "createWithResource(...)");
        return iconCompatD;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:34:0x010c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object d(@NotNull SearchIndexItem searchIndexItem, @NotNull com.roblox.client.ossearch.e eVar, @NotNull l0 l0Var, @NotNull Context context, @NotNull eu.b<? super ThumbnailResult> bVar) {
        a aVar;
        SearchIndexItem searchIndexItem2;
        Bitmap bitmap;
        com.roblox.client.ossearch.e eVar2;
        Context context2;
        Bitmap bitmap2;
        C0350c c0350c;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i10 = aVar.C;
            if ((i10 & EditorInfoCompat.IME_FLAG_FORCE_ASCII) != 0) {
                aVar.C = i10 - EditorInfoCompat.IME_FLAG_FORCE_ASCII;
            } else {
                aVar = new a(bVar);
            }
        } else {
            aVar = new a(bVar);
        }
        Object objG = aVar.B;
        Object objE = fu.c.e();
        int i11 = aVar.C;
        Bitmap bitmap3 = null;
        if (i11 == 0) {
            o.b(objG);
            b bVar2 = new b(eVar, searchIndexItem, null);
            aVar.f18291t = searchIndexItem;
            aVar.f18292u = eVar;
            aVar.f18293v = l0Var;
            aVar.f18294w = context;
            aVar.C = 1;
            objG = i.g(l0Var, bVar2, aVar);
            if (objG != objE) {
            }
            return objE;
        }
        if (i11 == 1) {
            context = (Context) aVar.f18294w;
            l0Var = (l0) aVar.f18293v;
            eVar = (com.roblox.client.ossearch.e) aVar.f18292u;
            searchIndexItem = (SearchIndexItem) aVar.f18291t;
            o.b(objG);
        } else if (i11 == 2) {
            bitmap = (Bitmap) aVar.f18295x;
            context2 = (Context) aVar.f18294w;
            l0Var = (l0) aVar.f18293v;
            eVar2 = (com.roblox.client.ossearch.e) aVar.f18292u;
            searchIndexItem2 = (SearchIndexItem) aVar.f18291t;
            o.b(objG);
            bitmap2 = (Bitmap) objG;
            if (bitmap2 != null) {
                c0350c = new C0350c(eVar2, searchIndexItem2, bitmap2, null);
                aVar.f18291t = l.a(searchIndexItem2);
                aVar.f18292u = l.a(eVar2);
                aVar.f18293v = l.a(l0Var);
                aVar.f18294w = l.a(context2);
                aVar.f18295x = l.a(bitmap);
                aVar.f18296y = bitmap2;
                aVar.f18297z = l.a(bitmap2);
                aVar.A = 0;
                aVar.C = 3;
                if (i.g(l0Var, c0350c, aVar) != objE) {
                    bitmap3 = bitmap2;
                }
                return objE;
            }
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Bitmap bitmap4 = (Bitmap) aVar.f18296y;
            o.b(objG);
            bitmap3 = bitmap4;
        }
        return new ThumbnailResult(bitmap3, false);
        Bitmap bitmap5 = (Bitmap) objG;
        if (bitmap5 != null) {
            return new ThumbnailResult(bitmap5, true);
        }
        b0 b0Var = b0.f30772a;
        String thumbnailUrl = searchIndexItem.getThumbnailUrl();
        aVar.f18291t = searchIndexItem;
        aVar.f18292u = eVar;
        aVar.f18293v = l0Var;
        aVar.f18294w = l.a(context);
        aVar.f18295x = l.a(bitmap5);
        aVar.C = 2;
        Object objA = b0Var.a(context, thumbnailUrl, aVar);
        if (objA != objE) {
            searchIndexItem2 = searchIndexItem;
            bitmap = bitmap5;
            objG = objA;
            Context context3 = context;
            eVar2 = eVar;
            context2 = context3;
            bitmap2 = (Bitmap) objG;
            if (bitmap2 != null) {
                c0350c = new C0350c(eVar2, searchIndexItem2, bitmap2, null);
                aVar.f18291t = l.a(searchIndexItem2);
                aVar.f18292u = l.a(eVar2);
                aVar.f18293v = l.a(l0Var);
                aVar.f18294w = l.a(context2);
                aVar.f18295x = l.a(bitmap);
                aVar.f18296y = bitmap2;
                aVar.f18297z = l.a(bitmap2);
                aVar.A = 0;
                aVar.C = 3;
                if (i.g(l0Var, c0350c, aVar) != objE) {
                    bitmap3 = bitmap2;
                }
            }
            return new ThumbnailResult(bitmap3, false);
        }
        return objE;
    }

    @NotNull
    public static final m2.c e(@NotNull SearchIndexItem searchIndexItem, @NotNull Context context, @Nullable Bitmap bitmap, @NotNull String shortcutId, @NotNull Function1<? super Intent, Unit> configureIntent) {
        IconCompat iconCompatC;
        Intrinsics.checkNotNullParameter(searchIndexItem, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shortcutId, "shortcutId");
        Intrinsics.checkNotNullParameter(configureIntent, "configureIntent");
        Uri uriBuild = Uri.parse(searchIndexItem.getDeeplinkUrl()).buildUpon().appendQueryParameter("joinAttemptOrigin", "AndroidSearch").build();
        m2.c.b bVarG = new m2.c.b(context, shortcutId).g(searchIndexItem.getRankingHint());
        if (bitmap == null || (iconCompatC = IconCompat.b(bitmap)) == null) {
            q.h("OSSearch", "Failed to fetch thumbnail for experience " + searchIndexItem.getId() + ". Falling back to launcher icon.");
            iconCompatC = c(context);
        }
        if (iconCompatC != null) {
            Intrinsics.checkNotNull(bVarG);
            bVarG.c(iconCompatC);
        }
        m2.c.b bVarH = bVarG.h(searchIndexItem.getTitle());
        Intent intent = new Intent("android.intent.action.VIEW", uriBuild);
        configureIntent.invoke(intent);
        m2.c cVarA = bVarH.d(intent).f(true).a();
        Intrinsics.checkNotNullExpressionValue(cVarA, "build(...)");
        return cVarA;
    }

    public static /* synthetic */ m2.c f(SearchIndexItem searchIndexItem, Context context, Bitmap bitmap, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = searchIndexItem.getId();
        }
        if ((i10 & 8) != 0) {
            function1 = new Function1() { // from class: hj.b
                @Override // p001kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return c.g((Intent) obj2);
                }
            };
        }
        return e(searchIndexItem, context, bitmap, str, function1);
    }

    public static final Unit g(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        return Unit.f21539a;
    }
}
