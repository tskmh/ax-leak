package k9;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21303a = null;
    public Boolean b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f21304c = null;

    public /* synthetic */ l0(byte[] bArr) {
    }

    public final l0 a(String str) {
        this.f21303a = str;
        return this;
    }

    public final l0 b(boolean z10) {
        this.b = Boolean.valueOf(z10);
        return this;
    }

    public final l0 c(boolean z10) {
        this.f21304c = Boolean.valueOf(z10);
        return this;
    }

    public final m0 d() {
        Boolean bool = this.b;
        if (bool == null) {
            throw new IllegalStateException("allowTestKeys must be set");
        }
        if (this.f21304c != null) {
            return new m0(this.f21303a, bool.booleanValue(), false, false, this.f21304c.booleanValue(), false, null);
        }
        throw new IllegalStateException("isGoogleOrPlatformOnly must be set");
    }
}
