package com.github.luben.zstd;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
abstract class SharedDictBase extends AutoCloseBase {
    public void finalize() {
        close();
    }
}
