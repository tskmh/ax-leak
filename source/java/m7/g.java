package m7;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class g {
    public static final g b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1.i<String, g7.i> f22997a = new w1.i<>(20);

    public static g b() {
        return b;
    }

    public g7.i a(String str) {
        if (str == null) {
            return null;
        }
        return this.f22997a.d(str);
    }

    public void c(String str, g7.i iVar) {
        if (str == null) {
            return;
        }
        this.f22997a.e(str, iVar);
    }
}
