package defpackage;

import java.math.RoundingMode;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eldu {
    public final String a;
    public final char[] b;
    final int c;
    final int d;
    final int e;
    final int f;
    public final byte[] g;
    public final boolean h;
    private final boolean[] i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    public eldu(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            boolean z = true;
            ejwl.c(c < 128, "Non-ASCII character: %s", c);
            if (bArr[c] != -1) {
                z = false;
            }
            ejwl.c(z, "Duplicate character: %s", c);
            bArr[c] = (byte) i;
        }
        this(str, cArr, bArr, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final char a(int i) {
        return this.b[i];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int b(char c) throws eldx {
        if (c > 127) {
            throw new eldx("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c))));
        }
        byte b = this.g[c];
        if (b != -1) {
            return b;
        }
        if (c <= ' ' || c == 127) {
            throw new eldx("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c))));
        }
        throw new eldx("Unrecognized character: " + c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eldu c() {
        if (this.h) {
            return this;
        }
        byte[] bArr = this.g;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        for (int i = 65; i <= 90; i++) {
            int i2 = i | 32;
            byte b = bArr[i];
            byte b2 = bArr[i2];
            if (b == -1) {
                bArrCopyOf[i] = b2;
            } else {
                char c = (char) i;
                char c2 = (char) i2;
                if (b2 != -1) {
                    throw new IllegalStateException(ejxq.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c), Character.valueOf(c2)));
                }
                bArrCopyOf[i2] = b;
            }
        }
        return new eldu(this.a.concat(".ignoreCase()"), this.b, bArrCopyOf, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        int i = 0;
        while (true) {
            char[] cArr = this.b;
            if (i >= cArr.length) {
                return false;
            }
            if (ejuf.f(cArr[i])) {
                return true;
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        int i = 0;
        while (true) {
            char[] cArr = this.b;
            if (i >= cArr.length) {
                return false;
            }
            if (ejuf.g(cArr[i])) {
                return true;
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof eldu) {
            eldu elduVar = (eldu) obj;
            if (this.h == elduVar.h && Arrays.equals(this.b, elduVar.b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean f(int i) {
        return this.i[i % this.e];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(this.b) + (true != this.h ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0064 A[LOOP:0: B:18:0x0060->B:20:0x0064, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private eldu(String str, char[] cArr, byte[] bArr, boolean z) {
        int iNumberOfLeadingZeros;
        this.a = str;
        cArr.getClass();
        this.b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            if (length > 0) {
                switch (eolm.a[roundingMode.ordinal()]) {
                    case 1:
                        eolq.c(((length + (-1)) & length) == 0);
                    case 2:
                    case 3:
                        iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(length);
                        this.d = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i = 1 << (3 - iNumberOfTrailingZeros);
                        this.e = i;
                        this.f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros;
                        this.c = length - 1;
                        this.g = bArr;
                        boolean[] zArr = new boolean[i];
                        for (int i2 = 0; i2 < this.f; i2++) {
                            zArr[eoln.b(i2 * 8, this.d, RoundingMode.CEILING)] = true;
                        }
                        this.i = zArr;
                        this.h = z;
                        return;
                    case 4:
                    case 5:
                        iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(length - 1);
                        this.d = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros2 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i3 = 1 << (3 - iNumberOfTrailingZeros2);
                        this.e = i3;
                        this.f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros2;
                        this.c = length - 1;
                        this.g = bArr;
                        boolean[] zArr2 = new boolean[i3];
                        while (i2 < this.f) {
                        }
                        this.i = zArr2;
                        this.h = z;
                        return;
                    case 6:
                    case 7:
                    case 8:
                        int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(length);
                        iNumberOfLeadingZeros = (31 - iNumberOfLeadingZeros2) + ((((-1257966797) >>> iNumberOfLeadingZeros2) - length) >>> 31);
                        this.d = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros22 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i32 = 1 << (3 - iNumberOfTrailingZeros22);
                        this.e = i32;
                        this.f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros22;
                        this.c = length - 1;
                        this.g = bArr;
                        boolean[] zArr22 = new boolean[i32];
                        while (i2 < this.f) {
                        }
                        this.i = zArr22;
                        this.h = z;
                        return;
                    default:
                        throw new AssertionError();
                }
            } else {
                throw new IllegalArgumentException("x (0) must be > 0");
            }
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
        }
    }
}
