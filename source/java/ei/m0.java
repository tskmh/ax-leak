package ei;

import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13786a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f13787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f13790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f13791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f13792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f13793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f13794j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f13795k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f13796l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f13797m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f13798n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f13799o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f13800p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f13801q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f13802r;

    public m0(Bundle bundle) {
        this.f13786a = 0;
        this.b = 0L;
        this.f13787c = 0L;
        this.f13788d = BuildConfig.FLAVOR;
        this.f13789e = BuildConfig.FLAVOR;
        this.f13790f = BuildConfig.FLAVOR;
        this.f13791g = 0L;
        this.f13792h = BuildConfig.FLAVOR;
        this.f13793i = BuildConfig.FLAVOR;
        this.f13794j = BuildConfig.FLAVOR;
        this.f13795k = BuildConfig.FLAVOR;
        this.f13796l = BuildConfig.FLAVOR;
        this.f13797m = BuildConfig.FLAVOR;
        this.f13798n = BuildConfig.FLAVOR;
        this.f13799o = BuildConfig.FLAVOR;
        this.f13800p = BuildConfig.FLAVOR;
        this.f13801q = 0L;
        this.f13802r = BuildConfig.FLAVOR;
        this.f13787c = bundle.getLong("roblox_placeId", 0L);
        this.f13788d = bundle.getString("roblox_accessCode");
        this.f13789e = bundle.getString("roblox_linkCode");
        this.f13790f = bundle.getString("roblox_gameId");
        this.b = bundle.getLong("roblox_userId", 0L);
        this.f13791g = bundle.getLong("roblox_conversationId", 0L);
        this.f13792h = bundle.getString("roblox_reservedServerAccessCode");
        this.f13793i = bundle.getString("roblox_callId");
        this.f13786a = bundle.getInt("roblox_joinRequestType", -1);
        this.f13794j = bundle.getString("roblox_referralPage");
        this.f13795k = bundle.getString("roblox_launchData");
        this.f13798n = bundle.getString("roblox_joinAttemptId");
        this.f13799o = bundle.getString("roblox_joinAttemptOrigin");
        this.f13800p = bundle.getString("roblox_isoContext");
        if (bi.h.a().d3()) {
            this.f13801q = bundle.getLong("roblox_referredByPlayerId", 0L);
        }
        this.f13796l = bundle.getString("roblox_gameJoinContext");
        this.f13797m = bundle.getString("roblox_event_id");
        this.f13802r = bundle.getString("game_id_to_exclude");
    }
}
