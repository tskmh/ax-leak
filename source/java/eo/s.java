package eo;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f13898a = null;
    public s b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s f13899c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f13900d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s f13901e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<y> f13902f = null;

    public abstract void a(d0 d0Var);

    public void b(y yVar) {
        if (this.f13902f == null) {
            this.f13902f = new ArrayList();
        }
        this.f13902f.add(yVar);
    }

    public void c(s sVar) {
        sVar.n();
        sVar.k(this);
        s sVar2 = this.f13899c;
        if (sVar2 != null) {
            sVar2.f13901e = sVar;
            sVar.f13900d = sVar2;
        } else {
            this.b = sVar;
        }
        this.f13899c = sVar;
    }

    public s d() {
        return this.b;
    }

    public s e() {
        return this.f13899c;
    }

    public s f() {
        return this.f13901e;
    }

    public s g() {
        return this.f13898a;
    }

    public List<y> h() {
        List<y> list = this.f13902f;
        return list != null ? Collections.unmodifiableList(list) : Collections.EMPTY_LIST;
    }

    public void i(s sVar) {
        sVar.n();
        s sVar2 = this.f13901e;
        sVar.f13901e = sVar2;
        if (sVar2 != null) {
            sVar2.f13900d = sVar;
        }
        sVar.f13900d = this;
        this.f13901e = sVar;
        s sVar3 = this.f13898a;
        sVar.f13898a = sVar3;
        if (sVar.f13901e == null) {
            sVar3.f13899c = sVar;
        }
    }

    public void j(s sVar) {
        sVar.n();
        s sVar2 = this.f13900d;
        sVar.f13900d = sVar2;
        if (sVar2 != null) {
            sVar2.f13901e = sVar;
        }
        sVar.f13901e = this;
        this.f13900d = sVar;
        s sVar3 = this.f13898a;
        sVar.f13898a = sVar3;
        if (sVar.f13900d == null) {
            sVar3.b = sVar;
        }
    }

    public void k(s sVar) {
        this.f13898a = sVar;
    }

    public void l(List<y> list) {
        if (list.isEmpty()) {
            this.f13902f = null;
        } else {
            this.f13902f = new ArrayList(list);
        }
    }

    public String m() {
        return BuildConfig.FLAVOR;
    }

    public void n() {
        s sVar = this.f13900d;
        if (sVar != null) {
            sVar.f13901e = this.f13901e;
        } else {
            s sVar2 = this.f13898a;
            if (sVar2 != null) {
                sVar2.b = this.f13901e;
            }
        }
        s sVar3 = this.f13901e;
        if (sVar3 != null) {
            sVar3.f13900d = sVar;
        } else {
            s sVar4 = this.f13898a;
            if (sVar4 != null) {
                sVar4.f13899c = sVar;
            }
        }
        this.f13898a = null;
        this.f13901e = null;
        this.f13900d = null;
    }

    public String toString() {
        return getClass().getSimpleName() + "{" + m() + "}";
    }
}
