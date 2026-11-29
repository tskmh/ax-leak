package ob;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import backtraceio.library.services.BacktraceMetrics;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class p6 extends p8 {
    public static final Pair A = new Pair(BuildConfig.FLAVOR, 0L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f27716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f27717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n6 f27718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m6 f27719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m6 f27720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o6 f27721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f27722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f27723j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f27724k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m6 f27725l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k6 f27726m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final o6 f27727n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final l6 f27728o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final k6 f27729p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final m6 f27730q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final m6 f27731r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f27732s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final k6 f27733t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final k6 f27734u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final m6 f27735v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final o6 f27736w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final o6 f27737x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final m6 f27738y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final l6 f27739z;

    public p6(l7 l7Var) {
        super(l7Var);
        this.f27725l = new m6(this, "session_timeout", BacktraceMetrics.defaultTimeIntervalMs);
        this.f27726m = new k6(this, "start_new_session", true);
        this.f27730q = new m6(this, "last_pause_time", 0L);
        this.f27731r = new m6(this, "session_id", 0L);
        this.f27727n = new o6(this, "non_personalized_ads", null);
        this.f27728o = new l6(this, "last_received_uri_timestamps_by_source", null);
        this.f27729p = new k6(this, "allow_remote_dynamite", false);
        this.f27719f = new m6(this, "first_open_time", 0L);
        this.f27720g = new m6(this, "app_install_time", 0L);
        this.f27721h = new o6(this, "app_instance_id", null);
        this.f27733t = new k6(this, "app_backgrounded", false);
        this.f27734u = new k6(this, "deep_link_retrieval_complete", false);
        this.f27735v = new m6(this, "deep_link_retrieval_attempts", 0L);
        this.f27736w = new o6(this, "firebase_feature_rollouts", null);
        this.f27737x = new o6(this, "deferred_attribution_cache", null);
        this.f27738y = new m6(this, "deferred_attribution_cache_timestamp", 0L);
        this.f27739z = new l6(this, "default_event_parameters", null);
    }

    public final boolean A(long j10) {
        return j10 - this.f27725l.a() > this.f27730q.a();
    }

    @Override // ob.p8
    public final boolean i() {
        return true;
    }

    @Override // ob.p8
    public final void j() {
        l7 l7Var = this.f27674a;
        SharedPreferences sharedPreferences = l7Var.d().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f27716c = sharedPreferences;
        boolean z10 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f27732s = z10;
        if (!z10) {
            SharedPreferences.Editor editorEdit = this.f27716c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        l7Var.w();
        this.f27718e = new n6(this, "health_monitor", Math.max(0L, ((Long) e5.f27265d.b(null)).longValue()), null);
    }

    public final Pair o(String str) {
        h();
        if (!w().o(u8.AD_STORAGE)) {
            return new Pair(BuildConfig.FLAVOR, Boolean.FALSE);
        }
        l7 l7Var = this.f27674a;
        long jB = l7Var.e().b();
        String str2 = this.f27722i;
        if (str2 != null && jB < this.f27724k) {
            return new Pair(str2, Boolean.valueOf(this.f27723j));
        }
        this.f27724k = jB + l7Var.w().D(str, e5.b);
        r8.a.b(true);
        try {
            r8.a.C0600a c0600aA = r8.a.a(l7Var.d());
            this.f27722i = BuildConfig.FLAVOR;
            String strA = c0600aA.a();
            if (strA != null) {
                this.f27722i = strA;
            }
            this.f27723j = c0600aA.b();
        } catch (Exception e10) {
            this.f27674a.a().v().b("Unable to get advertising id", e10);
            this.f27722i = BuildConfig.FLAVOR;
        }
        r8.a.b(false);
        return new Pair(this.f27722i, Boolean.valueOf(this.f27723j));
    }

    public final SharedPreferences p() {
        h();
        l();
        o9.s.l(this.f27716c);
        return this.f27716c;
    }

    public final SharedPreferences q() {
        h();
        l();
        if (this.f27717d == null) {
            l7 l7Var = this.f27674a;
            String strValueOf = String.valueOf(l7Var.d().getPackageName());
            z5 z5VarW = l7Var.a().w();
            String strConcat = strValueOf.concat("_preferences");
            z5VarW.b("Default prefs file", strConcat);
            this.f27717d = l7Var.d().getSharedPreferences(strConcat, 0);
        }
        return this.f27717d;
    }

    public final SparseArray r() {
        Bundle bundleA = this.f27728o.a();
        int[] intArray = bundleA.getIntArray("uriSources");
        long[] longArray = bundleA.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            this.f27674a.a().o().a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i10 = 0; i10 < intArray.length; i10++) {
            sparseArray.put(intArray[i10], Long.valueOf(longArray[i10]));
        }
        return sparseArray;
    }

    public final void s(Boolean bool) {
        h();
        SharedPreferences.Editor editorEdit = p().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    public final Boolean t() {
        h();
        if (p().contains("measurement_enabled")) {
            return Boolean.valueOf(p().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    public final a0 u() {
        h();
        return a0.g(p().getString("dma_consent_settings", null));
    }

    public final boolean v(int i10) {
        return v8.u(i10, p().getInt("consent_source", 100));
    }

    public final v8 w() {
        h();
        return v8.f(p().getString("consent_settings", "G1"), p().getInt("consent_source", 100));
    }

    public final boolean x(rd rdVar) {
        h();
        String string = p().getString("stored_tcf_param", BuildConfig.FLAVOR);
        String strA = rdVar.a();
        if (strA.equals(string)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = p().edit();
        editorEdit.putString("stored_tcf_param", strA);
        editorEdit.apply();
        return true;
    }

    public final void y(boolean z10) {
        h();
        this.f27674a.a().w().b("App measurement setting deferred collection", Boolean.valueOf(z10));
        SharedPreferences.Editor editorEdit = p().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z10);
        editorEdit.apply();
    }

    public final boolean z() {
        SharedPreferences sharedPreferences = this.f27716c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }
}
