package mi;

import mv.d0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d0 f23300a;
    public int b = 5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23301c = 5;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f23302a = new k();
    }

    public static k a() {
        return a.f23302a;
    }

    public d0 b() {
        if (this.f23300a == null) {
            this.f23300a = new dl.c(null, this.b, this.f23301c, cl.g.e()).a();
        }
        return this.f23300a;
    }
}
