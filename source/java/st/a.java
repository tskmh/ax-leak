package st;

import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public abstract class a {
    public static int a(int i10, int i11) {
        return (i10 & ViewCompat.MEASURED_SIZE_MASK) | (i11 << 24);
    }
}
