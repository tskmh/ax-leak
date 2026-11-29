package z1;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class i implements Comparable<i> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f38935r = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f38936a;
    public String b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f38940f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f38944j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38937c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38938d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38939e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f38941g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float[] f38942h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f38943i = new float[9];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b[] f38945k = new b[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f38946l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f38947m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f38948n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f38949o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f38950p = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public HashSet<b> f38951q = null;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f38944j = aVar;
    }

    public static void c() {
        f38935r++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f38946l;
            if (i10 >= i11) {
                b[] bVarArr = this.f38945k;
                if (i11 >= bVarArr.length) {
                    this.f38945k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f38945k;
                int i12 = this.f38946l;
                bVarArr2[i12] = bVar;
                this.f38946l = i12 + 1;
                return;
            }
            if (this.f38945k[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        return this.f38937c - iVar.f38937c;
    }

    public final void d(b bVar) {
        int i10 = this.f38946l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f38945k[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f38945k;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f38946l--;
                return;
            }
            i11++;
        }
    }

    public void e() {
        this.b = null;
        this.f38944j = a.UNKNOWN;
        this.f38939e = 0;
        this.f38937c = -1;
        this.f38938d = -1;
        this.f38940f = 0.0f;
        this.f38941g = false;
        this.f38948n = false;
        this.f38949o = -1;
        this.f38950p = 0.0f;
        int i10 = this.f38946l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f38945k[i11] = null;
        }
        this.f38946l = 0;
        this.f38947m = 0;
        this.f38936a = false;
        Arrays.fill(this.f38943i, 0.0f);
    }

    public void h(d dVar, float f10) {
        this.f38940f = f10;
        this.f38941g = true;
        this.f38948n = false;
        this.f38949o = -1;
        this.f38950p = 0.0f;
        int i10 = this.f38946l;
        this.f38938d = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f38945k[i11].A(dVar, this, false);
        }
        this.f38946l = 0;
    }

    public void k(a aVar, String str) {
        this.f38944j = aVar;
    }

    public final void m(d dVar, b bVar) {
        int i10 = this.f38946l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f38945k[i11].B(dVar, bVar, false);
        }
        this.f38946l = 0;
    }

    public String toString() {
        if (this.b != null) {
            return BuildConfig.FLAVOR + this.b;
        }
        return BuildConfig.FLAVOR + this.f38937c;
    }
}
