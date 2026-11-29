package v9;

import android.os.StrictMode;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class s {
    public static StrictMode.VmPolicy.Builder a(StrictMode.VmPolicy.Builder builder) {
        return builder.permitUnsafeIntentLaunch();
    }
}
