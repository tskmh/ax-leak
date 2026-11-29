package fb;

import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class m1 extends h1 implements NavigableSet, a2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Comparator f15805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient m1 f15806d;

    public m1(Comparator comparator) {
        this.f15805c = comparator;
    }

    public static v1 B(Comparator comparator) {
        if (q1.f15861a.equals(comparator)) {
            return v1.f15918f;
        }
        d2 d2Var = e1.b;
        return new v1(t1.f15899e, comparator);
    }

    public abstract m1 A(Object obj, boolean z10);

    @Deprecated
    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet, fb.a2
    public final Comparator comparator() {
        return this.f15805c;
    }

    @Override // java.util.SortedSet
    public abstract Object first();

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* synthetic */ SortedSet headSet(Object obj) {
        obj.getClass();
        return v(obj, false);
    }

    @Override // java.util.SortedSet
    public abstract Object last();

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public abstract m1 q();

    @Deprecated
    public final Object removeFirst() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final Object removeLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final m1 descendingSet() {
        m1 m1Var = this.f15806d;
        if (m1Var != null) {
            return m1Var;
        }
        m1 m1VarQ = q();
        this.f15806d = m1VarQ;
        m1VarQ.f15806d = this;
        return m1VarQ;
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* synthetic */ SortedSet tailSet(Object obj) {
        obj.getClass();
        return A(obj, true);
    }

    public abstract m1 v(Object obj, boolean z10);

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final m1 subSet(Object obj, boolean z10, Object obj2, boolean z11) {
        obj.getClass();
        obj2.getClass();
        n0.c(this.f15805c.compare(obj, obj2) <= 0);
        return x(obj, z10, obj2, z11);
    }

    public abstract m1 x(Object obj, boolean z10, Object obj2, boolean z11);

    @Override // java.util.NavigableSet
    public final /* synthetic */ NavigableSet headSet(Object obj, boolean z10) {
        obj.getClass();
        return v(obj, z10);
    }

    @Override // java.util.NavigableSet
    public final /* synthetic */ NavigableSet tailSet(Object obj, boolean z10) {
        obj.getClass();
        return A(obj, z10);
    }
}
