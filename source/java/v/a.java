package v;

import android.os.Bundle;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f34165a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f34166c;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f34167a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f34168c;

        public a a() {
            return new a(this.f34167a, this.b, this.f34168c);
        }
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f34165a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.b;
        if (num2 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f34166c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num3.intValue());
        }
        return bundle;
    }

    public a(Integer num, Integer num2, Integer num3) {
        this.f34165a = num;
        this.b = num2;
        this.f34166c = num3;
    }
}
