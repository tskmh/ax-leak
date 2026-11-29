package androidx.p000lifecycle;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes4.dex */
@Deprecated
public interface LifecycleRegistryOwner extends LifecycleOwner {
    @Override // androidx.p000lifecycle.LifecycleOwner
    @NonNull
    LifecycleRegistry getLifecycle();
}
