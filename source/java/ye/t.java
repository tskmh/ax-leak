package ye;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f37863a;
    public final List<c> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f37864c;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList<c> f37865a = new ArrayList<>();
        public r b = r.b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f37866c = null;

        public b a(re.n nVar, int i10, String str, String str2) {
            ArrayList<c> arrayList = this.f37865a;
            if (arrayList == null) {
                throw new IllegalStateException("addEntry cannot be called after build()");
            }
            arrayList.add(new c(nVar, i10, str, str2));
            return this;
        }

        public t b() throws GeneralSecurityException {
            if (this.f37865a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            Integer num = this.f37866c;
            if (num != null && !c(num.intValue())) {
                throw new GeneralSecurityException("primary key ID is not present in entries");
            }
            t tVar = new t(this.b, Collections.unmodifiableList(this.f37865a), this.f37866c);
            this.f37865a = null;
            return tVar;
        }

        public final boolean c(int i10) {
            ArrayList<c> arrayList = this.f37865a;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                c cVar = arrayList.get(i11);
                i11++;
                if (cVar.a() == i10) {
                    return true;
                }
            }
            return false;
        }

        public b d(r rVar) {
            if (this.f37865a == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build()");
            }
            this.b = rVar;
            return this;
        }

        public b e(int i10) {
            if (this.f37865a == null) {
                throw new IllegalStateException("setPrimaryKeyId cannot be called after build()");
            }
            this.f37866c = Integer.valueOf(i10);
            return this;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final re.n f37867a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f37868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f37869d;

        public int a() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f37867a == cVar.f37867a && this.b == cVar.b && this.f37868c.equals(cVar.f37868c) && this.f37869d.equals(cVar.f37869d);
        }

        public int hashCode() {
            return Objects.hash(this.f37867a, Integer.valueOf(this.b), this.f37868c, this.f37869d);
        }

        public String toString() {
            return String.format("(status=%s, keyId=%s, keyType='%s', keyPrefix='%s')", this.f37867a, Integer.valueOf(this.b), this.f37868c, this.f37869d);
        }

        public c(re.n nVar, int i10, String str, String str2) {
            this.f37867a = nVar;
            this.b = i10;
            this.f37868c = str;
            this.f37869d = str2;
        }
    }

    public static b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f37863a.equals(tVar.f37863a) && this.b.equals(tVar.b) && Objects.equals(this.f37864c, tVar.f37864c);
    }

    public int hashCode() {
        return Objects.hash(this.f37863a, this.b);
    }

    public String toString() {
        return String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", this.f37863a, this.b, this.f37864c);
    }

    public t(r rVar, List<c> list, Integer num) {
        this.f37863a = rVar;
        this.b = list;
        this.f37864c = num;
    }
}
