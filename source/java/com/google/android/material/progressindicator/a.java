package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.core.view.o0;
import bd.o;
import ed.b;
import ed.f;
import ed.g;
import ed.h;
import java.util.Arrays;
import jc.j;
import jc.k;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class a<S extends ed.b> extends ProgressBar {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f7985o = j.A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S f7986a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ed.a f7992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Runnable f7995k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Runnable f7996l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q5.b f7997m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final q5.b f7998n;

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.a$a, reason: collision with other inner class name */
    public class RunnableC0129a implements Runnable {
        public RunnableC0129a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.k();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.j();
            a.this.f7991g = -1L;
        }
    }

    public class c extends q5.b {
        public c() {
        }

        @Override // q5.b
        public void b(Drawable drawable) {
            a.this.setIndeterminate(false);
            a aVar = a.this;
            aVar.o(aVar.b, a.this.f7987c);
        }
    }

    public class d extends q5.b {
        public d() {
        }

        @Override // q5.b
        public void b(Drawable drawable) {
            super.b(drawable);
            if (a.this.f7993i) {
                return;
            }
            a aVar = a.this;
            aVar.setVisibility(aVar.f7994j);
        }
    }

    public a(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(od.a.c(context, attributeSet, i10, f7985o), attributeSet, i10);
        this.f7991g = -1L;
        this.f7993i = false;
        this.f7994j = 4;
        this.f7995k = new RunnableC0129a();
        this.f7996l = new b();
        this.f7997m = new c();
        this.f7998n = new d();
        Context context2 = getContext();
        this.f7986a = (S) i(context2, attributeSet);
        TypedArray typedArrayI = o.i(context2, attributeSet, k.f20707x, i10, i11, new int[0]);
        this.f7989e = typedArrayI.getInt(k.D, -1);
        this.f7990f = Math.min(typedArrayI.getInt(k.B, -1), 1000);
        typedArrayI.recycle();
        this.f7992h = new ed.a();
        this.f7988d = true;
    }

    private h<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().v();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().w();
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f7986a.f13362f;
    }

    @NonNull
    public int[] getIndicatorColor() {
        return this.f7986a.f13359c;
    }

    public int getIndicatorTrackGapSize() {
        return this.f7986a.f13363g;
    }

    public int getShowAnimationBehavior() {
        return this.f7986a.f13361e;
    }

    public int getTrackColor() {
        return this.f7986a.f13360d;
    }

    public int getTrackCornerRadius() {
        return this.f7986a.b;
    }

    public int getTrackThickness() {
        return this.f7986a.f13358a;
    }

    public void h(boolean z10) {
        if (this.f7988d) {
            ((g) getCurrentDrawable()).q(q(), false, z10);
        }
    }

    public abstract S i(@NonNull Context context, @NonNull AttributeSet attributeSet);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    public final void j() {
        ((g) getCurrentDrawable()).q(false, false, true);
        if (m()) {
            setVisibility(4);
        }
    }

    public final void k() {
        if (this.f7990f > 0) {
            this.f7991g = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    public boolean l() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    public final boolean m() {
        if (getProgressDrawable() == null || !getProgressDrawable().isVisible()) {
            return getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible();
        }
        return false;
    }

    public final void n() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().u().d(this.f7997m);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().m(this.f7998n);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().m(this.f7998n);
        }
    }

    public void o(int i10, boolean z10) {
        if (!isIndeterminate()) {
            super.setProgress(i10);
            if (getProgressDrawable() == null || z10) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.b = i10;
            this.f7987c = z10;
            this.f7993i = true;
            if (!getIndeterminateDrawable().isVisible() || this.f7992h.a(getContext().getContentResolver()) == 0.0f) {
                this.f7997m.b(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().u().f();
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        n();
        if (q()) {
            k();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f7996l);
        removeCallbacks(this.f7995k);
        ((g) getCurrentDrawable()).i();
        p();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(@NonNull Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i10, int i11) {
        try {
            h<S> currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.f() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i10) : currentDrawingDelegate.f() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.e() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i11) : currentDrawingDelegate.e() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i10) {
        super.onVisibilityChanged(view, i10);
        h(i10 == 0);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        h(false);
    }

    public final void p() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().s(this.f7998n);
            getIndeterminateDrawable().u().h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().s(this.f7998n);
        }
    }

    public boolean q() {
        return o0.Q(this) && getWindowVisibility() == 0 && l();
    }

    public void setAnimatorDurationScaleProvider(@NonNull ed.a aVar) {
        this.f7992h = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f13394c = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f13394c = aVar;
        }
    }

    public void setHideAnimationBehavior(int i10) {
        this.f7986a.f13362f = i10;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z10) {
        try {
            if (z10 == isIndeterminate()) {
                return;
            }
            g gVar = (g) getCurrentDrawable();
            if (gVar != null) {
                gVar.i();
            }
            super.setIndeterminate(z10);
            g gVar2 = (g) getCurrentDrawable();
            if (gVar2 != null) {
                gVar2.q(q(), false, false);
            }
            if ((gVar2 instanceof ed.j) && q()) {
                ((ed.j) gVar2).u().g();
            }
            this.f7993i = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof ed.j)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((g) drawable).i();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{vc.a.b(getContext(), jc.b.f20330l, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f7986a.f13359c = iArr;
        getIndeterminateDrawable().u().c();
        invalidate();
    }

    public void setIndicatorTrackGapSize(int i10) {
        S s8 = this.f7986a;
        if (s8.f13363g != i10) {
            s8.f13363g = i10;
            s8.e();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i10) {
        if (isIndeterminate()) {
            return;
        }
        o(i10, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof f)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            f fVar = (f) drawable;
            fVar.i();
            super.setProgressDrawable(fVar);
            fVar.A(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i10) {
        this.f7986a.f13361e = i10;
        invalidate();
    }

    public void setTrackColor(int i10) {
        S s8 = this.f7986a;
        if (s8.f13360d != i10) {
            s8.f13360d = i10;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i10) {
        S s8 = this.f7986a;
        if (s8.b != i10) {
            s8.b = Math.min(i10, s8.f13358a / 2);
            invalidate();
        }
    }

    public void setTrackThickness(int i10) {
        S s8 = this.f7986a;
        if (s8.f13358a != i10) {
            s8.f13358a = i10;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i10) {
        if (i10 != 0 && i10 != 4 && i10 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f7994j = i10;
    }

    @Override // android.widget.ProgressBar
    public ed.j<S> getIndeterminateDrawable() {
        return (ed.j) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public f<S> getProgressDrawable() {
        return (f) super.getProgressDrawable();
    }
}
