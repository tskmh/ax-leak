package z;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class r2 implements n0.m3 {
    public k3 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<n0.r3> f38629c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile n0.o3 f38631e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f38628a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f38630d = false;

    public r2(k3 k3Var, List<n0.r3> list) {
        x2.g.b(k3Var.f38491j == k3.c.OPENED, "CaptureSession state must be OPENED. Current state:" + k3Var.f38491j);
        this.b = k3Var;
        this.f38629c = Collections.unmodifiableList(new ArrayList(list));
    }

    public void a() {
        synchronized (this.f38628a) {
            this.f38630d = true;
            this.b = null;
            this.f38631e = null;
            this.f38629c = null;
        }
    }

    public void b(n0.o3 o3Var) {
        synchronized (this.f38628a) {
            this.f38631e = o3Var;
        }
    }
}
