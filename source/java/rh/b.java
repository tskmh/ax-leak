package rh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import bh.n0;
import bh.o0;
import com.roblox.client.components.RbxButton;
import com.roblox.client.components.RbxTextView;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class b implements s5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30748a;

    @NonNull
    public final TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RbxTextView f30750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RbxButton f30751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RbxButton f30752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RbxButton f30753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final RbxTextView f30754h;

    public b(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RbxTextView rbxTextView, @NonNull RbxButton rbxButton, @NonNull RbxButton rbxButton2, @NonNull RbxButton rbxButton3, @NonNull RbxTextView rbxTextView2) {
        this.f30748a = linearLayout;
        this.b = textView;
        this.f30749c = textView2;
        this.f30750d = rbxTextView;
        this.f30751e = rbxButton;
        this.f30752f = rbxButton2;
        this.f30753g = rbxButton3;
        this.f30754h = rbxTextView2;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i10 = n0.f4154l;
        TextView textView = (TextView) s5.b.a(view, i10);
        if (textView != null) {
            i10 = n0.f4156m;
            TextView textView2 = (TextView) s5.b.a(view, i10);
            if (textView2 != null) {
                i10 = n0.f4158n;
                RbxTextView rbxTextView = (RbxTextView) s5.b.a(view, i10);
                if (rbxTextView != null) {
                    i10 = n0.f4160o;
                    RbxButton rbxButton = (RbxButton) s5.b.a(view, i10);
                    if (rbxButton != null) {
                        i10 = n0.f4162p;
                        RbxButton rbxButton2 = (RbxButton) s5.b.a(view, i10);
                        if (rbxButton2 != null) {
                            i10 = n0.f4164q;
                            RbxButton rbxButton3 = (RbxButton) s5.b.a(view, i10);
                            if (rbxButton3 != null) {
                                i10 = n0.f4139d0;
                                RbxTextView rbxTextView2 = (RbxTextView) s5.b.a(view, i10);
                                if (rbxTextView2 != null) {
                                    return new b((LinearLayout) view, textView, textView2, rbxTextView, rbxButton, rbxButton2, rbxButton3, rbxTextView2);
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
        View viewInflate = layoutInflater.inflate(o0.f4192g, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // s5.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f30748a;
    }
}
