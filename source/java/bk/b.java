package bk;

import bh.u0;
import dj.g;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class b {
    public void a() {
        g.b().q("Android-AppRouter-RouteHandledByLua");
    }

    public void b() {
        g.b().q("Android-AppRouter-RouteHandledNatively");
    }

    public void c(String str, String str2) {
        g.b().q("Android-AppRouter-ErrorIncorrectParamName");
        u0.f("appRouter", "incorrectParamName", "Event:" + str + ". URL:" + str2);
    }

    public void d(String str, String str2) {
        g.b().q("Android-AppRouter-ErrorIncorrectParamValue");
        u0.f("appRouter", "incorrectParamValue", "Event:" + str + ". URL:" + str2);
    }

    public void e(String str) {
        g.b().q("Android-AppRouter-ErrorInvalidJson");
        u0.f("appRouter", "invalidJson", str);
    }

    public void f(String str, String str2) {
        g.b().q("Android-AppRouter-ErrorNoParamsFoundForEvent");
        u0.f("appRouter", "noParamsFoundForEvent", "Event:" + str + ". URL:" + str2);
    }

    public void g(String str) {
        g.b().q("Android-AppRouter-ErrorNoRoutesParsed");
        u0.f("appRouter", "noRoutesParsed", str);
    }

    public void h() {
        g.b().q("Android-AppRouter-ParseRouteCalled");
    }

    public void i() {
        g.b().q("Android-AppRouter-PostEventWithParams");
    }

    public void j() {
        g.b().q("Android-AppRouter-PostEventWithoutParams");
    }
}
