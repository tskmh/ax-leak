package r5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f30583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f30584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f30586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f30587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f30588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f30589j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f30590k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), BuildConfig.FLAVOR, new w1.a(), new w1.a(), new w1.a());
    }

    @Override // r5.a
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f30584e.writeInt(-1);
        } else {
            this.f30584e.writeInt(bArr.length);
            this.f30584e.writeByteArray(bArr);
        }
    }

    @Override // r5.a
    public void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f30584e, 0);
    }

    @Override // r5.a
    public void E(int i10) {
        this.f30584e.writeInt(i10);
    }

    @Override // r5.a
    public void G(Parcelable parcelable) {
        this.f30584e.writeParcelable(parcelable, 0);
    }

    @Override // r5.a
    public void I(String str) {
        this.f30584e.writeString(str);
    }

    @Override // r5.a
    public void a() {
        int i10 = this.f30588i;
        if (i10 >= 0) {
            int i11 = this.f30583d.get(i10);
            int iDataPosition = this.f30584e.dataPosition();
            this.f30584e.setDataPosition(i11);
            this.f30584e.writeInt(iDataPosition - i11);
            this.f30584e.setDataPosition(iDataPosition);
        }
    }

    @Override // r5.a
    public a b() {
        Parcel parcel = this.f30584e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f30589j;
        if (i10 == this.f30585f) {
            i10 = this.f30586g;
        }
        return new b(parcel, iDataPosition, i10, this.f30587h + "  ", this.f30581a, this.b, this.f30582c);
    }

    @Override // r5.a
    public boolean g() {
        return this.f30584e.readInt() != 0;
    }

    @Override // r5.a
    public byte[] i() {
        int i10 = this.f30584e.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        this.f30584e.readByteArray(bArr);
        return bArr;
    }

    @Override // r5.a
    public CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f30584e);
    }

    @Override // r5.a
    public boolean m(int i10) {
        while (this.f30589j < this.f30586g) {
            int i11 = this.f30590k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f30584e.setDataPosition(this.f30589j);
            int i12 = this.f30584e.readInt();
            this.f30590k = this.f30584e.readInt();
            this.f30589j += i12;
        }
        return this.f30590k == i10;
    }

    @Override // r5.a
    public int o() {
        return this.f30584e.readInt();
    }

    @Override // r5.a
    public <T extends Parcelable> T q() {
        return (T) this.f30584e.readParcelable(getClass().getClassLoader());
    }

    @Override // r5.a
    public String s() {
        return this.f30584e.readString();
    }

    @Override // r5.a
    public void w(int i10) {
        a();
        this.f30588i = i10;
        this.f30583d.put(i10, this.f30584e.dataPosition());
        E(0);
        E(i10);
    }

    @Override // r5.a
    public void y(boolean z10) {
        this.f30584e.writeInt(z10 ? 1 : 0);
    }

    public b(Parcel parcel, int i10, int i11, String str, w1.a<String, Method> aVar, w1.a<String, Method> aVar2, w1.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f30583d = new SparseIntArray();
        this.f30588i = -1;
        this.f30590k = -1;
        this.f30584e = parcel;
        this.f30585f = i10;
        this.f30586g = i11;
        this.f30589j = i10;
        this.f30587h = str;
    }
}
