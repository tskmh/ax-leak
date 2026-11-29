package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class bg implements ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p9 f6462a;
    public static final p9 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p9 f6463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p9 f6464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p9 f6465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p9 f6466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p9 f6467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p9 f6468h;

    static {
        j9 j9VarB = new j9(e9.a("com.google.android.gms.measurement")).a().b();
        j9VarB.d("measurement.rb.attribution.ad_campaign_info", true);
        j9VarB.d("measurement.rb.attribution.service.bundle_on_backgrounded", true);
        f6462a = j9VarB.d("measurement.rb.attribution.client2", true);
        b = j9VarB.d("measurement.rb.attribution.followup1.service", false);
        j9VarB.d("measurement.rb.attribution.client.get_trigger_uris_async", true);
        f6463c = j9VarB.d("measurement.rb.attribution.service.trigger_uris_high_priority", true);
        j9VarB.d("measurement.rb.attribution.index_out_of_bounds_fix", true);
        f6464d = j9VarB.d("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true);
        f6465e = j9VarB.d("measurement.rb.attribution.retry_disposition", false);
        f6466f = j9VarB.d("measurement.rb.attribution.service", true);
        f6467g = j9VarB.d("measurement.rb.attribution.enable_trigger_redaction", true);
        f6468h = j9VarB.d("measurement.rb.attribution.uuid_generation", true);
        j9VarB.c("measurement.id.rb.attribution.retry_disposition", 0L);
        j9VarB.d("measurement.rb.attribution.improved_retry", true);
    }

    @Override // com.google.android.gms.internal.measurement.ag
    public final boolean c() {
        return ((Boolean) f6466f.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ag
    public final boolean d() {
        return ((Boolean) f6468h.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ag
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.ag
    public final boolean zzb() {
        return ((Boolean) f6462a.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ag
    public final boolean zzc() {
        return ((Boolean) b.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ag
    public final boolean zzd() {
        return ((Boolean) f6463c.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ag
    public final boolean zze() {
        return ((Boolean) f6464d.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ag
    public final boolean zzf() {
        return ((Boolean) f6465e.d()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ag
    public final boolean zzh() {
        return ((Boolean) f6467g.d()).booleanValue();
    }
}
