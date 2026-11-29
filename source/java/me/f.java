package me;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;
import java.util.logging.Logger;
import je.n;
import je.u;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class f implements Closeable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f23265d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f23266a;
    public final Deque<Closeable> b = new ArrayDeque(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Throwable f23267c;

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f23268a = new a();

        @Override // me.f.c
        public void a(Closeable closeable, Throwable th2, Throwable th3) {
            Logger logger = e.f23264a;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(closeable);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 42);
            sb2.append("Suppressing exception thrown when closing ");
            sb2.append(strValueOf);
            logger.log(level, sb2.toString(), th3);
        }
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f23269a;

        public b(Method method) {
            this.f23269a = method;
        }

        public static b b() {
            try {
                return new b(Throwable.class.getMethod("addSuppressed", Throwable.class));
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // me.f.c
        public void a(Closeable closeable, Throwable th2, Throwable th3) {
            if (th2 == th3) {
                return;
            }
            try {
                this.f23269a.invoke(th2, th3);
            } catch (Throwable unused) {
                a.f23268a.a(closeable, th2, th3);
            }
        }
    }

    public interface c {
        void a(Closeable closeable, Throwable th2, Throwable th3);
    }

    static {
        c cVarB = b.b();
        if (cVarB == null) {
            cVarB = a.f23268a;
        }
        f23265d = cVarB;
    }

    public f(c cVar) {
        this.f23266a = (c) n.l(cVar);
    }

    public static f a() {
        return new f(f23265d);
    }

    public <C extends Closeable> C b(C c10) {
        if (c10 != null) {
            this.b.addFirst(c10);
        }
        return c10;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    public RuntimeException c(Throwable th2) throws X {
        n.l(th2);
        this.f23267c = th2;
        u.h(th2, IOException.class);
        throw new RuntimeException(th2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws X {
        Throwable th2 = this.f23267c;
        while (!this.b.isEmpty()) {
            Closeable closeableRemoveFirst = this.b.removeFirst();
            try {
                closeableRemoveFirst.close();
            } catch (Throwable th3) {
                if (th2 == null) {
                    th2 = th3;
                } else {
                    this.f23266a.a(closeableRemoveFirst, th2, th3);
                }
            }
        }
        if (this.f23267c != null || th2 == null) {
            return;
        }
        u.h(th2, IOException.class);
        throw new AssertionError(th2);
    }
}
