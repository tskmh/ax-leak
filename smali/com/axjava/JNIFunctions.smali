package com.axjava;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes4.dex */
public class JNIFunctions {
    private static final com.axjava.JNIFunctions INSTANCE = null;
    private static java.lang.ref.WeakReference<android.app.Activity> activityRef;
    static java.util.List<java.lang.String> clipboardHistory;
    private static com.axjava.ClipboardService clipboardService;
    private static boolean isClipboardServiceStarted;
    private static final android.os.Handler sUiHandler = null;
    private static android.app.AlertDialog sUpdateDialog;

    class a implements java.lang.Runnable {
        final /* synthetic */ android.content.Context a;
        final /* synthetic */ java.lang.String b;
        final /* synthetic */ int c;

        a(android.content.Context r1, java.lang.String r2, int r3) {
                r0 = this;
                r0.a = r1
                r0.b = r2
                r0.c = r3
                r0.<init>()
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r3 = this;
                android.content.Context r0 = r3.a
                java.lang.String r1 = r3.b
                android.text.Spanned r1 = android.text.Html.fromHtml(r1)
                int r2 = r3.c
                android.widget.Toast r0 = android.widget.Toast.makeText(r0, r1, r2)
                r0.show()
                return
        }
    }

    class b implements java.lang.Runnable {
        final /* synthetic */ android.content.Context a;
        final /* synthetic */ java.lang.String b;

        /* JADX INFO: renamed from: com.axjava.JNIFunctions$b$b, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0001b implements android.content.DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC0001b(com.axjava.JNIFunctions.b r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(android.content.DialogInterface r1, int r2) {
                    r0 = this;
                    r1.dismiss()
                    return
            }
        }

        b(android.content.Context r1, java.lang.String r2) {
                r0 = this;
                r0.a = r1
                r0.b = r2
                r0.<init>()
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r4 = this;
                android.app.AlertDialog$Builder r0 = new android.app.AlertDialog$Builder
                android.content.Context r1 = r4.a
                r0.<init>(r1)
                java.lang.String r1 = r4.b
                android.app.AlertDialog$Builder r1 = r0.setMessage(r1)
                r2 = 1
                android.app.AlertDialog$Builder r1 = r1.setCancelable(r2)
                com.axjava.JNIFunctions$b$b r2 = new com.axjava.JNIFunctions$b$b
                r2.<init>(r4)
                java.lang.String r3 = "OK"
                r1.setPositiveButton(r3, r2)
                android.app.AlertDialog r1 = r0.create()
                r1.show()
                return
        }
    }

    class c implements java.lang.Runnable {
        final /* synthetic */ android.content.Context a;
        final /* synthetic */ java.lang.String b;

        c(android.content.Context r1, java.lang.String r2) {
                r0 = this;
                r0.a = r1
                r0.b = r2
                r0.<init>()
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r3 = this;
                android.content.Context r0 = r3.a
                java.lang.String r1 = "clipboard"
                java.lang.Object r0 = r0.getSystemService(r1)
                android.content.ClipboardManager r0 = (android.content.ClipboardManager) r0
                boolean r1 = r0.hasPrimaryClip()
                if (r1 == 0) goto L1c
                java.lang.String r1 = r3.b
                java.lang.String r2 = "label"
                android.content.ClipData r1 = android.content.ClipData.newPlainText(r2, r1)
                r0.setPrimaryClip(r1)
                goto L21
            L1c:
                java.lang.String r1 = r3.b
                r0.setText(r1)
            L21:
                return
        }
    }

    class d implements java.lang.Runnable {
        final /* synthetic */ android.content.Context a;

        class a implements android.content.ClipboardManager.OnPrimaryClipChangedListener {
            final /* synthetic */ android.content.ClipboardManager a;

            a(com.axjava.JNIFunctions.d r1, android.content.ClipboardManager r2) {
                    r0 = this;
                    r0.a = r2
                    r0.<init>()
                    return
            }

            @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
            public void onPrimaryClipChanged() {
                    r4 = this;
                    android.content.ClipboardManager r0 = r4.a
                    android.content.ClipData r0 = r0.getPrimaryClip()
                    r1 = 0
                    android.content.ClipData$Item r1 = r0.getItemAt(r1)
                    java.lang.CharSequence r2 = r1.getText()
                    java.lang.String r2 = r2.toString()
                    java.util.List<java.lang.String> r3 = com.axjava.JNIFunctions.clipboardHistory
                    r3.add(r2)
                    return
            }
        }

        d(android.content.Context r1) {
                r0 = this;
                r0.a = r1
                r0.<init>()
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r2 = this;
                android.content.Context r0 = r2.a
                java.lang.String r1 = "clipboard"
                java.lang.Object r0 = r0.getSystemService(r1)
                android.content.ClipboardManager r0 = (android.content.ClipboardManager) r0
                com.axjava.JNIFunctions$d$a r1 = new com.axjava.JNIFunctions$d$a
                r1.<init>(r2, r0)
                r0.addPrimaryClipChangedListener(r1)
                return
        }
    }

    static {
            com.axjava.JNIFunctions r0 = new com.axjava.JNIFunctions
            r0.<init>()
            com.axjava.JNIFunctions.INSTANCE = r0
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r1 = 0
            r0.<init>(r1)
            com.axjava.JNIFunctions.activityRef = r0
            r0 = 0
            com.axjava.JNIFunctions.isClipboardServiceStarted = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.axjava.JNIFunctions.clipboardHistory = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            com.axjava.JNIFunctions.sUiHandler = r0
            return
    }

    public JNIFunctions() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void AX_UpdatePopupAndMaybeInstall(android.content.Context r4, int r5, java.lang.String r6) {
            java.lang.String r0 = "ArceusX"
            com.axjava.c r1 = new com.axjava.c
            r1.<init>(r4, r5, r6)
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            if (r2 != r3) goto L15
            r1.run()
            goto L1a
        L15:
            android.os.Handler r2 = com.axjava.JNIFunctions.sUiHandler
            r2.post(r1)
        L1a:
            return
    }

