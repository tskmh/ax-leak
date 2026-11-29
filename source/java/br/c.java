package br;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import xq.t;
import xq.u;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class c implements s5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f4565a;

    @NonNull
    public final ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f4566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f4567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f4568e;

    public c(@NonNull View view, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TextView textView) {
        this.f4565a = view;
        this.b = imageView;
        this.f4566c = imageView2;
        this.f4567d = imageView3;
        this.f4568e = textView;
    }

    @NonNull
    public static c a(@NonNull View view) {
        int i10 = t.f37071m;
        ImageView imageView = (ImageView) s5.b.a(view, i10);
        if (imageView != null) {
            i10 = t.f37072n;
            ImageView imageView2 = (ImageView) s5.b.a(view, i10);
            if (imageView2 != null) {
                i10 = t.f37073o;
                ImageView imageView3 = (ImageView) s5.b.a(view, i10);
                if (imageView3 != null) {
                    i10 = t.f37074p;
                    TextView textView = (TextView) s5.b.a(view, i10);
                    if (textView != null) {
                        return new c(view, imageView, imageView2, imageView3, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(u.f37086c, viewGroup);
        return a(viewGroup);
    }

    @Override // s5.a
    @NonNull
    public View getRoot() {
        return this.f4565a;
    }
}
