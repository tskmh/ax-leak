package com.roblox.client.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import bh.n0;
import bh.o0;
import java.util.ArrayList;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class LoadingBar extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<ImageView> f8893a;
    public boolean b;

    public class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ImageView f8894a;
        public b b;

        public void a(ImageView imageView) {
            this.f8894a = imageView;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f8894a.startAnimation(LoadingBar.this.d(this.b));
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        public a() {
        }
    }

    public class b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ImageView f8896a;
        public a b;

        public void a(ImageView imageView) {
            this.f8896a = imageView;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f8896a.startAnimation(LoadingBar.this.c(this.b));
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        public b() {
        }
    }

    public LoadingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8893a = new ArrayList<>(3);
        e();
    }

    public final AlphaAnimation c(Animation.AnimationListener animationListener) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(800L);
        alphaAnimation.setAnimationListener(animationListener);
        return alphaAnimation;
    }

    public final AlphaAnimation d(Animation.AnimationListener animationListener) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(800L);
        alphaAnimation.setAnimationListener(animationListener);
        return alphaAnimation;
    }

    public final void e() {
        View.inflate(getContext(), o0.f4202q, this);
        this.f8893a.add((ImageView) findViewById(n0.f4170t));
        this.f8893a.add((ImageView) findViewById(n0.f4172u));
        this.f8893a.add((ImageView) findViewById(n0.f4174v));
    }

    public final void f() {
        int size = this.f8893a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ImageView imageView = this.f8893a.get(i10);
            b bVar = new b();
            a aVar = new a();
            aVar.a(imageView);
            aVar.b = bVar;
            bVar.b = aVar;
            bVar.a(imageView);
            AlphaAnimation alphaAnimationD = d(bVar);
            alphaAnimationD.setStartOffset(i10 * 400);
            imageView.startAnimation(alphaAnimationD);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 != 0 || this.b) {
            return;
        }
        this.b = true;
        f();
    }
}