    private static void AX_attachOverlay() {
            java.lang.ref.WeakReference<android.app.Activity> r0 = com.axjava.JNIFunctions.activityRef
            if (r0 == 0) goto Ld
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            com.axjava.OverlayInputWindow.attach(r0)
        Ld:
            return
    }

    public static int AX_getGameFocus() {
            AX_attachOverlay()
            int r0 = com.axjava.OverlayInputWindow.gameFocus()
            return r0
    }

    public static java.lang.String AX_pollOverlayEvent() {
            java.lang.String r0 = com.axjava.OverlayInputWindow.poll()
            return r0
    }

    public static boolean AX_setOverlayFocus(boolean r1) {
            AX_attachOverlay()
            boolean r0 = com.axjava.OverlayInputWindow.request(r1)
            return r0
    }

    public static void File_WriteFile(android.content.Context r5, java.lang.String r6, java.lang.String r7) {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = getInternalStorageDirectoryPath(r5)
            java.lang.String r2 = "Arceus X"
            r0.<init>(r1, r2)
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "Workspace"
            r1.<init>(r0, r2)
            r1.mkdirs()
            java.io.File r2 = new java.io.File     // Catch: java.io.IOException -> L2e
            r2.<init>(r1, r6)     // Catch: java.io.IOException -> L2e
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L2e
            java.lang.String r4 = r2.getAbsolutePath()     // Catch: java.io.IOException -> L2e
            r3.<init>(r4)     // Catch: java.io.IOException -> L2e
            byte[] r4 = r7.getBytes()     // Catch: java.io.IOException -> L2e
            r3.write(r4)     // Catch: java.io.IOException -> L2e
            r3.close()     // Catch: java.io.IOException -> L2e
            goto L32
        L2e:
            r2 = move-exception
            r2.printStackTrace()
        L32:
            return
    }

    public static boolean File_createFolder(android.content.Context r4, java.lang.String r5) {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = getInternalStorageDirectoryPath(r4)
            java.lang.String r2 = "Arceus X"
            r0.<init>(r1, r2)
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "Workspace"
            r1.<init>(r0, r2)
            r1.mkdirs()
            java.io.File r2 = new java.io.File
            r2.<init>(r1, r5)
            boolean r3 = r2.mkdirs()
            return r3
    }

    public static boolean File_delete(android.content.Context r8, java.lang.String r9) {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = getInternalStorageDirectoryPath(r8)
            java.lang.String r2 = "Arceus X"
            r0.<init>(r1, r2)
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "Workspace"
            r1.<init>(r0, r2)
            r1.mkdirs()
            java.io.File r2 = new java.io.File
            r2.<init>(r1, r9)
            boolean r3 = r2.isDirectory()
            if (r3 == 0) goto L3c
            java.io.File[] r3 = r2.listFiles()
            if (r3 == 0) goto L3c
            int r4 = r3.length
            r5 = 0
        L28:
            if (r5 >= r4) goto L3c
            r6 = r3[r5]
            boolean r7 = r6.isDirectory()
            if (r7 == 0) goto L36
            deleteDirectory(r6)
            goto L39
        L36:
            r6.delete()
        L39:
            int r5 = r5 + 1
            goto L28
        L3c:
            boolean r3 = r2.delete()
            return r3
    }

    public static boolean File_doesFileOrFolderExist(android.content.Context r4, java.lang.String r5) {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = getInternalStorageDirectoryPath(r4)
            java.lang.String r2 = "Arceus X"
            r0.<init>(r1, r2)
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "Workspace"
            r1.<init>(r0, r2)
            r1.mkdirs()
            java.io.File r2 = new java.io.File
            r2.<init>(r1, r5)
            boolean r3 = r2.exists()
            return r3
    }

    public static java.lang.String File_getArceusFolder(android.content.Context r2, java.lang.String r3) {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = getInternalStorageDirectoryPath(r2)
            r0.<init>(r1, r3)
            r0.mkdirs()
            java.lang.String r1 = r0.getAbsolutePath()
            return r1
    }

    public static boolean File_isFile(android.content.Context r4, java.lang.String r5) {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = getInternalStorageDirectoryPath(r4)
            java.lang.String r2 = "Arceus X"
            r0.<init>(r1, r2)
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "Workspace"
            r1.<init>(r0, r2)
            r1.mkdirs()
            java.io.File r2 = new java.io.File
            r2.<init>(r1, r5)
            boolean r3 = r2.isFile()
            return r3
    }

    public static java.lang.String[] File_listFiles(android.content.Context r3, java.lang.String r4) {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = getInternalStorageDirectoryPath(r3)
            java.lang.String r2 = "Arceus X"
            r0.<init>(r1, r2)
            r0.mkdirs()
            java.io.File r1 = new java.io.File
            r1.<init>(r0, r4)
            java.lang.String[] r2 = r1.list()
            return r2
    }

    public static java.lang.String[] File_listFiles2(android.content.Context r4, java.lang.String r5) {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = getInternalStorageDirectoryPath(r4)
            java.lang.String r2 = "Arceus X"
            r0.<init>(r1, r2)
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "Workspace"
            r1.<init>(r0, r2)
            r1.mkdirs()
            java.io.File r2 = new java.io.File
            r2.<init>(r1, r5)
            java.lang.String[] r3 = r2.list()
            return r3
    }

