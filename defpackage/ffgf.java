package defpackage;

import java.io.EOFException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffgf {
    public static final byte[] a = ffge.b("0123456789abcdef");
    public static final long[] b = {-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        r1 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0079, code lost:
    
        return r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b A[LOOP:1: B:14:0x002a->B:36:0x006b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0064 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int a(ffez ffezVar, fffn fffnVar, boolean z) {
        int i;
        byte[] bArr;
        int i2;
        int i3;
        byte[] bArr2;
        int i4;
        fffw fffwVar = ffezVar.a;
        int i5 = -1;
        if (fffwVar != null) {
            int[] iArr = fffnVar.c;
            int i6 = fffwVar.b;
            int i7 = fffwVar.c;
            byte[] bArr3 = fffwVar.a;
            fffw fffwVar2 = fffwVar;
            int i8 = -1;
            int i9 = 0;
            loop0: while (true) {
                int i10 = iArr[i9];
                int i11 = iArr[i9 + 1];
                if (i11 != -1) {
                    i8 = i11;
                }
                if (fffwVar2 != null) {
                    int i12 = i9 + 2;
                    if (i10 >= 0) {
                        int i13 = i6 + 1;
                        int i14 = bArr3[i6] & 255;
                        int i15 = i12 + i10;
                        while (i12 != i15) {
                            if (i14 == iArr[i12]) {
                                i = iArr[i12 + i10];
                                if (i13 == i7) {
                                    fffwVar2 = fffwVar2.f;
                                    fffwVar2.getClass();
                                    i3 = fffwVar2.b;
                                    i2 = fffwVar2.c;
                                    bArr = fffwVar2.a;
                                    if (fffwVar2 == fffwVar) {
                                        fffwVar2 = null;
                                    }
                                } else {
                                    bArr = bArr3;
                                    i2 = i7;
                                    i3 = i13;
                                }
                                if (i >= 0) {
                                    return i;
                                }
                                byte[] bArr4 = bArr;
                                i9 = -i;
                                i6 = i3;
                                i7 = i2;
                                bArr3 = bArr4;
                            } else {
                                i12++;
                            }
                        }
                        break loop0;
                    }
                    int i16 = i12 + (-i10);
                    while (true) {
                        int i17 = i6 + 1;
                        int i18 = i12 + 1;
                        if ((bArr3[i6] & 255) != iArr[i12]) {
                            break loop0;
                        }
                        boolean z2 = true;
                        boolean z3 = i18 == i16;
                        if (i17 == i7) {
                            fffwVar2.getClass();
                            fffw fffwVar3 = fffwVar2.f;
                            fffwVar3.getClass();
                            i4 = fffwVar3.b;
                            int i19 = fffwVar3.c;
                            bArr2 = fffwVar3.a;
                            if (fffwVar3 != fffwVar) {
                                fffwVar2 = fffwVar3;
                                i7 = i19;
                            } else {
                                if (!z3) {
                                    break loop0;
                                }
                                i7 = i19;
                                fffwVar2 = null;
                                if (!z2) {
                                    i = iArr[i18];
                                    int i20 = i4;
                                    i2 = i7;
                                    i3 = i20;
                                    bArr = bArr2;
                                    break;
                                }
                                i6 = i4;
                                bArr3 = bArr2;
                                i12 = i18;
                            }
                        } else {
                            bArr2 = bArr3;
                            i4 = i17;
                        }
                        z2 = z3;
                        if (!z2) {
                        }
                    }
                } else {
                    break;
                }
            }
        }
        if (z) {
            return -2;
        }
        return i5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String b(ffez ffezVar, long j) throws EOFException {
        if (j > 0) {
            long j2 = (-1) + j;
            if (ffezVar.c(j2) == 13) {
                String strO = ffezVar.o(j2);
                ffezVar.D(2L);
                return strO;
            }
        }
        String strO2 = ffezVar.o(j);
        ffezVar.D(1L);
        return strO2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean c(fffw fffwVar, int i, byte[] bArr, int i2) {
        fffwVar.getClass();
        bArr.getClass();
        byte[] bArr2 = fffwVar.a;
        int i3 = fffwVar.c;
        for (int i4 = 1; i4 < i2; i4++) {
            if (i == i3) {
                fffwVar = fffwVar.f;
                fffwVar.getClass();
                byte[] bArr3 = fffwVar.a;
                int i5 = fffwVar.b;
                i3 = fffwVar.c;
                bArr2 = bArr3;
                i = i5;
            }
            if (bArr2[i] != bArr[i4]) {
                return false;
            }
            i++;
        }
        return true;
    }
}
