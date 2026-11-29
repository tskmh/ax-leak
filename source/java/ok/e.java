package ok;

import com.github.luben.zstd.BuildConfig;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f28280a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f28281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f28282d;

    public e(String str) {
        q.h("rbx.baseurl", "Incoming base url: " + str);
        String strF = f(e(str));
        if (strF.startsWith("www.")) {
            this.f28280a = strF;
            this.f28281c = strF.substring(4);
        } else {
            this.f28280a = "www." + strF;
            this.f28281c = strF;
        }
        this.b = this.f28280a + "/";
        this.f28282d = this.f28281c + "/";
    }

    public String a() {
        return this.f28281c;
    }

    public String b() {
        return this.f28282d;
    }

    public String c() {
        return this.f28280a;
    }

    public String d() {
        return this.b;
    }

    public final String e(String str) {
        return Pattern.compile("^http:/*|^https:/*", 2).matcher(str).replaceFirst(BuildConfig.FLAVOR);
    }

    public final String f(String str) {
        return str.replaceAll("/+$", BuildConfig.FLAVOR);
    }

    public String toString() {
        return "BaseUrl{url='" + this.f28280a + "'}";
    }
}
