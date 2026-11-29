package mo;

import android.content.Context;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class s implements wt.d<r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wt.i<Context> f23459a;

    public s(wt.i<Context> iVar) {
        this.f23459a = iVar;
    }

    public static s a(wt.i<Context> iVar) {
        return new s(iVar);
    }

    public static r c(Context context) {
        return new r(context);
    }

    @Override // yt.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c(this.f23459a.get());
    }
}
