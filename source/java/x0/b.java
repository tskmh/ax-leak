package x0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class b<T> extends b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f36059a;
    public final p0.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Size f36061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f36062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix f36064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n0.e0 f36065h;

    public b(T t8, p0.g gVar, int i10, Size size, Rect rect, int i11, Matrix matrix, n0.e0 e0Var) {
        if (t8 == null) {
            throw new NullPointerException("Null data");
        }
        this.f36059a = t8;
        this.b = gVar;
        this.f36060c = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f36061d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f36062e = rect;
        this.f36063f = i11;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f36064g = matrix;
        if (e0Var == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.f36065h = e0Var;
    }

    @Override // x0.b0
    public n0.e0 a() {
        return this.f36065h;
    }

    @Override // x0.b0
    public Rect b() {
        return this.f36062e;
    }

    @Override // x0.b0
    public T c() {
        return this.f36059a;
    }

    @Override // x0.b0
    public p0.g d() {
        return this.b;
    }

    @Override // x0.b0
    public int e() {
        return this.f36060c;
    }

    public boolean equals(Object obj) {
        p0.g gVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            if (this.f36059a.equals(b0Var.c()) && ((gVar = this.b) != null ? gVar.equals(b0Var.d()) : b0Var.d() == null) && this.f36060c == b0Var.e() && this.f36061d.equals(b0Var.h()) && this.f36062e.equals(b0Var.b()) && this.f36063f == b0Var.f() && this.f36064g.equals(b0Var.g()) && this.f36065h.equals(b0Var.a())) {
                return true;
            }
        }
        return false;
    }

    @Override // x0.b0
    public int f() {
        return this.f36063f;
    }

    @Override // x0.b0
    public Matrix g() {
        return this.f36064g;
    }

    @Override // x0.b0
    public Size h() {
        return this.f36061d;
    }

    public int hashCode() {
        int iHashCode = (this.f36059a.hashCode() ^ 1000003) * 1000003;
        p0.g gVar = this.b;
        return ((((((((((((iHashCode ^ (gVar == null ? 0 : gVar.hashCode())) * 1000003) ^ this.f36060c) * 1000003) ^ this.f36061d.hashCode()) * 1000003) ^ this.f36062e.hashCode()) * 1000003) ^ this.f36063f) * 1000003) ^ this.f36064g.hashCode()) * 1000003) ^ this.f36065h.hashCode();
    }

    public String toString() {
        return "Packet{data=" + this.f36059a + ", exif=" + this.b + ", format=" + this.f36060c + ", size=" + this.f36061d + ", cropRect=" + this.f36062e + ", rotationDegrees=" + this.f36063f + ", sensorToBufferTransform=" + this.f36064g + ", cameraCaptureResult=" + this.f36065h + "}";
    }
}
