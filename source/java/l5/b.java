package l5;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public interface b<T> {
    @NonNull
    List<Class<? extends b<?>>> a();

    @NonNull
    T create(@NonNull Context context);
}
