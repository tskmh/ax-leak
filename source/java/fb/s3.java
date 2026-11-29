package fb;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f15892a = Charset.forName("US-ASCII");
    public static final Charset b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f15893c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f15894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f15895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r3 f15896f;

    static {
        byte[] bArr = new byte[0];
        f15894d = bArr;
        f15895e = ByteBuffer.wrap(bArr);
        int i10 = r3.f15872a;
        o3 o3Var = new o3(bArr, 0, 0, false, null);
        o3Var.a(0);
        f15896f = o3Var;
    }
}
