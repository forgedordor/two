package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import android.util.DisplayMetrics;
import j$.util.function.DoubleUnaryOperator$CC;
import java.util.function.DoubleUnaryOperator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ijr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ ijp a(int i, int i2, int i3) {
        ColorSpace colorSpace;
        ColorSpace rgb;
        float[] fArr = ilo.a;
        boolean zB = ijq.b(i3, 0);
        imn imnVar = ilo.e;
        Bitmap.Config config = zB ? Bitmap.Config.ARGB_8888 : ijq.b(i3, 1) ? Bitmap.Config.ALPHA_8 : ijq.b(i3, 2) ? Bitmap.Config.RGB_565 : ijq.b(i3, 3) ? Bitmap.Config.RGBA_F16 : ijq.b(i3, 4) ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
        if (fdbq.f(imnVar, imnVar)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (fdbq.f(imnVar, ilo.q)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (fdbq.f(imnVar, ilo.r)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (fdbq.f(imnVar, ilo.o)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (fdbq.f(imnVar, ilo.j)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (fdbq.f(imnVar, ilo.i)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (fdbq.f(imnVar, ilo.t)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (fdbq.f(imnVar, ilo.s)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (fdbq.f(imnVar, ilo.k)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (fdbq.f(imnVar, ilo.l)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (fdbq.f(imnVar, ilo.g)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (fdbq.f(imnVar, ilo.h)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (fdbq.f(imnVar, ilo.f)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (fdbq.f(imnVar, ilo.m)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (fdbq.f(imnVar, ilo.p)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else {
            if (!fdbq.f(imnVar, ilo.n)) {
                if (Build.VERSION.SDK_INT >= 34) {
                    colorSpace = fdbq.f(imnVar, ilo.v) ? ColorSpace.get(ColorSpace.Named.BT2020_HLG) : fdbq.f(imnVar, ilo.w) ? ColorSpace.get(ColorSpace.Named.BT2020_PQ) : null;
                    if (colorSpace != null) {
                    }
                } else if (imnVar instanceof imn) {
                    float[] fArrA = imnVar.d.a();
                    imp impVar = imnVar.g;
                    ColorSpace.Rgb.TransferParameters transferParameters = impVar != null ? new ColorSpace.Rgb.TransferParameters(impVar.b, impVar.c, impVar.d, impVar.e, impVar.f, impVar.g, impVar.a) : null;
                    if (transferParameters != null) {
                        rgb = new ColorSpace.Rgb(imnVar.a, imnVar.h, fArrA, transferParameters);
                    } else {
                        String str = imnVar.a;
                        float[] fArr2 = imnVar.h;
                        final fdap fdapVar = imnVar.l;
                        DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: iji
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ DoubleUnaryOperator andThen(DoubleUnaryOperator doubleUnaryOperator2) {
                                return DoubleUnaryOperator$CC.$default$andThen(this, doubleUnaryOperator2);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d) {
                                return ((Number) fdapVar.invoke(Double.valueOf(d))).doubleValue();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ DoubleUnaryOperator compose(DoubleUnaryOperator doubleUnaryOperator2) {
                                return DoubleUnaryOperator$CC.$default$compose(this, doubleUnaryOperator2);
                            }
                        };
                        final fdap fdapVar2 = imnVar.o;
                        rgb = new ColorSpace.Rgb(str, fArr2, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: ijj
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ DoubleUnaryOperator andThen(DoubleUnaryOperator doubleUnaryOperator2) {
                                return DoubleUnaryOperator$CC.$default$andThen(this, doubleUnaryOperator2);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d) {
                                return ((Number) fdapVar2.invoke(Double.valueOf(d))).doubleValue();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ DoubleUnaryOperator compose(DoubleUnaryOperator doubleUnaryOperator2) {
                                return DoubleUnaryOperator$CC.$default$compose(this, doubleUnaryOperator2);
                            }
                        }, imnVar.e, imnVar.f);
                    }
                } else {
                    colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                }
                return new iif(Bitmap.createBitmap((DisplayMetrics) null, i, i2, config, true, rgb));
            }
            colorSpace = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        rgb = colorSpace;
        return new iif(Bitmap.createBitmap((DisplayMetrics) null, i, i2, config, true, rgb));
    }
}
