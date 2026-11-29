package j7;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<a<o7.o, Path>> f20141a;
    public final List<a<Integer, Integer>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<o7.i> f20142c;

    public h(List<o7.i> list) {
        this.f20142c = list;
        this.f20141a = new ArrayList(list.size());
        this.b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f20141a.add(list.get(i10).b().a());
            this.b.add(list.get(i10).c().a());
        }
    }

    public List<a<o7.o, Path>> a() {
        return this.f20141a;
    }

    public List<o7.i> b() {
        return this.f20142c;
    }

    public List<a<Integer, Integer>> c() {
        return this.b;
    }
}
