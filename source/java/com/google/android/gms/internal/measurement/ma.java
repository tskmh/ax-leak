package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class ma extends na {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6631d;

    public /* synthetic */ ma(byte[] bArr, int i10, int i11, boolean z10, byte[] bArr2) {
        super(null);
        this.f6631d = Integer.MAX_VALUE;
        this.b = 0;
    }

    public final int c(int i10) {
        int i11 = this.f6631d;
        this.f6631d = 0;
        int i12 = this.b + this.f6630c;
        this.b = i12;
        if (i12 <= 0) {
            this.f6630c = 0;
            return i11;
        }
        this.f6630c = i12;
        this.b = 0;
        return i11;
    }
}
