package fj;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class g extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16177h;

    public g(com.roblox.client.c cVar, String str) {
        super(cVar);
        this.f16177h = g(str);
    }

    @Override // fj.i, fj.f.e
    public int d() {
        return this.f16177h;
    }

    public final int g(String str) {
        String lowerCase = str.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "groups":
            case "group":
                return 5;
            case "player":
            case "players":
                return 1;
            default:
                return super.d();
        }
    }
}