    public static java.lang.String[] File_readAutoExec(android.content.Context r11) {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = getInternalStorageDirectoryPath(r11)
            java.lang.String r2 = "Arceus X"
            r0.<init>(r1, r2)
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "autoexec"
            r1.<init>(r0, r2)
            boolean r2 = r1.exists()
            if (r2 != 0) goto L28
            boolean r2 = r1.mkdirs()
            if (r2 != 0) goto L28
            java.lang.String r2 = "An error occured while reading autoExec"
            r3 = 1
            android.widget.Toast r2 = android.widget.Toast.makeText(r11, r2, r3)
            r2.show()
        L28:
            java.io.File[] r2 = r1.listFiles()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            if (r2 == 0) goto L6e
            int r4 = r2.length
            r5 = 0
        L35:
            if (r5 >= r4) goto L6e
            r6 = r2[r5]
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.io.BufferedReader r8 = new java.io.BufferedReader     // Catch: java.io.IOException -> L67
            java.io.FileReader r9 = new java.io.FileReader     // Catch: java.io.IOException -> L67
            java.io.File r10 = r6.getAbsoluteFile()     // Catch: java.io.IOException -> L67
            r9.<init>(r10)     // Catch: java.io.IOException -> L67
            r8.<init>(r9)     // Catch: java.io.IOException -> L67
        L4c:
            java.lang.String r9 = r8.readLine()     // Catch: java.io.IOException -> L67
            r10 = r9
            if (r9 == 0) goto L5c
            r7.append(r10)     // Catch: java.io.IOException -> L67
            r9 = 10
            r7.append(r9)     // Catch: java.io.IOException -> L67
            goto L4c
        L5c:
            java.lang.String r9 = r7.toString()     // Catch: java.io.IOException -> L67
            r3.add(r9)     // Catch: java.io.IOException -> L67
            r8.close()     // Catch: java.io.IOException -> L67
            goto L6b
        L67:
            r8 = move-exception
            r8.printStackTrace()
        L6b:
            int r5 = r5 + 1
            goto L35
        L6e:
            int r4 = r3.size()
            java.lang.String[] r4 = new java.lang.String[r4]
            r5 = 0
        L75:
            int r6 = r4.length
            if (r5 >= r6) goto L85
            java.lang.Object[] r6 = r3.toArray()
            r6 = r6[r5]
            java.lang.String r6 = (java.lang.String) r6
            r4[r5] = r6
            int r5 = r5 + 1
            goto L75
        L85:
            return r4
    }

    public static java.lang.String File_readFile(android.content.Context r8, java.lang.String r9) {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = getInternalStorageDirectoryPath(r8)
            java.lang.String r2 = "Arceus X"
            r0.<init>(r1, r2)
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "Workspace"
            r1.<init>(r0, r2)
            r1.mkdirs()
            java.io.File r2 = new java.io.File
            r2.<init>(r1, r9)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.io.IOException -> L4b
            java.io.FileReader r5 = new java.io.FileReader     // Catch: java.io.IOException -> L4b
            r5.<init>(r2)     // Catch: java.io.IOException -> L4b
            r4.<init>(r5)     // Catch: java.io.IOException -> L4b
            r5 = 1
        L2a:
            java.lang.String r6 = r4.readLine()     // Catch: java.lang.Throwable -> L41
            r7 = r6
            if (r6 == 0) goto L3d
            if (r5 != 0) goto L38
            r6 = 10
            r3.append(r6)     // Catch: java.lang.Throwable -> L41
        L38:
            r3.append(r7)     // Catch: java.lang.Throwable -> L41
            r5 = 0
            goto L2a
        L3d:
            r4.close()     // Catch: java.io.IOException -> L4b
            goto L4f
        L41:
            r5 = move-exception
            r4.close()     // Catch: java.lang.Throwable -> L46
            goto L4a
        L46:
            r6 = move-exception
            r5.addSuppressed(r6)     // Catch: java.io.IOException -> L4b
        L4a:
            throw r5     // Catch: java.io.IOException -> L4b
        L4b:
            r4 = move-exception
            r4.printStackTrace()
        L4f:
            java.lang.String r4 = r3.toString()
            return r4
    }

