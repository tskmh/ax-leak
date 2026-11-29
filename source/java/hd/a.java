package hd;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.core.graphics.c;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f18206i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f18207j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f18208k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f18209l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Paint f18210a;

    @NonNull
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Paint f18211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f18215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f18216h;

    public a() {
        this(ViewCompat.MEASURED_STATE_MASK);
    }

    public void a(@NonNull Canvas canvas, Matrix matrix, @NonNull RectF rectF, int i10, float f10, float f11) {
        float f12;
        boolean z10 = f11 < 0.0f;
        Path path = this.f18215g;
        if (z10) {
            int[] iArr = f18208k;
            iArr[0] = 0;
            iArr[1] = this.f18214f;
            iArr[2] = this.f18213e;
            iArr[3] = this.f18212d;
            f12 = f10;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f12 = f10;
            path.arcTo(rectF, f12, f11);
            path.close();
            float f13 = -i10;
            rectF.inset(f13, f13);
            int[] iArr2 = f18208k;
            iArr2[0] = 0;
            iArr2[1] = this.f18212d;
            iArr2[2] = this.f18213e;
            iArr2[3] = this.f18214f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f14 = 1.0f - (i10 / fWidth);
        float[] fArr = f18209l;
        fArr[1] = f14;
        fArr[2] = ((1.0f - f14) / 2.0f) + f14;
        this.b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f18208k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f18216h);
        }
        canvas.drawArc(rectF, f12, f11, true, this.b);
        canvas.restore();
    }

    public void b(@NonNull Canvas canvas, Matrix matrix, @NonNull RectF rectF, int i10) {
        rectF.bottom += i10;
        rectF.offset(0.0f, -i10);
        int[] iArr = f18206i;
        iArr[0] = this.f18214f;
        iArr[1] = this.f18213e;
        iArr[2] = this.f18212d;
        Paint paint = this.f18211c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, f18207j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f18211c);
        canvas.restore();
    }

    @NonNull
    public Paint c() {
        return this.f18210a;
    }

    public void d(int i10) {
        this.f18212d = c.l(i10, 68);
        this.f18213e = c.l(i10, 20);
        this.f18214f = c.l(i10, 0);
        this.f18210a.setColor(this.f18212d);
    }

    public a(int i10) {
        this.f18215g = new Path();
        Paint paint = new Paint();
        this.f18216h = paint;
        this.f18210a = new Paint();
        d(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f18211c = new Paint(paint2);
    }
}
