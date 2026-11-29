package m2;

import android.app.Person;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k2.r;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f22913a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Intent[] f22915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ComponentName f22916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f22917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CharSequence f22918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f22919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IconCompat f22920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public r[] f22921j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Set<String> f22922k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public l2.d f22923l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f22924m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f22925n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PersistableBundle f22926o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f22927p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public UserHandle f22928q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f22929r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f22930s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f22931t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f22932u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f22933v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f22934w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f22935x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f22936y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f22937z;

    public static class a {
        public static void a(ShortcutInfo.Builder builder, int i10) {
            builder.setExcludedFromSurfaces(i10);
        }
    }

    public static List<c> b(Context context, List<ShortcutInfo> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<ShortcutInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new b(context, it.next()).a());
        }
        return arrayList;
    }

    public static l2.d h(ShortcutInfo shortcutInfo) {
        if (Build.VERSION.SDK_INT < 29) {
            return i(shortcutInfo.getExtras());
        }
        if (shortcutInfo.getLocusId() == null) {
            return null;
        }
        return l2.d.d(shortcutInfo.getLocusId());
    }

    public static l2.d i(PersistableBundle persistableBundle) {
        String string;
        if (persistableBundle == null || (string = persistableBundle.getString("extraLocusId")) == null) {
            return null;
        }
        return new l2.d(string);
    }

    public static r[] k(PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey("extraPersonCount")) {
            return null;
        }
        int i10 = persistableBundle.getInt("extraPersonCount");
        r[] rVarArr = new r[i10];
        int i11 = 0;
        while (i11 < i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("extraPerson_");
            int i12 = i11 + 1;
            sb2.append(i12);
            rVarArr[i11] = r.a(persistableBundle.getPersistableBundle(sb2.toString()));
            i11 = i12;
        }
        return rVarArr;
    }

    public final PersistableBundle a() {
        if (this.f22926o == null) {
            this.f22926o = new PersistableBundle();
        }
        r[] rVarArr = this.f22921j;
        if (rVarArr != null && rVarArr.length > 0) {
            this.f22926o.putInt("extraPersonCount", rVarArr.length);
            int i10 = 0;
            while (i10 < this.f22921j.length) {
                PersistableBundle persistableBundle = this.f22926o;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("extraPerson_");
                int i11 = i10 + 1;
                sb2.append(i11);
                persistableBundle.putPersistableBundle(sb2.toString(), this.f22921j[i10].k());
                i10 = i11;
            }
        }
        l2.d dVar = this.f22923l;
        if (dVar != null) {
            this.f22926o.putString("extraLocusId", dVar.a());
        }
        this.f22926o.putBoolean("extraLongLived", this.f22924m);
        return this.f22926o;
    }

    public Set<String> c() {
        return this.f22922k;
    }

    public PersistableBundle d() {
        return this.f22926o;
    }

    public IconCompat e() {
        return this.f22920i;
    }

    public String f() {
        return this.b;
    }

    public Intent g() {
        Intent[] intentArr = this.f22915d;
        return intentArr[intentArr.length - 1];
    }

    public CharSequence j() {
        return this.f22918g;
    }

    public int l() {
        return this.f22925n;
    }

    public CharSequence m() {
        return this.f22917f;
    }

    public boolean n(int i10) {
        return (i10 & this.f22937z) != 0;
    }

    public ShortcutInfo o() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.f22913a, this.b).setShortLabel(this.f22917f).setIntents(this.f22915d);
        IconCompat iconCompat = this.f22920i;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.p(this.f22913a));
        }
        if (!TextUtils.isEmpty(this.f22918g)) {
            intents.setLongLabel(this.f22918g);
        }
        if (!TextUtils.isEmpty(this.f22919h)) {
            intents.setDisabledMessage(this.f22919h);
        }
        ComponentName componentName = this.f22916e;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set<String> set = this.f22922k;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.f22925n);
        PersistableBundle persistableBundle = this.f22926o;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            r[] rVarArr = this.f22921j;
            if (rVarArr != null && rVarArr.length > 0) {
                int length = rVarArr.length;
                Person[] personArr = new Person[length];
                for (int i10 = 0; i10 < length; i10++) {
                    personArr[i10] = this.f22921j[i10].i();
                }
                intents.setPersons(personArr);
            }
            l2.d dVar = this.f22923l;
            if (dVar != null) {
                intents.setLocusId(dVar.c());
            }
            intents.setLongLived(this.f22924m);
        } else {
            intents.setExtras(a());
        }
        if (Build.VERSION.SDK_INT >= 33) {
            a.a(intents, this.f22937z);
        }
        return intents.build();
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f22938a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Set<String> f22939c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Map<String, Map<String, List<String>>> f22940d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Uri f22941e;

        public b(Context context, String str) {
            c cVar = new c();
            this.f22938a = cVar;
            cVar.f22913a = context;
            cVar.b = str;
        }

        public c a() {
            if (TextUtils.isEmpty(this.f22938a.f22917f)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            c cVar = this.f22938a;
            Intent[] intentArr = cVar.f22915d;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (this.b) {
                if (cVar.f22923l == null) {
                    cVar.f22923l = new l2.d(cVar.b);
                }
                this.f22938a.f22924m = true;
            }
            if (this.f22939c != null) {
                c cVar2 = this.f22938a;
                if (cVar2.f22922k == null) {
                    cVar2.f22922k = new HashSet();
                }
                this.f22938a.f22922k.addAll(this.f22939c);
            }
            if (this.f22940d != null) {
                c cVar3 = this.f22938a;
                if (cVar3.f22926o == null) {
                    cVar3.f22926o = new PersistableBundle();
                }
                for (String str : this.f22940d.keySet()) {
                    Map<String, List<String>> map = this.f22940d.get(str);
                    this.f22938a.f22926o.putStringArray(str, (String[]) map.keySet().toArray(new String[0]));
                    for (String str2 : map.keySet()) {
                        List<String> list = map.get(str2);
                        this.f22938a.f22926o.putStringArray(str + "/" + str2, list == null ? new String[0] : (String[]) list.toArray(new String[0]));
                    }
                }
            }
            if (this.f22941e != null) {
                c cVar4 = this.f22938a;
                if (cVar4.f22926o == null) {
                    cVar4.f22926o = new PersistableBundle();
                }
                this.f22938a.f22926o.putString("extraSliceUri", t2.b.a(this.f22941e));
            }
            return this.f22938a;
        }

        public b b(ComponentName componentName) {
            this.f22938a.f22916e = componentName;
            return this;
        }

        public b c(IconCompat iconCompat) {
            this.f22938a.f22920i = iconCompat;
            return this;
        }

        public b d(Intent intent) {
            return e(new Intent[]{intent});
        }

        public b e(Intent[] intentArr) {
            this.f22938a.f22915d = intentArr;
            return this;
        }

        public b f(boolean z10) {
            this.f22938a.f22924m = z10;
            return this;
        }

        public b g(int i10) {
            this.f22938a.f22925n = i10;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f22938a.f22917f = charSequence;
            return this;
        }

        public b(Context context, ShortcutInfo shortcutInfo) {
            c cVar = new c();
            this.f22938a = cVar;
            cVar.f22913a = context;
            cVar.b = shortcutInfo.getId();
            cVar.f22914c = shortcutInfo.getPackage();
            Intent[] intents = shortcutInfo.getIntents();
            cVar.f22915d = (Intent[]) Arrays.copyOf(intents, intents.length);
            cVar.f22916e = shortcutInfo.getActivity();
            cVar.f22917f = shortcutInfo.getShortLabel();
            cVar.f22918g = shortcutInfo.getLongLabel();
            cVar.f22919h = shortcutInfo.getDisabledMessage();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                cVar.f22936y = shortcutInfo.getDisabledReason();
            } else {
                cVar.f22936y = shortcutInfo.isEnabled() ? 0 : 3;
            }
            cVar.f22922k = shortcutInfo.getCategories();
            cVar.f22921j = c.k(shortcutInfo.getExtras());
            cVar.f22928q = shortcutInfo.getUserHandle();
            cVar.f22927p = shortcutInfo.getLastChangedTimestamp();
            if (i10 >= 30) {
                cVar.f22929r = shortcutInfo.isCached();
            }
            cVar.f22930s = shortcutInfo.isDynamic();
            cVar.f22931t = shortcutInfo.isPinned();
            cVar.f22932u = shortcutInfo.isDeclaredInManifest();
            cVar.f22933v = shortcutInfo.isImmutable();
            cVar.f22934w = shortcutInfo.isEnabled();
            cVar.f22935x = shortcutInfo.hasKeyFieldsOnly();
            cVar.f22923l = c.h(shortcutInfo);
            cVar.f22925n = shortcutInfo.getRank();
            cVar.f22926o = shortcutInfo.getExtras();
        }
    }
}
