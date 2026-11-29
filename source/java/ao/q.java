package ao;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class q implements fo.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<go.b> f3118a;
    public final List<io.a> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<go.e> f3119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<Character> f3120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f3121e;

    public q(List<go.b> list, List<io.a> list2, List<go.e> list3, Set<Character> set, f fVar) {
        this.f3118a = list;
        this.b = list2;
        this.f3119c = list3;
        this.f3120d = set;
        this.f3121e = fVar;
    }

    @Override // fo.c
    public <D> D a(Class<D> cls, String str) {
        return (D) this.f3121e.b(cls, str);
    }

    @Override // fo.c
    public List<go.e> b() {
        return this.f3119c;
    }

    @Override // fo.c
    public List<io.a> c() {
        return this.b;
    }

    @Override // fo.c
    public Set<Character> d() {
        return this.f3120d;
    }

    @Override // fo.c
    public List<go.b> e() {
        return this.f3118a;
    }
}
