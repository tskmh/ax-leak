package ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class a implements s5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f33882a;

    @NonNull
    public final FrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final View f33884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f33885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextInputEditText f33887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f33888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final View f33889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final TextView f33890j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33891k;

    public a(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout, @NonNull View view, @NonNull ImageView imageView, @NonNull RecyclerView recyclerView, @NonNull TextInputEditText textInputEditText, @NonNull TextInputLayout textInputLayout, @NonNull View view2, @NonNull TextView textView, @NonNull LinearLayout linearLayout2) {
        this.f33882a = frameLayout;
        this.b = frameLayout2;
        this.f33883c = linearLayout;
        this.f33884d = view;
        this.f33885e = imageView;
        this.f33886f = recyclerView;
        this.f33887g = textInputEditText;
        this.f33888h = textInputLayout;
        this.f33889i = view2;
        this.f33890j = textView;
        this.f33891k = linearLayout2;
    }

    @NonNull
    public static a a(@NonNull View view) {
        View viewA;
        View viewA2;
        int i10 = or.f.f28470n;
        FrameLayout frameLayout = (FrameLayout) s5.b.a(view, i10);
        if (frameLayout != null) {
            i10 = or.f.f28446a0;
            LinearLayout linearLayout = (LinearLayout) s5.b.a(view, i10);
            if (linearLayout != null && (viewA = s5.b.a(view, (i10 = or.f.f28447b0))) != null) {
                i10 = or.f.f28453e0;
                ImageView imageView = (ImageView) s5.b.a(view, i10);
                if (imageView != null) {
                    i10 = or.f.f28495z0;
                    RecyclerView recyclerView = (RecyclerView) s5.b.a(view, i10);
                    if (recyclerView != null) {
                        i10 = or.f.A0;
                        TextInputEditText textInputEditText = (TextInputEditText) s5.b.a(view, i10);
                        if (textInputEditText != null) {
                            i10 = or.f.B0;
                            TextInputLayout textInputLayout = (TextInputLayout) s5.b.a(view, i10);
                            if (textInputLayout != null && (viewA2 = s5.b.a(view, (i10 = or.f.E0))) != null) {
                                i10 = or.f.K0;
                                TextView textView = (TextView) s5.b.a(view, i10);
                                if (textView != null) {
                                    i10 = or.f.M0;
                                    LinearLayout linearLayout2 = (LinearLayout) s5.b.a(view, i10);
                                    if (linearLayout2 != null) {
                                        return new a((FrameLayout) view, frameLayout, linearLayout, viewA, imageView, recyclerView, textInputEditText, textInputLayout, viewA2, textView, linearLayout2);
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
    public static a c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(or.g.f28496a, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // s5.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f33882a;
    }
}
