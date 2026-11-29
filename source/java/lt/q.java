package lt;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class q implements j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<j> f22573a;
    public final List<j> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<j> f22574c = new HashSet(3);

    public q(@NonNull List<j> list) {
        this.f22573a = list;
        this.b = new ArrayList(list.size());
    }

    public final void a(@NonNull j jVar) {
        if (this.b.contains(jVar)) {
            return;
        }
        if (this.f22574c.contains(jVar)) {
            throw new IllegalStateException("Cyclic dependency chain found: " + this.f22574c);
        }
        this.f22574c.add(jVar);
        jVar.e(this);
        this.f22574c.remove(jVar);
        if (this.b.contains(jVar)) {
            return;
        }
        if (mt.a.class.isAssignableFrom(jVar.getClass())) {
            this.b.add(0, jVar);
        } else {
            this.b.add(jVar);
        }
    }

    @NonNull
    public List<j> b() {
        Iterator<j> it = this.f22573a.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        return this.b;
    }
}
