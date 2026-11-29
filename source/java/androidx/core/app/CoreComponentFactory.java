package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import androidx.annotation.RestrictTo;

/* JADX WARN: Classes with same name are omitted, all sources:
  /workspace/apk_analysis/extracted/classes.dex
  /workspace/apk_analysis/extracted/classes4.dex
 */
/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class CoreComponentFactory extends android.app.AppComponentFactory {

    /* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes4.dex */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface CompatWrapped {
        Object getWrapper();
    }

    public interface a {
        Object a();
    }

    public static <T> T a(T t8) {
        T t10;
        return (!(t8 instanceof a) || (t10 = (T) ((a) t8).a()) == null) ? t8 : t10;
    }

    public Activity instantiateActivity(ClassLoader classLoader, String str, Intent intent) {
        return (Activity) a(super.instantiateActivity(classLoader, str, intent));
    }

    public Application instantiateApplication(ClassLoader classLoader, String str) {
        return (Application) a(super.instantiateApplication(classLoader, str));
    }

    public ContentProvider instantiateProvider(ClassLoader classLoader, String str) {
        return (ContentProvider) a(super.instantiateProvider(classLoader, str));
    }

    public BroadcastReceiver instantiateReceiver(ClassLoader classLoader, String str, Intent intent) {
        return (BroadcastReceiver) a(super.instantiateReceiver(classLoader, str, intent));
    }

    public Service instantiateService(ClassLoader classLoader, String str, Intent intent) {
        return (Service) a(super.instantiateService(classLoader, str, intent));
    }
}
