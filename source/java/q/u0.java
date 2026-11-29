package q;

import androidx.core.view.inputmethod.EditorInfoCompat;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29681a = 0;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29682c = EditorInfoCompat.IME_FLAG_FORCE_ASCII;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29683d = EditorInfoCompat.IME_FLAG_FORCE_ASCII;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29684e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29685f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29686g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29687h = false;

    public int a() {
        return this.f29686g ? this.f29681a : this.b;
    }

    public int b() {
        return this.f29681a;
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.f29686g ? this.b : this.f29681a;
    }

    public void e(int i10, int i11) {
        this.f29687h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f29684e = i10;
            this.f29681a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f29685f = i11;
            this.b = i11;
        }
    }

    public void f(boolean z10) {
        if (z10 == this.f29686g) {
            return;
        }
        this.f29686g = z10;
        if (!this.f29687h) {
            this.f29681a = this.f29684e;
            this.b = this.f29685f;
            return;
        }
        if (z10) {
            int i10 = this.f29683d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f29684e;
            }
            this.f29681a = i10;
            int i11 = this.f29682c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f29685f;
            }
            this.b = i11;
            return;
        }
        int i12 = this.f29682c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f29684e;
        }
        this.f29681a = i12;
        int i13 = this.f29683d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f29685f;
        }
        this.b = i13;
    }

    public void g(int i10, int i11) {
        this.f29682c = i10;
        this.f29683d = i11;
        this.f29687h = true;
        if (this.f29686g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f29681a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f29681a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.b = i11;
        }
    }
}
