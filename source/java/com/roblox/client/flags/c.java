package com.roblox.client.flags;

import bi.g;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap<String, a> f8956a = new HashMap<>();

    @Override // bi.g
    public a S0(String str) {
        return this.f8956a.get(str);
    }

    @Override // bi.g
    public Set<Map.Entry<String, a>> Z3() {
        return this.f8956a.entrySet();
    }

    public void f6(String str, a aVar) {
        this.f8956a.put(str, aVar);
    }
}
