package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class t3 extends w3 {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7333d;

    public /* synthetic */ t3(byte[] bArr, int i10, int i11, boolean z10, v3 v3Var) {
        super(null);
        this.f7333d = Integer.MAX_VALUE;
        this.b = 0;
    }

    public final int c(int i10) {
        int i11 = this.f7333d;
        this.f7333d = 0;
        int i12 = this.b + this.f7332c;
        this.b = i12;
        if (i12 <= 0) {
            this.f7332c = 0;
            return i11;
        }
        this.f7332c = i12;
        this.b = 0;
        return i11;
    }
}
