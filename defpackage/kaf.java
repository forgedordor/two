package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kaf extends ReplacementSpan {
    public final int a;
    private final float b;
    private final int c;
    private final float d;
    private final int e;
    private final float f;
    private Paint.FontMetricsInt g;
    private int h;
    private int i;
    private boolean j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kaf(float f, int i, float f2, int i2, float f3, int i3) {
        this.b = f;
        this.c = i;
        this.d = f2;
        this.e = i2;
        this.f = f3;
        this.a = i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        if (!this.j) {
            kfq.c("PlaceholderSpan is not laid out yet.");
        }
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        if (!this.j) {
            kfq.c("PlaceholderSpan is not laid out yet.");
        }
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Paint.FontMetricsInt c() {
        Paint.FontMetricsInt fontMetricsInt = this.g;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        fdbq.c("fontMetrics");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5  */
    @Override // android.text.style.ReplacementSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float f;
        int iA;
        this.j = true;
        float textSize = paint.getTextSize();
        this.g = paint.getFontMetricsInt();
        if (c().descent <= c().ascent) {
            kfq.b("Invalid fontMetrics: line height can not be negative.");
        }
        int i3 = this.c;
        if (i3 == 0) {
            f = this.b * this.f;
        } else {
            if (i3 != 1) {
                kfq.a("Unsupported unit.");
                throw new fcta();
            }
            f = this.b * textSize;
        }
        this.h = kag.a(f);
        int i4 = this.e;
        if (i4 == 0) {
            iA = kag.a(this.d * this.f);
        } else {
            if (i4 != 1) {
                kfq.a("Unsupported unit.");
                throw new fcta();
            }
            iA = kag.a(this.d * textSize);
        }
        this.i = iA;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = c().ascent;
            fontMetricsInt.descent = c().descent;
            fontMetricsInt.leading = c().leading;
            int i5 = this.a;
            if (i5 != 0) {
                if (i5 == 1) {
                    if (fontMetricsInt.ascent + a() > fontMetricsInt.descent) {
                        fontMetricsInt.descent = fontMetricsInt.ascent + a();
                    }
                } else if (i5 == 2) {
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - a()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - a();
                    }
                } else if (i5 != 4) {
                    if (i5 != 5) {
                        if (fontMetricsInt.descent - fontMetricsInt.ascent < a()) {
                            fontMetricsInt.ascent -= (a() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2;
                            fontMetricsInt.descent = fontMetricsInt.ascent + a();
                        }
                    }
                }
            } else if (fontMetricsInt.ascent > (-a())) {
                fontMetricsInt.ascent = -a();
            }
            fontMetricsInt.top = Math.min(c().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(c().bottom, fontMetricsInt.descent);
        }
        return b();
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }
}
