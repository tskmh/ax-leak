package ao;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public class a {
    public int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f3057a = new StringBuilder();

    public void a(CharSequence charSequence) {
        if (this.b != 0) {
            this.f3057a.append('\n');
        }
        this.f3057a.append(charSequence);
        this.b++;
    }

    public String b() {
        return this.f3057a.toString();
    }
}
