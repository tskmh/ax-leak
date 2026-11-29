package ph;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f29198a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f29199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f29200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f29201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f29202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f29203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f29204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f29205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f29206j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f29207k;

    public interface a {
        void a(String str);

        void b(String str);

        void c(String str);

        void d(String str);

        void e(String str);

        void f(String str);

        void g(String str);

        c read();
    }

    public c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.b = str;
        this.f29199c = str2;
        this.f29200d = str3;
        this.f29201e = str4;
        l(str5);
        this.f29202f = str6;
        this.f29203g = str7;
        this.f29204h = str8;
        this.f29205i = str9;
        this.f29206j = str10;
    }

    public String a() {
        return this.f29200d;
    }

    public String b() {
        return this.f29201e;
    }

    public String c() {
        return this.f29199c;
    }

    public String d() {
        return this.f29203g;
    }

    public String e() {
        return this.f29205i;
    }

    public String f() {
        return this.f29206j;
    }

    public String g() {
        return this.f29204h;
    }

    public String h() {
        return this.b;
    }

    public JSONObject i() {
        return this.f29198a;
    }

    public String j() {
        return this.f29198a.toString();
    }

    public String k() {
        return this.f29202f;
    }

    public void l(String str) {
        if (str != null && str.length() >= 2) {
            try {
                this.f29198a = new JSONObject(str);
            } catch (JSONException unused) {
                Log.w("rbx.config", "Settings parse error");
            }
        }
        if (this.f29198a == null) {
            this.f29198a = new JSONObject();
        }
    }

    public void m(String str) {
        this.f29200d = str;
    }

    public void n(String str) {
        this.f29207k = str;
    }

    public void o(String str) {
        this.f29205i = str;
    }

    public void p(String str) {
        this.f29206j = str;
    }

    public void q(String str) {
        this.f29204h = str;
    }

    public void r(String str) {
        this.b = str;
    }

    public void s(String str) {
        this.f29202f = str;
    }
}
