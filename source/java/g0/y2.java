package g0;

import android.util.Rational;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17059a;
    public Rational b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17061d;

    public static final class a {
        public final Rational b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f17063c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17062a = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f17064d = 0;

        public a(Rational rational, int i10) {
            this.b = rational;
            this.f17063c = i10;
        }

        public y2 a() {
            x2.g.h(this.b, "The crop aspect ratio must be set.");
            return new y2(this.f17062a, this.b, this.f17063c, this.f17064d);
        }

        public a b(int i10) {
            this.f17064d = i10;
            return this;
        }

        public a c(int i10) {
            this.f17062a = i10;
            return this;
        }
    }

    public y2(int i10, Rational rational, int i11, int i12) {
        this.f17059a = i10;
        this.b = rational;
        this.f17060c = i11;
        this.f17061d = i12;
    }

    public Rational a() {
        return this.b;
    }

    public int b() {
        return this.f17061d;
    }

    public int c() {
        return this.f17060c;
    }

    public int d() {
        return this.f17059a;
    }
}
