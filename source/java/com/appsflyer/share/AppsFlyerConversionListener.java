package com.appsflyer.share;

import java.util.Map;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public interface AppsFlyerConversionListener {
    void onConversionDataFail(String str);

    void onConversionDataSuccess(Map<String, Object> map);
}
