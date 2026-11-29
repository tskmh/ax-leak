package be;

import java.io.File;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class h implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f3971a;

    public h(i iVar) {
        this.f3971a = iVar;
    }

    @Override // be.m
    public final void a(n nVar, File file, boolean z10) {
        this.f3971a.b.add(file);
        if (z10) {
            return;
        }
        this.f3971a.f3973c.set(false);
    }
}