    public static java.util.Map<java.lang.String, java.lang.Object> Http_request(android.content.Context r10, java.lang.String r11, java.lang.String r12, java.util.HashMap<java.lang.String, java.lang.String> r13) {
            java.net.URL r0 = new java.net.URL
            r0.<init>(r12)
            java.net.URLConnection r1 = r0.openConnection()
            java.net.HttpURLConnection r1 = (java.net.HttpURLConnection) r1
            r1.setRequestMethod(r11)
            r2 = 0
        Lf:
            java.util.Set r3 = r13.keySet()
            int r3 = r3.size()
            if (r2 >= r3) goto L68
            java.io.PrintStream r3 = java.lang.System.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.util.Set r5 = r13.keySet()
            java.lang.Object[] r5 = r5.toArray()
            r5 = r5[r2]
            r4.append(r5)
            java.lang.String r5 = " "
            r4.append(r5)
            java.util.Collection r5 = r13.values()
            java.lang.Object[] r5 = r5.toArray()
            r5 = r5[r2]
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.println(r4)
            java.util.Set r3 = r13.keySet()
            java.lang.Object[] r3 = r3.toArray()
            r3 = r3[r2]
            java.lang.String r3 = r3.toString()
            java.util.Collection r4 = r13.values()
            java.lang.Object[] r4 = r4.toArray()
            r4 = r4[r2]
            java.lang.String r4 = r4.toString()
            r1.setRequestProperty(r3, r4)
            int r2 = r2 + 1
            goto Lf
        L68:
            int r2 = r1.getResponseCode()
            java.io.BufferedReader r3 = new java.io.BufferedReader
            java.io.InputStreamReader r4 = new java.io.InputStreamReader
            java.io.InputStream r5 = r1.getInputStream()
            r4.<init>(r5)
            r3.<init>(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
        L7f:
            java.lang.String r5 = r3.readLine()
            r6 = r5
            if (r5 == 0) goto L8a
            r4.append(r6)
            goto L7f
        L8a:
            r3.close()
            java.util.Map r5 = r1.getHeaderFields()
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            java.lang.String r9 = "statusCode"
            r7.put(r9, r8)
            java.lang.String r8 = r4.toString()
            java.lang.String r9 = "body"
            r7.put(r9, r8)
            java.lang.String r8 = "headers"
            r7.put(r8, r5)
            return r7
    }

    public static void JAVA_Test(boolean r0, int r1, int r2, boolean r3, int r4) {
            SendParamsToArceus(r0, r1, r2, r3, r4)
            return
    }

    public static void JAVA_Test2(android.view.MotionEvent r4) {
            int r0 = r4.getActionMasked()
            float r1 = r4.getX()
            float r2 = r4.getY()
            int r3 = r4.getPointerCount()
            SendParamsToArceusTouch(r0, r1, r2, r3)
            return
    }

    public static void ReCallerMouseBtn(int r8, float r9, float r10, int r11, int r12) {
            r6 = 0
            r7 = 1
            switch(r8) {
                case 0: goto L60;
                case 1: goto L4f;
                case 2: goto L3e;
                case 3: goto L2a;
                case 4: goto L19;
                case 5: goto L7;
                default: goto L5;
            }
        L5:
            goto L74
        L7:
            r0 = 0
            r3 = 0
            r1 = r9
            r2 = r10
            r4 = r11
            r5 = r12
            com.roblox.engine.jni.NativeInputInterface.nativePassInput(r0, r1, r2, r3, r4, r5)
            com.roblox.engine.jni.NativeInputInterface.nativePassMouseButton(r9, r10, r6, r7)
            r3 = 2
            com.roblox.engine.jni.NativeInputInterface.nativePassInput(r0, r1, r2, r3, r4, r5)
            goto L74
        L19:
            r0 = 0
            r3 = 0
            r1 = r9
            r2 = r10
            r4 = r11
            r5 = r12
            com.roblox.engine.jni.NativeInputInterface.nativePassInput(r0, r1, r2, r3, r4, r5)
            com.roblox.engine.jni.NativeInputInterface.nativePassMouseButton(r9, r10, r7, r7)
            r3 = 2
            com.roblox.engine.jni.NativeInputInterface.nativePassInput(r0, r1, r2, r3, r4, r5)
            goto L74
        L2a:
            r0 = 0
            r3 = 0
            r1 = r9
            r2 = r10
            r4 = r11
            r5 = r12
            com.roblox.engine.jni.NativeInputInterface.nativePassInput(r0, r1, r2, r3, r4, r5)
            com.roblox.engine.jni.NativeInputInterface.nativePassMouseButton(r9, r10, r7, r7)
            com.roblox.engine.jni.NativeInputInterface.nativePassMouseButton(r9, r10, r6, r7)
            r3 = 2
            com.roblox.engine.jni.NativeInputInterface.nativePassInput(r0, r1, r2, r3, r4, r5)
            goto L74
        L3e:
            r0 = 0
            r3 = 0
            r1 = r9
            r2 = r10
            r4 = r11
            r5 = r12
            com.roblox.engine.jni.NativeInputInterface.nativePassInput(r0, r1, r2, r3, r4, r5)
            com.roblox.engine.jni.NativeInputInterface.nativePassMouseButton(r9, r10, r6, r6)
            r3 = 2
            com.roblox.engine.jni.NativeInputInterface.nativePassInput(r0, r1, r2, r3, r4, r5)
            goto L74
        L4f:
            r0 = 0
            r3 = 0
            r1 = r9
            r2 = r10
            r4 = r11
            r5 = r12
            com.roblox.engine.jni.NativeInputInterface.nativePassInput(r0, r1, r2, r3, r4, r5)
            com.roblox.engine.jni.NativeInputInterface.nativePassMouseButton(r9, r10, r7, r6)
            r3 = 2
            com.roblox.engine.jni.NativeInputInterface.nativePassInput(r0, r1, r2, r3, r4, r5)
            goto L74
        L60:
            r0 = 0
            r3 = 0
            r1 = r9
            r2 = r10
            r4 = r11
            r5 = r12
            com.roblox.engine.jni.NativeInputInterface.nativePassInput(r0, r1, r2, r3, r4, r5)
            com.roblox.engine.jni.NativeInputInterface.nativePassMouseButton(r9, r10, r7, r6)
            com.roblox.engine.jni.NativeInputInterface.nativePassMouseButton(r9, r10, r6, r6)
            r3 = 2
            com.roblox.engine.jni.NativeInputInterface.nativePassInput(r0, r1, r2, r3, r4, r5)
        L74:
            return
    }

    public static native boolean SendButton();

    public static native void SendParamsToArceus(boolean r0, int r1, int r2, boolean r3, int r4);

    public static native void SendParamsToArceusTouch(int r0, float r1, float r2, int r3);

    public static /* synthetic */ void a(android.app.Activity r0, android.content.Intent r1) {
            lambda$openWebsite$0(r0, r1)
            return
    }

    static /* synthetic */ com.axjava.ClipboardService access$000() {
            com.axjava.ClipboardService r0 = com.axjava.JNIFunctions.clipboardService
            return r0
    }

    static /* synthetic */ com.axjava.ClipboardService access$002(com.axjava.ClipboardService r0) {
            com.axjava.JNIFunctions.clipboardService = r0
            return r0
    }

    public static /* synthetic */ void b(android.content.Context r0, android.content.Intent r1) {
            lambda$openWebsite$1(r0, r1)
            return
    }

    public static /* synthetic */ void c(android.content.Context r0, int r1, java.lang.String r2) {
            lambda$AX_UpdatePopupAndMaybeInstall$2(r0, r1, r2)
            return
    }

    public static boolean copyText(android.content.Context r2, java.lang.String r3) {
            android.os.Handler r0 = new android.os.Handler     // Catch: java.lang.Exception -> L13
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Exception -> L13
            r0.<init>(r1)     // Catch: java.lang.Exception -> L13
            com.axjava.JNIFunctions$c r1 = new com.axjava.JNIFunctions$c     // Catch: java.lang.Exception -> L13
            r1.<init>(r2, r3)     // Catch: java.lang.Exception -> L13
            r0.post(r1)     // Catch: java.lang.Exception -> L13
            r1 = 1
            return r1
        L13:
            r0 = move-exception
            r0.printStackTrace()
            r1 = 0
            return r1
    }

    public static void deleteDirectory(java.io.File r5) {
            boolean r0 = r5.isDirectory()
            if (r0 == 0) goto L25
            java.io.File[] r0 = r5.listFiles()
            if (r0 == 0) goto L22
            int r1 = r0.length
            r2 = 0
        Le:
            if (r2 >= r1) goto L22
            r3 = r0[r2]
            boolean r4 = r3.isDirectory()
            if (r4 == 0) goto L1c
            deleteDirectory(r3)
            goto L1f
        L1c:
            r3.delete()
        L1f:
            int r2 = r2 + 1
            goto Le
        L22:
            r5.delete()
        L25:
            return
    }

    public static void displayKeyboard(android.content.Context r3) {
            java.lang.String r1 = "input_method"
            java.lang.Object r1 = r3.getSystemService(r1)
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
            r0 = r1
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            r1 = 0
            r0.restartInput(r1)
            r1 = 2
            r2 = 0
            r0.toggleSoftInput(r1, r2)
            return
    }

    public static boolean ez(android.content.Context r3, android.view.KeyEvent r4) {
            int r0 = r4.getAction()
            r1 = 1
            if (r0 != 0) goto L19
            boolean r0 = r4.isCtrlPressed()
            if (r0 == 0) goto L19
            int r0 = r4.getKeyCode()
            r2 = 50
            if (r0 != r2) goto L19
            handlePasteEvent(r3)
            return r1
        L19:
            int r0 = r4.getAction()
            if (r0 != 0) goto L2b
            int r0 = r4.getKeyCode()
            r2 = 279(0x117, float:3.91E-43)
            if (r0 != r2) goto L2b
            handlePasteEvent(r3)
            return r1
        L2b:
            int r0 = r4.getAction()
            r2 = 2
            if (r0 != r2) goto L3c
            int r0 = r4.getKeyCode()
            if (r0 != 0) goto L3c
            handlePasteEvent(r3)
            return r1
        L3c:
            r0 = 0
            return r0
    }

    public static java.lang.String generate(android.content.Context r2) {
            android.content.ContentResolver r0 = r2.getContentResolver()
            java.lang.String r1 = "android_id"
            java.lang.String r0 = android.provider.Settings.Secure.getString(r0, r1)
            return r0
    }

    private static android.app.Activity getActivityOrNull() {
            java.lang.ref.WeakReference<android.app.Activity> r0 = com.axjava.JNIFunctions.activityRef
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            return r0
    }

    public static java.util.Map<java.lang.String, java.lang.String> getAllPreferences(android.content.Context r7) {
            java.lang.String r0 = "keys"
            r1 = 0
            android.content.SharedPreferences r0 = r7.getSharedPreferences(r0, r1)
            java.util.Map r1 = r0.getAll()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.util.Set r3 = r1.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L18:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3c
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getValue()
            boolean r5 = r5 instanceof java.lang.String
            if (r5 == 0) goto L3b
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r4.getValue()
            java.lang.String r6 = (java.lang.String) r6
            r2.put(r5, r6)
        L3b:
            goto L18
        L3c:
            return r2
    }

    public static int getBatteryPercentage(android.content.Context r6) {
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r0.<init>(r1)
            r1 = 0
            android.content.Intent r1 = r6.registerReceiver(r1, r0)
            if (r1 == 0) goto L24
            java.lang.String r2 = "level"
            r3 = -1
            int r2 = r1.getIntExtra(r2, r3)
            java.lang.String r4 = "scale"
            int r3 = r1.getIntExtra(r4, r3)
            float r4 = (float) r2
            float r5 = (float) r3
            float r4 = r4 / r5
            r5 = 1120403456(0x42c80000, float:100.0)
            float r4 = r4 * r5
            int r5 = (int) r4
            return r5
        L24:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>()
            throw r2
    }

    public static float getDisplayDensity(android.content.Context r3) {
            android.util.DisplayMetrics r0 = new android.util.DisplayMetrics
            r0.<init>()
            java.lang.String r2 = "window"
            java.lang.Object r1 = r3.getSystemService(r2)
            android.view.WindowManager r1 = (android.view.WindowManager) r1
            android.view.Display r2 = r1.getDefaultDisplay()
            r2.getMetrics(r0)
            float r2 = r0.density
            return r2
    }

    public static float getDisplaySize_x(android.content.Context r3) {
            java.lang.String r0 = "window"
            java.lang.Object r0 = r3.getSystemService(r0)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.util.DisplayMetrics r1 = new android.util.DisplayMetrics
            r1.<init>()
            android.view.Display r2 = r0.getDefaultDisplay()
            r2.getMetrics(r1)
            int r2 = r1.widthPixels
            float r2 = (float) r2
            return r2
    }

    public static float getDisplaySize_y(android.content.Context r3) {
            java.lang.String r0 = "window"
            java.lang.Object r0 = r3.getSystemService(r0)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.util.DisplayMetrics r1 = new android.util.DisplayMetrics
            r1.<init>()
            android.view.Display r2 = r0.getDefaultDisplay()
            r2.getMetrics(r1)
            int r2 = r1.heightPixels
            float r2 = (float) r2
            return r2
    }

    public static java.lang.String[] getFileClipboardHistory(android.content.Context r2) {
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            com.axjava.JNIFunctions$d r1 = new com.axjava.JNIFunctions$d
            r1.<init>(r2)
            r0.post(r1)
            java.util.List<java.lang.String> r0 = com.axjava.JNIFunctions.clipboardHistory
            int r1 = r0.size()
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            java.lang.String[] r0 = (java.lang.String[]) r0
            return r0
    }

    public static com.axjava.JNIFunctions getInstance() {
            com.axjava.JNIFunctions r0 = com.axjava.JNIFunctions.INSTANCE
            return r0
    }

    public static java.lang.String getInternalStorageDirectoryPath(android.content.Context r3) {
            java.lang.String r0 = ""
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 < r2) goto L28
            java.lang.String r1 = "storage"
            java.lang.Object r1 = r3.getSystemService(r1)
            android.os.storage.StorageManager r1 = (android.os.storage.StorageManager) r1
            if (r1 != 0) goto L1b
            java.io.File r2 = android.os.Environment.getExternalStorageDirectory()
            java.lang.String r0 = r2.getAbsolutePath()
            goto L27
        L1b:
            android.os.storage.StorageVolume r2 = r1.getPrimaryStorageVolume()
            java.io.File r2 = r2.getDirectory()
            java.lang.String r0 = r2.getAbsolutePath()
        L27:
            goto L30
        L28:
            java.io.File r1 = android.os.Environment.getExternalStorageDirectory()
            java.lang.String r0 = r1.getAbsolutePath()
        L30:
            return r0
    }

