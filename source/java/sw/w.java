package sw;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mv.f0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f32081a;
    public final Method b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mv.z f32082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f32083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f32084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final mv.y f32085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final mv.b0 f32086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f32087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f32088i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f32089j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s<?>[] f32090k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f32091l;

    public static final class a {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final Pattern f32092y = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final Pattern f32093z = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y f32094a;
        public final Class<?> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f32095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Annotation[] f32096d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Annotation[][] f32097e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Type[] f32098f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f32099g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f32100h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f32101i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f32102j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f32103k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f32104l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f32105m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f32106n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f32107o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f32108p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f32109q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f32110r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public String f32111s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public mv.y f32112t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public mv.b0 f32113u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Set<String> f32114v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public s<?>[] f32115w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f32116x;

        public a(y yVar, Class<?> cls, Method method) {
            this.f32094a = yVar;
            this.b = cls;
            this.f32095c = method;
            this.f32096d = method.getAnnotations();
            this.f32098f = method.getGenericParameterTypes();
            this.f32097e = method.getParameterAnnotations();
        }

        public static Class<?> a(Class<?> cls) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            return Short.TYPE == cls ? Short.class : cls;
        }

        public static Set<String> h(String str) {
            Matcher matcher = f32092y.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        public w b() {
            for (Annotation annotation : this.f32096d) {
                e(annotation);
            }
            if (this.f32107o == null) {
                throw c0.n(this.f32095c, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.f32108p) {
                if (this.f32110r) {
                    throw c0.n(this.f32095c, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.f32109q) {
                    throw c0.n(this.f32095c, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f32097e.length;
            this.f32115w = new s[length];
            int i10 = length - 1;
            int i11 = 0;
            while (i11 < length) {
                this.f32115w[i11] = f(i11, this.f32098f[i11], this.f32097e[i11], i11 == i10);
                i11++;
            }
            if (this.f32111s == null && !this.f32106n) {
                throw c0.n(this.f32095c, "Missing either @%s URL or @Url parameter.", this.f32107o);
            }
            boolean z10 = this.f32109q;
            if (!z10 && !this.f32110r && !this.f32108p && this.f32101i) {
                throw c0.n(this.f32095c, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z10 && !this.f32099g) {
                throw c0.n(this.f32095c, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.f32110r || this.f32100h) {
                return new w(this);
            }
            throw c0.n(this.f32095c, "Multipart method must contain at least one @Part.", new Object[0]);
        }

        public final mv.y c(String[] strArr, boolean z10) {
            mv.y.a aVar = new mv.y.a();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw c0.n(this.f32095c, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.f32113u = mv.b0.e(strTrim);
                    } catch (IllegalArgumentException e10) {
                        throw c0.o(this.f32095c, e10, "Malformed content type: %s", strTrim);
                    }
                } else if (z10) {
                    aVar.e(strSubstring, strTrim);
                } else {
                    aVar.a(strSubstring, strTrim);
                }
            }
            return aVar.f();
        }

        public final void d(String str, String str2, boolean z10) {
            String str3 = this.f32107o;
            if (str3 != null) {
                throw c0.n(this.f32095c, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f32107o = str;
            this.f32108p = z10;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (f32092y.matcher(strSubstring).find()) {
                    throw c0.n(this.f32095c, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f32111s = str2;
            this.f32114v = h(str2);
        }

        public final void e(Annotation annotation) {
            if (annotation instanceof vw.b) {
                d("DELETE", ((vw.b) annotation).value(), false);
                return;
            }
            if (annotation instanceof vw.f) {
                d("GET", ((vw.f) annotation).value(), false);
                return;
            }
            if (annotation instanceof vw.g) {
                d("HEAD", ((vw.g) annotation).value(), false);
                return;
            }
            if (annotation instanceof vw.n) {
                d("PATCH", ((vw.n) annotation).value(), true);
                return;
            }
            if (annotation instanceof vw.o) {
                d("POST", ((vw.o) annotation).value(), true);
                return;
            }
            if (annotation instanceof vw.p) {
                d("PUT", ((vw.p) annotation).value(), true);
                return;
            }
            if (annotation instanceof vw.m) {
                d("OPTIONS", ((vw.m) annotation).value(), false);
                return;
            }
            if (annotation instanceof vw.h) {
                vw.h hVar = (vw.h) annotation;
                d(hVar.method(), hVar.path(), hVar.hasBody());
                return;
            }
            if (annotation instanceof vw.k) {
                vw.k kVar = (vw.k) annotation;
                String[] strArrValue = kVar.value();
                if (strArrValue.length == 0) {
                    throw c0.n(this.f32095c, "@Headers annotation is empty.", new Object[0]);
                }
                this.f32112t = c(strArrValue, kVar.allowUnsafeNonAsciiValues());
                return;
            }
            if (annotation instanceof vw.l) {
                if (this.f32109q) {
                    throw c0.n(this.f32095c, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f32110r = true;
            } else if (annotation instanceof vw.e) {
                if (this.f32110r) {
                    throw c0.n(this.f32095c, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f32109q = true;
            }
        }

        public final s<?> f(int i10, Type type, Annotation[] annotationArr, boolean z10) {
            s<?> sVar;
            if (annotationArr != null) {
                sVar = null;
                for (Annotation annotation : annotationArr) {
                    s<?> sVarG = g(i10, type, annotationArr, annotation);
                    if (sVarG != null) {
                        if (sVar != null) {
                            throw c0.p(this.f32095c, i10, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        sVar = sVarG;
                    }
                }
            } else {
                sVar = null;
            }
            if (sVar != null) {
                return sVar;
            }
            if (z10) {
                try {
                    if (c0.h(type) == eu.b.class) {
                        this.f32116x = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw c0.p(this.f32095c, i10, "No Retrofit annotation found.", new Object[0]);
        }

        public final s<?> g(int i10, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof vw.y) {
                j(i10, type);
                if (this.f32106n) {
                    throw c0.p(this.f32095c, i10, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f32102j) {
                    throw c0.p(this.f32095c, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f32103k) {
                    throw c0.p(this.f32095c, i10, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f32104l) {
                    throw c0.p(this.f32095c, i10, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f32105m) {
                    throw c0.p(this.f32095c, i10, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f32111s != null) {
                    throw c0.p(this.f32095c, i10, "@Url cannot be used with @%s URL", this.f32107o);
                }
                this.f32106n = true;
                if (type == mv.z.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new s.p(this.f32095c, i10);
                }
                throw c0.p(this.f32095c, i10, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof vw.s) {
                j(i10, type);
                if (this.f32103k) {
                    throw c0.p(this.f32095c, i10, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f32104l) {
                    throw c0.p(this.f32095c, i10, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f32105m) {
                    throw c0.p(this.f32095c, i10, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f32106n) {
                    throw c0.p(this.f32095c, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f32111s == null) {
                    throw c0.p(this.f32095c, i10, "@Path can only be used with relative url on @%s", this.f32107o);
                }
                this.f32102j = true;
                vw.s sVar = (vw.s) annotation;
                String strValue = sVar.value();
                i(i10, strValue);
                return new s.k(this.f32095c, i10, strValue, this.f32094a.j(type, annotationArr), sVar.encoded());
            }
            if (annotation instanceof vw.t) {
                j(i10, type);
                vw.t tVar = (vw.t) annotation;
                String strValue2 = tVar.value();
                boolean zEncoded = tVar.encoded();
                Class<?> clsH = c0.h(type);
                this.f32103k = true;
                if (!Iterable.class.isAssignableFrom(clsH)) {
                    if (!clsH.isArray()) {
                        return new s.l(strValue2, this.f32094a.j(type, annotationArr), zEncoded);
                    }
                    return new s.l(strValue2, this.f32094a.j(a(clsH.getComponentType()), annotationArr), zEncoded).b();
                }
                if (type instanceof ParameterizedType) {
                    return new s.l(strValue2, this.f32094a.j(c0.g(0, (ParameterizedType) type), annotationArr), zEncoded).c();
                }
                throw c0.p(this.f32095c, i10, clsH.getSimpleName() + " must include generic type (e.g., " + clsH.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof vw.v) {
                j(i10, type);
                boolean zEncoded2 = ((vw.v) annotation).encoded();
                Class<?> clsH2 = c0.h(type);
                this.f32104l = true;
                if (!Iterable.class.isAssignableFrom(clsH2)) {
                    if (!clsH2.isArray()) {
                        return new s.n(this.f32094a.j(type, annotationArr), zEncoded2);
                    }
                    return new s.n(this.f32094a.j(a(clsH2.getComponentType()), annotationArr), zEncoded2).b();
                }
                if (type instanceof ParameterizedType) {
                    return new s.n(this.f32094a.j(c0.g(0, (ParameterizedType) type), annotationArr), zEncoded2).c();
                }
                throw c0.p(this.f32095c, i10, clsH2.getSimpleName() + " must include generic type (e.g., " + clsH2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof vw.u) {
                j(i10, type);
                Class<?> clsH3 = c0.h(type);
                this.f32105m = true;
                if (!Map.class.isAssignableFrom(clsH3)) {
                    throw c0.p(this.f32095c, i10, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeI = c0.i(type, clsH3, Map.class);
                if (!(typeI instanceof ParameterizedType)) {
                    throw c0.p(this.f32095c, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeI;
                Type typeG = c0.g(0, parameterizedType);
                if (String.class == typeG) {
                    return new s.m(this.f32095c, i10, this.f32094a.j(c0.g(1, parameterizedType), annotationArr), ((vw.u) annotation).encoded());
                }
                throw c0.p(this.f32095c, i10, "@QueryMap keys must be of type String: " + typeG, new Object[0]);
            }
            if (annotation instanceof vw.i) {
                j(i10, type);
                vw.i iVar = (vw.i) annotation;
                String strValue3 = iVar.value();
                Class<?> clsH4 = c0.h(type);
                if (!Iterable.class.isAssignableFrom(clsH4)) {
                    if (!clsH4.isArray()) {
                        return new s.f(strValue3, this.f32094a.j(type, annotationArr), iVar.allowUnsafeNonAsciiValues());
                    }
                    return new s.f(strValue3, this.f32094a.j(a(clsH4.getComponentType()), annotationArr), iVar.allowUnsafeNonAsciiValues()).b();
                }
                if (type instanceof ParameterizedType) {
                    return new s.f(strValue3, this.f32094a.j(c0.g(0, (ParameterizedType) type), annotationArr), iVar.allowUnsafeNonAsciiValues()).c();
                }
                throw c0.p(this.f32095c, i10, clsH4.getSimpleName() + " must include generic type (e.g., " + clsH4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof vw.j) {
                if (type == mv.y.class) {
                    return new s.h(this.f32095c, i10);
                }
                j(i10, type);
                Class<?> clsH5 = c0.h(type);
                if (!Map.class.isAssignableFrom(clsH5)) {
                    throw c0.p(this.f32095c, i10, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                }
                Type typeI2 = c0.i(type, clsH5, Map.class);
                if (!(typeI2 instanceof ParameterizedType)) {
                    throw c0.p(this.f32095c, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeI2;
                Type typeG2 = c0.g(0, parameterizedType2);
                if (String.class == typeG2) {
                    return new s.g(this.f32095c, i10, this.f32094a.j(c0.g(1, parameterizedType2), annotationArr), ((vw.j) annotation).allowUnsafeNonAsciiValues());
                }
                throw c0.p(this.f32095c, i10, "@HeaderMap keys must be of type String: " + typeG2, new Object[0]);
            }
            if (annotation instanceof vw.c) {
                j(i10, type);
                if (!this.f32109q) {
                    throw c0.p(this.f32095c, i10, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                vw.c cVar = (vw.c) annotation;
                String strValue4 = cVar.value();
                boolean zEncoded3 = cVar.encoded();
                this.f32099g = true;
                Class<?> clsH6 = c0.h(type);
                if (!Iterable.class.isAssignableFrom(clsH6)) {
                    if (!clsH6.isArray()) {
                        return new s.d(strValue4, this.f32094a.j(type, annotationArr), zEncoded3);
                    }
                    return new s.d(strValue4, this.f32094a.j(a(clsH6.getComponentType()), annotationArr), zEncoded3).b();
                }
                if (type instanceof ParameterizedType) {
                    return new s.d(strValue4, this.f32094a.j(c0.g(0, (ParameterizedType) type), annotationArr), zEncoded3).c();
                }
                throw c0.p(this.f32095c, i10, clsH6.getSimpleName() + " must include generic type (e.g., " + clsH6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof vw.d) {
                j(i10, type);
                if (!this.f32109q) {
                    throw c0.p(this.f32095c, i10, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsH7 = c0.h(type);
                if (!Map.class.isAssignableFrom(clsH7)) {
                    throw c0.p(this.f32095c, i10, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeI3 = c0.i(type, clsH7, Map.class);
                if (!(typeI3 instanceof ParameterizedType)) {
                    throw c0.p(this.f32095c, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeI3;
                Type typeG3 = c0.g(0, parameterizedType3);
                if (String.class == typeG3) {
                    h hVarJ = this.f32094a.j(c0.g(1, parameterizedType3), annotationArr);
                    this.f32099g = true;
                    return new s.e(this.f32095c, i10, hVarJ, ((vw.d) annotation).encoded());
                }
                throw c0.p(this.f32095c, i10, "@FieldMap keys must be of type String: " + typeG3, new Object[0]);
            }
            if (!(annotation instanceof vw.q)) {
                if (annotation instanceof vw.r) {
                    j(i10, type);
                    if (!this.f32110r) {
                        throw c0.p(this.f32095c, i10, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                    }
                    this.f32100h = true;
                    Class<?> clsH8 = c0.h(type);
                    if (!Map.class.isAssignableFrom(clsH8)) {
                        throw c0.p(this.f32095c, i10, "@PartMap parameter type must be Map.", new Object[0]);
                    }
                    Type typeI4 = c0.i(type, clsH8, Map.class);
                    if (!(typeI4 instanceof ParameterizedType)) {
                        throw c0.p(this.f32095c, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    ParameterizedType parameterizedType4 = (ParameterizedType) typeI4;
                    Type typeG4 = c0.g(0, parameterizedType4);
                    if (String.class == typeG4) {
                        Type typeG5 = c0.g(1, parameterizedType4);
                        if (mv.c0.c.class.isAssignableFrom(c0.h(typeG5))) {
                            throw c0.p(this.f32095c, i10, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                        }
                        return new s.j(this.f32095c, i10, this.f32094a.h(typeG5, annotationArr, this.f32096d), ((vw.r) annotation).encoding());
                    }
                    throw c0.p(this.f32095c, i10, "@PartMap keys must be of type String: " + typeG4, new Object[0]);
                }
                if (annotation instanceof vw.a) {
                    j(i10, type);
                    if (this.f32109q || this.f32110r) {
                        throw c0.p(this.f32095c, i10, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                    }
                    if (this.f32101i) {
                        throw c0.p(this.f32095c, i10, "Multiple @Body method annotations found.", new Object[0]);
                    }
                    try {
                        h hVarH = this.f32094a.h(type, annotationArr, this.f32096d);
                        this.f32101i = true;
                        return new s.c(this.f32095c, i10, hVarH);
                    } catch (RuntimeException e10) {
                        throw c0.q(this.f32095c, e10, i10, "Unable to create @Body converter for %s", type);
                    }
                }
                if (!(annotation instanceof vw.x)) {
                    return null;
                }
                j(i10, type);
                Class<?> clsA = a(c0.h(type));
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    s<?> sVar2 = this.f32115w[i11];
                    if ((sVar2 instanceof s.q) && ((s.q) sVar2).f32064a.equals(clsA)) {
                        throw c0.p(this.f32095c, i10, "@Tag type " + clsA.getName() + " is duplicate of " + t.b.a(this.f32095c, i11) + " and would always overwrite its value.", new Object[0]);
                    }
                }
                return new s.q(clsA);
            }
            j(i10, type);
            if (!this.f32110r) {
                throw c0.p(this.f32095c, i10, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            }
            vw.q qVar = (vw.q) annotation;
            this.f32100h = true;
            String strValue5 = qVar.value();
            Class<?> clsH9 = c0.h(type);
            if (strValue5.isEmpty()) {
                if (!Iterable.class.isAssignableFrom(clsH9)) {
                    if (clsH9.isArray()) {
                        if (mv.c0.c.class.isAssignableFrom(clsH9.getComponentType())) {
                            return s.o.f32062a.b();
                        }
                        throw c0.p(this.f32095c, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (mv.c0.c.class.isAssignableFrom(clsH9)) {
                        return s.o.f32062a;
                    }
                    throw c0.p(this.f32095c, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                if (type instanceof ParameterizedType) {
                    if (mv.c0.c.class.isAssignableFrom(c0.h(c0.g(0, (ParameterizedType) type)))) {
                        return s.o.f32062a.c();
                    }
                    throw c0.p(this.f32095c, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                throw c0.p(this.f32095c, i10, clsH9.getSimpleName() + " must include generic type (e.g., " + clsH9.getSimpleName() + "<String>)", new Object[0]);
            }
            mv.y yVarF = mv.y.f("Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", qVar.encoding());
            if (!Iterable.class.isAssignableFrom(clsH9)) {
                if (!clsH9.isArray()) {
                    if (mv.c0.c.class.isAssignableFrom(clsH9)) {
                        throw c0.p(this.f32095c, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new s.i(this.f32095c, i10, yVarF, this.f32094a.h(type, annotationArr, this.f32096d));
                }
                Class<?> clsA2 = a(clsH9.getComponentType());
                if (mv.c0.c.class.isAssignableFrom(clsA2)) {
                    throw c0.p(this.f32095c, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new s.i(this.f32095c, i10, yVarF, this.f32094a.h(clsA2, annotationArr, this.f32096d)).b();
            }
            if (type instanceof ParameterizedType) {
                Type typeG6 = c0.g(0, (ParameterizedType) type);
                if (mv.c0.c.class.isAssignableFrom(c0.h(typeG6))) {
                    throw c0.p(this.f32095c, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new s.i(this.f32095c, i10, yVarF, this.f32094a.h(typeG6, annotationArr, this.f32096d)).c();
            }
            throw c0.p(this.f32095c, i10, clsH9.getSimpleName() + " must include generic type (e.g., " + clsH9.getSimpleName() + "<String>)", new Object[0]);
        }

        public final void i(int i10, String str) {
            if (!f32093z.matcher(str).matches()) {
                throw c0.p(this.f32095c, i10, "@Path parameter name must match %s. Found: %s", f32092y.pattern(), str);
            }
            if (!this.f32114v.contains(str)) {
                throw c0.p(this.f32095c, i10, "URL \"%s\" does not contain \"{%s}\".", this.f32111s, str);
            }
        }

        public final void j(int i10, Type type) {
            if (c0.j(type)) {
                throw c0.p(this.f32095c, i10, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    public w(a aVar) {
        this.f32081a = aVar.b;
        this.b = aVar.f32095c;
        this.f32082c = aVar.f32094a.f32120c;
        this.f32083d = aVar.f32107o;
        this.f32084e = aVar.f32111s;
        this.f32085f = aVar.f32112t;
        this.f32086g = aVar.f32113u;
        this.f32087h = aVar.f32108p;
        this.f32088i = aVar.f32109q;
        this.f32089j = aVar.f32110r;
        this.f32090k = aVar.f32115w;
        this.f32091l = aVar.f32116x;
    }

    public static w b(y yVar, Class<?> cls, Method method) {
        return new a(yVar, cls, method).b();
    }

    public f0 a(Object obj, Object[] objArr) {
        s<?>[] sVarArr = this.f32090k;
        int length = objArr.length;
        if (length != sVarArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + sVarArr.length + ")");
        }
        v vVar = new v(this.f32083d, this.f32082c, this.f32084e, this.f32085f, this.f32086g, this.f32087h, this.f32088i, this.f32089j);
        if (this.f32091l) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(objArr[i10]);
            sVarArr[i10].a(vVar, objArr[i10]);
        }
        return vVar.k().r(o.class, new o(this.f32081a, obj, this.b, arrayList)).b();
    }
}
