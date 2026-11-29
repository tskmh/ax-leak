package o9;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class h extends p9.a {

    @NonNull
    public static final Parcelable.Creator<h> CREATOR = new o1();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Scope[] f26996t = new Scope[0];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final k9.d[] f26997u = new k9.d[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f26999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f27000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f27001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IBinder f27002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Scope[] f27003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bundle f27004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Account f27005m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public k9.d[] f27006n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public k9.d[] f27007o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f27008p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f27009q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f27010r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f27011s;

    public h(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, k9.d[] dVarArr, k9.d[] dVarArr2, boolean z10, int i13, boolean z11, String str2) {
        scopeArr = scopeArr == null ? f26996t : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        dVarArr = dVarArr == null ? f26997u : dVarArr;
        dVarArr2 = dVarArr2 == null ? f26997u : dVarArr2;
        this.f26998f = i10;
        this.f26999g = i11;
        this.f27000h = i12;
        if ("com.google.android.gms".equals(str)) {
            this.f27001i = "com.google.android.gms";
        } else {
            this.f27001i = str;
        }
        if (i10 < 2) {
            this.f27005m = iBinder != null ? a.t2(l.a.s2(iBinder)) : null;
        } else {
            this.f27002j = iBinder;
            this.f27005m = account;
        }
        this.f27003k = scopeArr;
        this.f27004l = bundle;
        this.f27006n = dVarArr;
        this.f27007o = dVarArr2;
        this.f27008p = z10;
        this.f27009q = i13;
        this.f27010r = z11;
        this.f27011s = str2;
    }

    public String A3() {
        return this.f27011s;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        o1.a(this, parcel, i10);
    }
}
