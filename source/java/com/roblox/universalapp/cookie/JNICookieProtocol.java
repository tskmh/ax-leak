package com.roblox.universalapp.cookie;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class JNICookieProtocol {

    @Keep
    public interface OnSetCookieHandler {
        void onSetCookie(String[] strArr, String str);
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final JNICookieProtocol f9843a = new JNICookieProtocol();
    }

    public static JNICookieProtocol a() {
        return a.f9843a;
    }

    public native void updateOnSetCookieHandler(OnSetCookieHandler onSetCookieHandler);
}
