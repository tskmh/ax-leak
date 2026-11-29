package sw;

import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import mv.g0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class s<T> {

    public class a extends s<Iterable<T>> {
        public a() {
        }

        @Override // sw.s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(v vVar, Iterable<T> iterable) {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                s.this.a(vVar, it.next());
            }
        }
    }

    public class b extends s<Object> {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // sw.s
        public void a(v vVar, Object obj) {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i10 = 0; i10 < length; i10++) {
                s.this.a(vVar, Array.get(obj, i10));
            }
        }
    }

    public static final class c<T> extends s<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f32033a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final sw.h<T, g0> f32034c;

        public c(Method method, int i10, sw.h<T, g0> hVar) {
            this.f32033a = method;
            this.b = i10;
            this.f32034c = hVar;
        }

        @Override // sw.s
        public void a(v vVar, T t8) {
            if (t8 == null) {
                throw c0.p(this.f32033a, this.b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                vVar.l(this.f32034c.a(t8));
            } catch (IOException e10) {
                throw c0.q(this.f32033a, e10, this.b, "Unable to convert " + t8 + " to RequestBody", new Object[0]);
            }
        }
    }

    public static final class d<T> extends s<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f32035a;
        public final sw.h<T, String> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f32036c;

        public d(String str, sw.h<T, String> hVar, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f32035a = str;
            this.b = hVar;
            this.f32036c = z10;
        }

        @Override // sw.s
        public void a(v vVar, T t8) {
            String strA;
            if (t8 == null || (strA = this.b.a(t8)) == null) {
                return;
            }
            vVar.a(this.f32035a, strA, this.f32036c);
        }
    }

    public static final class e<T> extends s<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f32037a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final sw.h<T, String> f32038c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f32039d;

        public e(Method method, int i10, sw.h<T, String> hVar, boolean z10) {
            this.f32037a = method;
            this.b = i10;
            this.f32038c = hVar;
            this.f32039d = z10;
        }

        @Override // sw.s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(v vVar, Map<String, T> map) {
            if (map == null) {
                throw c0.p(this.f32037a, this.b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw c0.p(this.f32037a, this.b, "Field map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw c0.p(this.f32037a, this.b, "Field map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strA = this.f32038c.a(value);
                if (strA == null) {
                    throw c0.p(this.f32037a, this.b, "Field map value '" + value + "' converted to null by " + this.f32038c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                vVar.a(key, strA, this.f32039d);
            }
        }
    }

    public static final class f<T> extends s<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f32040a;
        public final sw.h<T, String> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f32041c;

        public f(String str, sw.h<T, String> hVar, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f32040a = str;
            this.b = hVar;
            this.f32041c = z10;
        }

        @Override // sw.s
        public void a(v vVar, T t8) {
            String strA;
            if (t8 == null || (strA = this.b.a(t8)) == null) {
                return;
            }
            vVar.b(this.f32040a, strA, this.f32041c);
        }
    }

    public static final class g<T> extends s<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f32042a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final sw.h<T, String> f32043c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f32044d;

        public g(Method method, int i10, sw.h<T, String> hVar, boolean z10) {
            this.f32042a = method;
            this.b = i10;
            this.f32043c = hVar;
            this.f32044d = z10;
        }

        @Override // sw.s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(v vVar, Map<String, T> map) {
            if (map == null) {
                throw c0.p(this.f32042a, this.b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw c0.p(this.f32042a, this.b, "Header map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw c0.p(this.f32042a, this.b, "Header map contained null value for key '" + key + "'.", new Object[0]);
                }
                vVar.b(key, this.f32043c.a(value), this.f32044d);
            }
        }
    }

    public static final class h extends s<mv.y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f32045a;
        public final int b;

        public h(Method method, int i10) {
            this.f32045a = method;
            this.b = i10;
        }

        @Override // sw.s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(v vVar, mv.y yVar) {
            if (yVar == null) {
                throw c0.p(this.f32045a, this.b, "Headers parameter must not be null.", new Object[0]);
            }
            vVar.c(yVar);
        }
    }

    public static final class i<T> extends s<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f32046a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final mv.y f32047c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final sw.h<T, g0> f32048d;

        public i(Method method, int i10, mv.y yVar, sw.h<T, g0> hVar) {
            this.f32046a = method;
            this.b = i10;
            this.f32047c = yVar;
            this.f32048d = hVar;
        }

        @Override // sw.s
        public void a(v vVar, T t8) {
            if (t8 == null) {
                return;
            }
            try {
                vVar.d(this.f32047c, this.f32048d.a(t8));
            } catch (IOException e10) {
                throw c0.p(this.f32046a, this.b, "Unable to convert " + t8 + " to RequestBody", e10);
            }
        }
    }

    public static final class j<T> extends s<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f32049a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final sw.h<T, g0> f32050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f32051d;

        public j(Method method, int i10, sw.h<T, g0> hVar, String str) {
            this.f32049a = method;
            this.b = i10;
            this.f32050c = hVar;
            this.f32051d = str;
        }

        @Override // sw.s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(v vVar, Map<String, T> map) {
            if (map == null) {
                throw c0.p(this.f32049a, this.b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw c0.p(this.f32049a, this.b, "Part map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw c0.p(this.f32049a, this.b, "Part map contained null value for key '" + key + "'.", new Object[0]);
                }
                vVar.d(mv.y.f("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f32051d), this.f32050c.a(value));
            }
        }
    }

    public static final class k<T> extends s<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f32052a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f32053c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final sw.h<T, String> f32054d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f32055e;

        public k(Method method, int i10, String str, sw.h<T, String> hVar, boolean z10) {
            this.f32052a = method;
            this.b = i10;
            Objects.requireNonNull(str, "name == null");
            this.f32053c = str;
            this.f32054d = hVar;
            this.f32055e = z10;
        }

        @Override // sw.s
        public void a(v vVar, T t8) throws EOFException {
            if (t8 != null) {
                vVar.f(this.f32053c, this.f32054d.a(t8), this.f32055e);
                return;
            }
            throw c0.p(this.f32052a, this.b, "Path parameter \"" + this.f32053c + "\" value must not be null.", new Object[0]);
        }
    }

    public static final class l<T> extends s<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f32056a;
        public final sw.h<T, String> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f32057c;

        public l(String str, sw.h<T, String> hVar, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f32056a = str;
            this.b = hVar;
            this.f32057c = z10;
        }

        @Override // sw.s
        public void a(v vVar, T t8) {
            String strA;
            if (t8 == null || (strA = this.b.a(t8)) == null) {
                return;
            }
            vVar.g(this.f32056a, strA, this.f32057c);
        }
    }

    public static final class m<T> extends s<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f32058a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final sw.h<T, String> f32059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f32060d;

        public m(Method method, int i10, sw.h<T, String> hVar, boolean z10) {
            this.f32058a = method;
            this.b = i10;
            this.f32059c = hVar;
            this.f32060d = z10;
        }

        @Override // sw.s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(v vVar, Map<String, T> map) {
            if (map == null) {
                throw c0.p(this.f32058a, this.b, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw c0.p(this.f32058a, this.b, "Query map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw c0.p(this.f32058a, this.b, "Query map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strA = this.f32059c.a(value);
                if (strA == null) {
                    throw c0.p(this.f32058a, this.b, "Query map value '" + value + "' converted to null by " + this.f32059c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                vVar.g(key, strA, this.f32060d);
            }
        }
    }

    public static final class n<T> extends s<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final sw.h<T, String> f32061a;
        public final boolean b;

        public n(sw.h<T, String> hVar, boolean z10) {
            this.f32061a = hVar;
            this.b = z10;
        }

        @Override // sw.s
        public void a(v vVar, T t8) {
            if (t8 == null) {
                return;
            }
            vVar.g(this.f32061a.a(t8), null, this.b);
        }
    }

    public static final class o extends s<mv.c0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f32062a = new o();

        @Override // sw.s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(v vVar, mv.c0.c cVar) {
            if (cVar != null) {
                vVar.e(cVar);
            }
        }
    }

    public static final class p extends s<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f32063a;
        public final int b;

        public p(Method method, int i10) {
            this.f32063a = method;
            this.b = i10;
        }

        @Override // sw.s
        public void a(v vVar, Object obj) {
            if (obj == null) {
                throw c0.p(this.f32063a, this.b, "@Url parameter is null.", new Object[0]);
            }
            vVar.m(obj);
        }
    }

    public static final class q<T> extends s<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f32064a;

        public q(Class<T> cls) {
            this.f32064a = cls;
        }

        @Override // sw.s
        public void a(v vVar, T t8) {
            vVar.h(this.f32064a, t8);
        }
    }

    public abstract void a(v vVar, T t8);

    public final s<Object> b() {
        return new b();
    }

    public final s<Iterable<T>> c() {
        return new a();
    }
}
