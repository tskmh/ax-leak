package c8;

import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class p implements z7.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<z7.c> f4929a;
    public final o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f4930c;

    public p(Set<z7.c> set, o oVar, s sVar) {
        this.f4929a = set;
        this.b = oVar;
        this.f4930c = sVar;
    }

    @Override // z7.i
    public <T> z7.h<T> a(String str, Class<T> cls, z7.c cVar, z7.g<T, byte[]> gVar) {
        if (this.f4929a.contains(cVar)) {
            return new r(this.b, str, cVar, gVar, this.f4930c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.f4929a));
    }
}
