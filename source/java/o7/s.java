package o7;

import android.graphics.Paint;
import g7.h0;
import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class s implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26938a;
    public final n7.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<n7.b> f26939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n7.a f26940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n7.d f26941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n7.b f26942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f26943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f26944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f26945i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f26946j;

    public enum a {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap b() {
            int iOrdinal = ordinal();
            if (iOrdinal != 0) {
                return iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    public enum b {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join b() {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                return Paint.Join.MITER;
            }
            if (iOrdinal == 1) {
                return Paint.Join.ROUND;
            }
            if (iOrdinal != 2) {
                return null;
            }
            return Paint.Join.BEVEL;
        }
    }

    public s(String str, n7.b bVar, List<n7.b> list, n7.a aVar, n7.d dVar, n7.b bVar2, a aVar2, b bVar3, float f10, boolean z10) {
        this.f26938a = str;
        this.b = bVar;
        this.f26939c = list;
        this.f26940d = aVar;
        this.f26941e = dVar;
        this.f26942f = bVar2;
        this.f26943g = aVar2;
        this.f26944h = bVar3;
        this.f26945i = f10;
        this.f26946j = z10;
    }

    @Override // o7.c
    public i7.c a(h0 h0Var, g7.i iVar, p7.b bVar) {
        return new i7.t(h0Var, bVar, this);
    }

    public a b() {
        return this.f26943g;
    }

    public n7.a c() {
        return this.f26940d;
    }

    public n7.b d() {
        return this.b;
    }

    public b e() {
        return this.f26944h;
    }

    public List<n7.b> f() {
        return this.f26939c;
    }

    public float g() {
        return this.f26945i;
    }

    public String h() {
        return this.f26938a;
    }

    public n7.d i() {
        return this.f26941e;
    }

    public n7.b j() {
        return this.f26942f;
    }

    public boolean k() {
        return this.f26946j;
    }
}
