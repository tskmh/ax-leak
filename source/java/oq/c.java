package oq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.selfie.view.SelfieOverlayView;
import com.withpersona.sdk2.inquiry.shared.ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.ui.SpotlightView;
import mq.x;
import mq.y;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes3.dex */
public final class c implements s5.a {

    @NonNull
    public final SpotlightView A;

    @NonNull
    public final Guideline B;

    @NonNull
    public final TextView C;

    @NonNull
    public final Space D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final Space F;

    @NonNull
    public final TextView G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28379a;

    @NonNull
    public final TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CircularProgressIndicator f28380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Space f28381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f28382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Camera2PreviewView f28383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f28384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextView f28385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f28386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final View f28387j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final Guideline f28388k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28389l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public final TextView f28390m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    public final TextView f28391n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ProgressBar f28392o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final Pi2NavigationBar f28393p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f28394q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final Barrier f28395r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28396s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NonNull
    public final PreviewView f28397t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NonNull
    public final CircularProgressIndicator f28398u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f28399v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28400w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f28401x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final View f28402y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final SelfieOverlayView f28403z;

    public c(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull CircularProgressIndicator circularProgressIndicator, @NonNull Space space, @NonNull ImageView imageView, @NonNull Camera2PreviewView camera2PreviewView, @NonNull View view, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull View view2, @NonNull Guideline guideline, @NonNull FrameLayout frameLayout, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull ProgressBar progressBar, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull ImageView imageView2, @NonNull Barrier barrier, @NonNull FrameLayout frameLayout2, @NonNull PreviewView previewView, @NonNull CircularProgressIndicator circularProgressIndicator2, @NonNull TextView textView6, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView7, @NonNull View view3, @NonNull SelfieOverlayView selfieOverlayView, @NonNull SpotlightView spotlightView, @NonNull Guideline guideline2, @NonNull TextView textView8, @NonNull Space space2, @NonNull ImageView imageView3, @NonNull Space space3, @NonNull TextView textView9) {
        this.f28379a = constraintLayout;
        this.b = textView;
        this.f28380c = circularProgressIndicator;
        this.f28381d = space;
        this.f28382e = imageView;
        this.f28383f = camera2PreviewView;
        this.f28384g = view;
        this.f28385h = textView2;
        this.f28386i = textView3;
        this.f28387j = view2;
        this.f28388k = guideline;
        this.f28389l = frameLayout;
        this.f28390m = textView4;
        this.f28391n = textView5;
        this.f28392o = progressBar;
        this.f28393p = pi2NavigationBar;
        this.f28394q = imageView2;
        this.f28395r = barrier;
        this.f28396s = frameLayout2;
        this.f28397t = previewView;
        this.f28398u = circularProgressIndicator2;
        this.f28399v = textView6;
        this.f28400w = constraintLayout2;
        this.f28401x = textView7;
        this.f28402y = view3;
        this.f28403z = selfieOverlayView;
        this.A = spotlightView;
        this.B = guideline2;
        this.C = textView8;
        this.D = space2;
        this.E = imageView3;
        this.F = space3;
        this.G = textView9;
    }

