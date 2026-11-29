package z;

import android.util.Size;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e extends g5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<Size> f38317a;
    public final List<Size> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f38319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f38320e;

    public e(List<Size> list, List<Size> list2, int i10, int i11, int i12) {
        this.f38317a = list;
        this.b = list2;
        this.f38318c = i10;
        this.f38319d = i11;
        this.f38320e = i12;
    }

    @Override // z.g5.b
    public List<Size> a() {
        return this.f38317a;
    }

    @Override // z.g5.b
    public List<Size> b() {
        return this.b;
    }

    @Override // z.g5.b
    public int c() {
        return this.f38320e;
    }

    @Override // z.g5.b
    public int d() {
        return this.f38318c;
    }

    @Override // z.g5.b
    public int e() {
        return this.f38319d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g5.b) {
            g5.b bVar = (g5.b) obj;
            List<Size> list = this.f38317a;
            if (list != null ? list.equals(bVar.a()) : bVar.a() == null) {
                List<Size> list2 = this.b;
                if (list2 != null ? list2.equals(bVar.b()) : bVar.b() == null) {
                    if (this.f38318c == bVar.d() && this.f38319d == bVar.e() && this.f38320e == bVar.c()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        List<Size> list = this.f38317a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        List<Size> list2 = this.b;
        return ((((((iHashCode ^ (list2 != null ? list2.hashCode() : 0)) * 1000003) ^ this.f38318c) * 1000003) ^ this.f38319d) * 1000003) ^ this.f38320e;
    }

    public String toString() {
        return "BestSizesAndMaxFpsForConfigs{bestSizes=" + this.f38317a + ", bestSizesForStreamUseCase=" + this.b + ", maxFpsForBestSizes=" + this.f38318c + ", maxFpsForStreamUseCase=" + this.f38319d + ", maxFpsForAllSizes=" + this.f38320e + "}";
    }
}
