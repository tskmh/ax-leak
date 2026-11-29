package androidx.p000lifecycle;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface GenericLifecycleObserver extends LifecycleObserver {
    void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event);
}
