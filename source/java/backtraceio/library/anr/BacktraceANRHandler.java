package backtraceio.library.anr;

import backtraceio.library.watchdog.OnApplicationNotRespondingEvent;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public interface BacktraceANRHandler {
    void setOnApplicationNotRespondingEvent(OnApplicationNotRespondingEvent onApplicationNotRespondingEvent);

    void stopMonitoringAnr();
}
