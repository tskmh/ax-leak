package sw;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f32003a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f32004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<?> f32005d;

    public o(Class<?> cls, Object obj, Method method, List<?> list) {
        this.f32003a = cls;
        this.b = obj;
        this.f32004c = method;
        this.f32005d = Collections.unmodifiableList(list);
    }

    public Method a() {
        return this.f32004c;
    }

    public Class<?> b() {
        return this.f32003a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f32003a.getName(), this.f32004c.getName(), this.f32005d);
    }
}
