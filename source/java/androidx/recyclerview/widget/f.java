package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.core.view.o0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class f extends r {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f2707s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<RecyclerView.g0> f2708h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<RecyclerView.g0> f2709i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<j> f2710j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<i> f2711k = new ArrayList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<ArrayList<RecyclerView.g0>> f2712l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<ArrayList<j>> f2713m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<ArrayList<i>> f2714n = new ArrayList<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList<RecyclerView.g0> f2715o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList<RecyclerView.g0> f2716p = new ArrayList<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<RecyclerView.g0> f2717q = new ArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList<RecyclerView.g0> f2718r = new ArrayList<>();

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2719a;

        public a(ArrayList arrayList) {
            this.f2719a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f2719a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                j jVar = (j) obj;
                f.this.S(jVar.f2744a, jVar.b, jVar.f2745c, jVar.f2746d, jVar.f2747e);
            }
            this.f2719a.clear();
            f.this.f2713m.remove(this.f2719a);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2720a;

        public b(ArrayList arrayList) {
            this.f2720a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f2720a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                f.this.R((i) obj);
            }
            this.f2720a.clear();
            f.this.f2714n.remove(this.f2720a);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f2721a;

        public c(ArrayList arrayList) {
            this.f2721a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f2721a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                f.this.Q((RecyclerView.g0) obj);
            }
            this.f2721a.clear();
            f.this.f2712l.remove(this.f2721a);
        }
    }

    public class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.g0 f2722a;
        public final /* synthetic */ ViewPropertyAnimator b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f2723c;

        public d(RecyclerView.g0 g0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f2722a = g0Var;
            this.b = viewPropertyAnimator;
            this.f2723c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.b.setListener(null);
            this.f2723c.setAlpha(1.0f);
            f.this.G(this.f2722a);
            f.this.f2717q.remove(this.f2722a);
            f.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f.this.H(this.f2722a);
        }
    }

    public class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.g0 f2725a;
        public final /* synthetic */ View b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ViewPropertyAnimator f2726c;

        public e(RecyclerView.g0 g0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f2725a = g0Var;
            this.b = view;
            this.f2726c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2726c.setListener(null);
            f.this.A(this.f2725a);
            f.this.f2715o.remove(this.f2725a);
            f.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f.this.B(this.f2725a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$f, reason: collision with other inner class name */
    public class C0059f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.g0 f2728a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f2729c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f2730d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ViewPropertyAnimator f2731e;

        public C0059f(RecyclerView.g0 g0Var, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f2728a = g0Var;
            this.b = i10;
            this.f2729c = view;
            this.f2730d = i11;
            this.f2731e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.b != 0) {
                this.f2729c.setTranslationX(0.0f);
            }
            if (this.f2730d != 0) {
                this.f2729c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2731e.setListener(null);
            f.this.E(this.f2728a);
            f.this.f2716p.remove(this.f2728a);
            f.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f.this.F(this.f2728a);
        }
    }

    public class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f2733a;
        public final /* synthetic */ ViewPropertyAnimator b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f2734c;

        public g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f2733a = iVar;
            this.b = viewPropertyAnimator;
            this.f2734c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.b.setListener(null);
            this.f2734c.setAlpha(1.0f);
            this.f2734c.setTranslationX(0.0f);
            this.f2734c.setTranslationY(0.0f);
            f.this.C(this.f2733a.f2739a, true);
            f.this.f2718r.remove(this.f2733a.f2739a);
            f.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f.this.D(this.f2733a.f2739a, true);
        }
    }

    public class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f2736a;
        public final /* synthetic */ ViewPropertyAnimator b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f2737c;

        public h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f2736a = iVar;
            this.b = viewPropertyAnimator;
            this.f2737c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.b.setListener(null);
            this.f2737c.setAlpha(1.0f);
            this.f2737c.setTranslationX(0.0f);
            this.f2737c.setTranslationY(0.0f);
            f.this.C(this.f2736a.b, false);
            f.this.f2718r.remove(this.f2736a.b);
            f.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f.this.D(this.f2736a.b, false);
        }
    }

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.g0 f2744a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2745c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2746d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2747e;

        public j(RecyclerView.g0 g0Var, int i10, int i11, int i12, int i13) {
            this.f2744a = g0Var;
            this.b = i10;
            this.f2745c = i11;
            this.f2746d = i12;
            this.f2747e = i13;
        }
    }

    public void Q(RecyclerView.g0 g0Var) {
        View view = g0Var.f2566a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f2715o.add(g0Var);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(l()).setListener(new e(g0Var, view, viewPropertyAnimatorAnimate)).start();
    }

    public void R(i iVar) {
        RecyclerView.g0 g0Var = iVar.f2739a;
        View view = g0Var == null ? null : g0Var.f2566a;
        RecyclerView.g0 g0Var2 = iVar.b;
        View view2 = g0Var2 != null ? g0Var2.f2566a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f2718r.add(iVar.f2739a);
            duration.translationX(iVar.f2742e - iVar.f2740c);
            duration.translationY(iVar.f2743f - iVar.f2741d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f2718r.add(iVar.b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    public void S(RecyclerView.g0 g0Var, int i10, int i11, int i12, int i13) {
        View view = g0Var.f2566a;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f2716p.add(g0Var);
        viewPropertyAnimatorAnimate.setDuration(n()).setListener(new C0059f(g0Var, i14, view, i15, viewPropertyAnimatorAnimate)).start();
    }

    public final void T(RecyclerView.g0 g0Var) {
        View view = g0Var.f2566a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f2717q.add(g0Var);
        viewPropertyAnimatorAnimate.setDuration(o()).alpha(0.0f).setListener(new d(g0Var, viewPropertyAnimatorAnimate, view)).start();
    }

    public void U(List<RecyclerView.g0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).f2566a.animate().cancel();
        }
    }

    public void V() {
        if (p()) {
            return;
        }
        i();
    }

    public final void W(List<i> list, RecyclerView.g0 g0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = list.get(size);
            if (Y(iVar, g0Var) && iVar.f2739a == null && iVar.b == null) {
                list.remove(iVar);
            }
        }
    }

    public final void X(i iVar) {
        RecyclerView.g0 g0Var = iVar.f2739a;
        if (g0Var != null) {
            Y(iVar, g0Var);
        }
        RecyclerView.g0 g0Var2 = iVar.b;
        if (g0Var2 != null) {
            Y(iVar, g0Var2);
        }
    }

    public final boolean Y(i iVar, RecyclerView.g0 g0Var) {
        boolean z10 = false;
        if (iVar.b == g0Var) {
            iVar.b = null;
        } else {
            if (iVar.f2739a != g0Var) {
                return false;
            }
            iVar.f2739a = null;
            z10 = true;
        }
        g0Var.f2566a.setAlpha(1.0f);
        g0Var.f2566a.setTranslationX(0.0f);
        g0Var.f2566a.setTranslationY(0.0f);
        C(g0Var, z10);
        return true;
    }

    public final void Z(RecyclerView.g0 g0Var) {
        if (f2707s == null) {
            f2707s = new ValueAnimator().getInterpolator();
        }
        g0Var.f2566a.animate().setInterpolator(f2707s);
        j(g0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean g(@NonNull RecyclerView.g0 g0Var, @NonNull List<Object> list) {
        return !list.isEmpty() || super.g(g0Var, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    @SuppressLint({"UnknownNullness"})
    public void j(RecyclerView.g0 g0Var) {
        View view = g0Var.f2566a;
        view.animate().cancel();
        int size = this.f2710j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.f2710j.get(size).f2744a == g0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(g0Var);
                this.f2710j.remove(size);
            }
        }
        W(this.f2711k, g0Var);
        if (this.f2708h.remove(g0Var)) {
            view.setAlpha(1.0f);
            G(g0Var);
        }
        if (this.f2709i.remove(g0Var)) {
            view.setAlpha(1.0f);
            A(g0Var);
        }
        for (int size2 = this.f2714n.size() - 1; size2 >= 0; size2--) {
            ArrayList<i> arrayList = this.f2714n.get(size2);
            W(arrayList, g0Var);
            if (arrayList.isEmpty()) {
                this.f2714n.remove(size2);
            }
        }
        for (int size3 = this.f2713m.size() - 1; size3 >= 0; size3--) {
            ArrayList<j> arrayList2 = this.f2713m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (arrayList2.get(size4).f2744a == g0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(g0Var);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f2713m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f2712l.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.g0> arrayList3 = this.f2712l.get(size5);
            if (arrayList3.remove(g0Var)) {
                view.setAlpha(1.0f);
                A(g0Var);
                if (arrayList3.isEmpty()) {
                    this.f2712l.remove(size5);
                }
            }
        }
        this.f2717q.remove(g0Var);
        this.f2715o.remove(g0Var);
        this.f2718r.remove(g0Var);
        this.f2716p.remove(g0Var);
        V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void k() {
        int size = this.f2710j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.f2710j.get(size);
            View view = jVar.f2744a.f2566a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.f2744a);
            this.f2710j.remove(size);
        }
        for (int size2 = this.f2708h.size() - 1; size2 >= 0; size2--) {
            G(this.f2708h.get(size2));
            this.f2708h.remove(size2);
        }
        int size3 = this.f2709i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.g0 g0Var = this.f2709i.get(size3);
            g0Var.f2566a.setAlpha(1.0f);
            A(g0Var);
            this.f2709i.remove(size3);
        }
        for (int size4 = this.f2711k.size() - 1; size4 >= 0; size4--) {
            X(this.f2711k.get(size4));
        }
        this.f2711k.clear();
        if (p()) {
            for (int size5 = this.f2713m.size() - 1; size5 >= 0; size5--) {
                ArrayList<j> arrayList = this.f2713m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = arrayList.get(size6);
                    View view2 = jVar2.f2744a.f2566a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    E(jVar2.f2744a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f2713m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f2712l.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.g0> arrayList2 = this.f2712l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.g0 g0Var2 = arrayList2.get(size8);
                    g0Var2.f2566a.setAlpha(1.0f);
                    A(g0Var2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f2712l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f2714n.size() - 1; size9 >= 0; size9--) {
                ArrayList<i> arrayList3 = this.f2714n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    X(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f2714n.remove(arrayList3);
                    }
                }
            }
            U(this.f2717q);
            U(this.f2716p);
            U(this.f2715o);
            U(this.f2718r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean p() {
        return (this.f2709i.isEmpty() && this.f2711k.isEmpty() && this.f2710j.isEmpty() && this.f2708h.isEmpty() && this.f2716p.isEmpty() && this.f2717q.isEmpty() && this.f2715o.isEmpty() && this.f2718r.isEmpty() && this.f2713m.isEmpty() && this.f2712l.isEmpty() && this.f2714n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void u() {
        boolean zIsEmpty = this.f2708h.isEmpty();
        boolean zIsEmpty2 = this.f2710j.isEmpty();
        boolean zIsEmpty3 = this.f2711k.isEmpty();
        boolean zIsEmpty4 = this.f2709i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        ArrayList<RecyclerView.g0> arrayList = this.f2708h;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            RecyclerView.g0 g0Var = arrayList.get(i10);
            i10++;
            T(g0Var);
        }
        this.f2708h.clear();
        if (!zIsEmpty2) {
            ArrayList<j> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.f2710j);
            this.f2713m.add(arrayList2);
            this.f2710j.clear();
            a aVar = new a(arrayList2);
            if (zIsEmpty) {
                aVar.run();
            } else {
                o0.f0(arrayList2.get(0).f2744a.f2566a, aVar, o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList<i> arrayList3 = new ArrayList<>();
            arrayList3.addAll(this.f2711k);
            this.f2714n.add(arrayList3);
            this.f2711k.clear();
            b bVar = new b(arrayList3);
            if (zIsEmpty) {
                bVar.run();
            } else {
                o0.f0(arrayList3.get(0).f2739a.f2566a, bVar, o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.g0> arrayList4 = new ArrayList<>();
        arrayList4.addAll(this.f2709i);
        this.f2712l.add(arrayList4);
        this.f2709i.clear();
        c cVar = new c(arrayList4);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            cVar.run();
        } else {
            o0.f0(arrayList4.get(0).f2566a, cVar, (!zIsEmpty ? o() : 0L) + Math.max(!zIsEmpty2 ? n() : 0L, zIsEmpty3 ? 0L : m()));
        }
    }

    @Override // androidx.recyclerview.widget.r
    @SuppressLint({"UnknownNullness"})
    public boolean w(RecyclerView.g0 g0Var) {
        Z(g0Var);
        g0Var.f2566a.setAlpha(0.0f);
        this.f2709i.add(g0Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.r
    @SuppressLint({"UnknownNullness"})
    public boolean x(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i10, int i11, int i12, int i13) {
        if (g0Var == g0Var2) {
            return y(g0Var, i10, i11, i12, i13);
        }
        float translationX = g0Var.f2566a.getTranslationX();
        float translationY = g0Var.f2566a.getTranslationY();
        float alpha = g0Var.f2566a.getAlpha();
        Z(g0Var);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        g0Var.f2566a.setTranslationX(translationX);
        g0Var.f2566a.setTranslationY(translationY);
        g0Var.f2566a.setAlpha(alpha);
        if (g0Var2 != null) {
            Z(g0Var2);
            g0Var2.f2566a.setTranslationX(-i14);
            g0Var2.f2566a.setTranslationY(-i15);
            g0Var2.f2566a.setAlpha(0.0f);
        }
        this.f2711k.add(new i(g0Var, g0Var2, i10, i11, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.r
    @SuppressLint({"UnknownNullness"})
    public boolean y(RecyclerView.g0 g0Var, int i10, int i11, int i12, int i13) {
        View view = g0Var.f2566a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) g0Var.f2566a.getTranslationY());
        Z(g0Var);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            E(g0Var);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.f2710j.add(new j(g0Var, translationX, translationY, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.r
    @SuppressLint({"UnknownNullness"})
    public boolean z(RecyclerView.g0 g0Var) {
        Z(g0Var);
        this.f2708h.add(g0Var);
        return true;
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.g0 f2739a;
        public RecyclerView.g0 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2740c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2741d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2742e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2743f;

        public i(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2) {
            this.f2739a = g0Var;
            this.b = g0Var2;
        }

        @SuppressLint({"UnknownNullness"})
        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f2739a + ", newHolder=" + this.b + ", fromX=" + this.f2740c + ", fromY=" + this.f2741d + ", toX=" + this.f2742e + ", toY=" + this.f2743f + '}';
        }

        public i(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i10, int i11, int i12, int i13) {
            this(g0Var, g0Var2);
            this.f2740c = i10;
            this.f2741d = i11;
            this.f2742e = i12;
            this.f2743f = i13;
        }
    }
}
