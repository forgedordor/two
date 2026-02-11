package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.GraphemeClusterSegmentFinder;
import android.text.Layout;
import android.text.Layout$TextInclusionStrategy;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class juh implements jvi {
    public final kfz a;
    public final jzj b;
    public final CharSequence c;
    public final List d;
    private final int e;
    private final int f;
    private final long g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public juh(kfz kfzVar, int i, int i2, long j) {
        int i3;
        CharSequence charSequence;
        int i4;
        int iA;
        int i5;
        int iB;
        int i6;
        int i7;
        int iC;
        int i8;
        int i9;
        int i10;
        char c;
        int i11;
        TextUtils.TruncateAt truncateAt;
        TextUtils.TruncateAt truncateAt2;
        jzj jzjVarK;
        int i12;
        int i13;
        int i14;
        juh juhVar;
        jzj jzjVar;
        kgv[] kgvVarArr;
        CharSequence charSequence2;
        List list;
        ihu ihuVar;
        int i15;
        float fC;
        float fB;
        int iA2;
        float fE;
        float f;
        float fB2;
        this.a = kfzVar;
        this.e = i;
        this.f = i2;
        this.g = j;
        if (kil.c(j) != 0 || kil.d(j) != 0) {
            kfq.b("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i <= 0) {
            kfq.b("maxLines should be greater than 0");
        }
        jyq jyqVar = kfzVar.a;
        int i16 = 0;
        if (khx.a(i2, 2)) {
            i3 = -1;
            if (!kjl.e(jyqVar.h(), kjm.c(0)) && !kjl.e(jyqVar.h(), kjl.a) && !khk.b(jyqVar.c(), Integer.MIN_VALUE) && !khk.b(jyqVar.c(), 5) && !khk.b(jyqVar.c(), 4)) {
                CharSequence charSequence3 = kfzVar.d;
                int length = charSequence3.length();
                charSequence = charSequence3;
                if (length != 0) {
                    Spannable spannable = charSequence3 instanceof Spannable ? (Spannable) charSequence3 : null;
                    Spannable spannableString = spannable == null ? new SpannableString(charSequence3) : spannable;
                    boolean zA = jzf.a(spannableString, jzx.class);
                    charSequence = spannableString;
                    if (!zA) {
                        kgr.g(spannableString, new jzx(), spannableString.length() - 1, spannableString.length() - 1);
                        charSequence = spannableString;
                    }
                }
            }
            CharSequence charSequence4 = charSequence;
            this.c = charSequence4;
            int iC2 = jyqVar.c();
            int i17 = !khk.b(iC2, 1) ? 3 : khk.b(iC2, 2) ? 4 : khk.b(iC2, 3) ? 2 : (!khk.b(iC2, 5) && khk.b(iC2, 6)) ? 1 : 0;
            boolean zB = khk.b(jyqVar.c(), 4);
            i4 = jyqVar.c.h;
            if (kgz.b(i4, 2)) {
                kgz.b(i4, 1);
            } else {
                i16 = Build.VERSION.SDK_INT <= 32 ? 2 : 4;
            }
            iA = khe.a(jyqVar.b());
            if (!kha.a(iA, 1)) {
                i5 = kha.a(iA, 2) ? 1 : kha.a(iA, 3) ? 2 : 0;
            }
            iB = khe.b(jyqVar.b());
            if (!khb.a(iB, 1)) {
                if (khb.a(iB, 2)) {
                    i6 = i5;
                    i7 = 1;
                } else if (khb.a(iB, 3)) {
                    i6 = i5;
                    i7 = 2;
                } else if (khb.a(iB, 4)) {
                    i6 = i5;
                    i7 = 3;
                } else {
                    i6 = i5;
                    i7 = 0;
                }
            }
            iC = khe.c(jyqVar.b());
            if (khc.a(iC, 1)) {
                i8 = 2;
                int i18 = khc.a(iC, 2) ? 1 : 0;
                if (khx.a(i2, i8)) {
                    truncateAt2 = TextUtils.TruncateAt.END;
                } else if (khx.a(i2, 5)) {
                    truncateAt2 = TextUtils.TruncateAt.MIDDLE;
                } else {
                    if (!khx.a(i2, 4)) {
                        i9 = i18;
                        i10 = 1;
                        c = ' ';
                        i11 = 4;
                        truncateAt = null;
                        jzjVarK = k(this, i17, zB ? 1 : 0, truncateAt, i, i16, i6, i7, i9);
                        if (Build.VERSION.SDK_INT < 35 || i().getLetterSpacing() == 0.0f || !(khx.a(i2, i11) || khx.a(i2, 5))) {
                            i12 = i;
                            i13 = 2;
                            i14 = 0;
                            juhVar = this;
                        } else if (jzjVarK.i(0) > 0) {
                            int iJ = jzjVarK.j(0);
                            int i19 = jzjVarK.i(0) + iJ;
                            int i20 = i17;
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            charSequenceArr[0] = charSequence4.subSequence(0, iJ);
                            charSequenceArr[i10] = "…";
                            CharSequence charSequenceSubSequence = charSequence4.subSequence(i19, charSequence4.length());
                            i13 = 2;
                            charSequenceArr[2] = charSequenceSubSequence;
                            CharSequence charSequenceConcat = TextUtils.concat(charSequenceArr);
                            juhVar = this;
                            i14 = 0;
                            i17 = i20;
                            i12 = i;
                            jzjVarK = juhVar.o(i17, zB ? 1 : 0, truncateAt, i12, i16, i6, i7, i9, charSequenceConcat);
                        } else {
                            i13 = 2;
                            juhVar = this;
                            i14 = 0;
                            i12 = i;
                        }
                        if (khx.a(i2, i13) || jzjVarK.h() <= kil.a(j) || i12 <= i10) {
                            juhVar.b = jzjVarK;
                        } else {
                            int iA3 = kil.a(j);
                            int i21 = jzjVarK.f;
                            int i22 = i14;
                            while (true) {
                                if (i22 >= i21) {
                                    i22 = jzjVarK.f;
                                    break;
                                } else if (jzjVarK.c(i22) > iA3) {
                                    break;
                                } else {
                                    i22++;
                                }
                            }
                            if (i22 >= 0 && i22 != juhVar.e) {
                                jzjVarK = k(juhVar, i17, zB ? 1 : 0, truncateAt, fddu.f(i22, 1), i16, i6, i7, i9);
                            }
                            juhVar.b = jzjVarK;
                        }
                        juhVar.i().b(jyqVar.j(), (Float.floatToRawIntBits(juhVar.b()) & 4294967295L) | (Float.floatToRawIntBits(juhVar.f()) << c), jyqVar.a());
                        jzjVar = juhVar.b;
                        if (jzjVar.r() instanceof Spanned) {
                            kgvVarArr = null;
                        } else {
                            CharSequence charSequenceR = jzjVar.r();
                            charSequenceR.getClass();
                            Spanned spanned = (Spanned) charSequenceR;
                            if (spanned.nextSpanTransition(i3, spanned.length(), kgv.class) != spanned.length()) {
                                CharSequence charSequenceR2 = jzjVar.r();
                                charSequenceR2.getClass();
                                kgvVarArr = (kgv[]) ((Spanned) charSequenceR2).getSpans(i14, jzjVar.r().length(), kgv.class);
                            }
                        }
                        if (kgvVarArr != null) {
                            Iterator itA = fdbd.a(kgvVarArr);
                            while (itA.hasNext()) {
                                ((kgv) itA.next()).b.b(new ihz((Float.floatToRawIntBits(juhVar.b()) & 4294967295L) | (Float.floatToRawIntBits(juhVar.f()) << c)));
                            }
                        }
                        charSequence2 = juhVar.c;
                        if (charSequence2 instanceof Spanned) {
                            list = fcvo.a;
                        } else {
                            Spanned spanned2 = (Spanned) charSequence2;
                            Object[] spans = spanned2.getSpans(i14, charSequence2.length(), kaf.class);
                            int length2 = spans.length;
                            ArrayList arrayList = new ArrayList(length2);
                            for (int i23 = i14; i23 < length2; i23++) {
                                kaf kafVar = (kaf) spans[i23];
                                int spanStart = spanned2.getSpanStart(kafVar);
                                int spanEnd = spanned2.getSpanEnd(kafVar);
                                int iL = juhVar.b.l(spanStart);
                                int i24 = juhVar.e;
                                int i25 = (juhVar.b.i(iL) <= 0 || spanEnd <= juhVar.b.j(iL)) ? i14 : 1;
                                int iK = juhVar.b.k(iL);
                                if (i25 != 0 || spanEnd > iK) {
                                    ihuVar = null;
                                } else if (iL >= i24) {
                                    ihuVar = null;
                                } else {
                                    if (juhVar.l(spanStart) - 1 != 0) {
                                        i15 = 1;
                                        fC = juhVar.c(spanStart, true) - kafVar.b();
                                    } else {
                                        i15 = 1;
                                        fC = juhVar.c(spanStart, true);
                                    }
                                    float fB3 = kafVar.b();
                                    jzj jzjVar2 = juhVar.b;
                                    int i26 = kafVar.a;
                                    if (i26 != 0) {
                                        if (i26 == i15) {
                                            fE = jzjVar2.e(iL);
                                        } else if (i26 == 2) {
                                            fB = jzjVar2.c(iL);
                                            iA2 = kafVar.a();
                                        } else if (i26 != 3) {
                                            if (i26 == 4) {
                                                f = kafVar.c().ascent;
                                                fB2 = jzjVar2.b(iL);
                                            } else if (i26 != 5) {
                                                Paint.FontMetricsInt fontMetricsIntC = kafVar.c();
                                                int iA4 = ((fontMetricsIntC.ascent + fontMetricsIntC.descent) - kafVar.a()) / 2;
                                                fB2 = jzjVar2.b(iL);
                                                f = iA4;
                                            } else {
                                                fE = (kafVar.c().descent + jzjVar2.b(iL)) - kafVar.a();
                                            }
                                            fE = f + fB2;
                                        } else {
                                            fE = ((jzjVar2.e(iL) + jzjVar2.c(iL)) - kafVar.a()) / 2.0f;
                                        }
                                        ihuVar = new ihu(fC, fE, fB3 + fC, kafVar.a() + fE);
                                    } else {
                                        fB = jzjVar2.b(iL);
                                        iA2 = kafVar.a();
                                    }
                                    fE = fB - iA2;
                                    ihuVar = new ihu(fC, fE, fB3 + fC, kafVar.a() + fE);
                                }
                                arrayList.add(ihuVar);
                            }
                            list = arrayList;
                        }
                        juhVar.d = list;
                    }
                    truncateAt2 = TextUtils.TruncateAt.START;
                }
                i10 = 1;
                c = ' ';
                i11 = 4;
                truncateAt = truncateAt2;
                i9 = i18;
                jzjVarK = k(this, i17, zB ? 1 : 0, truncateAt, i, i16, i6, i7, i9);
                if (Build.VERSION.SDK_INT < 35) {
                    i12 = i;
                    i13 = 2;
                    i14 = 0;
                    juhVar = this;
                }
                if (khx.a(i2, i13)) {
                    juhVar.b = jzjVarK;
                }
                juhVar.i().b(jyqVar.j(), (Float.floatToRawIntBits(juhVar.b()) & 4294967295L) | (Float.floatToRawIntBits(juhVar.f()) << c), jyqVar.a());
                jzjVar = juhVar.b;
                if (jzjVar.r() instanceof Spanned) {
                }
                if (kgvVarArr != null) {
                }
                charSequence2 = juhVar.c;
                if (charSequence2 instanceof Spanned) {
                }
                juhVar.d = list;
            }
            i8 = 2;
            if (khx.a(i2, i8)) {
            }
            i10 = 1;
            c = ' ';
            i11 = 4;
            truncateAt = truncateAt2;
            i9 = i18;
            jzjVarK = k(this, i17, zB ? 1 : 0, truncateAt, i, i16, i6, i7, i9);
            if (Build.VERSION.SDK_INT < 35) {
            }
            if (khx.a(i2, i13)) {
            }
            juhVar.i().b(jyqVar.j(), (Float.floatToRawIntBits(juhVar.b()) & 4294967295L) | (Float.floatToRawIntBits(juhVar.f()) << c), jyqVar.a());
            jzjVar = juhVar.b;
            if (jzjVar.r() instanceof Spanned) {
            }
            if (kgvVarArr != null) {
            }
            charSequence2 = juhVar.c;
            if (charSequence2 instanceof Spanned) {
            }
            juhVar.d = list;
        }
        i3 = -1;
        charSequence = kfzVar.d;
        CharSequence charSequence42 = charSequence;
        this.c = charSequence42;
        int iC22 = jyqVar.c();
        if (!khk.b(iC22, 1)) {
        }
        boolean zB2 = khk.b(jyqVar.c(), 4);
        i4 = jyqVar.c.h;
        if (kgz.b(i4, 2)) {
        }
        iA = khe.a(jyqVar.b());
        if (!kha.a(iA, 1)) {
        }
        iB = khe.b(jyqVar.b());
        if (!khb.a(iB, 1)) {
        }
        iC = khe.c(jyqVar.b());
        if (khc.a(iC, 1)) {
        }
        if (khx.a(i2, i8)) {
        }
        i10 = 1;
        c = ' ';
        i11 = 4;
        truncateAt = truncateAt2;
        i9 = i18;
        jzjVarK = k(this, i17, zB2 ? 1 : 0, truncateAt, i, i16, i6, i7, i9);
        if (Build.VERSION.SDK_INT < 35) {
        }
        if (khx.a(i2, i13)) {
        }
        juhVar.i().b(jyqVar.j(), (Float.floatToRawIntBits(juhVar.b()) & 4294967295L) | (Float.floatToRawIntBits(juhVar.f()) << c), jyqVar.a());
        jzjVar = juhVar.b;
        if (jzjVar.r() instanceof Spanned) {
        }
        if (kgvVarArr != null) {
        }
        charSequence2 = juhVar.c;
        if (charSequence2 instanceof Spanned) {
        }
        juhVar.d = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ jzj k(juh juhVar, int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7) {
        return juhVar.o(i, i2, truncateAt, i3, i4, i5, i6, i7, juhVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final jzj o(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        kfz kfzVar = this.a;
        return new jzj(charSequence, f(), i(), i, truncateAt, kfzVar.g, kfx.a(kfzVar.a), i3, i5, i6, i7, i4, i2, kfzVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p(ijb ijbVar) {
        Canvas canvasA = iid.a(ijbVar);
        if (j()) {
            canvasA.save();
            canvasA.clipRect(0.0f, 0.0f, f(), b());
        }
        jzj jzjVar = this.b;
        if (canvasA.getClipBounds(jzjVar.j)) {
            int i = jzjVar.g;
            if (i != 0) {
                canvasA.translate(0.0f, i);
            }
            jzi jziVar = jzl.a;
            jziVar.a = canvasA;
            jzjVar.e.draw(jziVar);
            if (i != 0) {
                canvasA.translate(0.0f, -i);
            }
        }
        if (j()) {
            canvasA.restore();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jvi
    public final float a() {
        return e(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jvi
    public final float b() {
        return this.b.h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jvi
    public final float c(int i, boolean z) {
        return z ? this.b.f(i, false) : this.b.g(i, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jvi
    public final float d() {
        return e(g() - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float e(int i) {
        return this.b.b(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jvi
    public final float f() {
        return kil.b(this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jvi
    public final int g() {
        return this.b.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c5  */
    @Override // defpackage.jvi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h(ihu ihuVar, int i, final jyf jyfVar) {
        jzr jzpVar;
        int iA;
        int i2;
        int[] rangeForRect;
        boolean zA = jyb.a(i, 0);
        RectF rectFC = ikh.c(ihuVar);
        boolean z = !zA && jyb.a(i, 1);
        jzj jzjVar = this.b;
        final fdat fdatVar = new fdat() { // from class: jug
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj, Object obj2) {
                return Boolean.valueOf(jyfVar.a(ikh.e((RectF) obj), ikh.e((RectF) obj2)));
            }
        };
        if (Build.VERSION.SDK_INT >= 34) {
            rangeForRect = jzjVar.e.getRangeForRect(rectFC, z ? new jzn(new jzu(jzjVar.r(), jzjVar.q())) : new GraphemeClusterSegmentFinder(jzjVar.r(), jzjVar.a), new Layout$TextInclusionStrategy() { // from class: jyv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final boolean isSegmentInside(RectF rectF, RectF rectF2) {
                    return ((Boolean) fdatVar.a(rectF, rectF2)).booleanValue();
                }
            });
        } else {
            Layout layout = jzjVar.e;
            jzb jzbVarP = jzjVar.p();
            if (z) {
                jzpVar = new jzu(jzjVar.r(), jzjVar.q());
            } else {
                CharSequence charSequenceR = jzjVar.r();
                jzpVar = Build.VERSION.SDK_INT >= 29 ? new jzp(charSequenceR, jzjVar.a) : new jzq(charSequenceR);
            }
            int lineForVertical = layout.getLineForVertical((int) rectFC.top);
            int[] iArr = null;
            if (rectFC.top <= jzjVar.c(lineForVertical) || (lineForVertical = lineForVertical + 1) < jzjVar.f) {
                int i3 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) rectFC.bottom);
                if (lineForVertical2 != 0) {
                    iA = jzk.a(jzjVar, layout, jzbVarP, i3, rectFC, jzpVar, fdatVar, true);
                    while (true) {
                        i2 = i3;
                        if (iA != -1 || i2 >= lineForVertical2) {
                            break;
                        }
                        i3 = i2 + 1;
                        iA = jzk.a(jzjVar, layout, jzbVarP, i3, rectFC, jzpVar, fdatVar, true);
                    }
                    if (iA != -1) {
                        int i4 = lineForVertical2;
                        int iA2 = jzk.a(jzjVar, layout, jzbVarP, i4, rectFC, jzpVar, fdatVar, false);
                        while (iA2 == -1 && i2 < i4) {
                            i4--;
                            iA2 = jzk.a(jzjVar, layout, jzbVarP, i4, rectFC, jzpVar, fdatVar, false);
                        }
                        if (iA2 != -1) {
                            iArr = new int[]{jzpVar.f(iA + 1), jzpVar.b(iA2 - 1)};
                        }
                    }
                } else if (rectFC.bottom >= jzjVar.e(0)) {
                    lineForVertical2 = 0;
                    iA = jzk.a(jzjVar, layout, jzbVarP, i3, rectFC, jzpVar, fdatVar, true);
                    while (true) {
                        i2 = i3;
                        if (iA != -1) {
                            break;
                        }
                        break;
                        break;
                        i3 = i2 + 1;
                        iA = jzk.a(jzjVar, layout, jzbVarP, i3, rectFC, jzpVar, fdatVar, true);
                    }
                    if (iA != -1) {
                    }
                }
            }
            rangeForRect = iArr;
        }
        if (rangeForRect == null) {
            return jyo.a;
        }
        long jA = jyp.a(rangeForRect[0], rangeForRect[1]);
        long j = jyo.a;
        return jA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kgc i() {
        return this.a.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jvi
    public final boolean j() {
        return this.b.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jvi
    public final int l(int i) {
        return this.b.s(i) ? 2 : 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jvi
    public final void m(ijb ijbVar, long j, iko ikoVar, khl khlVar, ina inaVar) {
        int i = i().a;
        kgc kgcVarI = i();
        kgcVarI.c(j);
        kgcVarI.e(ikoVar);
        kgcVarI.f(khlVar);
        kgcVarI.d(inaVar);
        kgcVarI.a(3);
        p(ijbVar);
        i().a(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jvi
    public final void n(ijb ijbVar, iiy iiyVar, float f, iko ikoVar, khl khlVar, ina inaVar) {
        int i = i().a;
        kgc kgcVarI = i();
        float f2 = f();
        float fB = b();
        kgcVarI.b(iiyVar, (Float.floatToRawIntBits(fB) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), f);
        kgcVarI.e(ikoVar);
        kgcVarI.f(khlVar);
        kgcVarI.d(inaVar);
        kgcVarI.a(3);
        p(ijbVar);
        i().a(i);
    }
}
