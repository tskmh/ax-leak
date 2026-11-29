package nk;

import androidx.p000lifecycle.a0;
import androidx.p000lifecycle.d0;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final cm.a f25832k = cm.a.LIGHT;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f25833a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f25840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d0<cm.a> f25841j;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f25842a = new c();
    }

    public static c c() {
        return a.f25842a;
    }

    public void a() {
        this.b = 0;
        this.f25838g = 0;
        this.f25836e = BuildConfig.FLAVOR;
        this.f25834c = null;
        this.f25837f = true;
        v(-1L);
        u(f25832k);
    }

    public String b() {
        String str = this.f25836e;
        return (str == null || str.equals("null")) ? BuildConfig.FLAVOR : this.f25836e;
    }

    public int d() {
        return this.f25839h;
    }

    public int e() {
        return this.b;
    }

    public int f() {
        return this.f25838g;
    }

    public cm.a g() {
        cm.a aVarF = this.f25841j.f();
        return aVarF != null ? aVarF : f25832k;
    }

    public a0<cm.a> h() {
        return this.f25841j;
    }

    public String i() {
        return g().toString();
    }

    public long j() {
        return this.f25833a;
    }

    public String k() {
        String str = this.f25835d;
        return (str == null || str.equals("null")) ? BuildConfig.FLAVOR : this.f25835d;
    }

    public boolean l() {
        return this.f25840i;
    }

    public void m() {
        if (this.f25841j.f() == null) {
            u(f25832k);
        }
    }

    public boolean n() {
        return this.f25837f;
    }

    public void o(String str) {
        this.f25836e = str;
    }

    public void p(boolean z10) {
        this.f25840i = z10;
    }

    public void q(boolean z10) {
        this.f25837f = z10;
    }

    public void r(int i10) {
        this.f25839h = i10;
    }

    public void s(int i10) {
        this.b = i10;
    }

    public void t(int i10) {
        this.f25838g = i10;
    }

    public void u(cm.a aVar) {
        this.f25841j.o(aVar);
    }

    public void v(long j10) {
        this.f25833a = j10;
        e.f25843a.c(j10);
    }

    public void w(String str) {
        this.f25835d = str;
    }

    public c() {
        this.f25833a = -1L;
        this.f25837f = true;
        this.f25841j = new d0<>();
    }
}
