package md;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.core.view.o0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class p extends r {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final boolean f23185s = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f23188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AutoCompleteTextView f23189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View.OnClickListener f23190i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View.OnFocusChangeListener f23191j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final y2.c.a f23192k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f23193l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f23194m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f23195n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f23196o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AccessibilityManager f23197p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f23198q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f23199r;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p.this.r();
            p.this.f23199r.start();
        }
    }

    public p(@NonNull com.google.android.material.textfield.a aVar) {
        super(aVar);
        this.f23190i = new View.OnClickListener() { // from class: md.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f23181a.J();
            }
        };
        this.f23191j = new View.OnFocusChangeListener() { // from class: md.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                p.y(this.f23182a, view, z10);
            }
        };
        this.f23192k = new y2.c.a() { // from class: md.n
            @Override // y2.c.a
            public final void onTouchExplorationStateChanged(boolean z10) {
                p.w(this.f23183a, z10);
            }
        };
        this.f23196o = Long.MAX_VALUE;
        this.f23187f = dd.h.f(aVar.getContext(), jc.b.L, 67);
        this.f23186e = dd.h.f(aVar.getContext(), jc.b.L, 50);
        this.f23188g = dd.h.g(aVar.getContext(), jc.b.Q, kc.a.f21358a);
    }

    public static /* synthetic */ void A(p pVar) {
        pVar.K();
        pVar.H(false);
    }

    @NonNull
    public static AutoCompleteTextView D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private void F() {
        this.f23199r = E(this.f23187f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorE = E(this.f23186e, 1.0f, 0.0f);
        this.f23198q = valueAnimatorE;
        valueAnimatorE.addListener(new a());
    }

    public static /* synthetic */ void v(p pVar) {
        boolean zIsPopupShowing = pVar.f23189h.isPopupShowing();
        pVar.H(zIsPopupShowing);
        pVar.f23194m = zIsPopupShowing;
    }

    public static /* synthetic */ void w(p pVar, boolean z10) {
        AutoCompleteTextView autoCompleteTextView = pVar.f23189h;
        if (autoCompleteTextView == null || q.a(autoCompleteTextView)) {
            return;
        }
        o0.w0(pVar.f23203d, z10 ? 2 : 1);
    }

    public static /* synthetic */ void x(p pVar, ValueAnimator valueAnimator) {
        pVar.getClass();
        pVar.f23203d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(p pVar, View view, boolean z10) {
        pVar.f23193l = z10;
        pVar.r();
        if (z10) {
            return;
        }
        pVar.H(false);
        pVar.f23194m = false;
    }

    public static /* synthetic */ boolean z(p pVar, View view, MotionEvent motionEvent) {
        pVar.getClass();
        if (motionEvent.getAction() == 1) {
            if (pVar.G()) {
                pVar.f23194m = false;
            }
            pVar.J();
            pVar.K();
        }
        return false;
    }

    public final ValueAnimator E(int i10, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f23188g);
        valueAnimatorOfFloat.setDuration(i10);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: md.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                p.x(this.f23178a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    public final boolean G() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f23196o;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    public final void H(boolean z10) {
        if (this.f23195n != z10) {
            this.f23195n = z10;
            this.f23199r.cancel();
            this.f23198q.start();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void I() {
        this.f23189h.setOnTouchListener(new View.OnTouchListener() { // from class: md.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return p.z(this.f23179a, view, motionEvent);
            }
        });
        if (f23185s) {
            this.f23189h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: md.k
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    p.A(this.f23180a);
                }
            });
        }
        this.f23189h.setThreshold(0);
    }

    public final void J() {
        if (this.f23189h == null) {
            return;
        }
        if (G()) {
            this.f23194m = false;
        }
        if (this.f23194m) {
            this.f23194m = false;
            return;
        }
        if (f23185s) {
            H(!this.f23195n);
        } else {
            this.f23195n = !this.f23195n;
            r();
        }
        if (!this.f23195n) {
            this.f23189h.dismissDropDown();
        } else {
            this.f23189h.requestFocus();
            this.f23189h.showDropDown();
        }
    }

    public final void K() {
        this.f23194m = true;
        this.f23196o = System.currentTimeMillis();
    }

    @Override // md.r
    public void a(Editable editable) {
        if (this.f23197p.isTouchExplorationEnabled() && q.a(this.f23189h) && !this.f23203d.hasFocus()) {
            this.f23189h.dismissDropDown();
        }
        this.f23189h.post(new Runnable() { // from class: md.o
            @Override // java.lang.Runnable
            public final void run() {
                p.v(this.f23184a);
            }
        });
    }

    @Override // md.r
    public int c() {
        return jc.i.f20457g;
    }

    @Override // md.r
    public int d() {
        return f23185s ? jc.e.f20399j : jc.e.f20400k;
    }

    @Override // md.r
    public View.OnFocusChangeListener e() {
        return this.f23191j;
    }

    @Override // md.r
    public View.OnClickListener f() {
        return this.f23190i;
    }

    @Override // md.r
    public y2.c.a h() {
        return this.f23192k;
    }

    @Override // md.r
    public boolean i(int i10) {
        return i10 != 0;
    }

    @Override // md.r
    public boolean j() {
        return true;
    }

    @Override // md.r
    public boolean k() {
        return this.f23193l;
    }

    @Override // md.r
    public boolean l() {
        return true;
    }

    @Override // md.r
    public boolean m() {
        return this.f23195n;
    }

    @Override // md.r
    public void n(EditText editText) {
        this.f23189h = D(editText);
        I();
        this.f23201a.setErrorIconDrawable((Drawable) null);
        if (!q.a(editText) && this.f23197p.isTouchExplorationEnabled()) {
            o0.w0(this.f23203d, 2);
        }
        this.f23201a.setEndIconVisible(true);
    }

    @Override // md.r
    public void o(View view, @NonNull y2.p pVar) {
        if (!q.a(this.f23189h)) {
            pVar.l0(Spinner.class.getName());
        }
        if (pVar.V()) {
            pVar.x0(null);
        }
    }

    @Override // md.r
    @SuppressLint({"WrongConstant"})
    public void p(View view, @NonNull AccessibilityEvent accessibilityEvent) {
        if (!this.f23197p.isEnabled() || q.a(this.f23189h)) {
            return;
        }
        boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f23195n && !this.f23189h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            J();
            K();
        }
    }

    @Override // md.r
    public void s() {
        F();
        this.f23197p = (AccessibilityManager) this.f23202c.getSystemService("accessibility");
    }

    @Override // md.r
    public boolean t() {
        return true;
    }

    @Override // md.r
    @SuppressLint({"ClickableViewAccessibility"})
    public void u() {
        AutoCompleteTextView autoCompleteTextView = this.f23189h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f23185s) {
                this.f23189h.setOnDismissListener(null);
            }
        }
    }
}
