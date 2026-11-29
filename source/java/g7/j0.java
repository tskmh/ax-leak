package g7;

import android.annotation.SuppressLint;
import android.os.Build;
import java.util.HashSet;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet<i0> f17519a = new HashSet<>();

    @SuppressLint({"DefaultLocale"})
    public boolean a(i0 i0Var, boolean z10) {
        if (!z10) {
            return this.f17519a.remove(i0Var);
        }
        if (Build.VERSION.SDK_INT >= i0Var.f17516a) {
            return this.f17519a.add(i0Var);
        }
        t7.e.c(String.format("%s is not supported pre SDK %d", i0Var.name(), Integer.valueOf(i0Var.f17516a)));
        return false;
    }

    public boolean b(i0 i0Var) {
        return this.f17519a.contains(i0Var);
    }
}
