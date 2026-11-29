package k2;

import android.app.Person;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;
import com.github.luben.zstd.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f21133a;
    public IconCompat b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f21135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21137f;

    public static class a {
        public static r a(PersistableBundle persistableBundle) {
            return new c().f(persistableBundle.getString("name")).g(persistableBundle.getString("uri")).e(persistableBundle.getString("key")).b(persistableBundle.getBoolean("isBot")).d(persistableBundle.getBoolean("isImportant")).a();
        }

        public static PersistableBundle b(r rVar) {
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = rVar.f21133a;
            persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
            persistableBundle.putString("uri", rVar.f21134c);
            persistableBundle.putString("key", rVar.f21135d);
            persistableBundle.putBoolean("isBot", rVar.f21136e);
            persistableBundle.putBoolean("isImportant", rVar.f21137f);
            return persistableBundle;
        }
    }

    public static class b {
        public static Person a(r rVar) {
            return new Person.Builder().setName(rVar.d()).setIcon(rVar.b() != null ? rVar.b().o() : null).setUri(rVar.e()).setKey(rVar.c()).setBot(rVar.f()).setImportant(rVar.g()).build();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CharSequence f21138a;
        public IconCompat b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f21139c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f21140d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f21141e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f21142f;

        public r a() {
            return new r(this);
        }

        public c b(boolean z10) {
            this.f21141e = z10;
            return this;
        }

        public c c(IconCompat iconCompat) {
            this.b = iconCompat;
            return this;
        }

        public c d(boolean z10) {
            this.f21142f = z10;
            return this;
        }

        public c e(String str) {
            this.f21140d = str;
            return this;
        }

        public c f(CharSequence charSequence) {
            this.f21138a = charSequence;
            return this;
        }

        public c g(String str) {
            this.f21139c = str;
            return this;
        }
    }

    public r(c cVar) {
        this.f21133a = cVar.f21138a;
        this.b = cVar.b;
        this.f21134c = cVar.f21139c;
        this.f21135d = cVar.f21140d;
        this.f21136e = cVar.f21141e;
        this.f21137f = cVar.f21142f;
    }

    public static r a(PersistableBundle persistableBundle) {
        return a.a(persistableBundle);
    }

    public IconCompat b() {
        return this.b;
    }

    public String c() {
        return this.f21135d;
    }

    public CharSequence d() {
        return this.f21133a;
    }

    public String e() {
        return this.f21134c;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        String strC = c();
        String strC2 = rVar.c();
        if (strC == null && strC2 == null) {
            return Objects.equals(Objects.toString(d()), Objects.toString(rVar.d())) && Objects.equals(e(), rVar.e()) && Boolean.valueOf(f()).equals(Boolean.valueOf(rVar.f())) && Boolean.valueOf(g()).equals(Boolean.valueOf(rVar.g()));
        }
        return Objects.equals(strC, strC2);
    }

    public boolean f() {
        return this.f21136e;
    }

    public boolean g() {
        return this.f21137f;
    }

    public String h() {
        String str = this.f21134c;
        if (str != null) {
            return str;
        }
        if (this.f21133a == null) {
            return BuildConfig.FLAVOR;
        }
        return "name:" + ((Object) this.f21133a);
    }

    public int hashCode() {
        String strC = c();
        return strC != null ? strC.hashCode() : Objects.hash(d(), e(), Boolean.valueOf(f()), Boolean.valueOf(g()));
    }

    public Person i() {
        return b.a(this);
    }

    public Bundle j() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f21133a);
        IconCompat iconCompat = this.b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.n() : null);
        bundle.putString("uri", this.f21134c);
        bundle.putString("key", this.f21135d);
        bundle.putBoolean("isBot", this.f21136e);
        bundle.putBoolean("isImportant", this.f21137f);
        return bundle;
    }

    public PersistableBundle k() {
        return a.b(this);
    }
}
