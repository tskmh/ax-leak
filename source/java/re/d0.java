package re;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f30707a = new d0();

    public static d0 a() {
        return f30707a;
    }

    public static d0 b(d0 d0Var) throws GeneralSecurityException {
        if (d0Var != null) {
            return d0Var;
        }
        throw new GeneralSecurityException("SecretKeyAccess is required");
    }
}
