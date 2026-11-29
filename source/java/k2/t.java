package k2;

import android.app.RemoteInput;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21144a;
    public final CharSequence b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence[] f21145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f21146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f21148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set<String> f21149g;

    public static class a {
        public static RemoteInput a(t tVar) {
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(tVar.i()).setLabel(tVar.h()).setChoices(tVar.e()).setAllowFreeFormInput(tVar.c()).addExtras(tVar.g());
            Set<String> setD = tVar.d();
            if (setD != null) {
                Iterator<String> it = setD.iterator();
                while (it.hasNext()) {
                    b.a(builderAddExtras, it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                c.a(builderAddExtras, tVar.f());
            }
            return builderAddExtras.build();
        }

        public static Bundle b(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }
    }

    public static class b {
        public static RemoteInput.Builder a(RemoteInput.Builder builder, String str, boolean z10) {
            return builder.setAllowDataType(str, z10);
        }
    }

    public static class c {
        public static RemoteInput.Builder a(RemoteInput.Builder builder, int i10) {
            return builder.setEditChoicesBeforeSending(i10);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f21150a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f21152d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CharSequence[] f21153e;
        public final Set<String> b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f21151c = new Bundle();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f21154f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f21155g = 0;

        public d(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Result key can't be null");
            }
            this.f21150a = str;
        }

        public t a() {
            return new t(this.f21150a, this.f21152d, this.f21153e, this.f21154f, this.f21155g, this.f21151c, this.b);
        }

        public d b(CharSequence charSequence) {
            this.f21152d = charSequence;
            return this;
        }
    }

    public t(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z10, int i10, Bundle bundle, Set<String> set) {
        this.f21144a = str;
        this.b = charSequence;
        this.f21145c = charSequenceArr;
        this.f21146d = z10;
        this.f21147e = i10;
        this.f21148f = bundle;
        this.f21149g = set;
        if (f() == 2 && !c()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    public static RemoteInput a(t tVar) {
        return a.a(tVar);
    }

    public static RemoteInput[] b(t[] tVarArr) {
        if (tVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[tVarArr.length];
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            remoteInputArr[i10] = a(tVarArr[i10]);
        }
        return remoteInputArr;
    }

    public static Bundle j(Intent intent) {
        return a.b(intent);
    }

    public boolean c() {
        return this.f21146d;
    }

    public Set<String> d() {
        return this.f21149g;
    }

    public CharSequence[] e() {
        return this.f21145c;
    }

    public int f() {
        return this.f21147e;
    }

    public Bundle g() {
        return this.f21148f;
    }

    public CharSequence h() {
        return this.b;
    }

    public String i() {
        return this.f21144a;
    }

    public boolean k() {
        if (c()) {
            return false;
        }
        return ((e() != null && e().length != 0) || d() == null || d().isEmpty()) ? false : true;
    }
}
