package w2;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public class e implements Spannable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f35574d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spannable f35575a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PrecomputedText f35576c;

    public a a() {
        return this.b;
    }

    public PrecomputedText b() {
        Spannable spannable = this.f35575a;
        if (b.a(spannable)) {
            return c.a(spannable);
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f35575a.charAt(i10);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f35575a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f35575a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f35575a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f35576c.getSpans(i10, i11, cls) : (T[]) this.f35575a.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f35575a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f35575a.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f35576c.removeSpan(obj);
        } else {
            this.f35575a.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f35576c.setSpan(obj, i10, i11, i12);
        } else {
            this.f35575a.setSpan(obj, i10, i11, i12);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f35575a.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f35575a.toString();
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextPaint f35577a;
        public final TextDirectionHeuristic b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f35578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f35579d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final PrecomputedText.Params f35580e;

        /* JADX INFO: renamed from: w2.e$a$a, reason: collision with other inner class name */
        public static class C0735a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final TextPaint f35581a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f35582c = 1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f35583d = 1;
            public TextDirectionHeuristic b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C0735a(TextPaint textPaint) {
                this.f35581a = textPaint;
            }

            public a a() {
                return new a(this.f35581a, this.b, this.f35582c, this.f35583d);
            }

            public C0735a b(int i10) {
                this.f35582c = i10;
                return this;
            }

            public C0735a c(int i10) {
                this.f35583d = i10;
                return this;
            }

            public C0735a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.b = textDirectionHeuristic;
                return this;
            }
        }

        public a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f35580e = d.a(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f35580e = null;
            }
            this.f35577a = textPaint;
            this.b = textDirectionHeuristic;
            this.f35578c = i10;
            this.f35579d = i11;
        }

        public boolean a(a aVar) {
            if (this.f35578c != aVar.b() || this.f35579d != aVar.c() || this.f35577a.getTextSize() != aVar.e().getTextSize() || this.f35577a.getTextScaleX() != aVar.e().getTextScaleX() || this.f35577a.getTextSkewX() != aVar.e().getTextSkewX() || this.f35577a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f35577a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f35577a.getFlags() != aVar.e().getFlags() || !this.f35577a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return false;
            }
            if (this.f35577a.getTypeface() == null) {
                return aVar.e().getTypeface() == null;
            }
            return this.f35577a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f35578c;
        }

        public int c() {
            return this.f35579d;
        }

        public TextDirectionHeuristic d() {
            return this.b;
        }

        public TextPaint e() {
            return this.f35577a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.b == aVar.d();
        }

        public int hashCode() {
            return x2.b.b(Float.valueOf(this.f35577a.getTextSize()), Float.valueOf(this.f35577a.getTextScaleX()), Float.valueOf(this.f35577a.getTextSkewX()), Float.valueOf(this.f35577a.getLetterSpacing()), Integer.valueOf(this.f35577a.getFlags()), this.f35577a.getTextLocales(), this.f35577a.getTypeface(), Boolean.valueOf(this.f35577a.isElegantTextHeight()), this.b, Integer.valueOf(this.f35578c), Integer.valueOf(this.f35579d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f35577a.getTextSize());
            sb2.append(", textScaleX=" + this.f35577a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f35577a.getTextSkewX());
            sb2.append(", letterSpacing=" + this.f35577a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f35577a.isElegantTextHeight());
            sb2.append(", textLocale=" + this.f35577a.getTextLocales());
            sb2.append(", typeface=" + this.f35577a.getTypeface());
            sb2.append(", variationSettings=" + this.f35577a.getFontVariationSettings());
            sb2.append(", textDir=" + this.b);
            sb2.append(", breakStrategy=" + this.f35578c);
            sb2.append(", hyphenationFrequency=" + this.f35579d);
            sb2.append("}");
            return sb2.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f35577a = params.getTextPaint();
            this.b = params.getTextDirection();
            this.f35578c = params.getBreakStrategy();
            this.f35579d = params.getHyphenationFrequency();
            this.f35580e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
