package b8;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class h extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3740a;

    public h(long j10) {
        this.f3740a = j10;
    }

    @Override // b8.n
    public long c() {
        return this.f3740a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof n) && this.f3740a == ((n) obj).c();
    }

    public int hashCode() {
        long j10 = this.f3740a;
        return ((int) (j10 ^ (j10 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f3740a + "}";
    }
}
