package com.google.android.gms.internal.measurement;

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
/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class ae {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ae f6390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ae f6391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ae f6392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ae f6393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ae f6394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ae f6395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ae f6396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ae f6397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ae f6398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ae f6399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ae f6400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ae f6401n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ae f6402o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ae f6403p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ae f6404q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ae f6405r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ae f6406s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ae f6407t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ ae[] f6408u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final be f6409a;
    public final int b;

    static {
        ae aeVar = new ae("DOUBLE", 0, be.DOUBLE, 1);
        f6390c = aeVar;
        ae aeVar2 = new ae("FLOAT", 1, be.FLOAT, 5);
        f6391d = aeVar2;
        be beVar = be.LONG;
        ae aeVar3 = new ae("INT64", 2, beVar, 0);
        f6392e = aeVar3;
        ae aeVar4 = new ae("UINT64", 3, beVar, 0);
        f6393f = aeVar4;
        be beVar2 = be.INT;
        ae aeVar5 = new ae("INT32", 4, beVar2, 0);
        f6394g = aeVar5;
        ae aeVar6 = new ae("FIXED64", 5, beVar, 1);
        f6395h = aeVar6;
        ae aeVar7 = new ae("FIXED32", 6, beVar2, 5);
        f6396i = aeVar7;
        ae aeVar8 = new ae("BOOL", 7, be.BOOLEAN, 0);
        f6397j = aeVar8;
        ae aeVar9 = new ae("STRING", 8, be.STRING, 2);
        f6398k = aeVar9;
        be beVar3 = be.MESSAGE;
        ae aeVar10 = new ae("GROUP", 9, beVar3, 3);
        f6399l = aeVar10;
        ae aeVar11 = new ae("MESSAGE", 10, beVar3, 2);
        f6400m = aeVar11;
        ae aeVar12 = new ae("BYTES", 11, be.BYTE_STRING, 2);
        f6401n = aeVar12;
        ae aeVar13 = new ae("UINT32", 12, beVar2, 0);
        f6402o = aeVar13;
        ae aeVar14 = new ae("ENUM", 13, be.ENUM, 0);
        f6403p = aeVar14;
        ae aeVar15 = new ae("SFIXED32", 14, beVar2, 5);
        f6404q = aeVar15;
        ae aeVar16 = new ae("SFIXED64", 15, beVar, 1);
        f6405r = aeVar16;
        ae aeVar17 = new ae("SINT32", 16, beVar2, 0);
        f6406s = aeVar17;
        ae aeVar18 = new ae("SINT64", 17, beVar, 0);
        f6407t = aeVar18;
        f6408u = new ae[]{aeVar, aeVar2, aeVar3, aeVar4, aeVar5, aeVar6, aeVar7, aeVar8, aeVar9, aeVar10, aeVar11, aeVar12, aeVar13, aeVar14, aeVar15, aeVar16, aeVar17, aeVar18};
    }

    public ae(String str, int i10, be beVar, int i11) {
        super(str, i10);
        this.f6409a = beVar;
        this.b = i11;
    }

    public static ae[] values() {
        return (ae[]) f6408u.clone();
    }

    public final be a() {
        return this.f6409a;
    }

    public final int b() {
        return this.b;
    }
}
