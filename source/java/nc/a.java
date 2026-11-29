package nc;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.d1;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class a extends d1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f25530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f25533f;

    public a(View view) {
        super(0);
        this.f25533f = new int[2];
        this.f25530c = view;
    }

    @Override // androidx.core.view.d1.b
    public void b(@NonNull d1 d1Var) {
        this.f25530c.setTranslationY(0.0f);
    }

    @Override // androidx.core.view.d1.b
    public void c(@NonNull d1 d1Var) {
        this.f25530c.getLocationOnScreen(this.f25533f);
        this.f25531d = this.f25533f[1];
    }

    @Override // androidx.core.view.d1.b
    @NonNull
    public WindowInsetsCompat d(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull List<d1> list) {
        for (d1 d1Var : list) {
            if ((d1Var.d() & WindowInsetsCompat.Type.ime()) != 0) {
                this.f25530c.setTranslationY(kc.a.c(this.f25532e, 0, d1Var.c()));
                break;
            }
        }
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.d1.b
    @NonNull
    public d1.a e(@NonNull d1 d1Var, @NonNull d1.a aVar) {
        this.f25530c.getLocationOnScreen(this.f25533f);
        int i10 = this.f25531d - this.f25533f[1];
        this.f25532e = i10;
        this.f25530c.setTranslationY(i10);
        return aVar;
    }
}
