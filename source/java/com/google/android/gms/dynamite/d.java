package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class d implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0121b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0121b c0121b = new DynamiteModule.b.C0121b();
        int iB = aVar.b(context, str);
        c0121b.f6192a = iB;
        if (iB != 0) {
            c0121b.f6193c = -1;
            return c0121b;
        }
        int iA = aVar.a(context, str, true);
        c0121b.b = iA;
        if (iA != 0) {
            c0121b.f6193c = 1;
        }
        return c0121b;
    }
}
