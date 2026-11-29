package ob;

import java.util.Objects;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class se {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27840a;
    public long b;

    public /* synthetic */ se(ve veVar, String str, byte[] bArr) {
        this(veVar, str);
    }

    public se(ve veVar, String str) {
        Objects.requireNonNull(veVar);
        this.f27840a = str;
        this.b = veVar.e().b();
    }

    public /* synthetic */ se(ve veVar, byte[] bArr) {
        this(veVar, veVar.N0().l0());
    }
}
