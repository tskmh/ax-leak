package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1671a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f1672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f1673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public VelocityTracker f1674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f1679j;

    public interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    public interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    public h(Context context, i iVar) {
        this(context, iVar, new b() { // from class: androidx.core.view.f
            @Override // androidx.core.view.h.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i10) {
                h.c(context2, iArr, motionEvent, i10);
            }
        }, new a() { // from class: androidx.core.view.g
            @Override // androidx.core.view.h.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
                return h.f(velocityTracker, motionEvent, i10);
            }
        });
    }

    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = r0.g(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = r0.f(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        l0.a(velocityTracker, motionEvent);
        l0.b(velocityTracker, 1000);
        return l0.d(velocityTracker, i10);
    }

    public final boolean d(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f1677h == source && this.f1678i == deviceId && this.f1676g == i10) {
            return false;
        }
        this.f1672c.a(this.f1671a, this.f1679j, motionEvent, i10);
        this.f1677h = source;
        this.f1678i = deviceId;
        this.f1676g = i10;
        return true;
    }

    public final float e(MotionEvent motionEvent, int i10) {
        if (this.f1674e == null) {
            this.f1674e = VelocityTracker.obtain();
        }
        return this.f1673d.a(this.f1674e, motionEvent, i10);
    }

    public void g(MotionEvent motionEvent, int i10) {
        boolean zD = d(motionEvent, i10);
        if (this.f1679j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f1674e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f1674e = null;
                return;
            }
            return;
        }
        float fE = e(motionEvent, i10) * this.b.b();
        float fSignum = Math.signum(fE);
        if (zD || (fSignum != Math.signum(this.f1675f) && fSignum != 0.0f)) {
            this.b.c();
        }
        float fAbs = Math.abs(fE);
        int[] iArr = this.f1679j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i11 = iArr[1];
        float fMax = Math.max(-i11, Math.min(fE, i11));
        this.f1675f = this.b.a(fMax) ? fMax : 0.0f;
    }

    public h(Context context, i iVar, b bVar, a aVar) {
        this.f1676g = -1;
        this.f1677h = -1;
        this.f1678i = -1;
        this.f1679j = new int[]{Integer.MAX_VALUE, 0};
        this.f1671a = context;
        this.b = iVar;
        this.f1672c = bVar;
        this.f1673d = aVar;
    }
}
