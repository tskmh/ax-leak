package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0121b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0121b c0121b = new DynamiteModule.b.C0121b();
        int iA = aVar.a(context, str, false);
        c0121b.b = iA;
        c0121b.f6193c = iA != 0 ? 1 : 0;
        return c0121b;
    }
}
