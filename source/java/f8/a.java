package f8;

import c8.l;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f15705e = new C0295a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f15706a;
    public final List<d> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f15707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15708d;

    /* JADX INFO: renamed from: f8.a$a, reason: collision with other inner class name */
    public static final class C0295a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f f15709a = null;
        public List<d> b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f15710c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f15711d = BuildConfig.FLAVOR;

        public C0295a a(d dVar) {
            this.b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.f15709a, Collections.unmodifiableList(this.b), this.f15710c, this.f15711d);
        }

        public C0295a c(String str) {
            this.f15711d = str;
            return this;
        }

        public C0295a d(b bVar) {
            this.f15710c = bVar;
            return this;
        }

        public C0295a e(f fVar) {
            this.f15709a = fVar;
            return this;
        }
    }

    public a(f fVar, List<d> list, b bVar, String str) {
        this.f15706a = fVar;
        this.b = list;
        this.f15707c = bVar;
        this.f15708d = str;
    }

    public static C0295a e() {
        return new C0295a();
    }

    @wf.d(tag = 4)
    public String a() {
        return this.f15708d;
    }

    @wf.d(tag = 3)
    public b b() {
        return this.f15707c;
    }

    @wf.d(tag = 2)
    public List<d> c() {
        return this.b;
    }

    @wf.d(tag = 1)
    public f d() {
        return this.f15706a;
    }

    public byte[] f() {
        return l.a(this);
    }
}
