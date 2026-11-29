package fb;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class r4 implements q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f15873a;
    public static final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f15874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f15875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f15876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q f15877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final q f15878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final q f15879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final q f15880i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final q f15881j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final q f15882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final q f15883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final q f15884m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final q f15885n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final q f15886o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final q f15887p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final q f15888q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final q f15889r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final q f15890s;

    static {
        y yVarD = new y("com.google.android.gms.fido").e(h1.m("FIDO")).d();
        f15873a = yVarD.c("Passkeys__check_all_keys", false);
        b = yVarD.c("Passkeys__check_sync_status", true);
        f15874c = yVarD.c("Passkeys__client_data_hash_override_for_security_keys", false);
        f15875d = yVarD.c("Passkeys__direct_assetlinks", false);
        f15876e = yVarD.a("Passkeys__direct_assetlinks_cache_seconds", 604800L);
        f15877f = yVarD.b("Passkeys__direct_assetlinks_rpids", "*");
        f15878g = yVarD.c("Passkeys__dispatch_prf_via_credman", true);
        f15879h = yVarD.b("Passkeys__help_center_url", "https://support.google.com/accounts/answer/6208650");
        f15880i = yVarD.c("Passkeys__hide_consent_page_in_registration_enabled", false);
        f15881j = yVarD.c("Passkeys__ignore_stop_during_hybrid_request", false);
        f15882k = yVarD.c("Passkeys__json_for_parcelables", false);
        f15883l = yVarD.c("Passkeys__passkey_entries_use_gpm_icon", false);
        f15884m = yVarD.c("Passkeys__reencrypt_passkey", false);
        f15885n = yVarD.c("Passkeys__return_cryptauth_status", false);
        f15886o = yVarD.c("Passkeys__set_key_version", true);
        f15887p = yVarD.a("Passkeys__should_show_welcome_fragment", -1L);
        f15888q = yVarD.c("Passkeys__skip_consent_after_retrieval", false);
        f15889r = yVarD.c("Passkeys__skip_consent_screen", false);
        f15890s = yVarD.c("Passkeys__use_result_receiver", false);
    }

    @Override // fb.q4
    public final boolean zza() {
        return ((Boolean) f15882k.zza()).booleanValue();
    }
}
