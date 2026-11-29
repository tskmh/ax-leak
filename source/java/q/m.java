package q;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final EditText f29591a;

    @NonNull
    public final c4.a b;

    public m(@NonNull EditText editText) {
        this.f29591a = editText;
        this.b = new c4.a(editText, false);
    }

    public KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.b.a(keyListener) : keyListener;
    }

    public boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    public void c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f29591a.getContext().obtainStyledAttributes(attributeSet, i.j.f18934i0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(i.j.f19004w0) ? typedArrayObtainStyledAttributes.getBoolean(i.j.f19004w0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z10);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public InputConnection d(InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        return this.b.b(inputConnection, editorInfo);
    }

    public void e(boolean z10) {
        this.b.c(z10);
    }
}
