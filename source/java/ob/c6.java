package ob;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public final class c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f27178a;

    @NonNull
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f27179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Bundle f27180d;

    public c6(@NonNull String str, @NonNull String str2, Bundle bundle, long j10) {
        this.f27178a = str;
        this.b = str2;
        this.f27180d = bundle;
        this.f27179c = j10;
    }

    public static c6 a(i0 i0Var) {
        return new c6(i0Var.f27489f, i0Var.f27491h, i0Var.f27490g.D3(), i0Var.f27492i);
    }

    public final i0 b() {
        return new i0(this.f27178a, new g0(new Bundle(this.f27180d)), this.b, this.f27179c);
    }

    public final String toString() {
        String str = this.b;
        String string = this.f27180d.toString();
        int length = String.valueOf(str).length();
        String str2 = this.f27178a;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
        sb2.append("origin=");
        sb2.append(str);
        sb2.append(",name=");
        sb2.append(str2);
        sb2.append(",params=");
        sb2.append(string);
        return sb2.toString();
    }
}
