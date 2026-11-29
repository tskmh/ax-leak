package ti;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import bi.h;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class b extends sh.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f32471f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.f().b(new C0650b());
        }
    }

    /* JADX INFO: renamed from: ti.b$b, reason: collision with other inner class name */
    public class C0650b implements sh.c {

        /* JADX INFO: renamed from: ti.b$b$a */
        public class a extends AsyncTask<Void, Void, Void> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ sh.a f32474a;

            public a(sh.a aVar) {
                this.f32474a = aVar;
            }

            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                Socket socket = b.this.f32471f.f32477c;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException e10) {
                        Log.w("InfluxV2Queue", "[Close-connection-item] Error closing socket: " + e10.getMessage());
                    }
                    b.this.f32471f.f32477c = null;
                }
                b.this.f32471f = null;
                return null;
            }

            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Void r10) {
                sh.a aVar = this.f32474a;
                if (aVar != null) {
                    aVar.a();
                }
            }
        }

        @Override // sh.c
        public void a(sh.a aVar) {
            if (b.this.f32471f == null) {
                return;
            }
            Log.d("InfluxV2Queue", "fireAction: Close the existing socket...");
            new a(aVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }

        @Override // sh.c
        public boolean b() {
            return true;
        }

        public C0650b() {
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f32475a = new b();
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f32476a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Socket f32477c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32478d;

        public d() {
        }
    }

    public static b f() {
        return c.f32475a;
    }

    public d g() {
        d dVar = this.f32471f;
        if (dVar != null && dVar.f32477c != null) {
            return dVar;
        }
        String strT3 = h.a().t3();
        int iS3 = h.a().S3();
        int iO3 = h.a().O3();
        d dVar2 = new d();
        this.f32471f = dVar2;
        dVar2.f32476a = strT3;
        dVar2.b = iS3;
        dVar2.f32478d = iO3;
        try {
            Log.d("InfluxV2Queue", "getSocketInfo: Create a socket to " + strT3 + ":" + iS3 + "...");
            Socket socket = new Socket(InetAddress.getByName(strT3), iS3);
            d dVar3 = this.f32471f;
            dVar3.f32477c = socket;
            if (dVar3.f32478d > 0) {
                Handler handler = new Handler(Looper.getMainLooper());
                Log.d("InfluxV2Queue", "Schedule a special close-connection item with delay=" + this.f32471f.f32478d + "s...");
                handler.postDelayed(new a(), ((long) this.f32471f.f32478d) * 1000);
            }
            return this.f32471f;
        } catch (IOException e10) {
            Log.w("InfluxV2Queue", "Error creating the socket: " + e10.getMessage());
            return this.f32471f;
        }
    }
}
