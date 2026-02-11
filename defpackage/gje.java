package defpackage;

import android.R;
import android.content.Context;
import android.os.Build;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gje {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01f3, code lost:
    
        if (r53 > 100.01d) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f7, code lost:
    
        if (r55 > 100.01d) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01fb, code lost:
    
        if (r57 <= 100.01d) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01fe, code lost:
    
        r0 = defpackage.hlg.e(r53, r55, r57);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long a(long j, float f) {
        int iA;
        float f2;
        float f3;
        double d;
        double d2;
        int i;
        int i2;
        int iA2;
        int iB;
        double[] dArr;
        double d3 = f;
        if ((d3 < 1.0E-4d) || (d3 > 99.9999d)) {
            float[][] fArr = hlg.a;
            return ijg.c(hlg.f(d3));
        }
        hlf hlfVarA = hle.a(ijg.b(j));
        float f4 = hlfVarA.a;
        float f5 = hlfVarA.b;
        hlh hlhVar = hlh.a;
        double d4 = f5;
        double d5 = 1.0d;
        if (fdbq.f(hlhVar, hlhVar)) {
            double d6 = f4;
            double[][] dArr2 = hli.a;
            if (d4 < 1.0E-4d || d3 < 1.0E-4d || d3 > 99.9999d) {
                float[][] fArr2 = hlg.a;
                iA = hlg.f(d3);
            } else {
                double d7 = d6 % 360.0d;
                if (d7 < 0.0d) {
                    d7 += 360.0d;
                }
                double radians = Math.toRadians(d7);
                float[][] fArr3 = hlg.a;
                double d8 = hlg.d(d3);
                double dSqrt = Math.sqrt(d8) * 11.0d;
                double dPow = 1.0d / Math.pow(1.64d - Math.pow(0.29d, hlhVar.b), 0.73d);
                double dCos = Math.cos(radians + 2.0d) + 3.8d;
                double d9 = hlhVar.e;
                double dSin = Math.sin(radians);
                double dCos2 = Math.cos(radians);
                int i3 = 0;
                while (true) {
                    d = d5;
                    if (i3 >= 5) {
                        d2 = d8;
                        i = 1;
                        i2 = 2;
                        break;
                    }
                    double d10 = dPow;
                    double d11 = dSqrt / 100.0d;
                    double d12 = d4;
                    double dSqrt2 = ((d4 == 0.0d || dSqrt == 0.0d) ? 0.0d : d4 / Math.sqrt(d11)) * d10;
                    float f6 = hlhVar.f;
                    i2 = 2;
                    i = 1;
                    double d13 = hlhVar.j;
                    d2 = d8;
                    double d14 = hlhVar.c;
                    double dPow2 = Math.pow(dSqrt2, 1.1111111111111112d);
                    double dPow3 = (Math.pow(d11, 1.4492752421330515d / d13) * d14) / hlhVar.d;
                    double d15 = (((0.305d + dPow3) * 23.0d) * dPow2) / ((((((0.25d * dCos) * 3846.153846153846d) * d9) * 23.0d) + ((dPow2 * 11.0d) * dCos2)) + ((dPow2 * 108.0d) * dSin));
                    double d16 = d15 * dCos2;
                    double d17 = d15 * dSin;
                    double d18 = dPow3 * 460.0d;
                    double dC = hli.c((((451.0d * d16) + d18) + (288.0d * d17)) / 1403.0d);
                    double dC2 = hli.c(((d18 - (891.0d * d16)) - (261.0d * d17)) / 1403.0d);
                    double dC3 = hli.c(((d18 - (d16 * 220.0d)) - (d17 * 6300.0d)) / 1403.0d);
                    double[][] dArr3 = hli.a;
                    double[] dArr4 = dArr3[0];
                    double d19 = dArr4[0] * dC;
                    double d20 = dArr4[1] * dC2;
                    double d21 = dArr4[2] * dC3;
                    double[] dArr5 = dArr3[1];
                    double d22 = dArr5[0] * dC;
                    double d23 = dArr5[1] * dC2;
                    double d24 = dArr5[2] * dC3;
                    double[] dArr6 = dArr3[2];
                    double d25 = dC * dArr6[0];
                    double d26 = dC2 * dArr6[1];
                    double d27 = dC3 * dArr6[2];
                    double d28 = d19 + d20 + d21;
                    if (d28 < 0.0d) {
                        break;
                    }
                    double d29 = d22 + d23 + d24;
                    if (d29 < 0.0d) {
                        break;
                    }
                    double d30 = d25 + d26 + d27;
                    if (d30 < 0.0d) {
                        break;
                    }
                    double[] dArr7 = hli.b;
                    double d31 = (dArr7[0] * d28) + (dArr7[1] * d29) + (dArr7[2] * d30);
                    if (d31 <= 0.0d) {
                        break;
                    }
                    if (i3 == 4) {
                        break;
                    }
                    double d32 = d31 - d2;
                    if (Math.abs(d32) < 0.002d) {
                        break;
                    }
                    dSqrt -= (d32 * dSqrt) / (d31 + d31);
                    i3++;
                    d5 = d;
                    dPow = d10;
                    d4 = d12;
                    d8 = d2;
                }
                iA = 0;
                if (iA == 0) {
                    double[] dArr8 = new double[3];
                    dArr8[0] = -1.0d;
                    dArr8[i] = -1.0d;
                    dArr8[i2] = -1.0d;
                    boolean z = false;
                    int i4 = 0;
                    double[] dArr9 = dArr8;
                    int i5 = i;
                    double d33 = 0.0d;
                    double d34 = 0.0d;
                    while (i4 < 12) {
                        double[] dArr10 = hli.b;
                        double d35 = dArr10[0];
                        double d36 = dArr10[i];
                        double d37 = dArr10[i2];
                        int i6 = i4 % 4;
                        double d38 = i4 % 2 == 0 ? 0.0d : 100.0d;
                        double d39 = i6 <= i ? 0.0d : 100.0d;
                        if (i4 < 4) {
                            double d40 = ((d2 - (d36 * d39)) - (d37 * d38)) / d35;
                            if (hli.d(d40)) {
                                dArr = new double[3];
                                dArr[0] = d40;
                                dArr[1] = d39;
                                dArr[i2] = d38;
                            } else {
                                dArr = new double[3];
                                dArr[0] = -1.0d;
                                dArr[1] = -1.0d;
                                dArr[i2] = -1.0d;
                            }
                        } else if (i4 < 8) {
                            double d41 = ((d2 - (d35 * d38)) - (d37 * d39)) / d36;
                            if (hli.d(d41)) {
                                dArr = new double[3];
                                dArr[0] = d38;
                                dArr[1] = d41;
                                dArr[i2] = d39;
                            } else {
                                dArr = new double[3];
                                dArr[0] = -1.0d;
                                dArr[1] = -1.0d;
                                dArr[i2] = -1.0d;
                            }
                        } else {
                            double d42 = ((d2 - (d35 * d39)) - (d36 * d38)) / d37;
                            if (hli.d(d42)) {
                                dArr = new double[3];
                                dArr[0] = d39;
                                dArr[1] = d38;
                                dArr[i2] = d42;
                            } else {
                                dArr = new double[3];
                                dArr[0] = -1.0d;
                                dArr[1] = -1.0d;
                                dArr[i2] = -1.0d;
                            }
                        }
                        double[] dArr11 = dArr;
                        if (dArr11[0] >= 0.0d) {
                            double dG = hli.g(dArr11);
                            if (!z) {
                                dArr8 = dArr11;
                                dArr9 = dArr8;
                                d33 = dG;
                                d34 = d33;
                            } else if (i5 != 0 || hli.f(d34, dG, d33)) {
                                i5 = 0;
                                if (hli.f(d34, radians, dG)) {
                                    dArr9 = dArr11;
                                    d33 = dG;
                                } else {
                                    dArr8 = dArr11;
                                    d34 = dG;
                                }
                            } else {
                                i5 = 0;
                            }
                            z = true;
                        }
                        i4++;
                        i = 1;
                    }
                    double[][] dArr12 = new double[i2][];
                    dArr12[0] = dArr8;
                    dArr12[1] = dArr9;
                    double[] dArr13 = dArr12[0];
                    double dG2 = hli.g(dArr13);
                    double[] dArr14 = dArr12[1];
                    for (int i7 = 0; i7 < 3; i7++) {
                        double d43 = dArr13[i7];
                        double d44 = dArr14[i7];
                        if (d43 != d44) {
                            if (d43 < d44) {
                                iA2 = hli.b(hli.e(d43));
                                iB = hli.a(hli.e(dArr14[i7]));
                            } else {
                                iA2 = hli.a(hli.e(d43));
                                iB = hli.b(hli.e(dArr14[i7]));
                            }
                            double d45 = dG2;
                            for (int i8 = 0; i8 < 8 && Math.abs(iB - iA2) > d; i8++) {
                                int iFloor = (int) Math.floor((iA2 + iB) / 2.0d);
                                double d46 = hli.c[iFloor];
                                double d47 = dArr13[i7];
                                double d48 = dArr14[i7];
                                if (d48 != d47) {
                                    d48 = (d46 - d47) / (d48 - d47);
                                }
                                double d49 = dArr13[0];
                                double d50 = dArr13[1];
                                double d51 = dArr13[2];
                                double[] dArr15 = {d49 + ((dArr14[0] - d49) * d48), d50 + ((dArr14[1] - d50) * d48), d51 + ((dArr14[2] - d51) * d48)};
                                double dG3 = hli.g(dArr15);
                                boolean zF = hli.f(d45, radians, dG3);
                                if (true == zF) {
                                    iB = iFloor;
                                }
                                if (true != zF) {
                                    iA2 = iFloor;
                                }
                                if (true == zF) {
                                    dArr14 = dArr15;
                                }
                                if (true != zF) {
                                    d45 = dG3;
                                }
                                if (true != zF) {
                                    dArr13 = dArr15;
                                }
                            }
                            dG2 = d45;
                        }
                    }
                    iA = hlg.e((dArr13[0] + dArr14[0]) / 2.0d, (dArr13[1] + dArr14[1]) / 2.0d, (dArr13[2] + dArr14[2]) / 2.0d);
                }
            }
        } else if (d4 < 1.0d || Math.round(f) <= 0.0d || Math.round(f) >= 100.0d) {
            float[][] fArr4 = hlg.a;
            iA = hlg.a(f);
        } else {
            float f7 = 0.0f;
            float fMin = f4 < 0.0f ? 0.0f : Math.min(360.0f, f4);
            float f8 = 0.0f;
            float f9 = f5;
            hlf hlfVar = null;
            boolean z2 = true;
            while (true) {
                if (Math.abs(f8 - f5) >= 0.4000000059604645d) {
                    float f10 = 1000.0f;
                    float f11 = f7;
                    float f12 = f11;
                    float f13 = 1000.0f;
                    float f14 = 100.0f;
                    hlf hlfVar2 = null;
                    while (true) {
                        f2 = f5;
                        if (Math.abs(f12 - f14) <= 0.009999999776482582d) {
                            f3 = 2.0f;
                            break;
                        }
                        float f15 = ((f14 - f12) / 2.0f) + f12;
                        int iA3 = hle.b(f15, f9, fMin).a(hlhVar);
                        float[][] fArr5 = hlg.a;
                        f3 = 2.0f;
                        double dB = hlg.b((iA3 >> 16) & 255);
                        float fB = hlg.b((iA3 >> 8) & 255);
                        float fB2 = hlg.b(iA3 & 255);
                        double[] dArr16 = hlg.d[1];
                        float f16 = ((float) (((dB * dArr16[0]) + (fB * dArr16[1])) + (fB2 * dArr16[2]))) / 100.0f;
                        float fCbrt = f16 <= 0.008856452f ? f16 * 903.2963f : (((float) Math.cbrt(f16)) * 116.0f) - 16.0f;
                        float fAbs = (float) Math.abs(f - r0);
                        if (fAbs < 0.2f) {
                            hlf hlfVarA2 = hle.a(iA3);
                            hlf hlfVarB = hle.b(hlfVarA2.c, hlfVarA2.b, fMin);
                            float f17 = hlfVarA2.d;
                            float f18 = hlfVarB.d;
                            float f19 = hlfVarA2.e;
                            float f20 = hlfVarB.e;
                            float f21 = hlfVarA2.f - hlfVarB.f;
                            float f22 = f19 - f20;
                            float f23 = f17 - f18;
                            float fPow = (float) (Math.pow(Math.sqrt((f23 * f23) + (f22 * f22) + (f21 * f21)), 0.63d) * 1.41d);
                            if (fPow <= 1.0f) {
                                f13 = fPow;
                                hlfVar2 = hlfVarA2;
                                f10 = fAbs;
                            }
                        }
                        if (f10 == f11 && f13 == f11) {
                            break;
                        }
                        if (fCbrt < f) {
                            f5 = f2;
                            f12 = f15;
                        } else {
                            f5 = f2;
                            f14 = f15;
                        }
                    }
                    hlf hlfVar3 = hlfVar2;
                    if (!z2) {
                        if (hlfVar3 != null) {
                            hlfVar = hlfVar3;
                        }
                        if (hlfVar3 != null) {
                            f8 = f9;
                        }
                        f5 = hlfVar3 == null ? f9 : f2;
                        f9 = f8 + ((f5 - f8) / f3);
                        f7 = f11;
                    } else {
                        if (hlfVar3 != null) {
                            iA = hlfVar3.a(hlhVar);
                            break;
                        }
                        f9 = f8 + ((f2 - f8) / f3);
                        z2 = false;
                        f7 = f11;
                        f5 = f2;
                    }
                } else if (hlfVar == null) {
                    float[][] fArr6 = hlg.a;
                    iA = hlg.a(f);
                } else {
                    iA = hlfVar.a(hlhVar);
                }
            }
        }
        return ijg.c(iA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final gda b(Context context) {
        if (Build.VERSION.SDK_INT < 34) {
            hbp hbpVarD = d(context);
            long j = hbpVarD.x;
            long j2 = hbpVarD.A;
            long j3 = hbpVarD.z;
            long j4 = hbpVarD.w;
            long j5 = hbpVarD.y;
            long j6 = hbpVarD.E;
            long j7 = hbpVarD.H;
            long j8 = hbpVarD.G;
            long j9 = hbpVarD.D;
            long j10 = hbpVarD.L;
            long j11 = hbpVarD.O;
            long j12 = hbpVarD.N;
            long j13 = hbpVarD.K;
            long j14 = hbpVarD.s;
            long j15 = hbpVarD.g;
            long j16 = hbpVarD.l;
            return gdd.d(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j14, j15, j16, hbpVarD.i, j, j15, hbpVarD.o, 0L, 0L, 0L, 0L, hbpVarD.j, j16, hbpVarD.u, hbpVarD.m, hbpVarD.q, hbpVarD.p, hbpVarD.n, hbpVarD.r, hbpVarD.t, j14, 62914560, 0);
        }
        long jA = gcz.a(context, R.color.system_primary_dark);
        long jA2 = gcz.a(context, R.color.system_on_primary_dark);
        long jA3 = gcz.a(context, R.color.system_primary_container_dark);
        long jA4 = gcz.a(context, R.color.system_on_primary_container_dark);
        long jA5 = gcz.a(context, R.color.system_primary_light);
        long jA6 = gcz.a(context, R.color.system_secondary_dark);
        long jA7 = gcz.a(context, R.color.system_on_secondary_dark);
        long jA8 = gcz.a(context, R.color.system_secondary_container_dark);
        long jA9 = gcz.a(context, R.color.system_on_secondary_container_dark);
        long jA10 = gcz.a(context, R.color.system_tertiary_dark);
        long jA11 = gcz.a(context, R.color.system_on_tertiary_dark);
        long jA12 = gcz.a(context, R.color.system_tertiary_container_dark);
        long jA13 = gcz.a(context, R.color.system_on_tertiary_container_dark);
        long jA14 = gcz.a(context, R.color.system_background_dark);
        long jA15 = gcz.a(context, R.color.system_on_background_dark);
        long jA16 = gcz.a(context, R.color.system_surface_dark);
        long jA17 = gcz.a(context, R.color.system_on_surface_dark);
        long jA18 = gcz.a(context, R.color.system_surface_variant_dark);
        long jA19 = gcz.a(context, R.color.system_on_surface_variant_dark);
        long jA20 = gcz.a(context, R.color.system_surface_light);
        long jA21 = gcz.a(context, R.color.system_on_surface_light);
        long jA22 = gcz.a(context, R.color.system_outline_dark);
        long jA23 = gcz.a(context, R.color.system_outline_variant_dark);
        long jA24 = gcz.a(context, R.color.system_surface_bright_dark);
        long jA25 = gcz.a(context, R.color.system_surface_dim_dark);
        return gdd.d(jA, jA2, jA3, jA4, jA5, jA6, jA7, jA8, jA9, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, gcz.a(context, R.color.system_primary_dark), jA20, jA21, 0L, 0L, 0L, 0L, jA22, jA23, 0L, jA24, gcz.a(context, R.color.system_surface_container_dark), gcz.a(context, R.color.system_surface_container_high_dark), gcz.a(context, R.color.system_surface_container_highest_dark), gcz.a(context, R.color.system_surface_container_low_dark), gcz.a(context, R.color.system_surface_container_lowest_dark), jA25, 331350016, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final gda c(Context context) {
        if (Build.VERSION.SDK_INT < 34) {
            hbp hbpVarD = d(context);
            long j = hbpVarD.y;
            long j2 = hbpVarD.v;
            long j3 = hbpVarD.w;
            long j4 = hbpVarD.B;
            long j5 = hbpVarD.x;
            long j6 = hbpVarD.F;
            long j7 = hbpVarD.C;
            long j8 = hbpVarD.D;
            long j9 = hbpVarD.I;
            long j10 = hbpVarD.M;
            long j11 = hbpVarD.J;
            long j12 = hbpVarD.K;
            long j13 = hbpVarD.P;
            long j14 = hbpVarD.b;
            long j15 = hbpVarD.r;
            long j16 = hbpVarD.g;
            return gdd.e(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j14, j15, j16, hbpVarD.l, j, hbpVarD.o, hbpVarD.d, 0L, 0L, 0L, 0L, hbpVarD.k, hbpVarD.i, hbpVarD.u, j14, hbpVarD.e, hbpVarD.f, j16, hbpVarD.c, hbpVarD.a, hbpVarD.h, 62914560, 0);
        }
        long jA = gcz.a(context, R.color.system_primary_light);
        long jA2 = gcz.a(context, R.color.system_on_primary_light);
        long jA3 = gcz.a(context, R.color.system_primary_container_light);
        long jA4 = gcz.a(context, R.color.system_on_primary_container_light);
        long jA5 = gcz.a(context, R.color.system_primary_dark);
        long jA6 = gcz.a(context, R.color.system_secondary_light);
        long jA7 = gcz.a(context, R.color.system_on_secondary_light);
        long jA8 = gcz.a(context, R.color.system_secondary_container_light);
        long jA9 = gcz.a(context, R.color.system_on_secondary_container_light);
        long jA10 = gcz.a(context, R.color.system_tertiary_light);
        long jA11 = gcz.a(context, R.color.system_on_tertiary_light);
        long jA12 = gcz.a(context, R.color.system_tertiary_container_light);
        long jA13 = gcz.a(context, R.color.system_on_tertiary_container_light);
        long jA14 = gcz.a(context, R.color.system_background_light);
        long jA15 = gcz.a(context, R.color.system_on_background_light);
        long jA16 = gcz.a(context, R.color.system_surface_light);
        long jA17 = gcz.a(context, R.color.system_on_surface_light);
        long jA18 = gcz.a(context, R.color.system_surface_variant_light);
        long jA19 = gcz.a(context, R.color.system_on_surface_variant_light);
        long jA20 = gcz.a(context, R.color.system_surface_dark);
        long jA21 = gcz.a(context, R.color.system_on_surface_dark);
        long jA22 = gcz.a(context, R.color.system_outline_light);
        long jA23 = gcz.a(context, R.color.system_outline_variant_light);
        long jA24 = gcz.a(context, R.color.system_surface_bright_light);
        long jA25 = gcz.a(context, R.color.system_surface_dim_light);
        return gdd.e(jA, jA2, jA3, jA4, jA5, jA6, jA7, jA8, jA9, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, gcz.a(context, R.color.system_primary_light), jA20, jA21, 0L, 0L, 0L, 0L, jA22, jA23, 0L, jA24, gcz.a(context, R.color.system_surface_container_light), gcz.a(context, R.color.system_surface_container_high_light), gcz.a(context, R.color.system_surface_container_highest_light), gcz.a(context, R.color.system_surface_container_low_light), gcz.a(context, R.color.system_surface_container_lowest_light), jA25, 331350016, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final hbp d(Context context) {
        gcz.a(context, R.color.system_neutral1_0);
        gcz.a(context, R.color.system_neutral1_10);
        a(gcz.a(context, R.color.system_neutral1_600), 98.0f);
        a(gcz.a(context, R.color.system_neutral1_600), 96.0f);
        gcz.a(context, R.color.system_neutral1_50);
        a(gcz.a(context, R.color.system_neutral1_600), 94.0f);
        a(gcz.a(context, R.color.system_neutral1_600), 92.0f);
        gcz.a(context, R.color.system_neutral1_100);
        a(gcz.a(context, R.color.system_neutral1_600), 87.0f);
        gcz.a(context, R.color.system_neutral1_200);
        gcz.a(context, R.color.system_neutral1_300);
        gcz.a(context, R.color.system_neutral1_400);
        gcz.a(context, R.color.system_neutral1_500);
        gcz.a(context, R.color.system_neutral1_600);
        gcz.a(context, R.color.system_neutral1_700);
        a(gcz.a(context, R.color.system_neutral1_600), 24.0f);
        a(gcz.a(context, R.color.system_neutral1_600), 22.0f);
        gcz.a(context, R.color.system_neutral1_800);
        a(gcz.a(context, R.color.system_neutral1_600), 17.0f);
        a(gcz.a(context, R.color.system_neutral1_600), 12.0f);
        gcz.a(context, R.color.system_neutral1_900);
        a(gcz.a(context, R.color.system_neutral1_600), 6.0f);
        a(gcz.a(context, R.color.system_neutral1_600), 4.0f);
        gcz.a(context, R.color.system_neutral1_1000);
        long jA = gcz.a(context, R.color.system_neutral2_0);
        gcz.a(context, R.color.system_neutral2_10);
        long jA2 = a(gcz.a(context, R.color.system_neutral2_600), 98.0f);
        long jA3 = a(gcz.a(context, R.color.system_neutral2_600), 96.0f);
        long jA4 = gcz.a(context, R.color.system_neutral2_50);
        long jA5 = a(gcz.a(context, R.color.system_neutral2_600), 94.0f);
        long jA6 = a(gcz.a(context, R.color.system_neutral2_600), 92.0f);
        long jA7 = gcz.a(context, R.color.system_neutral2_100);
        long jA8 = a(gcz.a(context, R.color.system_neutral2_600), 87.0f);
        long jA9 = gcz.a(context, R.color.system_neutral2_200);
        gcz.a(context, R.color.system_neutral2_300);
        long jA10 = gcz.a(context, R.color.system_neutral2_400);
        long jA11 = gcz.a(context, R.color.system_neutral2_500);
        gcz.a(context, R.color.system_neutral2_600);
        long jA12 = gcz.a(context, R.color.system_neutral2_700);
        long jA13 = a(gcz.a(context, R.color.system_neutral2_600), 24.0f);
        long jA14 = a(gcz.a(context, R.color.system_neutral2_600), 22.0f);
        long jA15 = gcz.a(context, R.color.system_neutral2_800);
        long jA16 = a(gcz.a(context, R.color.system_neutral2_600), 17.0f);
        long jA17 = a(gcz.a(context, R.color.system_neutral2_600), 12.0f);
        long jA18 = gcz.a(context, R.color.system_neutral2_900);
        long jA19 = a(gcz.a(context, R.color.system_neutral2_600), 6.0f);
        long jA20 = a(gcz.a(context, R.color.system_neutral2_600), 4.0f);
        long jA21 = gcz.a(context, R.color.system_neutral2_1000);
        long jA22 = gcz.a(context, R.color.system_accent1_0);
        gcz.a(context, R.color.system_accent1_10);
        gcz.a(context, R.color.system_accent1_50);
        long jA23 = gcz.a(context, R.color.system_accent1_100);
        long jA24 = gcz.a(context, R.color.system_accent1_200);
        gcz.a(context, R.color.system_accent1_300);
        gcz.a(context, R.color.system_accent1_400);
        gcz.a(context, R.color.system_accent1_500);
        long jA25 = gcz.a(context, R.color.system_accent1_600);
        long jA26 = gcz.a(context, R.color.system_accent1_700);
        long jA27 = gcz.a(context, R.color.system_accent1_800);
        long jA28 = gcz.a(context, R.color.system_accent1_900);
        gcz.a(context, R.color.system_accent1_1000);
        long jA29 = gcz.a(context, R.color.system_accent2_0);
        gcz.a(context, R.color.system_accent2_10);
        gcz.a(context, R.color.system_accent2_50);
        long jA30 = gcz.a(context, R.color.system_accent2_100);
        long jA31 = gcz.a(context, R.color.system_accent2_200);
        gcz.a(context, R.color.system_accent2_300);
        gcz.a(context, R.color.system_accent2_400);
        gcz.a(context, R.color.system_accent2_500);
        long jA32 = gcz.a(context, R.color.system_accent2_600);
        long jA33 = gcz.a(context, R.color.system_accent2_700);
        long jA34 = gcz.a(context, R.color.system_accent2_800);
        long jA35 = gcz.a(context, R.color.system_accent2_900);
        gcz.a(context, R.color.system_accent2_1000);
        long jA36 = gcz.a(context, R.color.system_accent3_0);
        gcz.a(context, R.color.system_accent3_10);
        gcz.a(context, R.color.system_accent3_50);
        long jA37 = gcz.a(context, R.color.system_accent3_100);
        long jA38 = gcz.a(context, R.color.system_accent3_200);
        gcz.a(context, R.color.system_accent3_300);
        gcz.a(context, R.color.system_accent3_400);
        gcz.a(context, R.color.system_accent3_500);
        long jA39 = gcz.a(context, R.color.system_accent3_600);
        long jA40 = gcz.a(context, R.color.system_accent3_700);
        long jA41 = gcz.a(context, R.color.system_accent3_800);
        long jA42 = gcz.a(context, R.color.system_accent3_900);
        gcz.a(context, R.color.system_accent3_1000);
        return new hbp(jA, jA2, jA3, jA4, jA5, jA6, jA7, jA8, jA9, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, jA20, jA21, jA22, jA23, jA24, jA25, jA26, jA27, jA28, jA29, jA30, jA31, jA32, jA33, jA34, jA35, jA36, jA37, jA38, jA39, jA40, jA41, jA42);
    }
}
