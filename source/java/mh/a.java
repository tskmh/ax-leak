package mh;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f23275a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f23277d;

    public a(long j10, String str) {
        this.f23275a = j10;
        this.b = str == null ? BuildConfig.FLAVOR : str;
        this.f23276c = BuildConfig.FLAVOR;
        this.f23277d = BuildConfig.FLAVOR;
    }

    public String a() {
        return this.f23277d;
    }

    public long b() {
        return this.f23275a;
    }

    public String c() {
        return this.f23276c;
    }

    public String d() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        return "User " + b();
    }

    public void e(String str) {
        this.f23277d = str;
    }

    public void f(long j10) {
        this.f23275a = j10;
    }

    public void g(String str) {
        this.f23276c = str;
    }

    public void h(String str) {
        this.b = str;
    }

    public void i(a aVar) {
        if (aVar == this) {
            return;
        }
        if (this.f23275a != aVar.b() && aVar.b() != -1) {
            f(aVar.b());
        }
        if (!this.b.equals(aVar.d()) && !aVar.d().isEmpty()) {
            h(aVar.d());
        }
        if (!this.f23276c.equals(aVar.c()) && !aVar.c().isEmpty()) {
            g(aVar.c());
        }
        if (this.f23277d.equals(aVar.a()) || aVar.a().isEmpty()) {
            return;
        }
        e(aVar.a());
    }
}
