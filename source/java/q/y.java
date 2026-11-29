package q;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class y extends t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SeekBar f29717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f29718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f29719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f29720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f29722i;

    public y(SeekBar seekBar) {
        super(seekBar);
        this.f29719f = null;
        this.f29720g = null;
        this.f29721h = false;
        this.f29722i = false;
        this.f29717d = seekBar;
    }

    @Override // q.t
    public void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        b1 b1VarV = b1.v(this.f29717d.getContext(), attributeSet, i.j.V, i10, 0);
        SeekBar seekBar = this.f29717d;
        androidx.core.view.o0.k0(seekBar, seekBar.getContext(), i.j.V, attributeSet, b1VarV.r(), i10, 0);
        Drawable drawableH = b1VarV.h(i.j.W);
        if (drawableH != null) {
            this.f29717d.setThumb(drawableH);
        }
        j(b1VarV.g(i.j.X));
        if (b1VarV.s(i.j.Z)) {
            this.f29720g = l0.e(b1VarV.k(i.j.Z, -1), this.f29720g);
            this.f29722i = true;
        }
        if (b1VarV.s(i.j.Y)) {
            this.f29719f = b1VarV.c(i.j.Y);
            this.f29721h = true;
        }
        b1VarV.x();
        f();
    }

    public final void f() {
        Drawable drawable = this.f29718e;
        if (drawable != null) {
            if (this.f29721h || this.f29722i) {
                Drawable drawableR = q2.a.r(drawable.mutate());
                this.f29718e = drawableR;
                if (this.f29721h) {
                    q2.a.o(drawableR, this.f29719f);
                }
                if (this.f29722i) {
                    q2.a.p(this.f29718e, this.f29720g);
                }
                if (this.f29718e.isStateful()) {
                    this.f29718e.setState(this.f29717d.getDrawableState());
                }
            }
        }
    }

    public void g(Canvas canvas) {
        if (this.f29718e != null) {
            int max = this.f29717d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f29718e.getIntrinsicWidth();
                int intrinsicHeight = this.f29718e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f29718e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f29717d.getWidth() - this.f29717d.getPaddingLeft()) - this.f29717d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f29717d.getPaddingLeft(), this.f29717d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f29718e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    public void h() {
        Drawable drawable = this.f29718e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f29717d.getDrawableState())) {
            this.f29717d.invalidateDrawable(drawable);
        }
    }

    public void i() {
        Drawable drawable = this.f29718e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public void j(Drawable drawable) {
        Drawable drawable2 = this.f29718e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f29718e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f29717d);
            q2.a.m(drawable, this.f29717d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f29717d.getDrawableState());
            }
            f();
        }
        this.f29717d.invalidate();
    }
}
