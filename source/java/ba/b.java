package ba;

import k9.d;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class b {
    public static final d A;
    public static final d B;
    public static final d C;
    public static final d[] D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f3803a;
    public static final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f3804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f3805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f3806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f3807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f3808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f3809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f3810i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f3811j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f3812k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f3813l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f3814m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f3815n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f3816o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f3817p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f3818q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final d f3819r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f3820s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f3821t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final d f3822u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final d f3823v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final d f3824w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final d f3825x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final d f3826y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final d f3827z;

    static {
        d dVar = new d("cancel_target_direct_transfer", 1L);
        f3803a = dVar;
        d dVar2 = new d("delete_credential", 1L);
        b = dVar2;
        d dVar3 = new d("delete_device_public_key", 1L);
        f3804c = dVar3;
        d dVar4 = new d("get_or_generate_device_public_key", 1L);
        f3805d = dVar4;
        d dVar5 = new d("get_passkeys", 1L);
        f3806e = dVar5;
        d dVar6 = new d("update_passkey", 1L);
        f3807f = dVar6;
        d dVar7 = new d("is_user_verifying_platform_authenticator_available_for_credential", 1L);
        f3808g = dVar7;
        d dVar8 = new d("is_user_verifying_platform_authenticator_available", 1L);
        f3809h = dVar8;
        d dVar9 = new d("privileged_api_list_credentials", 2L);
        f3810i = dVar9;
        d dVar10 = new d("start_target_direct_transfer", 1L);
        f3811j = dVar10;
        d dVar11 = new d("first_party_api_get_link_info", 1L);
        f3812k = dVar11;
        d dVar12 = new d("zero_party_api_register", 3L);
        f3813l = dVar12;
        d dVar13 = new d("zero_party_api_sign", 3L);
        f3814m = dVar13;
        d dVar14 = new d("zero_party_api_list_discoverable_credentials", 2L);
        f3815n = dVar14;
        d dVar15 = new d("zero_party_api_authenticate_passkey", 3L);
        f3816o = dVar15;
        d dVar16 = new d("zero_party_api_register_passkey", 1L);
        f3817p = dVar16;
        d dVar17 = new d("zero_party_api_register_passkey_with_sync_account", 1L);
        f3818q = dVar17;
        d dVar18 = new d("zero_party_api_get_hybrid_client_registration_pending_intent", 1L);
        f3819r = dVar18;
        d dVar19 = new d("zero_party_api_get_hybrid_client_sign_pending_intent", 1L);
        f3820s = dVar19;
        d dVar20 = new d("get_browser_hybrid_client_sign_pending_intent", 1L);
        f3821t = dVar20;
        d dVar21 = new d("get_browser_hybrid_client_registration_pending_intent", 1L);
        f3822u = dVar21;
        d dVar22 = new d("privileged_authenticate_passkey", 2L);
        f3823v = dVar22;
        d dVar23 = new d("privileged_register_passkey_with_sync_account", 1L);
        f3824w = dVar23;
        d dVar24 = new d("zero_party_api_get_privileged_hybrid_client_registration_pending_intent", 1L);
        f3825x = dVar24;
        d dVar25 = new d("zero_party_api_get_privileged_hybrid_client_sign_pending_intent", 1L);
        f3826y = dVar25;
        d dVar26 = new d("zero_party_api_get_fido_security_key_only_sign_pending_intent", 1L);
        f3827z = dVar26;
        d dVar27 = new d("zero_party_api_get_fido_security_key_only_registration_pending_intent", 1L);
        A = dVar27;
        d dVar28 = new d("zero_party_api_get_privileged_fido_security_key_only_sign_pending_intent", 1L);
        B = dVar28;
        d dVar29 = new d("zero_party_api_get_privileged_fido_security_key_only_registration_pending_intent", 1L);
        C = dVar29;
        D = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12, dVar13, dVar14, dVar15, dVar16, dVar17, dVar18, dVar19, dVar20, dVar21, dVar22, dVar23, dVar24, dVar25, dVar26, dVar27, dVar28, dVar29};
    }
}
