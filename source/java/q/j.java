package q;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CompoundButton f29566a;
    public ColorStateList b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f29567c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29568d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29569e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29570f;

    public j(@NonNull CompoundButton compoundButton) {
        this.f29566a = compoundButton;
    }

    public void a() {
        Drawable drawableA = d3.d.a(this.f29566a);
        if (drawableA != null) {
            if (this.f29568d || this.f29569e) {
                Drawable drawableMutate = q2.a.r(drawableA).mutate();
                if (this.f29568d) {
                    q2.a.o(drawableMutate, this.b);
                }
                if (this.f29569e) {
                    q2.a.p(drawableMutate, this.f29567c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f29566a.getDrawableState());
                }
                this.f29566a.setButtonDrawable(drawableMutate);
            }
        }
    }

    public ColorStateList b() {
        return this.b;
    }

    public PorterDuff.Mode c() {
        return this.f29567c;
    }

    public void d(AttributeSet attributeSet, int i10) {
        int iN;
        int iN2;
        b1 b1VarV = b1.v(this.f29566a.getContext(), attributeSet, i.j.W0, i10, 0);
        CompoundButton compoundButton = this.f29566a;
        androidx.core.view.o0.k0(compoundButton, compoundButton.getContext(), i.j.W0, attributeSet, b1VarV.r(), i10, 0);
        try {
            if (b1VarV.s(i.j.Y0) && (iN2 = b1VarV.n(i.j.Y0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f29566a;
                    compoundButton2.setButtonDrawable(k.a.b(compoundButton2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (b1VarV.s(i.j.X0)) {
                        CompoundButton compoundButton3 = this.f29566a;
                        compoundButton3.setButtonDrawable(k.a.b(compoundButton3.getContext(), iN));
                    }
                }
            } else if (b1VarV.s(i.j.X0) && (iN = b1VarV.n(i.j.X0, 0)) != 0) {
                CompoundButton compoundButton4 = this.f29566a;
                compoundButton4.setButtonDrawable(k.a.b(compoundButton4.getContext(), iN));
            }
            if (b1VarV.s(i.j.Z0)) {
                d3.d.d(this.f29566a, b1VarV.c(i.j.Z0));
            }
            if (b1VarV.s(i.j.f18896a1)) {
                d3.d.e(this.f29566a, l0.e(b1VarV.k(i.j.f18896a1, -1), null));
            }
        } finally {
            b1VarV.x();
        }
    }

    public void e() {
        if (this.f29570f) {
            this.f29570f = false;
        } else {
            this.f29570f = true;
            a();
        }
    }

    public void f(ColorStateList colorStateList) {
        this.b = colorStateList;
        this.f29568d = true;
        a();
    }

    public void g(PorterDuff.Mode mode) {
        this.f29567c = mode;
        this.f29569e = true;
        a();
    }
}
