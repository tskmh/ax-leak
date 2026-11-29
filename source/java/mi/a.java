package mi;

import android.os.AsyncTask;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class a extends AsyncTask<Void, Void, j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f23281a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.a[] f23282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f23283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f23284e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f23285f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public pi.d<j> f23286g;

    public a(String str, l lVar, c.a[] aVarArr) {
        this.f23283d = lVar;
        this.b = str;
        this.f23282c = aVarArr;
        g(new pi.c());
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public j doInBackground(Void... voidArr) {
        this.f23281a = c.j(this.b, this.f23284e, this.f23282c, this.f23285f);
        do {
            pi.d<j> dVar = this.f23286g;
            if (dVar == null || !dVar.e(this.f23281a) || !this.f23286g.c()) {
                return this.f23281a;
            }
            if (this.f23286g.d() > 0) {
                try {
                    Thread.sleep(this.f23286g.d());
                } catch (InterruptedException e10) {
                    ok.q.h("rbx.httprequest", "Thread sleep error: " + e10.getMessage());
                }
            }
            this.f23281a = c.j(this.b, this.f23284e, this.f23282c, this.f23285f);
            this.f23286g.b();
            f();
        } while (!c());
        return null;
    }

    public void b() {
        executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public boolean c() {
        return isCancelled();
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(j jVar) {
        super.onPostExecute(jVar);
        l lVar = this.f23283d;
        if (lVar != null) {
            lVar.b(this.f23281a);
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(Void... voidArr) {
        super.onProgressUpdate(voidArr);
        l lVar = this.f23283d;
        if (lVar != null) {
            lVar.a(this.f23281a);
        }
    }

    public void f() {
        publishProgress(new Void[0]);
    }

    public void g(@NonNull pi.d<j> dVar) {
        this.f23286g = dVar;
    }
}
