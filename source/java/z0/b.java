package z0;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f38853a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f38855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Size f38856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f38857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f38858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f38859h;

    public b(UUID uuid, int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        if (uuid == null) {
            throw new NullPointerException("Null getUuid");
        }
        this.f38853a = uuid;
        this.b = i10;
        this.f38854c = i11;
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f38855d = rect;
        if (size == null) {
            throw new NullPointerException("Null getSize");
        }
        this.f38856e = size;
        this.f38857f = i12;
        this.f38858g = z10;
        this.f38859h = z11;
    }

    @Override // z0.f
    public Rect a() {
        return this.f38855d;
    }

    @Override // z0.f
    public int b() {
        return this.f38854c;
    }

    @Override // z0.f
    public int c() {
        return this.f38857f;
    }

    @Override // z0.f
    public Size d() {
        return this.f38856e;
    }

    @Override // z0.f
    public int e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f38853a.equals(fVar.f()) && this.b == fVar.e() && this.f38854c == fVar.b() && this.f38855d.equals(fVar.a()) && this.f38856e.equals(fVar.d()) && this.f38857f == fVar.c() && this.f38858g == fVar.g() && this.f38859h == fVar.k()) {
                return true;
            }
        }
        return false;
    }

    @Override // z0.f
    public UUID f() {
        return this.f38853a;
    }

    @Override // z0.f
    public boolean g() {
        return this.f38858g;
    }

    public int hashCode() {
        return ((((((((((((((this.f38853a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.f38854c) * 1000003) ^ this.f38855d.hashCode()) * 1000003) ^ this.f38856e.hashCode()) * 1000003) ^ this.f38857f) * 1000003) ^ (this.f38858g ? 1231 : 1237)) * 1000003) ^ (this.f38859h ? 1231 : 1237);
    }

    @Override // z0.f
    public boolean k() {
        return this.f38859h;
    }

    public String toString() {
        return "OutConfig{getUuid=" + this.f38853a + ", getTargets=" + this.b + ", getFormat=" + this.f38854c + ", getCropRect=" + this.f38855d + ", getSize=" + this.f38856e + ", getRotationDegrees=" + this.f38857f + ", isMirroring=" + this.f38858g + ", shouldRespectInputCropRect=" + this.f38859h + "}";
    }
}
