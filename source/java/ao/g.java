package ao;

import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class g implements io.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<eo.b0> f3077a;
    public final char b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f3081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f3082g;

    public g(List<eo.b0> list, char c10, boolean z10, boolean z11, g gVar) {
        this.f3077a = list;
        this.b = c10;
        this.f3079d = z10;
        this.f3080e = z11;
        this.f3081f = gVar;
        this.f3078c = list.size();
    }

    @Override // io.b
    public Iterable<eo.b0> a(int i10) {
        if (i10 >= 1 && i10 <= length()) {
            List<eo.b0> list = this.f3077a;
            return list.subList(list.size() - i10, this.f3077a.size());
        }
        throw new IllegalArgumentException("length must be between 1 and " + length() + ", was " + i10);
    }

    @Override // io.b
    public eo.b0 b() {
        return this.f3077a.get(0);
    }

    @Override // io.b
    public boolean c() {
        return this.f3080e;
    }

    @Override // io.b
    public eo.b0 d() {
        List<eo.b0> list = this.f3077a;
        return list.get(list.size() - 1);
    }

    @Override // io.b
    public Iterable<eo.b0> e(int i10) {
        if (i10 >= 1 && i10 <= length()) {
            return this.f3077a.subList(0, i10);
        }
        throw new IllegalArgumentException("length must be between 1 and " + length() + ", was " + i10);
    }

    @Override // io.b
    public int f() {
        return this.f3078c;
    }

    @Override // io.b
    public boolean g() {
        return this.f3079d;
    }

    @Override // io.b
    public int length() {
        return this.f3077a.size();
    }
}