    @NonNull
    public static c a(@NonNull View view) {
        View viewA;
        View viewA2;
        View viewA3;
        int i10 = x.b;
        TextView textView = (TextView) s5.b.a(view, i10);
        if (textView != null) {
            i10 = x.f24179c;
            CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) s5.b.a(view, i10);
            if (circularProgressIndicator != null) {
                i10 = x.f24187g;
                Space space = (Space) s5.b.a(view, i10);
                if (space != null) {
                    i10 = x.f24189h;
                    ImageView imageView = (ImageView) s5.b.a(view, i10);
                    if (imageView != null) {
                        i10 = x.f24190i;
                        Camera2PreviewView camera2PreviewView = (Camera2PreviewView) s5.b.a(view, i10);
                        if (camera2PreviewView != null && (viewA = s5.b.a(view, (i10 = x.f24191j))) != null) {
                            i10 = x.f24192k;
                            TextView textView2 = (TextView) s5.b.a(view, i10);
                            if (textView2 != null) {
                                i10 = x.f24196o;
                                TextView textView3 = (TextView) s5.b.a(view, i10);
                                if (textView3 != null && (viewA2 = s5.b.a(view, (i10 = x.f24197p))) != null) {
                                    i10 = x.f24198q;
                                    Guideline guideline = (Guideline) s5.b.a(view, i10);
                                    if (guideline != null) {
                                        i10 = x.f24199r;
                                        FrameLayout frameLayout = (FrameLayout) s5.b.a(view, i10);
                                        if (frameLayout != null) {
                                            i10 = x.f24204w;
                                            TextView textView4 = (TextView) s5.b.a(view, i10);
                                            if (textView4 != null) {
                                                i10 = x.f24205x;
                                                TextView textView5 = (TextView) s5.b.a(view, i10);
                                                if (textView5 != null) {
                                                    i10 = x.C;
                                                    ProgressBar progressBar = (ProgressBar) s5.b.a(view, i10);
                                                    if (progressBar != null) {
                                                        i10 = x.F;
                                                        Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) s5.b.a(view, i10);
                                                        if (pi2NavigationBar != null) {
                                                            i10 = x.H;
                                                            ImageView imageView2 = (ImageView) s5.b.a(view, i10);
                                                            if (imageView2 != null) {
                                                                i10 = x.J;
                                                                Barrier barrier = (Barrier) s5.b.a(view, i10);
                                                                if (barrier != null) {
                                                                    i10 = x.K;
                                                                    FrameLayout frameLayout2 = (FrameLayout) s5.b.a(view, i10);
                                                                    if (frameLayout2 != null) {
                                                                        i10 = x.L;
                                                                        PreviewView previewView = (PreviewView) s5.b.a(view, i10);
                                                                        if (previewView != null) {
                                                                            i10 = x.N;
                                                                            CircularProgressIndicator circularProgressIndicator2 = (CircularProgressIndicator) s5.b.a(view, i10);
                                                                            if (circularProgressIndicator2 != null) {
                                                                                i10 = x.O;
                                                                                TextView textView6 = (TextView) s5.b.a(view, i10);
                                                                                if (textView6 != null) {
                                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                                                    i10 = x.R;
                                                                                    TextView textView7 = (TextView) s5.b.a(view, i10);
                                                                                    if (textView7 != null && (viewA3 = s5.b.a(view, (i10 = x.S))) != null) {
                                                                                        i10 = x.T;
                                                                                        SelfieOverlayView selfieOverlayView = (SelfieOverlayView) s5.b.a(view, i10);
                                                                                        if (selfieOverlayView != null) {
                                                                                            i10 = x.V;
                                                                                            SpotlightView spotlightView = (SpotlightView) s5.b.a(view, i10);
                                                                                            if (spotlightView != null) {
                                                                                                i10 = x.X;
                                                                                                Guideline guideline2 = (Guideline) s5.b.a(view, i10);
                                                                                                if (guideline2 != null) {
                                                                                                    i10 = x.f24178b0;
                                                                                                    TextView textView8 = (TextView) s5.b.a(view, i10);
                                                                                                    if (textView8 != null) {
                                                                                                        i10 = x.f24180c0;
                                                                                                        Space space2 = (Space) s5.b.a(view, i10);
                                                                                                        if (space2 != null) {
                                                                                                            i10 = x.f24182d0;
                                                                                                            ImageView imageView3 = (ImageView) s5.b.a(view, i10);
                                                                                                            if (imageView3 != null) {
                                                                                                                i10 = x.f24184e0;
                                                                                                                Space space3 = (Space) s5.b.a(view, i10);
                                                                                                                if (space3 != null) {
                                                                                                                    i10 = x.f24188g0;
                                                                                                                    TextView textView9 = (TextView) s5.b.a(view, i10);
                                                                                                                    if (textView9 != null) {
                                                                                                                        return new c(constraintLayout, textView, circularProgressIndicator, space, imageView, camera2PreviewView, viewA, textView2, textView3, viewA2, guideline, frameLayout, textView4, textView5, progressBar, pi2NavigationBar, imageView2, barrier, frameLayout2, previewView, circularProgressIndicator2, textView6, constraintLayout, textView7, viewA3, selfieOverlayView, spotlightView, guideline2, textView8, space2, imageView3, space3, textView9);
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
    public static c c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(y.f24218c, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // s5.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f28379a;
    }
}
