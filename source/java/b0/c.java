package b0;

import android.hardware.camera2.params.DynamicRangeProfiles;
import g0.k0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<Long, k0> f3513a;
    public static final Map<k0, List<Long>> b;

    static {
        HashMap map = new HashMap();
        f3513a = map;
        HashMap map2 = new HashMap();
        b = map2;
        k0 k0Var = k0.f16899d;
        map.put(1L, k0Var);
        map2.put(k0Var, Collections.singletonList(1L));
        map.put(2L, k0.f16901f);
        map2.put((k0) map.get(2L), Collections.singletonList(2L));
        k0 k0Var2 = k0.f16902g;
        map.put(4L, k0Var2);
        map2.put(k0Var2, Collections.singletonList(4L));
        k0 k0Var3 = k0.f16903h;
        map.put(8L, k0Var3);
        map2.put(k0Var3, Collections.singletonList(8L));
        List<Long> listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator<Long> it = listAsList.iterator();
        while (it.hasNext()) {
            f3513a.put(it.next(), k0.f16904i);
        }
        b.put(k0.f16904i, listAsList);
        List<Long> listAsList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator<Long> it2 = listAsList2.iterator();
        while (it2.hasNext()) {
            f3513a.put(it2.next(), k0.f16905j);
        }
        b.put(k0.f16905j, listAsList2);
    }

    public static Long a(k0 k0Var, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = b.get(k0Var);
        if (list == null) {
            return null;
        }
        Set<Long> supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l10 : list) {
            if (supportedProfiles.contains(l10)) {
                return l10;
            }
        }
        return null;
    }

    public static k0 b(long j10) {
        return f3513a.get(Long.valueOf(j10));
    }
}
