package ye;

import re.l;
import ye.p0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class n<KeyT extends re.l, SerializationT extends p0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<KeyT> f37841a;
    public final Class<SerializationT> b;

    public class a extends n<KeyT, SerializationT> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b f37842c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f37842c = bVar;
        }

        @Override // ye.n
        public SerializationT d(KeyT keyt, re.d0 d0Var) {
            return (SerializationT) this.f37842c.a(keyt, d0Var);
        }
    }

    public interface b<KeyT extends re.l, SerializationT extends p0> {
        SerializationT a(KeyT keyt, re.d0 d0Var);
    }

    public /* synthetic */ n(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    public static <KeyT extends re.l, SerializationT extends p0> n<KeyT, SerializationT> a(b<KeyT, SerializationT> bVar, Class<KeyT> cls, Class<SerializationT> cls2) {
        return new a(cls, cls2, bVar);
    }

    public Class<KeyT> b() {
        return this.f37841a;
    }

    public Class<SerializationT> c() {
        return this.b;
    }

    public abstract SerializationT d(KeyT keyt, re.d0 d0Var);

    public n(Class<KeyT> cls, Class<SerializationT> cls2) {
        this.f37841a = cls;
        this.b = cls2;
    }
}
