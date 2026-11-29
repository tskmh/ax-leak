package rg;

import java.sql.Timestamp;
import java.util.Date;
import lg.b0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f30737a;
    public static final og.c.b<? extends Date> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final og.c.b<? extends Date> f30738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b0 f30739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b0 f30740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b0 f30741f;

    public class a extends og.c.b<java.sql.Date> {
        public a(Class cls) {
            super(cls);
        }

        @Override // og.c.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public java.sql.Date d(Date date) {
            return new java.sql.Date(date.getTime());
        }
    }

    public class b extends og.c.b<Timestamp> {
        public b(Class cls) {
            super(cls);
        }

        @Override // og.c.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Timestamp d(Date date) {
            return new Timestamp(date.getTime());
        }
    }

    static {
        boolean z10;
        try {
            Class.forName("java.sql.Date");
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f30737a = z10;
        if (z10) {
            b = new a(java.sql.Date.class);
            f30738c = new b(Timestamp.class);
            f30739d = rg.a.b;
            f30740e = rg.b.b;
            f30741f = c.b;
            return;
        }
        b = null;
        f30738c = null;
        f30739d = null;
        f30740e = null;
        f30741f = null;
    }
}
