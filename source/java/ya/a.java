package ya;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f37751a;
    public final String b;

    public a(IBinder iBinder, String str) {
        this.f37751a = iBinder;
        this.b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f37751a;
    }
}
