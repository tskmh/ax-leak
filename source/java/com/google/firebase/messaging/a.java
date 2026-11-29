package com.google.firebase.messaging;

import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class a implements uf.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final uf.a f8634a = new a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    public static final class C0138a implements tf.e<hg.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0138a f8635a = new C0138a();
        public static final tf.d b = tf.d.a("projectNumber").b(wf.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final tf.d f8636c = tf.d.a("messageId").b(wf.a.b().c(2).a()).a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final tf.d f8637d = tf.d.a("instanceId").b(wf.a.b().c(3).a()).a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final tf.d f8638e = tf.d.a("messageType").b(wf.a.b().c(4).a()).a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final tf.d f8639f = tf.d.a("sdkPlatform").b(wf.a.b().c(5).a()).a();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final tf.d f8640g = tf.d.a("packageName").b(wf.a.b().c(6).a()).a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final tf.d f8641h = tf.d.a("collapseKey").b(wf.a.b().c(7).a()).a();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final tf.d f8642i = tf.d.a("priority").b(wf.a.b().c(8).a()).a();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final tf.d f8643j = tf.d.a("ttl").b(wf.a.b().c(9).a()).a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final tf.d f8644k = tf.d.a("topic").b(wf.a.b().c(10).a()).a();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final tf.d f8645l = tf.d.a("bulkId").b(wf.a.b().c(11).a()).a();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final tf.d f8646m = tf.d.a(NotificationCompat.CATEGORY_EVENT).b(wf.a.b().c(12).a()).a();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final tf.d f8647n = tf.d.a("analyticsLabel").b(wf.a.b().c(13).a()).a();

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final tf.d f8648o = tf.d.a("campaignId").b(wf.a.b().c(14).a()).a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final tf.d f8649p = tf.d.a("composerLabel").b(wf.a.b().c(15).a()).a();

        @Override // tf.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(hg.a aVar, tf.f fVar) {
            fVar.add(b, aVar.l());
            fVar.add(f8636c, aVar.h());
            fVar.add(f8637d, aVar.g());
            fVar.add(f8638e, aVar.i());
            fVar.add(f8639f, aVar.m());
            fVar.add(f8640g, aVar.j());
            fVar.add(f8641h, aVar.d());
            fVar.add(f8642i, aVar.k());
            fVar.add(f8643j, aVar.o());
            fVar.add(f8644k, aVar.n());
            fVar.add(f8645l, aVar.b());
            fVar.add(f8646m, aVar.f());
            fVar.add(f8647n, aVar.a());
            fVar.add(f8648o, aVar.c());
            fVar.add(f8649p, aVar.e());
        }
    }

    public static final class b implements tf.e<hg.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f8650a = new b();
        public static final tf.d b = tf.d.a("messagingClientEvent").b(wf.a.b().c(1).a()).a();

        @Override // tf.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(hg.b bVar, tf.f fVar) {
            fVar.add(b, bVar.a());
        }
    }

    public static final class c implements tf.e<i0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f8651a = new c();
        public static final tf.d b = tf.d.d("messagingClientEventExtension");

        @Override // tf.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(i0 i0Var, tf.f fVar) {
            fVar.add(b, i0Var.b());
        }
    }

    @Override // uf.a
    public void configure(uf.b<?> bVar) {
        bVar.registerEncoder(i0.class, c.f8651a);
        bVar.registerEncoder(hg.b.class, b.f8650a);
        bVar.registerEncoder(hg.a.class, C0138a.f8635a);
    }
}
