package f4;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class q0 implements Parcelable {
    public static final Parcelable.Creator<q0> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15565a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f15570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f15571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f15572i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f15573j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f15574k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f15575l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f15576m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f15577n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f15578o;

    public class a implements Parcelable.Creator<q0> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public q0 createFromParcel(Parcel parcel) {
            return new q0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q0[] newArray(int i10) {
            return new q0[i10];
        }
    }

    public q0(q qVar) {
        this.f15565a = qVar.getClass().getName();
        this.b = qVar.f15510f;
        this.f15566c = qVar.f15520p;
        this.f15567d = qVar.f15522r;
        this.f15568e = qVar.f15530z;
        this.f15569f = qVar.A;
        this.f15570g = qVar.B;
        this.f15571h = qVar.E;
        this.f15572i = qVar.f15517m;
        this.f15573j = qVar.D;
        this.f15574k = qVar.C;
        this.f15575l = qVar.U.ordinal();
        this.f15576m = qVar.f15513i;
        this.f15577n = qVar.f15514j;
        this.f15578o = qVar.M;
    }

    @NonNull
    public q a(@NonNull z zVar, @NonNull ClassLoader classLoader) {
        q qVarA = zVar.a(classLoader, this.f15565a);
        qVarA.f15510f = this.b;
        qVarA.f15520p = this.f15566c;
        qVarA.f15522r = this.f15567d;
        qVarA.f15523s = true;
        qVarA.f15530z = this.f15568e;
        qVarA.A = this.f15569f;
        qVarA.B = this.f15570g;
        qVarA.E = this.f15571h;
        qVarA.f15517m = this.f15572i;
        qVarA.D = this.f15573j;
        qVarA.C = this.f15574k;
        qVarA.U = androidx.lifecycle.l.b.values()[this.f15575l];
        qVarA.f15513i = this.f15576m;
        qVarA.f15514j = this.f15577n;
        qVarA.M = this.f15578o;
        return qVarA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f15565a);
        sb2.append(" (");
        sb2.append(this.b);
        sb2.append(")}:");
        if (this.f15566c) {
            sb2.append(" fromLayout");
        }
        if (this.f15567d) {
            sb2.append(" dynamicContainer");
        }
        if (this.f15569f != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f15569f));
        }
        String str = this.f15570g;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f15570g);
        }
        if (this.f15571h) {
            sb2.append(" retainInstance");
        }
        if (this.f15572i) {
            sb2.append(" removing");
        }
        if (this.f15573j) {
            sb2.append(" detached");
        }
        if (this.f15574k) {
            sb2.append(" hidden");
        }
        if (this.f15576m != null) {
            sb2.append(" targetWho=");
            sb2.append(this.f15576m);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f15577n);
        }
        if (this.f15578o) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15565a);
        parcel.writeString(this.b);
        parcel.writeInt(this.f15566c ? 1 : 0);
        parcel.writeInt(this.f15567d ? 1 : 0);
        parcel.writeInt(this.f15568e);
        parcel.writeInt(this.f15569f);
        parcel.writeString(this.f15570g);
        parcel.writeInt(this.f15571h ? 1 : 0);
        parcel.writeInt(this.f15572i ? 1 : 0);
        parcel.writeInt(this.f15573j ? 1 : 0);
        parcel.writeInt(this.f15574k ? 1 : 0);
        parcel.writeInt(this.f15575l);
        parcel.writeString(this.f15576m);
        parcel.writeInt(this.f15577n);
        parcel.writeInt(this.f15578o ? 1 : 0);
    }

    public q0(Parcel parcel) {
        this.f15565a = parcel.readString();
        this.b = parcel.readString();
        this.f15566c = parcel.readInt() != 0;
        this.f15567d = parcel.readInt() != 0;
        this.f15568e = parcel.readInt();
        this.f15569f = parcel.readInt();
        this.f15570g = parcel.readString();
        this.f15571h = parcel.readInt() != 0;
        this.f15572i = parcel.readInt() != 0;
        this.f15573j = parcel.readInt() != 0;
        this.f15574k = parcel.readInt() != 0;
        this.f15575l = parcel.readInt();
        this.f15576m = parcel.readString();
        this.f15577n = parcel.readInt();
        this.f15578o = parcel.readInt() != 0;
    }
}
