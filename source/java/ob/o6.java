package ob;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class o6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27670a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f27671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p6 f27672d;

    public o6(p6 p6Var, String str, String str2) {
        Objects.requireNonNull(p6Var);
        this.f27672d = p6Var;
        o9.s.f(str);
        this.f27670a = str;
    }

    public final String a() {
        if (!this.b) {
            this.b = true;
            p6 p6Var = this.f27672d;
            this.f27671c = p6Var.p().getString(this.f27670a, null);
        }
        return this.f27671c;
    }

    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.f27672d.p().edit();
        editorEdit.putString(this.f27670a, str);
        editorEdit.apply();
        this.f27671c = str;
    }
}
