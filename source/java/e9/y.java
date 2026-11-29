package e9;

import android.os.Bundle;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class y implements n4.a.InterfaceC0492a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SignInHubActivity f13293a;

    public /* synthetic */ y(SignInHubActivity signInHubActivity, x xVar) {
        this.f13293a = signInHubActivity;
    }

    @Override // n4.a.InterfaceC0492a
    public final /* bridge */ /* synthetic */ void a(o4.b bVar, Object obj) {
        SignInHubActivity signInHubActivity = this.f13293a;
        signInHubActivity.setResult(signInHubActivity.F, signInHubActivity.G);
        this.f13293a.finish();
    }

    @Override // n4.a.InterfaceC0492a
    public final o4.b b(int i10, Bundle bundle) {
        return new g(this.f13293a, l9.h.b());
    }

    @Override // n4.a.InterfaceC0492a
    public final void c(o4.b bVar) {
    }
}
