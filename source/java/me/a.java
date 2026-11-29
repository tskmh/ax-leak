package me;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import je.n;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23248a = new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
    public static final a b = new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f23249c = new e("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f23250d = new e("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f23251e = new b("base16()", "0123456789ABCDEF");

    /* JADX INFO: renamed from: me.a$a, reason: collision with other inner class name */
    public static final class C0455a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23252a;
        public final char[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23253c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f23254d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f23255e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f23256f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final byte[] f23257g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean[] f23258h;

        public C0455a(String str, char[] cArr) {
            this.f23252a = (String) n.l(str);
            this.b = (char[]) n.l(cArr);
            try {
                int iD = ne.a.d(cArr.length, RoundingMode.UNNECESSARY);
                this.f23254d = iD;
                int iMin = Math.min(8, Integer.lowestOneBit(iD));
                try {
                    this.f23255e = 8 / iMin;
                    this.f23256f = iD / iMin;
                    this.f23253c = cArr.length - 1;
                    byte[] bArr = new byte[128];
                    Arrays.fill(bArr, (byte) -1);
                    for (int i10 = 0; i10 < cArr.length; i10++) {
                        char c10 = cArr[i10];
                        n.f(c10 < 128, "Non-ASCII character: %s", c10);
                        n.f(bArr[c10] == -1, "Duplicate character: %s", c10);
                        bArr[c10] = (byte) i10;
                    }
                    this.f23257g = bArr;
                    boolean[] zArr = new boolean[this.f23255e];
                    for (int i11 = 0; i11 < this.f23256f; i11++) {
                        zArr[ne.a.a(i11 * 8, this.f23254d, RoundingMode.CEILING)] = true;
                    }
                    this.f23258h = zArr;
                } catch (ArithmeticException e10) {
                    String str2 = new String(cArr);
                    throw new IllegalArgumentException(str2.length() != 0 ? "Illegal alphabet ".concat(str2) : new String("Illegal alphabet "), e10);
                }
            } catch (ArithmeticException e11) {
                int length = cArr.length;
                StringBuilder sb2 = new StringBuilder(35);
                sb2.append("Illegal alphabet length ");
                sb2.append(length);
                throw new IllegalArgumentException(sb2.toString(), e11);
            }
        }

        public int b(char c10) throws d {
            if (c10 > 127) {
                String strValueOf = String.valueOf(Integer.toHexString(c10));
                throw new d(strValueOf.length() != 0 ? "Unrecognized character: 0x".concat(strValueOf) : new String("Unrecognized character: 0x"));
            }
            byte b = this.f23257g[c10];
            if (b != -1) {
                return b;
            }
            if (c10 <= ' ' || c10 == 127) {
                String strValueOf2 = String.valueOf(Integer.toHexString(c10));
                throw new d(strValueOf2.length() != 0 ? "Unrecognized character: 0x".concat(strValueOf2) : new String("Unrecognized character: 0x"));
            }
            StringBuilder sb2 = new StringBuilder(25);
            sb2.append("Unrecognized character: ");
            sb2.append(c10);
            throw new d(sb2.toString());
        }

        public char c(int i10) {
            return this.b[i10];
        }

        public final boolean d() {
            for (char c10 : this.b) {
                if (je.c.a(c10)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean e() {
            for (char c10 : this.b) {
                if (je.c.b(c10)) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C0455a) {
                return Arrays.equals(this.b, ((C0455a) obj).b);
            }
            return false;
        }

        public boolean f(int i10) {
            return this.f23258h[i10 % this.f23255e];
        }

        public C0455a g() {
            if (!e()) {
                return this;
            }
            n.s(!d(), "Cannot call lowerCase() on a mixed-case alphabet");
            char[] cArr = new char[this.b.length];
            int i10 = 0;
            while (true) {
                char[] cArr2 = this.b;
                if (i10 >= cArr2.length) {
                    return new C0455a(String.valueOf(this.f23252a).concat(".lowerCase()"), cArr);
                }
                cArr[i10] = je.c.c(cArr2[i10]);
                i10++;
            }
        }

        public boolean h(char c10) {
            byte[] bArr = this.f23257g;
            return c10 < bArr.length && bArr[c10] != -1;
        }

        public int hashCode() {
            return Arrays.hashCode(this.b);
        }

        public String toString() {
            return this.f23252a;
        }
    }

    public static final class b extends e {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final char[] f23259i;

        public b(String str, String str2) {
            this(new C0455a(str, str2.toCharArray()));
        }

        @Override // me.a.e, me.a
        public int f(byte[] bArr, CharSequence charSequence) throws d {
            n.l(bArr);
            if (charSequence.length() % 2 == 1) {
                int length = charSequence.length();
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Invalid input length ");
                sb2.append(length);
                throw new d(sb2.toString());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequence.length()) {
                bArr[i11] = (byte) ((this.f23260f.b(charSequence.charAt(i10)) << 4) | this.f23260f.b(charSequence.charAt(i10 + 1)));
                i10 += 2;
                i11++;
            }
            return i11;
        }

        @Override // me.a.e, me.a
        public void i(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            n.l(appendable);
            n.q(i10, i10 + i11, bArr.length);
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = bArr[i10 + i12] & 255;
                appendable.append(this.f23259i[i13]);
                appendable.append(this.f23259i[i13 | 256]);
            }
        }

        @Override // me.a.e
        public a q(C0455a c0455a, Character ch2) {
            return new b(c0455a);
        }

        public b(C0455a c0455a) {
            super(c0455a, null);
            this.f23259i = new char[512];
            n.d(c0455a.b.length == 16);
            for (int i10 = 0; i10 < 256; i10++) {
                this.f23259i[i10] = c0455a.c(i10 >>> 4);
                this.f23259i[i10 | 256] = c0455a.c(i10 & 15);
            }
        }
    }

    public static final class c extends e {
        public c(String str, String str2, Character ch2) {
            this(new C0455a(str, str2.toCharArray()), ch2);
        }

        @Override // me.a.e, me.a
        public int f(byte[] bArr, CharSequence charSequence) throws d {
            n.l(bArr);
            CharSequence charSequenceO = o(charSequence);
            if (!this.f23260f.f(charSequenceO.length())) {
                int length = charSequenceO.length();
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Invalid input length ");
                sb2.append(length);
                throw new d(sb2.toString());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequenceO.length()) {
                int i12 = i10 + 2;
                int iB = (this.f23260f.b(charSequenceO.charAt(i10)) << 18) | (this.f23260f.b(charSequenceO.charAt(i10 + 1)) << 12);
                int i13 = i11 + 1;
                bArr[i11] = (byte) (iB >>> 16);
                if (i12 < charSequenceO.length()) {
                    int i14 = i10 + 3;
                    int iB2 = iB | (this.f23260f.b(charSequenceO.charAt(i12)) << 6);
                    int i15 = i11 + 2;
                    bArr[i13] = (byte) ((iB2 >>> 8) & 255);
                    if (i14 < charSequenceO.length()) {
                        i10 += 4;
                        i11 += 3;
                        bArr[i15] = (byte) ((iB2 | this.f23260f.b(charSequenceO.charAt(i14))) & 255);
                    } else {
                        i11 = i15;
                        i10 = i14;
                    }
                } else {
                    i11 = i13;
                    i10 = i12;
                }
            }
            return i11;
        }

        @Override // me.a.e, me.a
        public void i(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            n.l(appendable);
            int i12 = i10 + i11;
            n.q(i10, i12, bArr.length);
            while (i11 >= 3) {
                int i13 = i10 + 2;
                int i14 = ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10] & 255) << 16);
                i10 += 3;
                int i15 = i14 | (bArr[i13] & 255);
                appendable.append(this.f23260f.c(i15 >>> 18));
                appendable.append(this.f23260f.c((i15 >>> 12) & 63));
                appendable.append(this.f23260f.c((i15 >>> 6) & 63));
                appendable.append(this.f23260f.c(i15 & 63));
                i11 -= 3;
            }
            if (i10 < i12) {
                p(appendable, bArr, i10, i12 - i10);
            }
        }

        @Override // me.a.e
        public a q(C0455a c0455a, Character ch2) {
            return new c(c0455a, ch2);
        }

        public c(C0455a c0455a, Character ch2) {
            super(c0455a, ch2);
            n.d(c0455a.b.length == 64);
        }
    }

    public static final class d extends IOException {
        public d(String str) {
            super(str);
        }
    }

    public static class e extends a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C0455a f23260f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Character f23261g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public transient a f23262h;

        public e(String str, String str2, Character ch2) {
            this(new C0455a(str, str2.toCharArray()), ch2);
        }

        public boolean equals(Object obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (this.f23260f.equals(eVar.f23260f) && je.j.a(this.f23261g, eVar.f23261g)) {
                    return true;
                }
            }
            return false;
        }

        @Override // me.a
        public int f(byte[] bArr, CharSequence charSequence) throws d {
            C0455a c0455a;
            n.l(bArr);
            CharSequence charSequenceO = o(charSequence);
            if (!this.f23260f.f(charSequenceO.length())) {
                int length = charSequenceO.length();
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Invalid input length ");
                sb2.append(length);
                throw new d(sb2.toString());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequenceO.length()) {
                long jB = 0;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    c0455a = this.f23260f;
                    if (i12 >= c0455a.f23255e) {
                        break;
                    }
                    jB <<= c0455a.f23254d;
                    if (i10 + i12 < charSequenceO.length()) {
                        jB |= (long) this.f23260f.b(charSequenceO.charAt(i13 + i10));
                        i13++;
                    }
                    i12++;
                }
                int i14 = c0455a.f23256f;
                int i15 = (i14 * 8) - (i13 * c0455a.f23254d);
                int i16 = (i14 - 1) * 8;
                while (i16 >= i15) {
                    bArr[i11] = (byte) ((jB >>> i16) & 255);
                    i16 -= 8;
                    i11++;
                }
                i10 += this.f23260f.f23255e;
            }
            return i11;
        }

        public int hashCode() {
            return this.f23260f.hashCode() ^ je.j.b(this.f23261g);
        }

        @Override // me.a
        public void i(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            n.l(appendable);
            n.q(i10, i10 + i11, bArr.length);
            int i12 = 0;
            while (i12 < i11) {
                p(appendable, bArr, i10 + i12, Math.min(this.f23260f.f23256f, i11 - i12));
                i12 += this.f23260f.f23256f;
            }
        }

        @Override // me.a
        public a k() {
            a aVarQ = this.f23262h;
            if (aVarQ == null) {
                C0455a c0455aG = this.f23260f.g();
                aVarQ = c0455aG == this.f23260f ? this : q(c0455aG, this.f23261g);
                this.f23262h = aVarQ;
            }
            return aVarQ;
        }

        @Override // me.a
        public int l(int i10) {
            return (int) (((((long) this.f23260f.f23254d) * ((long) i10)) + 7) / 8);
        }

        @Override // me.a
        public int m(int i10) {
            C0455a c0455a = this.f23260f;
            return c0455a.f23255e * ne.a.a(i10, c0455a.f23256f, RoundingMode.CEILING);
        }

        @Override // me.a
        public a n() {
            return this.f23261g == null ? this : q(this.f23260f, null);
        }

        @Override // me.a
        public CharSequence o(CharSequence charSequence) {
            n.l(charSequence);
            Character ch2 = this.f23261g;
            if (ch2 == null) {
                return charSequence;
            }
            char cCharValue = ch2.charValue();
            int length = charSequence.length() - 1;
            while (length >= 0 && charSequence.charAt(length) == cCharValue) {
                length--;
            }
            return charSequence.subSequence(0, length + 1);
        }

        public void p(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            n.l(appendable);
            n.q(i10, i10 + i11, bArr.length);
            int i12 = 0;
            n.d(i11 <= this.f23260f.f23256f);
            long j10 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                j10 = (j10 | ((long) (bArr[i10 + i13] & 255))) << 8;
            }
            int i14 = ((i11 + 1) * 8) - this.f23260f.f23254d;
            while (i12 < i11 * 8) {
                C0455a c0455a = this.f23260f;
                appendable.append(c0455a.c(((int) (j10 >>> (i14 - i12))) & c0455a.f23253c));
                i12 += this.f23260f.f23254d;
            }
            if (this.f23261g != null) {
                while (i12 < this.f23260f.f23256f * 8) {
                    appendable.append(this.f23261g.charValue());
                    i12 += this.f23260f.f23254d;
                }
            }
        }

        public a q(C0455a c0455a, Character ch2) {
            return new e(c0455a, ch2);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("BaseEncoding.");
            sb2.append(this.f23260f.toString());
            if (8 % this.f23260f.f23254d != 0) {
                if (this.f23261g == null) {
                    sb2.append(".omitPadding()");
                } else {
                    sb2.append(".withPadChar('");
                    sb2.append(this.f23261g);
                    sb2.append("')");
                }
            }
            return sb2.toString();
        }

        public e(C0455a c0455a, Character ch2) {
            this.f23260f = (C0455a) n.l(c0455a);
            n.h(ch2 == null || !c0455a.h(ch2.charValue()), "Padding character %s was already in alphabet", ch2);
            this.f23261g = ch2;
        }
    }

    public static a a() {
        return f23251e;
    }

    public static a b() {
        return f23248a;
    }

    public static a c() {
        return b;
    }

    public static byte[] j(byte[] bArr, int i10) {
        if (i10 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return bArr2;
    }

    public final byte[] d(CharSequence charSequence) {
        try {
            return e(charSequence);
        } catch (d e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final byte[] e(CharSequence charSequence) {
        CharSequence charSequenceO = o(charSequence);
        byte[] bArr = new byte[l(charSequenceO.length())];
        return j(bArr, f(bArr, charSequenceO));
    }

    public abstract int f(byte[] bArr, CharSequence charSequence);

    public String g(byte[] bArr) {
        return h(bArr, 0, bArr.length);
    }

    public final String h(byte[] bArr, int i10, int i11) {
        n.q(i10, i10 + i11, bArr.length);
        StringBuilder sb2 = new StringBuilder(m(i11));
        try {
            i(sb2, bArr, i10, i11);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public abstract void i(Appendable appendable, byte[] bArr, int i10, int i11);

    public abstract a k();

    public abstract int l(int i10);

    public abstract int m(int i10);

    public abstract a n();

    public abstract CharSequence o(CharSequence charSequence);
}
