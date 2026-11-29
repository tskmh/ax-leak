package p5;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f28903a;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewGroup f28904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f28905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f28906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f28907f;

    public n(@NonNull ViewGroup viewGroup, @NonNull View view) {
        this.f28904c = viewGroup;
        this.f28905d = view;
    }

    public static n c(@NonNull ViewGroup viewGroup) {
        return (n) viewGroup.getTag(l.f28896c);
    }

    public static void f(@NonNull ViewGroup viewGroup, n nVar) {
        viewGroup.setTag(l.f28896c, nVar);
    }

    public void a() {
        if (this.b > 0 || this.f28905d != null) {
            d().removeAllViews();
            if (this.b > 0) {
                LayoutInflater.from(this.f28903a).inflate(this.b, this.f28904c);
            } else {
                this.f28904c.addView(this.f28905d);
            }
        }
        Runnable runnable = this.f28906e;
        if (runnable != null) {
            runnable.run();
        }
        f(this.f28904c, this);
    }

    public void b() {
        Runnable runnable;
        if (c(this.f28904c) != this || (runnable = this.f28907f) == null) {
            return;
        }
        runnable.run();
    }

    @NonNull
    public ViewGroup d() {
        return this.f28904c;
    }

    public boolean e() {
        return this.b > 0;
    }
}
