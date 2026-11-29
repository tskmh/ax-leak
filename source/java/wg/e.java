package wg;

import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f35836a = Charset.defaultCharset();
    public static final Charset b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f35837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f35838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f35839e;

    static {
        Charset charsetForName;
        Charset charsetForName2;
        Charset charsetForName3 = null;
        try {
            charsetForName = Charset.forName("SJIS");
        } catch (UnsupportedCharsetException unused) {
            charsetForName = null;
        }
        b = charsetForName;
        try {
            charsetForName2 = Charset.forName("GB2312");
        } catch (UnsupportedCharsetException unused2) {
            charsetForName2 = null;
        }
        f35837c = charsetForName2;
        try {
            charsetForName3 = Charset.forName("EUC_JP");
        } catch (UnsupportedCharsetException unused3) {
        }
        f35838d = charsetForName3;
        Charset charset = b;
        f35839e = (charset != null && charset.equals(f35836a)) || (charsetForName3 != null && charsetForName3.equals(f35836a));
    }
}
