package ob;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.MotionEventCompat;
import backtraceio.library.services.BacktraceMetrics;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class jf implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iD = p9.b.D(parcel);
        boolean zO = false;
        int iW = 0;
        boolean zO2 = false;
        boolean zO3 = false;
        int iW2 = 0;
        int iW3 = 0;
        long jY = 0;
        long jY2 = 0;
        long jY3 = 0;
        long jY4 = 0;
        long jY5 = 0;
        long jY6 = 0;
        long jY7 = 0;
        String strH = BuildConfig.FLAVOR;
        String strH2 = strH;
        String strH3 = strH2;
        String strH4 = strH3;
        String strH5 = null;
        String strH6 = null;
        String strH7 = null;
        String strH8 = null;
        String strH9 = null;
        String strH10 = null;
        Boolean boolP = null;
        ArrayList<String> arrayListJ = null;
        String strH11 = null;
        String strH12 = null;
        int iW4 = 100;
        boolean zO4 = true;
        boolean zO5 = true;
        long jY8 = -2147483648L;
        while (parcel.dataPosition() < iD) {
            int iU = p9.b.u(parcel);
            switch (p9.b.n(iU)) {
                case 2:
                    strH5 = p9.b.h(parcel, iU);
                    break;
                case 3:
                    strH6 = p9.b.h(parcel, iU);
                    break;
                case 4:
                    strH7 = p9.b.h(parcel, iU);
                    break;
                case 5:
                    strH8 = p9.b.h(parcel, iU);
                    break;
                case 6:
                    jY = p9.b.y(parcel, iU);
                    break;
                case 7:
                    jY2 = p9.b.y(parcel, iU);
                    break;
                case 8:
                    strH9 = p9.b.h(parcel, iU);
                    break;
                case 9:
                    zO4 = p9.b.o(parcel, iU);
                    break;
                case 10:
                    zO = p9.b.o(parcel, iU);
                    break;
                case 11:
                    jY8 = p9.b.y(parcel, iU);
                    break;
                case 12:
                    strH10 = p9.b.h(parcel, iU);
                    break;
                case 13:
                case 17:
                case 19:
                case MotionEventCompat.AXIS_RUDDER /* 20 */:
                case MotionEventCompat.AXIS_DISTANCE /* 24 */:
                case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                default:
                    p9.b.C(parcel, iU);
                    break;
                case 14:
                    jY3 = p9.b.y(parcel, iU);
                    break;
                case 15:
                    iW = p9.b.w(parcel, iU);
                    break;
                case 16:
                    zO5 = p9.b.o(parcel, iU);
                    break;
                case 18:
                    zO2 = p9.b.o(parcel, iU);
                    break;
                case MotionEventCompat.AXIS_WHEEL /* 21 */:
                    boolP = p9.b.p(parcel, iU);
                    break;
                case MotionEventCompat.AXIS_GAS /* 22 */:
                    jY4 = p9.b.y(parcel, iU);
                    break;
                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                    arrayListJ = p9.b.j(parcel, iU);
                    break;
                case 25:
                    strH = p9.b.h(parcel, iU);
                    break;
                case MotionEventCompat.AXIS_SCROLL /* 26 */:
                    strH2 = p9.b.h(parcel, iU);
                    break;
                case MotionEventCompat.AXIS_RELATIVE_X /* 27 */:
                    strH11 = p9.b.h(parcel, iU);
                    break;
                case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                    zO3 = p9.b.o(parcel, iU);
                    break;
                case 29:
                    jY5 = p9.b.y(parcel, iU);
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    iW4 = p9.b.w(parcel, iU);
                    break;
                case 31:
                    strH3 = p9.b.h(parcel, iU);
                    break;
                case 32:
                    iW2 = p9.b.w(parcel, iU);
                    break;
                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                    jY6 = p9.b.y(parcel, iU);
                    break;
                case 35:
                    strH12 = p9.b.h(parcel, iU);
                    break;
                case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                    strH4 = p9.b.h(parcel, iU);
                    break;
                case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                    jY7 = p9.b.y(parcel, iU);
                    break;
                case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                    iW3 = p9.b.w(parcel, iU);
                    break;
            }
        }
        p9.b.m(parcel, iD);
        return new hf(strH5, strH6, strH7, strH8, jY, jY2, strH9, zO4, zO, jY8, strH10, jY3, iW, zO5, zO2, boolP, jY4, arrayListJ, strH, strH2, strH11, zO3, jY5, iW4, strH3, iW2, jY6, strH12, strH4, jY7, iW3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new hf[i10];
    }
}
