package com.axjava;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes4.dex */
public class MainActivity extends android.app.Activity {
    public java.lang.String GameActivity;
    public boolean hasLaunched;

    public MainActivity() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "com.roblox.client.startup.ActivitySplash"
            r1.GameActivity = r0
            r0 = 0
            r1.hasLaunched = r0
            return
    }

    @Override // android.app.Activity
    public void onCreate(android.os.Bundle r5) {
            r4 = this;
            r3 = 1
            super.onCreate(r5)
            boolean r1 = r4.hasLaunched
            if (r1 != 0) goto L1c
            r1 = 1
            r4.hasLaunched = r1     // Catch: java.lang.ClassNotFoundException -> L1d
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.ClassNotFoundException -> L1d
            java.lang.String r2 = r4.GameActivity     // Catch: java.lang.ClassNotFoundException -> L1d
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.ClassNotFoundException -> L1d
            r1.<init>(r4, r2)     // Catch: java.lang.ClassNotFoundException -> L1d
            r4.startActivity(r1)     // Catch: java.lang.ClassNotFoundException -> L1d
            com.axjava.Main.Start(r4)     // Catch: java.lang.ClassNotFoundException -> L1d
        L1c:
            return
        L1d:
            r0 = move-exception
            java.lang.String r1 = "Failed to find Roblox's MainActivity."
            android.widget.Toast r1 = android.widget.Toast.makeText(r4, r1, r3)
            r1.show()
            goto L1c
    }
}
