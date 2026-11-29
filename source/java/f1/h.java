package f1;

import android.net.Uri;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class h extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f14965a;

    public h(Uri uri) {
        if (uri == null) {
            throw new NullPointerException("Null outputUri");
        }
        this.f14965a = uri;
    }

    @Override // f1.v
    public Uri a() {
        return this.f14965a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v) {
            return this.f14965a.equals(((v) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f14965a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "OutputResults{outputUri=" + this.f14965a + "}";
    }
}
