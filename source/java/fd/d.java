package fd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import jc.k;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f15936a;
    public final ColorStateList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f15937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f15941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f15942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f15943i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f15944j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f15945k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f15946l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ColorStateList f15947m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f15948n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f15949o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f15950p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Typeface f15951q;

    public class a extends n2.h.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f15952a;

        public a(f fVar) {
            this.f15952a = fVar;
        }

        @Override // n2.h.f
        public void f(int i10) {
            d.this.f15950p = true;
            this.f15952a.a(i10);
        }

        @Override // n2.h.f
        public void g(@NonNull Typeface typeface) {
            d dVar = d.this;
            dVar.f15951q = Typeface.create(typeface, dVar.f15939e);
            d.this.f15950p = true;
            this.f15952a.b(d.this.f15951q, false);
        }
    }

    public class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f15953a;
        public final /* synthetic */ TextPaint b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ f f15954c;

        public b(Context context, TextPaint textPaint, f fVar) {
            this.f15953a = context;
            this.b = textPaint;
            this.f15954c = fVar;
        }

        @Override // fd.f
        public void a(int i10) {
            this.f15954c.a(i10);
        }

        @Override // fd.f
        public void b(@NonNull Typeface typeface, boolean z10) {
            d.this.p(this.f15953a, this.b, typeface);
            this.f15954c.b(typeface, z10);
        }
    }

    public d(@NonNull Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, k.f20553f6);
        l(typedArrayObtainStyledAttributes.getDimension(k.f20562g6, 0.0f));
        k(c.a(context, typedArrayObtainStyledAttributes, k.f20589j6));
        this.f15936a = c.a(context, typedArrayObtainStyledAttributes, k.f20598k6);
        this.b = c.a(context, typedArrayObtainStyledAttributes, k.f20607l6);
        this.f15939e = typedArrayObtainStyledAttributes.getInt(k.f20580i6, 0);
        this.f15940f = typedArrayObtainStyledAttributes.getInt(k.f20571h6, 1);
        int iE = c.e(typedArrayObtainStyledAttributes, k.f20661r6, k.f20652q6);
        this.f15949o = typedArrayObtainStyledAttributes.getResourceId(iE, 0);
        this.f15938d = typedArrayObtainStyledAttributes.getString(iE);
        this.f15941g = typedArrayObtainStyledAttributes.getBoolean(k.f20670s6, false);
        this.f15937c = c.a(context, typedArrayObtainStyledAttributes, k.f20616m6);
        this.f15942h = typedArrayObtainStyledAttributes.getFloat(k.f20625n6, 0.0f);
        this.f15943i = typedArrayObtainStyledAttributes.getFloat(k.f20634o6, 0.0f);
        this.f15944j = typedArrayObtainStyledAttributes.getFloat(k.f20643p6, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, k.f20650q4);
        this.f15945k = typedArrayObtainStyledAttributes2.hasValue(k.f20659r4);
        this.f15946l = typedArrayObtainStyledAttributes2.getFloat(k.f20659r4, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void d() {
        String str;
        if (this.f15951q == null && (str = this.f15938d) != null) {
            this.f15951q = Typeface.create(str, this.f15939e);
        }
        if (this.f15951q == null) {
            int i10 = this.f15940f;
            if (i10 == 1) {
                this.f15951q = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f15951q = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f15951q = Typeface.DEFAULT;
            } else {
                this.f15951q = Typeface.MONOSPACE;
            }
            this.f15951q = Typeface.create(this.f15951q, this.f15939e);
        }
    }

    public Typeface e() {
        d();
        return this.f15951q;
    }

    @NonNull
    public Typeface f(@NonNull Context context) {
        if (this.f15950p) {
            return this.f15951q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceH = n2.h.h(context, this.f15949o);
                this.f15951q = typefaceH;
                if (typefaceH != null) {
                    this.f15951q = Typeface.create(typefaceH, this.f15939e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f15938d, e10);
            }
        }
        d();
        this.f15950p = true;
        return this.f15951q;
    }

    public void g(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull f fVar) {
        p(context, textPaint, e());
        h(context, new b(context, textPaint, fVar));
    }

    public void h(@NonNull Context context, @NonNull f fVar) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i10 = this.f15949o;
        if (i10 == 0) {
            this.f15950p = true;
        }
        if (this.f15950p) {
            fVar.b(this.f15951q, true);
            return;
        }
        try {
            n2.h.j(context, i10, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f15950p = true;
            fVar.a(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f15938d, e10);
            this.f15950p = true;
            fVar.a(-3);
        }
    }

    public ColorStateList i() {
        return this.f15947m;
    }

    public float j() {
        return this.f15948n;
    }

    public void k(ColorStateList colorStateList) {
        this.f15947m = colorStateList;
    }

    public void l(float f10) {
        this.f15948n = f10;
    }

    public final boolean m(Context context) {
        if (e.a()) {
            return true;
        }
        int i10 = this.f15949o;
        return (i10 != 0 ? n2.h.c(context, i10) : null) != null;
    }

    public void n(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull f fVar) {
        o(context, textPaint, fVar);
        ColorStateList colorStateList = this.f15947m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : ViewCompat.MEASURED_STATE_MASK);
        float f10 = this.f15944j;
        float f11 = this.f15942h;
        float f12 = this.f15943i;
        ColorStateList colorStateList2 = this.f15937c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void o(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull f fVar) {
        if (m(context)) {
            p(context, textPaint, f(context));
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void p(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull Typeface typeface) {
        Typeface typefaceA = h.a(context, typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f15939e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f15948n);
        if (this.f15945k) {
            textPaint.setLetterSpacing(this.f15946l);
        }
    }
}
