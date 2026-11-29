package p001kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class a implements i, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21599a;
    public final Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f21602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21604g;

    public a(int i10, Class cls, String str, String str2, int i11) {
        this(i10, d.NO_RECEIVER, cls, str, str2, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f21602e == aVar.f21602e && this.f21603f == aVar.f21603f && this.f21604g == aVar.f21604g && Intrinsics.c(this.f21599a, aVar.f21599a) && Intrinsics.c(this.b, aVar.b) && this.f21600c.equals(aVar.f21600c) && this.f21601d.equals(aVar.f21601d);
    }

    @Override // p001kotlin.jvm.internal.i
    public int getArity() {
        return this.f21603f;
    }

    public int hashCode() {
        Object obj = this.f21599a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.b;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.f21600c.hashCode()) * 31) + this.f21601d.hashCode()) * 31) + (this.f21602e ? 1231 : 1237)) * 31) + this.f21603f) * 31) + this.f21604g;
    }

    public String toString() {
        return d0.i(this);
    }

    public a(int i10, Object obj, Class cls, String str, String str2, int i11) {
        this.f21599a = obj;
        this.b = cls;
        this.f21600c = str;
        this.f21601d = str2;
        this.f21602e = (i11 & 1) == 1;
        this.f21603f = i10;
        this.f21604g = i11 >> 1;
    }
}
