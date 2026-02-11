package defpackage;

import java.math.BigInteger;
import java.security.SecureRandom;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fflf extends ffli {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected fflf(BigInteger bigInteger) {
        fflv fflzVar;
        fflv fflvVar = fflw.a;
        int iBitLength = bigInteger.bitLength();
        if (bigInteger.signum() <= 0 || iBitLength < 2) {
            throw new IllegalArgumentException("'characteristic' must be >= 2");
        }
        if (iBitLength < 3) {
            BigInteger bigInteger2 = ffwm.a;
            if (bigInteger.bitLength() > 31) {
                throw new ArithmeticException("BigInteger out of int range");
            }
            int iIntValue = bigInteger.intValue();
            fflzVar = iIntValue != 2 ? iIntValue != 3 ? new fflz(bigInteger) : fflw.b : fflw.a;
        }
        super(fflzVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static BigInteger i(SecureRandom secureRandom, BigInteger bigInteger) {
        while (true) {
            BigInteger bigIntegerA = ffwm.a(bigInteger.bitLength(), secureRandom);
            if (bigIntegerA.signum() > 0 && bigIntegerA.compareTo(bigInteger) < 0) {
                return bigIntegerA;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffli
    public final ffln a(SecureRandom secureRandom) {
        BigInteger bigIntegerB = this.d.b();
        return d(i(secureRandom, bigIntegerB)).i(d(i(secureRandom, bigIntegerB)));
    }
}
