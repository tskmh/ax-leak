package wa;

import android.content.ContentResolver;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class g {
    public static final Map b = new w1.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f35747c = {"key", "value"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f35748a;

    public static synchronized void a() {
        Map map = b;
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            ContentResolver contentResolver = ((g) it.next()).f35748a;
            throw null;
        }
        map.clear();
    }
}
