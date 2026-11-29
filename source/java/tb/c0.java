package tb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f32318a;
    public final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f32319c;

    public c0(@NonNull Executor executor, @NonNull f fVar) {
        this.f32318a = executor;
        this.f32319c = fVar;
    }

    @Override // tb.h0
    public final void b(@NonNull Task task) {
        if (task.isSuccessful() || task.l()) {
            return;
        }
        synchronized (this.b) {
            try {
                if (this.f32319c == null) {
                    return;
                }
                this.f32318a.execute(new b0(this, task));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // tb.h0
    public final void zzc() {
        synchronized (this.b) {
            this.f32319c = null;
        }
    }
}
