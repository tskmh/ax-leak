package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class b8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f6417a = new HashMap();

    public final void a(String str, Callable callable) {
        this.f6417a.put(str, callable);
    }
}
