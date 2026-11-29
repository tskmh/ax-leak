package f1;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class l extends f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14986a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f14987c;

    public l(long j10, long j11, b bVar) {
        this.f14986a = j10;
        this.b = j11;
        if (bVar == null) {
            throw new NullPointerException("Null audioStats");
        }
        this.f14987c = bVar;
    }

    @Override // f1.f1
    public b a() {
        return this.f14987c;
    }

    @Override // f1.f1
    public long b() {
        return this.b;
    }

    @Override // f1.f1
    public long c() {
        return this.f14986a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f1) {
            f1 f1Var = (f1) obj;
            if (this.f14986a == f1Var.c() && this.b == f1Var.b() && this.f14987c.equals(f1Var.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f14986a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f14987c.hashCode();
    }

    public String toString() {
        return "RecordingStats{recordedDurationNanos=" + this.f14986a + ", numBytesRecorded=" + this.b + ", audioStats=" + this.f14987c + "}";
    }
}
