package df;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class o extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f12370a;
    public final gf.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gf.a f12371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f12372d;

    public o(i iVar, gf.a aVar, gf.a aVar2, Integer num) {
        this.f12370a = iVar;
        this.b = aVar;
        this.f12371c = aVar2;
        this.f12372d = num;
    }

    public static o c(i.a aVar, gf.a aVar2, Integer num) throws GeneralSecurityException {
        i iVarB = i.b(aVar);
        i.a aVar3 = i.a.f12327e;
        if (!aVar.equals(aVar3) && num == null) {
            throw new GeneralSecurityException("For given Variant " + aVar + " the value of idRequirement must be non-null");
        }
        if (aVar.equals(aVar3) && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (aVar2.c() == 32) {
            return new o(iVarB, aVar2, d(iVarB, num), num);
        }
        throw new GeneralSecurityException("Ed25519 key must be constructed with key of length 32 bytes, not " + aVar2.c());
    }

    public static gf.a d(i iVar, Integer num) {
        if (iVar.c() == i.a.f12327e) {
            return ye.e0.f37780a;
        }
        if (iVar.c() == i.a.f12325c || iVar.c() == i.a.f12326d) {
            return ye.e0.a(num.intValue());
        }
        if (iVar.c() == i.a.b) {
            return ye.e0.b(num.intValue());
        }
        throw new IllegalStateException("Unknown Variant: " + iVar.c());
    }

    @Override // re.l
    public Integer a() {
        return this.f12372d;
    }

    @Override // df.c1
    public gf.a b() {
        return this.f12371c;
    }

    public i e() {
        return this.f12370a;
    }

    public gf.a f() {
        return this.b;
    }
}
