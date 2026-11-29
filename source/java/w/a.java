package w;

import android.os.Bundle;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f35461a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f35462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f35463d;

    /* JADX INFO: renamed from: w.a$a, reason: collision with other inner class name */
    public static final class C0728a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f35464a;
        public Integer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f35465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f35466d;

        public a a() {
            return new a(this.f35464a, this.b, this.f35465c, this.f35466d);
        }
    }

    public a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f35461a = num;
        this.b = num2;
        this.f35462c = num3;
        this.f35463d = num4;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f35461a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f35462c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f35463d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
