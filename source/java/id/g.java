package id;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.view.MotionEventCompat;
import java.util.BitSet;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class g extends Drawable implements n {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f19411x = "g";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Paint f19412y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f19413a;
    public final m.g[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m.g[] f19414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BitSet f19415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f19417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f19418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f19419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f19420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f19421j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Region f19422k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Region f19423l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f19424m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f19425n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f19426o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final hd.a f19427p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final l.b f19428q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final l f19429r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public PorterDuffColorFilter f19430s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuffColorFilter f19431t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f19432u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final RectF f19433v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f19434w;

    public class a implements l.b {
        public a() {
        }

        @Override // id.l.b
        public void a(@NonNull m mVar, Matrix matrix, int i10) {
            g.this.f19415d.set(i10 + 4, mVar.e());
            g.this.f19414c[i10] = mVar.f(matrix);
        }

        @Override // id.l.b
        public void b(@NonNull m mVar, Matrix matrix, int i10) {
            g.this.f19415d.set(i10, mVar.e());
            g.this.b[i10] = mVar.f(matrix);
        }
    }

    public class b implements k.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f19436a;

        public b(float f10) {
            this.f19436a = f10;
        }

        @Override // id.k.c
        @NonNull
        public id.c a(@NonNull id.c cVar) {
            return cVar instanceof i ? cVar : new id.b(this.f19436a, cVar);
        }
    }

    static {
        Paint paint = new Paint(1);
        f19412y = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    public static int V(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    @NonNull
    public static g m(@NonNull Context context, float f10, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(vc.a.c(context, jc.b.f20333o, g.class.getSimpleName()));
        }
        g gVar = new g();
        gVar.Q(context);
        gVar.a0(colorStateList);
        gVar.Z(f10);
        return gVar;
    }

    public int A() {
        return this.f19432u;
    }

    public int B() {
        c cVar = this.f19413a;
        return (int) (((double) cVar.f19454s) * Math.sin(Math.toRadians(cVar.f19455t)));
    }

    public int C() {
        c cVar = this.f19413a;
        return (int) (((double) cVar.f19454s) * Math.cos(Math.toRadians(cVar.f19455t)));
    }

    public int D() {
        return this.f19413a.f19453r;
    }

    @NonNull
    public k E() {
        return this.f19413a.f19437a;
    }

    public ColorStateList F() {
        return this.f19413a.f19440e;
    }

    public final float G() {
        if (P()) {
            return this.f19426o.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public float H() {
        return this.f19413a.f19447l;
    }

    public ColorStateList I() {
        return this.f19413a.f19442g;
    }

    public float J() {
        return this.f19413a.f19437a.r().a(u());
    }

    public float K() {
        return this.f19413a.f19437a.t().a(u());
    }

    public float L() {
        return this.f19413a.f19451p;
    }

    public float M() {
        return w() + L();
    }

    public final boolean N() {
        c cVar = this.f19413a;
        int i10 = cVar.f19452q;
        if (i10 == 1 || cVar.f19453r <= 0) {
            return false;
        }
        return i10 == 2 || X();
    }

    public final boolean O() {
        Paint.Style style = this.f19413a.f19457v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    public final boolean P() {
        Paint.Style style = this.f19413a.f19457v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f19426o.getStrokeWidth() > 0.0f;
    }

    public void Q(Context context) {
        this.f19413a.b = new yc.a(context);
        m0();
    }

    public final void R() {
        super.invalidateSelf();
    }

    public boolean S() {
        yc.a aVar = this.f19413a.b;
        return aVar != null && aVar.d();
    }

    public boolean T() {
        return this.f19413a.f19437a.u(u());
    }

    public final void U(@NonNull Canvas canvas) {
        if (N()) {
            canvas.save();
            W(canvas);
            if (!this.f19434w) {
                n(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f19433v.width() - getBounds().width());
            int iHeight = (int) (this.f19433v.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f19433v.width()) + (this.f19413a.f19453r * 2) + iWidth, ((int) this.f19433v.height()) + (this.f19413a.f19453r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f10 = (getBounds().left - this.f19413a.f19453r) - iWidth;
            float f11 = (getBounds().top - this.f19413a.f19453r) - iHeight;
            canvas2.translate(-f10, -f11);
            n(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f10, f11, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    public final void W(@NonNull Canvas canvas) {
        canvas.translate(B(), C());
    }

    public boolean X() {
        return (T() || this.f19418g.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void Y(@NonNull id.c cVar) {
        setShapeAppearanceModel(this.f19413a.f19437a.x(cVar));
    }

    public void Z(float f10) {
        c cVar = this.f19413a;
        if (cVar.f19450o != f10) {
            cVar.f19450o = f10;
            m0();
        }
    }

    public void a0(ColorStateList colorStateList) {
        c cVar = this.f19413a;
        if (cVar.f19439d != colorStateList) {
            cVar.f19439d = colorStateList;
            onStateChange(getState());
        }
    }

    public void b0(float f10) {
        c cVar = this.f19413a;
        if (cVar.f19446k != f10) {
            cVar.f19446k = f10;
            this.f19416e = true;
            invalidateSelf();
        }
    }

    public void c0(int i10, int i11, int i12, int i13) {
        c cVar = this.f19413a;
        if (cVar.f19444i == null) {
            cVar.f19444i = new Rect();
        }
        this.f19413a.f19444i.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    public void d0(float f10) {
        c cVar = this.f19413a;
        if (cVar.f19449n != f10) {
            cVar.f19449n = f10;
            m0();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.f19425n.setColorFilter(this.f19430s);
        int alpha = this.f19425n.getAlpha();
        this.f19425n.setAlpha(V(alpha, this.f19413a.f19448m));
        this.f19426o.setColorFilter(this.f19431t);
        this.f19426o.setStrokeWidth(this.f19413a.f19447l);
        int alpha2 = this.f19426o.getAlpha();
        this.f19426o.setAlpha(V(alpha2, this.f19413a.f19448m));
        if (this.f19416e) {
            i();
            g(u(), this.f19418g);
            this.f19416e = false;
        }
        U(canvas);
        if (O()) {
            o(canvas);
        }
        if (P()) {
            r(canvas);
        }
        this.f19425n.setAlpha(alpha);
        this.f19426o.setAlpha(alpha2);
    }

    public void e0(boolean z10) {
        this.f19434w = z10;
    }

    public final PorterDuffColorFilter f(@NonNull Paint paint, boolean z10) {
        if (!z10) {
            return null;
        }
        int color = paint.getColor();
        int iL = l(color);
        this.f19432u = iL;
        if (iL != color) {
            return new PorterDuffColorFilter(iL, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    public void f0(int i10) {
        this.f19427p.d(i10);
        this.f19413a.f19456u = false;
        R();
    }

    public final void g(@NonNull RectF rectF, @NonNull Path path) {
        h(rectF, path);
        if (this.f19413a.f19445j != 1.0f) {
            this.f19417f.reset();
            Matrix matrix = this.f19417f;
            float f10 = this.f19413a.f19445j;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f19417f);
        }
        path.computeBounds(this.f19433v, true);
    }

    public void g0(float f10, int i10) {
        j0(f10);
        i0(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f19413a.f19448m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f19413a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(MotionEventCompat.AXIS_WHEEL)
    public void getOutline(@NonNull Outline outline) {
        if (this.f19413a.f19452q == 2) {
            return;
        }
        if (T()) {
            outline.setRoundRect(getBounds(), J() * this.f19413a.f19446k);
        } else {
            g(u(), this.f19418g);
            xc.c.k(outline, this.f19418g);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        Rect rect2 = this.f19413a.f19444i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f19422k.set(getBounds());
        g(u(), this.f19418g);
        this.f19423l.setPath(this.f19418g, this.f19422k);
        this.f19422k.op(this.f19423l, Region.Op.DIFFERENCE);
        return this.f19422k;
    }

    public final void h(@NonNull RectF rectF, @NonNull Path path) {
        l lVar = this.f19429r;
        c cVar = this.f19413a;
        lVar.e(cVar.f19437a, cVar.f19446k, rectF, this.f19428q, path);
    }

    public void h0(float f10, ColorStateList colorStateList) {
        j0(f10);
        i0(colorStateList);
    }

    public final void i() {
        k kVarY = E().y(new b(-G()));
        this.f19424m = kVarY;
        this.f19429r.d(kVarY, this.f19413a.f19446k, v(), this.f19419h);
    }

    public void i0(ColorStateList colorStateList) {
        c cVar = this.f19413a;
        if (cVar.f19440e != colorStateList) {
            cVar.f19440e = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f19416e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f19413a.f19442g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f19413a.f19441f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f19413a.f19440e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f19413a.f19439d;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    @NonNull
    public final PorterDuffColorFilter j(@NonNull ColorStateList colorStateList, @NonNull PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = l(colorForState);
        }
        this.f19432u = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    public void j0(float f10) {
        this.f19413a.f19447l = f10;
        invalidateSelf();
    }

    @NonNull
    public final PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, @NonNull Paint paint, boolean z10) {
        return (colorStateList == null || mode == null) ? f(paint, z10) : j(colorStateList, mode, z10);
    }

    public final boolean k0(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f19413a.f19439d == null || color2 == (colorForState2 = this.f19413a.f19439d.getColorForState(iArr, (color2 = this.f19425n.getColor())))) {
            z10 = false;
        } else {
            this.f19425n.setColor(colorForState2);
            z10 = true;
        }
        if (this.f19413a.f19440e == null || color == (colorForState = this.f19413a.f19440e.getColorForState(iArr, (color = this.f19426o.getColor())))) {
            return z10;
        }
        this.f19426o.setColor(colorForState);
        return true;
    }

    public int l(int i10) {
        float fM = M() + z();
        yc.a aVar = this.f19413a.b;
        return aVar != null ? aVar.c(i10, fM) : i10;
    }

    public final boolean l0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f19430s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f19431t;
        c cVar = this.f19413a;
        this.f19430s = k(cVar.f19442g, cVar.f19443h, this.f19425n, true);
        c cVar2 = this.f19413a;
        this.f19431t = k(cVar2.f19441f, cVar2.f19443h, this.f19426o, false);
        c cVar3 = this.f19413a;
        if (cVar3.f19456u) {
            this.f19427p.d(cVar3.f19442g.getColorForState(getState(), 0));
        }
        return (x2.b.a(porterDuffColorFilter, this.f19430s) && x2.b.a(porterDuffColorFilter2, this.f19431t)) ? false : true;
    }

    public final void m0() {
        float fM = M();
        this.f19413a.f19453r = (int) Math.ceil(0.75f * fM);
        this.f19413a.f19454s = (int) Math.ceil(fM * 0.25f);
        l0();
        R();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        this.f19413a = new c(this.f19413a);
        return this;
    }

    public final void n(@NonNull Canvas canvas) {
        if (this.f19415d.cardinality() > 0) {
            Log.w(f19411x, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f19413a.f19454s != 0) {
            canvas.drawPath(this.f19418g, this.f19427p.c());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.b[i10].b(this.f19427p, this.f19413a.f19453r, canvas);
            this.f19414c[i10].b(this.f19427p, this.f19413a.f19453r, canvas);
        }
        if (this.f19434w) {
            int iB = B();
            int iC = C();
            canvas.translate(-iB, -iC);
            canvas.drawPath(this.f19418g, f19412y);
            canvas.translate(iB, iC);
        }
    }

    public final void o(@NonNull Canvas canvas) {
        q(canvas, this.f19425n, this.f19418g, this.f19413a.f19437a, u());
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f19416e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, bd.m.b
    public boolean onStateChange(int[] iArr) {
        boolean z10 = k0(iArr) || l0();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    public void p(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull RectF rectF) {
        q(canvas, paint, path, this.f19413a.f19437a, rectF);
    }

    public final void q(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull k kVar, @NonNull RectF rectF) {
        if (!kVar.u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.t().a(rectF) * this.f19413a.f19446k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void r(@NonNull Canvas canvas) {
        q(canvas, this.f19426o, this.f19419h, this.f19424m, v());
    }

    public float s() {
        return this.f19413a.f19437a.j().a(u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c cVar = this.f19413a;
        if (cVar.f19448m != i10) {
            cVar.f19448m = i10;
            R();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f19413a.f19438c = colorFilter;
        R();
    }

    @Override // id.n
    public void setShapeAppearanceModel(@NonNull k kVar) {
        this.f19413a.f19437a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f19413a.f19442g = colorStateList;
        l0();
        R();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f19413a;
        if (cVar.f19443h != mode) {
            cVar.f19443h = mode;
            l0();
            R();
        }
    }

    public float t() {
        return this.f19413a.f19437a.l().a(u());
    }

    @NonNull
    public RectF u() {
        this.f19420i.set(getBounds());
        return this.f19420i;
    }

    @NonNull
    public final RectF v() {
        this.f19421j.set(u());
        float fG = G();
        this.f19421j.inset(fG, fG);
        return this.f19421j;
    }

    public float w() {
        return this.f19413a.f19450o;
    }

    public ColorStateList x() {
        return this.f19413a.f19439d;
    }

    public float y() {
        return this.f19413a.f19446k;
    }

    public float z() {
        return this.f19413a.f19449n;
    }

    public g(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        this(k.e(context, attributeSet, i10, i11).m());
    }

    public g(@NonNull k kVar) {
        this(new c(kVar, null));
    }

    public g(@NonNull c cVar) {
        l lVar;
        this.b = new m.g[4];
        this.f19414c = new m.g[4];
        this.f19415d = new BitSet(8);
        this.f19417f = new Matrix();
        this.f19418g = new Path();
        this.f19419h = new Path();
        this.f19420i = new RectF();
        this.f19421j = new RectF();
        this.f19422k = new Region();
        this.f19423l = new Region();
        Paint paint = new Paint(1);
        this.f19425n = paint;
        Paint paint2 = new Paint(1);
        this.f19426o = paint2;
        this.f19427p = new hd.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            lVar = l.k();
        } else {
            lVar = new l();
        }
        this.f19429r = lVar;
        this.f19433v = new RectF();
        this.f19434w = true;
        this.f19413a = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        l0();
        k0(getState());
        this.f19428q = new a();
    }

    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public k f19437a;
        public yc.a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorFilter f19438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f19439d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f19440e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ColorStateList f19441f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ColorStateList f19442g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f19443h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Rect f19444i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f19445j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f19446k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f19447l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f19448m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f19449n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f19450o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f19451p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f19452q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f19453r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f19454s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f19455t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f19456u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Paint.Style f19457v;

        public c(@NonNull k kVar, yc.a aVar) {
            this.f19439d = null;
            this.f19440e = null;
            this.f19441f = null;
            this.f19442g = null;
            this.f19443h = PorterDuff.Mode.SRC_IN;
            this.f19444i = null;
            this.f19445j = 1.0f;
            this.f19446k = 1.0f;
            this.f19448m = 255;
            this.f19449n = 0.0f;
            this.f19450o = 0.0f;
            this.f19451p = 0.0f;
            this.f19452q = 0;
            this.f19453r = 0;
            this.f19454s = 0;
            this.f19455t = 0;
            this.f19456u = false;
            this.f19457v = Paint.Style.FILL_AND_STROKE;
            this.f19437a = kVar;
            this.b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f19416e = true;
            return gVar;
        }

        public c(@NonNull c cVar) {
            this.f19439d = null;
            this.f19440e = null;
            this.f19441f = null;
            this.f19442g = null;
            this.f19443h = PorterDuff.Mode.SRC_IN;
            this.f19444i = null;
            this.f19445j = 1.0f;
            this.f19446k = 1.0f;
            this.f19448m = 255;
            this.f19449n = 0.0f;
            this.f19450o = 0.0f;
            this.f19451p = 0.0f;
            this.f19452q = 0;
            this.f19453r = 0;
            this.f19454s = 0;
            this.f19455t = 0;
            this.f19456u = false;
            this.f19457v = Paint.Style.FILL_AND_STROKE;
            this.f19437a = cVar.f19437a;
            this.b = cVar.b;
            this.f19447l = cVar.f19447l;
            this.f19438c = cVar.f19438c;
            this.f19439d = cVar.f19439d;
            this.f19440e = cVar.f19440e;
            this.f19443h = cVar.f19443h;
            this.f19442g = cVar.f19442g;
            this.f19448m = cVar.f19448m;
            this.f19445j = cVar.f19445j;
            this.f19454s = cVar.f19454s;
            this.f19452q = cVar.f19452q;
            this.f19456u = cVar.f19456u;
            this.f19446k = cVar.f19446k;
            this.f19449n = cVar.f19449n;
            this.f19450o = cVar.f19450o;
            this.f19451p = cVar.f19451p;
            this.f19453r = cVar.f19453r;
            this.f19455t = cVar.f19455t;
            this.f19441f = cVar.f19441f;
            this.f19457v = cVar.f19457v;
            if (cVar.f19444i != null) {
                this.f19444i = new Rect(cVar.f19444i);
            }
        }
    }
}
