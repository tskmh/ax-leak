package tb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class u implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f32349a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n0 f32350c;

    public u(@NonNull Executor executor, @NonNull c cVar, @NonNull n0 n0Var) {
        this.f32349a = executor;
        this.b = cVar;
        this.f32350c = n0Var;
    }

    @Override // tb.h0
    public final void b(@NonNull Task task) {
        this.f32349a.execute(new t(this, task));
    }

    @Override // tb.h0
    public final void zzc() {
        throw new UnsupportedOperationException();
    }
}
