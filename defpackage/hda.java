package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hda {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final hdb a(float f, float f2, float f3, float f4, float f5, int[] iArr, float f6, int[] iArr2, float f7, int[] iArr3) {
        float fMax;
        float f8;
        float f9;
        hdb hdbVar;
        float f10;
        int[] iArr4 = iArr2;
        int[] iArr5 = iArr3;
        int i = 0;
        hdb hdbVar2 = null;
        int i2 = 0;
        int i3 = 1;
        while (i2 < iArr5.length) {
            int i4 = iArr5[i2];
            int length = iArr4.length;
            int i5 = i;
            while (i5 < length) {
                int i6 = iArr4[i5];
                for (int i7 = i; i7 <= 0; i7 = 1) {
                    int i8 = iArr[i];
                    float f11 = f - ((((i4 + i6) + i8) - 1) * f2);
                    float fE = fddu.e(f3, f4, f5);
                    float f12 = i4;
                    float f13 = i6;
                    float f14 = i8;
                    float f15 = f11 - (((f7 * f12) + (f6 * f13)) + (fE * f14));
                    if (i8 <= 0 || f15 <= 0.0f) {
                        if (i8 > 0 && f15 < 0.0f) {
                            fMax = Math.max(f15 / f14, f4 - fE);
                        }
                        if (i8 <= 0) {
                            fE = 0.0f;
                        }
                        float f16 = f13 / 2.0f;
                        f8 = (f11 - ((f14 + f16) * fE)) / (f16 + f12);
                        f9 = (f8 + fE) / 2.0f;
                        if (i6 > 0 && f8 != f7) {
                            f10 = (f7 - f8) * f12;
                            float fMin = Math.min(Math.abs(f10), 0.1f * f9 * f13);
                            float f17 = fMin / f13;
                            if (f10 <= 0.0f) {
                                f9 -= f17;
                                f8 += fMin / f12;
                            } else {
                                f9 += f17;
                                f8 -= fMin / f12;
                            }
                        }
                        int i9 = length;
                        int i10 = i4;
                        int i11 = i5;
                        int i12 = i3;
                        hdbVar = new hdb(i12, fE, i8, f9, i6, f8, i10);
                        if (hdbVar2 != null || hdbVar.a(f7) < hdbVar2.a(f7)) {
                            if (hdbVar.a(f7) != 0.0f) {
                                return hdbVar;
                            }
                            hdbVar2 = hdbVar;
                        }
                        i3 = i12 + 1;
                        length = i9;
                        i5 = i11;
                        i4 = i10;
                        i = 0;
                    } else {
                        fMax = Math.min(f15 / f14, f5 - fE);
                    }
                    fE += fMax;
                    if (i8 <= 0) {
                    }
                    float f162 = f13 / 2.0f;
                    f8 = (f11 - ((f14 + f162) * fE)) / (f162 + f12);
                    f9 = (f8 + fE) / 2.0f;
                    if (i6 > 0) {
                        f10 = (f7 - f8) * f12;
                        float fMin2 = Math.min(Math.abs(f10), 0.1f * f9 * f13);
                        float f172 = fMin2 / f13;
                        if (f10 <= 0.0f) {
                        }
                    }
                    int i92 = length;
                    int i102 = i4;
                    int i112 = i5;
                    int i122 = i3;
                    hdbVar = new hdb(i122, fE, i8, f9, i6, f8, i102);
                    if (hdbVar2 != null) {
                        if (hdbVar.a(f7) != 0.0f) {
                        }
                    }
                    i3 = i122 + 1;
                    length = i92;
                    i5 = i112;
                    i4 = i102;
                    i = 0;
                }
                i = 0;
                iArr4 = iArr2;
                i5++;
            }
            i2++;
            iArr4 = iArr2;
            iArr5 = iArr3;
            i = 0;
        }
        return hdbVar2;
    }
}
