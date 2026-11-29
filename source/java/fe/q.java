package fe;

import ce.i0;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class q implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f16000a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f16001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f16002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f16003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f16004f;

    public q(a aVar, List list, List list2, long j10, boolean z10, List list3) {
        this.f16004f = aVar;
        this.f16000a = list;
        this.b = list2;
        this.f16001c = j10;
        this.f16002d = z10;
        this.f16003e = list3;
    }

    @Override // ce.i0
    public final void a(int i10) {
        this.f16004f.w(6, i10, null, null, null, null, null);
    }

    @Override // ce.i0
    public final void zza() {
        this.f16004f.v(this.f16000a, this.b, this.f16001c);
    }

    @Override // ce.i0
    public final void zzc() {
        if (this.f16002d) {
            return;
        }
        this.f16004f.t(this.f16003e, this.f16000a, this.b, this.f16001c, true);
    }
}
