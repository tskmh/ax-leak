package mi;

import android.os.AsyncTask;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class q extends AsyncTask<Void, Void, j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f23316a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c.a[] f23318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f23319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f23320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f23322h;

    public q(String str, String str2, c.a[] aVarArr, m mVar) {
        this(str, str2, aVarArr, mVar, null);
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public j doInBackground(Void... voidArr) {
        j jVarL = c.l(this.b, this.f23317c, this.f23318d, this.f23319e, this.f23321g, this.f23322h);
        this.f23316a = jVarL;
        return jVarL;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(j jVar) {
        super.onPostExecute(jVar);
        m mVar = this.f23320f;
        if (mVar != null) {
            mVar.a(this.f23316a);
        }
    }

    public q(String str, String str2, c.a[] aVarArr, m mVar, String str3) {
        this(str, str2, aVarArr, mVar, str3, -1, -1);
    }

    public q(String str, String str2, c.a[] aVarArr, m mVar, String str3, int i10, int i11) {
        this.f23321g = -1;
        this.f23322h = -1;
        this.f23320f = mVar;
        this.b = str;
        this.f23317c = str2;
        this.f23318d = aVarArr;
        this.f23319e = str3;
        if (str2 == null) {
            this.f23317c = BuildConfig.FLAVOR;
        }
        this.f23321g = i10;
        this.f23322h = i11;
    }
}
