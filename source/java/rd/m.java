package rd;

import java.util.Date;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class m extends e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f30695a;
    public Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f30696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Date f30697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f30698e;

    @Override // rd.e.a
    public final e a() {
        return new o(this.f30695a, this.b, this.f30696c, this.f30697d, this.f30698e, null);
    }

    @Override // rd.e.a
    public final e.a b(Integer num) {
        this.b = num;
        return this;
    }

    @Override // rd.e.a
    public final e.a c(Integer num) {
        this.f30696c = num;
        return this;
    }

    @Override // rd.e.a
    public final e.a d(String str) {
        this.f30698e = str;
        return this;
    }

    @Override // rd.e.a
    public final e.a e(Date date) {
        this.f30697d = date;
        return this;
    }

    @Override // rd.e.a
    public final e.a f(Integer num) {
        this.f30695a = num;
        return this;
    }
}
