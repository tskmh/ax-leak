package n0;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class s3<T> implements a3<T> {
    public final AtomicReference<Object> b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f25169a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25170c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25171d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<a3.a<? super T>, b<T>> f25172e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet<b<T>> f25173f = new CopyOnWriteArraySet<>();

    public static abstract class a {
        public static a b(Throwable th2) {
            return new r(th2);
        }

        public abstract Throwable a();
    }

    public static final class b<T> implements Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Object f25174h = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f25175a;
        public final a3.a<? super T> b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReference<Object> f25177d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicBoolean f25176c = new AtomicBoolean(true);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f25178e = f25174h;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f25179f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f25180g = false;

        public b(AtomicReference<Object> atomicReference, Executor executor, a3.a<? super T> aVar) {
            this.f25177d = atomicReference;
            this.f25175a = executor;
            this.b = aVar;
        }

        public void a() {
            this.f25176c.set(false);
        }

        public void b(int i10) {
            synchronized (this) {
                try {
                    if (this.f25176c.get()) {
                        if (i10 <= this.f25179f) {
                            return;
                        }
                        this.f25179f = i10;
                        if (this.f25180g) {
                            return;
                        }
                        this.f25180g = true;
                        try {
                            this.f25175a.execute(this);
                        } catch (Throwable unused) {
                            synchronized (this) {
                                this.f25180g = false;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                try {
                    if (!this.f25176c.get()) {
                        this.f25180g = false;
                        return;
                    }
                    Object obj = this.f25177d.get();
                    int i10 = this.f25179f;
                    while (true) {
                        if (!Objects.equals(this.f25178e, obj)) {
                            this.f25178e = obj;
                            if (obj instanceof a) {
                                this.b.onError(((a) obj).a());
                            } else {
                                this.b.a(obj);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (i10 == this.f25179f || !this.f25176c.get()) {
                                    break;
                                    break;
                                } else {
                                    obj = this.f25177d.get();
                                    i10 = this.f25179f;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    this.f25180g = false;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public s3(Object obj, boolean z10) {
        if (!z10) {
            this.b = new AtomicReference<>(obj);
        } else {
            x2.g.b(obj instanceof Throwable, "Initial errors must be Throwable");
            this.b = new AtomicReference<>(a.b((Throwable) obj));
        }
    }

    public final void a(a3.a<? super T> aVar) {
        b<T> bVarRemove = this.f25172e.remove(aVar);
        if (bVarRemove != null) {
            bVarRemove.a();
            this.f25173f.remove(bVarRemove);
        }
    }

    @Override // n0.a3
    public pe.x<T> b() {
        Object obj = this.b.get();
        return obj instanceof a ? r0.n.n(((a) obj).a()) : r0.n.p(obj);
    }

    @Override // n0.a3
    public void c(Executor executor, a3.a<? super T> aVar) {
        b<T> bVar;
        synchronized (this.f25169a) {
            a(aVar);
            bVar = new b<>(this.b, executor, aVar);
            this.f25172e.put(aVar, bVar);
            this.f25173f.add(bVar);
        }
        bVar.b(0);
    }

    @Override // n0.a3
    public void d(a3.a<? super T> aVar) {
        synchronized (this.f25169a) {
            a(aVar);
        }
    }

    public void f() {
        synchronized (this.f25169a) {
            try {
                Iterator it = new HashSet(this.f25172e.keySet()).iterator();
                while (it.hasNext()) {
                    a((a3.a) it.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void g(T t8) {
        i(t8);
    }

    public void h(Throwable th2) {
        i(a.b(th2));
    }

    public final void i(Object obj) {
        Iterator<b<T>> it;
        int i10;
        synchronized (this.f25169a) {
            try {
                if (Objects.equals(this.b.getAndSet(obj), obj)) {
                    return;
                }
                int i11 = this.f25170c + 1;
                this.f25170c = i11;
                if (this.f25171d) {
                    return;
                }
                this.f25171d = true;
                Iterator<b<T>> it2 = this.f25173f.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        it2.next().b(i11);
                    } else {
                        synchronized (this.f25169a) {
                            try {
                                if (this.f25170c == i11) {
                                    this.f25171d = false;
                                    return;
                                } else {
                                    it = this.f25173f.iterator();
                                    i10 = this.f25170c;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        it2 = it;
                        i11 = i10;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
