package yh;

import bh.b1;
import org.json.JSONObject;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37905a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f37906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f37907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37908e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37909f;

    public g(String str) {
        this.f37905a = str;
    }

    public static g a(String str, String str2) {
        g gVar = new g(str);
        gVar.g(str2);
        return gVar;
    }

    public static g b(String str) {
        g gVar = new g(str);
        gVar.f37908e = true;
        return gVar;
    }

    public static String c(long j10) {
        if (j10 == -1) {
            return b1.B0();
        }
        return b1.g() + "users/" + j10 + "/profile/";
    }

    public String d() {
        return this.f37906c;
    }

    public JSONObject e() {
        return this.f37907d;
    }

    public boolean f() {
        return this.f37909f;
    }

    public void g(String str) {
        this.f37906c = str;
    }

    public void h(JSONObject jSONObject) {
        this.f37907d = jSONObject;
    }

    public void i(String str) {
        this.b = str;
    }

    public void j(boolean z10) {
        this.f37909f = z10;
    }
}
