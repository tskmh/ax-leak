package wf;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class i implements tf.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f35801a = false;
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public tf.d f35802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f35803d;

    public i(f fVar) {
        this.f35803d = fVar;
    }

    public final void a() {
        if (this.f35801a) {
            throw new tf.c("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f35801a = true;
    }

    @Override // tf.h
    @NonNull
    public tf.h add(String str) {
        a();
        this.f35803d.d(this.f35802c, str, this.b);
        return this;
    }

    public void b(tf.d dVar, boolean z10) {
        this.f35801a = false;
        this.f35802c = dVar;
        this.b = z10;
    }

    @Override // tf.h
    @NonNull
    public tf.h add(boolean z10) {
        a();
        this.f35803d.i(this.f35802c, z10, this.b);
        return this;
    }
}
