package ff;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class i implements re.z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final we.b.EnumC0738b f16057e = we.b.EnumC0738b.f35779a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f16058a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f16059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f16060d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f16061a;
        public final byte[] b;

        public a(byte[] bArr, byte[] bArr2) {
            this.f16061a = bArr;
            this.b = bArr2;
        }

        public static a c() {
            return d(u.a(32));
        }

        public static a d(byte[] bArr) {
            if (bArr.length == 32) {
                return new a(ye.e.v(ye.e.j(bArr)), bArr);
            }
            throw new IllegalArgumentException(String.format("Given secret seed length is not %s", 32));
        }

        public byte[] a() {
            byte[] bArr = this.b;
            return Arrays.copyOf(bArr, bArr.length);
        }

        public byte[] b() {
            byte[] bArr = this.f16061a;
            return Arrays.copyOf(bArr, bArr.length);
        }
    }

    public i(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!f16057e.a()) {
            throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
        }
        if (bArr.length != 32) {
            throw new IllegalArgumentException(String.format("Given private key's length is not %s", 32));
        }
        byte[] bArrJ = ye.e.j(bArr);
        this.f16058a = bArrJ;
        this.b = ye.e.v(bArrJ);
        this.f16059c = bArr2;
        this.f16060d = bArr3;
    }

    public static re.z b(df.j jVar) {
        return new i(jVar.f().d(re.j.a()), jVar.b().d(), jVar.e().c().equals(df.i.a.f12326d) ? new byte[]{0} : new byte[0]);
    }

    @Override // re.z
    public byte[] a(byte[] bArr) {
        byte[] bArr2 = this.f16060d;
        byte[] bArrC = bArr2.length == 0 ? c(bArr) : c(e.a(bArr, bArr2));
        byte[] bArr3 = this.f16059c;
        return bArr3.length == 0 ? bArrC : e.a(bArr3, bArrC);
    }

    public final byte[] c(byte[] bArr) {
        return ye.e.x(bArr, this.b, this.f16058a);
    }
}
