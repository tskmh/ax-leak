package vd;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class x0 extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34376a;

    @Override // vd.c.a
    public final int a() {
        return 0;
    }

    @Override // vd.c.a
    public final long b() {
        return this.f34376a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c.a) {
            c.a aVar = (c.a) obj;
            if (this.f34376a == aVar.b()) {
                aVar.a();
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f34376a;
        return (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
    }

    public final String toString() {
        return "PrepareIntegrityTokenRequest{cloudProjectNumber=" + this.f34376a + ", webViewRequestMode=0}";
    }
}
