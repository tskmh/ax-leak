package f1;

import android.util.Size;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class j extends x.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f14970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f14971k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f14972l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List<Size> f14973m;

    public j(int i10, int i11, String str, List<Size> list) {
        this.f14970j = i10;
        this.f14971k = i11;
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f14972l = str;
        if (list == null) {
            throw new NullPointerException("Null typicalSizes");
        }
        this.f14973m = list;
    }

    @Override // f1.x.b
    public int c() {
        return this.f14971k;
    }

    @Override // f1.x.b
    public String d() {
        return this.f14972l;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x.b) {
            x.b bVar = (x.b) obj;
            if (this.f14970j == bVar.g() && this.f14971k == bVar.c() && this.f14972l.equals(bVar.d()) && this.f14973m.equals(bVar.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // f1.x.b
    public List<Size> f() {
        return this.f14973m;
    }

    @Override // f1.x.b
    public int g() {
        return this.f14970j;
    }

    public int hashCode() {
        return ((((((this.f14970j ^ 1000003) * 1000003) ^ this.f14971k) * 1000003) ^ this.f14972l.hashCode()) * 1000003) ^ this.f14973m.hashCode();
    }

    public String toString() {
        return "ConstantQuality{value=" + this.f14970j + ", highSpeedValue=" + this.f14971k + ", name=" + this.f14972l + ", typicalSizes=" + this.f14973m + "}";
    }
}
