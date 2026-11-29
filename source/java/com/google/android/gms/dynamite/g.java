package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class g implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0121b a(Context context, String str, DynamiteModule.b.a aVar) {
        int iA;
        DynamiteModule.b.C0121b c0121b = new DynamiteModule.b.C0121b();
        int iB = aVar.b(context, str);
        c0121b.f6192a = iB;
        int i10 = 1;
        int i11 = 0;
        if (iB != 0) {
            iA = aVar.a(context, str, false);
            c0121b.b = iA;
        } else {
            iA = aVar.a(context, str, true);
            c0121b.b = iA;
        }
        int i12 = c0121b.f6192a;
        if (i12 == 0) {
            if (iA == 0) {
                i10 = 0;
            }
            c0121b.f6193c = i10;
            return c0121b;
        }
        i11 = i12;
        if (i11 >= iA) {
            i10 = -1;
        }
        c0121b.f6193c = i10;
        return c0121b;
    }
}
