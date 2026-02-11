package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ofe extends View implements ohl {
    public final List a;
    public List b;
    public float c;
    public off d;
    public float e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ofe(Context context) {
        super(context, null);
        this.a = new ArrayList();
        this.b = Collections.EMPTY_LIST;
        this.c = 0.0533f;
        this.d = off.a;
        this.e = 0.08f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:185:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x044f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        int i6;
        int i7;
        int i8;
        boolean z2;
        float f2;
        int i9;
        float f3;
        int i10;
        int iMax;
        int iMin;
        int iRound;
        ofe ofeVar = this;
        List list = ofeVar.b;
        if (list.isEmpty()) {
            return;
        }
        int height = ofeVar.getHeight();
        int paddingLeft = ofeVar.getPaddingLeft();
        int paddingTop = ofeVar.getPaddingTop();
        int width = ofeVar.getWidth() - ofeVar.getPaddingRight();
        int paddingBottom = height - ofeVar.getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i11 = paddingBottom - paddingTop;
        float fA = oho.a(0, ofeVar.c, height, i11);
        float f4 = 0.0f;
        if (fA > 0.0f) {
            int size = list.size();
            int i12 = 0;
            while (i12 < size) {
                mdu mduVarA = (mdu) list.get(i12);
                float f5 = f4;
                if (mduVarA.J != Integer.MIN_VALUE) {
                    mdt mdtVar = new mdt(mduVarA);
                    mdtVar.f = -3.4028235E38f;
                    mdtVar.g = Integer.MIN_VALUE;
                    mdtVar.c = null;
                    if (mduVarA.z == 0) {
                        mdtVar.c(1.0f - mduVarA.y, 0);
                    } else {
                        mdtVar.c((-mduVarA.y) - 1.0f, 1);
                    }
                    int i13 = mduVarA.A;
                    if (i13 == 0) {
                        mdtVar.e = 2;
                    } else if (i13 == 2) {
                        mdtVar.e = 0;
                    }
                    mduVarA = mdtVar.a();
                }
                float fA2 = oho.a(mduVarA.H, mduVarA.I, height, i11);
                ohk ohkVar = (ohk) ofeVar.a.get(i12);
                off offVar = ofeVar.d;
                List list2 = list;
                float f6 = ofeVar.e;
                Bitmap bitmap = mduVarA.x;
                if (bitmap == null) {
                    i = height;
                    z = true;
                } else {
                    i = height;
                    z = false;
                }
                if (z) {
                    i2 = i11;
                    if (TextUtils.isEmpty(mduVarA.u)) {
                        i6 = paddingLeft;
                        i7 = paddingTop;
                        i8 = width;
                        i4 = size;
                        i5 = i12;
                        z2 = false;
                        i12 = i5 + 1;
                        ofeVar = this;
                        f4 = f5;
                        list = list2;
                        height = i;
                        i11 = i2;
                        size = i4;
                        width = i8;
                        paddingLeft = i6;
                        paddingTop = i7;
                    } else {
                        i3 = mduVarA.F ? mduVarA.G : offVar.d;
                    }
                } else {
                    i2 = i11;
                    i3 = -16777216;
                }
                i4 = size;
                CharSequence charSequence = ohkVar.d;
                i5 = i12;
                CharSequence charSequence2 = mduVarA.u;
                if (charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2))) {
                    f = f6;
                    if (Objects.equals(ohkVar.e, mduVarA.v) && ohkVar.f == bitmap && ohkVar.g == mduVarA.y && ohkVar.h == mduVarA.z && Objects.equals(Integer.valueOf(ohkVar.i), Integer.valueOf(mduVarA.A)) && ohkVar.j == mduVarA.B && Objects.equals(Integer.valueOf(ohkVar.k), Integer.valueOf(mduVarA.C)) && ohkVar.l == mduVarA.D && ohkVar.m == mduVarA.E && ohkVar.n == offVar.b && ohkVar.o == offVar.c && ohkVar.p == i3 && ohkVar.r == offVar.e && ohkVar.q == offVar.f && Objects.equals(ohkVar.c.getTypeface(), offVar.g) && ohkVar.s == fA && ohkVar.t == fA2 && ohkVar.u == f && ohkVar.v == paddingLeft && ohkVar.w == paddingTop && ohkVar.x == width && ohkVar.y == paddingBottom) {
                        ohkVar.a(canvas, z);
                        i6 = paddingLeft;
                        i7 = paddingTop;
                        i8 = width;
                        z2 = false;
                        i12 = i5 + 1;
                        ofeVar = this;
                        f4 = f5;
                        list = list2;
                        height = i;
                        i11 = i2;
                        size = i4;
                        width = i8;
                        paddingLeft = i6;
                        paddingTop = i7;
                    }
                } else {
                    f = f6;
                }
                ohkVar.d = charSequence2;
                ohkVar.e = mduVarA.v;
                ohkVar.f = bitmap;
                ohkVar.g = mduVarA.y;
                ohkVar.h = mduVarA.z;
                ohkVar.i = mduVarA.A;
                ohkVar.j = mduVarA.B;
                ohkVar.k = mduVarA.C;
                ohkVar.l = mduVarA.D;
                ohkVar.m = mduVarA.E;
                ohkVar.n = offVar.b;
                ohkVar.o = offVar.c;
                ohkVar.p = i3;
                ohkVar.r = offVar.e;
                ohkVar.q = offVar.f;
                TextPaint textPaint = ohkVar.c;
                textPaint.setTypeface(offVar.g);
                ohkVar.s = fA;
                ohkVar.t = fA2;
                ohkVar.u = f;
                ohkVar.v = paddingLeft;
                ohkVar.w = paddingTop;
                ohkVar.x = width;
                ohkVar.y = paddingBottom;
                if (z) {
                    mee.f(ohkVar.d);
                    CharSequence charSequence3 = ohkVar.d;
                    SpannableStringBuilder spannableStringBuilder = charSequence3 instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence3 : new SpannableStringBuilder(charSequence3);
                    int i14 = ohkVar.x - ohkVar.v;
                    int i15 = ohkVar.y - ohkVar.w;
                    textPaint.setTextSize(ohkVar.s);
                    float f7 = ohkVar.s * 0.125f;
                    float f8 = ohkVar.l;
                    int i16 = (int) (f7 + 0.5f);
                    int i17 = i16 + i16;
                    int i18 = i14 - i17;
                    if (f8 != -3.4028235E38f) {
                        i18 = (int) (i18 * f8);
                    }
                    int i19 = i18;
                    if (i19 <= 0) {
                        mff.f("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
                        i6 = paddingLeft;
                        i7 = paddingTop;
                        i8 = width;
                    } else {
                        if (ohkVar.t > f5) {
                            i6 = paddingLeft;
                            i7 = paddingTop;
                            i10 = 0;
                            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) ohkVar.t), 0, spannableStringBuilder.length(), 16711680);
                        } else {
                            i6 = paddingLeft;
                            i7 = paddingTop;
                            i10 = 0;
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                        if (ohkVar.r == 1) {
                            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(i10, spannableStringBuilder2.length(), ForegroundColorSpan.class);
                            int i20 = 0;
                            for (int length = foregroundColorSpanArr.length; i20 < length; length = length) {
                                spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i20]);
                                i20++;
                            }
                        }
                        if (Color.alpha(ohkVar.o) > 0) {
                            int i21 = ohkVar.r;
                            if (i21 == 0 || i21 == 2) {
                                i8 = width;
                                spannableStringBuilder.setSpan(new BackgroundColorSpan(ohkVar.o), 0, spannableStringBuilder.length(), 16711680);
                            } else {
                                i8 = width;
                                spannableStringBuilder2.setSpan(new BackgroundColorSpan(ohkVar.o), 0, spannableStringBuilder2.length(), 16711680);
                            }
                        } else {
                            i8 = width;
                        }
                        Layout.Alignment alignment = ohkVar.e;
                        if (alignment == null) {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        Layout.Alignment alignment2 = alignment;
                        float f9 = ohkVar.a;
                        float f10 = ohkVar.b;
                        SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder;
                        ohkVar.z = new StaticLayout(spannableStringBuilder3, textPaint, i19, alignment2, f9, f10, true);
                        int height2 = ohkVar.z.getHeight();
                        int lineCount = ohkVar.z.getLineCount();
                        int i22 = 0;
                        int iMax2 = 0;
                        while (i22 < lineCount) {
                            iMax2 = Math.max((int) Math.ceil(ohkVar.z.getLineWidth(i22)), iMax2);
                            i22++;
                            height2 = height2;
                            spannableStringBuilder2 = spannableStringBuilder2;
                        }
                        SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder2;
                        int i23 = height2;
                        int i24 = (ohkVar.l == -3.4028235E38f || iMax2 >= i19) ? iMax2 : i19;
                        float f11 = ohkVar.j;
                        int i25 = i24 + i17;
                        if (f11 != -3.4028235E38f) {
                            int iRound2 = Math.round(i14 * f11);
                            int i26 = ohkVar.v;
                            int i27 = iRound2 + i26;
                            int i28 = ohkVar.k;
                            if (i28 == 1) {
                                i27 = ((i27 + i27) - i25) / 2;
                            } else if (i28 == 2) {
                                i27 -= i25;
                            }
                            iMax = Math.max(i27, i26);
                            iMin = Math.min(iMax + i25, ohkVar.x);
                        } else {
                            iMax = ohkVar.v + ((i14 - i25) / 2);
                            iMin = iMax + i25;
                        }
                        int i29 = iMin - iMax;
                        if (i29 <= 0) {
                            mff.f("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
                        } else {
                            float f12 = ohkVar.g;
                            if (f12 != -3.4028235E38f) {
                                if (ohkVar.h == 0) {
                                    iRound = Math.round(i15 * f12) + ohkVar.w;
                                    int i30 = ohkVar.i;
                                    if (i30 == 2) {
                                        iRound -= i23;
                                    } else if (i30 == 1) {
                                        iRound = ((iRound + iRound) - i23) / 2;
                                    }
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    int lineBottom = ohkVar.z.getLineBottom(0) - ohkVar.z.getLineTop(0);
                                    float f13 = ohkVar.g;
                                    float f14 = lineBottom;
                                    iRound = f13 >= f5 ? Math.round(f13 * f14) + ohkVar.w : (Math.round((f13 + 1.0f) * f14) + ohkVar.y) - i23;
                                }
                                int i31 = iRound + i23;
                                int i32 = ohkVar.y;
                                if (i31 > i32) {
                                    iRound = i32 - i23;
                                } else {
                                    int i33 = ohkVar.w;
                                    if (iRound < i33) {
                                        iRound = i33;
                                    }
                                }
                            } else {
                                z2 = false;
                                iRound = (ohkVar.y - i23) - ((int) (i15 * ohkVar.u));
                            }
                            ohkVar.z = new StaticLayout(spannableStringBuilder3, textPaint, i29, alignment2, f9, f10, true);
                            ohkVar.A = new StaticLayout(spannableStringBuilder4, textPaint, i29, alignment2, f9, f10, true);
                            ohkVar.B = iMax;
                            ohkVar.C = iRound;
                            ohkVar.D = i16;
                        }
                    }
                    z2 = false;
                } else {
                    i6 = paddingLeft;
                    i7 = paddingTop;
                    i8 = width;
                    z2 = false;
                    mee.f(ohkVar.f);
                    Bitmap bitmap2 = ohkVar.f;
                    int i34 = ohkVar.x;
                    int i35 = ohkVar.v;
                    int i36 = i34 - i35;
                    int i37 = ohkVar.y;
                    int i38 = ohkVar.w;
                    int i39 = i37 - i38;
                    float f15 = i35;
                    float f16 = i36;
                    float f17 = ohkVar.j * f16;
                    float f18 = i38;
                    float f19 = i39;
                    float f20 = ohkVar.g * f19;
                    int iRound3 = Math.round(f16 * ohkVar.l);
                    float f21 = ohkVar.m;
                    int iRound4 = f21 != -3.4028235E38f ? Math.round(f19 * f21) : Math.round(iRound3 * (bitmap2.getHeight() / bitmap2.getWidth()));
                    float f22 = f15 + f17;
                    int i40 = ohkVar.k;
                    if (i40 == 2) {
                        f2 = iRound3;
                    } else {
                        if (i40 == 1) {
                            f2 = iRound3 / 2;
                        }
                        float f23 = f18 + f20;
                        int iRound5 = Math.round(f22);
                        i9 = ohkVar.i;
                        if (i9 != 2) {
                            f3 = iRound4;
                        } else {
                            if (i9 == 1) {
                                f3 = iRound4 / 2;
                            }
                            int iRound6 = Math.round(f23);
                            ohkVar.E = new Rect(iRound5, iRound6, iRound3 + iRound5, iRound4 + iRound6);
                        }
                        f23 -= f3;
                        int iRound62 = Math.round(f23);
                        ohkVar.E = new Rect(iRound5, iRound62, iRound3 + iRound5, iRound4 + iRound62);
                    }
                    f22 -= f2;
                    float f232 = f18 + f20;
                    int iRound52 = Math.round(f22);
                    i9 = ohkVar.i;
                    if (i9 != 2) {
                    }
                    f232 -= f3;
                    int iRound622 = Math.round(f232);
                    ohkVar.E = new Rect(iRound52, iRound622, iRound3 + iRound52, iRound4 + iRound622);
                }
                ohkVar.a(canvas, z);
                i12 = i5 + 1;
                ofeVar = this;
                f4 = f5;
                list = list2;
                height = i;
                i11 = i2;
                size = i4;
                width = i8;
                paddingLeft = i6;
                paddingTop = i7;
            }
        }
    }
}
