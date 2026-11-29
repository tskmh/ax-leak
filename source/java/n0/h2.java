package n0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public interface h2 extends l3 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n1.a<Integer> f25001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final n1.a<Integer> f25002k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final n1.a<g0.k0> f25003l;

    static {
        Class cls = Integer.TYPE;
        f25001j = n1.a.a("camerax.core.imageInput.inputFormat", cls);
        f25002k = n1.a.a("camerax.core.imageInput.secondaryInputFormat", cls);
        f25003l = n1.a.a("camerax.core.imageInput.inputDynamicRange", g0.k0.class);
    }

    default g0.k0 M() {
        return (g0.k0) x2.g.g((g0.k0) h(f25003l, g0.k0.f16898c));
    }

    default boolean Q() {
        return a(f25003l);
    }

    default int Z() {
        return ((Integer) h(f25002k, 0)).intValue();
    }

    default int p() {
        return ((Integer) e(f25001j)).intValue();
    }
}
