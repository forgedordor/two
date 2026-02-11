package defpackage;

import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mdq {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public short[] f;
    public int g;
    public short[] h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public double r;
    private final int s;
    private final int t;
    private final int u;
    private final short[] v;
    private short[] w;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mdq(int i, int i2, float f, float f2, int i3) {
        this.s = i;
        this.a = i2;
        this.b = f;
        this.c = f2;
        this.d = i / i3;
        this.t = i / 400;
        int i4 = i / 65;
        this.u = i4;
        int i5 = i4 + i4;
        this.e = i5;
        this.v = new short[i5];
        int i6 = i5 * i2;
        this.f = new short[i6];
        this.h = new short[i6];
        this.w = new short[i6];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int e(short[] sArr, int i, int i2, int i3) {
        int i4 = 1;
        int i5 = 255;
        int i6 = 0;
        int i7 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                int i9 = this.a * i;
                iAbs += Math.abs(sArr[i9 + i8] - sArr[(i9 + i2) + i8]);
            }
            int i10 = iAbs * i6;
            int i11 = i4 * i2;
            if (i10 < i11) {
                i4 = iAbs;
            }
            if (i10 < i11) {
                i6 = i2;
            }
            int i12 = iAbs * i5;
            int i13 = i7 * i2;
            if (i12 > i13) {
                i7 = iAbs;
            }
            if (i12 > i13) {
                i5 = i2;
            }
            i2++;
        }
        this.p = i4 / i6;
        this.q = i7 / i5;
        return i6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(short[] sArr, int i, int i2) {
        short[] sArrD = d(this.h, this.i, i2);
        this.h = sArrD;
        int i3 = this.i;
        int i4 = this.a;
        System.arraycopy(sArr, i * i4, sArrD, i3 * i4, i2 * i4);
        this.i += i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(short[] sArr, int i, int i2) {
        int i3;
        for (int i4 = 0; i4 < this.e / i2; i4++) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                int i7 = this.a;
                i3 = i7 * i2;
                if (i5 < i3) {
                    i6 += sArr[(i7 * i) + (i3 * i4) + i5];
                    i5++;
                }
            }
            this.v[i4] = (short) (i6 / i3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void h(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i4 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i3 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i9] = (short) (((sArr2[i7] * (i - i10)) + (sArr3[i8] * i10)) / i);
                i9 += i2;
                i7 += i2;
                i8 += i2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        mee.c(this.i >= 0);
        int i = this.i * this.a;
        return i + i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        int i = this.g * this.a;
        return i + i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0293 A[LOOP:4: B:12:0x0036->B:105:0x0293, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0192 A[EDGE_INSN: B:115:0x0192->B:68:0x0192 BREAK  A[LOOP:4: B:12:0x0036->B:105:0x0293], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        float f;
        int iE;
        int i;
        double d;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        int i7;
        int i8;
        int i9;
        int i10;
        long j;
        long j2;
        float f3 = this.b;
        float f4 = this.c;
        double d2 = f3 / f4;
        int i11 = this.i;
        int i12 = 0;
        int i13 = 1;
        if (d2 > 1.0000100135803223d || d2 < 0.9999899864196777d) {
            int i14 = this.g;
            int i15 = this.e;
            if (i14 >= i15) {
                int i16 = 0;
                while (true) {
                    int i17 = this.m;
                    if (i17 > 0) {
                        int iMin = Math.min(i15, i17);
                        f(this.f, i16, iMin);
                        this.m -= iMin;
                        i16 += iMin;
                        f = f4;
                        d = d2;
                    } else {
                        short[] sArr = this.f;
                        int i18 = this.s;
                        int i19 = i18 > 4000 ? i18 / 4000 : i13;
                        int i20 = this.a;
                        if (i20 != i13) {
                            g(sArr, i16, i19);
                            short[] sArr2 = this.v;
                            int i21 = this.t;
                            int i22 = this.u;
                            f = f4;
                            int iE2 = e(sArr2, i12, i21 / i19, i22 / i19);
                            if (i19 == 1) {
                                int i23 = iE2 * i19;
                                int i24 = i19 * 4;
                                int i25 = i23 - i24;
                                if (i25 >= i21) {
                                    i21 = i25;
                                }
                                int i26 = i23 + i24;
                                if (i26 <= i22) {
                                    i22 = i26;
                                }
                                if (i20 == 1) {
                                    iE = e(sArr, i16, i21, i22);
                                } else {
                                    g(sArr, i16, 1);
                                    iE = e(sArr2, i12, i21, i22);
                                }
                            } else {
                                iE = iE2;
                            }
                            i = i20;
                            int i27 = this.p;
                            int i28 = (i27 == 0 || (i6 = this.n) == 0 || this.q > i27 * 3 || i27 + i27 <= this.o * 3) ? iE : i6;
                            int i29 = i16 + i28;
                            this.o = i27;
                            this.n = iE;
                            double d3 = i28;
                            if (d2 <= 1.0d) {
                                short[] sArr3 = this.f;
                                double d4 = d2 - 1.0d;
                                if (d2 >= 2.0d) {
                                    i4 = i28;
                                    double d5 = (d3 / d4) + this.r;
                                    int iRound = (int) Math.round(d5);
                                    d = d2;
                                    this.r = d5 - iRound;
                                    i5 = iRound;
                                } else {
                                    d = d2;
                                    i4 = i28;
                                    double d6 = ((d3 * (2.0d - d)) / d4) + this.r;
                                    int iRound2 = (int) Math.round(d6);
                                    this.m = iRound2;
                                    this.r = d6 - iRound2;
                                    i5 = i4;
                                }
                                short[] sArrD = d(this.h, this.i, i5);
                                this.h = sArrD;
                                h(i5, i, sArrD, this.i, sArr3, i16, sArr3, i29);
                                this.i += i5;
                                i16 += i4 + i5;
                            } else {
                                int i30 = i16;
                                d = d2;
                                int i31 = i28;
                                short[] sArr4 = this.f;
                                double d7 = 1.0d - d;
                                if (d < 0.5d) {
                                    double d8 = ((d3 * d) / d7) + this.r;
                                    int iRound3 = (int) Math.round(d8);
                                    this.r = d8 - iRound3;
                                    i3 = iRound3;
                                    i2 = i11;
                                } else {
                                    i2 = i11;
                                    double d9 = ((d3 * ((d + d) - 1.0d)) / d7) + this.r;
                                    int iRound4 = (int) Math.round(d9);
                                    this.m = iRound4;
                                    this.r = d9 - iRound4;
                                    i3 = i31;
                                }
                                int i32 = i31 + i3;
                                short[] sArrD2 = d(this.h, this.i, i32);
                                this.h = sArrD2;
                                System.arraycopy(sArr4, i30 * i, sArrD2, this.i * i, i31 * i);
                                h(i3, i, this.h, this.i + i31, sArr4, i29, sArr4, i30);
                                this.i += i32;
                                i16 = i30 + i3;
                                if (i16 + i15 <= i14) {
                                    break;
                                }
                                i13 = 1;
                                f4 = f;
                                i11 = i2;
                                d2 = d;
                                i12 = 0;
                            }
                        } else if (i19 == i13) {
                            iE = e(sArr, i16, this.t, this.u);
                            f = f4;
                            i = i13;
                            int i272 = this.p;
                            if (i272 == 0) {
                                int i292 = i16 + i28;
                                this.o = i272;
                                this.n = iE;
                                double d32 = i28;
                                if (d2 <= 1.0d) {
                                }
                            }
                        } else {
                            i20 = i13;
                            g(sArr, i16, i19);
                            short[] sArr22 = this.v;
                            int i212 = this.t;
                            int i222 = this.u;
                            f = f4;
                            int iE22 = e(sArr22, i12, i212 / i19, i222 / i19);
                            if (i19 == 1) {
                            }
                            i = i20;
                            int i2722 = this.p;
                            if (i2722 == 0) {
                            }
                        }
                    }
                    i2 = i11;
                    if (i16 + i15 <= i14) {
                    }
                }
                int i33 = this.g - i16;
                short[] sArr5 = this.f;
                int i34 = this.a;
                System.arraycopy(sArr5, i16 * i34, sArr5, 0, i34 * i33);
                this.g = i33;
            }
            f2 = this.d * f;
            if (f2 != 1.0f || this.i == (i7 = i2)) {
            }
            int i35 = this.s;
            long j3 = i35;
            long j4 = (long) (i35 / f2);
            while (j4 != 0 && j3 != 0 && j4 % 2 == 0 && j3 % 2 == 0) {
                j4 /= 2;
                j3 /= 2;
            }
            int i36 = this.i - i7;
            short[] sArrD3 = d(this.w, this.j, i36);
            this.w = sArrD3;
            short[] sArr6 = this.h;
            int i37 = this.a;
            System.arraycopy(sArr6, i7 * i37, sArrD3, this.j * i37, i36 * i37);
            this.i = i7;
            this.j += i36;
            int i38 = 0;
            while (true) {
                i8 = this.j;
                i9 = i8 - 1;
                if (i38 >= i9) {
                    break;
                }
                while (true) {
                    i10 = this.k + 1;
                    j = i10;
                    long j5 = j * j4;
                    j2 = this.l;
                    if (j5 <= j2 * j3) {
                        break;
                    }
                    this.h = d(this.h, this.i, 1);
                    int i39 = 0;
                    while (i39 < i37) {
                        short[] sArr7 = this.h;
                        int i40 = this.i * i37;
                        short[] sArr8 = this.w;
                        int i41 = (i38 * i37) + i39;
                        short s = sArr8[i41];
                        short s2 = sArr8[i41 + i37];
                        int i42 = i39;
                        long j6 = (r11 + 1) * j4;
                        long j7 = j6 - (this.k * j4);
                        long j8 = j6 - (this.l * j3);
                        sArr7[i40 + i42] = (short) (((j8 * s) + ((j7 - j8) * s2)) / j7);
                        i39 = i42 + 1;
                    }
                    this.l++;
                    this.i++;
                }
                this.k = i10;
                if (j == j3) {
                    this.k = 0;
                    mee.c(j2 == j4);
                    this.l = 0;
                }
                i38++;
            }
            if (i9 != 0) {
                short[] sArr9 = this.w;
                System.arraycopy(sArr9, i9 * i37, sArr9, 0, (i8 - i9) * i37);
                this.j -= i9;
                return;
            }
            return;
        }
        f(this.f, 0, this.g);
        this.g = 0;
        f = f4;
        i2 = i11;
        f2 = this.d * f;
        if (f2 != 1.0f) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final short[] d(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.a;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }
}
