package ye;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class r {
    public static final r b = a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, String> f37860a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashMap<String, String> f37861a = new HashMap<>();

        public r a() {
            if (this.f37861a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            r rVar = new r(Collections.unmodifiableMap(this.f37861a));
            this.f37861a = null;
            return rVar;
        }
    }

    public static b a() {
        return new b();
    }

    public Map<String, String> b() {
        return this.f37860a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f37860a.equals(((r) obj).f37860a);
        }
        return false;
    }

    public int hashCode() {
        return this.f37860a.hashCode();
    }

    public String toString() {
        return this.f37860a.toString();
    }

    public r(Map<String, String> map) {
        this.f37860a = map;
    }
}
