package com.google.android.gms.internal.measurement;

import androidx.core.view.MotionEventCompat;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public enum o7 implements ob {
    CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN(0),
    CLIENT_UPLOAD_ELIGIBLE(1),
    MEASUREMENT_SERVICE_NOT_ENABLED(2),
    ANDROID_TOO_OLD(3),
    NON_PLAY_MODE(4),
    SDK_TOO_OLD(5),
    MISSING_JOB_SCHEDULER(6),
    NOT_ENABLED_IN_MANIFEST(7),
    CLIENT_FLAG_OFF(8),
    SERVICE_FLAG_OFF(20),
    PINNED_TO_SERVICE_UPLOAD(21),
    MISSING_SGTM_SERVER_URL(22);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6765a;

    o7(int i10) {
        this.f6765a = i10;
    }

    public static o7 a(int i10) {
        switch (i10) {
            case 0:
                return CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN;
            case 1:
                return CLIENT_UPLOAD_ELIGIBLE;
            case 2:
                return MEASUREMENT_SERVICE_NOT_ENABLED;
            case 3:
                return ANDROID_TOO_OLD;
            case 4:
                return NON_PLAY_MODE;
            case 5:
                return SDK_TOO_OLD;
            case 6:
                return MISSING_JOB_SCHEDULER;
            case 7:
                return NOT_ENABLED_IN_MANIFEST;
            case 8:
                return CLIENT_FLAG_OFF;
            default:
                switch (i10) {
                    case MotionEventCompat.AXIS_RUDDER /* 20 */:
                        return SERVICE_FLAG_OFF;
                    case MotionEventCompat.AXIS_WHEEL /* 21 */:
                        return PINNED_TO_SERVICE_UPLOAD;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        return MISSING_SGTM_SERVER_URL;
                    default:
                        return null;
                }
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f6765a);
    }

    @Override // com.google.android.gms.internal.measurement.ob
    public final int zza() {
        return this.f6765a;
    }
}
