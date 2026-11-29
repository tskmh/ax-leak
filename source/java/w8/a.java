package w8;

import android.os.Bundle;
import androidx.annotation.NonNull;
import o9.s;
import wa.f0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public interface a {

    /* JADX INFO: renamed from: w8.a$a, reason: collision with other inner class name */
    public static class C0737a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bundle f35725a = new Bundle();
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f35726c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f35727d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f35728e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f35729f;

        public C0737a(@NonNull String str) {
            this.b = str;
        }

        @NonNull
        public a a() {
            s.m(this.f35726c, "setObject is required before calling build().");
            s.m(this.f35727d, "setObject is required before calling build().");
            return new f0(this.b, this.f35726c, this.f35727d, this.f35728e, this.f35729f, this.f35725a);
        }

        @NonNull
        public C0737a b(@NonNull String str, @NonNull String str2) {
            s.l(str);
            s.l(str2);
            this.f35726c = str;
            this.f35727d = str2;
            return this;
        }
    }
}
