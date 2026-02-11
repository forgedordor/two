package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nmw {
    public static final /* synthetic */ int a = 0;
    private static final int[] b = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093 A[PHI: r6
      0x0093: PHI (r6v2 int) = (r6v1 int), (r6v1 int), (r6v4 int), (r6v4 int), (r6v4 int), (r6v4 int) binds: [B:28:0x0067, B:30:0x006b, B:46:0x008e, B:43:0x0089, B:36:0x007d, B:40:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static nmv a(mfq mfqVar) {
        int i;
        int i2;
        int iD = mfqVar.d(16);
        int iD2 = mfqVar.d(16);
        if (iD2 == 65535) {
            iD2 = mfqVar.d(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = iD2 + i;
        if (iD == 44097) {
            i3 += 2;
        }
        if (mfqVar.d(2) == 3) {
            do {
                mfqVar.d(2);
            } while (mfqVar.p());
        }
        int iD3 = mfqVar.d(10);
        if (mfqVar.p() && mfqVar.d(3) > 0) {
            mfqVar.n(2);
        }
        int i4 = true != mfqVar.p() ? 44100 : 48000;
        int iD4 = mfqVar.d(4);
        if (i4 == 44100 && iD4 == 13) {
            i2 = b[13];
        } else {
            int i5 = 0;
            if (i4 != 48000 || iD4 >= 14) {
                i2 = i5;
            } else {
                i5 = b[iD4];
                int i6 = iD3 % 5;
                if (i6 == 1) {
                    if (iD4 == 3 || iD4 == 8) {
                        i2 = i5 + 1;
                    }
                } else if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 == 4 && (iD4 == 3 || iD4 == 8 || iD4 == 11)) {
                        }
                    }
                } else if (iD4 == 8 || iD4 == 11) {
                }
            }
        }
        return new nmv(i4, i3, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(int i, mfr mfrVar) {
        mfrVar.G(7);
        byte[] bArr = mfrVar.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & 255);
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(mfq mfqVar, nmu nmuVar) throws mby {
        int iD = mfqVar.d(5);
        mfqVar.n(2);
        if (mfqVar.p()) {
            mfqVar.n(5);
        }
        if (iD >= 7 && iD <= 10) {
            mfqVar.m();
        }
        if (mfqVar.p()) {
            int iD2 = mfqVar.d(3);
            if (nmuVar.b == -1 && iD >= 0 && iD <= 15 && (iD2 == 0 || iD2 == 1)) {
                nmuVar.b = iD;
            }
            if (mfqVar.p()) {
                f(mfqVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(mfq mfqVar, nmu nmuVar) throws mby {
        mfqVar.n(2);
        boolean zP = mfqVar.p();
        int iD = mfqVar.d(8);
        for (int i = 0; i < iD; i++) {
            mfqVar.n(2);
            if (mfqVar.p()) {
                mfqVar.n(5);
            }
            if (zP) {
                mfqVar.n(24);
            } else {
                if (mfqVar.p()) {
                    if (!mfqVar.p()) {
                        mfqVar.n(4);
                    }
                    nmuVar.c = mfqVar.d(6) + 1;
                }
                mfqVar.n(4);
            }
        }
        if (mfqVar.p()) {
            mfqVar.n(3);
            if (mfqVar.p()) {
                f(mfqVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean e(mfq mfqVar) {
        if (mfqVar.a() < 66) {
            return false;
        }
        mfqVar.n(66);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void f(mfq mfqVar) throws mby {
        int iD = mfqVar.d(6);
        if (iD < 2 || iD > 42) {
            throw new mby(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iD)), null, false, 1);
        }
        mfqVar.n(iD * 8);
    }
}
