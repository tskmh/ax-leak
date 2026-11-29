package fb;

import java.util.AbstractMap;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class j1 extends e1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k1 f15786c;

    public j1(k1 k1Var) {
        this.f15786c = k1Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return new AbstractMap.SimpleImmutableEntry(this.f15786c.f15789c.f15794c.f15919e.get(i10), this.f15786c.f15789c.f15795d.get(i10));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15786c.f15789c.size();
    }
}
