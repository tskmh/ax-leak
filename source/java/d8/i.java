package d8;

import android.content.Context;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12008a;
    public final m8.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m8.a f12009c;

    public i(Context context, m8.a aVar, m8.a aVar2) {
        this.f12008a = context;
        this.b = aVar;
        this.f12009c = aVar2;
    }

    public h a(String str) {
        return h.a(this.f12008a, this.b, this.f12009c, str);
    }
}
