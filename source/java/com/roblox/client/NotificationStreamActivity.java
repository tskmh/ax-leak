package com.roblox.client;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import bh.b1;
import bh.m0;
import bh.n0;
import bh.p0;
import bh.r0;
import eh.u0;
import lk.f;
import mw.j;
import org.greenrobot.eventbus.ThreadMode;
import yh.g;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class NotificationStreamActivity extends RobloxWebActivity {

    public class a implements MenuItem.OnMenuItemClickListener {
        public a() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            NotificationStreamActivity.this.n2("SETTINGS_TAG", b1.X());
            return false;
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8800a;

        static {
            int[] iArr = new int[cm.a.values().length];
            f8800a = iArr;
            try {
                iArr[cm.a.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8800a[cm.a.CLASSIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8800a[cm.a.DARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void o2(Menu menu, MenuInflater menuInflater) {
        int i10;
        menuInflater.inflate(p0.f4218d, menu);
        MenuItem menuItemFindItem = menu.findItem(n0.f4138d);
        int i11 = b.f8800a[new f().getTheme().ordinal()];
        if (i11 != 1) {
            i10 = i11 != 2 ? m0.f4125u : m0.f4124t;
        } else {
            i10 = m0.f4126v;
        }
        menuItemFindItem.setIcon(i10);
        menuItemFindItem.setOnMenuItemClickListener(new a());
    }

    @Override // com.roblox.client.RobloxWebActivity, com.roblox.client.a, lk.e.b
    public void g0(cm.a aVar) {
        Menu menu = this.U.getMenu();
        menu.clear();
        o2(menu, getMenuInflater());
        super.g0(aVar);
    }

    @Override // com.roblox.client.RobloxWebActivity
    public u0.b m2() {
        return u0.b.NOTIFICATION_STREAM_ACTIVITY;
    }

    public void n2(String str, String str2) {
        Intent intent = new Intent();
        intent.putExtra("FEATURE_EXTRA", str);
        intent.putExtra("PATH_EXTRA", str2);
        setResult(-1, intent);
        finish();
    }

    @Override // com.roblox.client.RobloxWebActivity, com.roblox.client.a, com.roblox.client.b, f4.v, e.p, k2.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        Intent intent = getIntent();
        if (intent != null) {
            intent.putExtra("URL_EXTRA", b1.y0());
            intent.putExtra("TITLE_EXTRA", getString(r0.H));
        }
        super.onCreate(bundle);
        o2(this.U.getMenu(), getMenuInflater());
    }

    @Override // com.roblox.client.RobloxWebActivity
    @j(threadMode = ThreadMode.MAIN)
    public void onNavigateToFeatureEvent(g gVar) {
        n2(gVar.f37905a, gVar.b);
    }
}
