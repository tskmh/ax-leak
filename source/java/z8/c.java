package z8;

import android.os.Bundle;
import androidx.annotation.NonNull;
import o9.q;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c implements l9.a.d {

    @NonNull
    public static final c b = new c(new Bundle(), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f39213a;

    public /* synthetic */ c(Bundle bundle, i iVar) {
        this.f39213a = bundle;
    }

    @NonNull
    public final Bundle a() {
        return new Bundle(this.f39213a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return q.a(this.f39213a, ((c) obj).f39213a);
        }
        return false;
    }

    public final int hashCode() {
        return q.c(this.f39213a);
    }
}
