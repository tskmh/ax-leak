package fb;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class d3 extends f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15762a = 0;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m3 f15763c;

    public d3(m3 m3Var) {
        this.f15763c = m3Var;
        this.b = m3Var.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15762a < this.b;
    }

    @Override // fb.h3
    public final byte zza() {
        int i10 = this.f15762a;
        if (i10 >= this.b) {
            throw new NoSuchElementException();
        }
        this.f15762a = i10 + 1;
        return this.f15763c.c(i10);
    }
}
