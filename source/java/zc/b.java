package zc;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f39251a;
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39252c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public b(a aVar) {
        this.f39251a = (View) aVar;
    }

    public final void a() {
        ViewParent parent = this.f39251a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).f(this.f39251a);
        }
    }

    public int b() {
        return this.f39252c;
    }

    public boolean c() {
        return this.b;
    }

    public void d(@NonNull Bundle bundle) {
        this.b = bundle.getBoolean("expanded", false);
        this.f39252c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.b) {
            a();
        }
    }

    @NonNull
    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.b);
        bundle.putInt("expandedComponentIdHint", this.f39252c);
        return bundle;
    }

    public void f(int i10) {
        this.f39252c = i10;
    }
}
