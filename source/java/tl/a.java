package tl;

import android.app.Activity;
import android.app.Activity$ScreenCaptureCallback;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.roblox.protocols.bugreporterplatforminterface.generated.BugReporterTriggerType;
import com.roblox.protocols.bugreporterplatforminterface.generated.IBugReporterCore;
import com.roblox.protocols.bugreporterplatforminterface.generated.IPlatformBugReporter;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class a extends IPlatformBugReporter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<Activity> f32560a;
    public final Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Activity$ScreenCaptureCallback f32561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBugReporterCore f32563e;

    /* JADX INFO: renamed from: tl.a$a, reason: collision with other inner class name */
    public class C0654a implements Activity$ScreenCaptureCallback {
        public C0654a() {
        }

        public void onScreenCaptured() {
            a.this.c(BugReporterTriggerType.SCREENSHOT);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f32565a = new a();
    }

    public static a b() {
        return b.f32565a;
    }

    public final void c(BugReporterTriggerType bugReporterTriggerType) {
        IBugReporterCore iBugReporterCore = this.f32563e;
        if (iBugReporterCore != null) {
            iBugReporterCore.requestBugReport(bugReporterTriggerType);
        }
    }

    public void d(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 34) {
            if (this.f32562d) {
                Log.w("BugReporterProtocolV2", "Unbalanced calls to start and stop. Already started.");
                return;
            }
            this.f32560a = new WeakReference<>(activity);
            C0654a c0654a = new C0654a();
            this.f32561c = c0654a;
            activity.registerScreenCaptureCallback(this.b, c0654a);
            this.f32562d = true;
        }
    }

    public void e() {
        if (Build.VERSION.SDK_INT >= 34) {
            if (!this.f32562d) {
                Log.w("BugReporterProtocolV2", "Unbalanced calls to start and stop. Not started.");
                return;
            }
            this.f32562d = false;
            Activity activity = this.f32560a.get();
            if (activity != null) {
                activity.unregisterScreenCaptureCallback(this.f32561c);
            } else {
                Log.w("BugReporterProtocolV2", "Could not stop listening. Activity is null");
            }
            this.f32561c = null;
            this.f32560a = null;
        }
    }

    @Override // com.roblox.protocols.bugreporterplatforminterface.generated.IPlatformBugReporter
    public boolean isAvailable() {
        return true;
    }

    public a() {
        this.b = Executors.newSingleThreadExecutor();
        this.f32562d = false;
        this.f32563e = null;
        this.f32563e = IBugReporterCore.setPlatformImpl(this);
    }
}
