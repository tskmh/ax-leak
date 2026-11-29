package com.roblox.client;

import android.util.Log;
import androidx.annotation.Keep;
import bh.b1;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class JNIBaseUrlSetter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8797a = "JNIBaseUrlSetter";

    @Keep
    public static void setBaseUrl(String str) {
        Log.d(f8797a, "setBaseUrl(" + str + ")");
        b1.K0(str);
    }
}
