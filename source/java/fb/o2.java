package fb;

import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class o2 extends e2 {
    public final MessageDigest b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15816d;

    public /* synthetic */ o2(MessageDigest messageDigest, int i10, n2 n2Var) {
        this.b = messageDigest;
        this.f15815c = i10;
    }

    @Override // fb.e2
    public final void b(byte[] bArr, int i10, int i11) {
        c();
        this.b.update(bArr, 0, i11);
    }

    public final void c() {
        n0.f(!this.f15816d, "Cannot re-use a Hasher after calling hash() on it");
    }

    @Override // fb.k2
    public final i2 zzc() {
        c();
        this.f15816d = true;
        int i10 = this.f15815c;
        if (i10 == this.b.getDigestLength()) {
            byte[] bArrDigest = this.b.digest();
            char[] cArr = i2.f15782a;
            return new h2(bArrDigest);
        }
        byte[] bArrCopyOf = Arrays.copyOf(this.b.digest(), i10);
        char[] cArr2 = i2.f15782a;
        return new h2(bArrCopyOf);
    }
}
