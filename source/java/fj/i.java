package fj;

import androidx.appcompat.widget.SearchView;
import bh.r0;
import yh.k;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class i implements f.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.roblox.client.c f16178a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public lk.c f16183g = new lk.f();

    public i(com.roblox.client.c cVar) {
        this.f16178a = cVar;
        this.f16179c = cVar.d0(r0.J1);
        this.f16180d = this.f16178a.d0(r0.L1);
        this.f16181e = this.f16178a.d0(r0.I1);
        this.f16182f = this.f16178a.d0(r0.K1);
    }

    @Override // fj.f.e
    public boolean a(String str) {
        return false;
    }

    @Override // fj.f.e
    public boolean b(SearchView searchView, String str) {
        mw.c.d().j(new k(d(), str));
        searchView.onActionViewCollapsed();
        return true;
    }

    @Override // fj.f.e
    public String c() {
        int iD = d();
        if (iD != 1) {
            if (iD == 3) {
                return this.f16181e;
            }
            if (iD != 4) {
                return iD != 5 ? this.f16179c : this.f16182f;
            }
        }
        return this.f16180d;
    }

    @Override // fj.f.e
    public int d() {
        String strE = e();
        if (strE != null) {
            if (strE.contains("profile") || strE.contains("friends") || strE.contains("users")) {
                return 1;
            }
            if (strE.contains("games")) {
                return 2;
            }
            if (strE.contains("catalog")) {
                return 3;
            }
            if (strE.contains("groups")) {
                return 5;
            }
        }
        return 2;
    }

    public final String e() {
        String str = this.b;
        return str != null ? str : this.f16178a.d3();
    }

    public void f(String str) {
        this.b = str;
    }

    @Override // lk.c
    public cm.a getTheme() {
        return this.f16183g.getTheme();
    }
}
