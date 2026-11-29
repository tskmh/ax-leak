package o2;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class b extends x8.a<b> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f26757e;

    public b() {
        super("Parameter");
    }

    @NonNull
    public b l(@NonNull String... strArr) {
        this.f26757e = strArr;
        return b("value", strArr);
    }
}
