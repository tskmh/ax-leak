package lg;

import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Field f22111a;

    public b(Field field) {
        Objects.requireNonNull(field);
        this.f22111a = field;
    }

    public String toString() {
        return this.f22111a.toString();
    }
}
