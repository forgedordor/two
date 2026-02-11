package defpackage;

import com.android.vcard.VCardConfig;
import java.util.Objects;
import org.chromium.net.NetError;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ijg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float a(long j) {
        ilg ilgVarF = ije.f(j);
        long j2 = ilgVarF.b;
        if (!ilf.b(j2, 12884901888L)) {
            String strA = ilf.a(j2);
            Objects.toString(strA);
            ijs.a("The specified color must be encoded in an RGB color space. The supplied color space is ".concat(strA));
        }
        ilgVarF.getClass();
        ilt iltVar = ((imn) ilgVarF).p;
        float fA = (float) ((iltVar.a(ije.d(j)) * 0.2126d) + (iltVar.a(ije.c(j)) * 0.7152d) + (iltVar.a(ije.b(j)) * 0.0722d));
        if (fA < 0.0f) {
            fA = 0.0f;
        }
        if (fA > 1.0f) {
            return 1.0f;
        }
        return fA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int b(long j) {
        float[] fArr = ilo.a;
        return (int) (ije.e(j, ilo.e) >>> 32);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long c(int i) {
        long j = ije.a;
        return i << 32;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long d(long j) {
        long j2 = ije.a;
        return j << 32;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long e(int i, int i2, int i3, int i4) {
        return c(((i & 255) << 16) | ((i4 & 255) << 24) | ((i2 & 255) << 8) | (i3 & 255));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long f(float f, float f2, float f3, float f4, ilg ilgVar) {
        int i;
        int i2;
        int i3;
        float fB;
        float fA;
        int i4;
        int i5;
        int i6;
        int i7;
        float fB2;
        float fA2;
        int i8;
        int i9;
        int i10;
        if (ilgVar.f()) {
            float f5 = f4 < 0.0f ? 0.0f : f4;
            if (f5 > 1.0f) {
                f5 = 1.0f;
            }
            float f6 = (f5 * 255.0f) + 0.5f;
            float f7 = f < 0.0f ? 0.0f : f;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i11 = ((int) ((f7 * 255.0f) + 0.5f)) << 16;
            float f8 = f2 < 0.0f ? 0.0f : f2;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            float f9 = (f8 * 255.0f) + 0.5f;
            long j = ((((((int) f6) << 24) | i11) | (((int) f9) << 8)) | ((int) ((((f3 >= 0.0f ? f3 : 0.0f) <= 1.0f ? r4 : 1.0f) * 255.0f) + 0.5f))) << 32;
            long j2 = ije.a;
            return j;
        }
        long j3 = ilgVar.b;
        int i12 = ilgVar.c;
        if (i12 == -1) {
            ijs.a("Unknown color space, please use a color space in ColorSpaces");
        }
        float fB3 = ilgVar.b(0);
        float fA3 = ilgVar.a(0);
        if (f >= fB3) {
            fB3 = f;
        }
        if (fB3 <= fA3) {
            fA3 = fB3;
        }
        int iFloatToRawIntBits = Float.floatToRawIntBits(fA3);
        int i13 = iFloatToRawIntBits >> 13;
        int i14 = iFloatToRawIntBits & 8388607;
        int i15 = (iFloatToRawIntBits >>> 23) & 255;
        int i16 = (iFloatToRawIntBits >>> 31) << 15;
        if (i15 == 255) {
            i2 = i14 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i15 + NetError.ERR_NO_SSL_VERSIONS_ENABLED;
            if (i >= 31) {
                i2 = 0;
                i = 49;
            } else if (i > 0) {
                int i17 = i13 & 1023;
                if ((iFloatToRawIntBits & 4096) != 0) {
                    i3 = (((i << 10) | i17) + 1) | i16;
                    short s = (short) i3;
                    fB = ilgVar.b(1);
                    fA = ilgVar.a(1);
                    if (f2 >= fB) {
                        fB = f2;
                    }
                    if (fB <= fA) {
                        fA = fB;
                    }
                    int iFloatToRawIntBits2 = Float.floatToRawIntBits(fA);
                    int i18 = (iFloatToRawIntBits2 >>> 31) << 15;
                    i4 = (iFloatToRawIntBits2 >>> 23) & 255;
                    int i19 = iFloatToRawIntBits2 >> 13;
                    int i20 = iFloatToRawIntBits2 & 8388607;
                    if (i4 != 255) {
                        i6 = i20 != 0 ? 512 : 0;
                        i5 = 31;
                    } else {
                        i5 = i4 + NetError.ERR_NO_SSL_VERSIONS_ENABLED;
                        if (i5 >= 31) {
                            i6 = 0;
                            i5 = 49;
                        } else if (i5 > 0) {
                            int i21 = i19 & 1023;
                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                i7 = (((i5 << 10) | i21) + 1) | i18;
                                short s2 = (short) i7;
                                fB2 = ilgVar.b(2);
                                fA2 = ilgVar.a(2);
                                if (f3 >= fB2) {
                                    fB2 = f3;
                                }
                                if (fB2 <= fA2) {
                                    fA2 = fB2;
                                }
                                int iFloatToRawIntBits3 = Float.floatToRawIntBits(fA2);
                                int i22 = (iFloatToRawIntBits3 >>> 31) << 15;
                                i8 = (iFloatToRawIntBits3 >>> 23) & 255;
                                int i23 = iFloatToRawIntBits3 >> 13;
                                int i24 = 8388607 & iFloatToRawIntBits3;
                                if (i8 == 255) {
                                    i9 = i24 != 0 ? 512 : 0;
                                    i = 31;
                                } else {
                                    int i25 = i8 + NetError.ERR_NO_SSL_VERSIONS_ENABLED;
                                    if (i25 >= 31) {
                                        i9 = 0;
                                        i = 49;
                                    } else if (i25 > 0) {
                                        int i26 = i23 & 1023;
                                        if ((iFloatToRawIntBits3 & 4096) != 0) {
                                            i10 = (((i25 << 10) | i26) + 1) | i22;
                                            short s3 = (short) i10;
                                            float f10 = f4 >= 0.0f ? f4 : 0.0f;
                                            float f11 = f10 <= 1.0f ? 1.0f : f10;
                                            long j4 = s;
                                            long j5 = (65535 & s3) << 16;
                                            long j6 = ije.a;
                                            return (i12 & 63) | ((((int) ((f11 * 1023.0f) + 0.5f)) & 1023) << 6) | ((j4 & 65535) << 48) | ((s2 & 65535) << 32) | j5;
                                        }
                                        i9 = i26;
                                        i = i25;
                                    } else if (i25 >= -10) {
                                        int i27 = (i24 | VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT) >> (1 - i25);
                                        if ((i27 & 4096) != 0) {
                                            i27 += 8192;
                                        }
                                        i9 = i27 >> 13;
                                    } else {
                                        i9 = 0;
                                    }
                                }
                                i10 = i9 | (i << 10) | i22;
                                short s32 = (short) i10;
                                if (f4 >= 0.0f) {
                                }
                                if (f10 <= 1.0f) {
                                }
                                long j42 = s;
                                long j52 = (65535 & s32) << 16;
                                long j62 = ije.a;
                                return (i12 & 63) | ((((int) ((f11 * 1023.0f) + 0.5f)) & 1023) << 6) | ((j42 & 65535) << 48) | ((s2 & 65535) << 32) | j52;
                            }
                            i6 = i21;
                        } else if (i5 >= -10) {
                            int i28 = (i20 | VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT) >> (1 - i5);
                            if ((i28 & 4096) != 0) {
                                i28 += 8192;
                            }
                            i6 = i28 >> 13;
                            i5 = 0;
                        } else {
                            i6 = 0;
                            i5 = 0;
                        }
                    }
                    i7 = i6 | i18 | (i5 << 10);
                    short s22 = (short) i7;
                    fB2 = ilgVar.b(2);
                    fA2 = ilgVar.a(2);
                    if (f3 >= fB2) {
                    }
                    if (fB2 <= fA2) {
                    }
                    int iFloatToRawIntBits32 = Float.floatToRawIntBits(fA2);
                    int i222 = (iFloatToRawIntBits32 >>> 31) << 15;
                    i8 = (iFloatToRawIntBits32 >>> 23) & 255;
                    int i232 = iFloatToRawIntBits32 >> 13;
                    int i242 = 8388607 & iFloatToRawIntBits32;
                    if (i8 == 255) {
                    }
                    i10 = i9 | (i << 10) | i222;
                    short s322 = (short) i10;
                    if (f4 >= 0.0f) {
                    }
                    if (f10 <= 1.0f) {
                    }
                    long j422 = s;
                    long j522 = (65535 & s322) << 16;
                    long j622 = ije.a;
                    return (i12 & 63) | ((((int) ((f11 * 1023.0f) + 0.5f)) & 1023) << 6) | ((j422 & 65535) << 48) | ((s22 & 65535) << 32) | j522;
                }
                i2 = i17;
            } else if (i >= -10) {
                int i29 = (i14 | VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT) >> (1 - i);
                if ((i29 & 4096) != 0) {
                    i29 += 8192;
                }
                i2 = i29 >> 13;
                i = 0;
            } else {
                i2 = 0;
                i = 0;
            }
        }
        i3 = i2 | i16 | (i << 10);
        short s4 = (short) i3;
        fB = ilgVar.b(1);
        fA = ilgVar.a(1);
        if (f2 >= fB) {
        }
        if (fB <= fA) {
        }
        int iFloatToRawIntBits22 = Float.floatToRawIntBits(fA);
        int i182 = (iFloatToRawIntBits22 >>> 31) << 15;
        i4 = (iFloatToRawIntBits22 >>> 23) & 255;
        int i192 = iFloatToRawIntBits22 >> 13;
        int i202 = iFloatToRawIntBits22 & 8388607;
        if (i4 != 255) {
        }
        i7 = i6 | i182 | (i5 << 10);
        short s222 = (short) i7;
        fB2 = ilgVar.b(2);
        fA2 = ilgVar.a(2);
        if (f3 >= fB2) {
        }
        if (fB2 <= fA2) {
        }
        int iFloatToRawIntBits322 = Float.floatToRawIntBits(fA2);
        int i2222 = (iFloatToRawIntBits322 >>> 31) << 15;
        i8 = (iFloatToRawIntBits322 >>> 23) & 255;
        int i2322 = iFloatToRawIntBits322 >> 13;
        int i2422 = 8388607 & iFloatToRawIntBits322;
        if (i8 == 255) {
        }
        i10 = i9 | (i << 10) | i2222;
        short s3222 = (short) i10;
        if (f4 >= 0.0f) {
        }
        if (f10 <= 1.0f) {
        }
        long j4222 = s4;
        long j5222 = (65535 & s3222) << 16;
        long j6222 = ije.a;
        return (i12 & 63) | ((((int) ((f11 * 1023.0f) + 0.5f)) & 1023) << 6) | ((j4222 & 65535) << 48) | ((s222 & 65535) << 32) | j5222;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long g(float f, float f2, float f3, float f4, ilg ilgVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        if (ilgVar.f()) {
            long j = ((((((int) ((f4 * 255.0f) + 0.5f)) << 24) | (((int) ((f * 255.0f) + 0.5f)) << 16)) | (((int) ((f2 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f3) + 0.5f))) << 32;
            long j2 = ije.a;
            return j;
        }
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        int i10 = iFloatToRawIntBits >> 13;
        int i11 = iFloatToRawIntBits & 8388607;
        int i12 = (iFloatToRawIntBits >>> 23) & 255;
        int i13 = (iFloatToRawIntBits >>> 31) << 15;
        int i14 = 49;
        int i15 = 0;
        if (i12 == 255) {
            i2 = i11 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i12 + NetError.ERR_NO_SSL_VERSIONS_ENABLED;
            if (i >= 31) {
                i = 49;
                i2 = 0;
            } else if (i > 0) {
                int i16 = i10 & 1023;
                if ((iFloatToRawIntBits & 4096) != 0) {
                    i3 = (((i << 10) | i16) + 1) | i13;
                    short s = (short) i3;
                    int iFloatToRawIntBits2 = Float.floatToRawIntBits(f2);
                    int i17 = (iFloatToRawIntBits2 >>> 31) << 15;
                    i4 = (iFloatToRawIntBits2 >>> 23) & 255;
                    int i18 = iFloatToRawIntBits2 >> 13;
                    int i19 = iFloatToRawIntBits2 & 8388607;
                    if (i4 != 255) {
                        i6 = i19 != 0 ? 512 : 0;
                        i5 = 31;
                    } else {
                        i5 = i4 + NetError.ERR_NO_SSL_VERSIONS_ENABLED;
                        if (i5 >= 31) {
                            i5 = 49;
                            i6 = 0;
                        } else if (i5 > 0) {
                            int i20 = i18 & 1023;
                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                i7 = (((i5 << 10) | i20) + 1) | i17;
                                short s2 = (short) i7;
                                int iFloatToRawIntBits3 = Float.floatToRawIntBits(f3);
                                int i21 = (iFloatToRawIntBits3 >>> 31) << 15;
                                i8 = (iFloatToRawIntBits3 >>> 23) & 255;
                                int i22 = iFloatToRawIntBits3 >> 13;
                                int i23 = 8388607 & iFloatToRawIntBits3;
                                if (i8 != 255) {
                                    int i24 = i8 + NetError.ERR_NO_SSL_VERSIONS_ENABLED;
                                    if (i24 < 31) {
                                        if (i24 > 0) {
                                            int i25 = i22 & 1023;
                                            if ((iFloatToRawIntBits3 & 4096) != 0) {
                                                i9 = ((i25 | (i24 << 10)) + 1) | i21;
                                            } else {
                                                i15 = i25;
                                                i14 = i24;
                                            }
                                        } else if (i24 >= -10) {
                                            int i26 = (i23 | VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT) >> (1 - i24);
                                            if ((i26 & 4096) != 0) {
                                                i26 += 8192;
                                            }
                                            i14 = 0;
                                            i15 = i26 >> 13;
                                        } else {
                                            i14 = 0;
                                        }
                                    }
                                    float fMax = (Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f;
                                    long j3 = s2 & 65535;
                                    long j4 = ilgVar.c;
                                    long j5 = ije.a;
                                    return ((((short) i9) & 65535) << 16) | ((s & 65535) << 48) | (j3 << 32) | ((((int) fMax) & 1023) << 6) | (j4 & 63);
                                }
                                i15 = i23 == 0 ? 0 : 512;
                                i14 = 31;
                                i9 = (i14 << 10) | i21 | i15;
                                float fMax2 = (Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f;
                                long j32 = s2 & 65535;
                                long j42 = ilgVar.c;
                                long j52 = ije.a;
                                return ((((short) i9) & 65535) << 16) | ((s & 65535) << 48) | (j32 << 32) | ((((int) fMax2) & 1023) << 6) | (j42 & 63);
                            }
                            i6 = i20;
                        } else if (i5 >= -10) {
                            int i27 = (i19 | VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT) >> (1 - i5);
                            if ((i27 & 4096) != 0) {
                                i27 += 8192;
                            }
                            i6 = i27 >> 13;
                            i5 = 0;
                        } else {
                            i6 = 0;
                            i5 = 0;
                        }
                    }
                    i7 = i6 | i17 | (i5 << 10);
                    short s22 = (short) i7;
                    int iFloatToRawIntBits32 = Float.floatToRawIntBits(f3);
                    int i212 = (iFloatToRawIntBits32 >>> 31) << 15;
                    i8 = (iFloatToRawIntBits32 >>> 23) & 255;
                    int i222 = iFloatToRawIntBits32 >> 13;
                    int i232 = 8388607 & iFloatToRawIntBits32;
                    if (i8 != 255) {
                    }
                    i9 = (i14 << 10) | i212 | i15;
                    float fMax22 = (Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f;
                    long j322 = s22 & 65535;
                    long j422 = ilgVar.c;
                    long j522 = ije.a;
                    return ((((short) i9) & 65535) << 16) | ((s & 65535) << 48) | (j322 << 32) | ((((int) fMax22) & 1023) << 6) | (j422 & 63);
                }
                i2 = i16;
            } else if (i >= -10) {
                int i28 = (i11 | VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT) >> (1 - i);
                if ((i28 & 4096) != 0) {
                    i28 += 8192;
                }
                i2 = i28 >> 13;
                i = 0;
            } else {
                i2 = 0;
                i = 0;
            }
        }
        i3 = i2 | i13 | (i << 10);
        short s3 = (short) i3;
        int iFloatToRawIntBits22 = Float.floatToRawIntBits(f2);
        int i172 = (iFloatToRawIntBits22 >>> 31) << 15;
        i4 = (iFloatToRawIntBits22 >>> 23) & 255;
        int i182 = iFloatToRawIntBits22 >> 13;
        int i192 = iFloatToRawIntBits22 & 8388607;
        if (i4 != 255) {
        }
        i7 = i6 | i172 | (i5 << 10);
        short s222 = (short) i7;
        int iFloatToRawIntBits322 = Float.floatToRawIntBits(f3);
        int i2122 = (iFloatToRawIntBits322 >>> 31) << 15;
        i8 = (iFloatToRawIntBits322 >>> 23) & 255;
        int i2222 = iFloatToRawIntBits322 >> 13;
        int i2322 = 8388607 & iFloatToRawIntBits322;
        if (i8 != 255) {
        }
        i9 = (i14 << 10) | i2122 | i15;
        float fMax222 = (Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f;
        long j3222 = s222 & 65535;
        long j4222 = ilgVar.c;
        long j5222 = ije.a;
        return ((((short) i9) & 65535) << 16) | ((s3 & 65535) << 48) | (j3222 << 32) | ((((int) fMax222) & 1023) << 6) | (j4222 & 63);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long h(long j, long j2) {
        long jE = ije.e(j, ije.f(j2));
        float fA = ije.a(jE);
        float fD = ije.d(jE);
        float fD2 = ije.d(j2);
        float fA2 = ije.a(j2);
        float f = 1.0f - fA;
        float f2 = (fA2 * f) + fA;
        return g(f2 == 0.0f ? 0.0f : ((fD * fA) + ((fD2 * fA2) * f)) / f2, f2 == 0.0f ? 0.0f : ((ije.c(jE) * fA) + ((ije.c(j2) * fA2) * f)) / f2, f2 != 0.0f ? ((ije.b(jE) * fA) + ((ije.b(j2) * fA2) * f)) / f2 : 0.0f, f2, ije.f(j2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long i(long j, long j2, float f) {
        float[] fArr = ilo.a;
        ilg ilgVar = ilo.x;
        long jE = ije.e(j, ilgVar);
        long jE2 = ije.e(j2, ilgVar);
        float fA = ije.a(jE);
        float fD = ije.d(jE);
        float fC = ije.c(jE);
        float fB = ije.b(jE);
        float fA2 = ije.a(jE2);
        float fD2 = ije.d(jE2);
        float fC2 = ije.c(jE2);
        float fB2 = ije.b(jE2);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        return ije.e(g(kjx.b(fD, fD2, f), kjx.b(fC, fC2, f), kjx.b(fB, fB2, f), kjx.b(fA, fA2, f), ilgVar), ije.f(j2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ long j(float f, float f2, float f3, float f4, ilg ilgVar, int i) {
        if ((i & 16) != 0) {
            float[] fArr = ilo.a;
            ilgVar = ilo.e;
        }
        if ((i & 8) != 0) {
            f4 = 1.0f;
        }
        return f(f, f2, f3, f4, ilgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ long k(int i, int i2, int i3) {
        return e(i, i2, i3, 255);
    }
}
