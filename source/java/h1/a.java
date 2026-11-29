package h1;

import java.util.List;
import n0.a2;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class a extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18038a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<a2.a> f18039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<a2.c> f18040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a2.a f18041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a2.c f18042f;

    public a(int i10, int i11, List<a2.a> list, List<a2.c> list2, a2.a aVar, a2.c cVar) {
        this.f18038a = i10;
        this.b = i11;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.f18039c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.f18040d = list2;
        this.f18041e = aVar;
        if (cVar == null) {
            throw new NullPointerException("Null defaultVideoProfile");
        }
        this.f18042f = cVar;
    }

    @Override // n0.a2
    public int a() {
        return this.f18038a;
    }

    @Override // n0.a2
    public List<a2.c> b() {
        return this.f18040d;
    }

    @Override // n0.a2
    public int e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        a2.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f18038a == iVar.a() && this.b == iVar.e() && this.f18039c.equals(iVar.f()) && this.f18040d.equals(iVar.b()) && ((aVar = this.f18041e) != null ? aVar.equals(iVar.j()) : iVar.j() == null) && this.f18042f.equals(iVar.k())) {
                return true;
            }
        }
        return false;
    }

    @Override // n0.a2
    public List<a2.a> f() {
        return this.f18039c;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f18038a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.f18039c.hashCode()) * 1000003) ^ this.f18040d.hashCode()) * 1000003;
        a2.a aVar = this.f18041e;
        return ((iHashCode ^ (aVar == null ? 0 : aVar.hashCode())) * 1000003) ^ this.f18042f.hashCode();
    }

    @Override // h1.i
    public a2.a j() {
        return this.f18041e;
    }

    @Override // h1.i
    public a2.c k() {
        return this.f18042f;
    }

    public String toString() {
        return "VideoValidatedEncoderProfilesProxy{defaultDurationSeconds=" + this.f18038a + ", recommendedFileFormat=" + this.b + ", audioProfiles=" + this.f18039c + ", videoProfiles=" + this.f18040d + ", defaultAudioProfile=" + this.f18041e + ", defaultVideoProfile=" + this.f18042f + "}";
    }
}
