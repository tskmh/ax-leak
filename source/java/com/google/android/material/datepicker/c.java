package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final b f7766a;

    @NonNull
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final b f7767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final b f7768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final b f7769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final b f7770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final b f7771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final Paint f7772h;

    public c(@NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(fd.b.d(context, jc.b.f20344z, i.class.getCanonicalName()), jc.k.f20550f3);
        this.f7766a = b.a(context, typedArrayObtainStyledAttributes.getResourceId(jc.k.f20586j3, 0));
        this.f7771g = b.a(context, typedArrayObtainStyledAttributes.getResourceId(jc.k.f20568h3, 0));
        this.b = b.a(context, typedArrayObtainStyledAttributes.getResourceId(jc.k.f20577i3, 0));
        this.f7767c = b.a(context, typedArrayObtainStyledAttributes.getResourceId(jc.k.f20595k3, 0));
        ColorStateList colorStateListA = fd.c.a(context, typedArrayObtainStyledAttributes, jc.k.f20604l3);
        this.f7768d = b.a(context, typedArrayObtainStyledAttributes.getResourceId(jc.k.f20622n3, 0));
        this.f7769e = b.a(context, typedArrayObtainStyledAttributes.getResourceId(jc.k.f20613m3, 0));
        this.f7770f = b.a(context, typedArrayObtainStyledAttributes.getResourceId(jc.k.f20631o3, 0));
        Paint paint = new Paint();
        this.f7772h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
