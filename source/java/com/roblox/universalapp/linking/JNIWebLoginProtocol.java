package com.roblox.universalapp.linking;

import android.content.Context;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class JNIWebLoginProtocol {
    public static native void init(Context context);

    public static native boolean maybeHandleColdStartProtocolLaunch(String str);
}
