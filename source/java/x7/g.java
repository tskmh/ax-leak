package x7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.Text;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f36334g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f36335a = null;
    public String b = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f36336c = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f36337d = 96.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x7.b.r f36338e = new x7.b.r();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<String, l0> f36339f = new HashMap();

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36340a;

        static {
            int[] iArr = new int[d1.values().length];
            f36340a = iArr;
            try {
                iArr[d1.px.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36340a[d1.em.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36340a[d1.ex.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36340a[d1.in.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36340a[d1.cm.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36340a[d1.mm.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36340a[d1.pt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36340a[d1.pc.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f36340a[d1.percent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static class a0 extends z {
        @Override // x7.g.z, x7.g.n0
        public String n() {
            return "polygon";
        }
    }

    public static abstract class a1 extends y0 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public List<p> f36341o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public List<p> f36342p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public List<p> f36343q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public List<p> f36344r;
    }

    public static class b0 extends l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public p f36348o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public p f36349p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public p f36350q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public p f36351r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public p f36352s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public p f36353t;

        @Override // x7.g.n0
        public String n() {
            return "rect";
        }
    }

    public interface b1 {
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p f36354a;
        public p b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p f36355c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p f36356d;

        public c(p pVar, p pVar2, p pVar3, p pVar4) {
            this.f36354a = pVar;
            this.b = pVar2;
            this.f36355c = pVar3;
            this.f36356d = pVar4;
        }
    }

    public static class c0 extends l0 implements j0 {
        @Override // x7.g.j0
        public List<n0> getChildren() {
            return Collections.EMPTY_LIST;
        }

        @Override // x7.g.j0
        public void i(n0 n0Var) {
        }

        @Override // x7.g.n0
        public String n() {
            return "solidColor";
        }
    }

    public static class c1 extends n0 implements x0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f36357c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b1 f36358d;

        public c1(String str) {
            this.f36357c = str;
        }

        @Override // x7.g.x0
        public b1 d() {
            return this.f36358d;
        }

        public String toString() {
            return "TextChild: '" + this.f36357c + "'";
        }
    }

    public static class d extends l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public p f36359o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public p f36360p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public p f36361q;

        @Override // x7.g.n0
        public String n() {
            return "circle";
        }
    }

    public static class d0 extends l0 implements j0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Float f36362h;

        @Override // x7.g.j0
        public List<n0> getChildren() {
            return Collections.EMPTY_LIST;
        }

        @Override // x7.g.j0
        public void i(n0 n0Var) {
        }

        @Override // x7.g.n0
        public String n() {
            return "stop";
        }
    }

    public enum d1 {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    public static class e extends m implements t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Boolean f36372p;

        @Override // x7.g.m, x7.g.n0
        public String n() {
            return "clipPath";
        }
    }

    public static class e0 implements Cloneable {
        public Boolean A;
        public Boolean B;
        public o0 C;
        public Float D;
        public String E;
        public a F;
        public String G;
        public o0 H;
        public Float I;
        public o0 J;
        public Float K;
        public i L;
        public e M;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f36373a = 0;
        public o0 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a f36374c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Float f36375d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public o0 f36376e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Float f36377f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public p f36378g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c f36379h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public d f36380i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Float f36381j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public p[] f36382k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public p f36383l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Float f36384m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public f f36385n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public List<String> f36386o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public p f36387p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public Integer f36388q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public b f36389r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public EnumC0752g f36390s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public h f36391t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public f f36392u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Boolean f36393v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public c f36394w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public String f36395x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public String f36396y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public String f36397z;

        public enum a {
            NonZero,
            EvenOdd
        }

        public enum b {
            Normal,
            Italic,
            Oblique
        }

        public enum c {
            Butt,
            Round,
            Square
        }

        public enum d {
            Miter,
            Round,
            Bevel
        }

        public enum e {
            auto,
            optimizeQuality,
            optimizeSpeed
        }

        public enum f {
            Start,
            Middle,
            End
        }

        /* JADX INFO: renamed from: x7.g$e0$g, reason: collision with other inner class name */
        public enum EnumC0752g {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        public enum h {
            LTR,
            RTL
        }

        public enum i {
            None,
            NonScalingStroke
        }

        public static e0 a() {
            e0 e0Var = new e0();
            e0Var.f36373a = -1L;
            f fVar = f.b;
            e0Var.b = fVar;
            a aVar = a.NonZero;
            e0Var.f36374c = aVar;
            Float fValueOf = Float.valueOf(1.0f);
            e0Var.f36375d = fValueOf;
            e0Var.f36376e = null;
            e0Var.f36377f = fValueOf;
            e0Var.f36378g = new p(1.0f);
            e0Var.f36379h = c.Butt;
            e0Var.f36380i = d.Miter;
            e0Var.f36381j = Float.valueOf(4.0f);
            e0Var.f36382k = null;
            e0Var.f36383l = new p(0.0f);
            e0Var.f36384m = fValueOf;
            e0Var.f36385n = fVar;
            e0Var.f36386o = null;
            e0Var.f36387p = new p(12.0f, d1.pt);
            e0Var.f36388q = 400;
            e0Var.f36389r = b.Normal;
            e0Var.f36390s = EnumC0752g.None;
            e0Var.f36391t = h.LTR;
            e0Var.f36392u = f.Start;
            Boolean bool = Boolean.TRUE;
            e0Var.f36393v = bool;
            e0Var.f36394w = null;
            e0Var.f36395x = null;
            e0Var.f36396y = null;
            e0Var.f36397z = null;
            e0Var.A = bool;
            e0Var.B = bool;
            e0Var.C = fVar;
            e0Var.D = fValueOf;
            e0Var.E = null;
            e0Var.F = aVar;
            e0Var.G = null;
            e0Var.H = null;
            e0Var.I = fValueOf;
            e0Var.J = null;
            e0Var.K = fValueOf;
            e0Var.L = i.None;
            e0Var.M = e.auto;
            return e0Var;
        }

        public void b(boolean z10) {
            Float fValueOf = Float.valueOf(1.0f);
            Boolean bool = Boolean.TRUE;
            this.A = bool;
            if (!z10) {
                bool = Boolean.FALSE;
            }
            this.f36393v = bool;
            this.f36394w = null;
            this.E = null;
            this.f36384m = fValueOf;
            this.C = f.b;
            this.D = fValueOf;
            this.G = null;
            this.H = null;
            this.I = fValueOf;
            this.J = null;
            this.K = fValueOf;
            this.L = i.None;
        }

        public Object clone() {
            e0 e0Var = (e0) super.clone();
            p[] pVarArr = this.f36382k;
            if (pVarArr != null) {
                e0Var.f36382k = (p[]) pVarArr.clone();
            }
            return e0Var;
        }
    }

    public static class e1 extends m {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public String f36424p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public p f36425q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public p f36426r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public p f36427s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public p f36428t;

        @Override // x7.g.m, x7.g.n0
        public String n() {
            return "use";
        }
    }

    public static class f extends o0 {
        public static final f b = new f(ViewCompat.MEASURED_STATE_MASK);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f36429c = new f(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36430a;

        public f(int i10) {
            this.f36430a = i10;
        }

        public String toString() {
            return String.format("#%08x", Integer.valueOf(this.f36430a));
        }
    }

    public static class f0 extends r0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public p f36431q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public p f36432r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public p f36433s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public p f36434t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public String f36435u;

        @Override // x7.g.n0
        public String n() {
            return "svg";
        }
    }

    public static class f1 extends r0 implements t {
        @Override // x7.g.n0
        public String n() {
            return "view";
        }
    }

    /* JADX INFO: renamed from: x7.g$g, reason: collision with other inner class name */
    public static class C0753g extends o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static C0753g f36436a = new C0753g();

        public static C0753g a() {
            return f36436a;
        }
    }

    public interface g0 {
        Set<String> a();

        String b();

        void c(Set<String> set);

        void e(Set<String> set);

        Set<String> f();

        void g(Set<String> set);

        void h(Set<String> set);

        void j(String str);

        Set<String> l();

        Set<String> m();
    }

    public static class h extends m implements t {
        @Override // x7.g.m, x7.g.n0
        public String n() {
            return "defs";
        }
    }

    public static abstract class h0 extends k0 implements j0, g0 {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List<n0> f36437i = new ArrayList();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Set<String> f36438j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f36439k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Set<String> f36440l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Set<String> f36441m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Set<String> f36442n = null;

        @Override // x7.g.g0
        public Set<String> a() {
            return null;
        }

        @Override // x7.g.g0
        public String b() {
            return this.f36439k;
        }

        @Override // x7.g.g0
        public void c(Set<String> set) {
            this.f36442n = set;
        }

        @Override // x7.g.g0
        public void e(Set<String> set) {
            this.f36438j = set;
        }

        @Override // x7.g.g0
        public Set<String> f() {
            return this.f36438j;
        }

        @Override // x7.g.g0
        public void g(Set<String> set) {
            this.f36440l = set;
        }

        @Override // x7.g.j0
        public List<n0> getChildren() {
            return this.f36437i;
        }

        @Override // x7.g.g0
        public void h(Set<String> set) {
            this.f36441m = set;
        }

        @Override // x7.g.j0
        public void i(n0 n0Var) {
            this.f36437i.add(n0Var);
        }

        @Override // x7.g.g0
        public void j(String str) {
            this.f36439k = str;
        }

        @Override // x7.g.g0
        public Set<String> l() {
            return this.f36441m;
        }

        @Override // x7.g.g0
        public Set<String> m() {
            return this.f36442n;
        }
    }

    public static class i extends l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public p f36443o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public p f36444p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public p f36445q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public p f36446r;

        @Override // x7.g.n0
        public String n() {
            return "ellipse";
        }
    }

    public static abstract class i0 extends k0 implements g0 {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Set<String> f36447i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f36448j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Set<String> f36449k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Set<String> f36450l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Set<String> f36451m = null;

        @Override // x7.g.g0
        public Set<String> a() {
            return this.f36449k;
        }

        @Override // x7.g.g0
        public String b() {
            return this.f36448j;
        }

        @Override // x7.g.g0
        public void c(Set<String> set) {
            this.f36451m = set;
        }

        @Override // x7.g.g0
        public void e(Set<String> set) {
            this.f36447i = set;
        }

        @Override // x7.g.g0
        public Set<String> f() {
            return this.f36447i;
        }

        @Override // x7.g.g0
        public void g(Set<String> set) {
            this.f36449k = set;
        }

        @Override // x7.g.g0
        public void h(Set<String> set) {
            this.f36450l = set;
        }

        @Override // x7.g.g0
        public void j(String str) {
            this.f36448j = str;
        }

        @Override // x7.g.g0
        public Set<String> l() {
            return this.f36450l;
        }

        @Override // x7.g.g0
        public Set<String> m() {
            return this.f36451m;
        }
    }

    public static abstract class j extends l0 implements j0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<n0> f36452h = new ArrayList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Boolean f36453i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Matrix f36454j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public k f36455k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f36456l;

        @Override // x7.g.j0
        public List<n0> getChildren() {
            return this.f36452h;
        }

        @Override // x7.g.j0
        public void i(n0 n0Var) throws x7.j {
            if (n0Var instanceof d0) {
                this.f36452h.add(n0Var);
                return;
            }
            throw new x7.j("Gradient elements cannot contain " + n0Var + " elements.");
        }
    }

    public interface j0 {
        List<n0> getChildren();

        void i(n0 n0Var);
    }

    public enum k {
        pad,
        reflect,
        repeat
    }

    public static abstract class k0 extends l0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b f36460h = null;
    }

    public static abstract class l extends i0 implements n {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Matrix f36461n;

        @Override // x7.g.n
        public void k(Matrix matrix) {
            this.f36461n = matrix;
        }
    }

    public static abstract class l0 extends n0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f36462c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Boolean f36463d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public e0 f36464e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public e0 f36465f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<String> f36466g = null;

        public String toString() {
            return n();
        }
    }

    public static class m extends h0 implements n {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Matrix f36467o;

        @Override // x7.g.n
        public void k(Matrix matrix) {
            this.f36467o = matrix;
        }

        @Override // x7.g.n0
        public String n() {
            return "group";
        }
    }

    public static class m0 extends j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public p f36468m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public p f36469n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public p f36470o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public p f36471p;

        @Override // x7.g.n0
        public String n() {
            return "linearGradient";
        }
    }

    public interface n {
        void k(Matrix matrix);
    }

    public static class n0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f36472a;
        public j0 b;

        public String n() {
            return BuildConfig.FLAVOR;
        }
    }

    public static class o extends p0 implements n {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public String f36473p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public p f36474q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public p f36475r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public p f36476s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public p f36477t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Matrix f36478u;

        @Override // x7.g.n
        public void k(Matrix matrix) {
            this.f36478u = matrix;
        }

        @Override // x7.g.n0
        public String n() {
            return "image";
        }
    }

    public static abstract class o0 implements Cloneable {
    }

    public static abstract class p0 extends h0 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public x7.e f36480o = null;
    }

    public static class q extends l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public p f36481o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public p f36482p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public p f36483q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public p f36484r;

        @Override // x7.g.n0
        public String n() {
            return "line";
        }
    }

    public static class q0 extends j {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public p f36485m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public p f36486n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public p f36487o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public p f36488p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public p f36489q;

        @Override // x7.g.n0
        public String n() {
            return "radialGradient";
        }
    }

    public static class r extends r0 implements t {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f36490q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public p f36491r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public p f36492s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public p f36493t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public p f36494u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Float f36495v;

        @Override // x7.g.n0
        public String n() {
            return "marker";
        }
    }

    public static abstract class r0 extends p0 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public b f36496p;
    }

    public static class s extends h0 implements t {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Boolean f36497o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Boolean f36498p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public p f36499q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public p f36500r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public p f36501s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public p f36502t;

        @Override // x7.g.n0
        public String n() {
            return "mask";
        }
    }

    public static class s0 extends m {
        @Override // x7.g.m, x7.g.n0
        public String n() {
            return "switch";
        }
    }

    public interface t {
    }

    public static class t0 extends r0 implements t {
        @Override // x7.g.n0
        public String n() {
            return "symbol";
        }
    }

    public static class u extends o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f36503a;
        public o0 b;

        public u(String str, o0 o0Var) {
            this.f36503a = str;
            this.b = o0Var;
        }

        public String toString() {
            return this.f36503a + " " + this.b;
        }
    }

    public static class u0 extends y0 implements x0 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f36504o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public b1 f36505p;

        @Override // x7.g.x0
        public b1 d() {
            return this.f36505p;
        }

        @Override // x7.g.n0
        public String n() {
            return "tref";
        }

        public void o(b1 b1Var) {
            this.f36505p = b1Var;
        }
    }

    public static class v extends l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public w f36506o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Float f36507p;

        @Override // x7.g.n0
        public String n() {
            return "path";
        }
    }

    public static class v0 extends a1 implements x0 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public b1 f36508s;

        @Override // x7.g.x0
        public b1 d() {
            return this.f36508s;
        }

        @Override // x7.g.n0
        public String n() {
            return "tspan";
        }

        public void o(b1 b1Var) {
            this.f36508s = b1Var;
        }
    }

    public static class w implements x {
        public int b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f36511d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f36509a = new byte[8];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float[] f36510c = new float[16];

        @Override // x7.g.x
        public void a(float f10, float f11, float f12, float f13) {
            f((byte) 3);
            g(4);
            float[] fArr = this.f36510c;
            int i10 = this.f36511d;
            int i11 = i10 + 1;
            this.f36511d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f36511d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f36511d = i13;
            fArr[i12] = f12;
            this.f36511d = i10 + 4;
            fArr[i13] = f13;
        }

        @Override // x7.g.x
        public void b(float f10, float f11) {
            f((byte) 0);
            g(2);
            float[] fArr = this.f36510c;
            int i10 = this.f36511d;
            int i11 = i10 + 1;
            this.f36511d = i11;
            fArr[i10] = f10;
            this.f36511d = i10 + 2;
            fArr[i11] = f11;
        }

        @Override // x7.g.x
        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            f((byte) 2);
            g(6);
            float[] fArr = this.f36510c;
            int i10 = this.f36511d;
            int i11 = i10 + 1;
            this.f36511d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f36511d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f36511d = i13;
            fArr[i12] = f12;
            int i14 = i10 + 4;
            this.f36511d = i14;
            fArr[i13] = f13;
            int i15 = i10 + 5;
            this.f36511d = i15;
            fArr[i14] = f14;
            this.f36511d = i10 + 6;
            fArr[i15] = f15;
        }

        @Override // x7.g.x
        public void close() {
            f((byte) 8);
        }

        @Override // x7.g.x
        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            f((byte) ((z10 ? 2 : 0) | 4 | (z11 ? 1 : 0)));
            g(5);
            float[] fArr = this.f36510c;
            int i10 = this.f36511d;
            int i11 = i10 + 1;
            this.f36511d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f36511d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f36511d = i13;
            fArr[i12] = f12;
            int i14 = i10 + 4;
            this.f36511d = i14;
            fArr[i13] = f13;
            this.f36511d = i10 + 5;
            fArr[i14] = f14;
        }

        @Override // x7.g.x
        public void e(float f10, float f11) {
            f((byte) 1);
            g(2);
            float[] fArr = this.f36510c;
            int i10 = this.f36511d;
            int i11 = i10 + 1;
            this.f36511d = i11;
            fArr[i10] = f10;
            this.f36511d = i10 + 2;
            fArr[i11] = f11;
        }

        public final void f(byte b) {
            int i10 = this.b;
            byte[] bArr = this.f36509a;
            if (i10 == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f36509a = bArr2;
            }
            byte[] bArr3 = this.f36509a;
            int i11 = this.b;
            this.b = i11 + 1;
            bArr3[i11] = b;
        }

        public final void g(int i10) {
            float[] fArr = this.f36510c;
            if (fArr.length < this.f36511d + i10) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.f36510c = fArr2;
            }
        }

        public void h(x xVar) {
            int i10 = 0;
            for (int i11 = 0; i11 < this.b; i11++) {
                byte b = this.f36509a[i11];
                if (b == 0) {
                    float[] fArr = this.f36510c;
                    int i12 = i10 + 1;
                    float f10 = fArr[i10];
                    i10 += 2;
                    xVar.b(f10, fArr[i12]);
                } else if (b == 1) {
                    float[] fArr2 = this.f36510c;
                    int i13 = i10 + 1;
                    float f11 = fArr2[i10];
                    i10 += 2;
                    xVar.e(f11, fArr2[i13]);
                } else if (b == 2) {
                    float[] fArr3 = this.f36510c;
                    xVar.c(fArr3[i10], fArr3[i10 + 1], fArr3[i10 + 2], fArr3[i10 + 3], fArr3[i10 + 4], fArr3[i10 + 5]);
                    i10 += 6;
                } else if (b == 3) {
                    float[] fArr4 = this.f36510c;
                    float f12 = fArr4[i10];
                    float f13 = fArr4[i10 + 1];
                    int i14 = i10 + 3;
                    float f14 = fArr4[i10 + 2];
                    i10 += 4;
                    xVar.a(f12, f13, f14, fArr4[i14]);
                } else if (b != 8) {
                    boolean z10 = (b & 2) != 0;
                    boolean z11 = (b & 1) != 0;
                    float[] fArr5 = this.f36510c;
                    xVar.d(fArr5[i10], fArr5[i10 + 1], fArr5[i10 + 2], z10, z11, fArr5[i10 + 3], fArr5[i10 + 4]);
                    i10 += 5;
                } else {
                    xVar.close();
                }
            }
        }

        public boolean i() {
            return this.b == 0;
        }
    }

    public static class w0 extends a1 implements b1, n {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public Matrix f36512s;

        @Override // x7.g.n
        public void k(Matrix matrix) {
            this.f36512s = matrix;
        }

        @Override // x7.g.n0
        public String n() {
            return Text.type;
        }
    }

    public interface x {
        void a(float f10, float f11, float f12, float f13);

        void b(float f10, float f11);

        void c(float f10, float f11, float f12, float f13, float f14, float f15);

        void close();

        void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14);

        void e(float f10, float f11);
    }

    public interface x0 {
        b1 d();
    }

    public static class y extends r0 implements t {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public Boolean f36513q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Boolean f36514r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public Matrix f36515s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public p f36516t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public p f36517u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public p f36518v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public p f36519w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public String f36520x;

        @Override // x7.g.n0
        public String n() {
            return "pattern";
        }
    }

    public static abstract class y0 extends h0 {
        @Override // x7.g.h0, x7.g.j0
        public void i(n0 n0Var) throws x7.j {
            if (n0Var instanceof x0) {
                this.f36437i.add(n0Var);
                return;
            }
            throw new x7.j("Text content elements cannot contain " + n0Var + " elements.");
        }
    }

    public static class z extends l {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float[] f36521o;

        @Override // x7.g.n0
        public String n() {
            return "polyline";
        }
    }

    public static class z0 extends y0 implements x0 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f36522o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public p f36523p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public b1 f36524q;

        @Override // x7.g.x0
        public b1 d() {
            return this.f36524q;
        }

        @Override // x7.g.n0
        public String n() {
            return "textPath";
        }

        public void o(b1 b1Var) {
            this.f36524q = b1Var;
        }
    }

    public static x7.i k() {
        return null;
    }

    public static g l(InputStream inputStream) {
        return new x7.k().z(inputStream, f36334g);
    }

    public void a(x7.b.r rVar) {
        this.f36338e.b(rVar);
    }

    public void b() {
        this.f36338e.e(x7.b.u.RenderOptions);
    }

    public final String c(String str) {
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        return str.replace("\\\n", BuildConfig.FLAVOR).replace("\\A", "\n");
    }

    public List<x7.b.p> d() {
        return this.f36338e.c();
    }

    public final b e(float f10) {
        d1 d1Var;
        d1 d1Var2;
        d1 d1Var3;
        d1 d1Var4;
        float fB;
        d1 d1Var5;
        f0 f0Var = this.f36335a;
        p pVar = f0Var.f36433s;
        p pVar2 = f0Var.f36434t;
        if (pVar == null || pVar.l() || (d1Var = pVar.b) == (d1Var2 = d1.percent) || d1Var == (d1Var3 = d1.em) || d1Var == (d1Var4 = d1.ex)) {
            return new b(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fB2 = pVar.b(f10);
        if (pVar2 == null) {
            b bVar = this.f36335a.f36496p;
            fB = bVar != null ? (bVar.f36347d * fB2) / bVar.f36346c : fB2;
        } else {
            if (pVar2.l() || (d1Var5 = pVar2.b) == d1Var2 || d1Var5 == d1Var3 || d1Var5 == d1Var4) {
                return new b(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fB = pVar2.b(f10);
        }
        return new b(0.0f, 0.0f, fB2, fB);
    }

    public float f() {
        if (this.f36335a != null) {
            return e(this.f36337d).f36347d;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public RectF g() {
        f0 f0Var = this.f36335a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        b bVar = f0Var.f36496p;
        if (bVar == null) {
            return null;
        }
        return bVar.d();
    }

    public float h() {
        if (this.f36335a != null) {
            return e(this.f36337d).f36346c;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public l0 i(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.f36335a.f36462c)) {
            return this.f36335a;
        }
        if (this.f36339f.containsKey(str)) {
            return this.f36339f.get(str);
        }
        l0 l0VarJ = j(this.f36335a, str);
        this.f36339f.put(str, l0VarJ);
        return l0VarJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l0 j(j0 j0Var, String str) {
        l0 l0VarJ;
        l0 l0Var = (l0) j0Var;
        if (str.equals(l0Var.f36462c)) {
            return l0Var;
        }
        for (Object obj : j0Var.getChildren()) {
            if (obj instanceof l0) {
                l0 l0Var2 = (l0) obj;
                if (str.equals(l0Var2.f36462c)) {
                    return l0Var2;
                }
                if ((obj instanceof j0) && (l0VarJ = j((j0) obj, str)) != null) {
                    return l0VarJ;
                }
            }
        }
        return null;
    }

    public f0 m() {
        return this.f36335a;
    }

    public boolean n() {
        return !this.f36338e.d();
    }

    public void o(Canvas canvas, x7.f fVar) {
        if (fVar == null) {
            fVar = new x7.f();
        }
        if (!fVar.g()) {
            fVar.h(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        }
        new x7.h(canvas, this.f36337d).G0(this, fVar);
    }

    public n0 p(String str) {
        if (str == null) {
            return null;
        }
        String strC = c(str);
        if (strC.length() <= 1 || !strC.startsWith("#")) {
            return null;
        }
        return i(strC.substring(1));
    }

    public void q(String str) {
        this.f36336c = str;
    }

    public void r(String str) {
        f0 f0Var = this.f36335a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f36434t = x7.k.o0(str);
    }

    public void s(float f10, float f11, float f12, float f13) {
        f0 f0Var = this.f36335a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f36496p = new b(f10, f11, f12, f13);
    }

    public void t(String str) {
        f0 f0Var = this.f36335a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f36433s = x7.k.o0(str);
    }

    public void u(f0 f0Var) {
        this.f36335a = f0Var;
    }

    public void v(String str) {
        this.b = str;
    }

    public static class p implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f36479a;
        public d1 b;

        public p(float f10, d1 d1Var) {
            this.f36479a = f10;
            this.b = d1Var;
        }

        public float a() {
            return this.f36479a;
        }

        public float b(float f10) {
            int i10 = a.f36340a[this.b.ordinal()];
            if (i10 == 1) {
                return this.f36479a;
            }
            switch (i10) {
                case 4:
                    return this.f36479a * f10;
                case 5:
                    return (this.f36479a * f10) / 2.54f;
                case 6:
                    return (this.f36479a * f10) / 25.4f;
                case 7:
                    return (this.f36479a * f10) / 72.0f;
                case 8:
                    return (this.f36479a * f10) / 6.0f;
                default:
                    return this.f36479a;
            }
        }

        public float c(x7.h hVar) {
            if (this.b != d1.percent) {
                return f(hVar);
            }
            b bVarS = hVar.S();
            if (bVarS == null) {
                return this.f36479a;
            }
            float f10 = bVarS.f36346c;
            float f11 = bVarS.f36347d;
            if (f10 == f11) {
                return (this.f36479a * f10) / 100.0f;
            }
            return (this.f36479a * ((float) (Math.sqrt((f10 * f10) + (f11 * f11)) / 1.414213562373095d))) / 100.0f;
        }

        public float e(x7.h hVar, float f10) {
            return this.b == d1.percent ? (this.f36479a * f10) / 100.0f : f(hVar);
        }

        public float f(x7.h hVar) {
            switch (a.f36340a[this.b.ordinal()]) {
                case 1:
                    return this.f36479a;
                case 2:
                    return this.f36479a * hVar.Q();
                case 3:
                    return this.f36479a * hVar.R();
                case 4:
                    return this.f36479a * hVar.T();
                case 5:
                    return (this.f36479a * hVar.T()) / 2.54f;
                case 6:
                    return (this.f36479a * hVar.T()) / 25.4f;
                case 7:
                    return (this.f36479a * hVar.T()) / 72.0f;
                case 8:
                    return (this.f36479a * hVar.T()) / 6.0f;
                case 9:
                    b bVarS = hVar.S();
                    return bVarS == null ? this.f36479a : (this.f36479a * bVarS.f36346c) / 100.0f;
                default:
                    return this.f36479a;
            }
        }

        public float i(x7.h hVar) {
            if (this.b != d1.percent) {
                return f(hVar);
            }
            b bVarS = hVar.S();
            return bVarS == null ? this.f36479a : (this.f36479a * bVarS.f36347d) / 100.0f;
        }

        public boolean k() {
            return this.f36479a < 0.0f;
        }

        public boolean l() {
            return this.f36479a == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.f36479a) + this.b;
        }

        public p(float f10) {
            this.f36479a = f10;
            this.b = d1.px;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f36345a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f36346c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f36347d;

        public b(float f10, float f11, float f12, float f13) {
            this.f36345a = f10;
            this.b = f11;
            this.f36346c = f12;
            this.f36347d = f13;
        }

        public static b a(float f10, float f11, float f12, float f13) {
            return new b(f10, f11, f12 - f10, f13 - f11);
        }

        public float b() {
            return this.f36345a + this.f36346c;
        }

        public float c() {
            return this.b + this.f36347d;
        }

        public RectF d() {
            return new RectF(this.f36345a, this.b, b(), c());
        }

        public void e(b bVar) {
            float f10 = bVar.f36345a;
            if (f10 < this.f36345a) {
                this.f36345a = f10;
            }
            float f11 = bVar.b;
            if (f11 < this.b) {
                this.b = f11;
            }
            if (bVar.b() > b()) {
                this.f36346c = bVar.b() - this.f36345a;
            }
            if (bVar.c() > c()) {
                this.f36347d = bVar.c() - this.b;
            }
        }

        public String toString() {
            return "[" + this.f36345a + " " + this.b + " " + this.f36346c + " " + this.f36347d + "]";
        }

        public b(b bVar) {
            this.f36345a = bVar.f36345a;
            this.b = bVar.b;
            this.f36346c = bVar.f36346c;
            this.f36347d = bVar.f36347d;
        }
    }
}
