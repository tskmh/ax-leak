package gb;

import java.util.Arrays;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class h1 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f17657a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17658c;

    public h1(int i10) {
        g1.a(i10, "initialCapacity");
        this.f17657a = new Object[i10];
        this.b = 0;
    }

    public final h1 b(Object obj) {
        obj.getClass();
        c(1);
        Object[] objArr = this.f17657a;
        int i10 = this.b;
        this.b = i10 + 1;
        objArr[i10] = obj;
        return this;
    }

    public final void c(int i10) {
        int length = this.f17657a.length;
        int iA = i1.a(length, this.b + i10);
        if (iA > length || this.f17658c) {
            this.f17657a = Arrays.copyOf(this.f17657a, iA);
            this.f17658c = false;
        }
    }
}
