package zg;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public enum a {
    L(1),
    M(0),
    Q(3),
    H(2);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a[] f39333f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39335a;

    static {
        a aVar = L;
        a aVar2 = M;
        a aVar3 = Q;
        f39333f = new a[]{aVar2, aVar, H, aVar3};
    }

    a(int i10) {
        this.f39335a = i10;
    }

    public int a() {
        return this.f39335a;
    }
}
