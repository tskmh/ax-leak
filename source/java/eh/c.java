package eh;

import com.roblox.engine.jni.NativeGLInterface;
import java.util.function.Supplier;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final /* synthetic */ class c implements Supplier {
    @Override // java.util.function.Supplier
    public final Object get() {
        return NativeGLInterface.getIxpEnrolledExperiments();
    }
}
