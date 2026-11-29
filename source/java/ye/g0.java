package ye;

import re.x;
import ye.p0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class g0<ParametersT extends re.x, SerializationT extends p0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<ParametersT> f37801a;
    public final Class<SerializationT> b;

    public class a extends g0<ParametersT, SerializationT> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b f37802c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f37802c = bVar;
        }

        @Override // ye.g0
        public SerializationT d(ParametersT parameterst) {
            return (SerializationT) this.f37802c.a(parameterst);
        }
    }

    public interface b<ParametersT extends re.x, SerializationT extends p0> {
        SerializationT a(ParametersT parameterst);
    }

    public /* synthetic */ g0(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    public static <ParametersT extends re.x, SerializationT extends p0> g0<ParametersT, SerializationT> a(b<ParametersT, SerializationT> bVar, Class<ParametersT> cls, Class<SerializationT> cls2) {
        return new a(cls, cls2, bVar);
    }

    public Class<ParametersT> b() {
        return this.f37801a;
    }

    public Class<SerializationT> c() {
        return this.b;
    }

    public abstract SerializationT d(ParametersT parameterst);

    public g0(Class<ParametersT> cls, Class<SerializationT> cls2) {
        this.f37801a = cls;
        this.b = cls2;
    }
}
