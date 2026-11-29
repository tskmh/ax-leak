package wt;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public abstract class a<K, V, V2> implements d<Map<K, V2>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<K, i<V>> f36037a;

    /* JADX INFO: renamed from: wt.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0748a<K, V, V2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashMap<K, i<V>> f36038a;

        public AbstractC0748a(int i10) {
            this.f36038a = b.c(i10);
        }

        public AbstractC0748a<K, V, V2> a(K k10, i<V> iVar) {
            this.f36038a.put((K) h.c(k10, "key"), (i) h.c(iVar, "provider"));
            return this;
        }
    }

    public a(Map<K, i<V>> map) {
        this.f36037a = Collections.unmodifiableMap(map);
    }

    public final Map<K, i<V>> a() {
        return this.f36037a;
    }
}
