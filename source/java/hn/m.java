package hn;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class m implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18371a;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f18372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f18373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18375f;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18376a;

        static {
            int[] iArr = new int[c.values().length];
            f18376a = iArr;
            try {
                iArr[c.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18376a[c.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18376a[c.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18376a[c.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18376a[c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18376a[c.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f18377a;
        public final ew.z b;

        public b(String[] strArr, ew.z zVar) {
            this.f18377a = strArr;
            this.b = zVar;
        }

        public static b a(String... strArr) {
            try {
                ew.h[] hVarArr = new ew.h[strArr.length];
                ew.e eVar = new ew.e();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    p.i0(eVar, strArr[i10]);
                    eVar.readByte();
                    hVarArr[i10] = eVar.J2();
                }
                return new b((String[]) strArr.clone(), ew.z.j(hVarArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public enum c {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    public m() {
        this.b = new int[32];
        this.f18372c = new String[32];
        this.f18373d = new int[32];
    }

    public static m u(ew.g gVar) {
        return new o(gVar);
    }

    public final void A(int i10) {
        int i11 = this.f18371a;
        int[] iArr = this.b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new j("Nesting too deep at " + x());
            }
            this.b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f18372c;
            this.f18372c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f18373d;
            this.f18373d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.b;
        int i12 = this.f18371a;
        this.f18371a = i12 + 1;
        iArr3[i12] = i10;
    }

    public final Object E() {
        switch (a.f18376a[w().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                a();
                while (f()) {
                    arrayList.add(E());
                }
                c();
                return arrayList;
            case 2:
                u uVar = new u();
                b();
                while (f()) {
                    String strO = o();
                    Object objE = E();
                    Object objPut = uVar.put(strO, objE);
                    if (objPut != null) {
                        throw new j("Map key '" + strO + "' has multiple values at path " + x() + ": " + objPut + " and " + objE);
                    }
                }
                d();
                return uVar;
            case 3:
                return s();
            case 4:
                return Double.valueOf(k());
            case 5:
                return Boolean.valueOf(h());
            case 6:
                return p();
            default:
                throw new IllegalStateException("Expected a value but was " + w() + " at path " + x());
        }
    }

    public abstract int I(b bVar);

    public abstract int K(b bVar);

    public final void L(boolean z10) {
        this.f18375f = z10;
    }

    public final void N(boolean z10) {
        this.f18374e = z10;
    }

    public abstract void O();

    public abstract void Q();

    public final k T(String str) throws k {
        throw new k(str + " at path " + x());
    }

    public final j Y(Object obj, Object obj2) {
        if (obj == null) {
            return new j("Expected " + obj2 + " but was null at path " + x());
        }
        return new j("Expected " + obj2 + " but was " + obj + ", a " + obj.getClass().getName() + ", at path " + x());
    }

    public abstract void a();

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public final boolean e() {
        return this.f18375f;
    }

    public abstract boolean f();

    public final boolean g() {
        return this.f18374e;
    }

    public abstract boolean h();

    public abstract double k();

    public abstract int m();

    public abstract long n();

    public abstract String o();

    public abstract <T> T p();

    public abstract ew.g r();

    public abstract String s();

    public abstract c w();

    public final String x() {
        return n.a(this.f18371a, this.b, this.f18372c, this.f18373d);
    }

    public abstract m y();

    public abstract void z();

    public m(m mVar) {
        this.f18371a = mVar.f18371a;
        this.b = (int[]) mVar.b.clone();
        this.f18372c = (String[]) mVar.f18372c.clone();
        this.f18373d = (int[]) mVar.f18373d.clone();
        this.f18374e = mVar.f18374e;
        this.f18375f = mVar.f18375f;
    }
}
