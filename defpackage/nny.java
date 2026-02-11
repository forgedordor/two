package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nny {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(mfr mfrVar, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return mfrVar.j() + 1;
            case 7:
                return mfrVar.n() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(mfr mfrVar, noc nocVar, boolean z, nnx nnxVar) {
        try {
            long jT = mfrVar.t();
            if (!z) {
                jT *= nocVar.b;
            }
            nnxVar.a = jT;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(mfr mfrVar, noc nocVar, int i, nnx nnxVar) {
        int iA;
        long jR = mfrVar.r();
        long j = jR >>> 16;
        if (j != i) {
            return false;
        }
        boolean z = (j & 1) == 1;
        long j2 = jR >> 12;
        long j3 = jR >> 8;
        long j4 = jR >> 4;
        long j5 = jR >> 1;
        long j6 = jR & 1;
        int i2 = (int) (j4 & 15);
        if (i2 > 7 ? !(i2 > 10 || nocVar.g != 2) : i2 == nocVar.g - 1) {
            int i3 = (int) (j5 & 7);
            if ((i3 == 0 || i3 == nocVar.i) && j6 != 1 && b(mfrVar, nocVar, z, nnxVar) && (iA = a(mfrVar, (int) (j2 & 15))) != -1 && iA <= nocVar.b) {
                int i4 = nocVar.e;
                int i5 = (int) (j3 & 15);
                if (i5 != 0) {
                    if (i5 <= 11) {
                        if (i5 == nocVar.f) {
                            int iJ = mfrVar.j();
                            int i6 = mfrVar.b;
                            byte[] bArr = mfrVar.a;
                            int i7 = i6 - 1;
                            String str = mgb.a;
                            int i8 = 0;
                            for (int i9 = mfrVar.b; i9 < i7; i9++) {
                                i8 = mgb.d[i8 ^ (bArr[i9] & 255)];
                            }
                            if (iJ == i8) {
                                return true;
                            }
                        }
                    } else if (i5 == 12) {
                        if (mfrVar.j() * 1000 == i4) {
                        }
                    } else if (i5 <= 14) {
                        int iN = mfrVar.n();
                        if (i5 == 14) {
                            iN *= 10;
                        }
                        if (iN == i4) {
                        }
                    }
                }
            }
        }
        return false;
    }
}
