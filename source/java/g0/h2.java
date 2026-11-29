package g0;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class h2 extends androidx.camera.core.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f16876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i1 f16877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f16878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16880h;

    public h2(androidx.camera.core.d dVar, i1 i1Var) {
        this(dVar, null, i1Var);
    }

    @Override // androidx.camera.core.b, androidx.camera.core.d
    public i1 L2() {
        return this.f16877e;
    }

    @Override // androidx.camera.core.b, androidx.camera.core.d
    public void N0(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, getWidth(), getHeight())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f16876d) {
            this.f16878f = rect;
        }
    }

    @Override // androidx.camera.core.b, androidx.camera.core.d
    public int getHeight() {
        return this.f16880h;
    }

    @Override // androidx.camera.core.b, androidx.camera.core.d
    public int getWidth() {
        return this.f16879g;
    }

    public h2(androidx.camera.core.d dVar, Size size, i1 i1Var) {
        super(dVar);
        this.f16876d = new Object();
        if (size == null) {
            this.f16879g = super.getWidth();
            this.f16880h = super.getHeight();
        } else {
            this.f16879g = size.getWidth();
            this.f16880h = size.getHeight();
        }
        this.f16877e = i1Var;
    }
}
