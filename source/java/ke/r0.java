package ke;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class r0<E> extends w<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object[] f21446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final r0<Object> f21447i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f21448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f21449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f21450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f21451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f21452g;

    static {
        Object[] objArr = new Object[0];
        f21446h = objArr;
        f21447i = new r0<>(objArr, 0, objArr, 0, 0);
    }

    public r0(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f21448c = objArr;
        this.f21449d = i10;
        this.f21450e = objArr2;
        this.f21451f = i11;
        this.f21452g = i12;
    }

    @Override // ke.r
    public int b(Object[] objArr, int i10) {
        System.arraycopy(this.f21448c, 0, objArr, i10, this.f21452g);
        return i10 + this.f21452g;
    }

    @Override // ke.r
    public Object[] c() {
        return this.f21448c;
    }

    @Override // ke.r, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f21450e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iC = p.c(obj);
        while (true) {
            int i10 = iC & this.f21451f;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iC = i10 + 1;
        }
    }

    @Override // ke.r
    public int d() {
        return this.f21452g;
    }

    @Override // ke.r
    public int e() {
        return 0;
    }

    @Override // ke.r
    public boolean f() {
        return false;
    }

    @Override // ke.r, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: g */
    public y0<E> iterator() {
        return a().iterator();
    }

    @Override // ke.w, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f21449d;
    }

    @Override // ke.w
    public t<E> m() {
        return t.i(this.f21448c, this.f21452g);
    }

    @Override // ke.w
    public boolean n() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f21452g;
    }
}
