package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import r5.a;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f1555a = (IconCompat) aVar.v(remoteActionCompat.f1555a, 1);
        remoteActionCompat.b = aVar.l(remoteActionCompat.b, 2);
        remoteActionCompat.f1556c = aVar.l(remoteActionCompat.f1556c, 3);
        remoteActionCompat.f1557d = (PendingIntent) aVar.r(remoteActionCompat.f1557d, 4);
        remoteActionCompat.f1558e = aVar.h(remoteActionCompat.f1558e, 5);
        remoteActionCompat.f1559f = aVar.h(remoteActionCompat.f1559f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f1555a, 1);
        aVar.D(remoteActionCompat.b, 2);
        aVar.D(remoteActionCompat.f1556c, 3);
        aVar.H(remoteActionCompat.f1557d, 4);
        aVar.z(remoteActionCompat.f1558e, 5);
        aVar.z(remoteActionCompat.f1559f, 6);
    }
}
