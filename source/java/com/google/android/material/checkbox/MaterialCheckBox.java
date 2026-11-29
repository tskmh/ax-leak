package com.google.android.material.checkbox;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import bd.o;
import bd.r;
import java.util.Iterator;
import java.util.LinkedHashSet;
import jc.e;
import jc.f;
import jc.i;
import jc.j;
import jc.k;
import q.b1;
import q.g;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class MaterialCheckBox extends g {
    public static final int[] A;
    public static final int[][] B;

    @SuppressLint({"DiscouragedApi"})
    public static final int C;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f7672y = j.f20493u;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f7673z = {jc.b.f20313b0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinkedHashSet<c> f7674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinkedHashSet<b> f7675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f7676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7679j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f7680k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f7681l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f7682m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7683n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorStateList f7684o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f7685p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public PorterDuff.Mode f7686q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7687r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f7688s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7689t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f7690u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f7691v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final q5.c f7692w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final q5.b f7693x;

    public class a extends q5.b {
        public a() {
        }

        @Override // q5.b
        public void b(Drawable drawable) {
            super.b(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.f7684o;
            if (colorStateList != null) {
                q2.a.o(drawable, colorStateList);
            }
        }

        @Override // q5.b
        public void c(Drawable drawable) {
            super.c(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.f7684o;
            if (colorStateList != null) {
                q2.a.n(drawable, colorStateList.getColorForState(materialCheckBox.f7688s, MaterialCheckBox.this.f7684o.getDefaultColor()));
            }
        }
    }

    public interface b {
        void a(@NonNull MaterialCheckBox materialCheckBox, int i10);
    }

    public interface c {
        void a(@NonNull MaterialCheckBox materialCheckBox, boolean z10);
    }

    public static class d extends View.BaseSavedState {

        @NonNull
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7694a;

        public class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public /* synthetic */ d(Parcel parcel, a aVar) {
            this(parcel);
        }

        @NonNull
        public final String a() {
            int i10 = this.f7694a;
            if (i10 != 1) {
                return i10 != 2 ? "unchecked" : "indeterminate";
            }
            return "checked";
        }

        @NonNull
        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f7694a));
        }

        public d(Parcelable parcelable) {
            super(parcelable);
        }

        public d(Parcel parcel) {
            super(parcel);
            this.f7694a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    static {
        int i10 = jc.b.f20312a0;
        A = new int[]{i10};
        B = new int[][]{new int[]{R.attr.state_enabled, i10}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        C = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, jc.b.f20316d);
    }

    @NonNull
    private String getButtonStateDescription() {
        int i10 = this.f7687r;
        if (i10 == 1) {
            return getResources().getString(i.f20458h);
        }
        return i10 == 0 ? getResources().getString(i.f20460j) : getResources().getString(i.f20459i);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f7676g == null) {
            int[][] iArr = B;
            int[] iArr2 = new int[iArr.length];
            int iD = vc.a.d(this, jc.b.f20322g);
            int iD2 = vc.a.d(this, jc.b.f20326i);
            int iD3 = vc.a.d(this, jc.b.f20333o);
            int iD4 = vc.a.d(this, jc.b.f20328j);
            iArr2[0] = vc.a.j(iD3, iD2, 1.0f);
            iArr2[1] = vc.a.j(iD3, iD, 1.0f);
            iArr2[2] = vc.a.j(iD3, iD4, 0.54f);
            iArr2[3] = vc.a.j(iD3, iD4, 0.38f);
            iArr2[4] = vc.a.j(iD3, iD4, 0.38f);
            this.f7676g = new ColorStateList(iArr, iArr2);
        }
        return this.f7676g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f7684o;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public void c(@NonNull b bVar) {
        this.f7675f.add(bVar);
    }

    public final boolean d(b1 b1Var) {
        return b1Var.n(k.M3, 0) == C && b1Var.n(k.N3, 0) == 0;
    }

    public boolean e() {
        return this.f7679j;
    }

    public final void f() {
        this.f7681l = xc.c.d(this.f7681l, this.f7684o, d3.d.c(this));
        this.f7682m = xc.c.d(this.f7682m, this.f7685p, this.f7686q);
        h();
        i();
        super.setButtonDrawable(xc.c.a(this.f7681l, this.f7682m));
        refreshDrawableState();
    }

    public final void g() {
        if (Build.VERSION.SDK_INT < 30 || this.f7690u != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f7681l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f7682m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f7685p;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f7686q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f7684o;
    }

    public int getCheckedState() {
        return this.f7687r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f7680k;
    }

    public final void h() {
        q5.c cVar;
        if (this.f7683n) {
            q5.c cVar2 = this.f7692w;
            if (cVar2 != null) {
                cVar2.f(this.f7693x);
                this.f7692w.b(this.f7693x);
            }
            Drawable drawable = this.f7681l;
            if (!(drawable instanceof AnimatedStateListDrawable) || (cVar = this.f7692w) == null) {
                return;
            }
            ((AnimatedStateListDrawable) drawable).addTransition(f.b, f.W, cVar, false);
            ((AnimatedStateListDrawable) this.f7681l).addTransition(f.f20411j, f.W, this.f7692w, false);
        }
    }

    public final void i() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f7681l;
        if (drawable != null && (colorStateList2 = this.f7684o) != null) {
            q2.a.o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f7682m;
        if (drawable2 == null || (colorStateList = this.f7685p) == null) {
            return;
        }
        q2.a.o(drawable2, colorStateList);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f7687r == 1;
    }

    public final void j() {
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7677h && this.f7684o == null && this.f7685p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f7673z);
        }
        if (e()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, A);
        }
        this.f7688s = xc.c.f(iArrOnCreateDrawableState);
        j();
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.f7678i || !TextUtils.isEmpty(getText()) || (drawableA = d3.d.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (r.h(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            q2.a.l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && e()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f7680k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        setCheckedState(dVar.f7694a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f7694a = getCheckedState();
        return dVar;
    }

    @Override // q.g, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(k.a.b(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f7682m = drawable;
        f();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(k.a.b(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f7685p == colorStateList) {
            return;
        }
        this.f7685p = colorStateList;
        f();
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f7686q == mode) {
            return;
        }
        this.f7686q = mode;
        f();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f7684o == colorStateList) {
            return;
        }
        this.f7684o = colorStateList;
        f();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        f();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f7678i = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f7687r != i10) {
            this.f7687r = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            g();
            if (this.f7689t) {
                return;
            }
            this.f7689t = true;
            LinkedHashSet<b> linkedHashSet = this.f7675f;
            if (linkedHashSet != null) {
                Iterator<b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().a(this, this.f7687r);
                }
            }
            if (this.f7687r != 2 && (onCheckedChangeListener = this.f7691v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f7689t = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        j();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f7680k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.f7679j == z10) {
            return;
        }
        this.f7679j = z10;
        refreshDrawableState();
        Iterator<c> it = this.f7674e.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.f7679j);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f7691v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f7690u = charSequence;
        if (charSequence == null) {
            g();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f7677h = z10;
        if (z10) {
            d3.d.d(this, getMaterialThemeColorsTintList());
        } else {
            d3.d.d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCheckBox(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f7672y;
        super(od.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f7674e = new LinkedHashSet<>();
        this.f7675f = new LinkedHashSet<>();
        this.f7692w = q5.c.a(getContext(), e.f20397h);
        this.f7693x = new a();
        Context context2 = getContext();
        this.f7681l = d3.d.a(this);
        this.f7684o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        b1 b1VarJ = o.j(context2, attributeSet, k.L3, i10, i11, new int[0]);
        this.f7682m = b1VarJ.g(k.O3);
        if (this.f7681l != null && o.g(context2) && d(b1VarJ)) {
            super.setButtonDrawable((Drawable) null);
            this.f7681l = k.a.b(context2, e.f20396g);
            this.f7683n = true;
            if (this.f7682m == null) {
                this.f7682m = k.a.b(context2, e.f20398i);
            }
        }
        this.f7685p = fd.c.b(context2, b1VarJ, k.P3);
        this.f7686q = r.i(b1VarJ.k(k.Q3, -1), PorterDuff.Mode.SRC_IN);
        this.f7677h = b1VarJ.a(k.V3, false);
        this.f7678i = b1VarJ.a(k.R3, true);
        this.f7679j = b1VarJ.a(k.U3, false);
        this.f7680k = b1VarJ.p(k.T3);
        if (b1VarJ.s(k.S3)) {
            setCheckedState(b1VarJ.k(k.S3, 0));
        }
        b1VarJ.x();
        f();
    }

    @Override // q.g, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f7681l = drawable;
        this.f7683n = false;
        f();
    }
}
