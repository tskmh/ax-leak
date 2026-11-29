package com.google.crypto.tink.shaded.protobuf;

import com.github.luben.zstd.BuildConfig;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c0 f8326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c0 f8327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c0 f8328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c0 f8329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c0 f8330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c0 f8331i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c0 f8332j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c0 f8333k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c0 f8334l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c0 f8335m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ c0[] f8336n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f8337a;
    public final Class<?> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8338c;

    static {
        c0 c0Var = new c0("VOID", 0, Void.class, Void.class, null);
        f8326d = c0Var;
        Class cls = Integer.TYPE;
        c0 c0Var2 = new c0("INT", 1, cls, Integer.class, 0);
        f8327e = c0Var2;
        c0 c0Var3 = new c0("LONG", 2, Long.TYPE, Long.class, 0L);
        f8328f = c0Var3;
        c0 c0Var4 = new c0("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f8329g = c0Var4;
        c0 c0Var5 = new c0("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f8330h = c0Var5;
        c0 c0Var6 = new c0("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f8331i = c0Var6;
        c0 c0Var7 = new c0("STRING", 6, String.class, String.class, BuildConfig.FLAVOR);
        f8332j = c0Var7;
        c0 c0Var8 = new c0("BYTE_STRING", 7, h.class, h.class, h.b);
        f8333k = c0Var8;
        c0 c0Var9 = new c0("ENUM", 8, cls, Integer.class, null);
        f8334l = c0Var9;
        c0 c0Var10 = new c0("MESSAGE", 9, Object.class, Object.class, null);
        f8335m = c0Var10;
        f8336n = new c0[]{c0Var, c0Var2, c0Var3, c0Var4, c0Var5, c0Var6, c0Var7, c0Var8, c0Var9, c0Var10};
    }

    public c0(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f8337a = cls;
        this.b = cls2;
        this.f8338c = obj;
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f8336n.clone();
    }

    public Class<?> a() {
        return this.b;
    }
}
