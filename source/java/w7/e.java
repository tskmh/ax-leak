package w7;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f35635a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f35636a;

        public /* synthetic */ a(k1 k1Var) {
        }

        @NonNull
        public e a() {
            String str = this.f35636a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            e eVar = new e(null);
            eVar.f35635a = str;
            return eVar;
        }

        @NonNull
        public a b(@NonNull String str) {
            this.f35636a = str;
            return this;
        }
    }

    public /* synthetic */ e(k1 k1Var) {
    }

    @NonNull
    public static a b() {
        return new a(null);
    }

    @NonNull
    public String a() {
        return this.f35635a;
    }
}
