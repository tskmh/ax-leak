package com.withpersona.sdk2.inquiry.tracking.network;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import eu.b;
import fu.c;
import gu.d;
import gu.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import zt.n;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@f(c = "com.withpersona.sdk2.inquiry.tracking.network.TrackingEventsService", f = "TrackingEventsService.kt", l = {MotionEventCompat.AXIS_GENERIC_7}, m = "sendEvents-0E7RQCE$tracking_events_release")
public final class TrackingEventsService$sendEvents$1 extends d {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TrackingEventsService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackingEventsService$sendEvents$1(TrackingEventsService trackingEventsService, b<? super TrackingEventsService$sendEvents$1> bVar) {
        super(bVar);
        this.this$0 = trackingEventsService;
    }

    @Override // gu.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= EditorInfoCompat.IME_FLAG_FORCE_ASCII;
        Object objM76sendEvents0E7RQCE$tracking_events_release = this.this$0.m76sendEvents0E7RQCE$tracking_events_release(null, null, this);
        return objM76sendEvents0E7RQCE$tracking_events_release == c.e() ? objM76sendEvents0E7RQCE$tracking_events_release : n.a(objM76sendEvents0E7RQCE$tracking_events_release);
    }
}
