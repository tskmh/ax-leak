package we;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f35778a = Logger.getLogger(b.class.getName());
    public static final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: we.b$b, reason: collision with other inner class name */
    public static abstract class EnumC0738b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EnumC0738b f35779a;
        public static final EnumC0738b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ EnumC0738b[] f35780c;

        /* JADX INFO: renamed from: we.b$b$a */
        public final enum a extends EnumC0738b {
            public a(String str, int i10) {
                super(str, i10);
            }

            @Override // we.b.EnumC0738b
            public boolean a() {
                return !b.c();
            }
        }

        /* JADX INFO: renamed from: we.b$b$b, reason: collision with other inner class name */
        public final enum C0739b extends EnumC0738b {
            public C0739b(String str, int i10) {
                super(str, i10);
            }

            @Override // we.b.EnumC0738b
            public boolean a() {
                return !b.c() || b.b();
            }
        }

        static {
            a aVar = new a("ALGORITHM_NOT_FIPS", 0);
            f35779a = aVar;
            C0739b c0739b = new C0739b("ALGORITHM_REQUIRES_BORINGCRYPTO", 1);
            b = c0739b;
            f35780c = new EnumC0738b[]{aVar, c0739b};
        }

        public EnumC0738b(String str, int i10) {
            super(str, i10);
        }

        public static EnumC0738b valueOf(String str) {
            return (EnumC0738b) Enum.valueOf(EnumC0738b.class, str);
        }

        public static EnumC0738b[] values() {
            return (EnumC0738b[]) f35780c.clone();
        }

        public abstract boolean a();
    }

    public static Boolean a() {
        try {
            return (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            f35778a.info("Conscrypt is not available or does not support checking for FIPS build.");
            return Boolean.FALSE;
        }
    }

    public static boolean b() {
        return a().booleanValue();
    }

    public static boolean c() {
        return we.a.a() || b.get();
    }
}
