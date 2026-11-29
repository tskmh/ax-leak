package pk;

import android.content.Context;
import android.text.style.ClickableSpan;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public abstract class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f29215a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f29216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29218e;

    public a(String str, Context context, String str2, int i10, int i11) {
        this.b = context;
        this.f29215a = str;
        this.f29216c = str2;
        this.f29217d = i10;
        this.f29218e = i11;
    }

    public String a() {
        return this.f29216c;
    }

    public int b() {
        return this.f29218e;
    }

    public int c() {
        return this.f29217d;
    }
}
