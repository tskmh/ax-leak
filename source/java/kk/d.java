package kk;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21498a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21499c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21500d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21501e;

    public d(String str, int i10) {
        this.f21498a = str;
        this.b = i10;
    }

    public void a(String str) {
        this.f21499c = str;
    }

    public void b(boolean z10) {
        this.f21500d = z10;
    }

    public String toString() {
        return String.format("TCP Response for Address:Port -> %s:%s\nSuccessful: %s\nResponse Code: %s\nResponse Message: %s", this.f21498a, Integer.valueOf(this.b), Boolean.valueOf(this.f21500d), Integer.valueOf(this.f21501e), this.f21499c);
    }
}
