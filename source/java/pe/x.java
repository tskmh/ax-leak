package pe;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public interface x<V> extends Future<V> {
    void a(Runnable runnable, Executor executor);
}
