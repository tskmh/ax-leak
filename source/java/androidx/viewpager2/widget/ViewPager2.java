package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.core.view.o0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import y2.p;
import y2.s;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f2903u = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f2904a;
    public final Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.viewpager2.widget.a f2905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView.j f2908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearLayoutManager f2909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Parcelable f2911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RecyclerView f2912j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.recyclerview.widget.o f2913k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.viewpager2.widget.c f2914l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.viewpager2.widget.a f2915m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public v5.b f2916n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.viewpager2.widget.b f2917o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RecyclerView.n f2918p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2919q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2920r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2921s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public e f2922t;

    public class a extends g {
        public a() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f2907e = true;
            viewPager2.f2914l.l();
        }
    }

    public class b extends i {
        public b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void a(int i10) {
            if (i10 == 0) {
                ViewPager2.this.o();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void c(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f2906d != i10) {
                viewPager2.f2906d = i10;
                viewPager2.f2922t.r();
            }
        }
    }

    public class c extends i {
        public c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void c(int i10) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f2912j.requestFocus(2);
            }
        }
    }

    public class d implements RecyclerView.s {
        public d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void a(@NonNull View view) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void b(@NonNull View view) {
            RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) rVar).width != -1 || ((ViewGroup.MarginLayoutParams) rVar).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }
    }

    public abstract class e {
        public e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int i10) {
            return false;
        }

        public boolean c(int i10, Bundle bundle) {
            return false;
        }

        public boolean d() {
            return false;
        }

        public void e(RecyclerView.h<?> hVar) {
        }

        public void f(RecyclerView.h<?> hVar) {
        }

        public String g() {
            throw new IllegalStateException("Not implemented.");
        }

        public void h(@NonNull androidx.viewpager2.widget.a aVar, @NonNull RecyclerView recyclerView) {
        }

        public void i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        public void j(@NonNull p pVar) {
        }

        public void k(@NonNull View view, @NonNull p pVar) {
        }

        public boolean l(int i10) {
            throw new IllegalStateException("Not implemented.");
        }

        public boolean m(int i10, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        public void n() {
        }

        public CharSequence o() {
            throw new IllegalStateException("Not implemented.");
        }

        public void p(@NonNull AccessibilityEvent accessibilityEvent) {
        }

        public void q() {
        }

        public void r() {
        }

        public void s() {
        }

        public void t() {
        }

        public /* synthetic */ e(ViewPager2 viewPager2, a aVar) {
            this();
        }
    }

    public class f extends e {
        public f() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean b(int i10) {
            return (i10 == 8192 || i10 == 4096) && !ViewPager2.this.e();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void j(@NonNull p pVar) {
            if (ViewPager2.this.e()) {
                return;
            }
            pVar.d0(p.a.f37250r);
            pVar.d0(p.a.f37249q);
            pVar.G0(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean l(int i10) {
            if (b(i10)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public CharSequence o() {
            if (d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    public static abstract class g extends RecyclerView.j {
        public g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void b(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void c(int i10, int i11, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void d(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void e(int i10, int i11, int i12) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void f(int i10, int i11) {
            a();
        }

        public /* synthetic */ g(a aVar) {
            this();
        }
    }

    public class h extends LinearLayoutManager {
        public h(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.q
        public void R0(@NonNull RecyclerView.x xVar, @NonNull RecyclerView.c0 c0Var, @NonNull p pVar) {
            super.R0(xVar, c0Var, pVar);
            ViewPager2.this.f2922t.j(pVar);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void R1(@NonNull RecyclerView.c0 c0Var, @NonNull int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.R1(c0Var, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void U0(@NonNull RecyclerView.x xVar, @NonNull RecyclerView.c0 c0Var, @NonNull View view, @NonNull p pVar) {
            ViewPager2.this.f2922t.k(view, pVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public boolean m1(@NonNull RecyclerView.x xVar, @NonNull RecyclerView.c0 c0Var, int i10, Bundle bundle) {
            return ViewPager2.this.f2922t.b(i10) ? ViewPager2.this.f2922t.l(i10) : super.m1(xVar, c0Var, i10, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public boolean x1(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10, boolean z11) {
            return false;
        }
    }

    public static abstract class i {
        public void a(int i10) {
        }

        public void b(int i10, float f10, int i11) {
        }

        public void c(int i10) {
        }
    }

    public class j extends e {
        public final s b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s f2928c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView.j f2929d;

        public class a implements s {
            public a() {
            }

            @Override // y2.s
            public boolean a(@NonNull View view, s.a aVar) {
                j.this.x(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        public class b implements s {
            public b() {
            }

            @Override // y2.s
            public boolean a(@NonNull View view, s.a aVar) {
                j.this.x(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        public class c extends g {
            public c() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.j
            public void a() {
                j.this.y();
            }
        }

        public j() {
            super(ViewPager2.this, null);
            this.b = new a();
            this.f2928c = new b();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean c(int i10, Bundle bundle) {
            return i10 == 8192 || i10 == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void e(RecyclerView.h<?> hVar) {
            y();
            if (hVar != null) {
                hVar.z(this.f2929d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void f(RecyclerView.h<?> hVar) {
            if (hVar != null) {
                hVar.B(this.f2929d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public String g() {
            if (a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void h(@NonNull androidx.viewpager2.widget.a aVar, @NonNull RecyclerView recyclerView) {
            o0.w0(recyclerView, 2);
            this.f2929d = new c();
            if (o0.x(ViewPager2.this) == 0) {
                o0.w0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void i(AccessibilityNodeInfo accessibilityNodeInfo) {
            p pVarO0 = p.O0(accessibilityNodeInfo);
            u(pVarO0);
            w(pVarO0);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void k(@NonNull View view, @NonNull p pVar) {
            v(view, pVar);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean m(int i10, Bundle bundle) {
            if (!c(i10, bundle)) {
                throw new IllegalStateException();
            }
            x(i10 == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void n() {
            y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void p(@NonNull AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void q() {
            y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void r() {
            y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void s() {
            y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void t() {
            y();
        }

        public final void u(p pVar) {
            int iE;
            int iE2;
            if (ViewPager2.this.getAdapter() != null) {
                iE2 = 1;
                if (ViewPager2.this.getOrientation() == 1) {
                    iE2 = ViewPager2.this.getAdapter().e();
                    iE = 1;
                } else {
                    iE = ViewPager2.this.getAdapter().e();
                }
            } else {
                iE = 0;
                iE2 = 0;
            }
            pVar.n0(p.f.b(iE2, iE, false, 0));
        }

        public final void v(View view, p pVar) {
            pVar.o0(p.g.b(ViewPager2.this.getOrientation() == 1 ? ViewPager2.this.f2909g.l0(view) : 0, 1, ViewPager2.this.getOrientation() == 0 ? ViewPager2.this.f2909g.l0(view) : 0, 1, false, false));
        }

        public final void w(p pVar) {
            int iE;
            RecyclerView.h adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (iE = adapter.e()) == 0 || !ViewPager2.this.e()) {
                return;
            }
            if (ViewPager2.this.f2906d > 0) {
                pVar.a(8192);
            }
            if (ViewPager2.this.f2906d < iE - 1) {
                pVar.a(4096);
            }
            pVar.G0(true);
        }

        public void x(int i10) {
            if (ViewPager2.this.e()) {
                ViewPager2.this.k(i10, true);
            }
        }

        public void y() {
            int iE;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i10 = R.id.accessibilityActionPageLeft;
            o0.g0(viewPager2, R.id.accessibilityActionPageLeft);
            o0.g0(viewPager2, R.id.accessibilityActionPageRight);
            o0.g0(viewPager2, R.id.accessibilityActionPageUp);
            o0.g0(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.getAdapter() == null || (iE = ViewPager2.this.getAdapter().e()) == 0 || !ViewPager2.this.e()) {
                return;
            }
            if (ViewPager2.this.getOrientation() != 0) {
                if (ViewPager2.this.f2906d < iE - 1) {
                    o0.i0(viewPager2, new p.a(R.id.accessibilityActionPageDown, null), null, this.b);
                }
                if (ViewPager2.this.f2906d > 0) {
                    o0.i0(viewPager2, new p.a(R.id.accessibilityActionPageUp, null), null, this.f2928c);
                    return;
                }
                return;
            }
            boolean zD = ViewPager2.this.d();
            int i11 = zD ? 16908360 : 16908361;
            if (zD) {
                i10 = 16908361;
            }
            if (ViewPager2.this.f2906d < iE - 1) {
                o0.i0(viewPager2, new p.a(i11, null), null, this.b);
            }
            if (ViewPager2.this.f2906d > 0) {
                o0.i0(viewPager2, new p.a(i10, null), null, this.f2928c);
            }
        }
    }

    public interface k {
    }

    public class l extends androidx.recyclerview.widget.o {
        public l() {
        }

        @Override // androidx.recyclerview.widget.o, androidx.recyclerview.widget.s
        public View f(RecyclerView.q qVar) {
            if (ViewPager2.this.c()) {
                return null;
            }
            return super.f(qVar);
        }
    }

    public class m extends RecyclerView {
        public m(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.f2922t.d() ? ViewPager2.this.f2922t.o() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f2906d);
            accessibilityEvent.setToIndex(ViewPager2.this.f2906d);
            ViewPager2.this.f2922t.p(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.e() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.e() && super.onTouchEvent(motionEvent);
        }
    }

    public static class o implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2937a;
        public final RecyclerView b;

        public o(int i10, RecyclerView recyclerView) {
            this.f2937a = i10;
            this.b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.C1(this.f2937a);
        }
    }

    public ViewPager2(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2904a = new Rect();
        this.b = new Rect();
        this.f2905c = new androidx.viewpager2.widget.a(3);
        this.f2907e = false;
        this.f2908f = new a();
        this.f2910h = -1;
        this.f2918p = null;
        this.f2919q = false;
        this.f2920r = true;
        this.f2921s = -1;
        b(context, attributeSet);
    }

    public final RecyclerView.s a() {
        return new d();
    }

    public final void b(Context context, AttributeSet attributeSet) {
        this.f2922t = f2903u ? new j() : new f();
        m mVar = new m(context);
        this.f2912j = mVar;
        mVar.setId(o0.k());
        this.f2912j.setDescendantFocusability(131072);
        h hVar = new h(context);
        this.f2909g = hVar;
        this.f2912j.setLayoutManager(hVar);
        this.f2912j.setScrollingTouchSlop(1);
        l(context, attributeSet);
        this.f2912j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f2912j.l(a());
        androidx.viewpager2.widget.c cVar = new androidx.viewpager2.widget.c(this);
        this.f2914l = cVar;
        this.f2916n = new v5.b(this, cVar, this.f2912j);
        l lVar = new l();
        this.f2913k = lVar;
        lVar.b(this.f2912j);
        this.f2912j.n(this.f2914l);
        androidx.viewpager2.widget.a aVar = new androidx.viewpager2.widget.a(3);
        this.f2915m = aVar;
        this.f2914l.o(aVar);
        b bVar = new b();
        c cVar2 = new c();
        this.f2915m.d(bVar);
        this.f2915m.d(cVar2);
        this.f2922t.h(this.f2915m, this.f2912j);
        this.f2915m.d(this.f2905c);
        androidx.viewpager2.widget.b bVar2 = new androidx.viewpager2.widget.b(this.f2909g);
        this.f2917o = bVar2;
        this.f2915m.d(bVar2);
        RecyclerView recyclerView = this.f2912j;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    public boolean c() {
        return this.f2916n.a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        return this.f2912j.canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        return this.f2912j.canScrollVertically(i10);
    }

    public boolean d() {
        return this.f2909g.d0() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof n) {
            int i10 = ((n) parcelable).f2935a;
            sparseArray.put(this.f2912j.getId(), sparseArray.get(i10));
            sparseArray.remove(i10);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        i();
    }

    public boolean e() {
        return this.f2920r;
    }

    public final void f(RecyclerView.h<?> hVar) {
        if (hVar != null) {
            hVar.z(this.f2908f);
        }
    }

    public void g(@NonNull i iVar) {
        this.f2905c.d(iVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.f2922t.a() ? this.f2922t.g() : super.getAccessibilityClassName();
    }

    public RecyclerView.h getAdapter() {
        return this.f2912j.getAdapter();
    }

    public int getCurrentItem() {
        return this.f2906d;
    }

    public int getItemDecorationCount() {
        return this.f2912j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f2921s;
    }

    public int getOrientation() {
        return this.f2909g.q2() == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f2912j;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f2914l.h();
    }

    public void h() {
        this.f2917o.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i() {
        RecyclerView.h adapter;
        if (this.f2910h == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f2911i;
        if (parcelable != null) {
            if (adapter instanceof u5.a) {
                ((u5.a) adapter).b(parcelable);
            }
            this.f2911i = null;
        }
        int iMax = Math.max(0, Math.min(this.f2910h, adapter.e() - 1));
        this.f2906d = iMax;
        this.f2910h = -1;
        this.f2912j.t1(iMax);
        this.f2922t.n();
    }

    public void j(int i10, boolean z10) {
        if (c()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        k(i10, z10);
    }

    public void k(int i10, boolean z10) {
        RecyclerView.h adapter = getAdapter();
        if (adapter == null) {
            if (this.f2910h != -1) {
                this.f2910h = Math.max(i10, 0);
                return;
            }
            return;
        }
        if (adapter.e() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i10, 0), adapter.e() - 1);
        if (iMin == this.f2906d && this.f2914l.j()) {
            return;
        }
        int i11 = this.f2906d;
        if (iMin == i11 && z10) {
            return;
        }
        double dG = i11;
        this.f2906d = iMin;
        this.f2922t.r();
        if (!this.f2914l.j()) {
            dG = this.f2914l.g();
        }
        this.f2914l.m(iMin, z10);
        if (!z10) {
            this.f2912j.t1(iMin);
            return;
        }
        double d10 = iMin;
        if (Math.abs(d10 - dG) <= 3.0d) {
            this.f2912j.C1(iMin);
            return;
        }
        this.f2912j.t1(d10 > dG ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.f2912j;
        recyclerView.post(new o(iMin, recyclerView));
    }

    public final void l(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t5.a.f32152a);
        o0.k0(this, context, t5.a.f32152a, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(t5.a.b, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void m(RecyclerView.h<?> hVar) {
        if (hVar != null) {
            hVar.B(this.f2908f);
        }
    }

    public void n(@NonNull i iVar) {
        this.f2905c.e(iVar);
    }

    public void o() {
        androidx.recyclerview.widget.o oVar = this.f2913k;
        if (oVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewF = oVar.f(this.f2909g);
        if (viewF == null) {
            return;
        }
        int iL0 = this.f2909g.l0(viewF);
        if (iL0 != this.f2906d && getScrollState() == 0) {
            this.f2915m.c(iL0);
        }
        this.f2907e = false;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f2922t.i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.f2912j.getMeasuredWidth();
        int measuredHeight = this.f2912j.getMeasuredHeight();
        this.f2904a.left = getPaddingLeft();
        this.f2904a.right = (i12 - i10) - getPaddingRight();
        this.f2904a.top = getPaddingTop();
        this.f2904a.bottom = (i13 - i11) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f2904a, this.b);
        RecyclerView recyclerView = this.f2912j;
        Rect rect = this.b;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f2907e) {
            o();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        measureChild(this.f2912j, i10, i11);
        int measuredWidth = this.f2912j.getMeasuredWidth();
        int measuredHeight = this.f2912j.getMeasuredHeight();
        int measuredState = this.f2912j.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        n nVar = (n) parcelable;
        super.onRestoreInstanceState(nVar.getSuperState());
        this.f2910h = nVar.b;
        this.f2911i = nVar.f2936c;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        n nVar = new n(super.onSaveInstanceState());
        nVar.f2935a = this.f2912j.getId();
        int i10 = this.f2910h;
        if (i10 == -1) {
            i10 = this.f2906d;
        }
        nVar.b = i10;
        Parcelable parcelable = this.f2911i;
        if (parcelable != null) {
            nVar.f2936c = parcelable;
            return nVar;
        }
        Object adapter = this.f2912j.getAdapter();
        if (adapter instanceof u5.a) {
            nVar.f2936c = ((u5.a) adapter).a();
        }
        return nVar;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        return this.f2922t.c(i10, bundle) ? this.f2922t.m(i10, bundle) : super.performAccessibilityAction(i10, bundle);
    }

    public void setAdapter(RecyclerView.h hVar) {
        RecyclerView.h adapter = this.f2912j.getAdapter();
        this.f2922t.f(adapter);
        m(adapter);
        this.f2912j.setAdapter(hVar);
        this.f2906d = 0;
        i();
        this.f2922t.e(hVar);
        f(hVar);
    }

    public void setCurrentItem(int i10) {
        j(i10, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        super.setLayoutDirection(i10);
        this.f2922t.q();
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1 && i10 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f2921s = i10;
        this.f2912j.requestLayout();
    }

    public void setOrientation(int i10) {
        this.f2909g.E2(i10);
        this.f2922t.s();
    }

    public void setPageTransformer(k kVar) {
        if (kVar != null) {
            if (!this.f2919q) {
                this.f2918p = this.f2912j.getItemAnimator();
                this.f2919q = true;
            }
            this.f2912j.setItemAnimator(null);
        } else if (this.f2919q) {
            this.f2912j.setItemAnimator(this.f2918p);
            this.f2918p = null;
            this.f2919q = false;
        }
        this.f2917o.d();
        if (kVar == null) {
            return;
        }
        this.f2917o.e(kVar);
        h();
    }

    public void setUserInputEnabled(boolean z10) {
        this.f2920r = z10;
        this.f2922t.t();
    }

    public static class n extends View.BaseSavedState {
        public static final Parcelable.Creator<n> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2935a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Parcelable f2936c;

        public class a implements Parcelable.ClassLoaderCreator<n> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public n createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public n createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new n(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public n[] newArray(int i10) {
                return new n[i10];
            }
        }

        @SuppressLint({"ClassVerificationFailure"})
        public n(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            a(parcel, classLoader);
        }

        public final void a(Parcel parcel, ClassLoader classLoader) {
            this.f2935a = parcel.readInt();
            this.b = parcel.readInt();
            this.f2936c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f2935a);
            parcel.writeInt(this.b);
            parcel.writeParcelable(this.f2936c, i10);
        }

        public n(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
