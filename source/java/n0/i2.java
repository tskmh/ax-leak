package n0;

import android.util.Pair;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public interface i2 extends l3 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final n1.a<Integer> f25015m = n1.a.a("camerax.core.imageOutput.targetAspectRatio", g0.d.class);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final n1.a<Integer> f25016n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final n1.a<Integer> f25017o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final n1.a<Integer> f25018p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final n1.a<Size> f25019q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final n1.a<Size> f25020r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final n1.a<Size> f25021s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final n1.a<List<Pair<Integer, Size[]>>> f25022t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final n1.a<a1.c> f25023u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final n1.a<List<Size>> f25024v;

    public interface a<B> {
        B b(a1.c cVar);

        B c(int i10);

        B d(Size size);
    }

    static {
        Class cls = Integer.TYPE;
        f25016n = n1.a.a("camerax.core.imageOutput.targetRotation", cls);
        f25017o = n1.a.a("camerax.core.imageOutput.appTargetRotation", cls);
        f25018p = n1.a.a("camerax.core.imageOutput.mirrorMode", cls);
        f25019q = n1.a.a("camerax.core.imageOutput.targetResolution", Size.class);
        f25020r = n1.a.a("camerax.core.imageOutput.defaultResolution", Size.class);
        f25021s = n1.a.a("camerax.core.imageOutput.maxResolution", Size.class);
        f25022t = n1.a.a("camerax.core.imageOutput.supportedResolutions", List.class);
        f25023u = n1.a.a("camerax.core.imageOutput.resolutionSelector", a1.c.class);
        f25024v = n1.a.a("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    static void Y(i2 i2Var) {
        boolean zA = i2Var.A();
        boolean z10 = i2Var.V(null) != null;
        if (zA && z10) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (i2Var.q(null) != null) {
            if (zA || z10) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default boolean A() {
        return a(f25015m);
    }

    default int C() {
        return ((Integer) e(f25015m)).intValue();
    }

    default int J(int i10) {
        return ((Integer) h(f25016n, Integer.valueOf(i10))).intValue();
    }

    default List<Size> N(List<Size> list) {
        List list2 = (List) h(f25024v, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    default Size R(Size size) {
        return (Size) h(f25020r, size);
    }

    default Size V(Size size) {
        return (Size) h(f25019q, size);
    }

    default int g0(int i10) {
        return ((Integer) h(f25018p, Integer.valueOf(i10))).intValue();
    }

    default Size i(Size size) {
        return (Size) h(f25021s, size);
    }

    default List<Pair<Integer, Size[]>> l(List<Pair<Integer, Size[]>> list) {
        return (List) h(f25022t, list);
    }

    default a1.c m() {
        return (a1.c) e(f25023u);
    }

    default a1.c q(a1.c cVar) {
        return (a1.c) h(f25023u, cVar);
    }

    default int t(int i10) {
        return ((Integer) h(f25017o, Integer.valueOf(i10))).intValue();
    }
}
