package se;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class u extends se.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31455a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f31457d;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f31458a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f31459c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f31460d;

        public u a() throws GeneralSecurityException {
            Integer num = this.f31458a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f31460d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f31459c != null) {
                return new u(num.intValue(), this.b.intValue(), this.f31459c.intValue(), this.f31460d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        public b b(int i10) throws GeneralSecurityException {
            if (i10 <= 0) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be positive", Integer.valueOf(i10)));
            }
            this.b = Integer.valueOf(i10);
            return this;
        }

        public b c(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f31458a = Integer.valueOf(i10);
            return this;
        }

        public b d(int i10) throws GeneralSecurityException {
            if (i10 < 12 || i10 > 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be between 12 and 16 bytes", Integer.valueOf(i10)));
            }
            this.f31459c = Integer.valueOf(i10);
            return this;
        }

        public b e(c cVar) {
            this.f31460d = cVar;
            return this;
        }

        public b() {
            this.f31458a = null;
            this.b = null;
            this.f31459c = null;
            this.f31460d = c.f31462d;
        }
    }

    public static final class c {
        public static final c b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f31461c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f31462d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f31463a;

        public c(String str) {
            this.f31463a = str;
        }

        public String toString() {
            return this.f31463a;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // re.x
    public boolean a() {
        return this.f31457d != c.f31462d;
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.f31455a;
    }

    public int e() {
        return this.f31456c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return uVar.d() == d() && uVar.c() == c() && uVar.e() == e() && uVar.f() == f();
    }

    public c f() {
        return this.f31457d;
    }

    public int hashCode() {
        return Objects.hash(u.class, Integer.valueOf(this.f31455a), Integer.valueOf(this.b), Integer.valueOf(this.f31456c), this.f31457d);
    }

    public String toString() {
        return "AesGcm Parameters (variant: " + this.f31457d + ", " + this.b + "-byte IV, " + this.f31456c + "-byte tag, and " + this.f31455a + "-byte key)";
    }

    public u(int i10, int i11, int i12, c cVar) {
        this.f31455a = i10;
        this.b = i11;
        this.f31456c = i12;
        this.f31457d = cVar;
    }
}
