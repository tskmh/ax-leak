package hn;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List<h.e> f18461e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<h.e> f18462a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThreadLocal<d> f18463c = new ThreadLocal<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<Object, h<?>> f18464d = new LinkedHashMap();

    public class a implements h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Type f18465a;
        public final /* synthetic */ h b;

        public a(Type type, h hVar) {
            this.f18465a = type;
            this.b = hVar;
        }

        @Override // hn.h.e
        public h<?> create(Type type, Set<? extends Annotation> set, w wVar) {
            if (set.isEmpty() && jn.c.w(this.f18465a, type)) {
                return this.b;
            }
            return null;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<h.e> f18466a = new ArrayList();
        public int b = 0;

        public b a(h.e eVar) {
            if (eVar == null) {
                throw new IllegalArgumentException("factory == null");
            }
            List<h.e> list = this.f18466a;
            int i10 = this.b;
            this.b = i10 + 1;
            list.add(i10, eVar);
            return this;
        }

        public b b(Object obj) {
            if (obj != null) {
                return a(hn.a.c(obj));
            }
            throw new IllegalArgumentException("adapter == null");
        }

        public <T> b c(Type type, h<T> hVar) {
            return a(w.h(type, hVar));
        }

        public w d() {
            return new w(this);
        }
    }

    public static final class c<T> extends h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f18467a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f18468c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public h<T> f18469d;

        public c(Type type, String str, Object obj) {
            this.f18467a = type;
            this.b = str;
            this.f18468c = obj;
        }

        @Override // hn.h
        public T fromJson(m mVar) {
            h<T> hVar = this.f18469d;
            if (hVar != null) {
                return hVar.fromJson(mVar);
            }
            throw new IllegalStateException("JsonAdapter isn't ready");
        }

        @Override // hn.h
        public void toJson(t tVar, T t8) {
            h<T> hVar = this.f18469d;
            if (hVar == null) {
                throw new IllegalStateException("JsonAdapter isn't ready");
            }
            hVar.toJson(tVar, t8);
        }

        public String toString() {
            h<T> hVar = this.f18469d;
            return hVar != null ? hVar.toString() : super.toString();
        }
    }

    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<c<?>> f18470a = new ArrayList();
        public final Deque<c<?>> b = new ArrayDeque();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f18471c;

        public d() {
        }

        public <T> void a(h<T> hVar) {
            this.b.getLast().f18469d = hVar;
        }

        public IllegalArgumentException b(IllegalArgumentException illegalArgumentException) {
            if (!this.f18471c) {
                this.f18471c = true;
                if (this.b.size() != 1 || this.b.getFirst().b != null) {
                    StringBuilder sb2 = new StringBuilder(illegalArgumentException.getMessage());
                    Iterator<c<?>> itDescendingIterator = this.b.descendingIterator();
                    while (itDescendingIterator.hasNext()) {
                        c<?> next = itDescendingIterator.next();
                        sb2.append("\nfor ");
                        sb2.append(next.f18467a);
                        if (next.b != null) {
                            sb2.append(' ');
                            sb2.append(next.b);
                        }
                    }
                    return new IllegalArgumentException(sb2.toString(), illegalArgumentException);
                }
            }
            return illegalArgumentException;
        }

        public void c(boolean z10) {
            this.b.removeLast();
            if (this.b.isEmpty()) {
                w.this.f18463c.remove();
                if (z10) {
                    synchronized (w.this.f18464d) {
                        try {
                            int size = this.f18470a.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                c<?> cVar = this.f18470a.get(i10);
                                h<T> hVar = (h) w.this.f18464d.put(cVar.f18468c, cVar.f18469d);
                                if (hVar != 0) {
                                    cVar.f18469d = hVar;
                                    w.this.f18464d.put(cVar.f18468c, hVar);
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        }

        public <T> h<T> d(Type type, String str, Object obj) {
            int size = this.f18470a.size();
            for (int i10 = 0; i10 < size; i10++) {
                c<?> cVar = this.f18470a.get(i10);
                if (cVar.f18468c.equals(obj)) {
                    this.b.add(cVar);
                    h<T> hVar = (h<T>) cVar.f18469d;
                    return hVar != null ? hVar : cVar;
                }
            }
            c<?> cVar2 = new c<>(type, str, obj);
            this.f18470a.add(cVar2);
            this.b.add(cVar2);
            return null;
        }
    }

    static {
        ArrayList arrayList = new ArrayList(5);
        f18461e = arrayList;
        arrayList.add(y.f18474a);
        arrayList.add(e.b);
        arrayList.add(v.f18459c);
        arrayList.add(hn.b.f18352c);
        arrayList.add(x.f18473a);
        arrayList.add(hn.d.f18360d);
    }

    public w(b bVar) {
        int size = bVar.f18466a.size();
        List<h.e> list = f18461e;
        ArrayList arrayList = new ArrayList(size + list.size());
        arrayList.addAll(bVar.f18466a);
        arrayList.addAll(list);
        this.f18462a = Collections.unmodifiableList(arrayList);
        this.b = bVar.b;
    }

    public static <T> h.e h(Type type, h<T> hVar) {
        if (type == null) {
            throw new IllegalArgumentException("type == null");
        }
        if (hVar != null) {
            return new a(type, hVar);
        }
        throw new IllegalArgumentException("jsonAdapter == null");
    }

    public <T> h<T> c(Class<T> cls) {
        return e(cls, jn.c.f20848a);
    }

    public <T> h<T> d(Type type) {
        return e(type, jn.c.f20848a);
    }

    public <T> h<T> e(Type type, Set<? extends Annotation> set) {
        return f(type, set, null);
    }

    public <T> h<T> f(Type type, Set<? extends Annotation> set, String str) {
        if (type == null) {
            throw new NullPointerException("type == null");
        }
        if (set == null) {
            throw new NullPointerException("annotations == null");
        }
        Type typeP = jn.c.p(jn.c.a(type));
        Object objG = g(typeP, set);
        synchronized (this.f18464d) {
            try {
                h<T> hVar = (h) this.f18464d.get(objG);
                if (hVar != null) {
                    return hVar;
                }
                d dVar = this.f18463c.get();
                if (dVar == null) {
                    dVar = new d();
                    this.f18463c.set(dVar);
                }
                h<T> hVarD = dVar.d(typeP, str, objG);
                try {
                    if (hVarD != null) {
                        dVar.c(false);
                        return hVarD;
                    }
                    try {
                        int size = this.f18462a.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            h<T> hVar2 = (h<T>) this.f18462a.get(i10).create(typeP, set, this);
                            if (hVar2 != null) {
                                dVar.a(hVar2);
                                dVar.c(true);
                                return hVar2;
                            }
                        }
                        throw new IllegalArgumentException("No JsonAdapter for " + jn.c.u(typeP, set));
                    } catch (IllegalArgumentException e10) {
                        throw dVar.b(e10);
                    }
                } catch (Throwable th2) {
                    dVar.c(false);
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final Object g(Type type, Set<? extends Annotation> set) {
        return set.isEmpty() ? type : Arrays.asList(type, set);
    }

    public <T> h<T> i(h.e eVar, Type type, Set<? extends Annotation> set) {
        if (set == null) {
            throw new NullPointerException("annotations == null");
        }
        Type typeP = jn.c.p(jn.c.a(type));
        int iIndexOf = this.f18462a.indexOf(eVar);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Unable to skip past unknown factory " + eVar);
        }
        int size = this.f18462a.size();
        for (int i10 = iIndexOf + 1; i10 < size; i10++) {
            h<T> hVar = (h<T>) this.f18462a.get(i10).create(typeP, set, this);
            if (hVar != null) {
                return hVar;
            }
        }
        throw new IllegalArgumentException("No next JsonAdapter for " + jn.c.u(typeP, set));
    }
}
