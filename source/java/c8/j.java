package c8;

import android.annotation.SuppressLint;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class j {
    @SuppressLint({"ThreadPoolCreation"})
    public static Executor a() {
        return new m(Executors.newSingleThreadExecutor());
    }
}
