package z7;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class a<T> extends d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f39193a;
    public final T b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f39194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f39195d;

    public a(Integer num, T t8, e eVar, f fVar) {
        this.f39193a = num;
        if (t8 == null) {
            throw new NullPointerException("Null payload");
        }
        this.b = t8;
        if (eVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.f39194c = eVar;
        this.f39195d = fVar;
    }

    @Override // z7.d
    public Integer a() {
        return this.f39193a;
    }

    @Override // z7.d
    public T b() {
        return this.b;
    }

    @Override // z7.d
    public e c() {
        return this.f39194c;
    }

    @Override // z7.d
    public f d() {
        return this.f39195d;
    }

    public boolean equals(Object obj) {
        f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            Integer num = this.f39193a;
            if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
                if (this.b.equals(dVar.b()) && this.f39194c.equals(dVar.c()) && ((fVar = this.f39195d) != null ? fVar.equals(dVar.d()) : dVar.d() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f39193a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.f39194c.hashCode()) * 1000003;
        f fVar = this.f39195d;
        return iHashCode ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.f39193a + ", payload=" + this.b + ", priority=" + this.f39194c + ", productData=" + this.f39195d + "}";
    }
}
