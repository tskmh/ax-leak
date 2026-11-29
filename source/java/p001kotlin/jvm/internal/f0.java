package p001kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<Object> f21613a;

    public f0(int i10) {
        this.f21613a = new ArrayList<>(i10);
    }

    public void a(Object obj) {
        this.f21613a.add(obj);
    }

    public void b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.f21613a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f21613a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f21613a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f21613a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f21613a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public int c() {
        return this.f21613a.size();
    }

    public Object[] d(Object[] objArr) {
        return this.f21613a.toArray(objArr);
    }
}
