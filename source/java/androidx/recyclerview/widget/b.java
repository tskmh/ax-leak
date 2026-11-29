package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class b implements x4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView.h f2681a;

    public b(@NonNull RecyclerView.h hVar) {
        this.f2681a = hVar;
    }

    @Override // x4.b
    public void a(int i10, int i11) {
        this.f2681a.o(i10, i11);
    }

    @Override // x4.b
    public void b(int i10, int i11) {
        this.f2681a.p(i10, i11);
    }

    @Override // x4.b
    @SuppressLint({"UnknownNullness"})
    public void c(int i10, int i11, Object obj) {
        this.f2681a.n(i10, i11, obj);
    }

    @Override // x4.b
    public void d(int i10, int i11) {
        this.f2681a.m(i10, i11);
    }
}
