package ek;

import com.roblox.engine.jni.NativeSettingsInterface;
import ok.t;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class c {
    public static boolean a() {
        return b() || t.k();
    }

    public static boolean b() {
        return NativeSettingsInterface.nativeIsLuaLoginEnabled();
    }
}
