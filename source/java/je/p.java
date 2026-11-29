package je;

import java.util.Iterator;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final je.d f20759a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f20760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20761d;

    public class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ je.d f20762a;

        /* JADX INFO: renamed from: je.p$a$a, reason: collision with other inner class name */
        public class C0386a extends d {
            public C0386a(p pVar, CharSequence charSequence) {
                super(pVar, charSequence);
            }

            @Override // je.p.d
            public int g(int i10) {
                return i10 + 1;
            }

            @Override // je.p.d
            public int h(int i10) {
                return a.this.f20762a.b(this.f20767c, i10);
            }
        }

        public a(je.d dVar) {
            this.f20762a = dVar;
        }

        @Override // je.p.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d a(p pVar, CharSequence charSequence) {
            return new C0386a(pVar, charSequence);
        }
    }

    public class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f20764a;

        public class a extends d {
            public a(p pVar, CharSequence charSequence) {
                super(pVar, charSequence);
            }

            @Override // je.p.d
            public int g(int i10) {
                return i10;
            }

            @Override // je.p.d
            public int h(int i10) {
                int i11 = i10 + b.this.f20764a;
                if (i11 < this.f20767c.length()) {
                    return i11;
                }
                return -1;
            }
        }

        public b(int i10) {
            this.f20764a = i10;
        }

        @Override // je.p.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d a(p pVar, CharSequence charSequence) {
            return new a(pVar, charSequence);
        }
    }

    public class c implements Iterable<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CharSequence f20766a;

        public c(CharSequence charSequence) {
            this.f20766a = charSequence;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return p.this.i(this.f20766a);
        }

        public String toString() {
            g gVarD = g.d(", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            StringBuilder sbB = gVarD.b(sb2, this);
            sbB.append(']');
            return sbB.toString();
        }
    }

    public static abstract class d extends je.b<String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CharSequence f20767c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final je.d f20768d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f20769e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f20770f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f20771g;

        public d(p pVar, CharSequence charSequence) {
            this.f20768d = pVar.f20759a;
            this.f20769e = pVar.b;
            this.f20771g = pVar.f20761d;
            this.f20767c = charSequence;
        }

        @Override // je.b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public String b() {
            int i10 = this.f20770f;
            while (true) {
                int i11 = this.f20770f;
                if (i11 == -1) {
                    return d();
                }
                int iH = h(i11);
                if (iH == -1) {
                    iH = this.f20767c.length();
                    this.f20770f = -1;
                } else {
                    this.f20770f = g(iH);
                }
                int i12 = this.f20770f;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.f20770f = i13;
                    if (i13 > this.f20767c.length()) {
                        this.f20770f = -1;
                    }
                } else {
                    while (i10 < iH && this.f20768d.d(this.f20767c.charAt(i10))) {
                        i10++;
                    }
                    while (iH > i10 && this.f20768d.d(this.f20767c.charAt(iH - 1))) {
                        iH--;
                    }
                    if (!this.f20769e || i10 != iH) {
                        int i14 = this.f20771g;
                        if (i14 == 1) {
                            iH = this.f20767c.length();
                            this.f20770f = -1;
                            while (iH > i10 && this.f20768d.d(this.f20767c.charAt(iH - 1))) {
                                iH--;
                            }
                        } else {
                            this.f20771g = i14 - 1;
                        }
                        return this.f20767c.subSequence(i10, iH).toString();
                    }
                    i10 = this.f20770f;
                }
            }
        }

        public abstract int g(int i10);

        public abstract int h(int i10);
    }

    public interface e {
        Iterator<String> a(p pVar, CharSequence charSequence);
    }

    public p(e eVar) {
        this(eVar, false, je.d.e(), Integer.MAX_VALUE);
    }

    public static p e(int i10) {
        n.e(i10 > 0, "The length may not be less than 1");
        return new p(new b(i10));
    }

    public static p f(char c10) {
        return g(je.d.c(c10));
    }

    public static p g(je.d dVar) {
        n.l(dVar);
        return new p(new a(dVar));
    }

    public Iterable<String> h(CharSequence charSequence) {
        n.l(charSequence);
        return new c(charSequence);
    }

    public final Iterator<String> i(CharSequence charSequence) {
        return this.f20760c.a(this, charSequence);
    }

    public p(e eVar, boolean z10, je.d dVar, int i10) {
        this.f20760c = eVar;
        this.b = z10;
        this.f20759a = dVar;
        this.f20761d = i10;
    }
}
