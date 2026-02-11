package defpackage;

import j$.util.Objects;
import java.math.BigDecimal;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qna {
    private static final BigDecimal a = new BigDecimal(20);
    private static final BigDecimal b = new BigDecimal(90);
    private static final BigDecimal c = new BigDecimal(180);
    private static final BigDecimal d = new BigDecimal(4);
    private static final BigDecimal e = new BigDecimal(5);
    private final String f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qna(double d2, double d3) {
        BigDecimal bigDecimal;
        int iMin = Math.min(12, 15);
        if (iMin >= 4) {
            int i = 10;
            if (iMin >= 10 || (iMin & 1) != 1) {
                BigDecimal bigDecimal2 = b;
                double dMin = Math.min(Math.max(d2, -bigDecimal2.intValue()), bigDecimal2.intValue());
                double d4 = d3;
                while (true) {
                    bigDecimal = c;
                    if (d4 >= (-bigDecimal.intValue())) {
                        break;
                    }
                    int iIntValue = bigDecimal.intValue();
                    d4 += iIntValue + iIntValue;
                }
                while (d4 >= bigDecimal.intValue()) {
                    int iIntValue2 = bigDecimal.intValue();
                    d4 -= iIntValue2 + iIntValue2;
                }
                if (dMin == bigDecimal2.doubleValue()) {
                    dMin -= (iMin <= 10 ? Math.pow(a.intValue(), Math.floor((iMin / (-2)) + 2)) : Math.pow(a.intValue(), -3.0d) / Math.pow(e.intValue(), iMin - 10)) * 0.9d;
                }
                BigDecimal bigDecimal3 = new BigDecimal(dMin + bigDecimal2.doubleValue());
                BigDecimal bigDecimal4 = new BigDecimal(d4 + bigDecimal.doubleValue());
                StringBuilder sb = new StringBuilder();
                BigDecimal bigDecimal5 = a;
                BigDecimal bigDecimalMultiply = bigDecimal5.multiply(bigDecimal5);
                BigDecimal bigDecimalMultiply2 = bigDecimal5.multiply(bigDecimal5);
                int i2 = 0;
                while (i2 < iMin) {
                    if (i2 < i) {
                        bigDecimalMultiply = bigDecimalMultiply.divide(bigDecimal5);
                        bigDecimalMultiply2 = bigDecimalMultiply2.divide(bigDecimal5);
                        BigDecimal bigDecimalDivide = bigDecimal3.divide(bigDecimalMultiply, 0, 3);
                        BigDecimal bigDecimalDivide2 = bigDecimal4.divide(bigDecimalMultiply2, 0, 3);
                        bigDecimal3 = bigDecimal3.subtract(bigDecimalMultiply.multiply(bigDecimalDivide));
                        bigDecimal4 = bigDecimal4.subtract(bigDecimalMultiply2.multiply(bigDecimalDivide2));
                        sb.append("23456789CFGHJMPQRVWX".charAt(bigDecimalDivide.intValue()));
                        sb.append("23456789CFGHJMPQRVWX".charAt(bigDecimalDivide2.intValue()));
                        i2 += 2;
                    } else {
                        bigDecimalMultiply = bigDecimalMultiply.divide(e);
                        BigDecimal bigDecimal6 = d;
                        bigDecimalMultiply2 = bigDecimalMultiply2.divide(bigDecimal6);
                        BigDecimal bigDecimalDivide3 = bigDecimal3.divide(bigDecimalMultiply, 0, 3);
                        BigDecimal bigDecimalDivide4 = bigDecimal4.divide(bigDecimalMultiply2, 0, 3);
                        BigDecimal bigDecimalSubtract = bigDecimal3.subtract(bigDecimalMultiply.multiply(bigDecimalDivide3));
                        bigDecimal4 = bigDecimal4.subtract(bigDecimalMultiply2.multiply(bigDecimalDivide4));
                        sb.append("23456789CFGHJMPQRVWX".charAt((bigDecimalDivide3.intValue() * bigDecimal6.intValue()) + bigDecimalDivide4.intValue()));
                        i2++;
                        bigDecimal3 = bigDecimalSubtract;
                    }
                    if (i2 == 8) {
                        sb.append('+');
                    }
                    i = 10;
                }
                if (i2 < 8) {
                    while (i2 < 8) {
                        sb.append('0');
                        i2++;
                    }
                    sb.append('+');
                }
                this.f = sb.toString();
                return;
            }
        }
        throw new IllegalArgumentException(a.g(iMin, "Illegal code length "));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final qmz a() {
        try {
            if (new qna(this.f).b()) {
                String strReplace = this.f.replace("+", "").replace("0", "");
                BigDecimal bigDecimal = a;
                BigDecimal bigDecimalMultiply = bigDecimal.multiply(bigDecimal);
                BigDecimal bigDecimalMultiply2 = bigDecimal.multiply(bigDecimal);
                BigDecimal bigDecimalAdd = BigDecimal.ZERO;
                BigDecimal bigDecimalAdd2 = BigDecimal.ZERO;
                int i = 0;
                while (i < Math.min(strReplace.length(), 15)) {
                    int i2 = i + 1;
                    if (i < 10) {
                        bigDecimalMultiply = bigDecimalMultiply.divide(bigDecimal);
                        bigDecimalMultiply2 = bigDecimalMultiply2.divide(bigDecimal);
                        bigDecimalAdd = bigDecimalAdd.add(bigDecimalMultiply.multiply(new BigDecimal("23456789CFGHJMPQRVWX".indexOf(strReplace.charAt(i)))));
                        bigDecimalAdd2 = bigDecimalAdd2.add(bigDecimalMultiply2.multiply(new BigDecimal("23456789CFGHJMPQRVWX".indexOf(strReplace.charAt(i2)))));
                        i += 2;
                    } else {
                        int iIndexOf = "23456789CFGHJMPQRVWX".indexOf(strReplace.charAt(i));
                        BigDecimal bigDecimal2 = d;
                        int iIntValue = iIndexOf / bigDecimal2.intValue();
                        int iIntValue2 = iIndexOf % bigDecimal2.intValue();
                        bigDecimalMultiply = bigDecimalMultiply.divide(e);
                        bigDecimalMultiply2 = bigDecimalMultiply2.divide(bigDecimal2);
                        bigDecimalAdd = bigDecimalAdd.add(bigDecimalMultiply.multiply(new BigDecimal(iIntValue)));
                        bigDecimalAdd2 = bigDecimalAdd2.add(bigDecimalMultiply2.multiply(new BigDecimal(iIntValue2)));
                        i = i2;
                    }
                }
                BigDecimal bigDecimal3 = b;
                BigDecimal bigDecimalSubtract = bigDecimalAdd.subtract(bigDecimal3);
                BigDecimal bigDecimal4 = c;
                return new qmz(bigDecimalSubtract, bigDecimalAdd2.subtract(bigDecimal4), bigDecimalAdd.subtract(bigDecimal3).add(bigDecimalMultiply), bigDecimalAdd2.subtract(bigDecimal4).add(bigDecimalMultiply2));
            }
        } catch (IllegalArgumentException unused) {
        }
        throw new IllegalStateException("Method decode() could only be called on valid full codes, code was " + this.f + ".");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        return this.f.indexOf(43) == 8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f, ((qna) obj).f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.f;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qna(String str) {
        String upperCase;
        int iIndexOf;
        String upperCase2 = str.toUpperCase();
        if (upperCase2 != null && upperCase2.length() >= 2 && (iIndexOf = (upperCase = upperCase2.toUpperCase()).indexOf(43)) != -1 && iIndexOf == upperCase.lastIndexOf(43) && iIndexOf % 2 == 0) {
            if (iIndexOf == 8) {
                int iIndexOf2 = "23456789CFGHJMPQRVWX".indexOf(upperCase.charAt(0));
                Integer.valueOf(iIndexOf2).getClass();
                if (iIndexOf2 <= 8) {
                    int iIndexOf3 = "23456789CFGHJMPQRVWX".indexOf(upperCase.charAt(1));
                    Integer.valueOf(iIndexOf3).getClass();
                    if (iIndexOf3 <= 17) {
                        int i = 0;
                        boolean z = false;
                        while (true) {
                            if (i >= iIndexOf) {
                                int i2 = iIndexOf + 1;
                                if (upperCase.length() > i2) {
                                    if (!z && upperCase.length() != iIndexOf + 2) {
                                        while (i2 < upperCase.length()) {
                                            if ("23456789CFGHJMPQRVWX".indexOf(upperCase.charAt(i2)) != -1) {
                                                i2++;
                                            }
                                        }
                                    }
                                }
                                this.f = str.toUpperCase();
                                return;
                            }
                            if (z) {
                                if (upperCase.charAt(i) != '0') {
                                    break;
                                }
                                z = true;
                            } else if ("23456789CFGHJMPQRVWX".indexOf(upperCase.charAt(i)) != -1) {
                                z = false;
                            } else {
                                if (upperCase.charAt(i) != '0') {
                                    break;
                                }
                                if (i != 2 && i != 4) {
                                    if (i != 6) {
                                        break;
                                    } else {
                                        i = 6;
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                    }
                }
            }
        }
        throw new IllegalArgumentException(a.a(str, "The provided code '", "' is not a valid Open Location Code."));
    }
}