    public static float getMaxRefreshRate(android.content.Context r4) {
            java.lang.String r0 = "window"
            java.lang.Object r0 = r4.getSystemService(r0)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.view.Display r1 = r0.getDefaultDisplay()
            android.view.Display$Mode r2 = r1.getMode()
            float r3 = r2.getRefreshRate()
            return r3
    }

    public static java.lang.String getTextClipboard(android.content.Context r5) {
            java.lang.String r0 = "clipboard"
            java.lang.Object r0 = r5.getSystemService(r0)     // Catch: java.lang.Exception -> L34
            android.content.ClipboardManager r0 = (android.content.ClipboardManager) r0     // Catch: java.lang.Exception -> L34
            android.content.ClipData r1 = r0.getPrimaryClip()     // Catch: java.lang.Exception -> L34
            r2 = 0
            android.content.ClipData$Item r1 = r1.getItemAt(r2)     // Catch: java.lang.Exception -> L34
            java.lang.CharSequence r1 = r1.getText()     // Catch: java.lang.Exception -> L34
            java.lang.String r2 = "Arceus X"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L34
            r3.<init>()     // Catch: java.lang.Exception -> L34
            java.lang.String r4 = "text is %s"
            r3.append(r4)     // Catch: java.lang.Exception -> L34
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Exception -> L34
            r3.append(r4)     // Catch: java.lang.Exception -> L34
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L34
            android.util.Log.e(r2, r3)     // Catch: java.lang.Exception -> L34
            java.lang.String r2 = r1.toString()     // Catch: java.lang.Exception -> L34
            return r2
        L34:
            r0 = move-exception
            java.lang.String r1 = "Error: AX-1!"
            return r1
    }

