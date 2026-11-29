package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import java.util.List;
import rp.k;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class j implements i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f10488a;

    public j(k kVar) {
        this.f10488a = kVar;
    }

    public static wt.i<i.a> b(k kVar) {
        return wt.e.a(new j(kVar));
    }

    @Override // com.withpersona.sdk2.inquiry.internal.fallbackmode.i.a
    public i a(List<? extends NextStep> list, String str) {
        return this.f10488a.b(list, str);
    }
}
