package ob;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class ke implements d6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f27556a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ve f27557c;

    public ke(ve veVar, String str, List list) {
        this.f27556a = str;
        this.b = list;
        Objects.requireNonNull(veVar);
        this.f27557c = veVar;
    }

    @Override // ob.d6
    public final void a(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        this.f27557c.A(true, i10, th2, bArr, this.f27556a, this.b);
    }
}
