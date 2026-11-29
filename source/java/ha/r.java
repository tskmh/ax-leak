package ha;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f18182d = new r(new q(null));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f18183a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18184c;

    public r(q qVar) {
        this.f18183a = qVar.e();
        this.b = qVar.f();
        this.f18184c = qVar.g();
    }

    public static q d() {
        return new q(null);
    }

    public final boolean a() {
        return this.f18183a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c() {
        return this.f18184c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (this.f18183a == rVar.f18183a && this.b == rVar.b && this.f18184c == rVar.f18184c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f18183a ? 1 : 0) * 31) + (this.b ? 1 : 0)) * 31) + (this.f18184c ? 1 : 0);
    }

    public /* synthetic */ r(q qVar, byte[] bArr) {
        this(qVar);
    }
}
