package m7;

import android.graphics.PointF;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22971a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f22973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f22976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22978i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f22979j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22980k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PointF f22981l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f22982m;

    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public b(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        a(str, str2, f10, aVar, i10, f11, f12, i11, i12, f13, z10, pointF, pointF2);
    }

    public void a(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        this.f22971a = str;
        this.b = str2;
        this.f22972c = f10;
        this.f22973d = aVar;
        this.f22974e = i10;
        this.f22975f = f11;
        this.f22976g = f12;
        this.f22977h = i11;
        this.f22978i = i12;
        this.f22979j = f13;
        this.f22980k = z10;
        this.f22981l = pointF;
        this.f22982m = pointF2;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f22971a.hashCode() * 31) + this.b.hashCode()) * 31) + this.f22972c)) * 31) + this.f22973d.ordinal()) * 31) + this.f22974e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f22975f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f22977h;
    }

    public b() {
    }
}
