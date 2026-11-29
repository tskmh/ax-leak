package be;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class i implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f3972a;
    public final /* synthetic */ Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f3973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f3974d;

    public i(o oVar, u uVar, Set set, AtomicBoolean atomicBoolean) {
        this.f3974d = oVar;
        this.f3972a = uVar;
        this.b = set;
        this.f3973c = atomicBoolean;
    }

    @Override // be.l
    public final void a(ZipFile zipFile, Set set) {
        this.f3974d.f(this.f3972a, set, new h(this));
    }
}
