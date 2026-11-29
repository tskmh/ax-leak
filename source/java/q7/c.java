package q7;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public enum c {
    JSON(".json"),
    ZIP(".zip"),
    GZIP(".gz");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29973a;

    c(String str) {
        this.f29973a = str;
    }

    public String b() {
        return ".temp" + this.f29973a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f29973a;
    }
}
