package fb;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class n1 extends c2 {
    public static final Object b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f15812a;

    public n1(Object obj) {
        this.f15812a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15812a != b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f15812a;
        Object obj2 = b;
        if (obj == obj2) {
            throw new NoSuchElementException();
        }
        this.f15812a = obj2;
        return obj;
    }
}
