package id;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final id.c f19460m = new i(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f19461a;
    public d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f19462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f19463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public id.c f19464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public id.c f19465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public id.c f19466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public id.c f19467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f19468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f19469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f19470k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f19471l;

    public interface c {
        @NonNull
        id.c a(@NonNull id.c cVar);
    }

    @NonNull
    public static b a() {
        return new b();
    }

    @NonNull
    public static b b(Context context, int i10, int i11) {
        return c(context, i10, i11, 0);
    }

    @NonNull
    public static b c(Context context, int i10, int i11, int i12) {
        return d(context, i10, i11, new id.a(i12));
    }

    @NonNull
    public static b d(Context context, int i10, int i11, @NonNull id.c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(jc.k.f20579i5);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(jc.k.f20588j5, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(jc.k.f20615m5, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(jc.k.f20624n5, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(jc.k.f20606l5, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(jc.k.f20597k5, i12);
            id.c cVarM = m(typedArrayObtainStyledAttributes, jc.k.f20633o5, cVar);
            id.c cVarM2 = m(typedArrayObtainStyledAttributes, jc.k.f20660r5, cVarM);
            id.c cVarM3 = m(typedArrayObtainStyledAttributes, jc.k.f20669s5, cVarM);
            id.c cVarM4 = m(typedArrayObtainStyledAttributes, jc.k.f20651q5, cVarM);
            return new b().y(i13, cVarM2).C(i14, cVarM3).u(i15, cVarM4).q(i16, m(typedArrayObtainStyledAttributes, jc.k.f20642p5, cVarM));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @NonNull
    public static b e(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        return f(context, attributeSet, i10, i11, 0);
    }

    @NonNull
    public static b f(@NonNull Context context, AttributeSet attributeSet, int i10, int i11, int i12) {
        return g(context, attributeSet, i10, i11, new id.a(i12));
    }

    @NonNull
    public static b g(@NonNull Context context, AttributeSet attributeSet, int i10, int i11, @NonNull id.c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jc.k.f20551f4, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(jc.k.f20560g4, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(jc.k.f20569h4, 0);
        typedArrayObtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    @NonNull
    public static id.c m(TypedArray typedArray, int i10, @NonNull id.c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new id.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new i(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    @NonNull
    public f h() {
        return this.f19470k;
    }

    @NonNull
    public d i() {
        return this.f19463d;
    }

    @NonNull
    public id.c j() {
        return this.f19467h;
    }

    @NonNull
    public d k() {
        return this.f19462c;
    }

    @NonNull
    public id.c l() {
        return this.f19466g;
    }

    @NonNull
    public f n() {
        return this.f19471l;
    }

    @NonNull
    public f o() {
        return this.f19469j;
    }

    @NonNull
    public f p() {
        return this.f19468i;
    }

    @NonNull
    public d q() {
        return this.f19461a;
    }

    @NonNull
    public id.c r() {
        return this.f19464e;
    }

    @NonNull
    public d s() {
        return this.b;
    }

    @NonNull
    public id.c t() {
        return this.f19465f;
    }

    public boolean u(@NonNull RectF rectF) {
        boolean z10 = this.f19471l.getClass().equals(f.class) && this.f19469j.getClass().equals(f.class) && this.f19468i.getClass().equals(f.class) && this.f19470k.getClass().equals(f.class);
        float fA = this.f19464e.a(rectF);
        return z10 && ((this.f19465f.a(rectF) > fA ? 1 : (this.f19465f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f19467h.a(rectF) > fA ? 1 : (this.f19467h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f19466g.a(rectF) > fA ? 1 : (this.f19466g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof j) && (this.f19461a instanceof j) && (this.f19462c instanceof j) && (this.f19463d instanceof j));
    }

    @NonNull
    public b v() {
        return new b(this);
    }

    @NonNull
    public k w(float f10) {
        return v().o(f10).m();
    }

    @NonNull
    public k x(@NonNull id.c cVar) {
        return v().p(cVar).m();
    }

    @NonNull
    public k y(@NonNull c cVar) {
        return v().B(cVar.a(r())).F(cVar.a(t())).t(cVar.a(j())).x(cVar.a(l())).m();
    }

    public k(@NonNull b bVar) {
        this.f19461a = bVar.f19472a;
        this.b = bVar.b;
        this.f19462c = bVar.f19473c;
        this.f19463d = bVar.f19474d;
        this.f19464e = bVar.f19475e;
        this.f19465f = bVar.f19476f;
        this.f19466g = bVar.f19477g;
        this.f19467h = bVar.f19478h;
        this.f19468i = bVar.f19479i;
        this.f19469j = bVar.f19480j;
        this.f19470k = bVar.f19481k;
        this.f19471l = bVar.f19482l;
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public d f19472a;

        @NonNull
        public d b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public d f19473c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        public d f19474d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NonNull
        public id.c f19475e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NonNull
        public id.c f19476f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NonNull
        public id.c f19477g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NonNull
        public id.c f19478h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NonNull
        public f f19479i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NonNull
        public f f19480j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @NonNull
        public f f19481k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @NonNull
        public f f19482l;

        public b() {
            this.f19472a = h.b();
            this.b = h.b();
            this.f19473c = h.b();
            this.f19474d = h.b();
            this.f19475e = new id.a(0.0f);
            this.f19476f = new id.a(0.0f);
            this.f19477g = new id.a(0.0f);
            this.f19478h = new id.a(0.0f);
            this.f19479i = h.c();
            this.f19480j = h.c();
            this.f19481k = h.c();
            this.f19482l = h.c();
        }

        public static float n(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).f19459a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f19410a;
            }
            return -1.0f;
        }

        @NonNull
        public b A(float f10) {
            this.f19475e = new id.a(f10);
            return this;
        }

        @NonNull
        public b B(@NonNull id.c cVar) {
            this.f19475e = cVar;
            return this;
        }

        @NonNull
        public b C(int i10, @NonNull id.c cVar) {
            return D(h.a(i10)).F(cVar);
        }

        @NonNull
        public b D(@NonNull d dVar) {
            this.b = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                E(fN);
            }
            return this;
        }

        @NonNull
        public b E(float f10) {
            this.f19476f = new id.a(f10);
            return this;
        }

        @NonNull
        public b F(@NonNull id.c cVar) {
            this.f19476f = cVar;
            return this;
        }

        @NonNull
        public k m() {
            return new k(this);
        }

        @NonNull
        public b o(float f10) {
            return A(f10).E(f10).w(f10).s(f10);
        }

        @NonNull
        public b p(@NonNull id.c cVar) {
            return B(cVar).F(cVar).x(cVar).t(cVar);
        }

        @NonNull
        public b q(int i10, @NonNull id.c cVar) {
            return r(h.a(i10)).t(cVar);
        }

        @NonNull
        public b r(@NonNull d dVar) {
            this.f19474d = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                s(fN);
            }
            return this;
        }

        @NonNull
        public b s(float f10) {
            this.f19478h = new id.a(f10);
            return this;
        }

        @NonNull
        public b t(@NonNull id.c cVar) {
            this.f19478h = cVar;
            return this;
        }

        @NonNull
        public b u(int i10, @NonNull id.c cVar) {
            return v(h.a(i10)).x(cVar);
        }

        @NonNull
        public b v(@NonNull d dVar) {
            this.f19473c = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                w(fN);
            }
            return this;
        }

        @NonNull
        public b w(float f10) {
            this.f19477g = new id.a(f10);
            return this;
        }

        @NonNull
        public b x(@NonNull id.c cVar) {
            this.f19477g = cVar;
            return this;
        }

        @NonNull
        public b y(int i10, @NonNull id.c cVar) {
            return z(h.a(i10)).B(cVar);
        }

        @NonNull
        public b z(@NonNull d dVar) {
            this.f19472a = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                A(fN);
            }
            return this;
        }

        public b(@NonNull k kVar) {
            this.f19472a = h.b();
            this.b = h.b();
            this.f19473c = h.b();
            this.f19474d = h.b();
            this.f19475e = new id.a(0.0f);
            this.f19476f = new id.a(0.0f);
            this.f19477g = new id.a(0.0f);
            this.f19478h = new id.a(0.0f);
            this.f19479i = h.c();
            this.f19480j = h.c();
            this.f19481k = h.c();
            this.f19482l = h.c();
            this.f19472a = kVar.f19461a;
            this.b = kVar.b;
            this.f19473c = kVar.f19462c;
            this.f19474d = kVar.f19463d;
            this.f19475e = kVar.f19464e;
            this.f19476f = kVar.f19465f;
            this.f19477g = kVar.f19466g;
            this.f19478h = kVar.f19467h;
            this.f19479i = kVar.f19468i;
            this.f19480j = kVar.f19469j;
            this.f19481k = kVar.f19470k;
            this.f19482l = kVar.f19471l;
        }
    }

    public k() {
        this.f19461a = h.b();
        this.b = h.b();
        this.f19462c = h.b();
        this.f19463d = h.b();
        this.f19464e = new id.a(0.0f);
        this.f19465f = new id.a(0.0f);
        this.f19466g = new id.a(0.0f);
        this.f19467h = new id.a(0.0f);
        this.f19468i = h.c();
        this.f19469j = h.c();
        this.f19470k = h.c();
        this.f19471l = h.c();
    }
}
