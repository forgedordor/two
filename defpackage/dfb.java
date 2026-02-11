package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dfb implements dey {
    private final float a;
    private final float b;
    private final float c;
    private final dgh d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    public dfb() {
        float f = 0.0f;
        this(f, f, 7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ddz
    public final /* bridge */ /* synthetic */ diw a(dib dibVar) {
        return f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dey
    public final float b(float f, float f2, float f3) {
        return 0.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dey
    public final float c(long j, float f, float f2, float f3) {
        dgh dghVar = this.d;
        dghVar.a = f2;
        return Float.intBitsToFloat((int) (dghVar.b(f, f3, j / 1000000) >> 32));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dey
    public final float d(long j, float f, float f2, float f3) {
        dgh dghVar = this.d;
        dghVar.a = f2;
        return Float.intBitsToFloat((int) (dghVar.b(f, f3, j / 1000000) & 4294967295L));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0128  */
    @Override // defpackage.dey
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(float f, float f2, float f3) {
        double dLog;
        long j;
        dgh dghVar = this.d;
        float fA = dghVar.a();
        float f4 = dghVar.c;
        if (f4 == 0.0f) {
            j = 9223372036854L;
        } else {
            float f5 = f - f2;
            float f6 = this.c;
            float f7 = f3 / f6;
            double d = fA;
            double d2 = f4;
            double dSqrt = (d2 + d2) * Math.sqrt(d);
            double d3 = (dSqrt * dSqrt) - (d * 4.0d);
            double dSqrt2 = d3 < 0.0d ? 0.0d : Math.sqrt(d3);
            double dSqrt3 = d3 < 0.0d ? Math.sqrt(Math.abs(d3)) : 0.0d;
            float f8 = f5 / f6;
            double d4 = f7;
            double d5 = -dSqrt;
            double d6 = d5 + dSqrt2;
            double d7 = d5 - dSqrt2;
            double d8 = f8;
            if (d8 == 0.0d && d4 == 0.0d) {
                j = 0;
            } else {
                if (d8 < 0.0d) {
                    d4 = -d4;
                }
                double d9 = d6 * 0.5d;
                double dAbs = Math.abs(d8);
                double d10 = d9 * dAbs;
                double d11 = 1.0d;
                double dAbs2 = Double.MAX_VALUE;
                double d12 = -1.0d;
                if (d2 > 1.0d) {
                    double d13 = d7 * 0.5d;
                    double d14 = d9 - d13;
                    double d15 = (d10 - d4) / d14;
                    double d16 = dAbs - d15;
                    dLog = Math.log(Math.abs(1.0d / d16)) / d9;
                    double dLog2 = Math.log(Math.abs(1.0d / d15)) / d13;
                    if ((Double.doubleToRawLongBits(dLog) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        dLog = dLog2;
                    } else if ((Double.doubleToRawLongBits(dLog2) & Long.MAX_VALUE) < 9218868437227405312L) {
                        dLog = Math.max(dLog, dLog2);
                    }
                    double d17 = d15 * d13;
                    double d18 = d16 * d9;
                    double dLog3 = Math.log(d18 / ((-d15) * d13)) / (d13 - d9);
                    if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
                        d11 = -1.0d;
                        if (Math.abs((Math.exp(d9 * dLog) * d18) + (Math.exp(d13 * dLog) * d17)) >= 1.0E-4d) {
                            int i = 0;
                            while (dAbs2 > 0.001d && i < 100) {
                                double d19 = d9 * dLog;
                                double d20 = d13 * dLog;
                                double dExp = dLog - ((((Math.exp(d19) * d16) + (Math.exp(d20) * d15)) + d11) / ((Math.exp(d19) * d18) + (Math.exp(d20) * d17)));
                                dAbs2 = Math.abs(dLog - dExp);
                                i++;
                                dLog = dExp;
                            }
                        }
                    } else if (dLog3 <= 0.0d || (-((Math.exp(d9 * dLog3) * d16) + (Math.exp(dLog3 * d13) * d15))) >= 1.0d) {
                        dLog = Math.log((-(d17 * d13)) / (d18 * d9)) / d14;
                        if (Math.abs((Math.exp(d9 * dLog) * d18) + (Math.exp(d13 * dLog) * d17)) >= 1.0E-4d) {
                        }
                    } else {
                        if (d15 > 0.0d && d16 < 0.0d) {
                            dLog = 0.0d;
                        }
                        d11 = -1.0d;
                        if (Math.abs((Math.exp(d9 * dLog) * d18) + (Math.exp(d13 * dLog) * d17)) >= 1.0E-4d) {
                        }
                    }
                } else {
                    double d21 = d4 - d10;
                    if (d2 < 1.0d) {
                        double d22 = d21 / (dSqrt3 * 0.5d);
                        dLog = Math.log(1.0d / Math.sqrt((dAbs * dAbs) + (d22 * d22))) / d9;
                    } else {
                        double dLog4 = Math.log(Math.abs(1.0d / dAbs)) / d9;
                        double dLog5 = Math.log(Math.abs(1.0d / d21));
                        double dLog6 = dLog5;
                        for (int i2 = 0; i2 < 6; i2++) {
                            dLog6 = dLog5 - Math.log(Math.abs(dLog6 / d9));
                        }
                        double d23 = dLog6 / d9;
                        if ((Double.doubleToRawLongBits(dLog4) & Long.MAX_VALUE) >= 9218868437227405312L) {
                            dLog4 = d23;
                        } else if ((Double.doubleToRawLongBits(d23) & Long.MAX_VALUE) < 9218868437227405312L) {
                            dLog4 = Math.max(dLog4, d23);
                        }
                        double d24 = (-(d10 + d21)) / (d9 * d21);
                        double d25 = d9 * d24;
                        double dExp2 = Math.exp(d25) * dAbs;
                        double dExp3 = d21 * d24 * Math.exp(d25);
                        if (!Double.isNaN(d24) && d24 > 0.0d) {
                            if (d24 <= 0.0d || (-(dExp2 + dExp3)) >= 1.0d) {
                                dLog4 = (-(2.0d / d9)) - (dAbs / d21);
                                d12 = 1.0d;
                            } else {
                                dLog4 = (d21 >= 0.0d || dAbs <= 0.0d) ? dLog4 : 0.0d;
                            }
                        }
                        dLog = dLog4;
                        int i3 = 0;
                        while (dAbs2 > 0.001d && i3 < 100) {
                            double d26 = d9 * dLog;
                            double dExp4 = dLog - (((((d21 * dLog) + dAbs) * Math.exp(d26)) + d12) / ((((d26 + 1.0d) * d21) + d10) * Math.exp(d26)));
                            dAbs2 = Math.abs(dLog - dExp4);
                            i3++;
                            dLog = dExp4;
                        }
                    }
                }
                j = (long) (dLog * 1000.0d);
            }
        }
        return j * 1000000;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dey
    public final /* synthetic */ djd f() {
        return new djd(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dfb(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        dgh dghVar = new dgh();
        if (f < 0.0f) {
            dgd.a("Damping ratio must be non-negative");
        }
        dghVar.c = f;
        if (dghVar.a() <= 0.0f) {
            dgd.a("Spring stiffness constant must be positive.");
        }
        dghVar.b = Math.sqrt(f2);
        this.d = dghVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0011: CONSTRUCTOR 
      (wrap:float:?: TERNARY null = ((1 int) == (wrap:int:0x0000: ARITH (r5v0 int) & (1 int) A[WRAPPED])) ? (1.0f float) : (r3v0 float))
      (wrap:float:?: TERNARY null = ((wrap:int:0x0007: ARITH (r5v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (1500.0f float) : (r4v0 float))
      (0.01f float)
     A[MD:(float, float, float):void (m)] (LINE:6) call: dfb.<init>(float, float, float):void type: THIS */
    public /* synthetic */ dfb(float f, float f2, int i) {
        this(1 == (i & 1) ? 1.0f : f, (i & 2) != 0 ? 1500.0f : f2, 0.01f);
    }
}
