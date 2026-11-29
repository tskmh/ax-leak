package ob;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class s6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l7 f27820a;

    public s6(ve veVar) {
        this.f27820a = veVar.g0();
    }

    public final boolean a() {
        try {
            l7 l7Var = this.f27820a;
            x9.b bVarA = x9.c.a(l7Var.d());
            if (bVarA != null) {
                return bVarA.e("com.android.vending", 128).versionCode >= 80837300;
            }
            l7Var.a().w().a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e10) {
            this.f27820a.a().w().b("Failed to retrieve Play Store version for Install Referrer", e10);
            return false;
        }
    }
}
