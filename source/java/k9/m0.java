package k9;

import android.content.Context;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21308a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21309c;

    public /* synthetic */ m0(String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, byte[] bArr) {
        this.f21308a = str;
        this.b = z10;
        this.f21309c = z13;
    }

    public final boolean a() {
        return this.f21309c;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [android.os.IBinder, z9.a] */
    public final f0 b(Context context) {
        return new f0(this.f21308a, this.b, false, z9.b.u2(context), false, true, false);
    }
}
