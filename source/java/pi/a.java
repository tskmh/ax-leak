package pi;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class a<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29209a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f29211d;

    public a(int i10, int i11, float f10) {
        this.f29209a = i10;
        this.f29210c = i11;
        this.f29211d = f10;
    }

    @Override // pi.d
    public void b() {
        this.b++;
        this.f29209a = (int) (this.f29209a * this.f29211d);
    }

    @Override // pi.d
    public boolean c() {
        return this.b < this.f29210c;
    }

    @Override // pi.d
    public int d() {
        return this.f29209a;
    }
}
