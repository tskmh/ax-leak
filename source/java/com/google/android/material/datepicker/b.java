package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.o0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Rect f7761a;
    public final ColorStateList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f7762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorStateList f7763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final id.k f7765f;

    public b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, id.k kVar, @NonNull Rect rect) {
        x2.g.d(rect.left);
        x2.g.d(rect.top);
        x2.g.d(rect.right);
        x2.g.d(rect.bottom);
        this.f7761a = rect;
        this.b = colorStateList2;
        this.f7762c = colorStateList;
        this.f7763d = colorStateList3;
        this.f7764e = i10;
        this.f7765f = kVar;
    }

    @NonNull
    public static b a(@NonNull Context context, int i10) {
        x2.g.b(i10 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, jc.k.f20640p3);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(jc.k.f20649q3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(jc.k.f20667s3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(jc.k.f20658r3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(jc.k.f20676t3, 0));
        ColorStateList colorStateListA = fd.c.a(context, typedArrayObtainStyledAttributes, jc.k.f20685u3);
        ColorStateList colorStateListA2 = fd.c.a(context, typedArrayObtainStyledAttributes, jc.k.f20728z3);
        ColorStateList colorStateListA3 = fd.c.a(context, typedArrayObtainStyledAttributes, jc.k.f20711x3);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(jc.k.f20719y3, 0);
        id.k kVarM = id.k.b(context, typedArrayObtainStyledAttributes.getResourceId(jc.k.f20694v3, 0), typedArrayObtainStyledAttributes.getResourceId(jc.k.f20703w3, 0)).m();
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, kVarM, rect);
    }

    public int b() {
        return this.f7761a.bottom;
    }

    public int c() {
        return this.f7761a.top;
    }

    public void d(@NonNull TextView textView) {
        e(textView, null, null);
    }

    public void e(@NonNull TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        id.g gVar = new id.g();
        id.g gVar2 = new id.g();
        gVar.setShapeAppearanceModel(this.f7765f);
        gVar2.setShapeAppearanceModel(this.f7765f);
        if (colorStateList == null) {
            colorStateList = this.f7762c;
        }
        gVar.a0(colorStateList);
        gVar.h0(this.f7764e, this.f7763d);
        if (colorStateList2 == null) {
            colorStateList2 = this.b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.b.withAlpha(30), gVar, gVar2);
        Rect rect = this.f7761a;
        o0.q0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
