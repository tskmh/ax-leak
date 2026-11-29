package ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class d implements s5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f33901a;

    @NonNull
    public final TextInputLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f33902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f33903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final MaterialAutoCompleteTextView f33904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f33905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final MaterialAutoCompleteTextView f33906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f33907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f33908i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f33909j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f33910k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f33911l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f33912m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f33913n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextInputEditText f33914o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextInputEditText f33915p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextInputEditText f33916q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextInputEditText f33917r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final CircularProgressIndicator f33918s;

    public d(@NonNull ConstraintLayout constraintLayout, @NonNull TextInputLayout textInputLayout, @NonNull TextView textView, @NonNull TextInputLayout textInputLayout2, @NonNull MaterialAutoCompleteTextView materialAutoCompleteTextView, @NonNull TextInputLayout textInputLayout3, @NonNull MaterialAutoCompleteTextView materialAutoCompleteTextView2, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull ConstraintLayout constraintLayout4, @NonNull TextView textView2, @NonNull TextInputLayout textInputLayout4, @NonNull TextInputLayout textInputLayout5, @NonNull TextInputLayout textInputLayout6, @NonNull TextInputEditText textInputEditText, @NonNull TextInputEditText textInputEditText2, @NonNull TextInputEditText textInputEditText3, @NonNull TextInputEditText textInputEditText4, @NonNull CircularProgressIndicator circularProgressIndicator) {
        this.f33901a = constraintLayout;
        this.b = textInputLayout;
        this.f33902c = textView;
        this.f33903d = textInputLayout2;
        this.f33904e = materialAutoCompleteTextView;
        this.f33905f = textInputLayout3;
        this.f33906g = materialAutoCompleteTextView2;
        this.f33907h = constraintLayout2;
        this.f33908i = constraintLayout3;
        this.f33909j = constraintLayout4;
        this.f33910k = textView2;
        this.f33911l = textInputLayout4;
        this.f33912m = textInputLayout5;
        this.f33913n = textInputLayout6;
        this.f33914o = textInputEditText;
        this.f33915p = textInputEditText2;
        this.f33916q = textInputEditText3;
        this.f33917r = textInputEditText4;
        this.f33918s = circularProgressIndicator;
    }

    @NonNull
    public static d a(@NonNull View view) {
        int i10 = or.f.b;
        TextInputLayout textInputLayout = (TextInputLayout) s5.b.a(view, i10);
        if (textInputLayout != null) {
            i10 = or.f.f28448c;
            TextView textView = (TextView) s5.b.a(view, i10);
            if (textView != null) {
                i10 = or.f.f28450d;
                TextInputLayout textInputLayout2 = (TextInputLayout) s5.b.a(view, i10);
                if (textInputLayout2 != null) {
                    i10 = or.f.f28452e;
                    MaterialAutoCompleteTextView materialAutoCompleteTextView = (MaterialAutoCompleteTextView) s5.b.a(view, i10);
                    if (materialAutoCompleteTextView != null) {
                        i10 = or.f.f28454f;
                        TextInputLayout textInputLayout3 = (TextInputLayout) s5.b.a(view, i10);
                        if (textInputLayout3 != null) {
                            i10 = or.f.f28456g;
                            MaterialAutoCompleteTextView materialAutoCompleteTextView2 = (MaterialAutoCompleteTextView) s5.b.a(view, i10);
                            if (materialAutoCompleteTextView2 != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                i10 = or.f.f28458h;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) s5.b.a(view, i10);
                                if (constraintLayout2 != null) {
                                    i10 = or.f.f28460i;
                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) s5.b.a(view, i10);
                                    if (constraintLayout3 != null) {
                                        i10 = or.f.f28462j;
                                        TextView textView2 = (TextView) s5.b.a(view, i10);
                                        if (textView2 != null) {
                                            i10 = or.f.f28464k;
                                            TextInputLayout textInputLayout4 = (TextInputLayout) s5.b.a(view, i10);
                                            if (textInputLayout4 != null) {
                                                i10 = or.f.f28466l;
                                                TextInputLayout textInputLayout5 = (TextInputLayout) s5.b.a(view, i10);
                                                if (textInputLayout5 != null) {
                                                    i10 = or.f.f28468m;
                                                    TextInputLayout textInputLayout6 = (TextInputLayout) s5.b.a(view, i10);
                                                    if (textInputLayout6 != null) {
                                                        i10 = or.f.C;
                                                        TextInputEditText textInputEditText = (TextInputEditText) s5.b.a(view, i10);
                                                        if (textInputEditText != null) {
                                                            i10 = or.f.D;
                                                            TextInputEditText textInputEditText2 = (TextInputEditText) s5.b.a(view, i10);
                                                            if (textInputEditText2 != null) {
                                                                i10 = or.f.E;
                                                                TextInputEditText textInputEditText3 = (TextInputEditText) s5.b.a(view, i10);
                                                                if (textInputEditText3 != null) {
                                                                    i10 = or.f.F;
                                                                    TextInputEditText textInputEditText4 = (TextInputEditText) s5.b.a(view, i10);
                                                                    if (textInputEditText4 != null) {
                                                                        i10 = or.f.f28481s0;
                                                                        CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) s5.b.a(view, i10);
                                                                        if (circularProgressIndicator != null) {
                                                                            return new d(constraintLayout, textInputLayout, textView, textInputLayout2, materialAutoCompleteTextView, textInputLayout3, materialAutoCompleteTextView2, constraintLayout, constraintLayout2, constraintLayout3, textView2, textInputLayout4, textInputLayout5, textInputLayout6, textInputEditText, textInputEditText2, textInputEditText3, textInputEditText4, circularProgressIndicator);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(or.g.f28498d, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // s5.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f33901a;
    }
}
