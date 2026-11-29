package ge;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class a0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17729a;

    public a0(Object obj) {
        this.f17729a = obj;
    }

    public static z b(Object obj) {
        if (obj != null) {
            return new a0(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // ge.e0
    public final Object a() {
        return this.f17729a;
    }
}
