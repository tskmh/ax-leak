package backtraceio.library.enums;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public enum GpsStatus {
    DISABLED("Disabled"),
    ENABLED("Enabled");

    private final String text;

    GpsStatus(String str) {
        this.text = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.text;
    }
}
