package gf;

import java.math.BigInteger;
import re.d0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f17769a;

    public b(BigInteger bigInteger) {
        this.f17769a = bigInteger;
    }

    public static b a(BigInteger bigInteger, d0 d0Var) {
        if (d0Var != null) {
            return new b(bigInteger);
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    public BigInteger b(d0 d0Var) {
        if (d0Var != null) {
            return this.f17769a;
        }
        throw new NullPointerException("SecretKeyAccess required");
    }
}
