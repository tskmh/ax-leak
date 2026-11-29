package ff;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPrivateKey;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class g implements re.z {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final we.b.EnumC0738b f16037g = we.b.EnumC0738b.b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f16038h = new byte[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f16039i = {0};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f16040j = {1, 2, 3};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ECPrivateKey f16041a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k.c f16042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f16043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f16044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Provider f16045f;

    public g(ECPrivateKey eCPrivateKey, o oVar, k.c cVar, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!f16037g.a()) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        }
        this.f16041a = eCPrivateKey;
        this.b = z.f(oVar);
        this.f16042c = cVar;
        this.f16043d = bArr;
        this.f16044e = bArr2;
        this.f16045f = ye.c.a();
    }

    public static re.z b(df.b bVar) throws GeneralSecurityException {
        g gVar = new g(k.h((k.b) h.f16051l.c(bVar.e().c()), bVar.f().b(re.j.a()).toByteArray()), (o) h.f16049j.c(bVar.e().d()), (k.c) h.f16050k.c(bVar.e().e()), bVar.b().d(), bVar.e().f().equals(df.a.f.f12294d) ? f16039i : f16038h);
        re.a0 a0VarB = h.b(bVar.c());
        try {
            byte[] bArr = f16040j;
            a0VarB.a(gVar.a(bArr), bArr);
            return gVar;
        } catch (GeneralSecurityException e10) {
            throw new GeneralSecurityException("ECDSA signing with private key followed by verifying with public key failed. The key may be corrupted.", e10);
        }
    }

    @Override // re.z
    public byte[] a(byte[] bArr) throws GeneralSecurityException {
        Signature signatureC = c(this.b);
        signatureC.initSign(this.f16041a);
        signatureC.update(bArr);
        byte[] bArr2 = this.f16044e;
        if (bArr2.length > 0) {
            signatureC.update(bArr2);
        }
        byte[] bArrSign = signatureC.sign();
        if (this.f16042c == k.c.IEEE_P1363) {
            bArrSign = k.b(bArrSign, k.e(this.f16041a.getParams().getCurve()) * 2);
        }
        byte[] bArr3 = this.f16043d;
        return bArr3.length == 0 ? bArrSign : e.a(bArr3, bArrSign);
    }

    public final Signature c(String str) {
        Provider provider = this.f16045f;
        return provider != null ? Signature.getInstance(str, provider) : m.f16078d.a(str);
    }
}
