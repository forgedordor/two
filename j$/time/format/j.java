package j$.time.format;

import j$.time.DateTimeException;
import j$.time.temporal.TemporalField;
import java.math.BigInteger;

/* loaded from: classes9.dex */
public class j implements InterfaceC0031e {
    public static final long[] f = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L};
    public final TemporalField a;
    public final int b;
    public final int c;
    public final D d;
    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public j(TemporalField temporalField, int i, int i2, D d) {
        this.a = temporalField;
        this.b = i;
        this.c = i2;
        this.d = d;
        this.e = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public long a(x xVar, long j) {
        return j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean b(v vVar) {
        int i = this.e;
        if (i != -1) {
            return i > 0 && this.b == this.c && this.d == D.NOT_NEGATIVE;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int c(v vVar, long j, int i, int i2) {
        return vVar.g(this.a, j, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public j d() {
        if (this.e == -1) {
            return this;
        }
        return new j(this.a, this.b, this.c, this.d, -1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public j e(int i) {
        return new j(this.a, this.b, this.c, this.d, this.e + i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.time.format.InterfaceC0031e
    public boolean f(x xVar, StringBuilder sb) {
        TemporalField temporalField = this.a;
        Long lA = xVar.a(temporalField);
        if (lA == null) {
            return false;
        }
        long jA = a(xVar, lA.longValue());
        DecimalStyle decimalStyle = xVar.b.c;
        String string = jA == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jA));
        int length = string.length();
        int i = this.c;
        if (length > i) {
            throw new DateTimeException("Field " + String.valueOf(temporalField) + " cannot be printed as the value " + jA + " exceeds the maximum print width of " + i);
        }
        String strA = decimalStyle.a(string);
        int i2 = this.b;
        D d = this.d;
        if (jA >= 0) {
            int i3 = AbstractC0028b.a[d.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    sb.append('+');
                }
            } else if (i2 < 19 && jA >= f[i2]) {
                sb.append('+');
            }
        } else {
            int i4 = AbstractC0028b.a[d.ordinal()];
            if (i4 == 1 || i4 == 2 || i4 == 3) {
                sb.append(decimalStyle.b);
            } else if (i4 == 4) {
                throw new DateTimeException("Field " + String.valueOf(temporalField) + " cannot be printed as the value " + jA + " cannot be negative according to the SignStyle");
            }
        }
        for (int i5 = 0; i5 < i2 - strA.length(); i5++) {
            sb.append(decimalStyle.a);
        }
        sb.append(strA);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x014b, code lost:
    
        if (r2 <= r10) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0170  */
    @Override // j$.time.format.InterfaceC0031e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int j(v vVar, CharSequence charSequence, int i) {
        int i2;
        boolean z;
        boolean z2;
        BigInteger bigIntegerAdd;
        int i3;
        long j;
        long j2;
        int length = charSequence.length();
        if (i == length) {
            return ~i;
        }
        char cCharAt = charSequence.charAt(i);
        DecimalStyle decimalStyle = vVar.a.c;
        decimalStyle.getClass();
        int i4 = this.c;
        D d = this.d;
        int i5 = this.b;
        int i6 = 0;
        if (cCharAt == '+') {
            boolean z3 = vVar.c;
            boolean z4 = i5 == i4;
            int iOrdinal = d.ordinal();
            if (iOrdinal == 0 ? z3 : !(iOrdinal == 1 || iOrdinal == 4 || (!z3 && !z4))) {
                return ~i;
            }
            i2 = i + 1;
            z = false;
            z2 = true;
        } else {
            if (cCharAt == decimalStyle.b) {
                boolean z5 = vVar.c;
                boolean z6 = i5 == i4;
                int iOrdinal2 = d.ordinal();
                if (iOrdinal2 != 0 && iOrdinal2 != 1 && iOrdinal2 != 4 && (z5 || z6)) {
                    return ~i;
                }
                i2 = i + 1;
                z = true;
            } else {
                if (d == D.ALWAYS && vVar.c) {
                    return ~i;
                }
                i2 = i;
                z = false;
            }
            z2 = false;
        }
        int i7 = (vVar.c || b(vVar)) ? i5 : 1;
        int i8 = i2 + i7;
        if (i8 > length) {
            return ~i2;
        }
        if (!vVar.c && !b(vVar)) {
            i4 = 9;
        }
        int i9 = this.e;
        int iMax = Math.max(i9, 0) + i4;
        while (true) {
            bigIntegerAdd = null;
            if (i6 >= 2) {
                i3 = i2;
                j = 0;
                break;
            }
            int iMin = Math.min(iMax + i2, length);
            i3 = i2;
            j2 = 0;
            while (true) {
                if (i3 >= iMin) {
                    break;
                }
                int i10 = i3 + 1;
                int iCharAt = charSequence.charAt(i3) - vVar.a.c.a;
                if (iCharAt < 0 || iCharAt > 9) {
                    iCharAt = -1;
                }
                if (iCharAt >= 0) {
                    if (i10 - i2 > 18) {
                        if (bigIntegerAdd == null) {
                            bigIntegerAdd = BigInteger.valueOf(j2);
                        }
                        bigIntegerAdd = bigIntegerAdd.multiply(BigInteger.TEN).add(BigInteger.valueOf(iCharAt));
                    } else {
                        j2 = (j2 * 10) + iCharAt;
                    }
                    i3 = i10;
                } else if (i3 < i8) {
                    return ~i2;
                }
            }
            if (i9 <= 0 || i6 != 0) {
                break;
            }
            iMax = Math.max(i7, (i3 - i2) - i9);
            i6++;
        }
        j = j2;
        BigInteger bigIntegerDivide = bigIntegerAdd;
        if (z) {
            if (bigIntegerDivide == null) {
                if (j != 0 || !vVar.c) {
                    j = -j;
                    long j3 = j;
                    if (bigIntegerDivide == null) {
                    }
                }
                return ~(i2 - 1);
            }
            if (!bigIntegerDivide.equals(BigInteger.ZERO) || !vVar.c) {
                bigIntegerDivide = bigIntegerDivide.negate();
                long j32 = j;
                if (bigIntegerDivide == null) {
                    return c(vVar, j32, i2, i3);
                }
                if (bigIntegerDivide.bitLength() > 63) {
                    bigIntegerDivide = bigIntegerDivide.divide(BigInteger.TEN);
                    i3--;
                }
                return c(vVar, bigIntegerDivide.longValue(), i2, i3);
            }
            return ~(i2 - 1);
        }
        if (d == D.EXCEEDS_PAD && vVar.c) {
            int i11 = i3 - i2;
            if (!z2) {
                if (i11 > i5) {
                    return ~i2;
                }
            }
        }
        long j322 = j;
        if (bigIntegerDivide == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        TemporalField temporalField = this.a;
        D d = this.d;
        int i = this.c;
        int i2 = this.b;
        if (i2 == 1 && i == 19 && d == D.NORMAL) {
            return "Value(" + String.valueOf(temporalField) + ")";
        }
        if (i2 == i && d == D.NOT_NEGATIVE) {
            return "Value(" + String.valueOf(temporalField) + "," + i2 + ")";
        }
        return "Value(" + String.valueOf(temporalField) + "," + i2 + "," + i + "," + String.valueOf(d) + ")";
    }

    public j(TemporalField temporalField, int i, int i2, D d, int i3) {
        this.a = temporalField;
        this.b = i;
        this.c = i2;
        this.d = d;
        this.e = i3;
    }
}
