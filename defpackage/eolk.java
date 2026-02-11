package defpackage;

import java.math.RoundingMode;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eolk {
    public static final /* synthetic */ int a = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Math.log(2.0d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(double d, RoundingMode roundingMode) {
        boolean zD;
        ejwl.b(d > 0.0d && eoll.c(d), "x must be positive and finite");
        int exponent = Math.getExponent(d);
        if (Math.getExponent(d) < -1022) {
            return a(d * 4.503599627370496E15d, roundingMode) - 52;
        }
        switch (eolj.a[roundingMode.ordinal()]) {
            case 1:
                eolq.c(d(d));
                return exponent;
            case 2:
                return exponent;
            case 3:
                z = !d(d);
                return !z ? exponent + 1 : exponent;
            case 4:
                z = exponent < 0;
                zD = d(d);
                z &= !zD;
                if (!z) {
                }
                break;
            case 5:
                z = exponent >= 0;
                zD = d(d);
                z &= !zD;
                if (!z) {
                }
                break;
            case 6:
            case 7:
            case 8:
                double dLongBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d) & 4503599627370495L) | 4607182418800017408L);
                if (dLongBitsToDouble * dLongBitsToDouble > 2.0d) {
                    z = true;
                }
                if (!z) {
                }
                break;
            default:
                throw new AssertionError();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(double d, double d2, double d3) {
        if (d3 >= 0.0d) {
            if (Math.copySign(d - d2, 1.0d) <= d3 || d == d2) {
                return true;
            }
            return Double.isNaN(d) && Double.isNaN(d2);
        }
        throw new IllegalArgumentException("tolerance (" + d3 + ") must be >= 0");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(double d) {
        if (eoll.c(d)) {
            return d == 0.0d || 52 - Long.numberOfTrailingZeros(eoll.b(d)) <= Math.getExponent(d);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d(double d) {
        if (d > 0.0d && eoll.c(d)) {
            long jB = eoll.b(d);
            if ((jB & ((-1) + jB)) == 0) {
                return true;
            }
        }
        return false;
    }
}
