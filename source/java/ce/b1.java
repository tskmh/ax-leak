package ce;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class b1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f4961a;
    public final /* synthetic */ h b;

    public b1(h hVar, d dVar) {
        this.b = hVar;
        this.f4961a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1 a1Var = this.b.b;
        List<String> listB = this.f4961a.b();
        List listI = h.i(this.f4961a.a());
        Bundle bundle = new Bundle();
        bundle.putInt("session_id", 0);
        bundle.putInt(NotificationCompat.CATEGORY_STATUS, 5);
        bundle.putInt("error_code", 0);
        if (!listB.isEmpty()) {
            bundle.putStringArrayList("module_names", new ArrayList<>(listB));
        }
        if (!listI.isEmpty()) {
            bundle.putStringArrayList("languages", new ArrayList<>(listI));
        }
        bundle.putLong("total_bytes_to_download", 0L);
        bundle.putLong("bytes_downloaded", 0L);
        a1Var.j(e.n(bundle));
    }
}
