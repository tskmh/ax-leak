package w7;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f35625a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f35626a;

        public /* synthetic */ a(r rVar) {
        }

        @NonNull
        public b a() {
            String str = this.f35626a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            b bVar = new b(null);
            bVar.f35625a = str;
            return bVar;
        }

        @NonNull
        public a b(@NonNull String str) {
            this.f35626a = str;
            return this;
        }
    }

    public /* synthetic */ b(r rVar) {
    }

    @NonNull
    public static a b() {
        return new a(null);
    }

    @NonNull
    public String a() {
        return this.f35625a;
    }
}
