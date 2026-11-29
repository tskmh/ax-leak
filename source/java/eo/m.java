package eo;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class m extends s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f13887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f13888h;

    public m() {
    }

    @Override // eo.s
    public void a(d0 d0Var) {
        d0Var.B(this);
    }

    @Override // eo.s
    public String m() {
        return "destination=" + this.f13887g + ", title=" + this.f13888h;
    }

    public String o() {
        return this.f13887g;
    }

    public m(String str, String str2) {
        this.f13887g = str;
        this.f13888h = str2;
    }
}
