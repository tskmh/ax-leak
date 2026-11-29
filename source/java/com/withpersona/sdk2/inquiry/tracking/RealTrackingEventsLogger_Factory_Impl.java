package com.withpersona.sdk2.inquiry.tracking;

import wt.e;
import wt.i;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class RealTrackingEventsLogger_Factory_Impl implements RealTrackingEventsLogger.Factory {
    private final C0801RealTrackingEventsLogger_Factory delegateFactory;

    public RealTrackingEventsLogger_Factory_Impl(C0801RealTrackingEventsLogger_Factory c0801RealTrackingEventsLogger_Factory) {
        this.delegateFactory = c0801RealTrackingEventsLogger_Factory;
    }

    public static i<RealTrackingEventsLogger.Factory> createFactoryProvider(C0801RealTrackingEventsLogger_Factory c0801RealTrackingEventsLogger_Factory) {
        return e.a(new RealTrackingEventsLogger_Factory_Impl(c0801RealTrackingEventsLogger_Factory));
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger.Factory
    public RealTrackingEventsLogger create(String str) {
        return this.delegateFactory.get(str);
    }

    public static yt.a<RealTrackingEventsLogger.Factory> create(C0801RealTrackingEventsLogger_Factory c0801RealTrackingEventsLogger_Factory) {
        return e.a(new RealTrackingEventsLogger_Factory_Impl(c0801RealTrackingEventsLogger_Factory));
    }
}
