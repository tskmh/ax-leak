package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f8732a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8733c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f8735e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque<String> f8734d = new ArrayDeque<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8736f = false;

    public u0(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f8732a = sharedPreferences;
        this.b = str;
        this.f8733c = str2;
        this.f8735e = executor;
    }

    public static u0 c(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        u0 u0Var = new u0(sharedPreferences, str, str2, executor);
        u0Var.d();
        return u0Var;
    }

    public final boolean b(boolean z10) {
        if (z10 && !this.f8736f) {
            i();
        }
        return z10;
    }

    public final void d() {
        synchronized (this.f8734d) {
            try {
                this.f8734d.clear();
                String string = this.f8732a.getString(this.b, BuildConfig.FLAVOR);
                if (!TextUtils.isEmpty(string) && string.contains(this.f8733c)) {
                    String[] strArrSplit = string.split(this.f8733c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f8734d.add(str);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String e() {
        String strPeek;
        synchronized (this.f8734d) {
            strPeek = this.f8734d.peek();
        }
        return strPeek;
    }

    public boolean f(Object obj) {
        boolean zB;
        synchronized (this.f8734d) {
            zB = b(this.f8734d.remove(obj));
        }
        return zB;
    }

    @NonNull
    public String g() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = this.f8734d.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(this.f8733c);
        }
        return sb2.toString();
    }

    public final void h() {
        synchronized (this.f8734d) {
            this.f8732a.edit().putString(this.b, g()).commit();
        }
    }

    public final void i() {
        this.f8735e.execute(new Runnable() { // from class: com.google.firebase.messaging.t0
            @Override // java.lang.Runnable
            public final void run() {
                this.f8730a.h();
            }
        });
    }
}
