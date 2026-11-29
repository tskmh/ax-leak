package ke;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class b<T> extends y0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC0400b f21376a = EnumC0400b.NOT_READY;
    public T b;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21377a;

        static {
            int[] iArr = new int[EnumC0400b.values().length];
            f21377a = iArr;
            try {
                iArr[EnumC0400b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21377a[EnumC0400b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: ke.b$b, reason: collision with other inner class name */
    public enum EnumC0400b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    public abstract T b();

    public final T d() {
        this.f21376a = EnumC0400b.DONE;
        return null;
    }

    public final boolean e() {
        this.f21376a = EnumC0400b.FAILED;
        this.b = b();
        if (this.f21376a == EnumC0400b.DONE) {
            return false;
        }
        this.f21376a = EnumC0400b.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        je.n.r(this.f21376a != EnumC0400b.FAILED);
        int i10 = a.f21377a[this.f21376a.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            return e();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f21376a = EnumC0400b.NOT_READY;
        T t8 = (T) k0.a(this.b);
        this.b = null;
        return t8;
    }
}
