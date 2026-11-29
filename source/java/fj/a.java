package fj;

import android.R;
import android.view.View;
import f4.v;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f16154a;

    public a(v vVar) {
        this.f16154a = vVar;
    }

    public boolean a() {
        v vVar = this.f16154a;
        if (vVar == null) {
            return false;
        }
        return ((vVar instanceof com.roblox.client.a) && ((com.roblox.client.a) vVar).N1()) ? false : true;
    }

    public int b() {
        View viewFindViewById = this.f16154a.findViewById(R.id.content);
        vk.b bVarB = vk.b.b(viewFindViewById.getRootView(), this.f16154a.getWindowManager(), viewFindViewById, ((com.roblox.client.a) this.f16154a).G1().d());
        return (bVarB.b - bVarB.f34452g) - bVarB.f34448c;
    }
}
