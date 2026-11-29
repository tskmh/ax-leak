package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import r5.a;

/* JADX WARN: Classes with same name are omitted, all sources:
  /workspace/apk_analysis/extracted/classes.dex
  /workspace/apk_analysis/extracted/classes4.dex
 */
/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f1594a = aVar.p(iconCompat.f1594a, 1);
        iconCompat.f1595c = aVar.j(iconCompat.f1595c, 2);
        iconCompat.f1596d = aVar.r(iconCompat.f1596d, 3);
        iconCompat.f1597e = aVar.p(iconCompat.f1597e, 4);
        iconCompat.f1598f = aVar.p(iconCompat.f1598f, 5);
        iconCompat.f1599g = (ColorStateList) aVar.r(iconCompat.f1599g, 6);
        iconCompat.f1601i = aVar.t(iconCompat.f1601i, 7);
        iconCompat.f1602j = aVar.t(iconCompat.f1602j, 8);
        iconCompat.l();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.m(aVar.f());
        int i10 = iconCompat.f1594a;
        if (-1 != i10) {
            aVar.F(i10, 1);
        }
        byte[] bArr = iconCompat.f1595c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f1596d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i11 = iconCompat.f1597e;
        if (i11 != 0) {
            aVar.F(i11, 4);
        }
        int i12 = iconCompat.f1598f;
        if (i12 != 0) {
            aVar.F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f1599g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f1601i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f1602j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
