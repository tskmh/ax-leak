package ge;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class y implements d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f17766c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile d0 f17767a;
    public volatile Object b = f17766c;

    public y(d0 d0Var) {
        this.f17767a = d0Var;
    }

    public static d0 b(d0 d0Var) {
        return d0Var instanceof y ? d0Var : new y(d0Var);
    }

    @Override // ge.e0
    public final Object a() {
        Object objA;
        Object obj = this.b;
        Object obj2 = f17766c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objA = this.b;
                if (objA == obj2) {
                    objA = this.f17767a.a();
                    Object obj3 = this.b;
                    if (obj3 != obj2 && obj3 != objA) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
                    }
                    this.b = objA;
                    this.f17767a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objA;
    }
}
