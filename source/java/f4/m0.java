package f4;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class m0 implements Parcelable {
    public static final Parcelable.Creator<m0> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<String> f15464a;
    public ArrayList<String> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b[] f15465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f15467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<String> f15468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList<c> f15469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<k0.m> f15470h;

    public class a implements Parcelable.Creator<m0> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m0 createFromParcel(Parcel parcel) {
            return new m0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m0[] newArray(int i10) {
            return new m0[i10];
        }
    }

    public m0() {
        this.f15467e = null;
        this.f15468f = new ArrayList<>();
        this.f15469g = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f15464a);
        parcel.writeStringList(this.b);
        parcel.writeTypedArray(this.f15465c, i10);
        parcel.writeInt(this.f15466d);
        parcel.writeString(this.f15467e);
        parcel.writeStringList(this.f15468f);
        parcel.writeTypedList(this.f15469g);
        parcel.writeTypedList(this.f15470h);
    }

    public m0(Parcel parcel) {
        this.f15467e = null;
        this.f15468f = new ArrayList<>();
        this.f15469g = new ArrayList<>();
        this.f15464a = parcel.createStringArrayList();
        this.b = parcel.createStringArrayList();
        this.f15465c = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f15466d = parcel.readInt();
        this.f15467e = parcel.readString();
        this.f15468f = parcel.createStringArrayList();
        this.f15469g = parcel.createTypedArrayList(c.CREATOR);
        this.f15470h = parcel.createTypedArrayList(k0.m.CREATOR);
    }
}
