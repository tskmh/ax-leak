package sw;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Executor f32065a;
    public static final u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f32066c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            f32065a = null;
            b = new u();
            f32066c = new c();
        } else if (property.equals("Dalvik")) {
            f32065a = new a();
            b = new u.a();
            f32066c = new c.a();
        } else {
            f32065a = null;
            b = new u.b();
            f32066c = new c.a();
        }
    }
}
