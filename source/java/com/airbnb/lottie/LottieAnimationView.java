package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.airbnb.lottie.LottieAnimationView;
import g7.h0;
import g7.i;
import g7.i0;
import g7.l0;
import g7.n0;
import g7.o0;
import g7.p0;
import g7.s0;
import g7.u0;
import g7.v0;
import g7.w0;
import g7.x0;
import g7.y0;
import g7.z0;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import q.q;
import t7.m;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class LottieAnimationView extends q {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f5539q = "LottieAnimationView";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final l0<Throwable> f5540r = new l0() { // from class: g7.g
        @Override // g7.l0
        public final void onResult(Object obj) {
            LottieAnimationView.d((Throwable) obj);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l0<i> f5541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0<Throwable> f5542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l0<Throwable> f5543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5544g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h0 f5545h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f5546i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5547j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5548k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5549l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5550m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Set<c> f5551n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Set<n0> f5552o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public s0<i> f5553p;

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> extends u7.c<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ u7.e f5554d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ LottieAnimationView f5555e;

        public a(LottieAnimationView lottieAnimationView, u7.e eVar) {
            this.f5554d = eVar;
            this.f5555e = lottieAnimationView;
        }

        @Override // u7.c
        public T a(u7.b<T> bVar) {
            return (T) this.f5554d.a(bVar);
        }
    }

    public static class b extends View.BaseSavedState {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f5556a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f5557c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f5558d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f5559e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f5560f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5561g;

        public class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public /* synthetic */ b(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f5556a);
            parcel.writeFloat(this.f5557c);
            parcel.writeInt(this.f5558d ? 1 : 0);
            parcel.writeString(this.f5559e);
            parcel.writeInt(this.f5560f);
            parcel.writeInt(this.f5561g);
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }

        public b(Parcel parcel) {
            super(parcel);
            this.f5556a = parcel.readString();
            this.f5557c = parcel.readFloat();
            this.f5558d = parcel.readInt() == 1;
            this.f5559e = parcel.readString();
            this.f5560f = parcel.readInt();
            this.f5561g = parcel.readInt();
        }
    }

    public enum c {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public static class d implements l0<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<LottieAnimationView> f5568a;

        public d(LottieAnimationView lottieAnimationView) {
            this.f5568a = new WeakReference<>(lottieAnimationView);
        }

        @Override // g7.l0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th2) {
            LottieAnimationView lottieAnimationView = this.f5568a.get();
            if (lottieAnimationView == null) {
                return;
            }
            if (lottieAnimationView.f5544g != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.f5544g);
            }
            (lottieAnimationView.f5543f == null ? LottieAnimationView.f5540r : lottieAnimationView.f5543f).onResult(th2);
        }
    }

    public static class e implements l0<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<LottieAnimationView> f5569a;

        public e(LottieAnimationView lottieAnimationView) {
            this.f5569a = new WeakReference<>(lottieAnimationView);
        }

        @Override // g7.l0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(i iVar) {
            LottieAnimationView lottieAnimationView = this.f5569a.get();
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setComposition(iVar);
        }
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5541d = new e(this);
        this.f5542e = new d(this);
        this.f5544g = 0;
        this.f5545h = new h0();
        this.f5548k = false;
        this.f5549l = false;
        this.f5550m = true;
        this.f5551n = new HashSet();
        this.f5552o = new HashSet();
        s(attributeSet, v0.f17580a);
    }

    public static /* synthetic */ p0 c(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.f5550m ? g7.q.l(lottieAnimationView.getContext(), str) : g7.q.m(lottieAnimationView.getContext(), str, null);
    }

    public static /* synthetic */ void d(Throwable th2) {
        if (!m.k(th2)) {
            throw new IllegalStateException("Unable to parse composition", th2);
        }
        t7.e.d("Unable to load composition.", th2);
    }

    public static /* synthetic */ p0 e(LottieAnimationView lottieAnimationView, int i10) {
        return lottieAnimationView.f5550m ? g7.q.x(lottieAnimationView.getContext(), i10) : g7.q.y(lottieAnimationView.getContext(), i10, null);
    }

    private void setCompositionTask(s0<i> s0Var) {
        p0<i> p0VarE = s0Var.e();
        h0 h0Var = this.f5545h;
        if (p0VarE != null && h0Var == getDrawable() && h0Var.J() == p0VarE.b()) {
            return;
        }
        this.f5551n.add(c.SET_ANIMATION);
        o();
        n();
        this.f5553p = s0Var.d(this.f5541d).c(this.f5542e);
    }

    public final void A() {
        boolean zT = t();
        setImageDrawable(null);
        setImageDrawable(this.f5545h);
        if (zT) {
            this.f5545h.o0();
        }
    }

    public final void B(float f10, boolean z10) {
        if (z10) {
            this.f5551n.add(c.SET_PROGRESS);
        }
        this.f5545h.O0(f10);
    }

    public g7.a getAsyncUpdates() {
        return this.f5545h.E();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.f5545h.F();
    }

    public boolean getClipTextToBoundingBox() {
        return this.f5545h.H();
    }

    public boolean getClipToCompositionBounds() {
        return this.f5545h.I();
    }

    public i getComposition() {
        Drawable drawable = getDrawable();
        h0 h0Var = this.f5545h;
        if (drawable == h0Var) {
            return h0Var.J();
        }
        return null;
    }

    public long getDuration() {
        i composition = getComposition();
        if (composition != null) {
            return (long) composition.d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f5545h.M();
    }

    public String getImageAssetsFolder() {
        return this.f5545h.O();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f5545h.Q();
    }

    public float getMaxFrame() {
        return this.f5545h.S();
    }

    public float getMinFrame() {
        return this.f5545h.T();
    }

    public u0 getPerformanceTracker() {
        return this.f5545h.U();
    }

    public float getProgress() {
        return this.f5545h.V();
    }

    public x0 getRenderMode() {
        return this.f5545h.W();
    }

    public int getRepeatCount() {
        return this.f5545h.X();
    }

    public int getRepeatMode() {
        return this.f5545h.Y();
    }

    public float getSpeed() {
        return this.f5545h.Z();
    }

    public void i(Animator.AnimatorListener animatorListener) {
        this.f5545h.q(animatorListener);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof h0) && ((h0) drawable).W() == x0.SOFTWARE) {
            this.f5545h.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        h0 h0Var = this.f5545h;
        if (drawable2 == h0Var) {
            super.invalidateDrawable(h0Var);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public boolean j(@NonNull n0 n0Var) {
        i composition = getComposition();
        if (composition != null) {
            n0Var.a(composition);
        }
        return this.f5552o.add(n0Var);
    }

    public <T> void k(m7.e eVar, T t8, u7.c<T> cVar) {
        this.f5545h.r(eVar, t8, cVar);
    }

    public <T> void l(m7.e eVar, T t8, u7.e<T> eVar2) {
        this.f5545h.r(eVar, t8, new a(this, eVar2));
    }

    public void m() {
        this.f5549l = false;
        this.f5551n.add(c.PLAY_OPTION);
        this.f5545h.u();
    }

    public final void n() {
        s0<i> s0Var = this.f5553p;
        if (s0Var != null) {
            s0Var.k(this.f5541d);
            this.f5553p.j(this.f5542e);
        }
    }

    public final void o() {
        this.f5545h.v();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f5549l) {
            return;
        }
        this.f5545h.j0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        this.f5546i = bVar.f5556a;
        Set<c> set = this.f5551n;
        c cVar = c.SET_ANIMATION;
        if (!set.contains(cVar) && !TextUtils.isEmpty(this.f5546i)) {
            setAnimation(this.f5546i);
        }
        this.f5547j = bVar.b;
        if (!this.f5551n.contains(cVar) && (i10 = this.f5547j) != 0) {
            setAnimation(i10);
        }
        if (!this.f5551n.contains(c.SET_PROGRESS)) {
            B(bVar.f5557c, false);
        }
        if (!this.f5551n.contains(c.PLAY_OPTION) && bVar.f5558d) {
            v();
        }
        if (!this.f5551n.contains(c.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(bVar.f5559e);
        }
        if (!this.f5551n.contains(c.SET_REPEAT_MODE)) {
            setRepeatMode(bVar.f5560f);
        }
        if (this.f5551n.contains(c.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(bVar.f5561g);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f5556a = this.f5546i;
        bVar.b = this.f5547j;
        bVar.f5557c = this.f5545h.V();
        bVar.f5558d = this.f5545h.e0();
        bVar.f5559e = this.f5545h.O();
        bVar.f5560f = this.f5545h.Y();
        bVar.f5561g = this.f5545h.X();
        return bVar;
    }

    public void p(boolean z10) {
        this.f5545h.A(i0.MergePathsApi19, z10);
    }

    public final s0<i> q(final String str) {
        if (isInEditMode()) {
            return new s0<>(new Callable() { // from class: g7.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.c(this.f17466a, str);
                }
            }, true);
        }
        return this.f5550m ? g7.q.j(getContext(), str) : g7.q.k(getContext(), str, null);
    }

    public final s0<i> r(final int i10) {
        if (isInEditMode()) {
            return new s0<>(new Callable() { // from class: g7.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.e(this.f17469a, i10);
                }
            }, true);
        }
        return this.f5550m ? g7.q.v(getContext(), i10) : g7.q.w(getContext(), i10, null);
    }

    public final void s(AttributeSet attributeSet, int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, w0.f17583a, i10, 0);
        this.f5550m = typedArrayObtainStyledAttributes.getBoolean(w0.f17587f, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(w0.f17599r);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(w0.f17594m);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(w0.f17604w);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(w0.f17599r, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(w0.f17594m);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(w0.f17604w)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(w0.f17593l, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(w0.f17586e, false)) {
            this.f5549l = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(w0.f17597p, false)) {
            this.f5545h.Q0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(w0.f17602u)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(w0.f17602u, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(w0.f17601t)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(w0.f17601t, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(w0.f17603v)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(w0.f17603v, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(w0.f17589h)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(w0.f17589h, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(w0.f17588g)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(w0.f17588g, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(w0.f17591j)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(w0.f17591j));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(w0.f17596o));
        B(typedArrayObtainStyledAttributes.getFloat(w0.f17598q, 0.0f), typedArrayObtainStyledAttributes.hasValue(w0.f17598q));
        p(typedArrayObtainStyledAttributes.getBoolean(w0.f17592k, false));
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(w0.b, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(w0.f17584c, true));
        if (typedArrayObtainStyledAttributes.hasValue(w0.f17590i)) {
            k(new m7.e("**"), o0.K, new u7.c(new y0(k.a.a(getContext(), typedArrayObtainStyledAttributes.getResourceId(w0.f17590i, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(w0.f17600s)) {
            int i11 = w0.f17600s;
            x0 x0Var = x0.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i11, x0Var.ordinal());
            if (iOrdinal >= x0.values().length) {
                iOrdinal = x0Var.ordinal();
            }
            setRenderMode(x0.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(w0.f17585d)) {
            int i12 = w0.f17585d;
            g7.a aVar = g7.a.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i12, aVar.ordinal());
            if (iOrdinal2 >= x0.values().length) {
                iOrdinal2 = aVar.ordinal();
            }
            setAsyncUpdates(g7.a.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(w0.f17595n, false));
        if (typedArrayObtainStyledAttributes.hasValue(w0.f17605x)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(w0.f17605x, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setAnimation(int i10) {
        this.f5547j = i10;
        this.f5546i = null;
        setCompositionTask(r(i10));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        z(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f5550m ? g7.q.z(getContext(), str) : g7.q.A(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f5545h.q0(z10);
    }

    public void setApplyingShadowToLayersEnabled(boolean z10) {
        this.f5545h.r0(z10);
    }

    public void setAsyncUpdates(g7.a aVar) {
        this.f5545h.s0(aVar);
    }

    public void setCacheComposition(boolean z10) {
        this.f5550m = z10;
    }

    public void setClipTextToBoundingBox(boolean z10) {
        this.f5545h.t0(z10);
    }

    public void setClipToCompositionBounds(boolean z10) {
        this.f5545h.u0(z10);
    }

    public void setComposition(@NonNull i iVar) {
        if (g7.e.f17455a) {
            Log.v(f5539q, "Set Composition \n" + iVar);
        }
        this.f5545h.setCallback(this);
        this.f5548k = true;
        boolean zV0 = this.f5545h.v0(iVar);
        if (this.f5549l) {
            this.f5545h.j0();
        }
        this.f5548k = false;
        if (getDrawable() != this.f5545h || zV0) {
            if (!zV0) {
                A();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<n0> it = this.f5552o.iterator();
            while (it.hasNext()) {
                it.next().a(iVar);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.f5545h.w0(str);
    }

    public void setFailureListener(l0<Throwable> l0Var) {
        this.f5543f = l0Var;
    }

    public void setFallbackResource(int i10) {
        this.f5544g = i10;
    }

    public void setFontAssetDelegate(g7.b bVar) {
        this.f5545h.x0(bVar);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.f5545h.y0(map);
    }

    public void setFrame(int i10) {
        this.f5545h.z0(i10);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.f5545h.A0(z10);
    }

    public void setImageAssetDelegate(g7.c cVar) {
        this.f5545h.B0(cVar);
    }

    public void setImageAssetsFolder(String str) {
        this.f5545h.C0(str);
    }

    @Override // q.q, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f5547j = 0;
        this.f5546i = null;
        n();
        super.setImageBitmap(bitmap);
    }

    @Override // q.q, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f5547j = 0;
        this.f5546i = null;
        n();
        super.setImageDrawable(drawable);
    }

    @Override // q.q, android.widget.ImageView
    public void setImageResource(int i10) {
        this.f5547j = 0;
        this.f5546i = null;
        n();
        super.setImageResource(i10);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.f5545h.D0(z10);
    }

    public void setMaxFrame(int i10) {
        this.f5545h.E0(i10);
    }

    public void setMaxProgress(float f10) {
        this.f5545h.G0(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.f5545h.I0(str);
    }

    public void setMinFrame(int i10) {
        this.f5545h.J0(i10);
    }

    public void setMinProgress(float f10) {
        this.f5545h.L0(f10);
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        this.f5545h.M0(z10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.f5545h.N0(z10);
    }

    public void setProgress(float f10) {
        B(f10, true);
    }

    public void setRenderMode(x0 x0Var) {
        this.f5545h.P0(x0Var);
    }

    public void setRepeatCount(int i10) {
        this.f5551n.add(c.SET_REPEAT_COUNT);
        this.f5545h.Q0(i10);
    }

    public void setRepeatMode(int i10) {
        this.f5551n.add(c.SET_REPEAT_MODE);
        this.f5545h.R0(i10);
    }

    public void setSafeMode(boolean z10) {
        this.f5545h.S0(z10);
    }

    public void setSpeed(float f10) {
        this.f5545h.T0(f10);
    }

    public void setTextDelegate(z0 z0Var) {
        this.f5545h.U0(z0Var);
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.f5545h.V0(z10);
    }

    public boolean t() {
        return this.f5545h.d0();
    }

    public void u() {
        this.f5549l = false;
        this.f5545h.i0();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        h0 h0Var;
        if (!this.f5548k && drawable == (h0Var = this.f5545h) && h0Var.d0()) {
            u();
        } else if (!this.f5548k && (drawable instanceof h0)) {
            h0 h0Var2 = (h0) drawable;
            if (h0Var2.d0()) {
                h0Var2.i0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void v() {
        this.f5551n.add(c.PLAY_OPTION);
        this.f5545h.j0();
    }

    public void w() {
        this.f5545h.k0();
    }

    public void x() {
        this.f5545h.l0();
    }

    public void y(InputStream inputStream, String str) {
        setCompositionTask(g7.q.o(inputStream, str));
    }

    public void z(String str, String str2) {
        y(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.f5545h.F0(str);
    }

    public void setMinFrame(String str) {
        this.f5545h.K0(str);
    }

    public void setAnimation(String str) {
        this.f5546i = str;
        this.f5547j = 0;
        setCompositionTask(q(str));
    }
}
