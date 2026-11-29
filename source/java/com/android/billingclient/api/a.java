package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.play_billing.m0;
import w7.l;
import w7.m;
import w7.o;
import w7.u;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.android.billingclient.api.a$a, reason: collision with other inner class name */
    public static final class C0113a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile w7.i f5580a;
        public final Context b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile m f5581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f5582d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f5583e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f5584f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f5585g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f5586h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f5587i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f5588j;

        public /* synthetic */ C0113a(Context context, u uVar) {
            this.b = context;
        }

        @NonNull
        public a a() {
            Context context = this.b;
            if (context == null) {
                throw new IllegalArgumentException("Please provide a valid Context.");
            }
            if (this.f5581c == null) {
                if (this.f5587i) {
                    throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing or Side by side Billing.");
                }
                if (this.f5582d || this.f5583e || this.f5584f || this.f5585g || this.f5586h) {
                    return d() ? new g(null, context, null, null, this) : new b(null, context, null, null, this);
                }
                throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
            }
            if (this.f5580a == null || !this.f5580a.a()) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            if (this.f5581c == null) {
                w7.i iVar = this.f5580a;
                return d() ? new g(null, iVar, context, null, null, null, this) : new b(null, iVar, context, null, null, null, this);
            }
            w7.i iVar2 = this.f5580a;
            m mVar = this.f5581c;
            return d() ? new g(null, iVar2, context, mVar, null, null, null, this) : new b(null, iVar2, context, mVar, null, null, null, this);
        }

        @NonNull
        public C0113a b(@NonNull w7.i iVar) {
            this.f5580a = iVar;
            return this;
        }

        @NonNull
        public C0113a c(@NonNull m mVar) {
            this.f5581c = mVar;
            return this;
        }

        public final boolean d() {
            try {
                Context context = this.b;
                return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
            } catch (Exception e10) {
                m0.n("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e10);
                return false;
            }
        }
    }

    @NonNull
    public static C0113a f(@NonNull Context context) {
        return new C0113a(context, null);
    }

    public abstract void a(@NonNull w7.b bVar, @NonNull w7.c cVar);

    public abstract void b(@NonNull w7.e eVar, @NonNull w7.f fVar);

    @NonNull
    public abstract d c(@NonNull String str);

    public abstract boolean d();

    @NonNull
    public abstract d e(@NonNull Activity activity, @NonNull c cVar);

    public abstract void g(@NonNull f fVar, @NonNull w7.j jVar);

    public abstract void h(@NonNull o oVar, @NonNull l lVar);

    public abstract void i(@NonNull w7.d dVar);
}
