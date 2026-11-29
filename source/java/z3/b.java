package z3;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.o0;
import java.util.ArrayList;
import z3.b;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class b<T extends b<T>> implements z3.a.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final s f38980m = new g("translationX");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final s f38981n = new h("translationY");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final s f38982o = new i("translationZ");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final s f38983p = new j("scaleX");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final s f38984q = new k("scaleY");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final s f38985r = new l("rotation");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final s f38986s = new m("rotationX");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final s f38987t = new n("rotationY");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final s f38988u = new o("x");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final s f38989v = new a("y");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final s f38990w = new C0785b("z");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final s f38991x = new c("alpha");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final s f38992y = new d("scrollX");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final s f38993z = new e("scrollY");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f38994a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f38995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f38996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z3.c f38997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f38998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f38999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f39000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f39001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f39002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<q> f39003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList<r> f39004l;

    public static class a extends s {
        public a(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getY();
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setY(f10);
        }
    }

    /* JADX INFO: renamed from: z3.b$b, reason: collision with other inner class name */
    public static class C0785b extends s {
        public C0785b(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return o0.L(view);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            o0.I0(view, f10);
        }
    }

    public static class c extends s {
        public c(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getAlpha();
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setAlpha(f10);
        }
    }

    public static class d extends s {
        public d(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScrollX();
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setScrollX((int) f10);
        }
    }

    public static class e extends s {
        public e(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScrollY();
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setScrollY((int) f10);
        }
    }

    public class f extends z3.c {
        public final /* synthetic */ z3.d b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, z3.d dVar) {
            super(str);
            this.b = dVar;
        }

        @Override // z3.c
        public float a(Object obj) {
            return this.b.a();
        }

        @Override // z3.c
        public void b(Object obj, float f10) {
            this.b.b(f10);
        }
    }

    public static class g extends s {
        public g(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getTranslationX();
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setTranslationX(f10);
        }
    }

    public static class h extends s {
        public h(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getTranslationY();
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setTranslationY(f10);
        }
    }

    public static class i extends s {
        public i(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return o0.I(view);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            o0.G0(view, f10);
        }
    }

    public static class j extends s {
        public j(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleX();
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setScaleX(f10);
        }
    }

    public static class k extends s {
        public k(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleY();
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setScaleY(f10);
        }
    }

    public static class l extends s {
        public l(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotation();
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setRotation(f10);
        }
    }

    public static class m extends s {
        public m(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationX();
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setRotationX(f10);
        }
    }

    public static class n extends s {
        public n(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationY();
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setRotationY(f10);
        }
    }

    public static class o extends s {
        public o(String str) {
            super(str, null);
        }

        @Override // z3.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getX();
        }

        @Override // z3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setX(f10);
        }
    }

    public static class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f39006a;
        public float b;
    }

    public interface q {
        void a(b bVar, boolean z10, float f10, float f11);
    }

    public interface r {
        void m(b bVar, float f10, float f11);
    }

    public static abstract class s extends z3.c<View> {
        public /* synthetic */ s(String str, g gVar) {
            this(str);
        }

        public s(String str) {
            super(str);
        }
    }

    public b(z3.d dVar) {
        this.f38994a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.f38995c = false;
        this.f38998f = false;
        this.f38999g = Float.MAX_VALUE;
        this.f39000h = -Float.MAX_VALUE;
        this.f39001i = 0L;
        this.f39003k = new ArrayList<>();
        this.f39004l = new ArrayList<>();
        this.f38996d = null;
        this.f38997e = new f("FloatValueHolder", dVar);
        this.f39002j = 1.0f;
    }

    public static <T> void h(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    @Override // z3.a.b
    public boolean a(long j10) {
        long j11 = this.f39001i;
        if (j11 == 0) {
            this.f39001i = j10;
            l(this.b);
            return false;
        }
        this.f39001i = j10;
        boolean zR = r(j10 - j11);
        float fMin = Math.min(this.b, this.f38999g);
        this.b = fMin;
        float fMax = Math.max(fMin, this.f39000h);
        this.b = fMax;
        l(fMax);
        if (zR) {
            d(false);
        }
        return zR;
    }

    public T b(q qVar) {
        if (!this.f39003k.contains(qVar)) {
            this.f39003k.add(qVar);
        }
        return this;
    }

    public T c(r rVar) {
        if (g()) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!this.f39004l.contains(rVar)) {
            this.f39004l.add(rVar);
        }
        return this;
    }

    public final void d(boolean z10) {
        this.f38998f = false;
        z3.a.d().g(this);
        this.f39001i = 0L;
        this.f38995c = false;
        for (int i10 = 0; i10 < this.f39003k.size(); i10++) {
            if (this.f39003k.get(i10) != null) {
                this.f39003k.get(i10).a(this, z10, this.b, this.f38994a);
            }
        }
        h(this.f39003k);
    }

    public final float e() {
        return this.f38997e.a(this.f38996d);
    }

    public float f() {
        return this.f39002j * 0.75f;
    }

    public boolean g() {
        return this.f38998f;
    }

    public T i(float f10) {
        this.f38999g = f10;
        return this;
    }

    public T j(float f10) {
        this.f39000h = f10;
        return this;
    }

    public T k(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f39002j = f10;
        o(f10 * 0.75f);
        return this;
    }

    public void l(float f10) {
        this.f38997e.b(this.f38996d, f10);
        for (int i10 = 0; i10 < this.f39004l.size(); i10++) {
            if (this.f39004l.get(i10) != null) {
                this.f39004l.get(i10).m(this, this.b, this.f38994a);
            }
        }
        h(this.f39004l);
    }

    public T m(float f10) {
        this.b = f10;
        this.f38995c = true;
        return this;
    }

    public T n(float f10) {
        this.f38994a = f10;
        return this;
    }

    public abstract void o(float f10);

    public void p() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f38998f) {
            return;
        }
        q();
    }

    public final void q() {
        if (this.f38998f) {
            return;
        }
        this.f38998f = true;
        if (!this.f38995c) {
            this.b = e();
        }
        float f10 = this.b;
        if (f10 > this.f38999g || f10 < this.f39000h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        z3.a.d().a(this, 0L);
    }

    public abstract boolean r(long j10);

    public <K> b(K k10, z3.c<K> cVar) {
        this.f38994a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.f38995c = false;
        this.f38998f = false;
        this.f38999g = Float.MAX_VALUE;
        this.f39000h = -Float.MAX_VALUE;
        this.f39001i = 0L;
        this.f39003k = new ArrayList<>();
        this.f39004l = new ArrayList<>();
        this.f38996d = k10;
        this.f38997e = cVar;
        if (cVar != f38985r && cVar != f38986s && cVar != f38987t) {
            if (cVar == f38991x) {
                this.f39002j = 0.00390625f;
                return;
            } else if (cVar != f38983p && cVar != f38984q) {
                this.f39002j = 1.0f;
                return;
            } else {
                this.f39002j = 0.00390625f;
                return;
            }
        }
        this.f39002j = 0.1f;
    }
}
