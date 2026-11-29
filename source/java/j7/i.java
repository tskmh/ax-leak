package j7;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class i extends u7.a<PointF> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Path f20143q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final u7.a<PointF> f20144r;

    public i(g7.i iVar, u7.a<PointF> aVar) {
        super(iVar, aVar.b, aVar.f33270c, aVar.f33271d, aVar.f33272e, aVar.f33273f, aVar.f33274g, aVar.f33275h);
        this.f20144r = aVar;
        j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        T t8;
        T t10;
        T t11 = this.f33270c;
        boolean z10 = (t11 == 0 || (t10 = this.b) == 0 || !((PointF) t10).equals(((PointF) t11).x, ((PointF) t11).y)) ? false : true;
        T t12 = this.b;
        if (t12 == 0 || (t8 = this.f33270c) == 0 || z10) {
            return;
        }
        u7.a<PointF> aVar = this.f20144r;
        this.f20143q = t7.m.d((PointF) t12, (PointF) t8, aVar.f33282o, aVar.f33283p);
    }

    public Path k() {
        return this.f20143q;
    }
}
