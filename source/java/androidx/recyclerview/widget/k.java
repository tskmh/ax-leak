package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class k {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2814e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2818i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2811a = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2815f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2816g = 0;

    public boolean a(RecyclerView.c0 c0Var) {
        int i10 = this.f2812c;
        return i10 >= 0 && i10 < c0Var.b();
    }

    public View b(RecyclerView.x xVar) {
        View viewO = xVar.o(this.f2812c);
        this.f2812c += this.f2813d;
        return viewO;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.b + ", mCurrentPosition=" + this.f2812c + ", mItemDirection=" + this.f2813d + ", mLayoutDirection=" + this.f2814e + ", mStartLine=" + this.f2815f + ", mEndLine=" + this.f2816g + '}';
    }
}
