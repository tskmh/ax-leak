package com.roblox.client;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import bh.t;
import bh.z;
import bi.h;
import com.roblox.client.startup.ActivitySplash;
import com.roblox.client.startup.MainGameActivity;
import com.roblox.client.startup.StartedForEnum;
import com.roblox.protocols.externalidentity.ExternalIdentityHandler;
import com.roblox.universalapp.linking.JNIBaseUrlProtocol;
import com.roblox.universalapp.linking.JNIWebLoginProtocol;
import ik.s2;
import ok.q;
import ym.g;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class ActivityProtocolLaunch extends a {
    public static boolean k2(String str) {
        for (String str2 : h.a().r2().split(",")) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public final void i2(String str, boolean z10) {
        if (z10 && h.a().R1() && j2(str) && ExternalIdentityHandler.onAppleRedirectReceived(str)) {
            ExternalIdentityHandler.bringHostToFront(this);
        } else {
            q.h("rbx.externallaunch", "Pioneer app: bringing the app to the foreground instead of opening the link");
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(270532608);
                startActivity(launchIntentForPackage);
            }
        }
        finish();
    }

    public final boolean j2(String str) {
        if (str == null) {
            return false;
        }
        Uri uri = Uri.parse(str);
        return "single-sign-on".equals(uri.getHost()) && "/login".equals(uri.getPath()) && "Apple".equals(uri.getQueryParameter("idp_name"));
    }

    public void l2() {
        startActivity(z.h().i(this));
    }

    @Override // com.roblox.client.a, com.roblox.client.b, f4.v, e.p, k2.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        t.a(intent);
        Uri data = intent.getData();
        if (data != null && "AndroidSearch".equals(data.getQueryParameter("joinAttemptOrigin"))) {
            com.roblox.client.ossearch.a.c(data.toString());
        }
        boolean zM = com.roblox.client.startup.a.m();
        String dataString = intent.getDataString();
        if (s2.b()) {
            i2(dataString, zM);
            return;
        }
        String str = zM ? "android_warm_intent" : "android_cold_intent";
        if (h.a().h1()) {
            g.G().j(dataString, str, false);
        } else {
            g.G().h(dataString, str, false);
        }
        if (zM && h.a().R1() && j2(dataString) && ExternalIdentityHandler.onAppleRedirectReceived(dataString)) {
            ExternalIdentityHandler.bringHostToFront(this);
            finish();
            return;
        }
        if (h.a().P1()) {
            q.h("rbx.externallaunch", "GameActivity = ON. Start new GameActivity to handle intent...");
            g.G().D(intent);
            if (!zM) {
                z.h().d().h(intent);
            }
            startActivity(MainGameActivity.i2(this, StartedForEnum.PROTOCOL_LAUNCH));
            finish();
            return;
        }
        if (zM) {
            q.h("rbx.externallaunch", "onCreate() activity on existing stack - checking to launch data");
            l2();
            g.G().m(dataString);
            if (!h.a().E2() || !k2(dataString)) {
                z.h().f().g(true);
            }
        } else {
            q.h("rbx.externallaunch", "onCreate() activity is root - starting splash (regular start-up flow)");
            if (JNIBaseUrlProtocol.maybeHandleColdStartProtocolLaunch(dataString)) {
                q.b("rbx.externallaunch", "Base URL is switched for cold launch, cancel flag fetching for prefetch() and restart it.");
                com.roblox.client.startup.a.z(getApplicationContext());
            }
            JNIWebLoginProtocol.maybeHandleColdStartProtocolLaunch(dataString);
            startActivity(ActivitySplash.o2(this, StartedForEnum.PROTOCOL_LAUNCH));
            g.G().D(intent);
            z.h().d().h(intent);
        }
        finish();
    }
}
