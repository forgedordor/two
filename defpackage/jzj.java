package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.car.app.model.Alert;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jzj {
    public final TextPaint a;
    public final TextUtils.TruncateAt b;
    public final boolean c;
    public final boolean d;
    public final Layout e;
    public final int f;
    public final int g;
    public final float h;
    public final float i;
    public final Rect j = new Rect();
    private final jzd k;
    private jzt l;
    private final int m;
    private final boolean n;
    private final Paint.FontMetricsInt o;
    private final int p;
    private final kad[] q;
    private jzb r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r15v10, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r15v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r15v3, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r15v6, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r15v9, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r26v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v21, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012a A[PHI: r8
      0x012a: PHI (r8v8 int) = (r8v7 int), (r8v10 int) binds: [B:58:0x0141, B:51:0x0123] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jzj(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, jzd jzdVar) {
        int i9;
        int i10;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutA;
        int i11;
        long jA;
        Paint.FontMetricsInt fontMetricsInt;
        kad[] kadVarArr;
        long jA2;
        TextPaint textPaint2;
        kad[] kadVarArr2;
        int i12;
        int i13;
        int iIsFallbackLineSpacingEnabled;
        int i14;
        this.a = textPaint;
        this.b = truncateAt;
        this.c = z;
        this.k = jzdVar;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicB = jzl.b(i2);
        Layout.Alignment alignment = jzh.a;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? jzh.b : jzh.a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z2 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, jzv.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsC = jzdVar.c();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            if (metricsC == null || jzdVar.b() > f || z2) {
                i9 = 0;
                this.n = false;
                i10 = i3;
                textDirectionHeuristic = textDirectionHeuristicB;
                layoutA = jzg.a(charSequence, textPaint, iCeil, charSequence.length(), textDirectionHeuristic, alignment2, i10, truncateAt, (int) Math.ceil(d), i8, z, i4, i5, i6, i7);
            } else {
                this.n = true;
                if (iCeil < 0) {
                    kfq.b("negative width");
                }
                if (iCeil < 0) {
                    kfq.b("negative ellipsized width");
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    i9 = 0;
                    layoutA = new BoringLayout(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsC, z, truncateAt, iCeil, true);
                } else {
                    i9 = 0;
                    layoutA = new BoringLayout(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsC, z, truncateAt, iCeil);
                }
                i10 = i3;
                textDirectionHeuristic = textDirectionHeuristicB;
            }
            this.e = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i10);
            this.f = iMin;
            int i15 = iMin - 1;
            this.d = (iMin >= i10 && (layoutA.getEllipsisCount(i15) > 0 || layoutA.getLineEnd(i15) != charSequence.length())) ? 1 : i9;
            if (!z) {
                if (this.n) {
                    layoutA.getClass();
                    i11 = 33;
                    iIsFallbackLineSpacingEnabled = Build.VERSION.SDK_INT >= 33 ? ((BoringLayout) layoutA).isFallbackLineSpacingEnabled() : i9;
                    if (iIsFallbackLineSpacingEnabled != 0) {
                        TextPaint paint = layoutA.getPaint();
                        CharSequence text = layoutA.getText();
                        Rect rectA = jze.a(paint, text, layoutA.getLineStart(i9), layoutA.getLineEnd(i9));
                        int lineAscent = layoutA.getLineAscent(i9);
                        int topPadding = rectA.top < lineAscent ? lineAscent - rectA.top : layoutA.getTopPadding();
                        if (iMin != 1) {
                            int i16 = iMin - 1;
                            rectA = jze.a(paint, text, layoutA.getLineStart(i16), layoutA.getLineEnd(i16));
                        }
                        int lineDescent = layoutA.getLineDescent(iMin - 1);
                        int bottomPadding = rectA.bottom > lineDescent ? rectA.bottom - lineDescent : layoutA.getBottomPadding();
                        if (topPadding != 0) {
                            i14 = topPadding;
                        } else if (bottomPadding == 0) {
                            jA = jzl.b;
                        } else {
                            i14 = i9;
                        }
                        jA = jzl.a(i14, bottomPadding);
                    }
                } else {
                    i11 = 33;
                    layoutA.getClass();
                    StaticLayout staticLayout = (StaticLayout) layoutA;
                    if (Build.VERSION.SDK_INT >= 33) {
                        iIsFallbackLineSpacingEnabled = staticLayout.isFallbackLineSpacingEnabled();
                    } else if (Build.VERSION.SDK_INT >= 28) {
                        iIsFallbackLineSpacingEnabled = 1;
                    }
                    if (iIsFallbackLineSpacingEnabled != 0) {
                    }
                }
                fontMetricsInt = null;
                if (r() instanceof Spanned) {
                    kadVarArr = null;
                } else {
                    CharSequence charSequenceR = r();
                    charSequenceR.getClass();
                    if (jzf.a((Spanned) charSequenceR, kad.class) || r().length() <= 0) {
                        CharSequence charSequenceR2 = r();
                        charSequenceR2.getClass();
                        kadVarArr = (kad[]) ((Spanned) charSequenceR2).getSpans(i9, r().length(), kad.class);
                    }
                }
                this.q = kadVarArr;
                if (kadVarArr == null) {
                    int i17 = i9;
                    int iMax = i17;
                    int iMax2 = iMax;
                    while (i17 < kadVarArr.length) {
                        kad kadVar = kadVarArr[i17];
                        int i18 = kadVar.e;
                        iMax = i18 < 0 ? Math.max(iMax, Math.abs(i18)) : iMax;
                        int i19 = kadVar.f;
                        if (i19 < 0) {
                            iMax2 = Math.max(iMax, Math.abs(i19));
                        }
                        i17++;
                    }
                    if (iMax != 0) {
                        i13 = iMax;
                    } else if (iMax2 == 0) {
                        jA2 = jzl.b;
                    } else {
                        i13 = i9;
                    }
                    jA2 = jzl.a(i13, iMax2);
                } else {
                    jA2 = jzl.b;
                }
                this.g = Math.max(jzm.b(jA), jzm.b(jA2));
                this.m = Math.max(jzm.a(jA), jzm.a(jA2));
                textPaint2 = this.a;
                kadVarArr2 = this.q;
                i12 = this.f - 1;
                if (this.e.getLineStart(i12) == this.e.getLineEnd(i12) && kadVarArr2 != null && kadVarArr2.length != 0) {
                    SpannableString spannableString = new SpannableString("\u200b");
                    kad kadVar2 = (kad) fcur.H(kadVarArr2);
                    spannableString.setSpan(new kad(kadVar2.a, spannableString.length(), (i12 == 0 && kadVar2.b) ? i9 : kadVar2.b, kadVar2.b, kadVar2.c, kadVar2.d), i9, spannableString.length(), i11);
                    StaticLayout staticLayoutA = jzg.a(spannableString, textPaint2, Alert.DURATION_SHOW_INDEFINITELY, spannableString.length(), textDirectionHeuristic, jyy.a, Alert.DURATION_SHOW_INDEFINITELY, null, Alert.DURATION_SHOW_INDEFINITELY, 0, this.c, 0, 0, 0, 0);
                    fontMetricsInt = new Paint.FontMetricsInt();
                    fontMetricsInt.ascent = staticLayoutA.getLineAscent(i9);
                    fontMetricsInt.descent = staticLayoutA.getLineDescent(i9);
                    fontMetricsInt.top = staticLayoutA.getLineTop(i9);
                    fontMetricsInt.bottom = staticLayoutA.getLineBottom(i9);
                }
                this.p = fontMetricsInt == null ? fontMetricsInt.bottom - ((int) d(i15)) : i9;
                this.o = fontMetricsInt;
                Layout layout = this.e;
                this.h = jzz.a(layout, i15, layout.getPaint());
                Layout layout2 = this.e;
                this.i = jzz.b(layout2, i15, layout2.getPaint());
            }
            i11 = 33;
            jA = jzl.b;
            fontMetricsInt = null;
            if (r() instanceof Spanned) {
            }
            this.q = kadVarArr;
            if (kadVarArr == null) {
            }
            this.g = Math.max(jzm.b(jA), jzm.b(jA2));
            this.m = Math.max(jzm.a(jA), jzm.a(jA2));
            textPaint2 = this.a;
            kadVarArr2 = this.q;
            i12 = this.f - 1;
            if (this.e.getLineStart(i12) == this.e.getLineEnd(i12)) {
                SpannableString spannableString2 = new SpannableString("\u200b");
                kad kadVar22 = (kad) fcur.H(kadVarArr2);
                if (i12 == 0) {
                    spannableString2.setSpan(new kad(kadVar22.a, spannableString2.length(), (i12 == 0 && kadVar22.b) ? i9 : kadVar22.b, kadVar22.b, kadVar22.c, kadVar22.d), i9, spannableString2.length(), i11);
                    StaticLayout staticLayoutA2 = jzg.a(spannableString2, textPaint2, Alert.DURATION_SHOW_INDEFINITELY, spannableString2.length(), textDirectionHeuristic, jyy.a, Alert.DURATION_SHOW_INDEFINITELY, null, Alert.DURATION_SHOW_INDEFINITELY, 0, this.c, 0, 0, 0, 0);
                    fontMetricsInt = new Paint.FontMetricsInt();
                    fontMetricsInt.ascent = staticLayoutA2.getLineAscent(i9);
                    fontMetricsInt.descent = staticLayoutA2.getLineDescent(i9);
                    fontMetricsInt.top = staticLayoutA2.getLineTop(i9);
                    fontMetricsInt.bottom = staticLayoutA2.getLineBottom(i9);
                }
            }
            this.p = fontMetricsInt == null ? fontMetricsInt.bottom - ((int) d(i15)) : i9;
            this.o = fontMetricsInt;
            Layout layout3 = this.e;
            this.h = jzz.a(layout3, i15, layout3.getPaint());
            Layout layout22 = this.e;
            this.i = jzz.b(layout22, i15, layout22.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float a(int i) {
        if (i == this.f - 1) {
            return this.h + this.i;
        }
        return 0.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float b(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.g + ((i != this.f + (-1) || (fontMetricsInt = this.o) == null) ? this.e.getLineBaseline(i) : e(i) - fontMetricsInt.ascent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float c(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.f - 1;
        if (i == i2 && (fontMetricsInt = this.o) != null) {
            return this.e.getLineBottom(i - 1) + fontMetricsInt.bottom;
        }
        return this.g + this.e.getLineBottom(i) + (i == i2 ? this.m : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float d(int i) {
        return c(i) - e(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float e(int i) {
        return this.e.getLineTop(i) + (i == 0 ? 0 : this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float f(int i, boolean z) {
        return p().a(i, true, z) + a(l(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float g(int i, boolean z) {
        return p().a(i, false, z) + a(l(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int h() {
        return (this.d ? this.e.getLineBottom(this.f - 1) : this.e.getHeight()) + this.g + this.m + this.p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int i(int i) {
        return this.e.getEllipsisCount(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int j(int i) {
        return this.e.getEllipsisStart(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int k(int i) {
        Layout layout = this.e;
        return (jzl.c(layout, i) && this.b == TextUtils.TruncateAt.END) ? layout.getText().length() : layout.getLineEnd(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int l(int i) {
        return this.e.getLineForOffset(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int m(int i) {
        return this.e.getLineForVertical(i - this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int n(int i) {
        return this.e.getLineStart(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int o(int i) {
        return this.e.getParagraphDirection(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final jzb p() {
        jzb jzbVar = this.r;
        if (jzbVar != null) {
            return jzbVar;
        }
        jzb jzbVar2 = new jzb(this.e);
        this.r = jzbVar2;
        return jzbVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final jzt q() {
        jzt jztVar = this.l;
        if (jztVar != null) {
            return jztVar;
        }
        Layout layout = this.e;
        jzt jztVar2 = new jzt(layout.getText(), layout.getText().length(), this.a.getTextLocale());
        this.l = jztVar2;
        return jztVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final CharSequence r() {
        return this.e.getText();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean s(int i) {
        return this.e.isRtlCharAt(i);
    }
}
