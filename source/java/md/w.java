package md;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class w extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EditText f23236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View.OnClickListener f23237g;

    public w(@NonNull com.google.android.material.textfield.a aVar, int i10) {
        super(aVar);
        this.f23235e = jc.e.f20391a;
        this.f23237g = new View.OnClickListener() { // from class: md.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w.v(this.f23234a, view);
            }
        };
        if (i10 != 0) {
            this.f23235e = i10;
        }
    }

    public static /* synthetic */ void v(w wVar, View view) {
        EditText editText = wVar.f23236f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (wVar.w()) {
            wVar.f23236f.setTransformationMethod(null);
        } else {
            wVar.f23236f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            wVar.f23236f.setSelection(selectionEnd);
        }
        wVar.r();
    }

    public static boolean x(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // md.r
    public void b(CharSequence charSequence, int i10, int i11, int i12) {
        r();
    }

    @Override // md.r
    public int c() {
        return jc.i.f20472v;
    }

    @Override // md.r
    public int d() {
        return this.f23235e;
    }

    @Override // md.r
    public View.OnClickListener f() {
        return this.f23237g;
    }

    @Override // md.r
    public boolean l() {
        return true;
    }

    @Override // md.r
    public boolean m() {
        return !w();
    }

    @Override // md.r
    public void n(EditText editText) {
        this.f23236f = editText;
        r();
    }

    @Override // md.r
    public void s() {
        if (x(this.f23236f)) {
            this.f23236f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // md.r
    public void u() {
        EditText editText = this.f23236f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    public final boolean w() {
        EditText editText = this.f23236f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }
}
