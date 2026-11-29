package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class q1 extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f7223a;
    public static final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f7224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f7225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f7226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f7227f;

    static {
        Unsafe unsafeH;
        try {
            try {
                unsafeH = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    unsafeH = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, new PrivilegedExceptionAction() { // from class: com.google.android.gms.internal.play_billing.v1
                        @Override // java.security.PrivilegedExceptionAction
                        public final Object run() {
                            return q1.h();
                        }
                    });
                } catch (Exception unused2) {
                    unsafeH = h();
                    Unsafe unsafe = unsafeH;
                }
            }
            try {
                f7224c = unsafeH.objectFieldOffset(s1.class.getDeclaredField("c"));
                b = unsafeH.objectFieldOffset(s1.class.getDeclaredField("b"));
                f7225d = unsafeH.objectFieldOffset(s1.class.getDeclaredField("a"));
                f7226e = unsafeH.objectFieldOffset(r1.class.getDeclaredField("a"));
                f7227f = unsafeH.objectFieldOffset(r1.class.getDeclaredField("b"));
                f7223a = unsafeH;
            } catch (NoSuchFieldException e10) {
                throw new RuntimeException(e10);
            }
        } catch (Exception e11) {
            throw new RuntimeException("Could not initialize intrinsics", e11);
        }
    }

    public /* synthetic */ q1(w1 w1Var) {
        super(null);
    }

    public static /* synthetic */ Unsafe h() throws IllegalAccessException {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final k1 a(s1 s1Var, k1 k1Var) {
        k1 k1Var2;
        do {
            k1Var2 = s1Var.b;
            if (k1Var == k1Var2) {
                break;
            }
        } while (!e(s1Var, k1Var2, k1Var));
        return k1Var2;
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final r1 b(s1 s1Var, r1 r1Var) {
        r1 r1Var2;
        do {
            r1Var2 = s1Var.f7245c;
            if (r1Var == r1Var2) {
                break;
            }
        } while (!g(s1Var, r1Var2, r1Var));
        return r1Var2;
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void c(r1 r1Var, r1 r1Var2) {
        f7223a.putObject(r1Var, f7227f, r1Var2);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final void d(r1 r1Var, Thread thread) {
        f7223a.putObject(r1Var, f7226e, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final boolean e(s1 s1Var, k1 k1Var, k1 k1Var2) {
        return u1.a(f7223a, s1Var, b, k1Var, k1Var2);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final boolean f(s1 s1Var, Object obj, Object obj2) {
        return u1.a(f7223a, s1Var, f7225d, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.n1
    public final boolean g(s1 s1Var, r1 r1Var, r1 r1Var2) {
        return u1.a(f7223a, s1Var, f7224c, r1Var, r1Var2);
    }
}
