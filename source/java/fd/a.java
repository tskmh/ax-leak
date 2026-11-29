package fd;

import android.graphics.Typeface;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f15934a;
    public final InterfaceC0296a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15935c;

    /* JADX INFO: renamed from: fd.a$a, reason: collision with other inner class name */
    public interface InterfaceC0296a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0296a interfaceC0296a, Typeface typeface) {
        this.f15934a = typeface;
        this.b = interfaceC0296a;
    }

    @Override // fd.f
    public void a(int i10) {
        d(this.f15934a);
    }

    @Override // fd.f
    public void b(Typeface typeface, boolean z10) {
        d(typeface);
    }

    public void c() {
        this.f15935c = true;
    }

    public final void d(Typeface typeface) {
        if (this.f15935c) {
            return;
        }
        this.b.a(typeface);
    }
}
