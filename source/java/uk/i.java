package uk;

import android.graphics.Point;
import android.view.MotionEvent;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f33511h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Point f33505a = new Point();
    public Point b = new Point();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Point f33506c = new Point();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f33509f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33510g = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33507d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33508e = -1;

    public interface a {
        void a(i iVar);
    }

    public i(a aVar) {
        this.f33511h = aVar;
    }

    public final void a(float f10, float f11, float f12, float f13) {
        int i10 = (int) (f10 - f12);
        int i11 = (int) (f11 - f13);
        Point point = this.f33506c;
        Point point2 = this.b;
        int i12 = point2.x;
        Point point3 = this.f33505a;
        int i13 = i12 - point3.x;
        point.x = i13;
        int i14 = point2.y - point3.y;
        point.y = i14;
        double dAtan2 = Math.atan2((i10 * i14) - (i11 * i13), (i13 * i10) + (i14 * i11));
        Point point4 = this.b;
        point4.x = (int) f10;
        point4.y = (int) f11;
        Point point5 = this.f33505a;
        point5.x = (int) f12;
        point5.y = (int) f13;
        this.f33509f -= (float) dAtan2;
    }

    public float b() {
        return this.f33509f;
    }

    public Point c() {
        return this.f33507d != -1 ? this.f33505a : new Point();
    }

    public Point d() {
        return this.f33508e != -1 ? this.b : new Point();
    }

    public int e() {
        return this.f33510g;
    }

    public boolean f(MotionEvent motionEvent) {
        float x5;
        float y10;
        float y11;
        float x10;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f33510g = 2;
                if (this.f33507d != -1 && this.f33508e != -1) {
                    this.f33511h.a(this);
                }
                this.f33509f = 0.0f;
                this.f33507d = -1;
            } else if (actionMasked == 2) {
                int i10 = this.f33507d;
                if (i10 != -1 && this.f33508e != -1) {
                    this.f33510g = 1;
                    int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                    int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f33508e);
                    if (iFindPointerIndex == -1 || iFindPointerIndex >= motionEvent.getPointerCount()) {
                        x5 = -1.0f;
                        y10 = -1.0f;
                    } else {
                        x5 = motionEvent.getX(motionEvent.findPointerIndex(this.f33507d));
                        y10 = motionEvent.getY(motionEvent.findPointerIndex(this.f33507d));
                    }
                    if (iFindPointerIndex2 == -1 || iFindPointerIndex2 >= motionEvent.getPointerCount()) {
                        y11 = -1.0f;
                        x10 = -1.0f;
                    } else {
                        x10 = motionEvent.getX(motionEvent.findPointerIndex(this.f33508e));
                        y11 = motionEvent.getY(motionEvent.findPointerIndex(this.f33508e));
                    }
                    if (x10 != -1.0f && y11 != -1.0f && x5 != -1.0f && y10 != -1.0f) {
                        a(x10, y11, x5, y10);
                    }
                    a aVar = this.f33511h;
                    if (aVar != null) {
                        aVar.a(this);
                    }
                }
            } else if (actionMasked != 5) {
                if (actionMasked == 6) {
                    this.f33510g = 2;
                    if (this.f33507d != -1 && this.f33508e != -1) {
                        this.f33511h.a(this);
                    }
                    this.f33509f = 0.0f;
                    this.f33508e = -1;
                }
            } else if (this.f33508e == -1) {
                this.f33508e = motionEvent.getPointerId(motionEvent.getActionIndex());
                int iFindPointerIndex3 = motionEvent.findPointerIndex(this.f33507d);
                int iFindPointerIndex4 = motionEvent.findPointerIndex(this.f33508e);
                if (iFindPointerIndex3 != -1 && iFindPointerIndex3 < motionEvent.getPointerCount()) {
                    this.f33505a.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f33507d));
                    this.f33505a.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f33507d));
                }
                if (iFindPointerIndex4 != -1 && iFindPointerIndex4 < motionEvent.getPointerCount()) {
                    this.b.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f33508e));
                    this.b.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f33508e));
                }
                Point point = this.f33506c;
                Point point2 = this.b;
                int i11 = point2.x;
                Point point3 = this.f33505a;
                point.x = i11 - point3.x;
                point.y = point2.y - point3.y;
                if (this.f33507d != -1) {
                    this.f33511h.a(this);
                }
            }
        } else if (this.f33507d == -1) {
            this.f33507d = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.f33508e = -1;
            this.f33510g = 0;
            this.f33509f = 0.0f;
        }
        return true;
    }
}
