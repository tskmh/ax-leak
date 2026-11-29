package lt;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public interface k {

    public interface a {
        @NonNull
        <N extends eo.s> a a(@NonNull Class<N> cls, t tVar);

        @NonNull
        k build();
    }

    <N extends eo.s> t a(@NonNull Class<N> cls);
}
