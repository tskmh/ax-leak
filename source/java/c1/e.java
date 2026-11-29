package c1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4616a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f4617c;

    public e(Context context) {
        this.f4616a = context;
        if (Build.VERSION.SDK_INT >= 35) {
            this.f4617c = new c(context);
        }
        this.b = b();
    }

    public d a(String str) {
        ArrayList arrayList = new ArrayList();
        f fVar = this.b;
        if (fVar != null) {
            arrayList.add(fVar.a(str));
        }
        f fVar2 = this.f4617c;
        if (fVar2 != null) {
            try {
                arrayList.add(fVar2.a(str));
            } catch (UnsupportedOperationException unused) {
            }
        }
        return new a(arrayList);
    }

    public final f b() {
        String string;
        try {
            ServiceInfo[] serviceInfoArr = this.f4616a.getPackageManager().getPackageInfo(this.f4616a.getPackageName(), 132).services;
            if (serviceInfoArr == null) {
                return null;
            }
            String str = null;
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                    if (str != null) {
                        throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                    }
                    str = string;
                }
            }
            if (str == null) {
                return null;
            }
            return c(str);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final f c(String str) {
        try {
            return (f) Class.forName(str).getConstructor(Context.class).newInstance(this.f4616a);
        } catch (Exception e10) {
            throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e10);
        }
    }
}
