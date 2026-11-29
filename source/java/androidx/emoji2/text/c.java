package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Object f2217o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f2218p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile c f2219q;

    @NonNull
    public final Set<f> b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final b f2223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final h f2224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final j f2225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f2228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f2229k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2230l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2231m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e f2232n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ReadWriteLock f2220a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f2221c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Handler f2222d = new Handler(Looper.getMainLooper());

    public static final class a extends b {
        public volatile androidx.emoji2.text.d b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile androidx.emoji2.text.f f2233c;

        /* JADX INFO: renamed from: androidx.emoji2.text.c$a$a, reason: collision with other inner class name */
        public class C0044a extends i {
            public C0044a() {
            }

            @Override // androidx.emoji2.text.c.i
            public void a(Throwable th2) {
                a.this.f2235a.n(th2);
            }

            @Override // androidx.emoji2.text.c.i
            public void b(@NonNull androidx.emoji2.text.f fVar) {
                a.this.d(fVar);
            }
        }

        public a(c cVar) {
            super(cVar);
        }

        @Override // androidx.emoji2.text.c.b
        public void a() {
            try {
                this.f2235a.f2224f.a(new C0044a());
            } catch (Throwable th2) {
                this.f2235a.n(th2);
            }
        }

        @Override // androidx.emoji2.text.c.b
        public CharSequence b(@NonNull CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.b.h(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.c.b
        public void c(@NonNull EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f2233c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f2235a.f2226h);
        }

        public void d(@NonNull androidx.emoji2.text.f fVar) {
            if (fVar == null) {
                this.f2235a.n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f2233c = fVar;
            androidx.emoji2.text.f fVar2 = this.f2233c;
            j jVar = this.f2235a.f2225g;
            e eVar = this.f2235a.f2232n;
            c cVar = this.f2235a;
            this.b = new androidx.emoji2.text.d(fVar2, jVar, eVar, cVar.f2227i, cVar.f2228j, a4.d.a());
            this.f2235a.o();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f2235a;

        public b(c cVar) {
            this.f2235a = cVar;
        }

        public void a() {
            throw null;
        }

        public CharSequence b(@NonNull CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            throw null;
        }

        public void c(@NonNull EditorInfo editorInfo) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0045c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final h f2236a;
        public j b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2237c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2238d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f2239e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Set<f> f2240f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f2241g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2242h = -16711936;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f2243i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NonNull
        public e f2244j = new androidx.emoji2.text.b();

        public AbstractC0045c(@NonNull h hVar) {
            x2.g.h(hVar, "metadataLoader cannot be null.");
            this.f2236a = hVar;
        }

        @NonNull
        public final h a() {
            return this.f2236a;
        }

        @NonNull
        public AbstractC0045c b(int i10) {
            this.f2243i = i10;
            return this;
        }
    }

    public static class d implements j {
        @Override // androidx.emoji2.text.c.j
        @NonNull
        public a4.e a(@NonNull a4.i iVar) {
            return new a4.j(iVar);
        }
    }

    public interface e {
        boolean a(@NonNull CharSequence charSequence, int i10, int i11, int i12);
    }

    public static abstract class f {
        public void a(Throwable th2) {
        }

        public void b() {
        }
    }

    public static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<f> f2245a;
        public final Throwable b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2246c;

        public g(@NonNull f fVar, int i10) {
            this(Arrays.asList((f) x2.g.h(fVar, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f2245a.size();
            int i10 = 0;
            if (this.f2246c != 1) {
                while (i10 < size) {
                    this.f2245a.get(i10).a(this.b);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    this.f2245a.get(i10).b();
                    i10++;
                }
            }
        }

        public g(@NonNull Collection<f> collection, int i10) {
            this(collection, i10, null);
        }

        public g(@NonNull Collection<f> collection, int i10, Throwable th2) {
            x2.g.h(collection, "initCallbacks cannot be null");
            this.f2245a = new ArrayList(collection);
            this.f2246c = i10;
            this.b = th2;
        }
    }

    public interface h {
        void a(@NonNull i iVar);
    }

    public static abstract class i {
        public abstract void a(Throwable th2);

        public abstract void b(@NonNull androidx.emoji2.text.f fVar);
    }

    public interface j {
        @NonNull
        a4.e a(@NonNull a4.i iVar);
    }

    public c(@NonNull AbstractC0045c abstractC0045c) {
        this.f2226h = abstractC0045c.f2237c;
        this.f2227i = abstractC0045c.f2238d;
        this.f2228j = abstractC0045c.f2239e;
        this.f2229k = abstractC0045c.f2241g;
        this.f2230l = abstractC0045c.f2242h;
        this.f2224f = abstractC0045c.f2236a;
        this.f2231m = abstractC0045c.f2243i;
        this.f2232n = abstractC0045c.f2244j;
        w1.b bVar = new w1.b();
        this.b = bVar;
        j jVar = abstractC0045c.b;
        this.f2225g = jVar == null ? new d() : jVar;
        Set<f> set = abstractC0045c.f2240f;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(abstractC0045c.f2240f);
        }
        this.f2223e = new a(this);
        m();
    }

    @NonNull
    public static c c() {
        c cVar;
        synchronized (f2217o) {
            cVar = f2219q;
            x2.g.j(cVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return cVar;
    }

    public static boolean f(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i10, int i11, boolean z10) {
        return androidx.emoji2.text.d.b(inputConnection, editable, i10, i11, z10);
    }

    public static boolean g(@NonNull Editable editable, int i10, @NonNull KeyEvent keyEvent) {
        return androidx.emoji2.text.d.c(editable, i10, keyEvent);
    }

    @NonNull
    public static c h(@NonNull AbstractC0045c abstractC0045c) {
        c cVar;
        c cVar2 = f2219q;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (f2217o) {
            try {
                cVar = f2219q;
                if (cVar == null) {
                    cVar = new c(abstractC0045c);
                    f2219q = cVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cVar;
    }

    public static boolean i() {
        return f2219q != null;
    }

    public int d() {
        return this.f2230l;
    }

    public int e() {
        this.f2220a.readLock().lock();
        try {
            return this.f2221c;
        } finally {
            this.f2220a.readLock().unlock();
        }
    }

    public boolean j() {
        return this.f2229k;
    }

    public final boolean k() {
        return e() == 1;
    }

    public void l() {
        x2.g.j(this.f2231m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (k()) {
            return;
        }
        this.f2220a.writeLock().lock();
        try {
            if (this.f2221c == 0) {
                this.f2220a.writeLock().unlock();
                return;
            }
            this.f2221c = 0;
            this.f2220a.writeLock().unlock();
            this.f2223e.a();
        } catch (Throwable th2) {
            this.f2220a.writeLock().unlock();
            throw th2;
        }
    }

    public final void m() {
        this.f2220a.writeLock().lock();
        try {
            if (this.f2231m == 0) {
                this.f2221c = 0;
            }
            this.f2220a.writeLock().unlock();
            if (e() == 0) {
                this.f2223e.a();
            }
        } catch (Throwable th2) {
            this.f2220a.writeLock().unlock();
            throw th2;
        }
    }

    public void n(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f2220a.writeLock().lock();
        try {
            this.f2221c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.f2220a.writeLock().unlock();
            this.f2222d.post(new g(arrayList, this.f2221c, th2));
        } catch (Throwable th3) {
            this.f2220a.writeLock().unlock();
            throw th3;
        }
    }

    public void o() {
        ArrayList arrayList = new ArrayList();
        this.f2220a.writeLock().lock();
        try {
            this.f2221c = 1;
            arrayList.addAll(this.b);
            this.b.clear();
            this.f2220a.writeLock().unlock();
            this.f2222d.post(new g(arrayList, this.f2221c));
        } catch (Throwable th2) {
            this.f2220a.writeLock().unlock();
            throw th2;
        }
    }

    public CharSequence p(CharSequence charSequence) {
        return q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence q(CharSequence charSequence, int i10, int i11) {
        return r(charSequence, i10, i11, Integer.MAX_VALUE);
    }

    public CharSequence r(CharSequence charSequence, int i10, int i11, int i12) {
        return s(charSequence, i10, i11, i12, 0);
    }

    public CharSequence s(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        x2.g.j(k(), "Not initialized yet");
        x2.g.e(i10, "start cannot be negative");
        x2.g.e(i11, "end cannot be negative");
        x2.g.e(i12, "maxEmojiCount cannot be negative");
        x2.g.b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        x2.g.b(i10 <= charSequence.length(), "start should be < than charSequence length");
        x2.g.b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            z10 = i13 != 2 ? this.f2226h : false;
        } else {
            z10 = true;
        }
        return this.f2223e.b(charSequence, i10, i11, i12, z10);
    }

    public void t(@NonNull f fVar) {
        x2.g.h(fVar, "initCallback cannot be null");
        this.f2220a.writeLock().lock();
        try {
            if (this.f2221c == 1 || this.f2221c == 2) {
                this.f2222d.post(new g(fVar, this.f2221c));
            } else {
                this.b.add(fVar);
            }
        } finally {
            this.f2220a.writeLock().unlock();
        }
    }

    public void u(@NonNull f fVar) {
        x2.g.h(fVar, "initCallback cannot be null");
        this.f2220a.writeLock().lock();
        try {
            this.b.remove(fVar);
        } finally {
            this.f2220a.writeLock().unlock();
        }
    }

    public void v(@NonNull EditorInfo editorInfo) {
        if (!k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f2223e.c(editorInfo);
    }
}
