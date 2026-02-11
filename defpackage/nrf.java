package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nrf extends nqm {
    public static final nrd a = new Object() { // from class: nrd
    };
    private final nrd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nrf(nrd nrdVar) {
        this.b = nrdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int d(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int e(byte[] bArr, int i, int i2) {
        int iF = f(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iF;
        }
        while (true) {
            int length = bArr.length;
            if (iF >= length - 1) {
                return length;
            }
            int i3 = iF + 1;
            if ((iF - i) % 2 == 0 && bArr[i3] == 0) {
                return iF;
            }
            iF = f(bArr, i3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int f(byte[] bArr, int i) {
        while (true) {
            int length = bArr.length;
            if (i >= length) {
                return length;
            }
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int g(mfr mfrVar, int i) {
        byte[] bArr = mfrVar.a;
        int i2 = mfrVar.b;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ekgb h(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return ekgb.r("");
        }
        int i3 = ekgb.d;
        ekfw ekfwVar = new ekfw();
        int iE = e(bArr, i2, i);
        while (i2 < iE) {
            ekfwVar.h(new String(bArr, i2, iE - i2, k(i)));
            i2 = d(i) + iE;
            iE = e(bArr, i2, i);
        }
        ekgb ekgbVarG = ekfwVar.g();
        return ekgbVarG.isEmpty() ? ekgb.r("") : ekgbVarG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String i(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String j(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Charset k(int i) {
        return i != 1 ? i != 2 ? i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068 A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:3:0x0006, B:7:0x0013, B:18:0x003b, B:21:0x0046, B:23:0x0068, B:27:0x006e, B:39:0x008a, B:40:0x008c, B:43:0x0092, B:46:0x009c, B:29:0x0078, B:33:0x007f, B:8:0x0020), top: B:53:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008a A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:3:0x0006, B:7:0x0013, B:18:0x003b, B:21:0x0046, B:23:0x0068, B:27:0x006e, B:39:0x008a, B:40:0x008c, B:43:0x0092, B:46:0x009c, B:29:0x0078, B:33:0x007f, B:8:0x0020), top: B:53:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean l(mfr mfrVar, int i, int i2, boolean z) {
        boolean z2;
        int iL;
        long jL;
        int iN;
        int i3;
        int i4 = mfrVar.b;
        while (true) {
            try {
                z2 = true;
                z2 = true;
                int i5 = 1;
                int i6 = 1;
                if (mfrVar.a() >= i2) {
                    if (i >= 3) {
                        iL = mfrVar.e();
                        jL = mfrVar.r();
                        iN = mfrVar.n();
                    } else {
                        iL = mfrVar.l();
                        jL = mfrVar.l();
                        iN = 0;
                    }
                    if (iL == 0 && jL == 0 && iN == 0) {
                        break;
                    }
                    if (i != 4 || z) {
                        if (i != 4) {
                            if ((iN & 64) == 0) {
                                i5 = 0;
                            }
                            int i7 = i5;
                            i6 = iN & 1;
                            i3 = i7;
                        } else if (i == 3) {
                            i3 = (iN & 32) != 0 ? 1 : 0;
                            if ((iN & 128) == 0) {
                                i6 = 0;
                            }
                        } else {
                            i3 = 0;
                            i6 = 0;
                        }
                        if (i6 != 0) {
                            i3 += 4;
                        }
                        if (jL < i3 && mfrVar.a() >= jL) {
                            mfrVar.L((int) jL);
                        }
                    } else {
                        if ((8421504 & jL) != 0) {
                            break;
                        }
                        jL = ((jL >> 24) << 21) | (((jL >> 16) & 255) << 14) | (jL & 255) | (((jL >> 8) & 255) << 7);
                        if (i != 4) {
                        }
                        if (i6 != 0) {
                        }
                        if (jL < i3) {
                            break;
                        }
                        mfrVar.L((int) jL);
                    }
                } else {
                    break;
                }
            } finally {
                mfrVar.K(i4);
            }
        }
        z2 = false;
        return z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static byte[] m(byte[] bArr, int i, int i2) {
        return i2 <= i ? mgb.b : Arrays.copyOfRange(bArr, i, i2);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[GOTO]}, finally: {[GOTO, INVOKE, INVOKE] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Incorrect finally slice size: {[GOTO, INVOKE, INVOKE, CONST] complete}, expected: {[GOTO, INVOKE, INVOKE] complete} */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0293 A[Catch: all -> 0x0157, Exception -> 0x0301, OutOfMemoryError -> 0x0304, TryCatch #5 {all -> 0x0157, blocks: (B:82:0x0100, B:84:0x012c, B:87:0x013a, B:104:0x0178, B:108:0x01ac, B:117:0x01d9, B:130:0x020b, B:132:0x0222, B:153:0x0281, B:155:0x0293, B:162:0x02d7, B:164:0x02ed, B:159:0x02b5, B:161:0x02cd, B:180:0x031d, B:187:0x0360, B:190:0x038f, B:193:0x03a0, B:194:0x03a8, B:196:0x03ac, B:198:0x03b3, B:199:0x03b7, B:206:0x03d6, B:210:0x03fb, B:212:0x0406, B:213:0x0436, B:214:0x0443, B:216:0x0447, B:218:0x044e, B:219:0x0452, B:223:0x0468, B:231:0x047a, B:233:0x04a4, B:234:0x04b3, B:236:0x04bf), top: B:252:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02b5 A[Catch: all -> 0x0157, Exception -> 0x0301, OutOfMemoryError -> 0x0304, TryCatch #5 {all -> 0x0157, blocks: (B:82:0x0100, B:84:0x012c, B:87:0x013a, B:104:0x0178, B:108:0x01ac, B:117:0x01d9, B:130:0x020b, B:132:0x0222, B:153:0x0281, B:155:0x0293, B:162:0x02d7, B:164:0x02ed, B:159:0x02b5, B:161:0x02cd, B:180:0x031d, B:187:0x0360, B:190:0x038f, B:193:0x03a0, B:194:0x03a8, B:196:0x03ac, B:198:0x03b3, B:199:0x03b7, B:206:0x03d6, B:210:0x03fb, B:212:0x0406, B:213:0x0436, B:214:0x0443, B:216:0x0447, B:218:0x044e, B:219:0x0452, B:223:0x0468, B:231:0x047a, B:233:0x04a4, B:234:0x04b3, B:236:0x04bf), top: B:252:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static nrg n(int i, mfr mfrVar, boolean z, int i2, nrd nrdVar) {
        int iM;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        int i5;
        String str;
        nrg nrgVar;
        int i6;
        nrg nqyVar;
        nrg nrjVar;
        int iF;
        String strC;
        int iJ = mfrVar.j();
        int iJ2 = mfrVar.j();
        int iJ3 = mfrVar.j();
        int iJ4 = i >= 3 ? mfrVar.j() : 0;
        if (i == 4) {
            iM = mfrVar.m();
            if (!z) {
                iM = ((iM >> 24) << 21) | (iM & 255) | (((iM >> 8) & 255) << 7) | (((iM >> 16) & 255) << 14);
            }
        } else {
            iM = i == 3 ? mfrVar.m() : mfrVar.l();
        }
        int iN = i >= 3 ? mfrVar.n() : 0;
        if (iJ == 0 && iJ2 == 0 && iJ3 == 0 && iJ4 == 0 && iM == 0 && iN == 0) {
            mfrVar.K(mfrVar.c);
            return null;
        }
        int i7 = mfrVar.b + iM;
        if (i7 > mfrVar.c) {
            mff.f("Id3Decoder", "Frame size exceeds remaining tag data");
            mfrVar.K(mfrVar.c);
            return null;
        }
        if (nrdVar != null) {
            mfrVar.K(i7);
            return null;
        }
        if (i == 3) {
            int i8 = iN & 64;
            i3 = (iN & 128) != 0 ? 1 : 0;
            i5 = 0;
            z3 = i8 != 0;
            z2 = (iN & 32) != 0;
            i4 = i3;
        } else if (i == 4) {
            boolean z4 = (iN & 64) != 0;
            int i9 = (iN & 8) != 0 ? 1 : 0;
            z3 = (iN & 4) != 0;
            i5 = (iN & 2) != 0 ? 1 : 0;
            i4 = iN & 1;
            int i10 = i9;
            z2 = z4;
            i3 = i10;
        } else {
            i3 = 0;
            i4 = 0;
            z2 = false;
            z3 = false;
            i5 = 0;
        }
        if (i3 != 0 || z3) {
            mff.f("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            mfrVar.K(i7);
            return null;
        }
        if (z2) {
            mfrVar.L(1);
            iM--;
        }
        if (i4 != 0) {
            mfrVar.L(4);
            iM -= 4;
        }
        if (i5 != 0) {
            iM = g(mfrVar, iM);
        }
        try {
            try {
                if (iJ == 84 && iJ2 == 88 && iJ3 == 88 && (i == 2 || iJ4 == 88)) {
                    if (iM > 0) {
                        int iJ5 = mfrVar.j();
                        int i11 = iM - 1;
                        byte[] bArr = new byte[i11];
                        mfrVar.F(bArr, 0, i11);
                        int iE = e(bArr, 0, iJ5);
                        nqyVar = new nrl("TXXX", new String(bArr, 0, iE, k(iJ5)), h(bArr, iJ5, iE + d(iJ5)));
                        i5 = iJ;
                        str = "Id3Decoder";
                        mfrVar.K(i7);
                        nrgVar = nqyVar;
                        e = null;
                    }
                    i5 = iJ;
                    str = "Id3Decoder";
                    nqyVar = null;
                    mfrVar.K(i7);
                    nrgVar = nqyVar;
                    e = null;
                } else if (iJ == 84) {
                    String strJ = j(i, 84, iJ2, iJ3, iJ4);
                    if (iM > 0) {
                        int iJ6 = mfrVar.j();
                        int i12 = iM - 1;
                        byte[] bArr2 = new byte[i12];
                        mfrVar.F(bArr2, 0, i12);
                        i5 = iJ;
                        nqyVar = new nrl(strJ, null, h(bArr2, iJ6, 0));
                        str = "Id3Decoder";
                        mfrVar.K(i7);
                        nrgVar = nqyVar;
                        e = null;
                    }
                    i5 = iJ;
                    str = "Id3Decoder";
                    nqyVar = null;
                    mfrVar.K(i7);
                    nrgVar = nqyVar;
                    e = null;
                } else {
                    if (iJ != 87) {
                        i6 = iJ;
                    } else if (iJ2 != 88 || iJ3 != 88 || (i != 2 && iJ4 != 88)) {
                        i6 = 87;
                    } else if (iM <= 0) {
                        i5 = iJ;
                        str = "Id3Decoder";
                        nqyVar = null;
                        mfrVar.K(i7);
                        nrgVar = nqyVar;
                        e = null;
                    } else {
                        int iJ7 = mfrVar.j();
                        int i13 = iM - 1;
                        byte[] bArr3 = new byte[i13];
                        mfrVar.F(bArr3, 0, i13);
                        int iE2 = e(bArr3, 0, iJ7);
                        String str2 = new String(bArr3, 0, iE2, k(iJ7));
                        int iD = iE2 + d(iJ7);
                        nqyVar = new nrm("WXXX", str2, i(bArr3, iD, f(bArr3, iD), StandardCharsets.ISO_8859_1));
                        i5 = iJ;
                        str = "Id3Decoder";
                        mfrVar.K(i7);
                        nrgVar = nqyVar;
                        e = null;
                    }
                    if (i6 == 87) {
                        String strJ2 = j(i, 87, iJ2, iJ3, iJ4);
                        byte[] bArr4 = new byte[iM];
                        mfrVar.F(bArr4, 0, iM);
                        nqyVar = new nrm(strJ2, null, new String(bArr4, 0, f(bArr4, 0), StandardCharsets.ISO_8859_1));
                    } else {
                        if (i6 == 80) {
                            if (iJ2 == 82 && iJ3 == 73 && iJ4 == 86) {
                                byte[] bArr5 = new byte[iM];
                                mfrVar.F(bArr5, 0, iM);
                                int iF2 = f(bArr5, 0);
                                nqyVar = new nrk(new String(bArr5, 0, iF2, StandardCharsets.ISO_8859_1), m(bArr5, iF2 + 1, iM));
                            } else {
                                i6 = 80;
                            }
                        }
                        try {
                            if (i6 != 71) {
                                str = "Id3Decoder";
                                try {
                                    if (i == 2) {
                                        if (i6 == 80 && iJ2 == 73 && iJ3 == 67) {
                                            int iJ8 = mfrVar.j();
                                            Charset charsetK = k(iJ8);
                                            int i14 = iM - 1;
                                            byte[] bArr6 = new byte[i14];
                                            mfrVar.F(bArr6, 0, i14);
                                            if (i != 2) {
                                                strC = "image/".concat(String.valueOf(ejuf.c(new String(bArr6, 0, 3, StandardCharsets.ISO_8859_1))));
                                                if ("image/jpg".equals(strC)) {
                                                    strC = "image/jpeg";
                                                }
                                                iF = 2;
                                            } else {
                                                iF = f(bArr6, 0);
                                                strC = ejuf.c(new String(bArr6, 0, iF, StandardCharsets.ISO_8859_1));
                                                if (strC.indexOf(47) == -1) {
                                                    strC = "image/".concat(String.valueOf(strC));
                                                }
                                            }
                                            int i15 = bArr6[iF + 1] & 255;
                                            int i16 = iF + 2;
                                            int iE3 = e(bArr6, i16, iJ8);
                                            i5 = iJ;
                                            nqyVar = new nqx(strC, new String(bArr6, i16, iE3 - i16, charsetK), i15, m(bArr6, iE3 + d(iJ8), i14));
                                            mfrVar.K(i7);
                                            nrgVar = nqyVar;
                                            e = null;
                                        }
                                        i5 = iJ;
                                        if (i6 == 67 || iJ2 != 79 || iJ3 != 77 || (iJ4 != 77 && i != 2)) {
                                            if (i6 != 67 && iJ2 == 72 && iJ3 == 65 && iJ4 == 80) {
                                                int i17 = mfrVar.b;
                                                int iF3 = f(mfrVar.a, i17);
                                                String str3 = new String(mfrVar.a, i17, iF3 - i17, StandardCharsets.ISO_8859_1);
                                                mfrVar.K(iF3 + 1);
                                                int iE4 = mfrVar.e();
                                                int iE5 = mfrVar.e();
                                                long jR = mfrVar.r();
                                                if (jR == 4294967295L) {
                                                    jR = -1;
                                                }
                                                long j = jR;
                                                long jR2 = mfrVar.r();
                                                if (jR2 == 4294967295L) {
                                                    jR2 = -1;
                                                }
                                                long j2 = jR2;
                                                ArrayList arrayList = new ArrayList();
                                                int i18 = i17 + iM;
                                                while (mfrVar.b < i18) {
                                                    nrg nrgVarN = n(i, mfrVar, z, i2, null);
                                                    if (nrgVarN != null) {
                                                        arrayList.add(nrgVarN);
                                                    }
                                                }
                                                nrjVar = new nqz(str3, iE4, iE5, j, j2, (nrg[]) arrayList.toArray(new nrg[0]));
                                            } else if (i6 != 67 && iJ2 == 84 && iJ3 == 79 && iJ4 == 67) {
                                                int i19 = mfrVar.b;
                                                int iF4 = f(mfrVar.a, i19);
                                                String str4 = new String(mfrVar.a, i19, iF4 - i19, StandardCharsets.ISO_8859_1);
                                                mfrVar.K(iF4 + 1);
                                                int iJ9 = mfrVar.j();
                                                boolean z5 = (iJ9 & 2) != 0;
                                                int i20 = iJ9 & 1;
                                                int iJ10 = mfrVar.j();
                                                String[] strArr = new String[iJ10];
                                                int i21 = 0;
                                                while (i21 < iJ10) {
                                                    int i22 = mfrVar.b;
                                                    int i23 = i19;
                                                    int iF5 = f(mfrVar.a, i22);
                                                    String[] strArr2 = strArr;
                                                    strArr2[i21] = new String(mfrVar.a, i22, iF5 - i22, StandardCharsets.ISO_8859_1);
                                                    mfrVar.K(iF5 + 1);
                                                    i21++;
                                                    i19 = i23;
                                                    iJ10 = iJ10;
                                                    str4 = str4;
                                                    strArr = strArr2;
                                                }
                                                int i24 = i19;
                                                String str5 = str4;
                                                String[] strArr3 = strArr;
                                                ArrayList arrayList2 = new ArrayList();
                                                int i25 = i24 + iM;
                                                while (mfrVar.b < i25) {
                                                    nrg nrgVarN2 = n(i, mfrVar, z, i2, null);
                                                    if (nrgVarN2 != null) {
                                                        arrayList2.add(nrgVarN2);
                                                    }
                                                }
                                                nrjVar = new nra(str5, z5, 1 == i20, strArr3, (nrg[]) arrayList2.toArray(new nrg[0]));
                                            } else if (i6 != 77 && iJ2 == 76 && iJ3 == 76 && iJ4 == 84) {
                                                int iN2 = mfrVar.n();
                                                int iL = mfrVar.l();
                                                int iL2 = mfrVar.l();
                                                int iJ11 = mfrVar.j();
                                                int iJ12 = mfrVar.j();
                                                mfq mfqVar = new mfq();
                                                mfqVar.i(mfrVar);
                                                int i26 = ((iM - 10) * 8) / (iJ11 + iJ12);
                                                int[] iArr = new int[i26];
                                                int[] iArr2 = new int[i26];
                                                for (int i27 = 0; i27 < i26; i27++) {
                                                    int iD2 = mfqVar.d(iJ11);
                                                    int iD3 = mfqVar.d(iJ12);
                                                    iArr[i27] = iD2;
                                                    iArr2[i27] = iD3;
                                                }
                                                nrjVar = new nrj(iN2, iL, iL2, iArr, iArr2);
                                            } else {
                                                String strJ3 = j(i, i6, iJ2, iJ3, iJ4);
                                                byte[] bArr7 = new byte[iM];
                                                mfrVar.F(bArr7, 0, iM);
                                                nqyVar = new nqy(strJ3, bArr7);
                                            }
                                            nqyVar = nrjVar;
                                        } else if (iM < 4) {
                                            nqyVar = null;
                                        } else {
                                            int iJ13 = mfrVar.j();
                                            Charset charsetK2 = k(iJ13);
                                            byte[] bArr8 = new byte[3];
                                            mfrVar.F(bArr8, 0, 3);
                                            String str6 = new String(bArr8, 0, 3);
                                            int i28 = iM - 4;
                                            byte[] bArr9 = new byte[i28];
                                            mfrVar.F(bArr9, 0, i28);
                                            int iE6 = e(bArr9, 0, iJ13);
                                            String str7 = new String(bArr9, 0, iE6, charsetK2);
                                            int iD4 = iE6 + d(iJ13);
                                            nqyVar = new nrb(str6, str7, i(bArr9, iD4, e(bArr9, iD4, iJ13), charsetK2));
                                        }
                                        mfrVar.K(i7);
                                        nrgVar = nqyVar;
                                        e = null;
                                    } else {
                                        if (i6 == 65 && iJ2 == 80 && iJ3 == 73 && iJ4 == 67) {
                                            int iJ82 = mfrVar.j();
                                            Charset charsetK3 = k(iJ82);
                                            int i142 = iM - 1;
                                            byte[] bArr62 = new byte[i142];
                                            mfrVar.F(bArr62, 0, i142);
                                            if (i != 2) {
                                            }
                                            int i152 = bArr62[iF + 1] & 255;
                                            int i162 = iF + 2;
                                            int iE32 = e(bArr62, i162, iJ82);
                                            i5 = iJ;
                                            nqyVar = new nqx(strC, new String(bArr62, i162, iE32 - i162, charsetK3), i152, m(bArr62, iE32 + d(iJ82), i142));
                                        } else {
                                            i5 = iJ;
                                            if (i6 == 67) {
                                                if (i6 != 67) {
                                                    if (i6 != 67) {
                                                        if (i6 != 77) {
                                                        }
                                                        String strJ32 = j(i, i6, iJ2, iJ3, iJ4);
                                                        byte[] bArr72 = new byte[iM];
                                                        mfrVar.F(bArr72, 0, iM);
                                                        nqyVar = new nqy(strJ32, bArr72);
                                                    }
                                                }
                                            }
                                        }
                                        mfrVar.K(i7);
                                        nrgVar = nqyVar;
                                        e = null;
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    mfrVar.K(i7);
                                    nrgVar = null;
                                    if (nrgVar == null) {
                                    }
                                    return nrgVar;
                                } catch (OutOfMemoryError e2) {
                                    e = e2;
                                    mfrVar.K(i7);
                                    nrgVar = null;
                                    if (nrgVar == null) {
                                    }
                                    return nrgVar;
                                }
                            } else if (iJ2 != 69 || iJ3 != 79) {
                                str = "Id3Decoder";
                                i6 = 71;
                                if (i == 2) {
                                }
                            } else if (iJ4 == 66 || i == 2) {
                                try {
                                    int iJ14 = mfrVar.j();
                                    Charset charsetK4 = k(iJ14);
                                    int i29 = iM - 1;
                                    byte[] bArr10 = new byte[i29];
                                    mfrVar.F(bArr10, 0, i29);
                                    int iF6 = f(bArr10, 0);
                                    str = "Id3Decoder";
                                    String strF = mbw.f(new String(bArr10, 0, iF6, StandardCharsets.ISO_8859_1));
                                    int i30 = iF6 + 1;
                                    int iE7 = e(bArr10, i30, iJ14);
                                    String strI = i(bArr10, i30, iE7, charsetK4);
                                    int iD5 = iE7 + d(iJ14);
                                    int iE8 = e(bArr10, iD5, iJ14);
                                    i5 = iJ;
                                    nqyVar = new nrc(strF, strI, i(bArr10, iD5, iE8, charsetK4), m(bArr10, iE8 + d(iJ14), i29));
                                    mfrVar.K(i7);
                                    nrgVar = nqyVar;
                                    e = null;
                                } catch (Exception e3) {
                                    e = e3;
                                    str = "Id3Decoder";
                                    i5 = iJ;
                                    mfrVar.K(i7);
                                    nrgVar = null;
                                    if (nrgVar == null) {
                                    }
                                    return nrgVar;
                                } catch (OutOfMemoryError e4) {
                                    e = e4;
                                    str = "Id3Decoder";
                                    i5 = iJ;
                                    mfrVar.K(i7);
                                    nrgVar = null;
                                    if (nrgVar == null) {
                                    }
                                    return nrgVar;
                                }
                            } else {
                                i6 = 71;
                                str = "Id3Decoder";
                                if (i == 2) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                        } catch (OutOfMemoryError e6) {
                            e = e6;
                        }
                    }
                    i5 = iJ;
                    str = "Id3Decoder";
                    mfrVar.K(i7);
                    nrgVar = nqyVar;
                    e = null;
                }
            } catch (Throwable th) {
                mfrVar.K(i7);
                throw th;
            }
        } catch (Exception e7) {
            e = e7;
            i5 = iJ;
            str = "Id3Decoder";
            mfrVar.K(i7);
            nrgVar = null;
            if (nrgVar == null) {
            }
            return nrgVar;
        } catch (OutOfMemoryError e8) {
            e = e8;
            i5 = iJ;
            str = "Id3Decoder";
            mfrVar.K(i7);
            nrgVar = null;
            if (nrgVar == null) {
            }
            return nrgVar;
        }
        if (nrgVar == null) {
            mff.g(str, "Failed to decode frame: id=" + j(i, i5, iJ2, iJ3, iJ4) + ", frameSize=" + iM, e);
        }
        return nrgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nqm
    protected final mbt b(nql nqlVar, ByteBuffer byteBuffer) {
        return c(byteBuffer.array(), byteBuffer.limit());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mbt c(byte[] bArr, int i) {
        nre nreVar;
        ArrayList arrayList = new ArrayList();
        mfr mfrVar = new mfr(bArr, i);
        boolean z = false;
        if (mfrVar.a() < 10) {
            mff.f("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iL = mfrVar.l();
            if (iL == 4801587) {
                int iJ = mfrVar.j();
                mfrVar.L(1);
                int iJ2 = mfrVar.j();
                int i2 = mfrVar.i();
                if (iJ == 2) {
                    if ((iJ2 & 64) != 0) {
                        mff.f("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                    }
                    nreVar = new nre(iJ, iJ >= 4 && (iJ2 & 128) != 0, i2);
                } else {
                    if (iJ == 3) {
                        if ((iJ2 & 64) != 0) {
                            int iE = mfrVar.e();
                            mfrVar.L(iE);
                            i2 -= iE + 4;
                        }
                    } else if (iJ == 4) {
                        if ((iJ2 & 64) != 0) {
                            int i3 = mfrVar.i();
                            mfrVar.L(i3 - 4);
                            i2 -= i3;
                        }
                        if ((iJ2 & 16) != 0) {
                            i2 -= 10;
                        }
                    } else {
                        mff.f("Id3Decoder", a.g(iJ, "Skipped ID3 tag with unsupported majorVersion="));
                    }
                    if (iJ >= 4) {
                        nreVar = new nre(iJ, iJ >= 4 && (iJ2 & 128) != 0, i2);
                    }
                }
                if (nreVar != null) {
                    return null;
                }
                int i4 = mfrVar.b;
                int i5 = nreVar.a;
                int i6 = i5 == 2 ? 6 : 10;
                boolean z2 = nreVar.b;
                int iG = nreVar.c;
                if (z2) {
                    iG = g(mfrVar, iG);
                }
                mfrVar.J(i4 + iG);
                if (!l(mfrVar, i5, i6, false)) {
                    if (i5 != 4 || !l(mfrVar, 4, i6, true)) {
                        mff.f("Id3Decoder", a.g(i5, "Failed to validate ID3 tag with majorVersion="));
                        return null;
                    }
                    z = true;
                }
                while (mfrVar.a() >= i6) {
                    nrg nrgVarN = n(i5, mfrVar, z, i6, this.b);
                    if (nrgVarN != null) {
                        arrayList.add(nrgVarN);
                    }
                }
                return new mbt(arrayList);
            }
            mff.f("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.valueOf(String.format("%06X", Integer.valueOf(iL)))));
        }
        nreVar = null;
        if (nreVar != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public nrf() {
        this(null);
    }
}
