package com.appsflyer.internal;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class AFd1oSDK {

    @NonNull
    final String AFKeystoreWrapper;

    @NonNull
    public final Map<String, String> AFLogger;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final String f5800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f5801e;
    public boolean force;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f5802i;
    final boolean registerClient;
    public final byte[] unregisterClient;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5803v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5804w;

    public AFd1oSDK(@NonNull String str, byte[] bArr, @NonNull String str2, @NonNull Map<String, String> map, boolean z10) {
        this(str, bArr, str2, map, z10, (byte) 0);
    }

    private AFd1oSDK(@NonNull String str, byte[] bArr, @NonNull String str2, @NonNull Map<String, String> map, boolean z10, byte b) {
        this.f5802i = true;
        this.force = false;
        this.f5804w = true;
        this.f5803v = -1;
        this.f5800d = str;
        this.unregisterClient = bArr;
        this.AFKeystoreWrapper = str2;
        this.AFLogger = map;
        this.registerClient = z10;
        this.f5801e = true;
    }

    public AFd1oSDK(@NonNull String str, @NonNull String str2) {
        this(str, null, str2, new HashMap(), false);
    }
}
