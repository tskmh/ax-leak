package m7;

import java.util.List;
import o7.q;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<q> f22990a;
    public final char b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f22991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f22992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f22993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f22994f;

    public d(List<q> list, char c10, double d10, double d11, String str, String str2) {
        this.f22990a = list;
        this.b = c10;
        this.f22991c = d10;
        this.f22992d = d11;
        this.f22993e = str;
        this.f22994f = str2;
    }

    public static int c(char c10, String str, String str2) {
        return (((c10 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List<q> a() {
        return this.f22990a;
    }

    public double b() {
        return this.f22992d;
    }

    public int hashCode() {
        return c(this.b, this.f22994f, this.f22993e);
    }
}
