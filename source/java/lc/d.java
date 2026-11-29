package lc;

import android.view.View;
import androidx.core.view.o0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f22096a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22100f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22101g = true;

    public d(View view) {
        this.f22096a = view;
    }

    public void a() {
        View view = this.f22096a;
        o0.X(view, this.f22098d - (view.getTop() - this.b));
        View view2 = this.f22096a;
        o0.W(view2, this.f22099e - (view2.getLeft() - this.f22097c));
    }

    public int b() {
        return this.f22098d;
    }

    public void c() {
        this.b = this.f22096a.getTop();
        this.f22097c = this.f22096a.getLeft();
    }

    public boolean d(int i10) {
        if (!this.f22101g || this.f22099e == i10) {
            return false;
        }
        this.f22099e = i10;
        a();
        return true;
    }

    public boolean e(int i10) {
        if (!this.f22100f || this.f22098d == i10) {
            return false;
        }
        this.f22098d = i10;
        a();
        return true;
    }
}
