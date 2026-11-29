package mi;

import java.net.CookiePolicy;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class t implements dl.a {
    public static final Object b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f23329a;

    @Override // dl.a
    public dl.j getInstance() {
        s sVar;
        synchronized (b) {
            try {
                if (this.f23329a == null) {
                    this.f23329a = new s(CookiePolicy.ACCEPT_ALL);
                }
                sVar = this.f23329a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sVar;
    }
}
