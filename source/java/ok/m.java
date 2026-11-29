package ok;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class m {
    public static int a(String str, int i10) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i10;
        }
    }
}
