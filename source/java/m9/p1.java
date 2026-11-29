package m9;

import com.google.android.gms.tasks.Task;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class p1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23092d;
    public final w1.a b = new w1.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tb.k f23091c = new tb.k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23093e = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1.a f23090a = new w1.a();

    public p1(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f23090a.put(((l9.i) it.next()).v(), null);
        }
        this.f23092d = this.f23090a.keySet().size();
    }

    public final Task a() {
        return this.f23091c.a();
    }

    public final Set b() {
        return this.f23090a.keySet();
    }

    public final void c(b bVar, k9.b bVar2, String str) {
        this.f23090a.put(bVar, bVar2);
        this.b.put(bVar, str);
        this.f23092d--;
        if (!bVar2.F3()) {
            this.f23093e = true;
        }
        if (this.f23092d == 0) {
            if (!this.f23093e) {
                this.f23091c.c(this.b);
            } else {
                this.f23091c.b(new l9.d(this.f23090a));
            }
        }
    }
}
