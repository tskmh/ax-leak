package bd;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public final class k {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f3934n = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f3935a;
    public final TextPaint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3936c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3938e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3945l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3937d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Layout.Alignment f3939f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3940g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3941h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3942i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3943j = f3934n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3944k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextUtils.TruncateAt f3946m = null;

    public static class a extends Exception {
    }

    public k(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f3935a = charSequence;
        this.b = textPaint;
        this.f3936c = i10;
        this.f3938e = charSequence.length();
    }

    @NonNull
    public static k b(@NonNull CharSequence charSequence, @NonNull TextPaint textPaint, int i10) {
        return new k(charSequence, textPaint, i10);
    }

    public StaticLayout a() {
        if (this.f3935a == null) {
            this.f3935a = BuildConfig.FLAVOR;
        }
        int iMax = Math.max(0, this.f3936c);
        CharSequence charSequenceEllipsize = this.f3935a;
        if (this.f3940g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.b, iMax, this.f3946m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f3938e);
        this.f3938e = iMin;
        if (this.f3945l && this.f3940g == 1) {
            this.f3939f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f3937d, iMin, this.b, iMax);
        builderObtain.setAlignment(this.f3939f);
        builderObtain.setIncludePad(this.f3944k);
        builderObtain.setTextDirection(this.f3945l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f3946m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f3940g);
        float f10 = this.f3941h;
        if (f10 != 0.0f || this.f3942i != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f3942i);
        }
        if (this.f3940g > 1) {
            builderObtain.setHyphenationFrequency(this.f3943j);
        }
        return builderObtain.build();
    }

    @NonNull
    public k c(@NonNull Layout.Alignment alignment) {
        this.f3939f = alignment;
        return this;
    }

    @NonNull
    public k d(TextUtils.TruncateAt truncateAt) {
        this.f3946m = truncateAt;
        return this;
    }

    @NonNull
    public k e(int i10) {
        this.f3943j = i10;
        return this;
    }

    @NonNull
    public k f(boolean z10) {
        this.f3944k = z10;
        return this;
    }

    public k g(boolean z10) {
        this.f3945l = z10;
        return this;
    }

    @NonNull
    public k h(float f10, float f11) {
        this.f3941h = f10;
        this.f3942i = f11;
        return this;
    }

    @NonNull
    public k i(int i10) {
        this.f3940g = i10;
        return this;
    }

    @NonNull
    public k j(l lVar) {
        return this;
    }
}
