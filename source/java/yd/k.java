package yd;

import android.os.Bundle;
import zd.t;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class k extends zd.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zd.i f37762a;
    public final tb.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f37763c;

    public k(m mVar, zd.i iVar, tb.k kVar) {
        this.f37763c = mVar;
        this.f37762a = iVar;
        this.b = kVar;
    }

    @Override // zd.h
    public void l(Bundle bundle) {
        t tVar = this.f37763c.f37765a;
        if (tVar != null) {
            tVar.u(this.b);
        }
        this.f37762a.c("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
