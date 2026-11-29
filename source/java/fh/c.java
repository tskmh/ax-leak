package fh;

import android.content.Context;
import bh.k0;
import lk.d;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16151a;
    public final int b;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16152a;

        static {
            int[] iArr = new int[cm.a.values().length];
            f16152a = iArr;
            try {
                iArr[cm.a.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16152a[cm.a.DARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16152a[cm.a.CLASSIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public c(Context context) {
        this.f16151a = context.getResources().getColor(k0.f4095n);
        this.b = context.getResources().getColor(k0.f4090i);
    }

    @Override // lk.d
    public int a(cm.a aVar) {
        int i10 = a.f16152a[aVar.ordinal()];
        if (i10 == 1) {
            return this.f16151a;
        }
        if (i10 != 2) {
            return -1;
        }
        return this.b;
    }
}
