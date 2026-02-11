package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import j$.util.DesugarCollections;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Set;
import org.chromium.net.NetError;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fflh extends fflf {
    private static final Set j = DesugarCollections.synchronizedSet(new HashSet());
    private static final ffwl k = new ffwl();
    BigInteger a;
    BigInteger b;
    fflr c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0222, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0243  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fflh(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
        int i;
        super(bigInteger);
        if (!j.contains(bigInteger)) {
            ffwl ffwlVar = k;
            if (!ffwlVar.b(bigInteger)) {
                int iA = ffws.a("org.bouncycastle.ec.fp_max_size", 1042);
                int iA2 = ffws.a("org.bouncycastle.ec.fp_certainty", 100);
                int iBitLength = bigInteger.bitLength();
                if (iA < iBitLength) {
                    throw new IllegalArgumentException("Fp q value out of range");
                }
                fflc.a(bigInteger);
                int iIntValue = bigInteger.mod(BigInteger.valueOf(223092870L)).intValue();
                if (iIntValue % 2 != 0 && iIntValue % 3 != 0 && iIntValue % 5 != 0 && iIntValue % 7 != 0 && iIntValue % 11 != 0 && iIntValue % 13 != 0 && iIntValue % 17 != 0 && iIntValue % 19 != 0 && iIntValue % 23 != 0) {
                    int iIntValue2 = bigInteger.mod(BigInteger.valueOf(58642669L)).intValue();
                    if (iIntValue2 % 29 != 0 && iIntValue2 % 31 != 0 && iIntValue2 % 37 != 0 && iIntValue2 % 41 != 0 && iIntValue2 % 43 != 0) {
                        int iIntValue3 = bigInteger.mod(BigInteger.valueOf(600662303L)).intValue();
                        if (iIntValue3 % 47 != 0 && iIntValue3 % 53 != 0 && iIntValue3 % 59 != 0 && iIntValue3 % 61 != 0 && iIntValue3 % 67 != 0) {
                            int iIntValue4 = bigInteger.mod(BigInteger.valueOf(33984931L)).intValue();
                            if (iIntValue4 % 71 != 0 && iIntValue4 % 73 != 0 && iIntValue4 % 79 != 0 && iIntValue4 % 83 != 0) {
                                int iIntValue5 = bigInteger.mod(BigInteger.valueOf(89809099L)).intValue();
                                if (iIntValue5 % 89 != 0 && iIntValue5 % 97 != 0 && iIntValue5 % EnergyProfile.EVCONNECTOR_TYPE_OTHER != 0 && iIntValue5 % 103 != 0) {
                                    int iIntValue6 = bigInteger.mod(BigInteger.valueOf(167375713L)).intValue();
                                    if (iIntValue6 % 107 != 0 && iIntValue6 % 109 != 0 && iIntValue6 % 113 != 0 && iIntValue6 % 127 != 0) {
                                        int iIntValue7 = bigInteger.mod(BigInteger.valueOf(371700317L)).intValue();
                                        if (iIntValue7 % 131 != 0 && iIntValue7 % 137 != 0 && iIntValue7 % 139 != 0 && iIntValue7 % 149 != 0) {
                                            int iIntValue8 = bigInteger.mod(BigInteger.valueOf(645328247L)).intValue();
                                            if (iIntValue8 % 151 != 0 && iIntValue8 % 157 != 0 && iIntValue8 % 163 != 0 && iIntValue8 % 167 != 0) {
                                                int iIntValue9 = bigInteger.mod(BigInteger.valueOf(1070560157L)).intValue();
                                                if (iIntValue9 % 173 != 0 && iIntValue9 % 179 != 0 && iIntValue9 % 181 != 0 && iIntValue9 % 191 != 0) {
                                                    int iIntValue10 = bigInteger.mod(BigInteger.valueOf(1596463769L)).intValue();
                                                    if (iIntValue10 % 193 != 0 && iIntValue10 % 197 != 0 && iIntValue10 % 199 != 0 && iIntValue10 % 211 != 0) {
                                                        SecureRandom secureRandomA = ffij.a();
                                                        if (iBitLength >= 1536) {
                                                            i = iA2 <= 100 ? 3 : iA2 <= 128 ? 4 : ((iA2 + NetError.ERR_PROXY_AUTH_REQUESTED) >> 1) + 4;
                                                            fflc.a(bigInteger);
                                                            if (secureRandomA == null) {
                                                                throw new IllegalArgumentException("'random' cannot be null");
                                                            }
                                                            if (bigInteger.bitLength() != 2) {
                                                                if (bigInteger.testBit(0)) {
                                                                    BigInteger bigInteger6 = fflc.a;
                                                                    BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger6);
                                                                    BigInteger bigInteger7 = fflc.b;
                                                                    BigInteger bigIntegerSubtract2 = bigInteger.subtract(bigInteger7);
                                                                    int lowestSetBit = bigIntegerSubtract.getLowestSetBit();
                                                                    BigInteger bigIntegerShiftRight = bigIntegerSubtract.shiftRight(lowestSetBit);
                                                                    loop0: for (int i2 = 0; i2 < i; i2++) {
                                                                        BigInteger bigIntegerModPow = ffwm.b(bigInteger7, bigIntegerSubtract2, secureRandomA).modPow(bigIntegerShiftRight, bigInteger);
                                                                        if (!bigIntegerModPow.equals(bigInteger6) && !bigIntegerModPow.equals(bigIntegerSubtract)) {
                                                                            for (int i3 = 1; i3 < lowestSetBit; i3++) {
                                                                                bigIntegerModPow = bigIntegerModPow.modPow(bigInteger7, bigInteger);
                                                                                if (!bigIntegerModPow.equals(bigIntegerSubtract)) {
                                                                                    if (bigIntegerModPow.equals(bigInteger6)) {
                                                                                        break loop0;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            ffwlVar.a(bigInteger);
                                                            this.a = bigInteger;
                                                        } else if (iBitLength >= 1024) {
                                                            if (iA2 > 100) {
                                                                i = iA2 <= 112 ? 5 : ((iA2 + NetError.ERR_TUNNEL_CONNECTION_FAILED) >> 1) + 5;
                                                            }
                                                            fflc.a(bigInteger);
                                                            if (secureRandomA == null) {
                                                            }
                                                        } else {
                                                            if (iBitLength < 512) {
                                                                i = iA2 <= 80 ? 40 : ((iA2 - 79) >> 1) + 40;
                                                            } else if (iA2 > 80) {
                                                                i = iA2 <= 100 ? 7 : ((iA2 - 99) >> 1) + 7;
                                                            }
                                                            fflc.a(bigInteger);
                                                            if (secureRandomA == null) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw new IllegalArgumentException("Fp q value not prime");
            }
            this.a = bigInteger;
        }
        int iBitLength2 = bigInteger.bitLength();
        this.b = (iBitLength2 < 96 || bigInteger.shiftRight(iBitLength2 + (-64)).longValue() != -1) ? null : fflm.b.shiftLeft(iBitLength2).subtract(bigInteger);
        this.c = new fflr(this, null, null);
        this.e = d(bigInteger2);
        this.f = d(bigInteger3);
        this.g = bigInteger4;
        this.h = bigInteger5;
        this.i = 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffli
    public final int c() {
        return this.a.bitLength();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffli
    public final ffln d(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(this.a) >= 0) {
            throw new IllegalArgumentException("x value invalid for Fp field element");
        }
        return new fflm(this.a, this.b, bigInteger);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffli
    protected final ffls e(ffln fflnVar, ffln fflnVar2) {
        return new fflr(this, fflnVar, fflnVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffli
    public final ffls f() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ffli
    public final ffls g(ffls fflsVar) {
        int i;
        return (this == fflsVar.b || this.i != 2 || fflsVar.q() || !((i = fflsVar.b.i) == 2 || i == 3 || i == 4)) ? super.g(fflsVar) : new fflr(this, d(fflsVar.c.d()), d(fflsVar.d.d()), new ffln[]{d(fflsVar.e[0].d())});
    }
}
