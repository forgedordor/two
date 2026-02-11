package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mv {
    private static final Comparator a = new mn();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mq a(mo moVar) {
        int i;
        int i2;
        mu muVar;
        int i3;
        int i4;
        mu muVar2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iB = moVar.b();
        int iA = moVar.a();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new mt(iB, iA));
        int i20 = iB + iA;
        int i21 = 1;
        int i22 = (i20 + 1) / 2;
        int i23 = i22 + i22 + 1;
        int[] iArr = new int[i23];
        int[] iArr2 = new int[i23];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            mt mtVar = (mt) arrayList2.remove(arrayList2.size() - 1);
            if (mtVar.b() <= 0 || mtVar.a() <= 0) {
                i = i23;
                i2 = i21;
                muVar = null;
            } else {
                int i24 = i23 >> 1;
                int iB2 = ((mtVar.b() + mtVar.a()) + i21) / 2;
                int i25 = i24 + 1;
                iArr[i25] = mtVar.a;
                iArr2[i25] = mtVar.b;
                int i26 = 0;
                while (i26 < iB2) {
                    int i27 = -i26;
                    int iAbs = Math.abs(mtVar.b() - mtVar.a()) % 2;
                    int iB3 = mtVar.b() - mtVar.a();
                    int i28 = i27;
                    while (true) {
                        if (i28 > i26) {
                            i = i23;
                            i3 = i24;
                            i4 = iB2;
                            muVar = null;
                            break;
                        }
                        if (i28 != i27) {
                            int i29 = (i28 - 1) + i24;
                            if (i28 == i26 || iArr[i28 + 1 + i24] <= iArr[i29]) {
                                i13 = iArr[i29];
                                i14 = i13 + 1;
                            } else {
                                i13 = iArr[i28 + 1 + i24];
                                i14 = i13;
                            }
                            i = i23;
                            int i30 = (mtVar.c + (i14 - mtVar.a)) - i28;
                            if (i26 == 0) {
                                i3 = i24;
                                i15 = i28;
                                i4 = iB2;
                                i16 = i14;
                                i17 = 0;
                            } else if (i14 != i13) {
                                i3 = i24;
                                i15 = i28;
                                i4 = iB2;
                                i16 = i14;
                                i17 = i26;
                            } else {
                                i3 = i24;
                                i16 = i14;
                                i18 = i30 - 1;
                                i15 = i28;
                                i4 = iB2;
                                i17 = i26;
                                while (i16 < mtVar.b && i30 < mtVar.d && moVar.e(i16, i30)) {
                                    i16++;
                                    i30++;
                                }
                                iArr[i15 + i3] = i16;
                                if (iAbs != 1) {
                                    int i31 = iB3 - i15;
                                    i19 = iAbs;
                                    if (i31 >= (-i17) + 1 && i31 <= i17 - 1 && iArr2[i31 + i3] <= i16) {
                                        muVar = new mu();
                                        muVar.a = i13;
                                        muVar.b = i18;
                                        muVar.c = i16;
                                        muVar.d = i30;
                                        muVar.e = false;
                                        break;
                                    }
                                } else {
                                    i19 = iAbs;
                                }
                                i28 = i15 + 2;
                                i23 = i;
                                i24 = i3;
                                iB2 = i4;
                                iAbs = i19;
                            }
                            i18 = i30;
                            while (i16 < mtVar.b) {
                                i16++;
                                i30++;
                            }
                            iArr[i15 + i3] = i16;
                            if (iAbs != 1) {
                            }
                            i28 = i15 + 2;
                            i23 = i;
                            i24 = i3;
                            iB2 = i4;
                            iAbs = i19;
                        }
                    }
                    if (muVar != null) {
                        i2 = 1;
                        break;
                    }
                    int iB4 = mtVar.b() - mtVar.a();
                    int iB5 = mtVar.b() - mtVar.a();
                    int i32 = i27;
                    while (true) {
                        if (i32 > i26) {
                            i2 = 1;
                            muVar2 = null;
                            break;
                        }
                        if (i32 != i27) {
                            int i33 = (i32 - 1) + i3;
                            if (i32 == i26 || iArr2[i32 + 1 + i3] >= iArr2[i33]) {
                                i5 = iArr2[i33];
                                i6 = i5 - 1;
                            } else {
                                i5 = iArr2[i32 + 1 + i3];
                                i6 = i5;
                            }
                            int i34 = mtVar.d - ((mtVar.b - i6) - i32);
                            if (i26 == 0) {
                                i7 = iB4;
                                i8 = iB5;
                                i9 = i34;
                                i10 = 0;
                            } else if (i6 != i5) {
                                i7 = iB4;
                                i8 = iB5;
                                i10 = i26;
                                i9 = i34;
                            } else {
                                i9 = i34 + 1;
                                i7 = iB4;
                                i8 = iB5;
                                i10 = i26;
                            }
                            while (i6 > mtVar.a && i34 > mtVar.c) {
                                int i35 = i6 - 1;
                                i11 = i32;
                                int i36 = i34 - 1;
                                if (!moVar.e(i35, i36)) {
                                    break;
                                }
                                i6 = i35;
                                i34 = i36;
                                i32 = i11;
                            }
                            i11 = i32;
                            int i37 = i7 % 2;
                            iArr2[i11 + i3] = i6;
                            if (i37 == 0 && (i12 = i8 - i11) >= (-i10) && i12 <= i10 && iArr[i12 + i3] >= i6) {
                                muVar2 = new mu();
                                muVar2.a = i6;
                                muVar2.b = i34;
                                muVar2.c = i5;
                                muVar2.d = i9;
                                i2 = 1;
                                muVar2.e = true;
                                break;
                            }
                            i32 = i11 + 2;
                            iB4 = i7;
                            iB5 = i8;
                        }
                    }
                    if (muVar2 != null) {
                        muVar = muVar2;
                        break;
                    }
                    i26++;
                    i21 = i2;
                    i23 = i;
                    i24 = i3;
                    iB2 = i4;
                }
                i = i23;
                i2 = i21;
                muVar = null;
            }
            if (muVar != null) {
                if (muVar.a() > 0) {
                    int i38 = muVar.d;
                    int i39 = muVar.b;
                    int i40 = i38 - i39;
                    int i41 = muVar.c;
                    int i42 = muVar.a;
                    int i43 = i41 - i42;
                    arrayList.add(i40 != i43 ? muVar.e ? new mp(i42, i39, muVar.a()) : i40 > i43 ? new mp(i42, i39 + 1, muVar.a()) : new mp(i42 + 1, i39, muVar.a()) : new mp(i42, i39, i43));
                }
                mt mtVar2 = arrayList3.isEmpty() ? new mt() : (mt) arrayList3.remove(arrayList3.size() - 1);
                mtVar2.a = mtVar.a;
                mtVar2.c = mtVar.c;
                mtVar2.b = muVar.a;
                mtVar2.d = muVar.b;
                arrayList2.add(mtVar2);
                int i44 = mtVar.b;
                int i45 = mtVar.d;
                mtVar.a = muVar.c;
                mtVar.c = muVar.d;
                arrayList2.add(mtVar);
            } else {
                arrayList3.add(mtVar);
            }
            i21 = i2;
            i23 = i;
        }
        Collections.sort(arrayList, a);
        return new mq(moVar, arrayList, iArr, iArr2);
    }
}
