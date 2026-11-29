package mw;

import android.os.Looper;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f24846q = "EventBus";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile c f24847r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f24848s = new d();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Map<Class<?>, List<Class<?>>> f24849t = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, CopyOnWriteArrayList<n>> f24850a;
    public final Map<Object, List<Class<?>>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<Class<?>, Object> f24851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThreadLocal<C0490c> f24852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f24853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final mw.b f24854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final mw.a f24855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f24856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ExecutorService f24857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f24858j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f24859k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f24860l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f24861m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f24862n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f24863o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f24864p;

    public class a extends ThreadLocal<C0490c> {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0490c initialValue() {
            return new C0490c();
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24866a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f24866a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24866a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24866a[ThreadMode.BACKGROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24866a[ThreadMode.ASYNC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: mw.c$c, reason: collision with other inner class name */
    public static final class C0490c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Object> f24867a = new ArrayList();
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f24868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public n f24869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f24870e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f24871f;
    }

    public c() {
        this(f24848s);
    }

    public static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    public static d b() {
        return new d();
    }

    public static c d() {
        if (f24847r == null) {
            synchronized (c.class) {
                try {
                    if (f24847r == null) {
                        f24847r = new c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f24847r;
    }

    public static List<Class<?>> i(Class<?> cls) {
        List<Class<?>> arrayList;
        Map<Class<?>, List<Class<?>>> map = f24849t;
        synchronized (map) {
            try {
                arrayList = map.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        a(arrayList, superclass.getInterfaces());
                    }
                    f24849t.put(cls, arrayList);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    public final void c(n nVar, Object obj) {
        if (obj != null) {
            m(nVar, obj, Looper.getMainLooper() == Looper.myLooper());
        }
    }

    public ExecutorService e() {
        return this.f24857i;
    }

    public final void f(n nVar, Object obj, Throwable th2) {
        if (!(obj instanceof k)) {
            if (this.f24858j) {
                throw new e("Invoking subscriber failed", th2);
            }
            if (this.f24859k) {
                Log.e(f24846q, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + nVar.f24908a.getClass(), th2);
            }
            if (this.f24861m) {
                j(new k(this, th2, obj, nVar.f24908a));
                return;
            }
            return;
        }
        if (this.f24859k) {
            Log.e(f24846q, "SubscriberExceptionEvent subscriber " + nVar.f24908a.getClass() + " threw an exception", th2);
            k kVar = (k) obj;
            Log.e(f24846q, "Initial event " + kVar.f24891c + " caused exception in " + kVar.f24892d, kVar.b);
        }
    }

    public void g(h hVar) {
        Object obj = hVar.f24887a;
        n nVar = hVar.b;
        h.b(hVar);
        if (nVar.f24909c) {
            h(nVar, obj);
        }
    }

    public void h(n nVar, Object obj) {
        try {
            nVar.b.f24893a.invoke(nVar.f24908a, obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Unexpected exception", e10);
        } catch (InvocationTargetException e11) {
            f(nVar, obj, e11.getCause());
        }
    }

    public void j(Object obj) {
        C0490c c0490c = this.f24852d.get();
        List<Object> list = c0490c.f24867a;
        list.add(obj);
        if (c0490c.b) {
            return;
        }
        c0490c.f24868c = Looper.getMainLooper() == Looper.myLooper();
        c0490c.b = true;
        if (c0490c.f24871f) {
            throw new e("Internal error. Abort state was not reset");
        }
        while (!list.isEmpty()) {
            try {
                k(list.remove(0), c0490c);
            } catch (Throwable th2) {
                c0490c.b = false;
                c0490c.f24868c = false;
                throw th2;
            }
        }
        c0490c.b = false;
        c0490c.f24868c = false;
    }

    public final void k(Object obj, C0490c c0490c) {
        boolean zL;
        Class<?> cls = obj.getClass();
        if (this.f24863o) {
            List<Class<?>> listI = i(cls);
            int size = listI.size();
            zL = false;
            for (int i10 = 0; i10 < size; i10++) {
                zL |= l(obj, c0490c, listI.get(i10));
            }
        } else {
            zL = l(obj, c0490c, cls);
        }
        if (zL) {
            return;
        }
        if (this.f24860l) {
            Log.d(f24846q, "No subscribers registered for event " + cls);
        }
        if (!this.f24862n || cls == g.class || cls == k.class) {
            return;
        }
        j(new g(this, obj));
    }

    public final boolean l(Object obj, C0490c c0490c, Class<?> cls) {
        CopyOnWriteArrayList<n> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f24850a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (n nVar : copyOnWriteArrayList) {
            c0490c.f24870e = obj;
            c0490c.f24869d = nVar;
            try {
                m(nVar, obj, c0490c.f24868c);
                boolean z10 = c0490c.f24871f;
                c0490c.f24870e = null;
                c0490c.f24869d = null;
                c0490c.f24871f = false;
                if (z10) {
                    return true;
                }
            } catch (Throwable th2) {
                c0490c.f24870e = null;
                c0490c.f24869d = null;
                c0490c.f24871f = false;
                throw th2;
            }
        }
        return true;
    }

    public final void m(n nVar, Object obj, boolean z10) {
        int i10 = b.f24866a[nVar.b.b.ordinal()];
        if (i10 == 1) {
            h(nVar, obj);
            return;
        }
        if (i10 == 2) {
            if (z10) {
                h(nVar, obj);
                return;
            } else {
                this.f24853e.a(nVar, obj);
                return;
            }
        }
        if (i10 == 3) {
            if (z10) {
                this.f24854f.a(nVar, obj);
                return;
            } else {
                h(nVar, obj);
                return;
            }
        }
        if (i10 == 4) {
            this.f24855g.a(nVar, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + nVar.b.b);
    }

    public void n(Object obj) {
        List<l> listA = this.f24856h.a(obj.getClass());
        synchronized (this) {
            try {
                Iterator<l> it = listA.iterator();
                while (it.hasNext()) {
                    o(obj, it.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void o(Object obj, l lVar) {
        Class<?> cls = lVar.f24894c;
        n nVar = new n(obj, lVar);
        CopyOnWriteArrayList<n> copyOnWriteArrayList = this.f24850a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f24850a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(nVar)) {
            throw new e("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i10 = 0; i10 <= size; i10++) {
            if (i10 == size || lVar.f24895d > copyOnWriteArrayList.get(i10).b.f24895d) {
                copyOnWriteArrayList.add(i10, nVar);
                break;
            }
        }
        List<Class<?>> arrayList = this.b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (lVar.f24896e) {
            if (!this.f24863o) {
                c(nVar, this.f24851c.get(cls));
                return;
            }
            for (Map.Entry<Class<?>, Object> entry : this.f24851c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    c(nVar, entry.getValue());
                }
            }
        }
    }

    public synchronized void p(Object obj) {
        try {
            List<Class<?>> list = this.b.get(obj);
            if (list != null) {
                Iterator<Class<?>> it = list.iterator();
                while (it.hasNext()) {
                    q(obj, it.next());
                }
                this.b.remove(obj);
            } else {
                Log.w(f24846q, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void q(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<n> copyOnWriteArrayList = this.f24850a.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i10 = 0;
            while (i10 < size) {
                n nVar = copyOnWriteArrayList.get(i10);
                if (nVar.f24908a == obj) {
                    nVar.f24909c = false;
                    copyOnWriteArrayList.remove(i10);
                    i10--;
                    size--;
                }
                i10++;
            }
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f24864p + ", eventInheritance=" + this.f24863o + "]";
    }

    public c(d dVar) {
        this.f24852d = new a();
        this.f24850a = new HashMap();
        this.b = new HashMap();
        this.f24851c = new ConcurrentHashMap();
        this.f24853e = new f(this, Looper.getMainLooper(), 10);
        this.f24854f = new mw.b(this);
        this.f24855g = new mw.a(this);
        List<nw.b> list = dVar.f24881j;
        this.f24864p = list != null ? list.size() : 0;
        this.f24856h = new m(dVar.f24881j, dVar.f24879h, dVar.f24878g);
        this.f24859k = dVar.f24873a;
        this.f24860l = dVar.b;
        this.f24861m = dVar.f24874c;
        this.f24862n = dVar.f24875d;
        this.f24858j = dVar.f24876e;
        this.f24863o = dVar.f24877f;
        this.f24857i = dVar.f24880i;
    }
}
