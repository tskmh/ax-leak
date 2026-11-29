package be;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class d implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "SplitCompatBackgroundThread");
    }
}
