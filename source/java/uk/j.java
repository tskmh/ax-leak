package uk;

import android.graphics.Point;
import android.view.MotionEvent;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f33519i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Point f33512a = new Point();
    public Point b = new Point();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Point f33513c = new Point();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Point f33514d = new Point();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33517g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f33518h = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33515e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33516f = -1;

    public interface a {
        void b(j jVar);
    }

    public j(a aVar) {
        this.f33519i = aVar;
    }

    public Point a() {
        return this.f33515e != -1 ? this.f33513c : new Point();
    }

    public Point b() {
        return this.f33516f != -1 ? this.f33514d : new Point();
    }

    public float c() {
        return this.f33518h;
    }

    public int d() {
        return this.f33517g;
    }

    public boolean e(MotionEvent motionEvent) {
        try {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.f33517g = 2;
                    if (this.f33515e != -1 && this.f33516f != -1) {
                        this.f33519i.b(this);
                    }
                    this.f33518h = 1.0f;
                    this.f33515e = -1;
                } else if (actionMasked == 2) {
                    int i10 = this.f33515e;
                    if (i10 != -1 && this.f33516f != -1) {
                        this.f33517g = 1;
                        this.f33513c.x = (int) motionEvent.getX(motionEvent.findPointerIndex(i10));
                        this.f33513c.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f33515e));
                        this.f33514d.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f33516f));
                        this.f33514d.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f33516f));
                        f();
                        a aVar = this.f33519i;
                        if (aVar != null) {
                            aVar.b(this);
                        }
                    }
                } else if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        this.f33517g = 2;
                        if (this.f33515e != -1 && this.f33516f != -1) {
                            this.f33519i.b(this);
                        }
                        this.f33518h = 1.0f;
                        this.f33516f = -1;
                    }
                } else if (this.f33516f == -1) {
                    this.f33516f = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f33512a.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f33515e));
                    this.f33512a.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f33515e));
                    this.b.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f33516f));
                    this.b.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f33516f));
                    this.f33513c.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f33515e));
                    this.f33513c.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f33515e));
                    this.f33514d.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f33516f));
                    this.f33514d.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f33516f));
                    this.f33517g = 0;
                    if (this.f33515e != -1) {
                        this.f33519i.b(this);
                    }
                }
            } else if (this.f33515e == -1) {
                this.f33515e = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.f33516f = -1;
                this.f33517g = 0;
            }
        } catch (IllegalArgumentException unused) {
        }
        return true;
    }

    public final void f() {
        Point point = this.b;
        int i10 = point.x;
        Point point2 = this.f33512a;
        double dSqrt = Math.sqrt(Math.pow(i10 - point2.x, 2.0d) + Math.pow(point.y - point2.y, 2.0d));
        Point point3 = this.f33514d;
        int i11 = point3.x;
        Point point4 = this.f33513c;
        double dSqrt2 = Math.sqrt(Math.pow(i11 - point4.x, 2.0d) + Math.pow(point3.y - point4.y, 2.0d));
        if (dSqrt != 0.0d) {
            this.f33518h = (float) (dSqrt2 / dSqrt);
        } else {
            this.f33518h = 1.0f;
        }
    }
}
