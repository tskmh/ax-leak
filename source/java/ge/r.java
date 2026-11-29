package ge;

import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class r extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f17751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f17752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f17753e;

    public r(s sVar, int i10, int i11) {
        this.f17753e = sVar;
        this.f17751c = i10;
        this.f17752d = i11;
    }

    @Override // ge.p
    public final int b() {
        return this.f17753e.c() + this.f17751c + this.f17752d;
    }

    @Override // ge.p
    public final int c() {
        return this.f17753e.c() + this.f17751c;
    }

    @Override // ge.p
    public final Object[] d() {
        return this.f17753e.d();
    }

    @Override // ge.s
    /* JADX INFO: renamed from: e */
    public final s subList(int i10, int i11) {
        m.c(i10, i11, this.f17752d);
        int i12 = this.f17751c;
        return this.f17753e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        m.a(i10, this.f17752d, "index");
        return this.f17753e.get(i10 + this.f17751c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17752d;
    }

    @Override // ge.s, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
