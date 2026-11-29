package ob;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class le implements d6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f27601a;
    public final /* synthetic */ ye b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ve f27602c;

    public le(ve veVar, String str, ye yeVar) {
        this.f27601a = str;
        this.b = yeVar;
        Objects.requireNonNull(veVar);
        this.f27602c = veVar;
    }

    @Override // ob.d6
    public final void a(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        this.f27602c.v(this.f27601a, i10, th2, bArr, this.b);
    }
}
