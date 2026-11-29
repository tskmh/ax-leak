package h8;

import java.lang.Throwable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public interface a<TInput, TResult, TException extends Throwable> {
    TResult apply(TInput tinput);
}
