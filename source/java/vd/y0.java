package vd;

import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class y0 extends c.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34378a;
    public Set b;

    @Override // vd.c.d.a
    public final c.d a() {
        Set set = this.b;
        if (set != null) {
            return new a1(this.f34378a, set, null);
        }
        throw new IllegalStateException("Missing required properties: verdictOptOut");
    }

    @Override // vd.c.d.a
    public final c.d.a b(String str) {
        this.f34378a = str;
        return this;
    }

    public final c.d.a c(Set<Integer> set) {
        if (set == null) {
            throw new NullPointerException("Null verdictOptOut");
        }
        this.b = set;
        return this;
    }
}
