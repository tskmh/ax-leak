package ok;

import android.content.Context;
import android.os.AsyncTask;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class c implements ok.a.InterfaceC0547a {
    public static String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static pe.e0<String> f28277c = pe.e0.H();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f28278a = false;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f28279a = new c();
    }

    public static String d() {
        String str;
        if (!bi.h.a().B5()) {
            return b;
        }
        if (!nk.c.c().n() && (str = b) != null) {
            return str;
        }
        b = null;
        return BuildConfig.FLAVOR;
    }

    public static c g() {
        return a.f28279a;
    }

    @Override // ok.a.InterfaceC0547a
    public void a(String str) {
        b = str;
    }

    public void c() {
        b = null;
        this.f28278a = false;
    }

    public void e(Context context) {
        f(context, null);
    }

    public void f(Context context, final ok.a.InterfaceC0547a interfaceC0547a) {
        if (bi.h.a().B5() && nk.c.c().n()) {
            return;
        }
        if (!this.f28278a) {
            this.f28278a = true;
            new ok.a(context, new ok.a.InterfaceC0547a() { // from class: ok.b
                @Override // ok.a.InterfaceC0547a
                public final void a(String str) {
                    this.f28276a.h(interfaceC0547a, str);
                }
            }).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        } else if (interfaceC0547a != null) {
            interfaceC0547a.a(b);
        }
    }

    public final /* synthetic */ void h(ok.a.InterfaceC0547a interfaceC0547a, String str) {
        a(str);
        if (interfaceC0547a != null) {
            interfaceC0547a.a(str);
        }
    }
}
