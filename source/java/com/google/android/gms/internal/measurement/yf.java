package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class yf implements xf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p9 f6966a;
    public static final p9 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p9 f6967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p9 f6968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p9 f6969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p9 f6970f;

    static {
        j9 j9VarB = new j9(e9.a("com.google.android.gms.measurement")).a().b();
        f6966a = j9VarB.d("measurement.test.boolean_flag", false);
        b = j9VarB.c("measurement.test.cached_long_flag", -1L);
        f6967c = j9VarB.e("measurement.test.double_flag", -3.0d);
        f6968d = j9VarB.c("measurement.test.int_flag", -2L);
        f6969e = j9VarB.c("measurement.test.long_flag", -1L);
        f6970f = j9VarB.f("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.xf
    public final boolean zza() {
        return ((Boolean) f6966a.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.xf
    public final long zzb() {
        return ((Long) b.d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.xf
    public final double zzc() {
        return ((Double) f6967c.d()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.xf
    public final long zzd() {
        return ((Long) f6968d.d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.xf
    public final long zze() {
        return ((Long) f6969e.d()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.xf
    public final String zzf() {
        return (String) f6970f.d();
    }
}
