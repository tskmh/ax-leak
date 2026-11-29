package f4;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f15311a;
    public final ArrayList<String> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f15312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f15313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f15315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f15316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f15317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f15318i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f15319j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence f15320k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList<String> f15321l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<String> f15322m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f15323n;

    public class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public b(f4.a aVar) {
        int size = aVar.f15592c.size();
        this.f15311a = new int[size * 6];
        if (!aVar.f15598i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.b = new ArrayList<>(size);
        this.f15312c = new int[size];
        this.f15313d = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            t0.a aVar2 = aVar.f15592c.get(i11);
            int i12 = i10 + 1;
            this.f15311a[i10] = aVar2.f15609a;
            ArrayList<String> arrayList = this.b;
            q qVar = aVar2.b;
            arrayList.add(qVar != null ? qVar.f15510f : null);
            int[] iArr = this.f15311a;
            iArr[i12] = aVar2.f15610c ? 1 : 0;
            iArr[i10 + 2] = aVar2.f15611d;
            iArr[i10 + 3] = aVar2.f15612e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar2.f15613f;
            i10 += 6;
            iArr[i13] = aVar2.f15614g;
            this.f15312c[i11] = aVar2.f15615h.ordinal();
            this.f15313d[i11] = aVar2.f15616i.ordinal();
        }
        this.f15314e = aVar.f15597h;
        this.f15315f = aVar.f15600k;
        this.f15316g = aVar.f15304v;
        this.f15317h = aVar.f15601l;
        this.f15318i = aVar.f15602m;
        this.f15319j = aVar.f15603n;
        this.f15320k = aVar.f15604o;
        this.f15321l = aVar.f15605p;
        this.f15322m = aVar.f15606q;
        this.f15323n = aVar.f15607r;
    }

    public final void a(@NonNull f4.a aVar) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.f15311a.length) {
                aVar.f15597h = this.f15314e;
                aVar.f15600k = this.f15315f;
                aVar.f15598i = true;
                aVar.f15601l = this.f15317h;
                aVar.f15602m = this.f15318i;
                aVar.f15603n = this.f15319j;
                aVar.f15604o = this.f15320k;
                aVar.f15605p = this.f15321l;
                aVar.f15606q = this.f15322m;
                aVar.f15607r = this.f15323n;
                return;
            }
            t0.a aVar2 = new t0.a();
            int i12 = i10 + 1;
            aVar2.f15609a = this.f15311a[i10];
            if (k0.N0(2)) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i11 + " base fragment #" + this.f15311a[i12]);
            }
            aVar2.f15615h = androidx.lifecycle.l.b.values()[this.f15312c[i11]];
            aVar2.f15616i = androidx.lifecycle.l.b.values()[this.f15313d[i11]];
            int[] iArr = this.f15311a;
            int i13 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar2.f15610c = z10;
            int i14 = iArr[i13];
            aVar2.f15611d = i14;
            int i15 = iArr[i10 + 3];
            aVar2.f15612e = i15;
            int i16 = i10 + 5;
            int i17 = iArr[i10 + 4];
            aVar2.f15613f = i17;
            i10 += 6;
            int i18 = iArr[i16];
            aVar2.f15614g = i18;
            aVar.f15593d = i14;
            aVar.f15594e = i15;
            aVar.f15595f = i17;
            aVar.f15596g = i18;
            aVar.e(aVar2);
            i11++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public f4.a f(@NonNull k0 k0Var) {
        f4.a aVar = new f4.a(k0Var);
        a(aVar);
        aVar.f15304v = this.f15316g;
        for (int i10 = 0; i10 < this.b.size(); i10++) {
            String str = this.b.get(i10);
            if (str != null) {
                aVar.f15592c.get(i10).b = k0Var.k0(str);
            }
        }
        aVar.u(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f15311a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.f15312c);
        parcel.writeIntArray(this.f15313d);
        parcel.writeInt(this.f15314e);
        parcel.writeString(this.f15315f);
        parcel.writeInt(this.f15316g);
        parcel.writeInt(this.f15317h);
        TextUtils.writeToParcel(this.f15318i, parcel, 0);
        parcel.writeInt(this.f15319j);
        TextUtils.writeToParcel(this.f15320k, parcel, 0);
        parcel.writeStringList(this.f15321l);
        parcel.writeStringList(this.f15322m);
        parcel.writeInt(this.f15323n ? 1 : 0);
    }

    public b(Parcel parcel) {
        this.f15311a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.f15312c = parcel.createIntArray();
        this.f15313d = parcel.createIntArray();
        this.f15314e = parcel.readInt();
        this.f15315f = parcel.readString();
        this.f15316g = parcel.readInt();
        this.f15317h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f15318i = (CharSequence) creator.createFromParcel(parcel);
        this.f15319j = parcel.readInt();
        this.f15320k = (CharSequence) creator.createFromParcel(parcel);
        this.f15321l = parcel.createStringArrayList();
        this.f15322m = parcel.createStringArrayList();
        this.f15323n = parcel.readInt() != 0;
    }
}
