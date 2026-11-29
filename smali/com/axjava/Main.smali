package com.axjava;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes4.dex */
public class Main {
    static {
            return
    }

    public Main() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void Start(android.content.Context r2) {
            java.lang.String r0 = "zstd-jni-1.5.7-6"
            java.lang.System.loadLibrary(r0)     // Catch: java.lang.Throwable -> L13
            r0 = r2
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Throwable -> L13
            lIIlIIlIIlII(r0)     // Catch: java.lang.Throwable -> L13
        Lb:
            r1 = 0
            com.axjava.CrashHandler.init(r2, r1)
            b(r2)
            return
        L13:
            r0 = move-exception
            goto Lb
    }

    public static void b(android.content.Context r3) {
            java.lang.String r0 = "android.permission.WRITE_EXTERNAL_STORAGE"
            int r1 = androidx.core.content.ContextCompat.checkSelfPermission(r3, r0)
            if (r1 == 0) goto L14
            r1 = r3
            android.app.Activity r1 = (android.app.Activity) r1
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r2 = 112(0x70, float:1.57E-43)
            androidx.core.app.ActivityCompat.requestPermissions(r1, r0, r2)
        L14:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L52
            boolean r0 = android.os.Environment.isExternalStorageManager()
            if (r0 != 0) goto L52
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L44
            r0.<init>()     // Catch: java.lang.Exception -> L44
            java.lang.String r1 = "package:"
            r0.append(r1)     // Catch: java.lang.Exception -> L44
            java.lang.String r1 = r3.getPackageName()     // Catch: java.lang.Exception -> L44
            r0.append(r1)     // Catch: java.lang.Exception -> L44
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L44
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L44
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Exception -> L44
            java.lang.String r2 = "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION"
            r1.<init>(r2, r0)     // Catch: java.lang.Exception -> L44
            r3.startActivity(r1)     // Catch: java.lang.Exception -> L44
            goto L52
        L44:
            r0 = move-exception
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            java.lang.String r2 = "android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"
            r1.setAction(r2)
            r3.startActivity(r1)
        L52:
            return
    }

    public static native void lIIlIIlIIlII(android.app.Activity r0);
}
