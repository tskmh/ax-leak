package fj;

import android.app.Activity;
import androidx.p000lifecycle.InterfaceC0798r;
import bh.e0;
import bh.u0;
import bh.y0;
import f4.v;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y0 f16155a;

    public class a implements e0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v f16156a;

        public a(v vVar) {
            this.f16156a = vVar;
        }

        @Override // bh.e0.d
        public void a() {
            c.this.b(this.f16156a);
        }
    }

    public interface b {
        void a();
    }

    public c(y0 y0Var) {
        this.f16155a = y0Var;
    }

    public final void b(Activity activity) {
        if (activity != null) {
            dj.b.f().i(activity, dj.b.d.LOGOUT_BY_USER_IN_NATIVE);
        }
    }

    public void c(InterfaceC0798r interfaceC0798r) {
        if (this.f16155a == null) {
            return;
        }
        u0.v("logout");
        v vVarP = this.f16155a.p();
        e0 e0Var = new e0();
        e0Var.r2(2, 0);
        if (interfaceC0798r != null) {
            e0Var.a().a(interfaceC0798r);
        }
        e0Var.B2(new a(vVarP));
        e0Var.t2(vVarP.l1(), "dialog");
    }
}
