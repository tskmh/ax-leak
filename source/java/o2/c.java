package o2;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class c extends x8.a<c> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a[] f26758e;

    public c() {
        super("Shortcut");
    }

    @NonNull
    public c l(@NonNull a... aVarArr) {
        this.f26758e = aVarArr;
        return c("capability", aVarArr);
    }

    @NonNull
    public c m(@NonNull String str) {
        d(str);
        return b("shortcutDescription", str);
    }

    @NonNull
    public c n(@NonNull String str) {
        g(str);
        return b("shortcutLabel", str);
    }

    @NonNull
    public c o(@NonNull String str) {
        return b("shortcutUrl", str);
    }
}
