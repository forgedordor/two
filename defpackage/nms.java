package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nms {
    public static final /* synthetic */ int a = 0;
    private static final int[] b = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    private static final int[] c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static nmr a(byte[] bArr) {
        return b(new mfq(bArr), false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a1, code lost:
    
        if (r13 != 3) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static nmr b(mfq mfqVar, boolean z) throws mby {
        int iC = c(mfqVar);
        int iD = d(mfqVar);
        int iD2 = mfqVar.d(4);
        String strG = a.g(iC, "mp4a.40.");
        int i = 22;
        if (iC == 5 || iC == 29) {
            iD = d(mfqVar);
            iC = c(mfqVar);
            if (iC == 22) {
                iD2 = mfqVar.d(4);
            }
        }
        if (z) {
            int i2 = 3;
            if (iC != 1 && iC != 2 && iC != 3 && iC != 4 && iC != 6 && iC != 7 && iC != 17) {
                switch (iC) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw new mby(a.g(iC, "Unsupported audio object type: "), null, false, 1);
                }
            }
            if (mfqVar.p()) {
                mff.f("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (mfqVar.p()) {
                mfqVar.n(14);
            }
            boolean zP = mfqVar.p();
            if (iD2 == 0) {
                throw new UnsupportedOperationException();
            }
            if (iC == 6) {
                mfqVar.n(3);
                if (zP) {
                    if (iC == 22) {
                        mfqVar.n(16);
                    } else {
                        i = iC;
                    }
                    if (i == 17 || i == 19 || i == 20 || i == 23) {
                        mfqVar.n(3);
                    }
                    mfqVar.n(1);
                }
                switch (iC) {
                    case 17:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        int iD3 = mfqVar.d(2);
                        if (iD3 == 2) {
                            i2 = iD3;
                        }
                        throw new mby(a.g(i2, "Unsupported epConfig: "), null, false, 1);
                }
            }
            if (iC == 20) {
                iC = 20;
                mfqVar.n(3);
            }
            if (zP) {
            }
            switch (iC) {
            }
        }
        int i3 = c[iD2];
        if (i3 != -1) {
            return new nmr(iD, i3, strG);
        }
        throw new mby(null, null, true, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int c(mfq mfqVar) {
        int iD = mfqVar.d(5);
        return iD == 31 ? mfqVar.d(6) + 32 : iD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int d(mfq mfqVar) throws mby {
        int iD = mfqVar.d(4);
        if (iD == 15) {
            if (mfqVar.a() >= 24) {
                return mfqVar.d(24);
            }
            throw new mby("AAC header insufficient data", null, true, 1);
        }
        if (iD < 13) {
            return b[iD];
        }
        throw new mby("AAC header wrong Sampling Frequency Index", null, true, 1);
    }
}
