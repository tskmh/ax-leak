package com.google.android.gms.internal.play_billing;

import com.github.luben.zstd.BuildConfig;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class g5 {
    public static final g5 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g5 f7065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g5 f7066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g5 f7067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g5 f7068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g5 f7069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g5 f7070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g5 f7071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g5 f7072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final g5 f7073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ g5[] f7074l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f7075a;

    static {
        g5 g5Var = new g5("VOID", 0, Void.class, Void.class, null);
        b = g5Var;
        Class cls = Integer.TYPE;
        g5 g5Var2 = new g5("INT", 1, cls, Integer.class, 0);
        f7065c = g5Var2;
        g5 g5Var3 = new g5("LONG", 2, Long.TYPE, Long.class, 0L);
        f7066d = g5Var3;
        g5 g5Var4 = new g5("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f7067e = g5Var4;
        g5 g5Var5 = new g5("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f7068f = g5Var5;
        g5 g5Var6 = new g5("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f7069g = g5Var6;
        g5 g5Var7 = new g5("STRING", 6, String.class, String.class, BuildConfig.FLAVOR);
        f7070h = g5Var7;
        g5 g5Var8 = new g5("BYTE_STRING", 7, s3.class, s3.class, s3.b);
        f7071i = g5Var8;
        g5 g5Var9 = new g5("ENUM", 8, cls, Integer.class, null);
        f7072j = g5Var9;
        g5 g5Var10 = new g5("MESSAGE", 9, Object.class, Object.class, null);
        f7073k = g5Var10;
        f7074l = new g5[]{g5Var, g5Var2, g5Var3, g5Var4, g5Var5, g5Var6, g5Var7, g5Var8, g5Var9, g5Var10};
    }

    public g5(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f7075a = cls2;
    }

    public static g5[] values() {
        return (g5[]) f7074l.clone();
    }

    public final Class a() {
        return this.f7075a;
    }
}
