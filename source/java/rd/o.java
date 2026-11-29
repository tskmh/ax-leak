package rd;

import java.util.Date;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class o extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f30699a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f30700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Date f30701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30702e;

    public /* synthetic */ o(Integer num, Integer num2, Integer num3, Date date, String str, n nVar) {
        this.f30699a = num;
        this.b = num2;
        this.f30700c = num3;
        this.f30701d = date;
        this.f30702e = str;
    }

    @Override // rd.e
    public final Integer a() {
        return this.b;
    }

    @Override // rd.e
    public final Integer b() {
        return this.f30700c;
    }

    @Override // rd.e
    public final String d() {
        return this.f30702e;
    }

    @Override // rd.e
    public final Date e() {
        return this.f30701d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            Integer num = this.f30699a;
            if (num != null ? num.equals(eVar.f()) : eVar.f() == null) {
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(eVar.a()) : eVar.a() == null) {
                    Integer num3 = this.f30700c;
                    if (num3 != null ? num3.equals(eVar.b()) : eVar.b() == null) {
                        Date date = this.f30701d;
                        if (date != null ? date.equals(eVar.e()) : eVar.e() == null) {
                            String str = this.f30702e;
                            if (str != null ? str.equals(eVar.d()) : eVar.d() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // rd.e
    public final Integer f() {
        return this.f30699a;
    }

    public final int hashCode() {
        Integer num = this.f30699a;
        int iHashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this.b;
        int iHashCode2 = num2 == null ? 0 : num2.hashCode();
        int i10 = iHashCode ^ 1000003;
        Integer num3 = this.f30700c;
        int iHashCode3 = ((((i10 * 1000003) ^ iHashCode2) * 1000003) ^ (num3 == null ? 0 : num3.hashCode())) * 1000003;
        Date date = this.f30701d;
        int iHashCode4 = (iHashCode3 ^ (date == null ? 0 : date.hashCode())) * 1000003;
        String str = this.f30702e;
        return iHashCode4 ^ (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AgeSignalsResult{userStatus=" + this.f30699a + ", ageLower=" + this.b + ", ageUpper=" + this.f30700c + ", mostRecentApprovalDate=" + String.valueOf(this.f30701d) + ", installId=" + this.f30702e + "}";
    }
}
