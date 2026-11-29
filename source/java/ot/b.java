package ot;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class b implements LeadingMarginSpan {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f28563f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public mt.c f28564a;
    public final Paint b = h.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f28565c = h.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f28566d = h.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28567e;

    public b(@NonNull mt.c cVar, int i10) {
        this.f28564a = cVar;
        this.f28567e = i10;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        int iMin;
        int iMax;
        if (z10 && st.c.b(i15, charSequence, this)) {
            this.b.set(paint);
            this.f28564a.g(this.b);
            int iSave = canvas.save();
            try {
                int iJ = this.f28564a.j();
                int iL = this.f28564a.l((int) ((this.b.descent() - this.b.ascent()) + 0.5f));
                int i17 = (iJ - iL) / 2;
                if (f28563f) {
                    int width = i11 < 0 ? i10 - (layout.getWidth() - (iJ * this.f28567e)) : (iJ * this.f28567e) - i10;
                    int i18 = i10 + (i17 * i11);
                    int i19 = (i11 * iL) + i18;
                    int i20 = i11 * width;
                    iMin = Math.min(i18, i19) + i20;
                    iMax = Math.max(i18, i19) + i20;
                } else {
                    if (i11 <= 0) {
                        i10 -= iJ;
                    }
                    iMin = i10 + i17;
                    iMax = iMin + iL;
                }
                int iDescent = (i13 + ((int) (((this.b.descent() + this.b.ascent()) / 2.0f) + 0.5f))) - (iL / 2);
                int i21 = iL + iDescent;
                int i22 = this.f28567e;
                if (i22 == 0 || i22 == 1) {
                    this.f28565c.set(iMin, iDescent, iMax, i21);
                    this.b.setStyle(this.f28567e == 0 ? Paint.Style.FILL : Paint.Style.STROKE);
                    canvas.drawOval(this.f28565c, this.b);
                } else {
                    this.f28566d.set(iMin, iDescent, iMax, i21);
                    this.b.setStyle(Paint.Style.FILL);
                    canvas.drawRect(this.f28566d, this.b);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z10) {
        return this.f28564a.j();
    }
}
