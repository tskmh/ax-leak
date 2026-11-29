package d8;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12001a;
    public final m8.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m8.a f12002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f12003d;

    public c(Context context, m8.a aVar, m8.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f12001a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f12002c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f12003d = str;
    }

    @Override // d8.h
    public Context b() {
        return this.f12001a;
    }

    @Override // d8.h
    @NonNull
    public String c() {
        return this.f12003d;
    }

    @Override // d8.h
    public m8.a d() {
        return this.f12002c;
    }

    @Override // d8.h
    public m8.a e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f12001a.equals(hVar.b()) && this.b.equals(hVar.e()) && this.f12002c.equals(hVar.d()) && this.f12003d.equals(hVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f12001a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.f12002c.hashCode()) * 1000003) ^ this.f12003d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f12001a + ", wallClock=" + this.b + ", monotonicClock=" + this.f12002c + ", backendName=" + this.f12003d + "}";
    }
}
