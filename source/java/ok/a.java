package ok;

import android.content.Context;
import android.os.AsyncTask;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class a extends AsyncTask<Void, Void, String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f28275a;
    public InterfaceC0547a b;

    /* JADX INFO: renamed from: ok.a$a, reason: collision with other inner class name */
    public interface InterfaceC0547a {
        void a(String str);
    }

    public a(Context context, InterfaceC0547a interfaceC0547a) {
        this.f28275a = context;
        this.b = interfaceC0547a;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Void... voidArr) {
        r8.a.C0600a c0600aA;
        String strA;
        try {
            c0600aA = r8.a.a(this.f28275a);
        } catch (IOException | k9.g | k9.h unused) {
            c0600aA = null;
        }
        if (c0600aA != null) {
            strA = c0600aA.b() ? "00000000-0000-0000-0000-000000000000" : c0600aA.a();
        } else {
            strA = BuildConfig.FLAVOR;
        }
        q.h("AdvertisingIdAsyncTask", "advertisingId:" + strA);
        return strA;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        this.b.a(str);
    }
}
