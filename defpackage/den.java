package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class den implements des {
    private final float a;
    private final float b;
    private final float c;
    private final float d;
    private final float e;
    private final float f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public den(float f, float f2, float f3, float f4) {
        int iA;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4)) {
            dgd.a("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f + ", " + f2 + ", " + f3 + ", " + f4 + '.');
        }
        float[] fArr = new float[5];
        float f5 = (f4 - f2) * 3.0f;
        double d = f5;
        float f6 = (f2 + 0.0f) * 3.0f;
        double d2 = f6;
        double d3 = d + d;
        float f7 = (1.0f - f4) * 3.0f;
        double d4 = f7;
        double d5 = (d2 - d3) + d4;
        if (d5 == 0.0d) {
            iA = d == d4 ? 0 : iir.a((float) ((d3 - d4) / (d3 - (d4 + d4))), fArr, 0);
        } else {
            double d6 = -Math.sqrt((d * d) - (d4 * d2));
            double d7 = (-d2) + d;
            int iA2 = iir.a((float) ((-(d6 + d7)) / d5), fArr, 0);
            iA = iir.a((float) ((d6 - d7) / d5), fArr, iA2) + iA2;
            if (iA > 1) {
                float f8 = fArr[0];
                float f9 = fArr[1];
                if (f8 > f9) {
                    fArr[0] = f9;
                    fArr[1] = f8;
                } else if (f8 == f9) {
                    iA = 1;
                }
            }
        }
        float f10 = f5 - f6;
        float f11 = f7 - f5;
        float f12 = f10 + f10;
        int iA3 = iA + iir.a((-f12) / ((f11 + f11) - f12), fArr, iA);
        float fMin = Math.min(0.0f, 1.0f);
        float fMax = Math.max(0.0f, 1.0f);
        for (int i = 0; i < iA3; i++) {
            float f13 = fArr[i];
            float f14 = ((((((((f2 - f4) * 3.0f) + 1.0f + 0.0f) * f13) + (((f4 - (f2 + f2)) + 0.0f) * 3.0f)) * f13) + f6) * f13) + 0.0f;
            fMin = Math.min(fMin, f14);
            fMax = Math.max(fMax, f14);
        }
        long jA = csy.a(fMin, fMax);
        this.e = Float.intBitsToFloat((int) (jA >> 32));
        this.f = Float.intBitsToFloat((int) (jA & 4294967295L));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:127:0x022f A[PHI: r3
      0x022f: PHI (r3v19 float) = (r3v6 float), (r3v12 float), (r3v17 float), (r3v34 float), (r3v39 float) binds: [B:125:0x022b, B:114:0x01fa, B:89:0x01ad, B:45:0x00da, B:22:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0069  */
    @Override // defpackage.des
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(float f) {
        float f2;
        float f3;
        if (f <= 0.0f || f >= 1.0f) {
            return f;
        }
        float fMax = Math.max(f, 1.1920929E-7f);
        float f4 = this.a;
        float f5 = this.c;
        double d = (-r5) + ((r7 - r9) * 3.0d) + (1.0f - fMax);
        float f6 = 0.0f;
        double d2 = -fMax;
        double d3 = (r7 - r5) * 3.0d;
        double d4 = f4 - fMax;
        double d5 = ((d2 - (d4 + d4)) + (f5 - fMax)) * 3.0d;
        if (Math.abs(d + 0.0d) >= 1.0E-7d) {
            double d6 = d5 / d;
            double d7 = d3 / d;
            double d8 = d2 / d;
            double d9 = d6 / 3.0d;
            double d10 = ((d7 * 3.0d) - (d6 * d6)) / 9.0d;
            double d11 = (((((d6 + d6) * d6) * d6) - ((d6 * 9.0d) * d7)) + (d8 * 27.0d)) / 54.0d;
            double d12 = d10 * d10 * d10;
            double d13 = (d11 * d11) + d12;
            if (d13 < 0.0d) {
                double dSqrt = Math.sqrt(-d12);
                double d14 = (-d11) / dSqrt;
                if (d14 < -1.0d) {
                    d14 = -1.0d;
                }
                if (d14 > 1.0d) {
                    d14 = 1.0d;
                }
                double dAcos = Math.acos(d14);
                float fA = kjx.a((float) dSqrt);
                double d15 = fA + fA;
                float fCos = (float) ((Math.cos(dAcos / 3.0d) * d15) - d9);
                float f7 = fCos < 0.0f ? 0.0f : fCos;
                if (f7 > 1.0f) {
                    f7 = 1.0f;
                }
                if (Math.abs(f7 - fCos) > 1.05E-6f) {
                    f7 = Float.NaN;
                }
                if (Float.isNaN(f7)) {
                    float fCos2 = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * d15) - d9);
                    f7 = fCos2 < 0.0f ? 0.0f : fCos2;
                    if (f7 > 1.0f) {
                        f7 = 1.0f;
                    }
                    if (Math.abs(f7 - fCos2) > 1.05E-6f) {
                        f7 = Float.NaN;
                    }
                    if (Float.isNaN(f7)) {
                        float fCos3 = (float) ((d15 * Math.cos((dAcos + 12.566370614359172d) / 3.0d)) - d9);
                        if (fCos3 >= 0.0f) {
                            f6 = fCos3;
                        }
                        f2 = f6 > 1.0f ? 1.0f : f6;
                        if (Math.abs(f2 - fCos3) > 1.05E-6f) {
                        }
                    }
                }
                f3 = f7;
            } else if (d13 == 0.0d) {
                float f8 = -kjx.a((float) d11);
                float f9 = (float) d9;
                float f10 = (f8 + f8) - f9;
                f3 = f10 < 0.0f ? 0.0f : f10;
                if (f3 > 1.0f) {
                    f3 = 1.0f;
                }
                if (Math.abs(f3 - f10) > 1.05E-6f) {
                    f3 = Float.NaN;
                }
                if (Float.isNaN(f3)) {
                    float f11 = (-f8) - f9;
                    if (f11 >= 0.0f) {
                        f6 = f11;
                    }
                    f2 = f6 > 1.0f ? 1.0f : f6;
                    if (Math.abs(f2 - f11) > 1.05E-6f) {
                    }
                }
            } else {
                double dSqrt2 = Math.sqrt(d13);
                float fA2 = (float) ((kjx.a((float) ((-d11) + dSqrt2)) - kjx.a((float) (d11 + dSqrt2))) - d9);
                if (fA2 >= 0.0f) {
                    f6 = fA2;
                }
                f2 = f6 > 1.0f ? 1.0f : f6;
                if (Math.abs(f2 - fA2) > 1.05E-6f) {
                }
            }
        } else if (Math.abs(d5 + 0.0d) < 1.0E-7d) {
            if (Math.abs(d3 + 0.0d) >= 1.0E-7d) {
                float f12 = (float) ((-d2) / d3);
                if (f12 >= 0.0f) {
                    f6 = f12;
                }
                f2 = f6 > 1.0f ? 1.0f : f6;
                if (Math.abs(f2 - f12) <= 1.05E-6f) {
                    f3 = f2;
                }
            }
            f3 = Float.NaN;
        } else {
            double d16 = 4.0d * d5 * d2;
            double d17 = d5 + d5;
            double dSqrt3 = Math.sqrt((d3 * d3) - d16);
            float f13 = (float) ((dSqrt3 - d3) / d17);
            float f14 = f13 < 0.0f ? 0.0f : f13;
            if (f14 > 1.0f) {
                f14 = 1.0f;
            }
            if (Math.abs(f14 - f13) > 1.05E-6f) {
                f14 = Float.NaN;
            }
            if (Float.isNaN(f14)) {
                float f15 = (float) (((-d3) - dSqrt3) / d17);
                if (f15 >= 0.0f) {
                    f6 = f15;
                }
                f2 = f6 > 1.0f ? 1.0f : f6;
                if (Math.abs(f2 - f15) > 1.05E-6f) {
                    f3 = Float.NaN;
                }
            } else {
                f3 = f14;
            }
        }
        if (!Float.isNaN(f3)) {
            float f16 = this.b;
            float f17 = this.d;
            float f18 = ((((((f16 - f17) + 0.33333334f) * f3) + (f17 - (f16 + f16))) * f3) + f16) * 3.0f * f3;
            float f19 = this.e;
            float f20 = this.f;
            if (f18 < f19) {
                f18 = f19;
            }
            return f18 > f20 ? f20 : f18;
        }
        throw new IllegalArgumentException("The cubic curve with parameters (" + f4 + ", " + this.b + ", " + f5 + ", " + this.d + ") has no solution at " + f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof den)) {
            return false;
        }
        den denVar = (den) obj;
        return this.a == denVar.a && this.b == denVar.b && this.c == denVar.c && this.d == denVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + Float.floatToIntBits(this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CubicBezierEasing(a=" + this.a + ", b=" + this.b + ", c=" + this.c + ", d=" + this.d + ')';
    }
}
