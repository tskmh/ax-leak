package c4;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f4776a = new Object();
    public static volatile Editable.Factory b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class<?> f4777c;

    @SuppressLint({"PrivateApi"})
    public b() {
        try {
            f4777c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (b == null) {
            synchronized (f4776a) {
                try {
                    if (b == null) {
                        b = new b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(@NonNull CharSequence charSequence) {
        Class<?> cls = f4777c;
        return cls != null ? a4.h.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
