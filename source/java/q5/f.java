package q5;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import n2.k;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class f extends q5.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f29837k = PorterDuff.Mode.SRC_IN;
    public h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f29838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorFilter f29839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable.ConstantState f29842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f29843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Matrix f29844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f29845j;

    public static class b extends AbstractC0585f {
        public b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f29870a = androidx.core.graphics.e.d(string2);
            }
            this.f29871c = k.g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // q5.f.AbstractC0585f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (k.h(xmlPullParser, "pathData")) {
                TypedArray typedArrayI = k.i(resources, theme, attributeSet, q5.a.f29812d);
                f(typedArrayI, xmlPullParser);
                typedArrayI.recycle();
            }
        }

        public b(b bVar) {
            super(bVar);
        }
    }

    public static abstract class e {
        public e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    public static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29889a;
        public g b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorStateList f29890c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PorterDuff.Mode f29891d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f29892e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Bitmap f29893f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ColorStateList f29894g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f29895h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f29896i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f29897j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f29898k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Paint f29899l;

        public h(h hVar) {
            this.f29890c = null;
            this.f29891d = f.f29837k;
            if (hVar != null) {
                this.f29889a = hVar.f29889a;
                g gVar = new g(hVar.b);
                this.b = gVar;
                if (hVar.b.f29877e != null) {
                    gVar.f29877e = new Paint(hVar.b.f29877e);
                }
                if (hVar.b.f29876d != null) {
                    this.b.f29876d = new Paint(hVar.b.f29876d);
                }
                this.f29890c = hVar.f29890c;
                this.f29891d = hVar.f29891d;
                this.f29892e = hVar.f29892e;
            }
        }

        public boolean a(int i10, int i11) {
            return i10 == this.f29893f.getWidth() && i11 == this.f29893f.getHeight();
        }

        public boolean b() {
            return !this.f29898k && this.f29894g == this.f29890c && this.f29895h == this.f29891d && this.f29897j == this.f29892e && this.f29896i == this.b.getRootAlpha();
        }

        public void c(int i10, int i11) {
            if (this.f29893f == null || !a(i10, i11)) {
                this.f29893f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f29898k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f29893f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f29899l == null) {
                Paint paint = new Paint();
                this.f29899l = paint;
                paint.setFilterBitmap(true);
            }
            this.f29899l.setAlpha(this.b.getRootAlpha());
            this.f29899l.setColorFilter(colorFilter);
            return this.f29899l;
        }

        public boolean f() {
            return this.b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f29889a;
        }

        public boolean h(int[] iArr) {
            boolean zG = this.b.g(iArr);
            this.f29898k |= zG;
            return zG;
        }

        public void i() {
            this.f29894g = this.f29890c;
            this.f29895h = this.f29891d;
            this.f29896i = this.b.getRootAlpha();
            this.f29897j = this.f29892e;
            this.f29898k = false;
        }

        public void j(int i10, int i11) {
            this.f29893f.eraseColor(0);
            this.b.b(new Canvas(this.f29893f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new f(this);
        }

        public h() {
            this.f29890c = null;
            this.f29891d = f.f29837k;
            this.b = new g();
        }
    }

    public f() {
        this.f29841f = true;
        this.f29843h = new float[9];
        this.f29844i = new Matrix();
        this.f29845j = new Rect();
        this.b = new h();
    }

    public static int a(int i10, float f10) {
        return (i10 & ViewCompat.MEASURED_SIZE_MASK) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    public static f b(@NonNull Resources resources, int i10, Resources.Theme theme) {
        f fVar = new f();
        fVar.f29836a = n2.h.e(resources, i10, theme);
        fVar.f29842g = new i(fVar.f29836a.getConstantState());
        return fVar;
    }

    public static PorterDuff.Mode f(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    public Object c(String str) {
        return this.b.b.f29888p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f29836a;
        if (drawable == null) {
            return false;
        }
        q2.a.b(drawable);
        return false;
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    public final void d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.b;
        g gVar = hVar.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f29880h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f29888p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f29889a = cVar.f29872d | hVar.f29889a;
                    z10 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f29888p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f29889a = bVar.f29872d | hVar.f29889a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f29888p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f29889a = dVar2.f29867k | hVar.f29889a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f29845j);
        if (this.f29845j.width() <= 0 || this.f29845j.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f29839d;
        if (colorFilter == null) {
            colorFilter = this.f29838c;
        }
        canvas.getMatrix(this.f29844i);
        this.f29844i.getValues(this.f29843h);
        float fAbs = Math.abs(this.f29843h[0]);
        float fAbs2 = Math.abs(this.f29843h[4]);
        float fAbs3 = Math.abs(this.f29843h[1]);
        float fAbs4 = Math.abs(this.f29843h[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.f29845j.width() * fAbs);
        int iHeight = (int) (this.f29845j.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f29845j;
        canvas.translate(rect.left, rect.top);
        if (e()) {
            canvas.translate(this.f29845j.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f29845j.offsetTo(0, 0);
        this.b.c(iMin, iMin2);
        if (!this.f29841f) {
            this.b.j(iMin, iMin2);
        } else if (!this.b.b()) {
            this.b.j(iMin, iMin2);
            this.b.i();
        }
        this.b.d(canvas, colorFilter, this.f29845j);
        canvas.restoreToCount(iSave);
    }

    public final boolean e() {
        return isAutoMirrored() && q2.a.f(this) == 1;
    }

    public void g(boolean z10) {
        this.f29841f = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f29836a;
        return drawable != null ? q2.a.d(drawable) : this.b.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f29836a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f29836a;
        return drawable != null ? q2.a.e(drawable) : this.f29839d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f29836a != null) {
            return new i(this.f29836a.getConstantState());
        }
        this.b.f29889a = getChangingConfigurations();
        return this.b;
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f29836a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.b.b.f29882j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f29836a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.b.b.f29881i;
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    public final void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.b;
        g gVar = hVar.b;
        hVar.f29891d = f(k.g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListC = k.c(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListC != null) {
            hVar.f29890c = colorStateListC;
        }
        hVar.f29892e = k.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f29892e);
        gVar.f29883k = k.f(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f29883k);
        float f10 = k.f(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f29884l);
        gVar.f29884l = f10;
        if (gVar.f29883k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f10 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f29881i = typedArray.getDimension(3, gVar.f29881i);
        float dimension = typedArray.getDimension(2, gVar.f29882j);
        gVar.f29882j = dimension;
        if (gVar.f29881i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(k.f(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f29886n = string;
            gVar.f29888p.put(string, gVar);
        }
    }

    public PorterDuffColorFilter i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f29836a;
        return drawable != null ? q2.a.h(drawable) : this.b.f29892e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.b;
        if (hVar == null) {
            return false;
        }
        if (hVar.g()) {
            return true;
        }
        ColorStateList colorStateList = this.b.f29890c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f29840e && super.mutate() == this) {
            this.b = new h(this.b);
            this.f29840e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.b;
        ColorStateList colorStateList = hVar.f29890c;
        if (colorStateList == null || (mode = hVar.f29891d) == null) {
            z10 = false;
        } else {
            this.f29838c = i(this.f29838c, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.b.b.getRootAlpha() != i10) {
            this.b.b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            q2.a.j(drawable, z10);
        } else {
            this.b.f29892e = z10;
        }
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // q5.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            q2.a.n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            q2.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.b;
        if (hVar.f29890c != colorStateList) {
            hVar.f29890c = colorStateList;
            this.f29838c = i(this.f29838c, colorStateList, hVar.f29891d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            q2.a.p(drawable, mode);
            return;
        }
        h hVar = this.b;
        if (hVar.f29891d != mode) {
            hVar.f29891d = mode;
            this.f29838c = i(this.f29838c, hVar.f29890c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f29836a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f29900a;

        public i(Drawable.ConstantState constantState) {
            this.f29900a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f29900a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f29900a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            f fVar = new f();
            fVar.f29836a = (VectorDrawable) this.f29900a.newDrawable();
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            f fVar = new f();
            fVar.f29836a = (VectorDrawable) this.f29900a.newDrawable(resources);
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            f fVar = new f();
            fVar.f29836a = (VectorDrawable) this.f29900a.newDrawable(resources, theme);
            return fVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f29839d = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: q5.f$f, reason: collision with other inner class name */
    public static abstract class AbstractC0585f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.core.graphics.e.b[] f29870a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f29871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f29872d;

        public AbstractC0585f() {
            super();
            this.f29870a = null;
            this.f29871c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            androidx.core.graphics.e.b[] bVarArr = this.f29870a;
            if (bVarArr != null) {
                androidx.core.graphics.e.b.h(bVarArr, path);
            }
        }

        public androidx.core.graphics.e.b[] getPathData() {
            return this.f29870a;
        }

        public String getPathName() {
            return this.b;
        }

        public void setPathData(androidx.core.graphics.e.b[] bVarArr) {
            if (androidx.core.graphics.e.b(this.f29870a, bVarArr)) {
                androidx.core.graphics.e.k(this.f29870a, bVarArr);
            } else {
                this.f29870a = androidx.core.graphics.e.f(bVarArr);
            }
        }

        public AbstractC0585f(AbstractC0585f abstractC0585f) {
            super();
            this.f29870a = null;
            this.f29871c = 0;
            this.b = abstractC0585f.b;
            this.f29872d = abstractC0585f.f29872d;
            this.f29870a = androidx.core.graphics.e.f(abstractC0585f.f29870a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f29836a;
        if (drawable != null) {
            q2.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.b;
        hVar.b = new g();
        TypedArray typedArrayI = k.i(resources, theme, attributeSet, q5.a.f29810a);
        h(typedArrayI, xmlPullParser, theme);
        typedArrayI.recycle();
        hVar.f29889a = getChangingConfigurations();
        hVar.f29898k = true;
        d(resources, xmlPullParser, attributeSet, theme);
        this.f29838c = i(this.f29838c, hVar.f29890c, hVar.f29891d);
    }

    public f(@NonNull h hVar) {
        this.f29841f = true;
        this.f29843h = new float[9];
        this.f29844i = new Matrix();
        this.f29845j = new Rect();
        this.b = hVar;
        this.f29838c = i(this.f29838c, hVar.f29890c, hVar.f29891d);
    }

    public static class c extends AbstractC0585f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f29846e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public n2.d f29847f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f29848g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public n2.d f29849h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f29850i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f29851j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f29852k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f29853l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f29854m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Paint.Cap f29855n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Paint.Join f29856o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f29857p;

        public c() {
            this.f29848g = 0.0f;
            this.f29850i = 1.0f;
            this.f29851j = 1.0f;
            this.f29852k = 0.0f;
            this.f29853l = 1.0f;
            this.f29854m = 0.0f;
            this.f29855n = Paint.Cap.BUTT;
            this.f29856o = Paint.Join.MITER;
            this.f29857p = 4.0f;
        }

        @Override // q5.f.e
        public boolean a() {
            return this.f29849h.i() || this.f29847f.i();
        }

        @Override // q5.f.e
        public boolean b(int[] iArr) {
            return this.f29847f.j(iArr) | this.f29849h.j(iArr);
        }

        public final Paint.Cap e(int i10, Paint.Cap cap) {
            if (i10 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i10 != 1) {
                return i10 != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        public final Paint.Join f(int i10, Paint.Join join) {
            if (i10 == 0) {
                return Paint.Join.MITER;
            }
            if (i10 != 1) {
                return i10 != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayI = k.i(resources, theme, attributeSet, q5.a.f29811c);
            h(typedArrayI, xmlPullParser, theme);
            typedArrayI.recycle();
        }

        public float getFillAlpha() {
            return this.f29851j;
        }

        public int getFillColor() {
            return this.f29849h.e();
        }

        public float getStrokeAlpha() {
            return this.f29850i;
        }

        public int getStrokeColor() {
            return this.f29847f.e();
        }

        public float getStrokeWidth() {
            return this.f29848g;
        }

        public float getTrimPathEnd() {
            return this.f29853l;
        }

        public float getTrimPathOffset() {
            return this.f29854m;
        }

        public float getTrimPathStart() {
            return this.f29852k;
        }

        public final void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f29846e = null;
            if (k.h(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f29870a = androidx.core.graphics.e.d(string2);
                }
                this.f29849h = k.e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f29851j = k.f(typedArray, xmlPullParser, "fillAlpha", 12, this.f29851j);
                this.f29855n = e(k.g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f29855n);
                this.f29856o = f(k.g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f29856o);
                this.f29857p = k.f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f29857p);
                this.f29847f = k.e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f29850i = k.f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f29850i);
                this.f29848g = k.f(typedArray, xmlPullParser, "strokeWidth", 4, this.f29848g);
                this.f29853l = k.f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f29853l);
                this.f29854m = k.f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f29854m);
                this.f29852k = k.f(typedArray, xmlPullParser, "trimPathStart", 5, this.f29852k);
                this.f29871c = k.g(typedArray, xmlPullParser, "fillType", 13, this.f29871c);
            }
        }

        public void setFillAlpha(float f10) {
            this.f29851j = f10;
        }

        public void setFillColor(int i10) {
            this.f29849h.k(i10);
        }

        public void setStrokeAlpha(float f10) {
            this.f29850i = f10;
        }

        public void setStrokeColor(int i10) {
            this.f29847f.k(i10);
        }

        public void setStrokeWidth(float f10) {
            this.f29848g = f10;
        }

        public void setTrimPathEnd(float f10) {
            this.f29853l = f10;
        }

        public void setTrimPathOffset(float f10) {
            this.f29854m = f10;
        }

        public void setTrimPathStart(float f10) {
            this.f29852k = f10;
        }

        public c(c cVar) {
            super(cVar);
            this.f29848g = 0.0f;
            this.f29850i = 1.0f;
            this.f29851j = 1.0f;
            this.f29852k = 0.0f;
            this.f29853l = 1.0f;
            this.f29854m = 0.0f;
            this.f29855n = Paint.Cap.BUTT;
            this.f29856o = Paint.Join.MITER;
            this.f29857p = 4.0f;
            this.f29846e = cVar.f29846e;
            this.f29847f = cVar.f29847f;
            this.f29848g = cVar.f29848g;
            this.f29850i = cVar.f29850i;
            this.f29849h = cVar.f29849h;
            this.f29871c = cVar.f29871c;
            this.f29851j = cVar.f29851j;
            this.f29852k = cVar.f29852k;
            this.f29853l = cVar.f29853l;
            this.f29854m = cVar.f29854m;
            this.f29855n = cVar.f29855n;
            this.f29856o = cVar.f29856o;
            this.f29857p = cVar.f29857p;
        }
    }

    public static class g {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Matrix f29873q = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Path f29874a;
        public final Path b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Matrix f29875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Paint f29876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Paint f29877e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PathMeasure f29878f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f29879g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final d f29880h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f29881i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f29882j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f29883k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f29884l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f29885m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f29886n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Boolean f29887o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final w1.a<String, Object> f29888p;

        public g() {
            this.f29875c = new Matrix();
            this.f29881i = 0.0f;
            this.f29882j = 0.0f;
            this.f29883k = 0.0f;
            this.f29884l = 0.0f;
            this.f29885m = 255;
            this.f29886n = null;
            this.f29887o = null;
            this.f29888p = new w1.a<>();
            this.f29880h = new d();
            this.f29874a = new Path();
            this.b = new Path();
        }

        public static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        public void b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            c(this.f29880h, f29873q, canvas, i10, i11, colorFilter);
        }

        public final void c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f29858a.set(matrix);
            dVar2.f29858a.preConcat(dVar2.f29866j);
            canvas.save();
            int i12 = 0;
            while (i12 < dVar2.b.size()) {
                e eVar = dVar2.b.get(i12);
                if (eVar instanceof d) {
                    c((d) eVar, dVar2.f29858a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof AbstractC0585f) {
                    d(dVar2, (AbstractC0585f) eVar, canvas, i10, i11, colorFilter);
                }
                i12++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        public final void d(d dVar, AbstractC0585f abstractC0585f, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f29883k;
            float f11 = i11 / this.f29884l;
            float fMin = Math.min(f10, f11);
            Matrix matrix = dVar.f29858a;
            this.f29875c.set(matrix);
            this.f29875c.postScale(f10, f11);
            float fE = e(matrix);
            if (fE == 0.0f) {
                return;
            }
            abstractC0585f.d(this.f29874a);
            Path path = this.f29874a;
            this.b.reset();
            if (abstractC0585f.c()) {
                this.b.setFillType(abstractC0585f.f29871c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.b.addPath(path, this.f29875c);
                canvas.clipPath(this.b);
                return;
            }
            c cVar = (c) abstractC0585f;
            float f12 = cVar.f29852k;
            if (f12 != 0.0f || cVar.f29853l != 1.0f) {
                float f13 = cVar.f29854m;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f29853l + f13) % 1.0f;
                if (this.f29878f == null) {
                    this.f29878f = new PathMeasure();
                }
                this.f29878f.setPath(this.f29874a, false);
                float length = this.f29878f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f29878f.getSegment(f16, length, path, true);
                    this.f29878f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f29878f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.b.addPath(path, this.f29875c);
            if (cVar.f29849h.l()) {
                n2.d dVar2 = cVar.f29849h;
                if (this.f29877e == null) {
                    Paint paint = new Paint(1);
                    this.f29877e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f29877e;
                if (dVar2.h()) {
                    Shader shaderF = dVar2.f();
                    shaderF.setLocalMatrix(this.f29875c);
                    paint2.setShader(shaderF);
                    paint2.setAlpha(Math.round(cVar.f29851j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(f.a(dVar2.e(), cVar.f29851j));
                }
                paint2.setColorFilter(colorFilter);
                this.b.setFillType(cVar.f29871c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.b, paint2);
            }
            if (cVar.f29847f.l()) {
                n2.d dVar3 = cVar.f29847f;
                if (this.f29876d == null) {
                    Paint paint3 = new Paint(1);
                    this.f29876d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f29876d;
                Paint.Join join = cVar.f29856o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f29855n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f29857p);
                if (dVar3.h()) {
                    Shader shaderF2 = dVar3.f();
                    shaderF2.setLocalMatrix(this.f29875c);
                    paint4.setShader(shaderF2);
                    paint4.setAlpha(Math.round(cVar.f29850i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(f.a(dVar3.e(), cVar.f29850i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f29848g * fMin * fE);
                canvas.drawPath(this.b, paint4);
            }
        }

        public final float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fA = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fA) / fMax;
            }
            return 0.0f;
        }

        public boolean f() {
            if (this.f29887o == null) {
                this.f29887o = Boolean.valueOf(this.f29880h.a());
            }
            return this.f29887o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f29880h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f29885m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f29885m = i10;
        }

        public g(g gVar) {
            this.f29875c = new Matrix();
            this.f29881i = 0.0f;
            this.f29882j = 0.0f;
            this.f29883k = 0.0f;
            this.f29884l = 0.0f;
            this.f29885m = 255;
            this.f29886n = null;
            this.f29887o = null;
            w1.a<String, Object> aVar = new w1.a<>();
            this.f29888p = aVar;
            this.f29880h = new d(gVar.f29880h, aVar);
            this.f29874a = new Path(gVar.f29874a);
            this.b = new Path(gVar.b);
            this.f29881i = gVar.f29881i;
            this.f29882j = gVar.f29882j;
            this.f29883k = gVar.f29883k;
            this.f29884l = gVar.f29884l;
            this.f29879g = gVar.f29879g;
            this.f29885m = gVar.f29885m;
            this.f29886n = gVar.f29886n;
            String str = gVar.f29886n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f29887o = gVar.f29887o;
        }
    }

    public static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f29858a;
        public final ArrayList<e> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f29859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f29860d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f29861e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f29862f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f29863g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f29864h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f29865i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Matrix f29866j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f29867k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int[] f29868l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f29869m;

        public d(d dVar, w1.a<String, Object> aVar) {
            AbstractC0585f bVar;
            super();
            this.f29858a = new Matrix();
            this.b = new ArrayList<>();
            this.f29859c = 0.0f;
            this.f29860d = 0.0f;
            this.f29861e = 0.0f;
            this.f29862f = 1.0f;
            this.f29863g = 1.0f;
            this.f29864h = 0.0f;
            this.f29865i = 0.0f;
            Matrix matrix = new Matrix();
            this.f29866j = matrix;
            this.f29869m = null;
            this.f29859c = dVar.f29859c;
            this.f29860d = dVar.f29860d;
            this.f29861e = dVar.f29861e;
            this.f29862f = dVar.f29862f;
            this.f29863g = dVar.f29863g;
            this.f29864h = dVar.f29864h;
            this.f29865i = dVar.f29865i;
            this.f29868l = dVar.f29868l;
            String str = dVar.f29869m;
            this.f29869m = str;
            this.f29867k = dVar.f29867k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f29866j);
            ArrayList<e> arrayList = dVar.b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                e eVar = arrayList.get(i10);
                if (eVar instanceof d) {
                    this.b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) eVar);
                    }
                    this.b.add(bVar);
                    String str2 = bVar.b;
                    if (str2 != null) {
                        aVar.put(str2, bVar);
                    }
                }
            }
        }

        @Override // q5.f.e
        public boolean a() {
            for (int i10 = 0; i10 < this.b.size(); i10++) {
                if (this.b.get(i10).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // q5.f.e
        public boolean b(int[] iArr) {
            boolean zB = false;
            for (int i10 = 0; i10 < this.b.size(); i10++) {
                zB |= this.b.get(i10).b(iArr);
            }
            return zB;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayI = k.i(resources, theme, attributeSet, q5.a.b);
            e(typedArrayI, xmlPullParser);
            typedArrayI.recycle();
        }

        public final void d() {
            this.f29866j.reset();
            this.f29866j.postTranslate(-this.f29860d, -this.f29861e);
            this.f29866j.postScale(this.f29862f, this.f29863g);
            this.f29866j.postRotate(this.f29859c, 0.0f, 0.0f);
            this.f29866j.postTranslate(this.f29864h + this.f29860d, this.f29865i + this.f29861e);
        }

        public final void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f29868l = null;
            this.f29859c = k.f(typedArray, xmlPullParser, "rotation", 5, this.f29859c);
            this.f29860d = typedArray.getFloat(1, this.f29860d);
            this.f29861e = typedArray.getFloat(2, this.f29861e);
            this.f29862f = k.f(typedArray, xmlPullParser, "scaleX", 3, this.f29862f);
            this.f29863g = k.f(typedArray, xmlPullParser, "scaleY", 4, this.f29863g);
            this.f29864h = k.f(typedArray, xmlPullParser, "translateX", 6, this.f29864h);
            this.f29865i = k.f(typedArray, xmlPullParser, "translateY", 7, this.f29865i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f29869m = string;
            }
            d();
        }

        public String getGroupName() {
            return this.f29869m;
        }

        public Matrix getLocalMatrix() {
            return this.f29866j;
        }

        public float getPivotX() {
            return this.f29860d;
        }

        public float getPivotY() {
            return this.f29861e;
        }

        public float getRotation() {
            return this.f29859c;
        }

        public float getScaleX() {
            return this.f29862f;
        }

        public float getScaleY() {
            return this.f29863g;
        }

        public float getTranslateX() {
            return this.f29864h;
        }

        public float getTranslateY() {
            return this.f29865i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f29860d) {
                this.f29860d = f10;
                d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f29861e) {
                this.f29861e = f10;
                d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f29859c) {
                this.f29859c = f10;
                d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f29862f) {
                this.f29862f = f10;
                d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f29863g) {
                this.f29863g = f10;
                d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f29864h) {
                this.f29864h = f10;
                d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f29865i) {
                this.f29865i = f10;
                d();
            }
        }

        public d() {
            super();
            this.f29858a = new Matrix();
            this.b = new ArrayList<>();
            this.f29859c = 0.0f;
            this.f29860d = 0.0f;
            this.f29861e = 0.0f;
            this.f29862f = 1.0f;
            this.f29863g = 1.0f;
            this.f29864h = 0.0f;
            this.f29865i = 0.0f;
            this.f29866j = new Matrix();
            this.f29869m = null;
        }
    }
}
