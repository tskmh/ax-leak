package eo;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class o extends s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f13890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f13891h;

    public o() {
    }

    @Override // eo.s
    public void a(d0 d0Var) {
        d0Var.q(this);
    }

    @Override // eo.s
    public String m() {
        return "destination=" + this.f13890g + ", title=" + this.f13891h;
    }

    public String o() {
        return this.f13890g;
    }

    public o(String str, String str2) {
        this.f13890g = str;
        this.f13891h = str2;
    }
}
