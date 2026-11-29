package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.o0;
import androidx.core.view.y;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8076a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f8078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f8079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f8080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ViewGroup f8081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f8082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final t f8083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final kd.a f8084j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8085k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8086l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public q f8087m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8090p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8091q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8092r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8093s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8094t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8095u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f8096v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public List<r<B>> f8097w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Behavior f8098x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final AccessibilityManager f8099y;
    public static final TimeInterpolator A = kc.a.b;
    public static final TimeInterpolator B = kc.a.f21358a;
    public static final TimeInterpolator C = kc.a.f21360d;
    public static final boolean E = false;
    public static final int[] F = {jc.b.V};
    public static final String G = BaseTransientBottomBar.class.getSimpleName();

    @NonNull
    public static final Handler D = new Handler(Looper.getMainLooper(), new h());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8088n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Runnable f8089o = new i();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public com.google.android.material.snackbar.a.b f8100z = new l();

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @NonNull
        public final s f8101l = new s(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean J(View view) {
            return this.f8101l.a(view);
        }

        public final void U(@NonNull BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f8101l.c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            this.f8101l.b(coordinatorLayout, view, motionEvent);
            return super.o(coordinatorLayout, view, motionEvent);
        }
    }

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f8102a;

        public a(int i10) {
            this.f8102a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.R(this.f8102a);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f8083i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f8083i.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.f8083i.setScaleY(fFloatValue);
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.S();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f8084j.a(BaseTransientBottomBar.this.f8077c - BaseTransientBottomBar.this.f8076a, BaseTransientBottomBar.this.f8076a);
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8106a;
        public final /* synthetic */ int b;

        public e(int i10) {
            this.b = i10;
            this.f8106a = i10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.E) {
                o0.X(BaseTransientBottomBar.this.f8083i, iIntValue - this.f8106a);
            } else {
                BaseTransientBottomBar.this.f8083i.setTranslationY(iIntValue);
            }
            this.f8106a = iIntValue;
        }
    }

    public class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f8108a;

        public f(int i10) {
            this.f8108a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.R(this.f8108a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f8084j.b(0, BaseTransientBottomBar.this.b);
        }
    }

    public class g implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8109a = 0;

        public g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.E) {
                o0.X(BaseTransientBottomBar.this.f8083i, iIntValue - this.f8109a);
            } else {
                BaseTransientBottomBar.this.f8083i.setTranslationY(iIntValue);
            }
            this.f8109a = iIntValue;
        }
    }

    public class h implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                ((BaseTransientBottomBar) message.obj).a0();
                return true;
            }
            if (i10 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).L(message.arg1);
            return true;
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f8083i == null || baseTransientBottomBar.f8082h == null) {
                return;
            }
            int iHeight = (bd.t.a(BaseTransientBottomBar.this.f8082h).height() - BaseTransientBottomBar.this.J()) + ((int) BaseTransientBottomBar.this.f8083i.getTranslationY());
            if (iHeight >= BaseTransientBottomBar.this.f8094t) {
                BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
                baseTransientBottomBar2.f8095u = baseTransientBottomBar2.f8094t;
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f8083i.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.G, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
            baseTransientBottomBar3.f8095u = baseTransientBottomBar3.f8094t;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f8094t - iHeight;
            BaseTransientBottomBar.this.f8083i.requestLayout();
        }
    }

    public class j implements y {
        public j() {
        }

        @Override // androidx.core.view.y
        @NonNull
        public WindowInsetsCompat J(View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            BaseTransientBottomBar.this.f8090p = windowInsetsCompat.getSystemWindowInsetBottom();
            BaseTransientBottomBar.this.f8091q = windowInsetsCompat.getSystemWindowInsetLeft();
            BaseTransientBottomBar.this.f8092r = windowInsetsCompat.getSystemWindowInsetRight();
            BaseTransientBottomBar.this.g0();
            return windowInsetsCompat;
        }
    }

    public class k extends androidx.core.view.a {
        public k() {
        }

        @Override // androidx.core.view.a
        public void g(View view, @NonNull y2.p pVar) {
            super.g(view, pVar);
            pVar.a(1048576);
            pVar.q0(true);
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i10, Bundle bundle) {
            if (i10 != 1048576) {
                return super.j(view, i10, bundle);
            }
            BaseTransientBottomBar.this.A();
            return true;
        }
    }

    public class l implements com.google.android.material.snackbar.a.b {
        public l() {
        }

        @Override // com.google.android.material.snackbar.a.b
        public void a(int i10) {
            Handler handler = BaseTransientBottomBar.D;
            handler.sendMessage(handler.obtainMessage(1, i10, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.a.b
        public void show() {
            Handler handler = BaseTransientBottomBar.D;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.R(3);
        }
    }

    public class n implements SwipeDismissBehavior.c {
        public n() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void a(@NonNull View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.B(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void b(int i10) {
            if (i10 == 0) {
                com.google.android.material.snackbar.a.c().k(BaseTransientBottomBar.this.f8100z);
            } else if (i10 == 1 || i10 == 2) {
                com.google.android.material.snackbar.a.c().j(BaseTransientBottomBar.this.f8100z);
            }
        }
    }

    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t tVar = BaseTransientBottomBar.this.f8083i;
            if (tVar == null) {
                return;
            }
            if (tVar.getParent() != null) {
                BaseTransientBottomBar.this.f8083i.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f8083i.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.c0();
            } else {
                BaseTransientBottomBar.this.e0();
            }
        }
    }

    public class p extends AnimatorListenerAdapter {
        public p() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.S();
        }
    }

    public static class q implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<BaseTransientBottomBar> f8118a;

        @NonNull
        public final WeakReference<View> b;

        public q(@NonNull BaseTransientBottomBar baseTransientBottomBar, @NonNull View view) {
            this.f8118a = new WeakReference<>(baseTransientBottomBar);
            this.b = new WeakReference<>(view);
        }

        public static q a(@NonNull BaseTransientBottomBar baseTransientBottomBar, @NonNull View view) {
            q qVar = new q(baseTransientBottomBar, view);
            if (o0.Q(view)) {
                bd.r.b(view, qVar);
            }
            view.addOnAttachStateChangeListener(qVar);
            return qVar;
        }

        public View b() {
            return this.b.get();
        }

        public void c() {
            if (this.b.get() != null) {
                this.b.get().removeOnAttachStateChangeListener(this);
                bd.r.j(this.b.get(), this);
            }
            this.b.clear();
            this.f8118a.clear();
        }

        public final boolean d() {
            if (this.f8118a.get() != null) {
                return false;
            }
            c();
            return true;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (d() || !this.f8118a.get().f8088n) {
                return;
            }
            this.f8118a.get().T();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (d()) {
                return;
            }
            bd.r.b(view, this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (d()) {
                return;
            }
            bd.r.j(view, this);
        }
    }

    public static abstract class r<B> {
        public void a(B b, int i10) {
        }

        public void b(B b) {
        }
    }

    public static class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.google.android.material.snackbar.a.b f8119a;

        public s(@NonNull SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.Q(0.1f);
            swipeDismissBehavior.O(0.6f);
            swipeDismissBehavior.R(0);
        }

        public boolean a(View view) {
            return view instanceof t;
        }

        public void b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.B(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.a.c().j(this.f8119a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.a.c().k(this.f8119a);
            }
        }

        public void c(@NonNull BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f8119a = baseTransientBottomBar.f8100z;
        }
    }

    public static class t extends FrameLayout {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final View.OnTouchListener f8120l = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BaseTransientBottomBar<?> f8121a;
        public id.k b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f8123d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f8124e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f8125f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f8126g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ColorStateList f8127h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public PorterDuff.Mode f8128i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Rect f8129j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f8130k;

        public class a implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public t(@NonNull Context context, AttributeSet attributeSet) {
            super(od.a.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, jc.k.L5);
            if (typedArrayObtainStyledAttributes.hasValue(jc.k.S5)) {
                o0.u0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(jc.k.S5, 0));
            }
            this.f8122c = typedArrayObtainStyledAttributes.getInt(jc.k.O5, 0);
            if (typedArrayObtainStyledAttributes.hasValue(jc.k.U5) || typedArrayObtainStyledAttributes.hasValue(jc.k.V5)) {
                this.b = id.k.e(context2, attributeSet, 0, 0).m();
            }
            this.f8123d = typedArrayObtainStyledAttributes.getFloat(jc.k.P5, 1.0f);
            setBackgroundTintList(fd.c.a(context2, typedArrayObtainStyledAttributes, jc.k.Q5));
            setBackgroundTintMode(bd.r.i(typedArrayObtainStyledAttributes.getInt(jc.k.R5, -1), PorterDuff.Mode.SRC_IN));
            this.f8124e = typedArrayObtainStyledAttributes.getFloat(jc.k.N5, 1.0f);
            this.f8125f = typedArrayObtainStyledAttributes.getDimensionPixelSize(jc.k.M5, -1);
            this.f8126g = typedArrayObtainStyledAttributes.getDimensionPixelSize(jc.k.T5, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f8120l);
            setFocusable(true);
            if (getBackground() == null) {
                o0.q0(this, d());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f8121a = baseTransientBottomBar;
        }

        public void c(ViewGroup viewGroup) {
            this.f8130k = true;
            viewGroup.addView(this);
            this.f8130k = false;
        }

        @NonNull
        public final Drawable d() {
            int iK = vc.a.k(this, jc.b.f20333o, jc.b.f20328j, getBackgroundOverlayColorAlpha());
            id.k kVar = this.b;
            Drawable drawableZ = kVar != null ? BaseTransientBottomBar.z(iK, kVar) : BaseTransientBottomBar.y(iK, getResources());
            if (this.f8127h == null) {
                return q2.a.r(drawableZ);
            }
            Drawable drawableR = q2.a.r(drawableZ);
            q2.a.o(drawableR, this.f8127h);
            return drawableR;
        }

        public final void e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f8129j = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        public float getActionTextColorAlpha() {
            return this.f8124e;
        }

        public int getAnimationMode() {
            return this.f8122c;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.f8123d;
        }

        public int getMaxInlineActionWidth() {
            return this.f8126g;
        }

        public int getMaxWidth() {
            return this.f8125f;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f8121a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.O();
            }
            o0.j0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f8121a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.P();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f8121a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.Q();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.f8125f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.f8125f;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        public void setAnimationMode(int i10) {
            this.f8122c = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f8127h != null) {
                drawable = q2.a.r(drawable.mutate());
                q2.a.o(drawable, this.f8127h);
                q2.a.p(drawable, this.f8128i);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f8127h = colorStateList;
            if (getBackground() != null) {
                Drawable drawableR = q2.a.r(getBackground().mutate());
                q2.a.o(drawableR, colorStateList);
                q2.a.p(drawableR, this.f8128i);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f8128i = mode;
            if (getBackground() != null) {
                Drawable drawableR = q2.a.r(getBackground().mutate());
                q2.a.p(drawableR, mode);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f8130k || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            e((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f8121a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.g0();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f8120l);
            super.setOnClickListener(onClickListener);
        }
    }

    public BaseTransientBottomBar(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull View view, @NonNull kd.a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f8081g = viewGroup;
        this.f8084j = aVar;
        this.f8082h = context;
        bd.o.a(context);
        t tVar = (t) LayoutInflater.from(context).inflate(H(), viewGroup, false);
        this.f8083i = tVar;
        tVar.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            snackbarContentLayout.c(tVar.getActionTextColorAlpha());
            snackbarContentLayout.setMaxInlineActionWidth(tVar.getMaxInlineActionWidth());
        }
        tVar.addView(view);
        o0.o0(tVar, 1);
        o0.w0(tVar, 1);
        o0.v0(tVar, true);
        o0.A0(tVar, new j());
        o0.m0(tVar, new k());
        this.f8099y = (AccessibilityManager) context.getSystemService("accessibility");
        this.f8077c = dd.h.f(context, jc.b.F, 250);
        this.f8076a = dd.h.f(context, jc.b.F, 150);
        this.b = dd.h.f(context, jc.b.G, 75);
        this.f8078d = dd.h.g(context, jc.b.P, B);
        this.f8080f = dd.h.g(context, jc.b.P, C);
        this.f8079e = dd.h.g(context, jc.b.P, A);
    }

    @NonNull
    public static GradientDrawable y(int i10, @NonNull Resources resources) {
        float dimension = resources.getDimension(jc.d.f20368h0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    @NonNull
    public static id.g z(int i10, @NonNull id.k kVar) {
        id.g gVar = new id.g(kVar);
        gVar.a0(ColorStateList.valueOf(i10));
        return gVar;
    }

    public void A() {
        B(3);
    }

    public void B(int i10) {
        com.google.android.material.snackbar.a.c().b(this.f8100z, i10);
    }

    public final ValueAnimator C(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f8078d);
        valueAnimatorOfFloat.addUpdateListener(new b());
        return valueAnimatorOfFloat;
    }

    public View D() {
        q qVar = this.f8087m;
        if (qVar == null) {
            return null;
        }
        return qVar.b();
    }

    public int E() {
        return this.f8085k;
    }

    @NonNull
    public SwipeDismissBehavior<? extends View> F() {
        return new Behavior();
    }

    public final ValueAnimator G(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f8080f);
        valueAnimatorOfFloat.addUpdateListener(new c());
        return valueAnimatorOfFloat;
    }

    public int H() {
        return K() ? jc.h.f20448t : jc.h.b;
    }

    public final int I() {
        int height = this.f8083i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f8083i.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    public final int J() {
        int[] iArr = new int[2];
        this.f8083i.getLocationInWindow(iArr);
        return iArr[1] + this.f8083i.getHeight();
    }

    public boolean K() {
        TypedArray typedArrayObtainStyledAttributes = this.f8082h.obtainStyledAttributes(F);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    public final void L(int i10) {
        if (X() && this.f8083i.getVisibility() == 0) {
            w(i10);
        } else {
            R(i10);
        }
    }

    public boolean M() {
        return com.google.android.material.snackbar.a.c().e(this.f8100z);
    }

    public final boolean N() {
        ViewGroup.LayoutParams layoutParams = this.f8083i.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams).f() instanceof SwipeDismissBehavior);
    }

    public void O() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.f8083i.getRootWindowInsets()) == null) {
            return;
        }
        this.f8094t = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        g0();
    }

    public void P() {
        if (M()) {
            D.post(new m());
        }
    }

    public void Q() {
        if (this.f8096v) {
            b0();
            this.f8096v = false;
        }
    }

    public void R(int i10) {
        com.google.android.material.snackbar.a.c().h(this.f8100z);
        List<r<B>> list = this.f8097w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f8097w.get(size).a(this, i10);
            }
        }
        ViewParent parent = this.f8083i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f8083i);
        }
    }

    public void S() {
        com.google.android.material.snackbar.a.c().i(this.f8100z);
        List<r<B>> list = this.f8097w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f8097w.get(size).b(this);
            }
        }
    }

    public final void T() {
        this.f8093s = x();
        g0();
    }

    @NonNull
    public B U(View view) {
        q qVar = this.f8087m;
        if (qVar != null) {
            qVar.c();
        }
        this.f8087m = view == null ? null : q.a(this, view);
        return this;
    }

    @NonNull
    public B V(int i10) {
        this.f8085k = i10;
        return this;
    }

    public final void W(CoordinatorLayout.f fVar) {
        SwipeDismissBehavior<? extends View> swipeDismissBehaviorF = this.f8098x;
        if (swipeDismissBehaviorF == null) {
            swipeDismissBehaviorF = F();
        }
        if (swipeDismissBehaviorF instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorF).U(this);
        }
        swipeDismissBehaviorF.P(new n());
        fVar.o(swipeDismissBehaviorF);
        if (D() == null) {
            fVar.f1539g = 80;
        }
    }

    public boolean X() {
        AccessibilityManager accessibilityManager = this.f8099y;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    public final boolean Y() {
        return this.f8094t > 0 && !this.f8086l && N();
    }

    public void Z() {
        com.google.android.material.snackbar.a.c().m(E(), this.f8100z);
    }

    public final void a0() {
        if (this.f8083i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f8083i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                W((CoordinatorLayout.f) layoutParams);
            }
            this.f8083i.c(this.f8081g);
            T();
            this.f8083i.setVisibility(4);
        }
        if (o0.R(this.f8083i)) {
            b0();
        } else {
            this.f8096v = true;
        }
    }

    public final void b0() {
        if (X()) {
            v();
            return;
        }
        if (this.f8083i.getParent() != null) {
            this.f8083i.setVisibility(0);
        }
        S();
    }

    public final void c0() {
        ValueAnimator valueAnimatorC = C(0.0f, 1.0f);
        ValueAnimator valueAnimatorG = G(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorC, valueAnimatorG);
        animatorSet.setDuration(this.f8076a);
        animatorSet.addListener(new p());
        animatorSet.start();
    }

    public final void d0(int i10) {
        ValueAnimator valueAnimatorC = C(1.0f, 0.0f);
        valueAnimatorC.setDuration(this.b);
        valueAnimatorC.addListener(new a(i10));
        valueAnimatorC.start();
    }

    public final void e0() {
        int I = I();
        if (E) {
            o0.X(this.f8083i, I);
        } else {
            this.f8083i.setTranslationY(I);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(I, 0);
        valueAnimator.setInterpolator(this.f8079e);
        valueAnimator.setDuration(this.f8077c);
        valueAnimator.addListener(new d());
        valueAnimator.addUpdateListener(new e(I));
        valueAnimator.start();
    }

    public final void f0(int i10) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, I());
        valueAnimator.setInterpolator(this.f8079e);
        valueAnimator.setDuration(this.f8077c);
        valueAnimator.addListener(new f(i10));
        valueAnimator.addUpdateListener(new g());
        valueAnimator.start();
    }

    public final void g0() {
        ViewGroup.LayoutParams layoutParams = this.f8083i.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Log.w(G, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (this.f8083i.f8129j == null) {
            Log.w(G, "Unable to update margins because original view margins are not set");
            return;
        }
        if (this.f8083i.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i10 = this.f8083i.f8129j.bottom + (D() != null ? this.f8093s : this.f8090p);
        int i11 = this.f8083i.f8129j.left + this.f8091q;
        int i12 = this.f8083i.f8129j.right + this.f8092r;
        int i13 = this.f8083i.f8129j.top;
        boolean z10 = (marginLayoutParams.bottomMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12 && marginLayoutParams.topMargin == i13) ? false : true;
        if (z10) {
            marginLayoutParams.bottomMargin = i10;
            marginLayoutParams.leftMargin = i11;
            marginLayoutParams.rightMargin = i12;
            marginLayoutParams.topMargin = i13;
            this.f8083i.requestLayout();
        }
        if ((z10 || this.f8095u != this.f8094t) && Build.VERSION.SDK_INT >= 29 && Y()) {
            this.f8083i.removeCallbacks(this.f8089o);
            this.f8083i.post(this.f8089o);
        }
    }

    @NonNull
    public B u(r<B> rVar) {
        if (rVar == null) {
            return this;
        }
        if (this.f8097w == null) {
            this.f8097w = new ArrayList();
        }
        this.f8097w.add(rVar);
        return this;
    }

    public void v() {
        this.f8083i.post(new o());
    }

    public final void w(int i10) {
        if (this.f8083i.getAnimationMode() == 1) {
            d0(i10);
        } else {
            f0(i10);
        }
    }

    public final int x() {
        if (D() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        D().getLocationOnScreen(iArr);
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        this.f8081g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f8081g.getHeight()) - i10;
    }
}
