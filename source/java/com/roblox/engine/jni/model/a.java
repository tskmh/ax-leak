package com.roblox.engine.jni.model;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class a extends PlatformParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9688a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9690d;

    public a(PlatformParams platformParams) {
        copy(platformParams);
    }

    public final void a(a aVar) {
        this.f9688a = aVar.f9688a;
        this.b = aVar.b;
        this.f9689c = aVar.f9689c;
        this.f9690d = aVar.f9690d;
    }

    @Override // com.roblox.engine.jni.model.PlatformParams
    public void copy(PlatformParams platformParams) {
        super.copy(platformParams);
        if (platformParams instanceof a) {
            a((a) platformParams);
        }
    }
}
