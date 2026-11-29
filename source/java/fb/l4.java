package fb;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class l4 implements k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f15798a;
    public static final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f15799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f15800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f15801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q f15802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final q f15803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final q f15804h;

    static {
        y yVarD = new y("com.google.android.gms.fido").e(h1.m("FIDO")).d();
        f15798a = yVarD.c("Fido2Ctap2Support__disable_transport_comparator", true);
        b = yVarD.c("Fido2Ctap2Support__enable_cancelling_requests", true);
        f15799c = yVarD.c("Fido2Ctap2Support__enable_flow_separation_refactor", false);
        f15800d = yVarD.c("Fido2Ctap2Support__nfc_activity_destroyed_check", true);
        f15801e = yVarD.c("Fido2Ctap2Support__remove_this_device_for_assertions", false);
        f15802f = yVarD.c("Fido2Ctap2Support__skip_usb_permission_dialog", false);
        f15803g = yVarD.c("Fido2Ctap2Support__transport_controller_refactor", false);
        f15804h = yVarD.c("Fido2Ctap2Support__update_user_cancel_response", false);
    }

    @Override // fb.k4
    public final boolean zza() {
        return ((Boolean) f15799c.zza()).booleanValue();
    }
}
