package androidx.datastore.preferences.protobuf;

import androidx.core.internal.view.SupportMenu;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class o {
    public static volatile o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f2056c = new o(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<a, x.e<?, ?>> f2057a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f2058a;
        public final int b;

        public a(Object obj, int i10) {
            this.f2058a = obj;
            this.b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2058a == aVar.f2058a && this.b == aVar.b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f2058a) * SupportMenu.USER_MASK) + this.b;
        }
    }

    public o() {
        this.f2057a = new HashMap();
    }

    public static o b() {
        o oVarA;
        if (c1.f1960d) {
            return f2056c;
        }
        o oVar = b;
        if (oVar != null) {
            return oVar;
        }
        synchronized (o.class) {
            try {
                oVarA = b;
                if (oVarA == null) {
                    oVarA = n.a();
                    b = oVarA;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return oVarA;
    }

    public <ContainingType extends r0> x.e<ContainingType, ?> a(ContainingType containingtype, int i10) {
        return (x.e) this.f2057a.get(new a(containingtype, i10));
    }

    public o(boolean z10) {
        this.f2057a = Collections.EMPTY_MAP;
    }
}
