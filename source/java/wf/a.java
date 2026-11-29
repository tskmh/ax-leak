package wf;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35781a;
    public d.a b = d.a.DEFAULT;

    /* JADX INFO: renamed from: wf.a$a, reason: collision with other inner class name */
    public static final class C0740a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35782a;
        public final d.a b;

        public C0740a(int i10, d.a aVar) {
            this.f35782a = i10;
            this.b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f35782a == dVar.tag() && this.b.equals(dVar.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f35782a) + (this.b.hashCode() ^ 2041407134);
        }

        @Override // wf.d
        public d.a intEncoding() {
            return this.b;
        }

        @Override // wf.d
        public int tag() {
            return this.f35782a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f35782a + "intEncoding=" + this.b + ')';
        }
    }

    public static a b() {
        return new a();
    }

    public d a() {
        return new C0740a(this.f35781a, this.b);
    }

    public a c(int i10) {
        this.f35781a = i10;
        return this;
    }
}
