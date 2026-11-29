package fb;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class v1 extends m1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final v1 f15918f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient e1 f15919e;

    static {
        d2 d2Var = e1.b;
        f15918f = new v1(t1.f15899e, q1.f15861a);
    }

    public v1(e1 e1Var, Comparator comparator) {
        super(comparator);
        this.f15919e = e1Var;
    }

    @Override // fb.m1
    public final m1 A(Object obj, boolean z10) {
        return F(E(obj, z10), this.f15919e.size());
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final c2 descendingIterator() {
        return this.f15919e.f().listIterator(0);
    }

    public final int D(Object obj, boolean z10) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f15919e, obj, this.f15805c);
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    public final int E(Object obj, boolean z10) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f15919e, obj, this.f15805c);
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    public final v1 F(int i10, int i11) {
        if (i10 == 0) {
            if (i11 == this.f15919e.size()) {
                return this;
            }
            i10 = 0;
        }
        if (i10 >= i11) {
            return m1.B(this.f15805c);
        }
        e1 e1Var = this.f15919e;
        return new v1(e1Var.subList(i10, i11), this.f15805c);
    }

    @Override // fb.z0
    public final int a(Object[] objArr, int i10) {
        return this.f15919e.a(objArr, 0);
    }

    @Override // fb.z0
    public final int b() {
        return this.f15919e.b();
    }

    @Override // fb.z0
    public final int c() {
        return this.f15919e.c();
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        e1 e1Var = this.f15919e;
        int iE = E(obj, true);
        if (iE == e1Var.size()) {
            return null;
        }
        return this.f15919e.get(iE);
    }

    @Override // fb.z0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f15919e, obj, this.f15805c) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof p1) {
            collection = ((p1) collection).zza();
        }
        if (!b2.a(this.f15805c, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        d2 d2VarListIterator = this.f15919e.listIterator(0);
        Iterator it = collection.iterator();
        if (!d2VarListIterator.hasNext()) {
            return false;
        }
        Object next = it.next();
        E next2 = d2VarListIterator.next();
        while (true) {
            try {
                int iCompare = this.f15805c.compare(next2, next);
                if (iCompare < 0) {
                    if (!d2VarListIterator.hasNext()) {
                        return false;
                    }
                    next2 = d2VarListIterator.next();
                } else {
                    if (iCompare != 0) {
                        return false;
                    }
                    if (!it.hasNext()) {
                        return true;
                    }
                    next = it.next();
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // fb.h1, fb.z0
    public final c2 d() {
        return this.f15919e.listIterator(0);
    }

    @Override // fb.z0
    public final Object[] e() {
        return this.f15919e.e();
    }

    @Override // fb.h1, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.f15919e.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!b2.a(this.f15805c, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            d2 d2VarListIterator = this.f15919e.listIterator(0);
            while (d2VarListIterator.hasNext()) {
                E next = d2VarListIterator.next();
                Object next2 = it.next();
                if (next2 == null || this.f15805c.compare(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // fb.m1, java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f15919e.get(0);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iD = D(obj, true) - 1;
        if (iD == -1) {
            return null;
        }
        return this.f15919e.get(iD);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        e1 e1Var = this.f15919e;
        int iE = E(obj, false);
        if (iE == e1Var.size()) {
            return null;
        }
        return this.f15919e.get(iE);
    }

    @Override // fb.h1
    public final e1 i() {
        return this.f15919e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final /* synthetic */ Iterator iterator() {
        return this.f15919e.listIterator(0);
    }

    @Override // fb.m1, java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        e1 e1Var = this.f15919e;
        return e1Var.get(e1Var.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iD = D(obj, false) - 1;
        if (iD == -1) {
            return null;
        }
        return this.f15919e.get(iD);
    }

    @Override // fb.m1
    public final m1 q() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f15805c);
        return isEmpty() ? m1.B(comparatorReverseOrder) : new v1(this.f15919e.f(), comparatorReverseOrder);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f15919e.size();
    }

    @Override // fb.m1
    public final m1 v(Object obj, boolean z10) {
        return F(0, D(obj, z10));
    }

    @Override // fb.m1
    public final m1 x(Object obj, boolean z10, Object obj2, boolean z11) {
        return A(obj, z10).v(obj2, z11);
    }
}
