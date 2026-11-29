package v1;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f34179a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f34180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f34181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f34182e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f34185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f34186i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f34187j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f34183f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34184g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f34188k = PorterDuff.Mode.SRC_IN;
    public final Paint b = new Paint(5);

    public d(ColorStateList colorStateList, float f10) {
        this.f34179a = f10;
        e(colorStateList);
        this.f34180c = new RectF();
        this.f34181d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public ColorStateList b() {
        return this.f34185h;
    }

    public float c() {
        return this.f34182e;
    }

    public float d() {
        return this.f34179a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.b;
        if (this.f34186i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f34186i);
            z10 = true;
        }
        RectF rectF = this.f34180c;
        float f10 = this.f34179a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    public final void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f34185h = colorStateList;
        this.b.setColor(colorStateList.getColorForState(getState(), this.f34185h.getDefaultColor()));
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    public void g(float f10, boolean z10, boolean z11) {
        if (f10 == this.f34182e && this.f34183f == z10 && this.f34184g == z11) {
            return;
        }
        this.f34182e = f10;
        this.f34183f = z10;
        this.f34184g = z11;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f34181d, this.f34179a);
    }

    public void h(float f10) {
        if (f10 == this.f34179a) {
            return;
        }
        this.f34179a = f10;
        i(null);
        invalidateSelf();
    }

    public final void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f34180c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f34181d.set(rect);
        if (this.f34183f) {
            this.f34181d.inset((int) Math.ceil(e.a(this.f34182e, this.f34179a, this.f34184g)), (int) Math.ceil(e.b(this.f34182e, this.f34179a, this.f34184g)));
            this.f34180c.set(this.f34181d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f34187j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f34185h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f34185h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.b.getColor();
        if (z10) {
            this.b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f34187j;
        if (colorStateList2 == null || (mode = this.f34188k) == null) {
            return z10;
        }
        this.f34186i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f34187j = colorStateList;
        this.f34186i = a(colorStateList, this.f34188k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f34188k = mode;
        this.f34186i = a(this.f34187j, mode);
        invalidateSelf();
    }
}
