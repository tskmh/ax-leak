package gf;

import ff.u;
import re.d0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f17770a;

    public c(a aVar) {
        this.f17770a = aVar;
    }

    public static c a(byte[] bArr, d0 d0Var) {
        if (d0Var != null) {
            return new c(a.a(bArr));
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    public static c b(int i10) {
        return new c(a.a(u.a(i10)));
    }

    public int c() {
        return this.f17770a.c();
    }

    public byte[] d(d0 d0Var) {
        if (d0Var != null) {
            return this.f17770a.d();
        }
        throw new NullPointerException("SecretKeyAccess required");
    }
}
