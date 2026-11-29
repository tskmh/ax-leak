package b0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f3524a;

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<i> f3526a;
        public final CameraCaptureSession.StateCallback b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Executor f3527c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3528d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public h f3529e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CaptureRequest f3530f = null;

        public b(int i10, List<i> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.f3528d = i10;
            this.f3526a = Collections.unmodifiableList(new ArrayList(list));
            this.b = stateCallback;
            this.f3527c = executor;
        }

        @Override // b0.o.c
        public h a() {
            return this.f3529e;
        }

        @Override // b0.o.c
        public CameraCaptureSession.StateCallback b() {
            return this.b;
        }

        @Override // b0.o.c
        public List<i> c() {
            return this.f3526a;
        }

        @Override // b0.o.c
        public void d(h hVar) {
            if (this.f3528d == 1) {
                throw new UnsupportedOperationException("Method not supported for high speed session types");
            }
            this.f3529e = hVar;
        }

        @Override // b0.o.c
        public Object e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Objects.equals(this.f3529e, bVar.f3529e) && this.f3528d == bVar.f3528d && this.f3526a.size() == bVar.f3526a.size()) {
                    for (int i10 = 0; i10 < this.f3526a.size(); i10++) {
                        if (!this.f3526a.get(i10).equals(bVar.f3526a.get(i10))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // b0.o.c
        public int f() {
            return this.f3528d;
        }

        @Override // b0.o.c
        public void g(CaptureRequest captureRequest) {
            this.f3530f = captureRequest;
        }

        @Override // b0.o.c
        public Executor getExecutor() {
            return this.f3527c;
        }

        public int hashCode() {
            int iHashCode = this.f3526a.hashCode() ^ 31;
            int i10 = (iHashCode << 5) - iHashCode;
            h hVar = this.f3529e;
            int iHashCode2 = (hVar == null ? 0 : hVar.hashCode()) ^ i10;
            return this.f3528d ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    public interface c {
        h a();

        CameraCaptureSession.StateCallback b();

        List<i> c();

        void d(h hVar);

        Object e();

        int f();

        void g(CaptureRequest captureRequest);

        Executor getExecutor();
    }

    public o(int i10, List<i> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f3524a = new b(i10, list, executor, stateCallback);
        } else {
            this.f3524a = new a(i10, list, executor, stateCallback);
        }
    }

    public static List<OutputConfiguration> h(List<i> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<i> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) it.next().i());
        }
        return arrayList;
    }

    public static List<i> i(List<OutputConfiguration> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<OutputConfiguration> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(i.j(it.next()));
        }
        return arrayList;
    }

    public Executor a() {
        return this.f3524a.getExecutor();
    }

    public h b() {
        return this.f3524a.a();
    }

    public List<i> c() {
        return this.f3524a.c();
    }

    public int d() {
        return this.f3524a.f();
    }

    public CameraCaptureSession.StateCallback e() {
        return this.f3524a.b();
    }

    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f3524a.equals(((o) obj).f3524a);
        }
        return false;
    }

    public void f(h hVar) {
        this.f3524a.d(hVar);
    }

    public void g(CaptureRequest captureRequest) {
        this.f3524a.g(captureRequest);
    }

    public int hashCode() {
        return this.f3524a.hashCode();
    }

    public Object j() {
        return this.f3524a.e();
    }

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SessionConfiguration f3525a;
        public final List<i> b;

        public a(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f3525a = sessionConfiguration;
            this.b = Collections.unmodifiableList(o.i(sessionConfiguration.getOutputConfigurations()));
        }

        @Override // b0.o.c
        public h a() {
            return h.b(this.f3525a.getInputConfiguration());
        }

        @Override // b0.o.c
        public CameraCaptureSession.StateCallback b() {
            return this.f3525a.getStateCallback();
        }

        @Override // b0.o.c
        public List<i> c() {
            return this.b;
        }

        @Override // b0.o.c
        public void d(h hVar) {
            this.f3525a.setInputConfiguration((InputConfiguration) hVar.a());
        }

        @Override // b0.o.c
        public Object e() {
            return this.f3525a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Objects.equals(this.f3525a, ((a) obj).f3525a);
            }
            return false;
        }

        @Override // b0.o.c
        public int f() {
            return this.f3525a.getSessionType();
        }

        @Override // b0.o.c
        public void g(CaptureRequest captureRequest) {
            this.f3525a.setSessionParameters(captureRequest);
        }

        @Override // b0.o.c
        public Executor getExecutor() {
            return this.f3525a.getExecutor();
        }

        public int hashCode() {
            return this.f3525a.hashCode();
        }

        public a(int i10, List<i> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i10, o.h(list), executor, stateCallback));
        }
    }
}
