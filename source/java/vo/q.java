package vo;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class q implements GovernmentIdAnalyzeWorker.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f34993a;

    public q(p pVar) {
        this.f34993a = pVar;
    }

    public static wt.i<GovernmentIdAnalyzeWorker.a> b(p pVar) {
        return wt.e.a(new q(pVar));
    }

    @Override // vo.GovernmentIdAnalyzeWorker.a
    public GovernmentIdAnalyzeWorker a(IdConfig.e eVar, String str) {
        return this.f34993a.b(eVar, str);
    }
}
