package cl;

import android.graphics.Point;
import com.github.luben.zstd.BuildConfig;
import java.util.Locale;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5507a;
    public Point b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Point f5508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Point f5509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f5512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f5513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f5514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f5515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5516k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5517l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5518m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5519n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5520o;

    public i a(String str) {
        this.f5511f = str;
        return this;
    }

    public i b(String str) {
        this.f5515j = str;
        return this;
    }

    public String c() {
        String strH = h();
        Locale locale = Locale.ROOT;
        String str = this.f5515j;
        String str2 = String.format(locale, "Mozilla/5.0 (%dMB; %dx%d; %dx%d; %dx%d; %s; %s) %s (KHTML, like Gecko)  ROBLOX Android App %s %s Hybrid()%s  %s", Integer.valueOf(this.f5507a), Integer.valueOf(this.b.x), Integer.valueOf(this.b.y), Integer.valueOf(this.f5508c.x), Integer.valueOf(this.f5508c.y), Integer.valueOf(this.f5509d.x), Integer.valueOf(this.f5509d.y), o(this.f5510e), this.f5511f, this.f5512g, this.f5513h, strH, this.f5520o ? " AndroidPioneer" : BuildConfig.FLAVOR, String.format(locale, "%s RobloxApp/%s (%s; %s)", str, this.f5513h, this.f5514i, str));
        if (!this.f5517l) {
            return str2;
        }
        return str2 + " ChromeOS";
    }

    public i d(String str) {
        this.f5510e = str;
        return this;
    }

    public i e(String str) {
        this.f5514i = str;
        return this;
    }

    public i f(Point point) {
        this.f5509d = point;
        return this;
    }

    public i g(Point point) {
        this.f5508c = point;
        return this;
    }

    public String h() {
        if (this.f5518m) {
            return "VR";
        }
        if (this.f5516k) {
            return "Phone";
        }
        return this.f5519n ? "TV" : "Tablet";
    }

    public i i(boolean z10) {
        this.f5517l = z10;
        return this;
    }

    public i j(boolean z10) {
        this.f5516k = z10;
        return this;
    }

    public i k(boolean z10) {
        this.f5520o = z10;
        return this;
    }

    public i l(boolean z10) {
        this.f5519n = z10;
        return this;
    }

    public i m(boolean z10) {
        this.f5518m = z10;
        return this;
    }

    public i n(int i10) {
        this.f5507a = i10;
        return this;
    }

    public String o(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb2.append('_');
            } else {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    public i p(Point point) {
        this.b = point;
        return this;
    }

    public i q(String str) {
        this.f5513h = str;
        return this;
    }

    public i r(String str) {
        this.f5512g = str;
        return this;
    }
}
