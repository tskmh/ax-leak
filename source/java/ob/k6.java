package ob;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class k6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27540a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f27542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p6 f27543e;

    public k6(p6 p6Var, String str, boolean z10) {
        Objects.requireNonNull(p6Var);
        this.f27543e = p6Var;
        o9.s.f(str);
        this.f27540a = str;
        this.b = z10;
    }

    public final boolean a() {
        if (!this.f27541c) {
            this.f27541c = true;
            p6 p6Var = this.f27543e;
            this.f27542d = p6Var.p().getBoolean(this.f27540a, this.b);
        }
        return this.f27542d;
    }

    public final void b(boolean z10) {
        SharedPreferences.Editor editorEdit = this.f27543e.p().edit();
        editorEdit.putBoolean(this.f27540a, z10);
        editorEdit.apply();
        this.f27542d = z10;
    }
}
