package defpackage;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebat {
    private final SecureRandom a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebat(SecureRandom secureRandom) {
        this.a = secureRandom;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e A[PHI: r8
      0x008e: PHI (r8v10 double) = (r8v4 double), (r8v4 double), (r8v4 double), (r8v4 double), (r8v0 double) binds: [B:64:0x0127, B:81:0x015a, B:78:0x014c, B:73:0x013e, B:26:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final ekgb a(ekgb ekgbVar, int i, ejsi ejsiVar) {
        BigDecimal bigDecimal;
        int iCompareTo;
        ejwl.b(i >= 0, "maxIndex value can not be negative");
        double d = (ejsiVar.c == 107 ? (ejsh) ejsiVar.d : ejsh.a).b;
        ejwl.f(d > 0.0d, "poisson_mean must be positive, got %s", Double.valueOf(d));
        BigDecimal bigDecimalMultiply = new BigDecimal(i).add(BigDecimal.ONE).multiply(BigDecimal.valueOf(d));
        RoundingMode roundingMode = RoundingMode.UP;
        bigDecimalMultiply.getClass();
        roundingMode.getClass();
        double dDoubleValue = bigDecimalMultiply.doubleValue();
        double dNextUp = Double.NEGATIVE_INFINITY;
        if (Double.isInfinite(dDoubleValue)) {
            switch (eolr.a[roundingMode.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    dDoubleValue = bigDecimalMultiply.signum() * Double.MAX_VALUE;
                    break;
                case 5:
                    if (dDoubleValue == Double.POSITIVE_INFINITY) {
                        dDoubleValue = Double.MAX_VALUE;
                        break;
                    } else {
                        dDoubleValue = dNextUp;
                        break;
                    }
                case 6:
                    if (dDoubleValue == Double.POSITIVE_INFINITY) {
                        dDoubleValue = Double.POSITIVE_INFINITY;
                        break;
                    } else {
                        dDoubleValue = -1.7976931348623157E308d;
                        break;
                    }
                case 7:
                    break;
                case 8:
                    throw new ArithmeticException(bigDecimalMultiply.toString().concat(" cannot be represented precisely as a double"));
                default:
                    BigDecimal bigDecimal2 = new BigDecimal(dDoubleValue);
                    int iCompareTo2 = bigDecimalMultiply.compareTo(bigDecimal2);
                    int[] iArr = eolr.a;
                    switch (iArr[roundingMode.ordinal()]) {
                        case 1:
                            if (bigDecimalMultiply.signum() >= 0) {
                                if (iCompareTo2 < 0) {
                                    dDoubleValue = eoll.a(dDoubleValue);
                                    break;
                                }
                            } else if (iCompareTo2 > 0) {
                                dDoubleValue = Math.nextUp(dDoubleValue);
                                break;
                            }
                            break;
                        case 2:
                        case 3:
                        case 4:
                            if (iCompareTo2 >= 0) {
                                dNextUp = Math.nextUp(dDoubleValue);
                                if (dNextUp != Double.POSITIVE_INFINITY) {
                                    bigDecimal = new BigDecimal(dNextUp);
                                    iCompareTo = bigDecimalMultiply.subtract(bigDecimal2).compareTo(bigDecimal.subtract(bigDecimalMultiply));
                                    if (iCompareTo >= 0) {
                                        if (iCompareTo <= 0) {
                                            int i2 = iArr[roundingMode.ordinal()];
                                            if (i2 != 2) {
                                                if (i2 != 3) {
                                                    if (i2 != 4) {
                                                        throw new AssertionError("impossible");
                                                    }
                                                    if (bigDecimalMultiply.signum() >= 0) {
                                                    }
                                                } else if (bigDecimalMultiply.signum() < 0) {
                                                }
                                            } else if ((Double.doubleToRawLongBits(dDoubleValue) & 1) != 0) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                double dA = eoll.a(dDoubleValue);
                                if (dA != Double.NEGATIVE_INFINITY) {
                                    BigDecimal bigDecimal3 = new BigDecimal(dA);
                                    bigDecimal = bigDecimal2;
                                    bigDecimal2 = bigDecimal3;
                                    dNextUp = dDoubleValue;
                                    dDoubleValue = dA;
                                    iCompareTo = bigDecimalMultiply.subtract(bigDecimal2).compareTo(bigDecimal.subtract(bigDecimalMultiply));
                                    if (iCompareTo >= 0) {
                                    }
                                }
                            }
                            break;
                        case 5:
                            if (iCompareTo2 < 0) {
                                dDoubleValue = eoll.a(dDoubleValue);
                                break;
                            }
                            break;
                        case 6:
                            if (iCompareTo2 > 0) {
                                dDoubleValue = Math.nextUp(dDoubleValue);
                                break;
                            }
                            break;
                        case 7:
                            if (bigDecimalMultiply.signum() >= 0) {
                                if (iCompareTo2 > 0) {
                                    dDoubleValue = Math.nextUp(dDoubleValue);
                                    break;
                                }
                            } else if (iCompareTo2 < 0) {
                                dDoubleValue = eoll.a(dDoubleValue);
                                break;
                            }
                            break;
                        case 8:
                            eolq.c(iCompareTo2 == 0);
                            break;
                        default:
                            throw new AssertionError("impossible");
                    }
            }
        }
        int i3 = ekgb.d;
        ekfw ekfwVar = new ekfw();
        ekfwVar.j(ekgbVar);
        SecureRandom secureRandom = this.a;
        double dExp = Math.exp(-dDoubleValue);
        double d2 = dExp;
        int i4 = 0;
        while (secureRandom.nextDouble() > dExp) {
            i4++;
            d2 = (d2 * dDoubleValue) / i4;
            dExp += d2;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            ekfwVar.h(Integer.valueOf(secureRandom.nextInt(i + 1)));
        }
        return ekfwVar.g();
    }
}
