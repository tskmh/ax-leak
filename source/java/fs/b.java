package fs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.withpersona.sdk2.inquiry.steps.ui.view.SignatureView;
import es.w1;
import es.x1;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class b implements s5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f16618a;

    @NonNull
    public final FrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f16619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f16620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Flow f16621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Button f16622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f16623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final SignatureView f16624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f16625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final TextView f16626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f16627k;

    public b(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull Button button, @NonNull ImageView imageView, @NonNull Flow flow, @NonNull Button button2, @NonNull View view, @NonNull SignatureView signatureView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout) {
        this.f16618a = frameLayout;
        this.b = frameLayout2;
        this.f16619c = button;
        this.f16620d = imageView;
        this.f16621e = flow;
        this.f16622f = button2;
        this.f16623g = view;
        this.f16624h = signatureView;
        this.f16625i = textView;
        this.f16626j = textView2;
        this.f16627k = constraintLayout;
    }

    @NonNull
    public static b a(@NonNull View view) {
        View viewA;
        int i10 = w1.f14609a;
        FrameLayout frameLayout = (FrameLayout) s5.b.a(view, i10);
        if (frameLayout != null) {
            i10 = w1.b;
            Button button = (Button) s5.b.a(view, i10);
            if (button != null) {
                i10 = w1.f14610c;
                ImageView imageView = (ImageView) s5.b.a(view, i10);
                if (imageView != null) {
                    i10 = w1.f14612e;
                    Flow flow = (Flow) s5.b.a(view, i10);
                    if (flow != null) {
                        i10 = w1.f14623p;
                        Button button2 = (Button) s5.b.a(view, i10);
                        if (button2 != null && (viewA = s5.b.a(view, (i10 = w1.f14624q))) != null) {
                            i10 = w1.f14625r;
                            SignatureView signatureView = (SignatureView) s5.b.a(view, i10);
                            if (signatureView != null) {
                                i10 = w1.f14626s;
                                TextView textView = (TextView) s5.b.a(view, i10);
                                if (textView != null) {
                                    i10 = w1.f14627t;
                                    TextView textView2 = (TextView) s5.b.a(view, i10);
                                    if (textView2 != null) {
                                        i10 = w1.f14628u;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) s5.b.a(view, i10);
                                        if (constraintLayout != null) {
                                            return new b((FrameLayout) view, frameLayout, button, imageView, flow, button2, viewA, signatureView, textView, textView2, constraintLayout);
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
    public static b c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(x1.b, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // s5.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f16618a;
    }
}
