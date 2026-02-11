package defpackage;

import java.math.BigInteger;
import java.util.Hashtable;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class ffls {
    protected static final ffln[] a = new ffln[0];
    public ffli b;
    protected ffln c;
    protected ffln d;
    protected ffln[] e;
    public Hashtable f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected ffls(ffli ffliVar, ffln fflnVar, ffln fflnVar2, ffln[] fflnVarArr) {
        this.f = null;
        this.b = ffliVar;
        this.c = fflnVar;
        this.d = fflnVar2;
        this.e = fflnVarArr;
    }

    public abstract boolean a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean b() {
        BigInteger bigInteger;
        if (!ffld.b.equals(this.b.h) && (bigInteger = this.b.g) != null) {
            BigInteger bigIntegerAbs = bigInteger.abs();
            ffls fflsVarF = this.b.f();
            int iBitLength = bigIntegerAbs.bitLength();
            if (iBitLength > 0) {
                if (true == bigIntegerAbs.testBit(0)) {
                    fflsVarF = this;
                }
                ffls fflsVarF2 = this;
                for (int i = 1; i < iBitLength; i++) {
                    fflsVarF2 = fflsVarF2.f();
                    if (bigIntegerAbs.testBit(i)) {
                        fflsVarF = fflsVarF.d(fflsVarF2);
                    }
                }
            }
            if (bigInteger.signum() < 0) {
                fflsVarF = fflsVarF.e();
            }
            if (!fflsVarF.q()) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffln c() {
        return this.d;
    }

    public abstract ffls d(ffls fflsVar);

    public abstract ffls e();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ffls) {
            return p((ffls) obj);
        }
        return false;
    }

    public abstract ffls f();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        ffli ffliVar = this.b;
        int i = ffliVar == null ? 0 : ~ffliVar.hashCode();
        if (q()) {
            return i;
        }
        ffls fflsVarM = m();
        return (i ^ (fflsVarM.c.hashCode() * 17)) ^ (fflsVarM.c().hashCode() * 257);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final int j() {
        ffli ffliVar = this.b;
        if (ffliVar == null) {
            return 0;
        }
        return ffliVar.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ffln k() {
        o();
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final ffls l(ffln fflnVar, ffln fflnVar2) {
        return this.b.e(this.c.i(fflnVar), this.d.i(fflnVar2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ffls m() {
        int iJ;
        if (!q() && (iJ = j()) != 0 && iJ != 5) {
            ffln fflnVarS = s();
            if (!fflnVarS.r()) {
                if (this.b == null) {
                    throw new IllegalStateException("Detached points must be in affine coordinates");
                }
                ffln fflnVarA = this.b.a(ffij.a());
                return n(fflnVarS.i(fflnVarA).h().i(fflnVarA));
            }
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ffls n(ffln fflnVar) {
        int iJ = j();
        if (iJ != 1) {
            if (iJ == 2 || iJ == 3 || iJ == 4) {
                ffln fflnVarN = fflnVar.n();
                return l(fflnVarN, fflnVarN.i(fflnVar));
            }
            if (iJ != 6) {
                throw new IllegalStateException("not a projective coordinate system");
            }
        }
        return l(fflnVar, fflnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void o() {
        if (!r()) {
            throw new IllegalStateException("point not in normal form");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(ffls fflsVar) {
        ffls fflsVarM;
        if (fflsVar != null) {
            ffli ffliVar = this.b;
            boolean z = ffliVar == null;
            ffli ffliVar2 = fflsVar.b;
            boolean z2 = ffliVar2 == null;
            boolean zQ = q();
            boolean zQ2 = fflsVar.q();
            if (!zQ && !zQ2) {
                if (z) {
                    if (!z2) {
                        z2 = false;
                        if (!z) {
                        }
                    }
                    fflsVarM = this;
                } else if (!z) {
                    fflsVar = fflsVar.m();
                    fflsVarM = this;
                } else if (z2) {
                    fflsVarM = m();
                } else {
                    if (!ffliVar.h(ffliVar2)) {
                        return false;
                    }
                    ffls[] fflsVarArr = new ffls[2];
                    fflsVarArr[0] = this;
                    fflsVarArr[1] = ffliVar.g(fflsVar);
                    for (int i = 0; i < 2; i++) {
                        ffls fflsVar2 = fflsVarArr[i];
                        if (fflsVar2 != null && ffliVar != fflsVar2.b) {
                            throw new IllegalArgumentException("'points' entries must be null or on this curve");
                        }
                    }
                    int i2 = ffliVar.i;
                    if (i2 != 0 && i2 != 5) {
                        ffln[] fflnVarArr = new ffln[2];
                        int[] iArr = new int[2];
                        int i3 = 0;
                        for (int i4 = 0; i4 < 2; i4++) {
                            ffls fflsVar3 = fflsVarArr[i4];
                            if (fflsVar3 != null && !fflsVar3.r()) {
                                fflnVarArr[i3] = fflsVar3.s();
                                iArr[i3] = i4;
                                i3++;
                            }
                        }
                        if (i3 != 0) {
                            ffln[] fflnVarArr2 = new ffln[i3];
                            fflnVarArr2[0] = fflnVarArr[0];
                            int i5 = 0;
                            while (true) {
                                int i6 = i5 + 1;
                                if (i6 >= i3) {
                                    break;
                                }
                                fflnVarArr2[i6] = fflnVarArr2[i5].i(fflnVarArr[i6]);
                                i5 = i6;
                            }
                            ffln fflnVarH = fflnVarArr2[i5].h();
                            while (i5 > 0) {
                                int i7 = i5 - 1;
                                ffln fflnVar = fflnVarArr[i5];
                                fflnVarArr[i5] = fflnVarArr2[i7].i(fflnVarH);
                                fflnVarH = fflnVarH.i(fflnVar);
                                i5 = i7;
                            }
                            fflnVarArr[0] = fflnVarH;
                            for (int i8 = 0; i8 < i3; i8++) {
                                int i9 = iArr[i8];
                                fflsVarArr[i9] = fflsVarArr[i9].n(fflnVarArr[i8]);
                            }
                        }
                    }
                    fflsVarM = fflsVarArr[0];
                    fflsVar = fflsVarArr[1];
                }
                return fflsVarM.c.equals(fflsVar.c) && fflsVarM.c().equals(fflsVar.c());
            }
            if (zQ && zQ2) {
                return z || z2 || ffliVar.h(ffliVar2);
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean q() {
        if (this.c == null || this.d == null) {
            return true;
        }
        ffln[] fflnVarArr = this.e;
        return fflnVarArr.length > 0 && fflnVarArr[0].s();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean r() {
        int iJ = j();
        return iJ == 0 || iJ == 5 || q() || this.e[0].r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ffln s() {
        ffln[] fflnVarArr = this.e;
        if (fflnVarArr.length <= 0) {
            return null;
        }
        return fflnVarArr[0];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        if (q()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer("(");
        stringBuffer.append(this.c);
        stringBuffer.append(',');
        stringBuffer.append(this.d);
        for (int i = 0; i < this.e.length; i++) {
            stringBuffer.append(',');
            stringBuffer.append(this.e[i]);
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    protected ffls(ffli ffliVar, ffln fflnVar, ffln fflnVar2) {
        ffln[] fflnVarArr;
        int i = ffliVar == null ? 0 : ffliVar.i;
        if (i == 0 || i == 5) {
            fflnVarArr = a;
        } else {
            ffln fflnVarD = ffliVar.d(ffld.b);
            if (i == 1 || i == 2) {
                fflnVarArr = new ffln[]{fflnVarD};
            } else if (i == 3) {
                fflnVarArr = new ffln[]{fflnVarD, fflnVarD, fflnVarD};
            } else if (i != 4) {
                if (i != 6) {
                    throw new IllegalArgumentException("unknown coordinate system");
                }
                fflnVarArr = new ffln[]{fflnVarD};
            } else {
                fflnVarArr = new ffln[]{fflnVarD, ffliVar.e};
            }
        }
        this(ffliVar, fflnVar, fflnVar2, fflnVarArr);
    }
}
