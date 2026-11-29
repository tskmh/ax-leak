package q;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class y0 extends ContextWrapper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f29723c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ArrayList<WeakReference<y0>> f29724d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f29725a;
    public final Resources.Theme b;

    public y0(@NonNull Context context) {
        super(context);
        if (!g1.c()) {
            this.f29725a = new a1(this, context.getResources());
            this.b = null;
            return;
        }
        g1 g1Var = new g1(this, context.getResources());
        this.f29725a = g1Var;
        Resources.Theme themeNewTheme = g1Var.newTheme();
        this.b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    public static boolean a(@NonNull Context context) {
        return ((context instanceof y0) || (context.getResources() instanceof a1) || (context.getResources() instanceof g1) || !g1.c()) ? false : true;
    }

    public static Context b(@NonNull Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f29723c) {
            try {
                ArrayList<WeakReference<y0>> arrayList = f29724d;
                if (arrayList == null) {
                    f29724d = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<y0> weakReference = f29724d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f29724d.remove(size);
                        }
                    }
                    for (int size2 = f29724d.size() - 1; size2 >= 0; size2--) {
                        WeakReference<y0> weakReference2 = f29724d.get(size2);
                        y0 y0Var = weakReference2 != null ? weakReference2.get() : null;
                        if (y0Var != null && y0Var.getBaseContext() == context) {
                            return y0Var;
                        }
                    }
                }
                y0 y0Var2 = new y0(context);
                f29724d.add(new WeakReference<>(y0Var2));
                return y0Var2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f29725a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f29725a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        Resources.Theme theme = this.b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