    public static int getWifiSignalStrength(android.content.Context r4) {
            android.content.Context r0 = r4.getApplicationContext()
            java.lang.String r1 = "wifi"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.net.wifi.WifiManager r0 = (android.net.wifi.WifiManager) r0
            android.net.wifi.WifiInfo r1 = r0.getConnectionInfo()
            int r2 = r1.getRssi()
            r3 = 101(0x65, float:1.42E-43)
            int r2 = android.net.wifi.WifiManager.calculateSignalLevel(r2, r3)
            return r2
    }

    public static void handlePasteEvent(android.content.Context r5) {
            java.lang.String r0 = "PasteEvent"
            java.lang.String r1 = "Handling paste event"
            android.util.Log.e(r0, r1)
            java.lang.String r0 = "clipboard"
            java.lang.Object r0 = r5.getSystemService(r0)
            android.content.ClipboardManager r0 = (android.content.ClipboardManager) r0
            r1 = 0
            android.content.ClipData r2 = r0.getPrimaryClip()     // Catch: java.lang.Exception -> L24
            android.content.ClipData$Item r2 = r2.getItemAt(r1)     // Catch: java.lang.Exception -> L24
            java.lang.CharSequence r2 = r2.getText()     // Catch: java.lang.Exception -> L24
            java.lang.String r3 = r2.toString()     // Catch: java.lang.Exception -> L24
            handleTextInput(r3)     // Catch: java.lang.Exception -> L24
            goto L35
        L24:
            r2 = move-exception
            java.lang.String r3 = "Arceus X"
            java.lang.String r4 = "Error while copying."
            android.util.Log.e(r3, r4)
            java.lang.String r3 = "Error while pasting..."
            android.widget.Toast r1 = android.widget.Toast.makeText(r5, r3, r1)
            r1.show()
        L35:
            return
    }

    public static native void handleTextInput(java.lang.String r0);

    public static void hideKeyboard(android.content.Context r3) {
            r2 = 0
            java.lang.String r1 = "input_method"
            java.lang.Object r1 = r3.getSystemService(r1)
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
            r0 = r1
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            r0.toggleSoftInput(r2, r2)
            return
    }

