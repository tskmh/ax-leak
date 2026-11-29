package m0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import java.util.Objects;
import n0.z3;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class z0 implements androidx.camera.core.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f22732a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f22734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.camera.core.d.a[] f22735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g0.i1 f22736f;

    public class a implements androidx.camera.core.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f22737a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ByteBuffer f22738c;

        public a(int i10, int i11, ByteBuffer byteBuffer) {
            this.f22737a = i10;
            this.b = i11;
            this.f22738c = byteBuffer;
        }

        @Override // androidx.camera.core.d.a
        public ByteBuffer l() {
            return this.f22738c;
        }

        @Override // androidx.camera.core.d.a
        public int m() {
            return this.f22737a;
        }

        @Override // androidx.camera.core.d.a
        public int n() {
            return this.b;
        }
    }

    public class b implements g0.i1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f22739a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Matrix f22740c;

        public b(long j10, int i10, Matrix matrix) {
            this.f22739a = j10;
            this.b = i10;
            this.f22740c = matrix;
        }

        @Override // g0.i1
        public void a(p0.i.b bVar) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }

        @Override // g0.i1
        public z3 c() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        @Override // g0.i1
        public int d() {
            return this.b;
        }

        @Override // g0.i1
        public Matrix e() {
            return new Matrix(this.f22740c);
        }

        @Override // g0.i1
        public long getTimestamp() {
            return this.f22739a;
        }
    }

    public z0(x0.b0<Bitmap> b0Var) {
        this(b0Var.c(), b0Var.b(), b0Var.f(), b0Var.g(), b0Var.a().getTimestamp());
    }

    public static g0.i1 b(long j10, int i10, Matrix matrix) {
        return new b(j10, i10, matrix);
    }

    public static androidx.camera.core.d.a c(ByteBuffer byteBuffer, int i10, int i11) {
        return new a(i10, i11, byteBuffer);
    }

    @Override // androidx.camera.core.d
    public androidx.camera.core.d.a[] H1() {
        androidx.camera.core.d.a[] aVarArr;
        synchronized (this.f22732a) {
            a();
            androidx.camera.core.d.a[] aVarArr2 = this.f22735e;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }

    @Override // androidx.camera.core.d
    public g0.i1 L2() {
        g0.i1 i1Var;
        synchronized (this.f22732a) {
            a();
            i1Var = this.f22736f;
        }
        return i1Var;
    }

    @Override // androidx.camera.core.d
    public void N0(Rect rect) {
        synchronized (this.f22732a) {
            try {
                a();
                if (rect != null) {
                    this.f22734d.set(rect);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void a() {
        synchronized (this.f22732a) {
            x2.g.j(this.f22735e != null, "The image is closed.");
        }
    }

    @Override // androidx.camera.core.d, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f22732a) {
            a();
            this.f22735e = null;
        }
    }

    @Override // androidx.camera.core.d
    public int getFormat() {
        synchronized (this.f22732a) {
            a();
        }
        return 1;
    }

    @Override // androidx.camera.core.d
    public int getHeight() {
        int i10;
        synchronized (this.f22732a) {
            a();
            i10 = this.f22733c;
        }
        return i10;
    }

    @Override // androidx.camera.core.d
    public int getWidth() {
        int i10;
        synchronized (this.f22732a) {
            a();
            i10 = this.b;
        }
        return i10;
    }

    @Override // androidx.camera.core.d
    public Image q() {
        synchronized (this.f22732a) {
            a();
        }
        return null;
    }

    public z0(Bitmap bitmap, Rect rect, int i10, Matrix matrix, long j10) {
        this(w0.b.f(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i10, matrix, j10);
    }

    public z0(ByteBuffer byteBuffer, int i10, int i11, int i12, Rect rect, int i13, Matrix matrix, long j10) {
        this.f22732a = new Object();
        this.b = i11;
        this.f22733c = i12;
        this.f22734d = rect;
        this.f22736f = b(j10, i13, matrix);
        byteBuffer.rewind();
        this.f22735e = new androidx.camera.core.d.a[]{c(byteBuffer, i11 * i10, i10)};
    }
}
