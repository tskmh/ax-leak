package jo;

import java.util.BitSet;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BitSet f20856a;

    /* JADX INFO: renamed from: jo.a$a, reason: collision with other inner class name */
    public static class C0390a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BitSet f20857a;

        public a b() {
            return new a(this);
        }

        public C0390a c(char c10) {
            if (c10 > 127) {
                throw new IllegalArgumentException("Can only match ASCII characters");
            }
            this.f20857a.set(c10);
            return this;
        }

        public C0390a d(char c10, char c11) {
            while (c10 <= c11) {
                c(c10);
                c10 = (char) (c10 + 1);
            }
            return this;
        }

        public C0390a(BitSet bitSet) {
            this.f20857a = bitSet;
        }
    }

    public static C0390a b() {
        return new C0390a(new BitSet());
    }

    @Override // jo.c
    public boolean a(char c10) {
        return this.f20856a.get(c10);
    }

    public C0390a c() {
        return new C0390a((BitSet) this.f20856a.clone());
    }

    public a(C0390a c0390a) {
        this.f20856a = c0390a.f20857a;
    }
}
