package ob;

import android.content.pm.PackageManager;
import android.util.Pair;
import com.github.luben.zstd.BuildConfig;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class ad extends ge {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f27115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m6 f27116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m6 f27117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m6 f27118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m6 f27119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m6 f27120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m6 f27121j;

    public ad(ve veVar) {
        super(veVar);
        this.f27115d = new HashMap();
        p6 p6VarX = this.f27674a.x();
        Objects.requireNonNull(p6VarX);
        this.f27116e = new m6(p6VarX, "last_delete_stale", 0L);
        p6 p6VarX2 = this.f27674a.x();
        Objects.requireNonNull(p6VarX2);
        this.f27117f = new m6(p6VarX2, "last_delete_stale_batch", 0L);
        p6 p6VarX3 = this.f27674a.x();
        Objects.requireNonNull(p6VarX3);
        this.f27118g = new m6(p6VarX3, "backoff", 0L);
        p6 p6VarX4 = this.f27674a.x();
        Objects.requireNonNull(p6VarX4);
        this.f27119h = new m6(p6VarX4, "last_upload", 0L);
        p6 p6VarX5 = this.f27674a.x();
        Objects.requireNonNull(p6VarX5);
        this.f27120i = new m6(p6VarX5, "last_upload_attempt", 0L);
        p6 p6VarX6 = this.f27674a.x();
        Objects.requireNonNull(p6VarX6);
        this.f27121j = new m6(p6VarX6, "midnight_offset", 0L);
    }

    @Override // ob.ge
    public final boolean l() {
        return false;
    }

    public final Pair m(String str, v8 v8Var) {
        return v8Var.o(u8.AD_STORAGE) ? n(str) : new Pair(BuildConfig.FLAVOR, Boolean.FALSE);
    }

    @Deprecated
    public final Pair n(String str) {
        zc zcVar;
        r8.a.C0600a c0600aA;
        h();
        l7 l7Var = this.f27674a;
        long jB = l7Var.e().b();
        zc zcVar2 = (zc) this.f27115d.get(str);
        if (zcVar2 != null && jB < zcVar2.f28075c) {
            return new Pair(zcVar2.f28074a, Boolean.valueOf(zcVar2.b));
        }
        r8.a.b(true);
        long jD = l7Var.w().D(str, e5.b) + jB;
        try {
            try {
                c0600aA = r8.a.a(l7Var.d());
            } catch (PackageManager.NameNotFoundException unused) {
                c0600aA = null;
                if (zcVar2 != null && jB < zcVar2.f28075c + this.f27674a.w().D(str, e5.f27262c)) {
                    return new Pair(zcVar2.f28074a, Boolean.valueOf(zcVar2.b));
                }
            }
            if (c0600aA == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String strA = c0600aA.a();
            zcVar = strA != null ? new zc(strA, c0600aA.b(), jD) : new zc(BuildConfig.FLAVOR, c0600aA.b(), jD);
            this.f27115d.put(str, zcVar);
            r8.a.b(false);
            return new Pair(zcVar.f28074a, Boolean.valueOf(zcVar.b));
        } catch (Exception e10) {
            this.f27674a.a().v().b("Unable to get advertising id", e10);
            zcVar = new zc(BuildConfig.FLAVOR, false, jD);
        }
    }

    @Deprecated
    public final String o(String str, boolean z10) {
        h();
        String str2 = z10 ? (String) n(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestC = ff.C();
        if (messageDigestC == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestC.digest(str2.getBytes())));
    }
}
