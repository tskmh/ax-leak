package mw;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f24893a;
    public final ThreadMode b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f24894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f24895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f24896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f24897f;

    public l(Method method, Class<?> cls, ThreadMode threadMode, int i10, boolean z10) {
        this.f24893a = method;
        this.b = threadMode;
        this.f24894c = cls;
        this.f24895d = i10;
        this.f24896e = z10;
    }

    public final synchronized void a() {
        if (this.f24897f == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f24893a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f24893a.getName());
            sb2.append('(');
            sb2.append(this.f24894c.getName());
            this.f24897f = sb2.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        a();
        l lVar = (l) obj;
        lVar.a();
        return this.f24897f.equals(lVar.f24897f);
    }

    public int hashCode() {
        return this.f24893a.hashCode();
    }
}
