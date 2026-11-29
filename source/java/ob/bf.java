package ob;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class bf extends p9.a {
    public static final Parcelable.Creator<bf> CREATOR = new cf();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f27160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f27161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f27162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f27163j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f27164k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Double f27165l;

    public bf(int i10, String str, long j10, Long l10, Float f10, String str2, String str3, Double d10) {
        this.f27159f = i10;
        this.f27160g = str;
        this.f27161h = j10;
        this.f27162i = l10;
        this.f27165l = i10 == 1 ? f10 != null ? Double.valueOf(f10.doubleValue()) : null : d10;
        this.f27163j = str2;
        this.f27164k = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        cf.a(this, parcel, i10);
    }

    public final Object zza() {
        Long l10 = this.f27162i;
        if (l10 != null) {
            return l10;
        }
        Double d10 = this.f27165l;
        if (d10 != null) {
            return d10;
        }
        String str = this.f27163j;
        if (str != null) {
            return str;
        }
        return null;
    }

    public bf(df dfVar) {
        this(dfVar.f27235c, dfVar.f27236d, dfVar.f27237e, dfVar.b);
    }

    public bf(String str, long j10, Object obj, String str2) {
        o9.s.f(str);
        this.f27159f = 2;
        this.f27160g = str;
        this.f27161h = j10;
        this.f27164k = str2;
        if (obj == null) {
            this.f27162i = null;
            this.f27165l = null;
            this.f27163j = null;
            return;
        }
        if (obj instanceof Long) {
            this.f27162i = (Long) obj;
            this.f27165l = null;
            this.f27163j = null;
        } else if (obj instanceof String) {
            this.f27162i = null;
            this.f27165l = null;
            this.f27163j = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f27162i = null;
                this.f27165l = (Double) obj;
                this.f27163j = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
