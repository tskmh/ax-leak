package g7;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17521a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f17525f;

    public k0(int i10, int i11, String str, String str2, String str3) {
        this.f17521a = i10;
        this.b = i11;
        this.f17522c = str;
        this.f17523d = str2;
        this.f17524e = str3;
    }

    public k0 a(float f10) {
        k0 k0Var = new k0((int) (this.f17521a * f10), (int) (this.b * f10), this.f17522c, this.f17523d, this.f17524e);
        Bitmap bitmap = this.f17525f;
        if (bitmap != null) {
            k0Var.g(Bitmap.createScaledBitmap(bitmap, k0Var.f17521a, k0Var.b, true));
        }
        return k0Var;
    }

    public Bitmap b() {
        return this.f17525f;
    }

    public String c() {
        return this.f17523d;
    }

    public int d() {
        return this.b;
    }

    public String e() {
        return this.f17522c;
    }

    public int f() {
        return this.f17521a;
    }

    public void g(Bitmap bitmap) {
        this.f17525f = bitmap;
    }
}
