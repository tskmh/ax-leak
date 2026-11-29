package mi;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f23291a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23294e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f23296g;
    public String b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23292c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f23293d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f23295f = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f23297h = BuildConfig.FLAVOR;

    public enum a {
        GET,
        POST
    }

    public String a() {
        String str = this.b;
        return str == null ? BuildConfig.FLAVOR : str;
    }

    public int b() {
        return this.f23294e;
    }

    public void c(String str) {
        this.f23297h = str;
    }

    public void d(String str) {
        this.b = str;
    }

    public String e() {
        return this.f23292c;
    }

    public String toString() {
        return "HTTP Response for URL: " + this.f23292c + "\nRequest Type: " + this.f23291a + "\nResponse Body: " + this.b + "\nResponse Code: " + this.f23294e;
    }
}
