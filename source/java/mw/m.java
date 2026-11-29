package mw;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<Class<?>, List<l>> f24898d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a[] f24899e = new a[4];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<nw.b> f24900a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24901c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<l> f24902a = new ArrayList();
        public final Map<Class, Object> b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map<String, Class> f24903c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final StringBuilder f24904d = new StringBuilder(128);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Class<?> f24905e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Class<?> f24906f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f24907g;

        public boolean a(Method method, Class<?> cls) {
            Object objPut = this.b.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (!b((Method) objPut, cls)) {
                    throw new IllegalStateException();
                }
                this.b.put(cls, this);
            }
            return b(method, cls);
        }

        public final boolean b(Method method, Class<?> cls) {
            this.f24904d.setLength(0);
            this.f24904d.append(method.getName());
            StringBuilder sb2 = this.f24904d;
            sb2.append('>');
            sb2.append(cls.getName());
            String string = this.f24904d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class clsPut = this.f24903c.put(string, declaringClass);
            if (clsPut == null || clsPut.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f24903c.put(string, clsPut);
            return false;
        }

        public void c(Class<?> cls) {
            this.f24906f = cls;
            this.f24905e = cls;
            this.f24907g = false;
        }

        public void d() {
            if (this.f24907g) {
                this.f24906f = null;
                return;
            }
            Class<? super Object> superclass = this.f24906f.getSuperclass();
            this.f24906f = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.")) {
                this.f24906f = null;
            }
        }

        public void e() {
            this.f24902a.clear();
            this.b.clear();
            this.f24903c.clear();
            this.f24904d.setLength(0);
            this.f24905e = null;
            this.f24906f = null;
            this.f24907g = false;
        }
    }

    public m(List<nw.b> list, boolean z10, boolean z11) {
        this.f24900a = list;
        this.b = z10;
        this.f24901c = z11;
    }

    public List<l> a(Class<?> cls) {
        Map<Class<?>, List<l>> map = f24898d;
        List<l> list = map.get(cls);
        if (list != null) {
            return list;
        }
        List<l> listC = this.f24901c ? c(cls) : b(cls);
        if (!listC.isEmpty()) {
            map.put(cls, listC);
            return listC;
        }
        throw new e("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }

    public final List<l> b(Class<?> cls) {
        a aVarG = g();
        aVarG.c(cls);
        while (aVarG.f24906f != null) {
            f(aVarG);
            d(aVarG);
            aVarG.d();
        }
        return e(aVarG);
    }

    public final List<l> c(Class<?> cls) {
        a aVarG = g();
        aVarG.c(cls);
        while (aVarG.f24906f != null) {
            d(aVarG);
            aVarG.d();
        }
        return e(aVarG);
    }

    public final void d(a aVar) {
        Method[] methods;
        try {
            methods = aVar.f24906f.getDeclaredMethods();
        } catch (Throwable unused) {
            methods = aVar.f24906f.getMethods();
            aVar.f24907g = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    j jVar = (j) method.getAnnotation(j.class);
                    if (jVar != null) {
                        Class<?> cls = parameterTypes[0];
                        if (aVar.a(method, cls)) {
                            aVar.f24902a.add(new l(method, cls, jVar.threadMode(), jVar.priority(), jVar.sticky()));
                        }
                    }
                } else if (this.b && method.isAnnotationPresent(j.class)) {
                    throw new e("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.b && method.isAnnotationPresent(j.class)) {
                throw new e((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    public final List<l> e(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f24902a);
        aVar.e();
        synchronized (f24899e) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f24899e;
                    if (aVarArr[i10] == null) {
                        aVarArr[i10] = aVar;
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    public final nw.a f(a aVar) {
        aVar.getClass();
        List<nw.b> list = this.f24900a;
        if (list == null) {
            return null;
        }
        Iterator<nw.b> it = list.iterator();
        while (it.hasNext()) {
            it.next().a(aVar.f24906f);
        }
        return null;
    }

    public final a g() {
        synchronized (f24899e) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f24899e;
                    a aVar = aVarArr[i10];
                    if (aVar != null) {
                        aVarArr[i10] = null;
                        return aVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return new a();
        }
    }
}
