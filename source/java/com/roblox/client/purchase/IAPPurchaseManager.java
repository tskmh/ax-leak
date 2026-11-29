package com.roblox.client.purchase;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.Keep;
import bh.r0;
import bh.z;
import bi.h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.purchase.IAPPurchaseManager;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.autovalue.NativePurchaseContext;
import com.roblox.engine.jni.autovalue.PreparePaymentParams;
import com.roblox.engine.jni.autovalue.ProcessPaymentParams;
import ei.s0;
import java.util.HashMap;
import mj.j;
import mj.l;
import mj.o;
import mj.p;
import nj.a0;
import nj.m;
import ok.q;
import ok.t;
import pj.ValidatePurchaseResponsePayload;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class IAPPurchaseManager {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static mj.a f9094h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f9095i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static ProgressDialog f9096j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Activity f9097k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f9098l = "buyRobuxPage";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f9099m = "buyUpsell";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f9100n = "buyDevSub";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public mj.a f9103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f9104e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9101a = 0;
    public String b = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s0 f9105f = new f();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s0 f9106g = new f();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IAPPurchaseManager.this.r(r0.A1);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IAPPurchaseManager.this.r(r0.A1);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IAPPurchaseManager.this.r(r0.B1);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IAPPurchaseManager.this.r(r0.A1);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p f9111a;
        public final /* synthetic */ CharSequence b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Activity f9112c;

        public e(p pVar, CharSequence charSequence, Activity activity) {
            this.f9111a = pVar;
            this.b = charSequence;
            this.f9112c = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f9111a.f()) {
                IAPPurchaseManager.t(this.b, this.f9112c);
                return;
            }
            if (IAPPurchaseManager.f9095i) {
                IAPPurchaseManager.f9094h.V(this.b.toString());
                return;
            }
            if (!h.a().l1()) {
                IAPPurchaseManager.f9094h.q0().V(this.b.toString());
                return;
            }
            com.roblox.client.b bVarQ0 = IAPPurchaseManager.f9094h.q0();
            if (bVarQ0 instanceof com.roblox.client.a) {
                ((com.roblox.client.a) bVarQ0).V(this.b.toString());
            } else {
                q.h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolPurchaseFinished stored_mActivityInterface.getRobloxActivity() is null.");
                dj.g.b().q("Payments-Protocol-Purchase-Finished-Null-Activity");
            }
        }
    }

    public class f implements s0 {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p f9114a;
            public final /* synthetic */ CharSequence b;

            public a(p pVar, CharSequence charSequence) {
                this.f9114a = pVar;
                this.b = charSequence;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f9114a.f()) {
                    IAPPurchaseManager.this.s(this.b);
                } else {
                    IAPPurchaseManager.this.q(this.b.toString());
                }
            }
        }

        public f() {
        }

        @Override // ei.s0
        public void a(boolean z10, long j10, String str, String str2) {
            IAPPurchaseManager.this.x(z10, j10, str, str2);
        }

        @Override // mj.o
        public void b() {
        }

        @Override // mj.o
        public void c() {
        }

        @Override // mj.o
        public void d() {
        }

        @Override // mj.o
        public void e(p pVar) {
            Activity activityE0 = IAPPurchaseManager.this.f9102c ? IAPPurchaseManager.this.f9103d.e0() : IAPPurchaseManager.this.f9103d.q0();
            if (activityE0 == null) {
                return;
            }
            IAPPurchaseManager.this.E(new a(pVar, pVar.d() ? IAPPurchaseManager.this.v(r0.C1) : pVar.c(activityE0)));
        }
    }

    public class g implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9116a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f9117c;

        public g(long j10, String str, String str2) {
            this.f9116a = j10;
            this.b = str;
            this.f9117c = str2;
        }

        @Override // mj.o
        public void b() {
        }

        @Override // mj.o
        public void c() {
        }

        @Override // mj.o
        public void d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // mj.o
        public void e(final p pVar) {
            String strB;
            if (!(pVar instanceof j) || (strB = ((j) pVar).b()) == null) {
                strB = BuildConfig.FLAVOR;
            }
            String str = strB;
            if (IAPPurchaseManager.f9098l.equals(this.f9117c)) {
                final Activity activityE0 = IAPPurchaseManager.this.f9102c ? IAPPurchaseManager.this.f9103d.e0() : IAPPurchaseManager.this.f9103d.q0();
                if (activityE0 != null) {
                    IAPPurchaseManager.this.E(new Runnable() { // from class: mj.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f23337a.g(activityE0, pVar);
                        }
                    });
                }
            } else {
                IAPPurchaseManager.this.f9105f.e(pVar);
            }
            IAPPurchaseManager.this.x(pVar.d(), this.f9116a, this.b, str);
        }

        public final /* synthetic */ void g(Activity activity, p pVar) {
            l.c(activity, pVar, this.b);
        }
    }

    public IAPPurchaseManager(mj.a aVar, boolean z10) {
        this.f9103d = aVar;
        this.f9102c = z10;
        f9094h = aVar;
        f9095i = z10;
        this.f9104e = new Handler(Looper.getMainLooper());
    }

    public static void M(Context context, boolean z10) {
        if (!t.h()) {
            if (t.j()) {
                String strK = nk.c.c().k();
                long j10 = nk.c.c().j();
                q.h("rbx.purchaseflow", "tryGrantPendingPurchases: username = " + strK + ", userId = " + j10);
                if (TextUtils.isEmpty(strK)) {
                    return;
                }
                if (h.a().J5()) {
                    qj.b.a(context);
                    throw null;
                }
                if (j10 > 0) {
                    qj.a.a(context);
                    throw null;
                }
                qj.a.a(context);
                throw null;
            }
            return;
        }
        String strK2 = nk.c.c().k();
        long j11 = nk.c.c().j();
        if (TextUtils.isEmpty(strK2)) {
            return;
        }
        q.h("rbx.purchaseflow", "tryGrantPendingPurchases: username = " + strK2 + ", userId = " + j11);
        if (h.a().K1()) {
            q.h("rbx.purchaseflow", "PaymentsProtocol: tryGrantPendingPurchases");
            if (j11 > 0) {
                a0.R(context).K(j11, z10);
                return;
            } else {
                a0.R(context).L(z10);
                return;
            }
        }
        if (h.a().s3() && h.a().q()) {
            m.F0(context).m1(j11, strK2, z10);
        } else if (j11 > 0) {
            m.F0(context).A0(j11, strK2, z10);
        } else {
            m.F0(context).B0(strK2, z10);
        }
    }

    public static /* synthetic */ void d(boolean z10) {
        Activity activity = f9097k;
        if (activity == null || activity.isFinishing() || f9097k.isDestroyed()) {
            return;
        }
        if (f9096j == null) {
            Activity activity2 = f9097k;
            f9096j = u(activity2, null, activity2.getString(r0.P));
        }
        if (z10) {
            q.h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolSetProgressBarDisplay show.");
            f9096j.show();
        } else {
            q.h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolSetProgressBarDisplay hide.");
            f9096j.dismiss();
        }
    }

    @Keep
    public static String getPlatformPaymentMethod() {
        if (t.h()) {
            return "GooglePlayStore";
        }
        return (t.j() && h.a().J5()) ? "MilkyWayStore" : BuildConfig.FLAVOR;
    }

    @Keep
    public static String getPlatformPaymentProviderType() {
        if (t.h()) {
            return "GooglePlayStore";
        }
        return (t.j() && h.a().J5()) ? "MilkyWayStore" : BuildConfig.FLAVOR;
    }

    @Keep
    public static boolean invokeStore(String str, String str2) {
        q.h("rbx.purchaseflow", "PaymentsProtocol: invokeStore attempt.");
        if (t.h()) {
            Activity activityE0 = f9095i ? f9094h.e0() : f9094h.q0();
            m.F0(activityE0).a(str, nk.c.c().j(), nk.c.c().k(), str2, activityE0);
            return false;
        }
        if (!t.j()) {
            return false;
        }
        qj.b.a(f9095i ? f9094h.e0() : f9094h.q0());
        nk.c.c().j();
        nk.c.c().k();
        throw null;
    }

    @Keep
    public static void invokeStoreV2(String str, long j10, String str2) {
        q.h("rbx.purchaseflow", "PaymentsProtocolV2: invokeStoreV2 attempt:" + str + ", " + j10 + ", " + str2);
        if (t.h()) {
            Activity activityE0 = f9095i ? f9094h.e0() : f9094h.q0();
            a0.R(activityE0).Q(activityE0, new ValidatePurchaseResponsePayload(Long.valueOf(j10), str2, null), null, null);
        }
    }

    public static native void nativeBeginPaymentsProtocolPurchase(String str);

    public static native HashMap<String, String> nativeBeginPaymentsProtocolPurchaseV2(PreparePaymentParams preparePaymentParams);

    public static native void nativeFinishPaymentsProtocolPurchase(String str, int i10, String str2);

    public static native void nativeFinishPaymentsProtocolPurchaseV2(ProcessPaymentParams processPaymentParams);

    public static native void nativeInvokeStore(String str, long j10, String str2);

    public static native void nativePerformSubscriptionPurchase(String str, String str2, String str3, String str4);

    public static native void nativeSetMetricsPurchaseType(String str);

    public static native void nativeSetPaymentSessionId(String str);

    public static native void nativeSetPaymentsProtocolIsInApp(boolean z10);

    public static native void nativeSetProviderCurrencyCode(String str);

    public static native void nativeSetPurchaseTokenAndPackageNamePaymentsProtocol(String str, String str2);

    public static native void nativeSetUserId(long j10);

    @Keep
    public static boolean paymentsProtocolConcludeTransaction(String str, long j10, long j11) {
        q.h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolConcludeTransaction attempt.");
        if (t.h()) {
            m.F0(f9095i ? f9094h.e0() : f9094h.q0()).h(str, j10, nk.c.c().j());
            return true;
        }
        if (!t.j()) {
            return false;
        }
        qj.b.a(f9095i ? f9094h.e0() : f9094h.q0());
        nk.c.c().j();
        throw null;
    }

    @Keep
    public static void paymentsProtocolHandlePreparePaymentErrorCode(int i10) {
        if (h.a().M2()) {
            if (t.h()) {
                m.F0(f9095i ? f9094h.e0() : f9094h.q0()).n(i10);
            } else if (t.j()) {
                qj.b.a(f9095i ? f9094h.e0() : f9094h.q0());
                throw null;
            }
        }
    }

    @Keep
    public static void paymentsProtocolProcessPaymentCallback(long[] jArr, int i10, String str, String str2) {
        q.h("rbx.purchaseflow", "PaymentsProtocolV2: paymentsProtocolProcessPaymentCallback attempt.");
        if (t.h()) {
            a0.R(f9095i ? f9094h.e0() : f9094h.q0()).q0(jArr, i10, str, str2);
        }
    }

    @Keep
    public static void paymentsProtocolPurchaseFinished(p pVar) {
        q.h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolPurchaseFinished attempt.");
        Activity activityE0 = f9095i ? f9094h.e0() : f9094h.q0();
        if (activityE0 == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new e(pVar, pVar.c(activityE0), activityE0));
    }

    @Keep
    public static void paymentsProtocolSetProgressBarDisplay(final boolean z10) {
        if (h.a().o5()) {
            q.h("rbx.purchaseflow", "PaymentsProtocol: paymentsProtocolSetProgressBarDisplay attempt.");
            if (z10 || f9097k != null) {
                if (f9097k == null) {
                    q.h("rbx.purchaseflow", "PaymentsProtocol: initializing mPaymentsProtocolActivity");
                    f9097k = f9094h.q0();
                }
                Activity activity = f9097k;
                if (activity != null) {
                    activity.runOnUiThread(new Runnable() { // from class: mj.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            IAPPurchaseManager.d(z10);
                        }
                    });
                }
            }
        }
    }

    @Keep
    public static boolean setCheckoutSessionId(String str) {
        if (t.h()) {
            return m.F0(f9095i ? f9094h.e0() : f9094h.q0()).m(str);
        }
        if (!t.j() || !h.a().J5()) {
            return false;
        }
        qj.b.a(f9095i ? f9094h.e0() : f9094h.q0());
        throw null;
    }

    public static void t(CharSequence charSequence, Activity activity) {
        androidx.appcompat.app.a aVarA = new androidx.appcompat.app.a.C0021a(activity).a();
        TextView textView = new TextView(activity);
        String string = activity.getString(r0.W);
        int iIndexOf = charSequence.toString().indexOf(string);
        pk.b.b(textView, charSequence.toString(), new pk.c(activity, null, string, iIndexOf, iIndexOf + string.length()));
        textView.setTextSize(20.0f);
        textView.setEllipsize(null);
        aVarA.w(textView, 150, 100, 150, 100);
        aVarA.setCanceledOnTouchOutside(true);
        try {
            aVarA.show();
        } catch (WindowManager.BadTokenException unused) {
        }
    }

    public static ProgressDialog u(Context context, String str, String str2) {
        ProgressDialog progressDialog = new ProgressDialog(context);
        progressDialog.setTitle(str);
        progressDialog.setMessage(str2);
        progressDialog.setIndeterminate(true);
        progressDialog.setCancelable(true);
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.setOnCancelListener(null);
        return progressDialog;
    }

    public final /* synthetic */ void A() {
        r(r0.F1);
    }

    public final /* synthetic */ void B() {
        r(r0.A1);
    }

    public final /* synthetic */ void C() {
        r(r0.F1);
    }

    public final /* synthetic */ void D() {
        r(r0.A1);
    }

    public void E(Runnable runnable) {
        this.f9104e.post(runnable);
    }

    public void F(long j10, String str) {
        J(j10, str, BuildConfig.FLAVOR);
    }

    public void G(long j10, String str, String str2) {
        K(j10, str, str2, BuildConfig.FLAVOR);
    }

    public void H(long j10, String str, NativePurchaseContext nativePurchaseContext) {
        String strPaymentSessionId = nativePurchaseContext.paymentSessionId();
        if (strPaymentSessionId == null) {
            strPaymentSessionId = BuildConfig.FLAVOR;
        }
        L(j10, str, strPaymentSessionId, nativePurchaseContext.purchaseType(), nativePurchaseContext.isInApp());
    }

    public void I(long j10, String str, String str2) {
        q.h("rbx.purchaseflow", "promptNativePurchaseWithPayload: userId = " + j10 + ", roblox-native-productId = " + str);
        this.f9101a = j10;
        if (t.k()) {
            q.e("rbx.purchaseflow", "Luobu purchasing not enabled");
            w(false, j10, str);
            return;
        }
        Activity activityE0 = this.f9102c ? this.f9103d.e0() : this.f9103d.q0();
        if (t.j()) {
            if (!h.a().J5()) {
                qj.a.a(activityE0);
                throw null;
            }
            E(new c());
            w(false, j10, str);
            return;
        }
        if (h.a().K1()) {
            q.h("rbx.purchaseflow", "PaymentsProtocolV2: promptNativePurchaseWithPayload.");
            if (a0.R(activityE0).d(j10, str, str2, activityE0, true, this.f9105f)) {
                return;
            }
            E(new Runnable() { // from class: mj.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23335a.y();
                }
            });
            w(false, j10, str);
            return;
        }
        if (!h.a().s3()) {
            if (m.F0(activityE0).d(j10, str, str2, activityE0, true, this.f9105f)) {
                return;
            }
            E(new d());
            w(false, j10, str);
            return;
        }
        q.h("rbx.purchaseflow", "PaymentsProtocol: promptNativePurchaseWithPayload.");
        nativeSetMetricsPurchaseType(f9100n);
        m mVarF0 = m.F0(activityE0);
        mVarF0.k(false);
        if (h.a().V()) {
            mVarF0.j(this.f9105f);
        }
        nativeSetPaymentsProtocolIsInApp(false);
        nativeSetPaymentSessionId(BuildConfig.FLAVOR);
        nativeSetUserId(j10);
        mVarF0.g(str, j10, nk.c.c().k(), activityE0, str2);
    }

    public void J(long j10, String str, String str2) {
        L(j10, str, str2, f9099m, false);
    }

    public void K(long j10, String str, String str2, String str3) {
        q.h("rbx.purchaseflow", "promptNativePurchase: player = " + j10 + ", productId = " + str);
        this.f9101a = j10;
        this.b = str;
        if (t.k()) {
            Activity activityE0 = this.f9102c ? this.f9103d.e0() : this.f9103d.q0();
            if (activityE0 == null || activityE0.isFinishing()) {
                return;
            }
            z.h().j(activityE0).b(activityE0, str, j10, this.f9105f);
            return;
        }
        if (t.j()) {
            Activity activityE1 = this.f9102c ? this.f9103d.e0() : this.f9103d.q0();
            if (!h.a().J5()) {
                qj.a.a(activityE1);
                throw null;
            }
            nativeSetMetricsPurchaseType(f9099m);
            qj.b.a(activityE1);
            throw null;
        }
        Activity activityE2 = this.f9102c ? this.f9103d.e0() : this.f9103d.q0();
        if (h.a().K1()) {
            q.h("rbx.purchaseflow", "PaymentsProtocolV2: promptNativePurchase.");
            if (a0.R(activityE2).b(str2, str, activityE2, j10, this.f9105f)) {
                return;
            }
            E(new Runnable() { // from class: mj.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23336a.z();
                }
            });
            w(false, j10, str);
            return;
        }
        if (!h.a().s3()) {
            if (m.F0(activityE2).b(str2, str, activityE2, j10, this.f9105f)) {
                return;
            }
            E(new a());
            w(false, j10, str);
            return;
        }
        nativeSetMetricsPurchaseType(f9099m);
        m mVarF0 = m.F0(activityE2);
        mVarF0.i(null);
        mVarF0.k(false);
        if (h.a().V()) {
            mVarF0.j(this.f9105f);
        }
        nativeSetPaymentsProtocolIsInApp(false);
        if (h.a().O1()) {
            nativeSetPaymentSessionId(str3);
        } else {
            nativeSetPaymentSessionId(BuildConfig.FLAVOR);
        }
        nativeSetProviderCurrencyCode(mVarF0.e(str));
        nativeBeginPaymentsProtocolPurchase(str);
    }

    public final void L(long j10, String str, String str2, String str3, boolean z10) {
        q.h("rbx.purchaseflow", "promptNativePurchase: userId = " + j10 + ", productId = " + str);
        this.f9101a = j10;
        this.b = str;
        if (t.k()) {
            Activity activityE0 = this.f9102c ? this.f9103d.e0() : this.f9103d.q0();
            if (activityE0 == null || activityE0.isFinishing()) {
                return;
            }
            if (h.a().C4() && z10) {
                z.h().j(activityE0).a(activityE0, str, new g(j10, str, str3));
                return;
            } else {
                z.h().j(activityE0).b(activityE0, str, j10, this.f9105f);
                return;
            }
        }
        if (t.j()) {
            Activity activityE1 = this.f9102c ? this.f9103d.e0() : this.f9103d.q0();
            if (h.a().J5()) {
                nativeSetMetricsPurchaseType(f9099m);
                qj.b.a(activityE1);
                throw null;
            }
            qj.a.a(activityE1);
            if (!h.a().C4() || !z10) {
                Long.toString(j10);
                throw null;
            }
            E(new Runnable() { // from class: mj.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23331a.A();
                }
            });
            w(false, j10, str);
            return;
        }
        Activity activityE2 = this.f9102c ? this.f9103d.e0() : this.f9103d.q0();
        if (h.a().K1()) {
            q.h("rbx.purchaseflow", "PaymentsProtocolV2: promptNativePurchase.");
            if (a0.R(activityE2).b(Long.toString(j10), str, activityE2, j10, this.f9105f)) {
                return;
            }
            E(new Runnable() { // from class: mj.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23332a.B();
                }
            });
            w(false, j10, str);
            return;
        }
        if (!h.a().s3()) {
            m mVarF0 = m.F0(activityE2);
            if (!h.a().C4() || !z10) {
                if (mVarF0.b(Long.toString(j10), str, activityE2, j10, this.f9105f)) {
                    return;
                }
                E(new b());
                w(false, j10, str);
                return;
            }
            if (mVarF0 == null) {
                E(new Runnable() { // from class: mj.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23333a.C();
                    }
                });
                w(false, j10, str);
                return;
            } else {
                if (mVarF0.l(nk.c.c().k(), str, activityE2, new g(j10, str, str3), false, str2)) {
                    return;
                }
                E(new Runnable() { // from class: mj.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23334a.D();
                    }
                });
                w(false, j10, str);
                return;
            }
        }
        if (h.a().C4()) {
            nativeSetMetricsPurchaseType(str3);
        } else {
            nativeSetMetricsPurchaseType(f9099m);
        }
        m mVarF1 = m.F0(activityE2);
        mVarF1.i(null);
        if (h.a().C4()) {
            mVarF1.k(z10);
        } else {
            mVarF1.k(false);
        }
        if (h.a().V()) {
            mVarF1.j(this.f9105f);
        }
        if (h.a().C4()) {
            nativeSetPaymentsProtocolIsInApp(z10);
        } else {
            nativeSetPaymentsProtocolIsInApp(false);
        }
        if (h.a().O1()) {
            nativeSetPaymentSessionId(str2);
        } else {
            nativeSetPaymentSessionId(BuildConfig.FLAVOR);
        }
        nativeSetProviderCurrencyCode(mVarF1.e(str));
        nativeBeginPaymentsProtocolPurchase(str);
    }

    public final void q(String str) {
        if (this.f9102c) {
            this.f9103d.V(str);
        } else {
            this.f9103d.q0().V(str);
        }
    }

    public final void r(int i10) {
        if (this.f9102c) {
            this.f9103d.T(i10);
        } else {
            this.f9103d.q0().T(i10);
        }
    }

    public void s(CharSequence charSequence) {
        Activity activityE0 = this.f9102c ? this.f9103d.e0() : this.f9103d.q0();
        if (activityE0 == null) {
            return;
        }
        t(charSequence, activityE0);
    }

    public String v(int i10) {
        return this.f9102c ? this.f9103d.e0().getString(i10) : this.f9103d.q0().getString(i10);
    }

    public final void w(boolean z10, long j10, String str) {
        x(z10, j10, str, BuildConfig.FLAVOR);
    }

    public final void x(boolean z10, long j10, String str, String str2) {
        q.h("rbx.purchaseflow", "In-App purchase finished: success = " + z10 + ", player=" + j10 + ", productId=" + str + ", checkoutSessionId=" + str2);
        if (this.f9101a == 0) {
            q.h("rbx.purchaseflow", "AppShellFragment.inAppPurchaseFinished: userId == 0.");
            return;
        }
        q.h("rbx.purchaseflow", "Native call. Success=" + z10 + ", player=" + j10 + ", productId=" + str + ", checkoutSessionId" + str2);
        if (h.a().v1()) {
            if (str2 == null) {
                str2 = BuildConfig.FLAVOR;
            }
            NativeGLInterface.nativeInGamePurchaseFinishedV2(z10, j10, str, str2);
        } else {
            NativeGLInterface.nativeInGamePurchaseFinished(z10, j10, str);
        }
        this.b = BuildConfig.FLAVOR;
        this.f9101a = 0L;
    }

    public final /* synthetic */ void y() {
        r(r0.A1);
    }

    public final /* synthetic */ void z() {
        r(r0.A1);
    }
}
