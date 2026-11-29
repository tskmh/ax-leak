package be;

import java.util.Set;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Set f3975a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f3976c;

    public j(o oVar, Set set, u uVar) {
        this.f3976c = oVar;
        this.f3975a = set;
        this.b = uVar;
    }

    @Override // be.l
    public final void a(ZipFile zipFile, Set set) {
        this.f3975a.addAll(o.a(this.f3976c, set, this.b, zipFile));
    }
}
