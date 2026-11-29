package hn;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class a implements h.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<f> f18329a;
    public final List<f> b;

    /* JADX INFO: renamed from: hn.a$a, reason: collision with other inner class name */
    public class C0352a extends h<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f18330a;
        public final /* synthetic */ h b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ w f18331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ f f18332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Set f18333e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Type f18334f;

        public C0352a(f fVar, h hVar, w wVar, f fVar2, Set set, Type type) {
            this.f18330a = fVar;
            this.b = hVar;
            this.f18331c = wVar;
            this.f18332d = fVar2;
            this.f18333e = set;
            this.f18334f = type;
        }

        @Override // hn.h
        public Object fromJson(m mVar) throws IOException {
            f fVar = this.f18332d;
            if (fVar == null) {
                return this.b.fromJson(mVar);
            }
            if (!fVar.f18351g && mVar.w() == m.c.NULL) {
                mVar.p();
                return null;
            }
            try {
                return this.f18332d.b(this.f18331c, mVar);
            } catch (InvocationTargetException e10) {
                Throwable cause = e10.getCause();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                throw new j(cause + " at " + mVar.x(), cause);
            }
        }

        @Override // hn.h
        public void toJson(t tVar, Object obj) throws IOException {
            f fVar = this.f18330a;
            if (fVar == null) {
                this.b.toJson(tVar, obj);
                return;
            }
            if (!fVar.f18351g && obj == null) {
                tVar.p();
                return;
            }
            try {
                fVar.e(this.f18331c, tVar, obj);
            } catch (InvocationTargetException e10) {
                Throwable cause = e10.getCause();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                throw new j(cause + " at " + tVar.x(), cause);
            }
        }

        public String toString() {
            return "JsonAdapter" + this.f18333e + "(" + this.f18334f + ")";
        }
    }

    public class b extends f {
        public b(Type type, Set set, Object obj, Method method, int i10, int i11, boolean z10) {
            super(type, set, obj, method, i10, i11, z10);
        }

        @Override // hn.a.f
        public void e(w wVar, t tVar, Object obj) {
            d(tVar, obj);
        }
    }

    public class c extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public h<Object> f18336h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ Type[] f18337i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ Type f18338j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ Set f18339k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final /* synthetic */ Set f18340l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Type type, Set set, Object obj, Method method, int i10, int i11, boolean z10, Type[] typeArr, Type type2, Set set2, Set set3) {
            super(type, set, obj, method, i10, i11, z10);
            this.f18337i = typeArr;
            this.f18338j = type2;
            this.f18339k = set2;
            this.f18340l = set3;
        }

        @Override // hn.a.f
        public void a(w wVar, h.e eVar) {
            super.a(wVar, eVar);
            this.f18336h = (a0.d(this.f18337i[0], this.f18338j) && this.f18339k.equals(this.f18340l)) ? wVar.i(eVar, this.f18338j, this.f18340l) : wVar.e(this.f18338j, this.f18340l);
        }

        @Override // hn.a.f
        public void e(w wVar, t tVar, Object obj) {
            this.f18336h.toJson(tVar, c(obj));
        }
    }

    public class d extends f {
        public d(Type type, Set set, Object obj, Method method, int i10, int i11, boolean z10) {
            super(type, set, obj, method, i10, i11, z10);
        }

        @Override // hn.a.f
        public Object b(w wVar, m mVar) {
            return c(mVar);
        }
    }

    public class e extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public h<Object> f18341h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ Type[] f18342i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ Type f18343j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ Set f18344k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final /* synthetic */ Set f18345l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Type type, Set set, Object obj, Method method, int i10, int i11, boolean z10, Type[] typeArr, Type type2, Set set2, Set set3) {
            super(type, set, obj, method, i10, i11, z10);
            this.f18342i = typeArr;
            this.f18343j = type2;
            this.f18344k = set2;
            this.f18345l = set3;
        }

        @Override // hn.a.f
        public void a(w wVar, h.e eVar) {
            super.a(wVar, eVar);
            this.f18341h = (a0.d(this.f18342i[0], this.f18343j) && this.f18344k.equals(this.f18345l)) ? wVar.i(eVar, this.f18342i[0], this.f18344k) : wVar.e(this.f18342i[0], this.f18344k);
        }

        @Override // hn.a.f
        public Object b(w wVar, m mVar) {
            return c(this.f18341h.fromJson(mVar));
        }
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f18346a;
        public final Set<? extends Annotation> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f18347c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Method f18348d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f18349e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final h<?>[] f18350f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f18351g;

        public f(Type type, Set<? extends Annotation> set, Object obj, Method method, int i10, int i11, boolean z10) {
            this.f18346a = jn.c.a(type);
            this.b = set;
            this.f18347c = obj;
            this.f18348d = method;
            this.f18349e = i11;
            this.f18350f = new h[i10 - i11];
            this.f18351g = z10;
        }

        public void a(w wVar, h.e eVar) {
            if (this.f18350f.length > 0) {
                Type[] genericParameterTypes = this.f18348d.getGenericParameterTypes();
                Annotation[][] parameterAnnotations = this.f18348d.getParameterAnnotations();
                int length = genericParameterTypes.length;
                for (int i10 = this.f18349e; i10 < length; i10++) {
                    Type type = ((ParameterizedType) genericParameterTypes[i10]).getActualTypeArguments()[0];
                    Set<? extends Annotation> setL = jn.c.l(parameterAnnotations[i10]);
                    this.f18350f[i10 - this.f18349e] = (a0.d(this.f18346a, type) && this.b.equals(setL)) ? wVar.i(eVar, type, setL) : wVar.e(type, setL);
                }
            }
        }

        public Object b(w wVar, m mVar) {
            throw new AssertionError();
        }

        public Object c(Object obj) {
            h<?>[] hVarArr = this.f18350f;
            Object[] objArr = new Object[hVarArr.length + 1];
            objArr[0] = obj;
            System.arraycopy(hVarArr, 0, objArr, 1, hVarArr.length);
            try {
                return this.f18348d.invoke(this.f18347c, objArr);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        }

        public Object d(Object obj, Object obj2) {
            h<?>[] hVarArr = this.f18350f;
            Object[] objArr = new Object[hVarArr.length + 2];
            objArr[0] = obj;
            objArr[1] = obj2;
            System.arraycopy(hVarArr, 0, objArr, 2, hVarArr.length);
            try {
                return this.f18348d.invoke(this.f18347c, objArr);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        }

        public void e(w wVar, t tVar, Object obj) {
            throw new AssertionError();
        }
    }

    public a(List<f> list, List<f> list2) {
        this.f18329a = list;
        this.b = list2;
    }

    public static f a(Object obj, Method method) {
        method.setAccessible(true);
        Type genericReturnType = method.getGenericReturnType();
        Set<? extends Annotation> setK = jn.c.k(method);
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        int length = genericParameterTypes.length;
        Class cls = Void.TYPE;
        if (length >= 1 && genericParameterTypes[0] == m.class && genericReturnType != cls && d(1, genericParameterTypes)) {
            return new d(genericReturnType, setK, obj, method, genericParameterTypes.length, 1, true);
        }
        if (genericParameterTypes.length == 1 && genericReturnType != cls) {
            return new e(genericReturnType, setK, obj, method, genericParameterTypes.length, 1, jn.c.f(parameterAnnotations[0]), genericParameterTypes, genericReturnType, jn.c.l(parameterAnnotations[0]), setK);
        }
        throw new IllegalArgumentException("Unexpected signature for " + method + ".\n@FromJson method signatures may have one of the following structures:\n    <any access modifier> R fromJson(JsonReader jsonReader) throws <any>;\n    <any access modifier> R fromJson(JsonReader jsonReader, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R fromJson(T value) throws <any>;\n");
    }

    public static f b(List<f> list, Type type, Set<? extends Annotation> set) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            f fVar = list.get(i10);
            if (a0.d(fVar.f18346a, type) && fVar.b.equals(set)) {
                return fVar;
            }
        }
        return null;
    }

    public static a c(Object obj) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Method method : superclass.getDeclaredMethods()) {
                if (method.isAnnotationPresent(z.class)) {
                    f fVarE = e(obj, method);
                    f fVarB = b(arrayList, fVarE.f18346a, fVarE.b);
                    if (fVarB != null) {
                        throw new IllegalArgumentException("Conflicting @ToJson methods:\n    " + fVarB.f18348d + "\n    " + fVarE.f18348d);
                    }
                    arrayList.add(fVarE);
                }
                if (method.isAnnotationPresent(hn.f.class)) {
                    f fVarA = a(obj, method);
                    f fVarB2 = b(arrayList2, fVarA.f18346a, fVarA.b);
                    if (fVarB2 != null) {
                        throw new IllegalArgumentException("Conflicting @FromJson methods:\n    " + fVarB2.f18348d + "\n    " + fVarA.f18348d);
                    }
                    arrayList2.add(fVarA);
                }
            }
        }
        if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
            return new a(arrayList, arrayList2);
        }
        throw new IllegalArgumentException("Expected at least one @ToJson or @FromJson method on " + obj.getClass().getName());
    }

    public static boolean d(int i10, Type[] typeArr) {
        int length = typeArr.length;
        while (i10 < length) {
            Type type = typeArr[i10];
            if (!(type instanceof ParameterizedType) || ((ParameterizedType) type).getRawType() != h.class) {
                return false;
            }
            i10++;
        }
        return true;
    }

    public static f e(Object obj, Method method) {
        method.setAccessible(true);
        Type genericReturnType = method.getGenericReturnType();
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        int length = genericParameterTypes.length;
        Class cls = Void.TYPE;
        if (length >= 2 && genericParameterTypes[0] == t.class && genericReturnType == cls && d(2, genericParameterTypes)) {
            return new b(genericParameterTypes[1], jn.c.l(parameterAnnotations[1]), obj, method, genericParameterTypes.length, 2, true);
        }
        if (genericParameterTypes.length == 1 && genericReturnType != cls) {
            Set<? extends Annotation> setK = jn.c.k(method);
            Set<? extends Annotation> setL = jn.c.l(parameterAnnotations[0]);
            return new c(genericParameterTypes[0], setL, obj, method, genericParameterTypes.length, 1, jn.c.f(parameterAnnotations[0]), genericParameterTypes, genericReturnType, setL, setK);
        }
        throw new IllegalArgumentException("Unexpected signature for " + method + ".\n@ToJson method signatures may have one of the following structures:\n    <any access modifier> void toJson(JsonWriter writer, T value) throws <any>;\n    <any access modifier> void toJson(JsonWriter writer, T value, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R toJson(T value) throws <any>;\n");
    }

    @Override // hn.h.e
    public h<?> create(Type type, Set<? extends Annotation> set, w wVar) {
        f fVarB = b(this.f18329a, type, set);
        f fVarB2 = b(this.b, type, set);
        h hVarI = null;
        if (fVarB == null && fVarB2 == null) {
            return null;
        }
        if (fVarB == null || fVarB2 == null) {
            try {
                hVarI = wVar.i(this, type, set);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("No " + (fVarB == null ? "@ToJson" : "@FromJson") + " adapter for " + jn.c.u(type, set), e10);
            }
        }
        h hVar = hVarI;
        if (fVarB != null) {
            fVarB.a(wVar, this);
        }
        if (fVarB2 != null) {
            fVarB2.a(wVar, this);
        }
        return new C0352a(fVarB, hVar, wVar, fVarB2, set, type);
    }
}
