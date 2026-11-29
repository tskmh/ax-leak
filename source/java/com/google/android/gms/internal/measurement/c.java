package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f6470a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f6471c;

    public c() {
        this.f6470a = new b(BuildConfig.FLAVOR, 0L, null);
        this.b = new b(BuildConfig.FLAVOR, 0L, null);
        this.f6471c = new ArrayList();
    }

    public final b a() {
        return this.f6470a;
    }

    public final void b(b bVar) {
        this.f6470a = bVar;
        this.b = bVar.clone();
        this.f6471c.clear();
    }

    public final b c() {
        return this.b;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        c cVar = new c(this.f6470a.clone());
        Iterator it = this.f6471c.iterator();
        while (it.hasNext()) {
            cVar.f6471c.add(((b) it.next()).clone());
        }
        return cVar;
    }

    public final void d(b bVar) {
        this.b = bVar;
    }

    public final void e(String str, long j10, Map map) {
        HashMap map2 = new HashMap();
        for (String str2 : map.keySet()) {
            map2.put(str2, b.h(str2, this.f6470a.e(str2), map.get(str2)));
        }
        this.f6471c.add(new b(str, j10, map2));
    }

    public final List f() {
        return this.f6471c;
    }

    public c(b bVar) {
        this.f6470a = bVar;
        this.b = bVar.clone();
        this.f6471c = new ArrayList();
    }
}
