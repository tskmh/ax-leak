package eo;

import java.util.Iterator;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class t {

    public static class a implements Iterable<s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s f13903a;
        public final s b;

        @Override // java.lang.Iterable
        public Iterator<s> iterator() {
            return new b(this.f13903a, this.b);
        }

        public a(s sVar, s sVar2) {
            this.f13903a = sVar;
            this.b = sVar2;
        }
    }

    public static class b implements Iterator<s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public s f13904a;
        public final s b;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public s next() {
            s sVar = this.f13904a;
            this.f13904a = sVar.f();
            return sVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            s sVar = this.f13904a;
            return (sVar == null || sVar == this.b) ? false : true;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }

        public b(s sVar, s sVar2) {
            this.f13904a = sVar;
            this.b = sVar2;
        }
    }

    public static Iterable<s> a(s sVar, s sVar2) {
        return new a(sVar.f(), sVar2);
    }
}
