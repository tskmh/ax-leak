package n0;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25004a;
    public final Set<Class<? extends g3>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<Class<? extends g3>> f25005c;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f25006a = true;
        public Set<Class<? extends g3>> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Set<Class<? extends g3>> f25007c;

        public h3 a() {
            return new h3(this.f25006a, this.b, this.f25007c);
        }

        public b b(Set<Class<? extends g3>> set) {
            this.f25007c = new HashSet(set);
            return this;
        }

        public b c(Set<Class<? extends g3>> set) {
            this.b = new HashSet(set);
            return this;
        }

        public b d(boolean z10) {
            this.f25006a = z10;
            return this;
        }
    }

    public static h3 b() {
        return new b().d(true).a();
    }

    public boolean a(Class<? extends g3> cls, boolean z10) {
        if (this.b.contains(cls)) {
            return true;
        }
        return !this.f25005c.contains(cls) && this.f25004a && z10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h3)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        h3 h3Var = (h3) obj;
        return this.f25004a == h3Var.f25004a && Objects.equals(this.b, h3Var.b) && Objects.equals(this.f25005c, h3Var.f25005c);
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f25004a), this.b, this.f25005c);
    }

    public String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f25004a + ", forceEnabledQuirks=" + this.b + ", forceDisabledQuirks=" + this.f25005c + '}';
    }

    public h3(boolean z10, Set<Class<? extends g3>> set, Set<Class<? extends g3>> set2) {
        this.f25004a = z10;
        this.b = set == null ? Collections.EMPTY_SET : new HashSet<>(set);
        this.f25005c = set2 == null ? Collections.EMPTY_SET : new HashSet<>(set2);
    }
}
