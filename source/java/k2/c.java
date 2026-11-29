package k2;

import android.annotation.SuppressLint;
import android.app.ActivityOptions;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class c {

    public static class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ActivityOptions f21023a;

        public a(ActivityOptions activityOptions) {
            this.f21023a = activityOptions;
        }

        @Override // k2.c
        @SuppressLint({"WrongConstant"})
        public c b(int i10) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 34) {
                this.f21023a.setPendingIntentBackgroundActivityStartMode(i10);
                return this;
            }
            if (i11 >= 33) {
                this.f21023a.setPendingIntentBackgroundActivityLaunchAllowed(i10 != 2);
            }
            return this;
        }

        @Override // k2.c
        public Bundle c() {
            return this.f21023a.toBundle();
        }
    }

    public static c a() {
        return new a(ActivityOptions.makeBasic());
    }

    public c b(int i10) {
        throw null;
    }

    public Bundle c() {
        throw null;
    }
}
