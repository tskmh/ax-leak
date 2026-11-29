package o;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class e extends b implements androidx.appcompat.view.menu.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f26681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContextView f26682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b.a f26683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference<View> f26684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.appcompat.view.menu.e f26687i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f26681c = context;
        this.f26682d = actionBarContextView;
        this.f26683e = aVar;
        androidx.appcompat.view.menu.e eVarT = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).T(1);
        this.f26687i = eVarT;
        eVarT.S(this);
        this.f26686h = z10;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(@NonNull androidx.appcompat.view.menu.e eVar, @NonNull MenuItem menuItem) {
        return this.f26683e.c(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(@NonNull androidx.appcompat.view.menu.e eVar) {
        k();
        this.f26682d.l();
    }

    @Override // o.b
    public void c() {
        if (this.f26685g) {
            return;
        }
        this.f26685g = true;
        this.f26683e.b(this);
    }

    @Override // o.b
    public View d() {
        WeakReference<View> weakReference = this.f26684f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // o.b
    public Menu e() {
        return this.f26687i;
    }

    @Override // o.b
    public MenuInflater f() {
        return new g(this.f26682d.getContext());
    }

    @Override // o.b
    public CharSequence g() {
        return this.f26682d.getSubtitle();
    }

    @Override // o.b
    public CharSequence i() {
        return this.f26682d.getTitle();
    }

    @Override // o.b
    public void k() {
        this.f26683e.d(this, this.f26687i);
    }

    @Override // o.b
    public boolean l() {
        return this.f26682d.j();
    }

    @Override // o.b
    public void m(View view) {
        this.f26682d.setCustomView(view);
        this.f26684f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // o.b
    public void n(int i10) {
        o(this.f26681c.getString(i10));
    }

    @Override // o.b
    public void o(CharSequence charSequence) {
        this.f26682d.setSubtitle(charSequence);
    }

    @Override // o.b
    public void q(int i10) {
        r(this.f26681c.getString(i10));
    }

    @Override // o.b
    public void r(CharSequence charSequence) {
        this.f26682d.setTitle(charSequence);
    }

    @Override // o.b
    public void s(boolean z10) {
        super.s(z10);
        this.f26682d.setTitleOptional(z10);
    }
}
