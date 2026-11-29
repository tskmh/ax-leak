package z1;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class h extends z1.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f38926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i[] f38927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i[] f38928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f38929j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f38930k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f38931l;

    public class a implements Comparator<i> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f38937c - iVar2.f38937c;
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i f38933a;
        public h b;

        public b(h hVar) {
            this.b = hVar;
        }

        public boolean a(i iVar, float f10) {
            boolean z10 = true;
            if (!this.f38933a.f38936a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = iVar.f38943i[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f38933a.f38943i[i10] = f12;
                    } else {
                        this.f38933a.f38943i[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f38933a.f38943i;
                float f13 = fArr[i11] + (iVar.f38943i[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f38933a.f38943i[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                h.this.G(this.f38933a);
            }
            return false;
        }

        public void b(i iVar) {
            this.f38933a = iVar;
        }

        public final boolean c() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f38933a.f38943i[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(i iVar) {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = iVar.f38943i[i10];
                float f11 = this.f38933a.f38943i[i10];
                if (f11 != f10) {
                    if (f11 < f10) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f38933a.f38943i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f38933a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f38933a.f38943i[i10] + " ";
                }
            }
            return str + "] " + this.f38933a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f38926g = 128;
        this.f38927h = new i[128];
        this.f38928i = new i[128];
        this.f38929j = 0;
        this.f38930k = new b(this);
        this.f38931l = cVar;
    }

    @Override // z1.b
    public void B(d dVar, z1.b bVar, boolean z10) {
        i iVar = bVar.f38893a;
        if (iVar == null) {
            return;
        }
        z1.b.a aVar = bVar.f38896e;
        int iH = aVar.h();
        for (int i10 = 0; i10 < iH; i10++) {
            i iVarB = aVar.b(i10);
            float fI = aVar.i(i10);
            this.f38930k.b(iVarB);
            if (this.f38930k.a(iVar, fI)) {
                F(iVarB);
            }
            this.b += bVar.b * fI;
        }
        G(iVar);
    }

    public final void F(i iVar) {
        int i10;
        int i11 = this.f38929j + 1;
        i[] iVarArr = this.f38927h;
        if (i11 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f38927h = iVarArr2;
            this.f38928i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f38927h;
        int i12 = this.f38929j;
        iVarArr3[i12] = iVar;
        int i13 = i12 + 1;
        this.f38929j = i13;
        if (i13 > 1 && iVarArr3[i12].f38937c > iVar.f38937c) {
            int i14 = 0;
            while (true) {
                i10 = this.f38929j;
                if (i14 >= i10) {
                    break;
                }
                this.f38928i[i14] = this.f38927h[i14];
                i14++;
            }
            Arrays.sort(this.f38928i, 0, i10, new a());
            for (int i15 = 0; i15 < this.f38929j; i15++) {
                this.f38927h[i15] = this.f38928i[i15];
            }
        }
        iVar.f38936a = true;
        iVar.a(this);
    }

    public final void G(i iVar) {
        int i10 = 0;
        while (i10 < this.f38929j) {
            if (this.f38927h[i10] == iVar) {
                while (true) {
                    int i11 = this.f38929j;
                    if (i10 >= i11 - 1) {
                        this.f38929j = i11 - 1;
                        iVar.f38936a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f38927h;
                        int i12 = i10 + 1;
                        iVarArr[i10] = iVarArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // z1.b, z1.d.a
    public i a(d dVar, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f38929j; i11++) {
            i iVar = this.f38927h[i11];
            if (!zArr[iVar.f38937c]) {
                this.f38930k.b(iVar);
                if (i10 == -1) {
                    if (this.f38930k.c()) {
                        i10 = i11;
                    }
                } else if (this.f38930k.d(this.f38927h[i10])) {
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f38927h[i10];
    }

    @Override // z1.b, z1.d.a
    public void b(i iVar) {
        this.f38930k.b(iVar);
        this.f38930k.e();
        iVar.f38943i[iVar.f38939e] = 1.0f;
        F(iVar);
    }

    @Override // z1.b, z1.d.a
    public void clear() {
        this.f38929j = 0;
        this.b = 0.0f;
    }

    @Override // z1.b, z1.d.a
    public boolean isEmpty() {
        return this.f38929j == 0;
    }

    @Override // z1.b
    public String toString() {
        String str = BuildConfig.FLAVOR + " goal -> (" + this.b + ") : ";
        for (int i10 = 0; i10 < this.f38929j; i10++) {
            this.f38930k.b(this.f38927h[i10]);
            str = str + this.f38930k + " ";
        }
        return str;
    }
}
