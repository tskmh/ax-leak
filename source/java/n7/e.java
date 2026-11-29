package n7;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class e implements o<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<u7.a<PointF>> f25503a;

    public e(List<u7.a<PointF>> list) {
        this.f25503a = list;
    }

    @Override // n7.o
    public j7.a<PointF, PointF> a() {
        return this.f25503a.get(0).i() ? new j7.k(this.f25503a) : new j7.j(this.f25503a);
    }

    @Override // n7.o
    public List<u7.a<PointF>> b() {
        return this.f25503a;
    }

    @Override // n7.o
    public boolean c() {
        return this.f25503a.size() == 1 && this.f25503a.get(0).i();
    }
}
