package m0;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class j extends l1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f22646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0.f1.f f22647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g0.f1.g f22648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g0.f1.h f22649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g0.f1.h f22650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f22651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Matrix f22652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f22653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f22654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f22655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f22656m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List<n0.u> f22657n;

    public j(Executor executor, g0.f1.f fVar, g0.f1.g gVar, g0.f1.h hVar, g0.f1.h hVar2, Rect rect, Matrix matrix, int i10, int i11, int i12, boolean z10, List<n0.u> list) {
        if (executor == null) {
            throw new NullPointerException("Null appExecutor");
        }
        this.f22646c = executor;
        this.f22647d = fVar;
        this.f22648e = gVar;
        this.f22649f = hVar;
        this.f22650g = hVar2;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f22651h = rect;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f22652i = matrix;
        this.f22653j = i10;
        this.f22654k = i11;
        this.f22655l = i12;
        this.f22656m = z10;
        if (list == null) {
            throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
        }
        this.f22657n = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l1) {
            l1 l1Var = (l1) obj;
            if (this.f22646c.equals(l1Var.g())) {
                l1Var.j();
                g0.f1.g gVar = this.f22648e;
                if (gVar != null ? gVar.equals(l1Var.l()) : l1Var.l() == null) {
                    g0.f1.h hVar = this.f22649f;
                    if (hVar != null ? hVar.equals(l1Var.m()) : l1Var.m() == null) {
                        g0.f1.h hVar2 = this.f22650g;
                        if (hVar2 != null ? hVar2.equals(l1Var.o()) : l1Var.o() == null) {
                            if (this.f22651h.equals(l1Var.i()) && this.f22652i.equals(l1Var.p()) && this.f22653j == l1Var.n() && this.f22654k == l1Var.k() && this.f22655l == l1Var.h() && this.f22656m == l1Var.t() && this.f22657n.equals(l1Var.q())) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // m0.l1
    public Executor g() {
        return this.f22646c;
    }

    @Override // m0.l1
    public int h() {
        return this.f22655l;
    }

    public int hashCode() {
        int iHashCode = (((this.f22646c.hashCode() ^ 1000003) * 1000003) ^ 0) * 1000003;
        g0.f1.g gVar = this.f22648e;
        int iHashCode2 = (iHashCode ^ (gVar == null ? 0 : gVar.hashCode())) * 1000003;
        g0.f1.h hVar = this.f22649f;
        int iHashCode3 = (iHashCode2 ^ (hVar == null ? 0 : hVar.hashCode())) * 1000003;
        g0.f1.h hVar2 = this.f22650g;
        return ((((((((((((((iHashCode3 ^ (hVar2 != null ? hVar2.hashCode() : 0)) * 1000003) ^ this.f22651h.hashCode()) * 1000003) ^ this.f22652i.hashCode()) * 1000003) ^ this.f22653j) * 1000003) ^ this.f22654k) * 1000003) ^ this.f22655l) * 1000003) ^ (this.f22656m ? 1231 : 1237)) * 1000003) ^ this.f22657n.hashCode();
    }

    @Override // m0.l1
    public Rect i() {
        return this.f22651h;
    }

    @Override // m0.l1
    public g0.f1.f j() {
        return this.f22647d;
    }

    @Override // m0.l1
    public int k() {
        return this.f22654k;
    }

    @Override // m0.l1
    public g0.f1.g l() {
        return this.f22648e;
    }

    @Override // m0.l1
    public g0.f1.h m() {
        return this.f22649f;
    }

    @Override // m0.l1
    public int n() {
        return this.f22653j;
    }

    @Override // m0.l1
    public g0.f1.h o() {
        return this.f22650g;
    }

    @Override // m0.l1
    public Matrix p() {
        return this.f22652i;
    }

    @Override // m0.l1
    public List<n0.u> q() {
        return this.f22657n;
    }

    @Override // m0.l1
    public boolean t() {
        return this.f22656m;
    }

    public String toString() {
        return "TakePictureRequest{appExecutor=" + this.f22646c + ", inMemoryCallback=" + this.f22647d + ", onDiskCallback=" + this.f22648e + ", outputFileOptions=" + this.f22649f + ", secondaryOutputFileOptions=" + this.f22650g + ", cropRect=" + this.f22651h + ", sensorToBufferTransform=" + this.f22652i + ", rotationDegrees=" + this.f22653j + ", jpegQuality=" + this.f22654k + ", captureMode=" + this.f22655l + ", simultaneousCapture=" + this.f22656m + ", sessionConfigCameraCaptureCallbacks=" + this.f22657n + "}";
    }
}
