package com.google.android.material.imageview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import fd.c;
import id.g;
import id.k;
import id.l;
import id.n;
import jc.j;
import q.q;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class ShapeableImageView extends q implements n {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f7937v = j.B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f7938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f7939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f7940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f7941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f7942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f7943i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f7944j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f7945k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k f7946l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7947m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Path f7948n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7949o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7950p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7951q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7952r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7953s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7954t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f7955u;

    @TargetApi(MotionEventCompat.AXIS_WHEEL)
    public class a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f7956a = new Rect();

        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f7946l == null) {
                return;
            }
            if (ShapeableImageView.this.f7945k == null) {
                ShapeableImageView.this.f7945k = new g(ShapeableImageView.this.f7946l);
            }
            ShapeableImageView.this.f7939e.round(this.f7956a);
            ShapeableImageView.this.f7945k.setBounds(this.f7956a);
            ShapeableImageView.this.f7945k.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    private boolean i() {
        return getLayoutDirection() == 1;
    }

    public final void g(Canvas canvas) {
        if (this.f7944j == null) {
            return;
        }
        this.f7941g.setStrokeWidth(this.f7947m);
        int colorForState = this.f7944j.getColorForState(getDrawableState(), this.f7944j.getDefaultColor());
        if (this.f7947m <= 0.0f || colorForState == 0) {
            return;
        }
        this.f7941g.setColor(colorForState);
        canvas.drawPath(this.f7943i, this.f7941g);
    }

    public int getContentPaddingBottom() {
        return this.f7952r;
    }

    public final int getContentPaddingEnd() {
        int i10 = this.f7954t;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        return i() ? this.f7949o : this.f7951q;
    }

    public int getContentPaddingLeft() {
        int i10;
        int i11;
        if (h()) {
            if (i() && (i11 = this.f7954t) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!i() && (i10 = this.f7953s) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f7949o;
    }

    public int getContentPaddingRight() {
        int i10;
        int i11;
        if (h()) {
            if (i() && (i11 = this.f7953s) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!i() && (i10 = this.f7954t) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f7951q;
    }

    public final int getContentPaddingStart() {
        int i10 = this.f7953s;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        return i() ? this.f7951q : this.f7949o;
    }

    public int getContentPaddingTop() {
        return this.f7950p;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @NonNull
    public k getShapeAppearanceModel() {
        return this.f7946l;
    }

    public ColorStateList getStrokeColor() {
        return this.f7944j;
    }

    public float getStrokeWidth() {
        return this.f7947m;
    }

    public final boolean h() {
        return (this.f7953s == Integer.MIN_VALUE && this.f7954t == Integer.MIN_VALUE) ? false : true;
    }

    public final void j(int i10, int i11) {
        this.f7939e.set(getPaddingLeft(), getPaddingTop(), i10 - getPaddingRight(), i11 - getPaddingBottom());
        this.f7938d.d(this.f7946l, 1.0f, this.f7939e, this.f7943i);
        this.f7948n.rewind();
        this.f7948n.addPath(this.f7943i);
        this.f7940f.set(0.0f, 0.0f, i10, i11);
        this.f7948n.addRect(this.f7940f, Path.Direction.CCW);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f7948n, this.f7942h);
        g(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.f7955u && isLayoutDirectionResolved()) {
            this.f7955u = true;
            if (isPaddingRelative() || h()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        j(i10, i11);
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10 + getContentPaddingLeft(), i11 + getContentPaddingTop(), i12 + getContentPaddingRight(), i13 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10 + getContentPaddingStart(), i11 + getContentPaddingTop(), i12 + getContentPaddingEnd(), i13 + getContentPaddingBottom());
    }

    @Override // id.n
    public void setShapeAppearanceModel(@NonNull k kVar) {
        this.f7946l = kVar;
        g gVar = this.f7945k;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        j(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f7944j = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i10) {
        setStrokeColor(k.a.a(getContext(), i10));
    }

    public void setStrokeWidth(float f10) {
        if (this.f7947m != f10) {
            this.f7947m = f10;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i10) {
        setStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShapeableImageView(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f7937v;
        super(od.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f7938d = l.k();
        this.f7943i = new Path();
        this.f7955u = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f7942h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f7939e = new RectF();
        this.f7940f = new RectF();
        this.f7948n = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, jc.k.f20678t5, i10, i11);
        setLayerType(2, null);
        this.f7944j = c.a(context2, typedArrayObtainStyledAttributes, jc.k.B5);
        this.f7947m = typedArrayObtainStyledAttributes.getDimensionPixelSize(jc.k.C5, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(jc.k.f20687u5, 0);
        this.f7949o = dimensionPixelSize;
        this.f7950p = dimensionPixelSize;
        this.f7951q = dimensionPixelSize;
        this.f7952r = dimensionPixelSize;
        this.f7949o = typedArrayObtainStyledAttributes.getDimensionPixelSize(jc.k.x5, dimensionPixelSize);
        this.f7950p = typedArrayObtainStyledAttributes.getDimensionPixelSize(jc.k.A5, dimensionPixelSize);
        this.f7951q = typedArrayObtainStyledAttributes.getDimensionPixelSize(jc.k.f20721y5, dimensionPixelSize);
        this.f7952r = typedArrayObtainStyledAttributes.getDimensionPixelSize(jc.k.f20696v5, dimensionPixelSize);
        this.f7953s = typedArrayObtainStyledAttributes.getDimensionPixelSize(jc.k.f20730z5, EditorInfoCompat.IME_FLAG_FORCE_ASCII);
        this.f7954t = typedArrayObtainStyledAttributes.getDimensionPixelSize(jc.k.w5, EditorInfoCompat.IME_FLAG_FORCE_ASCII);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f7941g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f7946l = k.e(context2, attributeSet, i10, i11).m();
        setOutlineProvider(new a());
    }
}
