package v2;

import android.util.Base64;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34199a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<List<byte[]>> f34201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f34204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f34205h;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this(str, str2, str3, list, null, null);
    }

    public final String a(String str, String str2, String str3, String str4, String str5) {
        return str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    public List<List<byte[]>> b() {
        return this.f34201d;
    }

    public int c() {
        return this.f34202e;
    }

    public String d() {
        return this.f34205h;
    }

    public String e() {
        return this.f34199a;
    }

    public String f() {
        return this.b;
    }

    public String g() {
        return this.f34200c;
    }

    public String h() {
        return this.f34203f;
    }

    public String i() {
        return this.f34204g;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f34199a + ", mProviderPackage: " + this.b + ", mQuery: " + this.f34200c + ", mSystemFont: " + this.f34203f + ", mVariationSettings: " + this.f34204g + ", mCertificates:");
        for (int i10 = 0; i10 < this.f34201d.size(); i10++) {
            sb2.append(" [");
            List<byte[]> list = this.f34201d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString(list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f34202e);
        return sb2.toString();
    }

    public e(String str, String str2, String str3, List<List<byte[]>> list, String str4, String str5) {
        this.f34199a = (String) x2.g.g(str);
        this.b = (String) x2.g.g(str2);
        this.f34200c = (String) x2.g.g(str3);
        this.f34201d = (List) x2.g.g(list);
        this.f34202e = 0;
        this.f34203f = str4;
        this.f34204g = str5;
        this.f34205h = a(str, str2, str3, str4, str5);
    }
}
