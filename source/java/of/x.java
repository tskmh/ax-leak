package of;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class x<T> implements ag.b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f28152c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f28153a = f28152c;
    public volatile ag.b<T> b;

    public x(ag.b<T> bVar) {
        this.b = bVar;
    }

    @Override // ag.b
    public T get() {
        T t8;
        T t10 = (T) this.f28153a;
        Object obj = f28152c;
        if (t10 != obj) {
            return t10;
        }
        synchronized (this) {
            try {
                t8 = (T) this.f28153a;
                if (t8 == obj) {
                    t8 = this.b.get();
                    this.f28153a = t8;
                    this.b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t8;
    }
}
