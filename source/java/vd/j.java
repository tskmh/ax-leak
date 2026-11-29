package vd;

import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.play.core.integrity.IntegrityTokenRequest;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class j extends ge.u0 {
    public final /* synthetic */ byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Long f34319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Parcelable f34320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tb.k f34321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ IntegrityTokenRequest f34322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f34323g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m mVar, tb.k kVar, byte[] bArr, Long l10, Parcelable parcelable, tb.k kVar2, IntegrityTokenRequest integrityTokenRequest) {
        super(kVar);
        this.b = bArr;
        this.f34319c = l10;
        this.f34320d = parcelable;
        this.f34321e = kVar2;
        this.f34322f = integrityTokenRequest;
        this.f34323g = mVar;
    }

    @Override // ge.u0
    public final void a(Exception exc) {
        if (exc instanceof ge.g) {
            super.a(new a(-9, exc));
        } else {
            super.a(exc);
        }
    }

    @Override // ge.u0
    public final void b() {
        try {
            ((ge.q0) this.f34323g.f34342f.e()).e1(m.a(this.f34323g, this.b, this.f34319c, this.f34320d), new l(this.f34323g, this.f34321e));
        } catch (RemoteException e10) {
            this.f34323g.f34338a.b(e10, "requestIntegrityToken(%s)", this.f34322f);
            this.f34321e.d(new a(-100, e10));
        }
    }
}
