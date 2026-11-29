package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f8275a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8280g;

    public class a implements Parcelable.Creator<e> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public e(int i10, int i11, int i12, int i13) {
        this.f8277d = i10;
        this.f8278e = i11;
        this.f8279f = i12;
        this.f8276c = i13;
        this.f8280g = g(i10);
        this.f8275a = new b(59);
        this.b = new b(i13 == 1 ? 23 : 12);
    }

    public static String a(Resources resources, CharSequence charSequence) {
        return f(resources, charSequence, "%02d");
    }

    public static String f(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static int g(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f8277d == eVar.f8277d && this.f8278e == eVar.f8278e && this.f8276c == eVar.f8276c && this.f8279f == eVar.f8279f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8276c), Integer.valueOf(this.f8277d), Integer.valueOf(this.f8278e), Integer.valueOf(this.f8279f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f8277d);
        parcel.writeInt(this.f8278e);
        parcel.writeInt(this.f8279f);
        parcel.writeInt(this.f8276c);
    }

    public e(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
