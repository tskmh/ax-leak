package yf;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public interface j {

    public enum a {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f37891a;

        a(int i10) {
            this.f37891a = i10;
        }

        public int b() {
            return this.f37891a;
        }
    }

    @NonNull
    a b(@NonNull String str);
}
