package ed;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import bd.o;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import jc.k;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class e extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13385j;

    public e(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, jc.b.f20320f);
    }

    public e(@NonNull Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, CircularProgressIndicator.f7984p);
    }

    public e(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(jc.d.f20362e0);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(jc.d.f20360d0);
        TypedArray typedArrayI = o.i(context, attributeSet, k.f20539e1, i10, i11, new int[0]);
        this.f13383h = Math.max(fd.c.c(context, typedArrayI, k.f20566h1, dimensionPixelSize), this.f13358a * 2);
        this.f13384i = fd.c.c(context, typedArrayI, k.f20557g1, dimensionPixelSize2);
        this.f13385j = typedArrayI.getInt(k.f20548f1, 0);
        typedArrayI.recycle();
        e();
    }
}
