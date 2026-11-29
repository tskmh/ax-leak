package backtraceio.library.anr;

import java.util.List;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public interface ProcessExitInfoProvider {
    List<ExitInfo> getHistoricalExitInfo(String str, int i10, int i11);

    List<Integer> getSupportedTypesOfExitInfo();
}
