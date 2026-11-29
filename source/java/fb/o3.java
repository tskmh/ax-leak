package fb;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class o3 extends r3 {
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15819e;

    public /* synthetic */ o3(byte[] bArr, int i10, int i11, boolean z10, n3 n3Var) {
        super(null);
        this.f15819e = Integer.MAX_VALUE;
        this.b = bArr;
        this.f15817c = 0;
    }

    public final int a(int i10) {
        int i11 = this.f15819e;
        this.f15819e = 0;
        int i12 = this.f15817c + this.f15818d;
        this.f15817c = i12;
        if (i12 <= 0) {
            this.f15818d = 0;
            return i11;
        }
        this.f15818d = i12;
        this.f15817c = 0;
        return i11;
    }
}
