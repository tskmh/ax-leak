package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f1716a;
    public final CopyOnWriteArrayList<r> b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<r, a> f1717c = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.p000lifecycle.l f1718a;
        public androidx.p000lifecycle.p b;

        public void a() {
            this.f1718a.d(this.b);
            this.b = null;
        }
    }

    public p(Runnable runnable) {
        this.f1716a = runnable;
    }

    public void a(r rVar) {
        this.b.add(rVar);
        this.f1716a.run();
    }

    public void b(Menu menu, MenuInflater menuInflater) {
        Iterator<r> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().d(menu, menuInflater);
        }
    }

    public void c(Menu menu) {
        Iterator<r> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(menu);
        }
    }

    public boolean d(MenuItem menuItem) {
        Iterator<r> it = this.b.iterator();
        while (it.hasNext()) {
            if (it.next().c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void e(Menu menu) {
        Iterator<r> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().b(menu);
        }
    }

    public void f(r rVar) {
        this.b.remove(rVar);
        a aVarRemove = this.f1717c.remove(rVar);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f1716a.run();
    }
}
