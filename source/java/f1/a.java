package f1;

import android.util.Range;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Range<Integer> f14905a = new Range<>(0, Integer.MAX_VALUE);
    public static final Range<Integer> b = new Range<>(0, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f14906c = a().c(0).a();

    /* JADX INFO: renamed from: f1.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0289a {
        public abstract a a();

        public abstract AbstractC0289a b(Range<Integer> range);

        public abstract AbstractC0289a c(int i10);

        public abstract AbstractC0289a d(Range<Integer> range);

        public abstract AbstractC0289a e(int i10);
    }

    public static AbstractC0289a a() {
        return new c.b().f(-1).e(-1).c(-1).b(f14905a).d(b);
    }

    public abstract Range<Integer> b();

    public abstract int c();

    public abstract Range<Integer> d();

    public abstract int e();

    public abstract int f();
}
