package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekxh extends Number {
    private static final double b;
    private static final long serialVersionUID = 1;
    public final double[] a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        double d = 1.0d;
        do {
            d *= 0.5d;
        } while (d + 1.0d != 1.0d);
        b = (1 << ((((int) Math.round((-Math.log(d)) / Math.log(2.0d))) + 1) / 2)) + 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ekxh(double... dArr) {
        this.a = dArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekxh c(double d, double d2) {
        double dE = e(d2);
        double d3 = d * d2;
        double dF = f(d, dE, d2 - dE, d3);
        if (j(d, d2, d3, dF)) {
            throw new ArithmeticException("twoProductError underflowed");
        }
        return new ekxh(dF, d3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static double e(double d) {
        double d2 = b * d;
        return d2 - (d2 - d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static double f(double d, double d2, double d3, double d4) {
        double dE = e(d);
        double d5 = d - dE;
        double d6 = dE * d2;
        return (d3 * d5) - (((d4 - d6) - (d5 * d2)) - (dE * d3));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static double g(double d, double d2, double d3) {
        double d4 = d3 - d;
        return (d - (d3 - d4)) + (d2 - d4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ekxh h(ekxh ekxhVar, ekxh ekxhVar2, boolean z) {
        int i;
        int i2;
        int i3;
        double d;
        int i4;
        double d2;
        int i5;
        double d3;
        double[] dArr = ekxhVar.a;
        int length = dArr.length;
        double[] dArr2 = ekxhVar2.a;
        int length2 = dArr2.length;
        int i6 = length + length2;
        double[] dArrK = new double[i6];
        double d4 = dArr[0];
        double d5 = dArr2[0];
        boolean zI = i(d4, d5);
        double d6 = true != z ? 1.0d : -1.0d;
        if (zI) {
            i2 = 0;
            i = 1;
        } else {
            d4 = d6 * d5;
            i = 0;
            i2 = 1;
        }
        if (i >= length || i2 >= length2) {
            i3 = 0;
            d = d6;
            i4 = 0;
            d2 = d4;
        } else {
            i3 = 0;
            double d7 = d4;
            double d8 = dArr[i];
            d = d6;
            double d9 = dArr2[i2];
            if (i(d8, d9)) {
                i++;
            } else {
                i2++;
                d8 = d * d9;
            }
            double d10 = d8 + d7;
            double d11 = d7 - (d10 - d8);
            if (d11 != 0.0d) {
                dArrK[0] = d11;
                d3 = d10;
                i4 = 1;
            } else {
                d3 = d10;
                i4 = 0;
            }
            while (i < dArr.length && i2 < dArr2.length) {
                double d12 = dArr[i];
                double d13 = dArr2[i2];
                if (i(d12, d13)) {
                    i++;
                } else {
                    i2++;
                    d12 = d * d13;
                }
                double d14 = d12;
                double d15 = d3 + d14;
                double dG = g(d3, d14, d15);
                if (dG != 0.0d) {
                    dArrK[i4] = dG;
                    i4++;
                }
                d3 = d15;
            }
            d2 = d3;
        }
        while (i < dArr.length) {
            int i7 = i + 1;
            double d16 = dArr[i];
            double d17 = d2 + d16;
            double dG2 = g(d2, d16, d17);
            if (dG2 != 0.0d) {
                dArrK[i4] = dG2;
                i = i7;
                i4++;
            } else {
                i = i7;
            }
            d2 = d17;
        }
        double d18 = d2;
        while (i2 < dArr2.length) {
            int i8 = i2 + 1;
            double d19 = d * dArr2[i2];
            double d20 = d18 + d19;
            double dG3 = g(d18, d19, d20);
            if (dG3 != 0.0d) {
                dArrK[i4] = dG3;
                i2 = i8;
                i4++;
            } else {
                i2 = i8;
            }
            d18 = d20;
        }
        if (d18 == 0.0d) {
            if (i4 == 0) {
                i5 = i3;
            }
            if (i6 > i4) {
                dArrK = k(dArrK, i4);
            }
            return new ekxh(dArrK);
        }
        i5 = i4;
        i4 = i5 + 1;
        dArrK[i5] = d18;
        if (i6 > i4) {
        }
        return new ekxh(dArrK);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean i(double d, double d2) {
        return ((d2 > d ? 1 : (d2 == d ? 0 : -1)) > 0) == ((d2 > (-d) ? 1 : (d2 == (-d) ? 0 : -1)) > 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean j(double d, double d2, double d3, double d4) {
        if (d4 == 0.0d) {
            boolean z = d == d3 || d2 == d3;
            boolean z2 = (d == 1.0d || d2 == 1.0d) ? false : true;
            boolean z3 = (d == 0.0d || d2 == 0.0d) ? false : true;
            if (z && z2) {
                if (z3) {
                    return true;
                }
            } else if (z3 && d3 == 0.0d) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static double[] k(double[] dArr, int i) {
        double[] dArr2 = new double[i];
        for (int i2 = 0; i2 < i; i2++) {
            dArr2[i2] = dArr[i2];
        }
        return dArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekxh a(ekxh ekxhVar) {
        return h(this, ekxhVar, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ekxh b(double d) {
        int i;
        int i2;
        double[] dArr = this.a;
        int length = dArr.length;
        int i3 = length + length;
        double[] dArrK = new double[i3];
        double dE = e(d);
        double d2 = d - dE;
        int i4 = 0;
        double d3 = dArr[0];
        double d4 = d3 * d;
        double dF = f(d3, dE, d2, d4);
        if (j(d3, d, d4, dF)) {
            throw new ArithmeticException("twoProductError underflowed");
        }
        if (dF != 0.0d) {
            dArrK[0] = dF;
            i = 1;
        } else {
            i = 0;
        }
        int i5 = i;
        int i6 = 1;
        while (i6 < dArr.length) {
            double d5 = dArr[i6];
            int i7 = i6;
            double d6 = d5 * d;
            double dF2 = f(d5, dE, d2, d6);
            if (j(dArr[0], d, d4, dF2)) {
                throw new ArithmeticException("twoProductError underflowed");
            }
            double d7 = d4 + dF2;
            double dG = g(d4, dF2, d7);
            if (dG != 0.0d) {
                dArrK[i5] = dG;
                i5++;
            }
            d4 = d6 + d7;
            double d8 = d7 - (d4 - d6);
            if (d8 != 0.0d) {
                dArrK[i5] = d8;
                i5++;
            }
            i6 = i7 + 1;
        }
        if (d4 == 0.0d) {
            if (i5 == 0) {
            }
            i2 = i5;
            if (i3 > i2) {
                dArrK = k(dArrK, i2);
            }
            return new ekxh(dArrK);
        }
        i4 = i5;
        i5 = i4 + 1;
        dArrK[i4] = d4;
        i2 = i5;
        if (i3 > i2) {
        }
        return new ekxh(dArrK);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekxh d(ekxh ekxhVar) {
        return h(this, ekxhVar, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Number
    public final double doubleValue() {
        double d = 0.0d;
        for (double d2 : this.a) {
            d += d2;
        }
        return d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Number
    public final float floatValue() {
        return (float) doubleValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Number
    public final int intValue() {
        return (int) longValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Number
    public final long longValue() {
        return Math.round(doubleValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return Double.toString(doubleValue());
    }
}
