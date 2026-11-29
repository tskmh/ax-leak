package ce;

import android.app.PendingIntent;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class g extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4967a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f4971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f4972g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PendingIntent f4973h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f4974i;

    public g(int i10, int i11, int i12, long j10, long j11, List list, List list2, PendingIntent pendingIntent, List list3) {
        this.f4967a = i10;
        this.b = i11;
        this.f4968c = i12;
        this.f4969d = j10;
        this.f4970e = j11;
        this.f4971f = list;
        this.f4972g = list2;
        this.f4973h = pendingIntent;
        this.f4974i = list3;
    }

    @Override // ce.e
    public final long a() {
        return this.f4969d;
    }

    @Override // ce.e
    public final int c() {
        return this.f4968c;
    }

    public final boolean equals(Object obj) {
        List list;
        List list2;
        PendingIntent pendingIntent;
        List list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f4967a == eVar.h() && this.b == eVar.i() && this.f4968c == eVar.c() && this.f4969d == eVar.a() && this.f4970e == eVar.j() && ((list = this.f4971f) != null ? list.equals(eVar.l()) : eVar.l() == null) && ((list2 = this.f4972g) != null ? list2.equals(eVar.k()) : eVar.k() == null) && ((pendingIntent = this.f4973h) != null ? pendingIntent.equals(eVar.g()) : eVar.g() == null) && ((list3 = this.f4974i) != null ? list3.equals(eVar.m()) : eVar.m() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // ce.e
    @Deprecated
    public final PendingIntent g() {
        return this.f4973h;
    }

    @Override // ce.e
    public final int h() {
        return this.f4967a;
    }

    public final int hashCode() {
        int i10 = ((((this.f4967a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.f4968c;
        long j10 = this.f4969d;
        long j11 = j10 ^ (j10 >>> 32);
        long j12 = this.f4970e;
        long j13 = (j12 >>> 32) ^ j12;
        List list = this.f4971f;
        int iHashCode = ((((((i10 * 1000003) ^ ((int) j11)) * 1000003) ^ ((int) j13)) * 1000003) ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.f4972g;
        int iHashCode2 = (iHashCode ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        PendingIntent pendingIntent = this.f4973h;
        int iHashCode3 = (iHashCode2 ^ (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 1000003;
        List list3 = this.f4974i;
        return iHashCode3 ^ (list3 != null ? list3.hashCode() : 0);
    }

    @Override // ce.e
    public final int i() {
        return this.b;
    }

    @Override // ce.e
    public final long j() {
        return this.f4970e;
    }

    @Override // ce.e
    public final List k() {
        return this.f4972g;
    }

    @Override // ce.e
    public final List l() {
        return this.f4971f;
    }

    @Override // ce.e
    public final List m() {
        return this.f4974i;
    }

    public final String toString() {
        return "SplitInstallSessionState{sessionId=" + this.f4967a + ", status=" + this.b + ", errorCode=" + this.f4968c + ", bytesDownloaded=" + this.f4969d + ", totalBytesToDownload=" + this.f4970e + ", moduleNamesNullable=" + String.valueOf(this.f4971f) + ", languagesNullable=" + String.valueOf(this.f4972g) + ", resolutionIntent=" + String.valueOf(this.f4973h) + ", splitFileIntents=" + String.valueOf(this.f4974i) + "}";
    }
}
