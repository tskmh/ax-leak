package y5;

import android.app.Notification;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37540a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f37541c;

    public k(int i10, Notification notification, int i11) {
        this.f37540a = i10;
        this.f37541c = notification;
        this.b = i11;
    }

    public int a() {
        return this.b;
    }

    public Notification b() {
        return this.f37541c;
    }

    public int c() {
        return this.f37540a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f37540a == kVar.f37540a && this.b == kVar.b) {
            return this.f37541c.equals(kVar.f37541c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f37540a * 31) + this.b) * 31) + this.f37541c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f37540a + ", mForegroundServiceType=" + this.b + ", mNotification=" + this.f37541c + '}';
    }
}
