package sw;

import android.annotation.TargetApi;
import androidx.core.view.MotionEventCompat;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class c {

    @TargetApi(MotionEventCompat.AXIS_DISTANCE)
    public static final class a extends c {
        @Override // sw.c
        public List<? extends e.a> a(Executor executor) {
            return Arrays.asList(new g(), new i(executor));
        }

        @Override // sw.c
        public List<? extends h.a> b() {
            return Collections.singletonList(new r());
        }
    }

    public List<? extends e.a> a(Executor executor) {
        return Collections.singletonList(new i(executor));
    }

    public List<? extends h.a> b() {
        return Collections.EMPTY_LIST;
    }
}