    public static boolean isPermissionGood(android.content.Context r3) {
            java.lang.String r0 = "android.permission.WRITE_EXTERNAL_STORAGE"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r3, r0)
            r1 = 0
            if (r0 == 0) goto La
            return r1
        La:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r0 < r2) goto L17
            boolean r0 = android.os.Environment.isExternalStorageManager()
            if (r0 != 0) goto L17
            return r1
        L17:
            r0 = 1
            return r0
    }

    private static /* synthetic */ void lambda$AX_UpdatePopupAndMaybeInstall$2(android.content.Context r10, int r11, java.lang.String r12) {
            java.lang.String r0 = "ArceusX"
            android.app.Activity r1 = getActivityOrNull()     // Catch: java.lang.Throwable -> L135
            if (r1 == 0) goto L10
            boolean r2 = r1.isFinishing()     // Catch: java.lang.Throwable -> L135
            if (r2 != 0) goto L10
            r2 = r1
            goto L11
        L10:
            r2 = r10
        L11:
            if (r2 != 0) goto L19
            java.lang.String r3 = "AX_UpdatePopupAndMaybeInstall: ctx is null"
            android.util.Log.e(r0, r3)     // Catch: java.lang.Throwable -> L135
            return
        L19:
            if (r11 != 0) goto L53
            if (r12 == 0) goto L25
            boolean r3 = r12.isEmpty()     // Catch: java.lang.Throwable -> L135
            if (r3 != 0) goto L25
            r3 = r12
            goto L27
        L25:
            java.lang.String r3 = "Downloading update..."
        L27:
            android.app.AlertDialog r4 = com.axjava.JNIFunctions.sUpdateDialog     // Catch: java.lang.Throwable -> L135
            if (r4 == 0) goto L38
            boolean r4 = r4.isShowing()     // Catch: java.lang.Throwable -> L135
            if (r4 == 0) goto L38
            android.app.AlertDialog r4 = com.axjava.JNIFunctions.sUpdateDialog     // Catch: java.lang.Throwable -> L135
            r4.setMessage(r3)     // Catch: java.lang.Throwable -> L135
            return
        L38:
            android.app.AlertDialog$Builder r4 = new android.app.AlertDialog$Builder     // Catch: java.lang.Throwable -> L135
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L135
            java.lang.String r5 = "Update"
            r4.setTitle(r5)     // Catch: java.lang.Throwable -> L135
            r4.setMessage(r3)     // Catch: java.lang.Throwable -> L135
            r5 = 0
            r4.setCancelable(r5)     // Catch: java.lang.Throwable -> L135
            android.app.AlertDialog r5 = r4.create()     // Catch: java.lang.Throwable -> L135
            com.axjava.JNIFunctions.sUpdateDialog = r5     // Catch: java.lang.Throwable -> L135
            r5.show()     // Catch: java.lang.Throwable -> L135
            return
        L53:
            r3 = 1
            if (r11 != r3) goto L6c
            android.app.AlertDialog r3 = com.axjava.JNIFunctions.sUpdateDialog     // Catch: java.lang.Throwable -> L135
            if (r3 == 0) goto L6b
            boolean r3 = r3.isShowing()     // Catch: java.lang.Throwable -> L135
            if (r3 == 0) goto L6b
            android.app.AlertDialog r3 = com.axjava.JNIFunctions.sUpdateDialog     // Catch: java.lang.Throwable -> L135
            if (r12 == 0) goto L66
            r4 = r12
            goto L68
        L66:
            java.lang.String r4 = ""
        L68:
            r3.setMessage(r4)     // Catch: java.lang.Throwable -> L135
        L6b:
            return
        L6c:
            r3 = 2
            r4 = 0
            if (r11 != r3) goto L7d
            android.app.AlertDialog r3 = com.axjava.JNIFunctions.sUpdateDialog     // Catch: java.lang.Throwable -> L135
            if (r3 == 0) goto L7c
            r3.dismiss()     // Catch: java.lang.Throwable -> L78
            goto L79
        L78:
            r3 = move-exception
        L79:
            com.axjava.JNIFunctions.sUpdateDialog = r4     // Catch: java.lang.Throwable -> L135
        L7c:
            return
        L7d:
            r3 = 3
            if (r11 != r3) goto L134
            android.app.AlertDialog r3 = com.axjava.JNIFunctions.sUpdateDialog     // Catch: java.lang.Throwable -> L135
            if (r3 == 0) goto L8c
            r3.dismiss()     // Catch: java.lang.Throwable -> L88
            goto L89
        L88:
            r3 = move-exception
        L89:
            com.axjava.JNIFunctions.sUpdateDialog = r4
        L8c:
            r3 = r12
            if (r3 == 0) goto L12e
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L97
            goto L12e
        L97:
            java.io.File r4 = new java.io.File
            r4.<init>(r3)
            boolean r5 = r4.exists()
            if (r5 == 0) goto L119
            long r5 = r4.length()
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 != 0) goto Lad
            goto L119
        Lad:
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lff
            r6 = 24
            if (r5 < r6) goto Lc2
            java.lang.String r5 = r2.getPackageName()     // Catch: java.lang.Throwable -> Lff
            java.lang.String r6 = ".fileprovider"
            java.lang.String r6 = r5.concat(r6)     // Catch: java.lang.Throwable -> Lff
            android.net.Uri r5 = androidx.core.content.FileProvider.getUriForFile(r2, r6, r4)     // Catch: java.lang.Throwable -> Lff
            goto Lc6
        Lc2:
            android.net.Uri r5 = android.net.Uri.fromFile(r4)     // Catch: java.lang.Throwable -> Lff
        Lc6:
            android.content.Intent r6 = new android.content.Intent     // Catch: java.lang.Throwable -> Lff
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lff
            r8 = 24
            if (r7 < r8) goto Ld1
            java.lang.String r7 = "android.intent.action.INSTALL_PACKAGE"
            goto Ld3
        Ld1:
            java.lang.String r7 = "android.intent.action.VIEW"
        Ld3:
            r6.<init>(r7)     // Catch: java.lang.Throwable -> Lff
            java.lang.String r7 = "application/vnd.android.package-archive"
            r6.setDataAndType(r5, r7)     // Catch: java.lang.Throwable -> Lff
            r7 = 268435456(0x10000000, float:2.524355E-29)
            r6.addFlags(r7)     // Catch: java.lang.Throwable -> Lff
            r7 = 1
            r6.addFlags(r7)     // Catch: java.lang.Throwable -> Lff
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lff
            r8 = 24
            if (r7 < r8) goto Lf0
            java.lang.String r7 = "android.intent.extra.NOT_UNKNOWN_SOURCE"
            r8 = 1
            r6.putExtra(r7, r8)     // Catch: java.lang.Throwable -> Lff
        Lf0:
            java.lang.String r7 = "Choose how to install"
            android.content.Intent r8 = android.content.Intent.createChooser(r6, r7)     // Catch: java.lang.Throwable -> Lff
            r7 = 268435456(0x10000000, float:2.524355E-29)
            r8.addFlags(r7)     // Catch: java.lang.Throwable -> Lff
            r2.startActivity(r8)     // Catch: java.lang.Throwable -> Lff
            goto L134
        Lff:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "INSTALL: failed to start installer: "
            r6.append(r7)
            java.lang.String r7 = r5.getMessage()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            android.util.Log.e(r0, r6, r5)
            goto L134
        L119:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "INSTALL: apk missing/empty: "
            r5.append(r6)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r0, r5)
            return
        L12e:
            java.lang.String r4 = "INSTALL: empty apk path"
            android.util.Log.e(r0, r4)
            return
        L134:
            goto L14e
        L135:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "AX_UpdatePopupAndMaybeInstall failed: "
            r2.append(r3)
            java.lang.String r3 = r1.getMessage()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.e(r0, r2, r1)
        L14e:
            return
    }

    private static /* synthetic */ void lambda$openWebsite$0(android.app.Activity r3, android.content.Intent r4) {
            r3.startActivity(r4)     // Catch: java.lang.Exception -> L4
            goto L1f
        L4:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to open website: "
            r1.append(r2)
            java.lang.String r2 = r0.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "ArceusX"
            android.util.Log.e(r2, r1)
        L1f:
            return
    }

    private static /* synthetic */ void lambda$openWebsite$1(android.content.Context r3, android.content.Intent r4) {
            r3.startActivity(r4)     // Catch: java.lang.Exception -> L4
            goto L1f
        L4:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to open website: "
            r1.append(r2)
            java.lang.String r2 = r0.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "ArceusX"
            android.util.Log.e(r2, r1)
        L1f:
            return
    }

    public static void loseFocus(android.content.Context r2) {
            android.widget.EditText r0 = new android.widget.EditText
            r0.<init>(r2)
            r1 = 4
            r0.setVisibility(r1)
            r0.requestFocus()
            return
    }

    public static void openURL(android.content.Context r2, java.lang.String r3) {
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            com.axjava.JNIFunctions$b r1 = new com.axjava.JNIFunctions$b
            r1.<init>(r3, r2)
            r0.post(r1)
            return
    }

    public static void openWebsite(android.content.Context r5, java.lang.String r6) {
            android.content.Intent r0 = new android.content.Intent
            android.net.Uri r1 = android.net.Uri.parse(r6)
            java.lang.String r2 = "android.intent.action.VIEW"
            r0.<init>(r2, r1)
            android.app.Activity r1 = getActivityOrNull()
            if (r1 == 0) goto L20
            boolean r2 = r1.isFinishing()
            if (r2 != 0) goto L20
            com.axjava.a r2 = new com.axjava.a
            r2.<init>(r1, r0)
            r1.runOnUiThread(r2)
            return
        L20:
            r2 = 268435456(0x10000000, float:2.524355E-29)
            r0.addFlags(r2)
            com.axjava.b r2 = new com.axjava.b
            r2.<init>(r5, r0)
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r3 != r4) goto L38
            r2.run()
            goto L44
        L38:
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            r3.<init>(r4)
            r3.post(r2)
        L44:
            return
    }

    public static void requestPermission(android.content.Context r3) {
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

    public static void savePreference(android.content.Context r2, java.lang.String r3, java.lang.String r4) {
            java.lang.String r0 = "keys"
            r1 = 0
            android.content.SharedPreferences r0 = r2.getSharedPreferences(r0, r1)
            android.content.SharedPreferences$Editor r1 = r0.edit()
            r1.putString(r3, r4)
            r1.apply()
            return
    }

    public static void setActivity(android.app.Activity r1) {
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r1)
            com.axjava.JNIFunctions.activityRef = r0
            com.axjava.OverlayInputWindow.attach(r1)
            return
    }

    public static void showAlert(android.content.Context r2, java.lang.String r3, int r4) {
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            com.axjava.JNIFunctions$b r1 = new com.axjava.JNIFunctions$b
            r1.<init>(r2, r3)
            r0.post(r1)
            return
    }

    public static void vibratePhone(android.content.Context r5, int r6, int r7) {
            java.lang.String r0 = "vibrator"
            java.lang.Object r0 = r5.getSystemService(r0)
            android.os.Vibrator r0 = (android.os.Vibrator) r0
            java.lang.String r1 = "Arceus X"
            java.lang.String r2 = "Vibrating..."
            android.util.Log.e(r1, r2)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 < r2) goto L2e
            r2 = 0
            r3 = -1
            if (r7 != r3) goto L1f
            long r3 = (long) r6
            android.os.VibrationEffect r2 = android.os.VibrationEffect.createOneShot(r3, r7)
            goto L27
        L1f:
            r3 = 29
            if (r1 < r3) goto L27
            android.os.VibrationEffect r2 = android.os.VibrationEffect.createPredefined(r7)
        L27:
            r0.cancel()
            r0.vibrate(r2)
            goto L32
        L2e:
            long r1 = (long) r6
            r0.vibrate(r1)
        L32:
            return
    }
}
