package yd;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f37766a;

    static {
        new HashSet(Arrays.asList("native", "unity"));
        f37766a = new HashMap();
        new zd.i("PlayCoreVersion");
    }

    public static synchronized Map a() {
        Map map;
        map = f37766a;
        map.put("java", 20002);
        return map;
    }
}
