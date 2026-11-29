package z1;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static float f38882l = 0.001f;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f38884c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38883a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38885d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f38886e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f38887f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f38888g = new int[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float[] f38889h = new float[8];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f38890i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f38891j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f38892k = false;

    public a(b bVar, c cVar) {
        this.b = bVar;
        this.f38884c = cVar;
    }

    @Override // z1.b.a
    public final float a(i iVar) {
        int i10 = this.f38890i;
        for (int i11 = 0; i10 != -1 && i11 < this.f38883a; i11++) {
            if (this.f38887f[i10] == iVar.f38937c) {
                return this.f38889h[i10];
            }
            i10 = this.f38888g[i10];
        }
        return 0.0f;
    }

    @Override // z1.b.a
    public i b(int i10) {
        int i11 = this.f38890i;
        for (int i12 = 0; i11 != -1 && i12 < this.f38883a; i12++) {
            if (i12 == i10) {
                return this.f38884c.f38900d[this.f38887f[i11]];
            }
            i11 = this.f38888g[i11];
        }
        return null;
    }

    @Override // z1.b.a
    public final void c(i iVar, float f10) {
        if (f10 == 0.0f) {
            j(iVar, true);
            return;
        }
        int i10 = this.f38890i;
        if (i10 == -1) {
            this.f38890i = 0;
            this.f38889h[0] = f10;
            this.f38887f[0] = iVar.f38937c;
            this.f38888g[0] = -1;
            iVar.f38947m++;
            iVar.a(this.b);
            this.f38883a++;
            if (this.f38892k) {
                return;
            }
            int i11 = this.f38891j + 1;
            this.f38891j = i11;
            int[] iArr = this.f38887f;
            if (i11 >= iArr.length) {
                this.f38892k = true;
                this.f38891j = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f38883a; i13++) {
            int i14 = this.f38887f[i10];
            int i15 = iVar.f38937c;
            if (i14 == i15) {
                this.f38889h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f38888g[i10];
        }
        int length = this.f38891j;
        int i16 = length + 1;
        if (this.f38892k) {
            int[] iArr2 = this.f38887f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f38887f;
        if (length >= iArr3.length && this.f38883a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f38887f;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f38887f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f38885d * 2;
            this.f38885d = i18;
            this.f38892k = false;
            this.f38891j = length - 1;
            this.f38889h = Arrays.copyOf(this.f38889h, i18);
            this.f38887f = Arrays.copyOf(this.f38887f, this.f38885d);
            this.f38888g = Arrays.copyOf(this.f38888g, this.f38885d);
        }
        this.f38887f[length] = iVar.f38937c;
        this.f38889h[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f38888g;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f38888g[length] = this.f38890i;
            this.f38890i = length;
        }
        iVar.f38947m++;
        iVar.a(this.b);
        int i19 = this.f38883a + 1;
        this.f38883a = i19;
        if (!this.f38892k) {
            this.f38891j++;
        }
        int[] iArr7 = this.f38887f;
        if (i19 >= iArr7.length) {
            this.f38892k = true;
        }
        if (this.f38891j >= iArr7.length) {
            this.f38892k = true;
            this.f38891j = iArr7.length - 1;
        }
    }

    @Override // z1.b.a
    public final void clear() {
        int i10 = this.f38890i;
        for (int i11 = 0; i10 != -1 && i11 < this.f38883a; i11++) {
            i iVar = this.f38884c.f38900d[this.f38887f[i10]];
            if (iVar != null) {
                iVar.d(this.b);
            }
            i10 = this.f38888g[i10];
        }
        this.f38890i = -1;
        this.f38891j = -1;
        this.f38892k = false;
        this.f38883a = 0;
    }

    @Override // z1.b.a
    public void d() {
        int i10 = this.f38890i;
        for (int i11 = 0; i10 != -1 && i11 < this.f38883a; i11++) {
            float[] fArr = this.f38889h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f38888g[i10];
        }
    }

    @Override // z1.b.a
    public float e(b bVar, boolean z10) {
        float fA = a(bVar.f38893a);
        j(bVar.f38893a, z10);
        b.a aVar = bVar.f38896e;
        int iH = aVar.h();
        for (int i10 = 0; i10 < iH; i10++) {
            i iVarB = aVar.b(i10);
            f(iVarB, aVar.a(iVarB) * fA, z10);
        }
        return fA;
    }

    @Override // z1.b.a
    public void f(i iVar, float f10, boolean z10) {
        float f11 = f38882l;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f38890i;
            if (i10 == -1) {
                this.f38890i = 0;
                this.f38889h[0] = f10;
                this.f38887f[0] = iVar.f38937c;
                this.f38888g[0] = -1;
                iVar.f38947m++;
                iVar.a(this.b);
                this.f38883a++;
                if (this.f38892k) {
                    return;
                }
                int i11 = this.f38891j + 1;
                this.f38891j = i11;
                int[] iArr = this.f38887f;
                if (i11 >= iArr.length) {
                    this.f38892k = true;
                    this.f38891j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f38883a; i13++) {
                int i14 = this.f38887f[i10];
                int i15 = iVar.f38937c;
                if (i14 == i15) {
                    float[] fArr = this.f38889h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f38882l;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f38890i) {
                            this.f38890i = this.f38888g[i10];
                        } else {
                            int[] iArr2 = this.f38888g;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            iVar.d(this.b);
                        }
                        if (this.f38892k) {
                            this.f38891j = i10;
                        }
                        iVar.f38947m--;
                        this.f38883a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f38888g[i10];
            }
            int length = this.f38891j;
            int i16 = length + 1;
            if (this.f38892k) {
                int[] iArr3 = this.f38887f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f38887f;
            if (length >= iArr4.length && this.f38883a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f38887f;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f38887f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f38885d * 2;
                this.f38885d = i18;
                this.f38892k = false;
                this.f38891j = length - 1;
                this.f38889h = Arrays.copyOf(this.f38889h, i18);
                this.f38887f = Arrays.copyOf(this.f38887f, this.f38885d);
                this.f38888g = Arrays.copyOf(this.f38888g, this.f38885d);
            }
            this.f38887f[length] = iVar.f38937c;
            this.f38889h[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f38888g;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f38888g[length] = this.f38890i;
                this.f38890i = length;
            }
            iVar.f38947m++;
            iVar.a(this.b);
            this.f38883a++;
            if (!this.f38892k) {
                this.f38891j++;
            }
            int i19 = this.f38891j;
            int[] iArr8 = this.f38887f;
            if (i19 >= iArr8.length) {
                this.f38892k = true;
                this.f38891j = iArr8.length - 1;
            }
        }
    }

    @Override // z1.b.a
    public boolean g(i iVar) {
        int i10 = this.f38890i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f38883a; i11++) {
            if (this.f38887f[i10] == iVar.f38937c) {
                return true;
            }
            i10 = this.f38888g[i10];
        }
        return false;
    }

    @Override // z1.b.a
    public int h() {
        return this.f38883a;
    }

    @Override // z1.b.a
    public float i(int i10) {
        int i11 = this.f38890i;
        for (int i12 = 0; i11 != -1 && i12 < this.f38883a; i12++) {
            if (i12 == i10) {
                return this.f38889h[i11];
            }
            i11 = this.f38888g[i11];
        }
        return 0.0f;
    }

    @Override // z1.b.a
    public final float j(i iVar, boolean z10) {
        if (this.f38886e == iVar) {
            this.f38886e = null;
        }
        int i10 = this.f38890i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f38883a) {
            if (this.f38887f[i10] == iVar.f38937c) {
                if (i10 == this.f38890i) {
                    this.f38890i = this.f38888g[i10];
                } else {
                    int[] iArr = this.f38888g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    iVar.d(this.b);
                }
                iVar.f38947m--;
                this.f38883a--;
                this.f38887f[i10] = -1;
                if (this.f38892k) {
                    this.f38891j = i10;
                }
                return this.f38889h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f38888g[i10];
        }
        return 0.0f;
    }

    @Override // z1.b.a
    public void k(float f10) {
        int i10 = this.f38890i;
        for (int i11 = 0; i10 != -1 && i11 < this.f38883a; i11++) {
            float[] fArr = this.f38889h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f38888g[i10];
        }
    }

    public String toString() {
        int i10 = this.f38890i;
        String str = BuildConfig.FLAVOR;
        for (int i11 = 0; i10 != -1 && i11 < this.f38883a; i11++) {
            str = ((str + " -> ") + this.f38889h[i10] + " : ") + this.f38884c.f38900d[this.f38887f[i10]];
            i10 = this.f38888g[i10];
        }
        return str;
    }
}
