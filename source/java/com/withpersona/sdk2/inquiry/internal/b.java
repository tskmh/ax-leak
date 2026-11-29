package com.withpersona.sdk2.inquiry.internal;

import com.withpersona.sdk2.inquiry.network.dto.InquirySessionDataWrapper;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class b implements a.InterfaceC0178a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final np.c f10126a;

    public b(np.c cVar) {
        this.f10126a = cVar;
    }

    public static wt.i<a.InterfaceC0178a> b(np.c cVar) {
        return wt.e.a(new b(cVar));
    }

    @Override // com.withpersona.sdk2.inquiry.internal.a.InterfaceC0178a
    public a a(String str, @Nullable InquirySessionDataWrapper inquirySessionDataWrapper) {
        return this.f10126a.b(str, inquirySessionDataWrapper);
    }
}
