package p;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class a implements r2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28587a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f28589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f28590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Intent f28591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public char f28592g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public char f28594i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f28596k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f28597l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f28598m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CharSequence f28599n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f28600o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28593h = 4096;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28595j = 4096;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f28601p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public PorterDuff.Mode f28602q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f28603r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f28604s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f28605t = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f28597l = context;
        this.f28587a = i11;
        this.b = i10;
        this.f28588c = i13;
        this.f28589d = charSequence;
    }

    @Override // r2.b
    public androidx.core.view.b a() {
        return null;
    }

    @Override // r2.b
    @NonNull
    public r2.b b(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    public final void c() {
        Drawable drawable = this.f28596k;
        if (drawable != null) {
            if (this.f28603r || this.f28604s) {
                Drawable drawableR = q2.a.r(drawable);
                this.f28596k = drawableR;
                Drawable drawableMutate = drawableR.mutate();
                this.f28596k = drawableMutate;
                if (this.f28603r) {
                    q2.a.o(drawableMutate, this.f28601p);
                }
                if (this.f28604s) {
                    q2.a.p(this.f28596k, this.f28602q);
                }
            }
        }
    }

    @Override // r2.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // r2.b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public r2.b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // r2.b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public r2.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // r2.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // r2.b, android.view.MenuItem
    @NonNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public r2.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // r2.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // r2.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f28595j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f28594i;
    }

    @Override // r2.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f28599n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f28596k;
    }

    @Override // r2.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f28601p;
    }

    @Override // r2.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f28602q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f28591f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f28587a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // r2.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f28593h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f28592g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f28588c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f28589d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f28590e;
        return charSequence != null ? charSequence : this.f28589d;
    }

    @Override // r2.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f28600o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // r2.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f28605t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f28605t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f28605t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f28605t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f28594i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f28605t = (z10 ? 1 : 0) | (this.f28605t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f28605t = (z10 ? 2 : 0) | (this.f28605t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f28605t = (z10 ? 16 : 0) | (this.f28605t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f28596k = drawable;
        c();
        return this;
    }

    @Override // r2.b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f28601p = colorStateList;
        this.f28603r = true;
        c();
        return this;
    }

    @Override // r2.b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f28602q = mode;
        this.f28604s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f28591f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f28592g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f28598m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f28592g = c10;
        this.f28594i = Character.toLowerCase(c11);
        return this;
    }

    @Override // r2.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f28589d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f28590e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.f28605t = (this.f28605t & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // r2.b, android.view.MenuItem
    @NonNull
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f28594i = Character.toLowerCase(c10);
        this.f28595j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // r2.b, android.view.MenuItem
    @NonNull
    public r2.b setContentDescription(CharSequence charSequence) {
        this.f28599n = charSequence;
        return this;
    }

    @Override // r2.b, android.view.MenuItem
    @NonNull
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f28592g = c10;
        this.f28593h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f28589d = this.f28597l.getResources().getString(i10);
        return this;
    }

    @Override // r2.b, android.view.MenuItem
    @NonNull
    public r2.b setTooltipText(CharSequence charSequence) {
        this.f28600o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f28596k = l2.b.f(this.f28597l, i10);
        c();
        return this;
    }

    @Override // r2.b, android.view.MenuItem
    @NonNull
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f28592g = c10;
        this.f28593h = KeyEvent.normalizeMetaState(i10);
        this.f28594i = Character.toLowerCase(c11);
        this.f28595j = KeyEvent.normalizeMetaState(i11);
        return this;
    }
}
