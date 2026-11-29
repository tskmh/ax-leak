package gb;

import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class d {
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17639c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17640d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17641e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17642f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17643g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f17638a = null;

    public d(int i10, IBinder iBinder) {
        this.b = i10;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putInt("popupLocationInfo.gravity", this.b);
        bundle.putInt("popupLocationInfo.displayId", this.f17639c);
        bundle.putInt("popupLocationInfo.left", this.f17640d);
        bundle.putInt("popupLocationInfo.top", this.f17641e);
        bundle.putInt("popupLocationInfo.right", this.f17642f);
        bundle.putInt("popupLocationInfo.bottom", this.f17643g);
        return bundle;
    }
}
