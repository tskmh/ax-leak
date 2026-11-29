package mw;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List<h> f24886d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f24887a;
    public n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f24888c;

    public h(Object obj, n nVar) {
        this.f24887a = obj;
        this.b = nVar;
    }

    public static h a(n nVar, Object obj) {
        List<h> list = f24886d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new h(obj, nVar);
                }
                h hVarRemove = list.remove(size - 1);
                hVarRemove.f24887a = obj;
                hVarRemove.b = nVar;
                hVarRemove.f24888c = null;
                return hVarRemove;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void b(h hVar) {
        hVar.f24887a = null;
        hVar.b = null;
        hVar.f24888c = null;
        List<h> list = f24886d;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(hVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
