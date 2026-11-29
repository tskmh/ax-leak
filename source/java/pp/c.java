package pp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentContainerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import np.g0;
import np.h0;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class c implements s5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29293a;

    @NonNull
    public final FloatingActionButton b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FragmentContainerView f29294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FragmentContainerView f29295d;

    public c(@NonNull FrameLayout frameLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull FragmentContainerView fragmentContainerView, @NonNull FragmentContainerView fragmentContainerView2) {
        this.f29293a = frameLayout;
        this.b = floatingActionButton;
        this.f29294c = fragmentContainerView;
        this.f29295d = fragmentContainerView2;
    }

    @NonNull
    public static c a(@NonNull View view) {
        int i10 = g0.f26342c;
        FloatingActionButton floatingActionButton = (FloatingActionButton) s5.b.a(view, i10);
        if (floatingActionButton != null) {
            i10 = g0.f26344e;
            FragmentContainerView fragmentContainerView = (FragmentContainerView) s5.b.a(view, i10);
            if (fragmentContainerView != null) {
                i10 = g0.f26349j;
                FragmentContainerView fragmentContainerView2 = (FragmentContainerView) s5.b.a(view, i10);
                if (fragmentContainerView2 != null) {
                    return new c((FrameLayout) view, floatingActionButton, fragmentContainerView, fragmentContainerView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(h0.f26357c, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // s5.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f29293a;
    }
}
