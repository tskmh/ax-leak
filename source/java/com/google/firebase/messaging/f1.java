package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class f1 extends Binder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f8689a;

    public interface a {
        Task<Void> a(Intent intent);
    }

    public f1(a aVar) {
        this.f8689a = aVar;
    }

    public void b(final i1.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f8689a.a(aVar.f8707a).c(new e3.n(), new OnCompleteListener() { // from class: com.google.firebase.messaging.e1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                aVar.d();
            }
        });
    }
}
