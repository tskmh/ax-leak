package hf;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import o9.q;
import o9.s;
import o9.v;
import v9.o;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18236a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f18239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f18240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f18241g;

    public k(@NonNull String str, @NonNull String str2, String str3, String str4, String str5, String str6, String str7) {
        s.q(!o.a(str), "ApplicationId must be set.");
        this.b = str;
        this.f18236a = str2;
        this.f18237c = str3;
        this.f18238d = str4;
        this.f18239e = str5;
        this.f18240f = str6;
        this.f18241g = str7;
    }

    public static k a(@NonNull Context context) {
        v vVar = new v(context);
        String strA = vVar.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new k(strA, vVar.a("google_api_key"), vVar.a("firebase_database_url"), vVar.a("ga_trackingId"), vVar.a("gcm_defaultSenderId"), vVar.a("google_storage_bucket"), vVar.a("project_id"));
    }

    @NonNull
    public String b() {
        return this.f18236a;
    }

    @NonNull
    public String c() {
        return this.b;
    }

    public String d() {
        return this.f18239e;
    }

    public String e() {
        return this.f18241g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return q.b(this.b, kVar.b) && q.b(this.f18236a, kVar.f18236a) && q.b(this.f18237c, kVar.f18237c) && q.b(this.f18238d, kVar.f18238d) && q.b(this.f18239e, kVar.f18239e) && q.b(this.f18240f, kVar.f18240f) && q.b(this.f18241g, kVar.f18241g);
    }

    public int hashCode() {
        return q.c(this.b, this.f18236a, this.f18237c, this.f18238d, this.f18239e, this.f18240f, this.f18241g);
    }

    public String toString() {
        return q.d(this).a("applicationId", this.b).a("apiKey", this.f18236a).a("databaseUrl", this.f18237c).a("gcmSenderId", this.f18239e).a("storageBucket", this.f18240f).a("projectId", this.f18241g).toString();
    }
}
