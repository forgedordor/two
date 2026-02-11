package defpackage;

import java.util.ArrayList;
import java.util.zip.Inflater;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nmg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static nmf a(byte[] bArr, int i) {
        ArrayList arrayListC;
        int iE;
        mfr mfrVar = new mfr(bArr);
        try {
            mfrVar.L(4);
            iE = mfrVar.e();
            mfrVar.K(0);
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        if (iE == 1886547818) {
            mfrVar.L(8);
            int i2 = mfrVar.b;
            int i3 = mfrVar.c;
            while (i2 < i3) {
                int iE2 = mfrVar.e() + i2;
                if (iE2 > i2 && iE2 <= i3) {
                    int iE3 = mfrVar.e();
                    if (iE3 != 2037673328 && iE3 != 1836279920) {
                        mfrVar.K(iE2);
                        i2 = iE2;
                    }
                    mfrVar.J(iE2);
                    arrayListC = c(mfrVar);
                    break;
                }
                break;
            }
            arrayListC = null;
        } else {
            arrayListC = c(mfrVar);
        }
        if (arrayListC != null) {
            int size = arrayListC.size();
            if (size == 1) {
                nmd nmdVar = (nmd) arrayListC.get(0);
                return new nmf(nmdVar, nmdVar, i);
            }
            if (size == 2) {
                return new nmf((nmd) arrayListC.get(0), (nmd) arrayListC.get(1), i);
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int b(int i) {
        return (i >> 1) ^ (-(i & 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x018b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v10, types: [nmd] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ArrayList c(mfr mfrVar) {
        char c;
        ArrayList arrayList;
        boolean z;
        int i;
        ArrayList nmdVar;
        mfr mfrVar2 = mfrVar;
        ArrayList arrayList2 = null;
        if (mfrVar2.j() != 0) {
            return null;
        }
        char c2 = 7;
        mfrVar2.L(7);
        int iE = mfrVar2.e();
        boolean z2 = true;
        if (iE == 1684433976) {
            mfr mfrVar3 = new mfr();
            Inflater inflater = new Inflater(true);
            try {
                if (!mgb.V(mfrVar2, mfrVar3, inflater)) {
                    return null;
                }
                inflater.end();
                mfrVar2 = mfrVar3;
            } finally {
                inflater.end();
            }
        } else if (iE != 1918990112) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        int i2 = mfrVar2.b;
        int i3 = mfrVar2.c;
        while (i2 < i3) {
            int iE2 = mfrVar2.e() + i2;
            if (iE2 <= i2) {
                return arrayList2;
            }
            if (iE2 > i3) {
                return arrayList2;
            }
            if (mfrVar2.e() == 1835365224) {
                int iE3 = mfrVar2.e();
                if (iE3 > 10000) {
                    c = c2;
                    ArrayList arrayList4 = arrayList2;
                    arrayList = arrayList4;
                    z = z2;
                    i = i3;
                    nmdVar = arrayList4;
                    if (nmdVar != null) {
                        return arrayList;
                    }
                    arrayList3.add(nmdVar);
                } else {
                    float[] fArr = new float[iE3];
                    for (int i4 = 0; i4 < iE3; i4++) {
                        fArr[i4] = Float.intBitsToFloat(mfrVar2.e());
                    }
                    int iE4 = mfrVar2.e();
                    if (iE4 <= 32000) {
                        double d = iE3;
                        double dLog = Math.log(2.0d);
                        int iCeil = (int) Math.ceil(Math.log(d + d) / dLog);
                        mfq mfqVar = new mfq(mfrVar2.a);
                        c = c2;
                        mfqVar.l(mfrVar2.b * 8);
                        float[] fArr2 = new float[iE4 * 5];
                        arrayList = arrayList2;
                        int i5 = 5;
                        z = z2;
                        int[] iArr = new int[5];
                        int i6 = 0;
                        int i7 = 0;
                        while (true) {
                            if (i6 < iE4) {
                                int i8 = 0;
                                while (i8 < i5) {
                                    int iB = iArr[i8] + b(mfqVar.d(iCeil));
                                    if (iB >= iE3 || iB < 0) {
                                        break;
                                    }
                                    fArr2[i7] = fArr[iB];
                                    iArr[i8] = iB;
                                    i8++;
                                    i7++;
                                    i5 = 5;
                                }
                                i6++;
                                i5 = 5;
                            } else {
                                mfqVar.l((mfqVar.c() + 7) & (-8));
                                int i9 = 32;
                                int iD = mfqVar.d(32);
                                nme[] nmeVarArr = new nme[iD];
                                int i10 = 0;
                                while (i10 < iD) {
                                    int iD2 = mfqVar.d(8);
                                    int iD3 = mfqVar.d(8);
                                    int iD4 = mfqVar.d(i9);
                                    if (iD4 <= 128000) {
                                        int i11 = iD;
                                        double d2 = iE4;
                                        int iCeil2 = (int) Math.ceil(Math.log(d2 + d2) / dLog);
                                        int i12 = i10;
                                        float[] fArr3 = new float[iD4 * 3];
                                        float[] fArr4 = new float[iD4 + iD4];
                                        i = i3;
                                        int i13 = 0;
                                        int i14 = 0;
                                        while (i13 < iD4) {
                                            int i15 = iCeil2;
                                            int iB2 = i14 + b(mfqVar.d(iCeil2));
                                            if (iB2 >= 0 && iB2 < iE4) {
                                                int i16 = i13 * 3;
                                                int i17 = iB2 * 5;
                                                fArr3[i16] = fArr2[i17];
                                                fArr3[i16 + 1] = fArr2[i17 + 1];
                                                fArr3[i16 + 2] = fArr2[i17 + 2];
                                                int i18 = i13 + i13;
                                                fArr4[i18] = fArr2[i17 + 3];
                                                fArr4[i18 + 1] = fArr2[i17 + 4];
                                                i13++;
                                                i14 = iB2;
                                                iCeil2 = i15;
                                            }
                                        }
                                        nmeVarArr[i12] = new nme(iD2, fArr3, fArr4, iD3);
                                        i10 = i12 + 1;
                                        iD = i11;
                                        i3 = i;
                                        i9 = 32;
                                    }
                                }
                                i = i3;
                                nmdVar = new nmd(nmeVarArr);
                            }
                        }
                        i = i3;
                        nmdVar = arrayList;
                        break;
                    }
                    if (nmdVar != null) {
                    }
                }
            } else {
                c = c2;
                arrayList = arrayList2;
                z = z2;
                i = i3;
            }
            mfrVar2.K(iE2);
            i2 = iE2;
            c2 = c;
            arrayList2 = arrayList;
            z2 = z;
            i3 = i;
        }
        return arrayList3;
    }
}
