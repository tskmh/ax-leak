package o9;

import android.accounts.Account;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Account f26971a;
    public final Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f26972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f26973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f26975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f26976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f26977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qb.a f26978i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f26979j;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Account f26980a;
        public w1.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f26981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f26982d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final qb.a f26983e = qb.a.f29982j;

        @NonNull
        public f a() {
            return new f(this.f26980a, this.b, null, 0, null, this.f26981c, this.f26982d, this.f26983e, false);
        }

        @NonNull
        public a b(@NonNull String str) {
            this.f26981c = str;
            return this;
        }

        @NonNull
        public final a c(@NonNull Collection collection) {
            if (this.b == null) {
                this.b = new w1.b();
            }
            this.b.addAll(collection);
            return this;
        }

        @NonNull
        public final a d(Account account) {
            this.f26980a = account;
            return this;
        }

        @NonNull
        public final a e(@NonNull String str) {
            this.f26982d = str;
            return this;
        }
    }

    public f(Account account, @NonNull Set set, @NonNull Map map, int i10, View view, @NonNull String str, @NonNull String str2, qb.a aVar, boolean z10) {
        this.f26971a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.b = setUnmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f26973d = map;
        this.f26975f = view;
        this.f26974e = i10;
        this.f26976g = str;
        this.f26977h = str2;
        this.f26978i = aVar == null ? qb.a.f29982j : aVar;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(((e0) it.next()).f26970a);
        }
        this.f26972c = Collections.unmodifiableSet(hashSet);
    }

    public Account a() {
        return this.f26971a;
    }

    @Deprecated
    public String b() {
        Account account = this.f26971a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    @NonNull
    public Account c() {
        Account account = this.f26971a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    @NonNull
    public Set<Scope> d() {
        return this.f26972c;
    }

    @NonNull
    public Set<Scope> e(@NonNull l9.a<?> aVar) {
        e0 e0Var = (e0) this.f26973d.get(aVar);
        if (e0Var == null || e0Var.f26970a.isEmpty()) {
            return this.b;
        }
        HashSet hashSet = new HashSet(this.b);
        hashSet.addAll(e0Var.f26970a);
        return hashSet;
    }

    public int f() {
        return this.f26974e;
    }

    @NonNull
    public String g() {
        return this.f26976g;
    }

    @NonNull
    public Set<Scope> h() {
        return this.b;
    }

    public View i() {
        return this.f26975f;
    }

    @NonNull
    public final qb.a j() {
        return this.f26978i;
    }

    public final Integer k() {
        return this.f26979j;
    }

    public final String l() {
        return this.f26977h;
    }

    public final void m(@NonNull Integer num) {
        this.f26979j = num;
    }
}
