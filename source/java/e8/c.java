package e8;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c<T> implements b<T> {
    public static final c<Object> b = new c<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f13273a;

    public c(T t8) {
        this.f13273a = t8;
    }

    public static <T> b<T> a(T t8) {
        return new c(d.c(t8, "instance cannot be null"));
    }

    @Override // yt.a
    public T get() {
        return this.f13273a;
    }
}
