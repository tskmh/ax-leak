package qt;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: qt.a$a, reason: collision with other inner class name */
    public static class C0596a extends a {
        @Override // qt.a
        @NonNull
        public String b(@NonNull String str) {
            return str;
        }

        public C0596a() {
        }
    }

    @NonNull
    public static a a() {
        return new C0596a();
    }

    @NonNull
    public abstract String b(@NonNull String str);
}
