package com.axjava.JNIFunctions;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes4.dex */
public class CustomGLSurfaceView extends android.opengl.GLSurfaceView {
    private android.view.inputmethod.BaseInputConnection inputConnection;

    class a extends android.view.inputmethod.BaseInputConnection {
        a(com.axjava.JNIFunctions.CustomGLSurfaceView r1, android.view.View r2, boolean r3) {
                r0 = this;
                r0.<init>(r2, r3)
                return
        }

        @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
        public boolean commitText(java.lang.CharSequence r3, int r4) {
                r2 = this;
                java.lang.String r0 = r3.toString()
                com.axjava.JNIFunctions.JNIUtils.handleTextInput(r0)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "dieieuer2 "
                r0.append(r1)
                java.lang.String r1 = r3.toString()
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "sss"
                android.util.Log.e(r1, r0)
                r0 = 1
                return r0
        }
    }

    public CustomGLSurfaceView(android.content.Context r3) {
            r2 = this;
            r2.<init>(r3)
            java.lang.String r0 = "sss"
            java.lang.String r1 = "dieieuer3 "
            android.util.Log.e(r0, r1)
            return
    }

    @Override // android.view.View
    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r4) {
            r3 = this;
            android.view.inputmethod.BaseInputConnection r0 = r3.inputConnection
            r1 = 0
            if (r0 != 0) goto Lc
            com.axjava.JNIFunctions.CustomGLSurfaceView$a r0 = new com.axjava.JNIFunctions.CustomGLSurfaceView$a
            r0.<init>(r3, r3, r1)
            r3.inputConnection = r0
        Lc:
            java.lang.String r0 = "sss"
            java.lang.String r2 = "dieieuer"
            android.util.Log.e(r0, r2)
            r0 = 0
            r4.actionLabel = r0
            r4.inputType = r1
            r0 = 6
            r4.imeOptions = r0
            android.view.inputmethod.BaseInputConnection r0 = r3.inputConnection
            return r0
    }
}
