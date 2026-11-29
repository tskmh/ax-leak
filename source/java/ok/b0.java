package ok;

import com.github.luben.zstd.BuildConfig;
import java.util.Locale;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class b0 {
    public static String a(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    public static String b(Object obj) {
        return obj == null ? BuildConfig.FLAVOR : String.valueOf(obj);
    }
}
