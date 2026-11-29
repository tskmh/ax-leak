package com.android.billingclient.api;

import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.play_billing.m0;
import w7.j1;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5631a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5632c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5633a;
        public int b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f5634c = BuildConfig.FLAVOR;

        public /* synthetic */ a(j1 j1Var) {
        }

        @NonNull
        public d a() {
            d dVar = new d();
            dVar.f5631a = this.f5633a;
            dVar.b = this.b;
            dVar.f5632c = this.f5634c;
            return dVar;
        }

        @NonNull
        public a b(@NonNull String str) {
            this.f5634c = str;
            return this;
        }

        @NonNull
        public a c(int i10) {
            this.b = i10;
            return this;
        }

        @NonNull
        public a d(int i10) {
            this.f5633a = i10;
            return this;
        }
    }

    @NonNull
    public static a d() {
        return new a(null);
    }

    @NonNull
    public String a() {
        return this.f5632c;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.f5631a;
    }

    @NonNull
    public String toString() {
        return "Response Code: " + m0.j(this.f5631a) + ", Debug Message: " + this.f5632c;
    }
}
