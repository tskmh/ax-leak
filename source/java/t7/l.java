package t7;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class l {
    public static final Matrix B = new Matrix();
    public t7.b A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f32201a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f32202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RectF f32203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RectF f32204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f32205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RectF f32206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RectF f32207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f32208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RectF f32209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Paint f32210k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bitmap f32211l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Canvas f32212m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f32213n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public h7.a f32214o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Matrix f32215p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float[] f32216q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Bitmap f32217r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Bitmap f32218s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Canvas f32219t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Canvas f32220u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h7.a f32221v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public BlurMaskFilter f32222w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f32223x = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public RenderNode f32224y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public RenderNode f32225z;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32226a;
        public androidx.core.graphics.a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorFilter f32227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public t7.b f32228d;

        public a() {
            f();
        }

        public boolean a() {
            androidx.core.graphics.a aVar = this.b;
            return (aVar == null || aVar == androidx.core.graphics.a.SRC_OVER) ? false : true;
        }

        public boolean b() {
            return this.f32227c != null;
        }

        public boolean c() {
            return this.f32228d != null;
        }

        public boolean d() {
            return (e() || a() || c() || b()) ? false : true;
        }

        public boolean e() {
            return this.f32226a < 255;
        }

        public void f() {
            this.f32226a = 255;
            this.b = null;
            this.f32227c = null;
            this.f32228d = null;
        }
    }

    public enum b {
        DIRECT,
        SAVE_LAYER,
        BITMAP,
        RENDER_NODE
    }

    public final Bitmap a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap(Math.max((int) Math.ceil(((double) rectF.width()) * 1.05d), 1), Math.max((int) Math.ceil(((double) rectF.height()) * 1.05d), 1), config);
    }

    public final RectF b(RectF rectF, t7.b bVar) {
        if (this.f32204e == null) {
            this.f32204e = new RectF();
        }
        if (this.f32206g == null) {
            this.f32206g = new RectF();
        }
        this.f32204e.set(rectF);
        this.f32204e.offsetTo(rectF.left + bVar.f(), rectF.top + bVar.g());
        this.f32204e.inset(-bVar.h(), -bVar.h());
        this.f32206g.set(rectF);
        this.f32204e.union(this.f32206g);
        return this.f32204e;
    }

    public final b c(Canvas canvas, a aVar) {
        if (aVar.d()) {
            return b.DIRECT;
        }
        if (!aVar.c()) {
            return b.SAVE_LAYER;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || !canvas.isHardwareAccelerated()) {
            return b.BITMAP;
        }
        return i10 <= 31 ? b.BITMAP : b.RENDER_NODE;
    }

    public final void d(Bitmap bitmap) {
        bitmap.recycle();
    }

    public void e() {
        if (this.f32201a == null || this.b == null || this.f32216q == null || this.f32203d == null) {
            throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
        }
        int iOrdinal = this.f32202c.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            this.f32201a.restore();
        } else if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                if (this.f32224y == null) {
                    throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
                }
                if (Build.VERSION.SDK_INT < 29) {
                    throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
                }
                this.f32201a.save();
                Canvas canvas = this.f32201a;
                float[] fArr = this.f32216q;
                canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                this.f32224y.endRecording();
                if (this.b.c()) {
                    i(this.f32201a, this.b.f32228d);
                }
                this.f32201a.drawRenderNode(this.f32224y);
                this.f32201a.restore();
            }
        } else {
            if (this.f32211l == null) {
                throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
            }
            if (this.b.c()) {
                h(this.f32201a, this.b.f32228d);
            }
            if (this.f32213n == null) {
                this.f32213n = new Rect();
            }
            this.f32213n.set(0, 0, (int) (this.f32203d.width() * this.f32216q[0]), (int) (this.f32203d.height() * this.f32216q[4]));
            this.f32201a.drawBitmap(this.f32211l, this.f32213n, this.f32203d, this.f32210k);
        }
        this.f32201a = null;
    }

    public boolean f() {
        return this.f32202c == b.RENDER_NODE;
    }

    public final boolean g(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    public final void h(Canvas canvas, t7.b bVar) {
        h7.a aVar;
        RectF rectF = this.f32203d;
        if (rectF == null || this.f32211l == null) {
            throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
        }
        RectF rectFB = b(rectF, bVar);
        if (this.f32205f == null) {
            this.f32205f = new Rect();
        }
        this.f32205f.set((int) Math.floor(rectFB.left), (int) Math.floor(rectFB.top), (int) Math.ceil(rectFB.right), (int) Math.ceil(rectFB.bottom));
        float[] fArr = this.f32216q;
        float f10 = fArr != null ? fArr[0] : 1.0f;
        float f11 = fArr != null ? fArr[4] : 1.0f;
        if (this.f32207h == null) {
            this.f32207h = new RectF();
        }
        this.f32207h.set(rectFB.left * f10, rectFB.top * f11, rectFB.right * f10, rectFB.bottom * f11);
        if (this.f32208i == null) {
            this.f32208i = new Rect();
        }
        this.f32208i.set(0, 0, Math.round(this.f32207h.width()), Math.round(this.f32207h.height()));
        if (g(this.f32217r, this.f32207h)) {
            Bitmap bitmap = this.f32217r;
            if (bitmap != null) {
                d(bitmap);
            }
            Bitmap bitmap2 = this.f32218s;
            if (bitmap2 != null) {
                d(bitmap2);
            }
            this.f32217r = a(this.f32207h, Bitmap.Config.ARGB_8888);
            this.f32218s = a(this.f32207h, Bitmap.Config.ALPHA_8);
            this.f32219t = new Canvas(this.f32217r);
            this.f32220u = new Canvas(this.f32218s);
        } else {
            Canvas canvas2 = this.f32219t;
            if (canvas2 == null || this.f32220u == null || (aVar = this.f32214o) == null) {
                throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
            }
            canvas2.drawRect(this.f32208i, aVar);
            this.f32220u.drawRect(this.f32208i, this.f32214o);
        }
        if (this.f32218s == null) {
            throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
        }
        if (this.f32221v == null) {
            this.f32221v = new h7.a(1);
        }
        RectF rectF2 = this.f32203d;
        this.f32220u.drawBitmap(this.f32211l, Math.round((rectF2.left - rectFB.left) * f10), Math.round((rectF2.top - rectFB.top) * f11), (Paint) null);
        if (this.f32222w == null || this.f32223x != bVar.h()) {
            float fH = (bVar.h() * (f10 + f11)) / 2.0f;
            if (fH > 0.0f) {
                this.f32222w = new BlurMaskFilter(fH, BlurMaskFilter.Blur.NORMAL);
            } else {
                this.f32222w = null;
            }
            this.f32223x = bVar.h();
        }
        this.f32221v.setColor(bVar.e());
        if (bVar.h() > 0.0f) {
            this.f32221v.setMaskFilter(this.f32222w);
        } else {
            this.f32221v.setMaskFilter(null);
        }
        this.f32221v.setFilterBitmap(true);
        this.f32219t.drawBitmap(this.f32218s, Math.round(bVar.f() * f10), Math.round(bVar.g() * f11), this.f32221v);
        canvas.drawBitmap(this.f32217r, this.f32208i, this.f32205f, this.f32210k);
    }

    public final void i(Canvas canvas, t7.b bVar) {
        if (this.f32224y == null || this.f32225z == null) {
            throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
        }
        if (Build.VERSION.SDK_INT < 31) {
            throw new RuntimeException("RenderEffect is not supported on API level <31");
        }
        float[] fArr = this.f32216q;
        float f10 = fArr != null ? fArr[0] : 1.0f;
        float f11 = fArr != null ? fArr[4] : 1.0f;
        t7.b bVar2 = this.A;
        if (bVar2 == null || !bVar.j(bVar2)) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(bVar.e(), PorterDuff.Mode.SRC_IN));
            if (bVar.h() > 0.0f) {
                float fH = (bVar.h() * (f10 + f11)) / 2.0f;
                renderEffectCreateColorFilterEffect = RenderEffect.createBlurEffect(fH, fH, renderEffectCreateColorFilterEffect, Shader.TileMode.CLAMP);
            }
            this.f32225z.setRenderEffect(renderEffectCreateColorFilterEffect);
            this.A = bVar;
        }
        RectF rectFB = b(this.f32203d, bVar);
        RectF rectF = new RectF(rectFB.left * f10, rectFB.top * f11, rectFB.right * f10, rectFB.bottom * f11);
        this.f32225z.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
        RecordingCanvas recordingCanvasBeginRecording = this.f32225z.beginRecording((int) rectF.width(), (int) rectF.height());
        recordingCanvasBeginRecording.translate((-rectF.left) + (bVar.f() * f10), (-rectF.top) + (bVar.g() * f11));
        recordingCanvasBeginRecording.drawRenderNode(this.f32224y);
        this.f32225z.endRecording();
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        canvas.drawRenderNode(this.f32225z);
        canvas.restore();
    }

    public Canvas j(Canvas canvas, RectF rectF, a aVar) {
        if (this.f32201a != null) {
            throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
        }
        if (this.f32216q == null) {
            this.f32216q = new float[9];
        }
        if (this.f32215p == null) {
            this.f32215p = new Matrix();
        }
        canvas.getMatrix(this.f32215p);
        this.f32215p.getValues(this.f32216q);
        float[] fArr = this.f32216q;
        float f10 = fArr[0];
        float f11 = fArr[4];
        if (this.f32209j == null) {
            this.f32209j = new RectF();
        }
        this.f32209j.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
        this.f32201a = canvas;
        this.b = aVar;
        this.f32202c = c(canvas, aVar);
        if (this.f32203d == null) {
            this.f32203d = new RectF();
        }
        this.f32203d.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.f32210k == null) {
            this.f32210k = new h7.a();
        }
        this.f32210k.reset();
        int iOrdinal = this.f32202c.ordinal();
        if (iOrdinal == 0) {
            canvas.save();
            return canvas;
        }
        if (iOrdinal == 1) {
            this.f32210k.setAlpha(aVar.f32226a);
            this.f32210k.setColorFilter(aVar.f32227c);
            if (aVar.a()) {
                androidx.core.graphics.d.b(this.f32210k, aVar.b);
            }
            m.n(canvas, rectF, this.f32210k);
            return canvas;
        }
        if (iOrdinal == 2) {
            if (this.f32214o == null) {
                h7.a aVar2 = new h7.a();
                this.f32214o = aVar2;
                aVar2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (g(this.f32211l, this.f32209j)) {
                Bitmap bitmap = this.f32211l;
                if (bitmap != null) {
                    d(bitmap);
                }
                this.f32211l = a(this.f32209j, Bitmap.Config.ARGB_8888);
                this.f32212m = new Canvas(this.f32211l);
            } else {
                Canvas canvas2 = this.f32212m;
                if (canvas2 == null) {
                    throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
                }
                canvas2.setMatrix(B);
                this.f32212m.drawRect(-1.0f, -1.0f, this.f32209j.width() + 1.0f, this.f32209j.height() + 1.0f, this.f32214o);
            }
            androidx.core.graphics.d.b(this.f32210k, aVar.b);
            this.f32210k.setColorFilter(aVar.f32227c);
            this.f32210k.setAlpha(aVar.f32226a);
            Canvas canvas3 = this.f32212m;
            canvas3.scale(f10, f11);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (iOrdinal != 3) {
            throw new RuntimeException("Invalid render strategy for OffscreenLayer");
        }
        if (Build.VERSION.SDK_INT < 29) {
            throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
        }
        if (this.f32224y == null) {
            this.f32224y = k.a("OffscreenLayer.main");
        }
        if (aVar.c() && this.f32225z == null) {
            this.f32225z = k.a("OffscreenLayer.shadow");
            this.A = null;
        }
        if (aVar.a() || aVar.b()) {
            if (this.f32210k == null) {
                this.f32210k = new h7.a();
            }
            this.f32210k.reset();
            androidx.core.graphics.d.b(this.f32210k, aVar.b);
            this.f32210k.setColorFilter(aVar.f32227c);
            this.f32224y.setUseCompositingLayer(true, this.f32210k);
            if (aVar.c()) {
                RenderNode renderNode = this.f32225z;
                if (renderNode == null) {
                    throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
                }
                renderNode.setUseCompositingLayer(true, this.f32210k);
            }
        }
        this.f32224y.setAlpha(aVar.f32226a / 255.0f);
        if (aVar.c()) {
            RenderNode renderNode2 = this.f32225z;
            if (renderNode2 == null) {
                throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
            }
            renderNode2.setAlpha(aVar.f32226a / 255.0f);
        }
        this.f32224y.setHasOverlappingRendering(true);
        RenderNode renderNode3 = this.f32224y;
        RectF rectF2 = this.f32209j;
        renderNode3.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        RecordingCanvas recordingCanvasBeginRecording = this.f32224y.beginRecording((int) this.f32209j.width(), (int) this.f32209j.height());
        recordingCanvasBeginRecording.setMatrix(B);
        recordingCanvasBeginRecording.scale(f10, f11);
        recordingCanvasBeginRecording.translate(-rectF.left, -rectF.top);
        return recordingCanvasBeginRecording;
    }
}
