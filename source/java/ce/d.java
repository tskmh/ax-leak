package ce;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f4963a;
    public final List b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f4964a = new ArrayList();
        public final List b = new ArrayList();

        public /* synthetic */ a(p pVar) {
        }

        public a a(String str) {
            this.f4964a.add(str);
            return this;
        }

        @NonNull
        public d b() {
            return new d(this, null);
        }
    }

    public /* synthetic */ d(a aVar, q qVar) {
        this.f4963a = new ArrayList(aVar.f4964a);
        this.b = new ArrayList(aVar.b);
    }

    @NonNull
    public static a c() {
        return new a(null);
    }

    public List<Locale> a() {
        return this.b;
    }

    public List<String> b() {
        return this.f4963a;
    }

    public String toString() {
        return String.format("SplitInstallRequest{modulesNames=%s,languages=%s}", this.f4963a, this.b);
    }
}
