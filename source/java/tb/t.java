package tb;

import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Task f32348a;
    public final /* synthetic */ u b;

    public t(u uVar, Task task) {
        this.b = uVar;
        this.f32348a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f32348a.l()) {
            this.b.f32350c.r();
            return;
        }
        try {
            this.b.f32350c.q(this.b.b.then(this.f32348a));
        } catch (i e10) {
            if (e10.getCause() instanceof Exception) {
                this.b.f32350c.p((Exception) e10.getCause());
            } else {
                this.b.f32350c.p(e10);
            }
        } catch (Exception e11) {
            this.b.f32350c.p(e11);
        }
    }
}
