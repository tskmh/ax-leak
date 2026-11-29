package ke;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class p0<E> extends t<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t<Object> f21426e = new p0(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f21427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f21428d;

    public p0(Object[] objArr, int i10) {
        this.f21427c = objArr;
        this.f21428d = i10;
    }

    @Override // ke.t, ke.r
    public int b(Object[] objArr, int i10) {
        System.arraycopy(this.f21427c, 0, objArr, i10, this.f21428d);
        return i10 + this.f21428d;
    }

    @Override // ke.r
    public Object[] c() {
        return this.f21427c;
    }

    @Override // ke.r
    public int d() {
        return this.f21428d;
    }

    @Override // ke.r
    public int e() {
        return 0;
    }

    @Override // ke.r
    public boolean f() {
        return false;
    }

    @Override // java.util.List
    public E get(int i10) {
        je.n.j(i10, this.f21428d);
        E e10 = (E) this.f21427c[i10];
        Objects.requireNonNull(e10);
        return e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21428d;
    }
}
