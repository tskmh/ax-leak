package ye;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f37830c = Logger.getLogger(l.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f37831d = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConcurrentMap<String, re.m<?>> f37832a = new ConcurrentHashMap();
    public ConcurrentMap<String, Boolean> b = new ConcurrentHashMap();

    public static l d() {
        return f37831d;
    }

    public <P> re.m<P> a(String str, Class<P> cls) throws GeneralSecurityException {
        re.m<P> mVar = (re.m<P>) b(str);
        if (mVar.a().equals(cls)) {
            return mVar;
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + mVar.getClass() + ", which only supports: " + mVar.a());
    }

    public final synchronized re.m<?> b(String str) {
        if (!this.f37832a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return this.f37832a.get(str);
    }

    public re.m<?> c(String str) {
        return b(str);
    }

    public final synchronized void e(re.m<?> mVar, boolean z10, boolean z11) {
        try {
            String strC = mVar.c();
            if (z11 && this.b.containsKey(strC) && !this.b.get(strC).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type " + strC);
            }
            re.m<?> mVar2 = this.f37832a.get(strC);
            if (mVar2 != null && !mVar2.getClass().equals(mVar.getClass())) {
                f37830c.warning("Attempted overwrite of a registered key manager for key type " + strC);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strC, mVar2.getClass().getName(), mVar.getClass().getName()));
            }
            if (z10) {
                this.f37832a.put(strC, mVar);
            } else {
                this.f37832a.putIfAbsent(strC, mVar);
            }
            this.b.put(strC, Boolean.valueOf(z11));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean f(String str) {
        return this.b.get(str).booleanValue();
    }

    public synchronized <P> void g(re.m<P> mVar, boolean z10) {
        h(mVar, we.b.EnumC0738b.f35779a, z10);
    }

    public synchronized <P> void h(re.m<P> mVar, we.b.EnumC0738b enumC0738b, boolean z10) {
        if (!enumC0738b.a()) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        e(mVar, false, z10);
    }
}
