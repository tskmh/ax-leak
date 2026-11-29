package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import ed.c;
import ed.e;
import ed.f;
import jc.b;
import jc.j;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class CircularProgressIndicator extends a<e> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f7984p = j.f20492t;

    public CircularProgressIndicator(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.f20320f);
    }

    public int getIndicatorDirection() {
        return ((e) this.f7986a).f13385j;
    }

    public int getIndicatorInset() {
        return ((e) this.f7986a).f13384i;
    }

    public int getIndicatorSize() {
        return ((e) this.f7986a).f13383h;
    }

    @Override // com.google.android.material.progressindicator.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public e i(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new e(context, attributeSet);
    }

    public final void s() {
        c cVar = new c((e) this.f7986a);
        setIndeterminateDrawable(ed.j.t(getContext(), (e) this.f7986a, cVar));
        setProgressDrawable(f.v(getContext(), (e) this.f7986a, cVar));
    }

    public void setIndicatorDirection(int i10) {
        ((e) this.f7986a).f13385j = i10;
        invalidate();
    }

    public void setIndicatorInset(int i10) {
        S s8 = this.f7986a;
        if (((e) s8).f13384i != i10) {
            ((e) s8).f13384i = i10;
            invalidate();
        }
    }

    public void setIndicatorSize(int i10) {
        int iMax = Math.max(i10, getTrackThickness() * 2);
        S s8 = this.f7986a;
        if (((e) s8).f13383h != iMax) {
            ((e) s8).f13383h = iMax;
            ((e) s8).e();
            requestLayout();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.a
    public void setTrackThickness(int i10) {
        super.setTrackThickness(i10);
        ((e) this.f7986a).e();
    }

    public CircularProgressIndicator(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, f7984p);
        s();
    }
}
