package ob;

import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class ye {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28046a;
    public final com.google.android.gms.internal.measurement.c7 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f28048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final eb f28049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f28050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f28051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f28052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28053i;

    public /* synthetic */ ye(long j10, com.google.android.gms.internal.measurement.c7 c7Var, String str, Map map, eb ebVar, long j11, long j12, long j13, int i10, byte[] bArr) {
        this.f28046a = j10;
        this.b = c7Var;
        this.f28047c = str;
        this.f28048d = map;
        this.f28049e = ebVar;
        this.f28050f = j11;
        this.f28051g = j12;
        this.f28052h = j13;
        this.f28053i = i10;
    }

    public final he a() {
        return new he(this.f28047c, this.f28048d, this.f28049e, null);
    }

    public final ae b() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f28048d.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        long j10 = this.f28046a;
        com.google.android.gms.internal.measurement.c7 c7Var = this.b;
        String str = this.f28047c;
        eb ebVar = this.f28049e;
        return new ae(j10, c7Var.d(), str, bundle, ebVar.zza(), this.f28051g, BuildConfig.FLAVOR);
    }

    public final long c() {
        return this.f28046a;
    }

    public final com.google.android.gms.internal.measurement.c7 d() {
        return this.b;
    }

    public final String e() {
        return this.f28047c;
    }

    public final eb f() {
        return this.f28049e;
    }

    public final long g() {
        return this.f28050f;
    }

    public final long h() {
        return this.f28052h;
    }

    public final int i() {
        return this.f28053i;
    }
}
