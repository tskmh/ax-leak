package tw;

import java.io.IOException;
import lg.a0;
import lg.f;
import mv.b0;
import mv.g0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class d<T> extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f32905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0<T> f32906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T f32907e;

    public d(f fVar, a0<T> a0Var, T t8) {
        this.f32905c = fVar;
        this.f32906d = a0Var;
        this.f32907e = t8;
    }

    @Override // mv.g0
    /* JADX INFO: renamed from: b */
    public b0 getMediaType() {
        return b.f32901d;
    }

    @Override // mv.g0
    public void h(ew.f fVar) throws IOException {
        b.c(fVar, this.f32905c, this.f32906d, this.f32907e);
    }
}
