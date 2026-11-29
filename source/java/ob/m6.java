package ob;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27612a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f27614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p6 f27615e;

    public m6(p6 p6Var, String str, long j10) {
        Objects.requireNonNull(p6Var);
        this.f27615e = p6Var;
        o9.s.f(str);
        this.f27612a = str;
        this.b = j10;
    }

    public final long a() {
        if (!this.f27613c) {
            this.f27613c = true;
            p6 p6Var = this.f27615e;
            this.f27614d = p6Var.p().getLong(this.f27612a, this.b);
        }
        return this.f27614d;
    }

    public final void b(long j10) {
        SharedPreferences.Editor editorEdit = this.f27615e.p().edit();
        editorEdit.putLong(this.f27612a, j10);
        editorEdit.apply();
        this.f27614d = j10;
    }
}
