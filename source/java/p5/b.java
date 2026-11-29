package p5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class b extends q {
    public static final String[] R = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final Property<i, PointF> S = new a(PointF.class, "topLeft");
    public static final Property<i, PointF> T = new C0557b(PointF.class, "bottomRight");
    public static final Property<View, PointF> U = new c(PointF.class, "bottomRight");
    public static final Property<View, PointF> V = new d(PointF.class, "topLeft");
    public static final Property<View, PointF> W = new e(PointF.class, "position");
    public static final m X = new m();
    public boolean Q = false;

    public class a extends Property<i, PointF> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.c(pointF);
        }
    }

    /* JADX INFO: renamed from: p5.b$b, reason: collision with other inner class name */
    public class C0557b extends Property<i, PointF> {
        public C0557b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.a(pointF);
        }
    }

    public class c extends Property<View, PointF> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            i0.d(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    public class d extends Property<View, PointF> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            i0.d(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    public class e extends Property<View, PointF> {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            i0.d(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    public class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f28825a;
        private final i mViewBounds;

        public f(i iVar) {
            this.f28825a = iVar;
            this.mViewBounds = iVar;
        }
    }

    public static class g extends AnimatorListenerAdapter implements q.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f28826a;
        public final Rect b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f28827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Rect f28828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f28829e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f28830f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f28831g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f28832h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f28833i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f28834j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f28835k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f28836l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f28837m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f28838n;

        public g(View view, Rect rect, boolean z10, Rect rect2, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f28826a = view;
            this.b = rect;
            this.f28827c = z10;
            this.f28828d = rect2;
            this.f28829e = z11;
            this.f28830f = i10;
            this.f28831g = i11;
            this.f28832h = i12;
            this.f28833i = i13;
            this.f28834j = i14;
            this.f28835k = i15;
            this.f28836l = i16;
            this.f28837m = i17;
        }

        @Override // p5.q.h
        public void b(@NonNull q qVar) {
        }

        @Override // p5.q.h
        public void c(@NonNull q qVar) {
        }

        @Override // p5.q.h
        public void f(@NonNull q qVar) {
            this.f28826a.setTag(l.b, this.f28826a.getClipBounds());
            this.f28826a.setClipBounds(this.f28829e ? null : this.f28828d);
        }

        @Override // p5.q.h
        public void h(@NonNull q qVar) {
            Rect rect = (Rect) this.f28826a.getTag(l.b);
            this.f28826a.setTag(l.b, null);
            this.f28826a.setClipBounds(rect);
        }

        @Override // p5.q.h
        public void k(@NonNull q qVar) {
            this.f28838n = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f28838n) {
                return;
            }
            Rect rect = null;
            if (z10) {
                if (!this.f28827c) {
                    rect = this.b;
                }
            } else if (!this.f28829e) {
                rect = this.f28828d;
            }
            this.f28826a.setClipBounds(rect);
            if (z10) {
                i0.d(this.f28826a, this.f28830f, this.f28831g, this.f28832h, this.f28833i);
            } else {
                i0.d(this.f28826a, this.f28834j, this.f28835k, this.f28836l, this.f28837m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            int iMax = Math.max(this.f28832h - this.f28830f, this.f28836l - this.f28834j);
            int iMax2 = Math.max(this.f28833i - this.f28831g, this.f28837m - this.f28835k);
            int i10 = z10 ? this.f28834j : this.f28830f;
            int i11 = z10 ? this.f28835k : this.f28831g;
            i0.d(this.f28826a, i10, i11, iMax + i10, iMax2 + i11);
            this.f28826a.setClipBounds(z10 ? this.f28828d : this.b);
        }
    }

    public static class h extends x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f28839a = false;
        public final ViewGroup b;

        public h(@NonNull ViewGroup viewGroup) {
            this.b = viewGroup;
        }

        @Override // p5.x, p5.q.h
        public void b(@NonNull q qVar) {
            if (!this.f28839a) {
                h0.b(this.b, false);
            }
            qVar.q0(this);
        }

        @Override // p5.x, p5.q.h
        public void f(@NonNull q qVar) {
            h0.b(this.b, false);
        }

        @Override // p5.x, p5.q.h
        public void h(@NonNull q qVar) {
            h0.b(this.b, true);
        }

        @Override // p5.x, p5.q.h
        public void k(@NonNull q qVar) {
            h0.b(this.b, false);
            this.f28839a = true;
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28840a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f28841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f28842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final View f28843e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f28844f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f28845g;

        public i(View view) {
            this.f28843e = view;
        }

        public void a(PointF pointF) {
            this.f28841c = Math.round(pointF.x);
            this.f28842d = Math.round(pointF.y);
            int i10 = this.f28845g + 1;
            this.f28845g = i10;
            if (this.f28844f == i10) {
                b();
            }
        }

        public final void b() {
            i0.d(this.f28843e, this.f28840a, this.b, this.f28841c, this.f28842d);
            this.f28844f = 0;
            this.f28845g = 0;
        }

        public void c(PointF pointF) {
            this.f28840a = Math.round(pointF.x);
            this.b = Math.round(pointF.y);
            int i10 = this.f28844f + 1;
            this.f28844f = i10;
            if (i10 == this.f28845g) {
                b();
            }
        }
    }

    public final void F0(d0 d0Var) {
        View view = d0Var.b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        d0Var.f28858a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        d0Var.f28858a.put("android:changeBounds:parent", d0Var.b.getParent());
        if (this.Q) {
            d0Var.f28858a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // p5.q
    @NonNull
    public String[] Y() {
        return R;
    }

    @Override // p5.q
    public boolean c0() {
        return true;
    }

    @Override // p5.q
    public void l(@NonNull d0 d0Var) {
        F0(d0Var);
    }

    @Override // p5.q
    public void q(@NonNull d0 d0Var) {
        Rect rect;
        F0(d0Var);
        if (!this.Q || (rect = (Rect) d0Var.b.getTag(l.b)) == null) {
            return;
        }
        d0Var.f28858a.put("android:changeBounds:clip", rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p5.q
    public Animator u(@NonNull ViewGroup viewGroup, d0 d0Var, d0 d0Var2) {
        int i10;
        int i11;
        Rect rect;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorC;
        if (d0Var == null || d0Var2 == null) {
            return null;
        }
        Map<String, Object> map = d0Var.f28858a;
        Map<String, Object> map2 = d0Var2.f28858a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = d0Var2.b;
        Rect rect2 = (Rect) d0Var.f28858a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) d0Var2.f28858a.get("android:changeBounds:bounds");
        int i12 = rect2.left;
        int i13 = rect3.left;
        int i14 = rect2.top;
        int i15 = rect3.top;
        int i16 = rect2.right;
        int i17 = rect3.right;
        int i18 = rect2.bottom;
        int i19 = rect3.bottom;
        int i20 = i16 - i12;
        int i21 = i18 - i14;
        int i22 = i17 - i13;
        int i23 = i19 - i15;
        Rect rect4 = (Rect) d0Var.f28858a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) d0Var2.f28858a.get("android:changeBounds:clip");
        if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
            i10 = 0;
        } else {
            i10 = (i12 == i13 && i14 == i15) ? 0 : 1;
            if (i16 != i17 || i18 != i19) {
                i10++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i10++;
        }
        int i24 = i10;
        if (i24 <= 0) {
            return null;
        }
        if (this.Q) {
            i0.d(view, i12, i14, Math.max(i20, i22) + i12, i14 + Math.max(i21, i23));
            ObjectAnimator objectAnimatorA = (i12 == i13 && i14 == i15) ? null : j.a(view, W, J().a(i12, i14, i13, i15));
            boolean z10 = rect4 == null;
            if (z10) {
                i11 = 0;
                rect = new Rect(0, 0, i20, i21);
            } else {
                i11 = 0;
                rect = rect4;
            }
            int i25 = rect5 == null ? 1 : i11;
            Rect rect6 = i25 != 0 ? new Rect(i11, i11, i22, i23) : rect5;
            if (rect.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect);
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", X, rect, rect6);
                g gVar = new g(view, rect, z10, rect6, i25, i12, i14, i16, i18, i13, i15, i17, i19);
                objectAnimatorOfObject.addListener(gVar);
                c(gVar);
            }
            animatorC = c0.c(objectAnimatorA, objectAnimatorOfObject);
        } else {
            i0.d(view, i12, i14, i16, i18);
            if (i24 != 2) {
                animatorC = (i12 == i13 && i14 == i15) ? j.a(view, U, J().a(i16, i18, i17, i19)) : j.a(view, V, J().a(i12, i14, i13, i15));
            } else if (i20 == i22 && i21 == i23) {
                animatorC = j.a(view, W, J().a(i12, i14, i13, i15));
            } else {
                i iVar = new i(view);
                ObjectAnimator objectAnimatorA2 = j.a(iVar, S, J().a(i12, i14, i13, i15));
                ObjectAnimator objectAnimatorA3 = j.a(iVar, T, J().a(i16, i18, i17, i19));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                animatorSet.addListener(new f(iVar));
                animatorC = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            h0.b(viewGroup4, true);
            O().c(new h(viewGroup4));
        }
        return animatorC;
    }
}
