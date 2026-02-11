package defpackage;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class krw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x072e  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0738 A[PHI: r9
      0x0738: PHI (r9v22 kqj) = (r9v21 kqj), (r9v27 kqj) binds: [B:415:0x072c, B:418:0x0736] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(ksa ksaVar, kqe kqeVar, ArrayList arrayList, int i) {
        int i2;
        krx[] krxVarArr;
        int i3;
        float f;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        float f2;
        krz krzVar;
        int i5;
        krx[] krxVarArr2;
        krz krzVar2;
        krz krzVar3;
        krz krzVar4;
        kqe kqeVar2;
        krz krzVar5;
        krz krzVar6;
        int i6;
        int i7;
        boolean z4;
        krz krzVar7;
        krz krzVar8;
        kqj kqjVar;
        kqj kqjVar2;
        kry kryVar;
        kqj kqjVar3;
        krz krzVar9;
        kqj kqjVar4;
        int i8;
        krz krzVar10;
        int i9;
        krz krzVar11;
        kry kryVar2;
        kqj kqjVar5;
        krz krzVar12;
        boolean z5;
        int i10;
        kqj kqjVar6;
        int i11;
        int i12;
        int size;
        float f3;
        ArrayList arrayList2;
        int i13;
        float f4;
        float f5;
        krz krzVar13;
        int i14;
        float f6;
        boolean z6;
        int i15;
        int i16;
        krx[] krxVarArr3;
        krz krzVar14;
        int i17;
        int i18;
        krz krzVar15;
        float f7;
        krz krzVar16;
        int iH;
        ksa ksaVar2 = ksaVar;
        kqe kqeVar3 = kqeVar;
        ArrayList arrayList3 = arrayList;
        int i19 = 2;
        if (i == 0) {
            i2 = ksaVar2.i;
            krxVarArr = ksaVar2.aB;
            i3 = 0;
        } else {
            i2 = ksaVar2.j;
            krxVarArr = ksaVar2.k;
            i3 = 2;
        }
        int i20 = i2;
        krx[] krxVarArr4 = krxVarArr;
        int i21 = 0;
        while (i21 < i20) {
            krx krxVar = krxVarArr4[i21];
            int i22 = 3;
            int i23 = 8;
            kqj kqjVar7 = null;
            if (krxVar.t) {
                f = 0.0f;
            } else {
                int i24 = krxVar.o;
                int i25 = i24 + i24;
                f = 0.0f;
                krz krzVar17 = krxVar.a;
                krz krzVar18 = krzVar17;
                krz krzVar19 = krzVar18;
                boolean z7 = false;
                while (!z7) {
                    int i26 = i25 + 1;
                    krxVar.i++;
                    krzVar18.ax[i24] = null;
                    krzVar18.aw[i24] = null;
                    if (krzVar18.ar != i23) {
                        krxVar.l++;
                        if (krzVar18.W(i24) != i22) {
                            int i27 = krxVar.m;
                            if (i24 == 0) {
                                iH = krzVar18.j();
                                i18 = 0;
                            } else {
                                iH = krzVar18.h();
                                i18 = 1;
                            }
                            krxVar.m = i27 + iH;
                        } else {
                            i18 = i24;
                        }
                        int i28 = krxVar.m;
                        kry[] kryVarArr = krzVar18.ab;
                        int iB = i28 + kryVarArr[i25].b();
                        krxVar.m = iB;
                        krxVar.m = iB + kryVarArr[i26].b();
                        int iB2 = krxVar.n + kryVarArr[i25].b();
                        krxVar.n = iB2;
                        krxVar.n = iB2 + kryVarArr[i26].b();
                        if (krxVar.b == null) {
                            krxVar.b = krzVar18;
                        }
                        krxVar.d = krzVar18;
                        if (krzVar18.aA[i18] == i22) {
                            int i29 = krzVar18.E[i18];
                            if (i29 == 0 || i29 == i22) {
                                krxVar.j++;
                                f7 = krzVar18.av[i18];
                                if (f7 > 0.0f) {
                                    krxVar.k += f7;
                                }
                                if (krzVar18.ar != 8 && (i29 == 0 || i29 == 3)) {
                                    if (f7 >= 0.0f) {
                                        krxVar.q = true;
                                    } else {
                                        krxVar.r = true;
                                    }
                                    if (krxVar.h == null) {
                                        krxVar.h = new ArrayList();
                                    }
                                    krxVar.h.add(krzVar18);
                                }
                                if (krxVar.f == null) {
                                    krxVar.f = krzVar18;
                                }
                                krzVar16 = krxVar.g;
                                if (krzVar16 != null) {
                                    krzVar16.aw[i18] = krzVar18;
                                }
                                krxVar.g = krzVar18;
                            } else if (i29 == i19) {
                                i29 = i19;
                                krxVar.j++;
                                f7 = krzVar18.av[i18];
                                if (f7 > 0.0f) {
                                }
                                if (krzVar18.ar != 8) {
                                    if (f7 >= 0.0f) {
                                    }
                                    if (krxVar.h == null) {
                                    }
                                    krxVar.h.add(krzVar18);
                                }
                                if (krxVar.f == null) {
                                }
                                krzVar16 = krxVar.g;
                                if (krzVar16 != null) {
                                }
                                krxVar.g = krzVar18;
                            }
                        }
                    } else {
                        i18 = i24;
                    }
                    krz krzVar20 = krzVar19;
                    if (krzVar20 != krzVar18) {
                        krzVar20.ax[i18] = krzVar18;
                    }
                    kry kryVar3 = krzVar18.ab[i26].e;
                    if (kryVar3 != null) {
                        krzVar15 = kryVar3.d;
                        kry kryVar4 = krzVar15.ab[i25].e;
                        if (kryVar4 == null || kryVar4.d != krzVar18) {
                            krzVar15 = null;
                        }
                    }
                    z7 = krzVar15 == null;
                    if (krzVar15 == null) {
                        krzVar15 = krzVar18;
                    }
                    krzVar19 = krzVar18;
                    i23 = 8;
                    i19 = 2;
                    krzVar18 = krzVar15;
                    i22 = 3;
                }
                krz krzVar21 = krxVar.b;
                if (krzVar21 != null) {
                    krxVar.m -= krzVar21.ab[i25].b();
                }
                krz krzVar22 = krxVar.d;
                if (krzVar22 != null) {
                    krxVar.m -= krzVar22.ab[i25 + 1].b();
                }
                krxVar.c = krzVar18;
                if (i24 == 0 && krxVar.p) {
                    krxVar.e = krxVar.c;
                } else {
                    krxVar.e = krzVar17;
                }
                krxVar.s = krxVar.r && krxVar.q;
            }
            krxVar.t = true;
            if (arrayList3 == null || arrayList3.contains(krxVar.a)) {
                krz krzVar23 = krxVar.a;
                krz krzVar24 = krxVar.c;
                krz krzVar25 = krxVar.b;
                krz krzVar26 = krxVar.d;
                krz krzVar27 = krxVar.e;
                float f8 = krxVar.k;
                krz krzVar28 = krxVar.f;
                krz krzVar29 = krxVar.g;
                int i30 = ksaVar2.aA[i];
                if (i == 0) {
                    int i31 = krzVar27.at;
                    boolean z8 = i31 == 0;
                    i4 = i21;
                    z2 = i31 == 1;
                    z3 = i31 == 2;
                    f2 = f8;
                    krzVar = krzVar23;
                    z = z8;
                } else {
                    i4 = i21;
                    int i32 = krzVar27.au;
                    z = i32 == 0;
                    z2 = i32 == 1;
                    z3 = i32 == 2;
                    f2 = f8;
                    krzVar = krzVar23;
                }
                boolean z9 = false;
                while (!z9) {
                    int i33 = i3 + 1;
                    kry[] kryVarArr2 = krzVar.ab;
                    kry kryVar5 = kryVarArr2[i3];
                    int i34 = true != z3 ? 4 : 1;
                    int iB3 = kryVar5.b();
                    boolean z10 = z3;
                    int[] iArr = krzVar.aA;
                    int iB4 = iB3;
                    boolean z11 = iArr[i] == 3 && krzVar.E[i] == 0;
                    kry kryVar6 = kryVar5.e;
                    if (kryVar6 != null && krzVar != krzVar23) {
                        iB4 += kryVar6.b();
                    }
                    boolean z12 = z11;
                    int i35 = iB4;
                    if (z10 && krzVar != krzVar23 && krzVar != krzVar25) {
                        i34 = 8;
                    }
                    if (kryVar6 != null) {
                        if (krzVar == krzVar25) {
                            i16 = i20;
                            krxVarArr3 = krxVarArr4;
                            kqeVar3.g(kryVar5.h, kryVar6.h, i35, 6);
                        } else {
                            i16 = i20;
                            krxVarArr3 = krxVarArr4;
                            kqeVar3.g(kryVar5.h, kryVar6.h, i35, 8);
                        }
                        if (z12 && !z10) {
                            i34 = 5;
                        }
                        kqeVar3.m(kryVar5.h, kryVar5.e.h, i35, (krzVar == krzVar25 && z10 && krzVar.ad[i]) ? 5 : i34);
                    } else {
                        i16 = i20;
                        krxVarArr3 = krxVarArr4;
                    }
                    if (i30 == 2) {
                        if (krzVar.ar == 8 || iArr[i] != 3) {
                            i17 = 0;
                        } else {
                            i17 = 0;
                            kqeVar3.g(kryVarArr2[i33].h, kryVarArr2[i3].h, 0, 5);
                        }
                        kqeVar3.g(kryVarArr2[i3].h, ksaVar2.ab[i3].h, i17, 8);
                    }
                    kry kryVar7 = kryVarArr2[i33].e;
                    if (kryVar7 != null) {
                        krzVar14 = kryVar7.d;
                        kry kryVar8 = krzVar14.ab[i3].e;
                        if (kryVar8 == null || kryVar8.d != krzVar) {
                            krzVar14 = null;
                        }
                    }
                    z9 = krzVar14 == null;
                    if (krzVar14 != null) {
                        krzVar = krzVar14;
                    }
                    z3 = z10;
                    i20 = i16;
                    krxVarArr4 = krxVarArr3;
                }
                boolean z13 = z3;
                i5 = i20;
                krxVarArr2 = krxVarArr4;
                if (krzVar26 != null) {
                    int i36 = i3 + 1;
                    kry[] kryVarArr3 = krzVar24.ab;
                    if (kryVarArr3[i36].e != null) {
                        kry kryVar9 = krzVar26.ab[i36];
                        if (krzVar26.aA[i] == 3 && krzVar26.E[i] == 0 && !z13) {
                            kry kryVar10 = kryVar9.e;
                            if (kryVar10.d == ksaVar2) {
                                i15 = i36;
                                kqeVar3.m(kryVar9.h, kryVar10.h, -kryVar9.b(), 5);
                            }
                            kqeVar3.h(kryVar9.h, kryVarArr3[i15].e.h, -kryVar9.b(), 6);
                        } else {
                            i15 = i36;
                            if (z13) {
                                kry kryVar11 = kryVar9.e;
                                if (kryVar11.d == ksaVar2) {
                                    kqeVar3.m(kryVar9.h, kryVar11.h, -kryVar9.b(), 4);
                                }
                            }
                            kqeVar3.h(kryVar9.h, kryVarArr3[i15].e.h, -kryVar9.b(), 6);
                        }
                    }
                }
                if (i30 == 2) {
                    int i37 = i3 + 1;
                    kqj kqjVar8 = ksaVar2.ab[i37].h;
                    kry kryVar12 = krzVar24.ab[i37];
                    kqeVar3.g(kqjVar8, kryVar12.h, kryVar12.b(), 8);
                }
                ArrayList arrayList4 = krxVar.h;
                if (arrayList4 != null && (size = arrayList4.size()) > 1) {
                    float f9 = (!krxVar.q || krxVar.s) ? f2 : krxVar.j;
                    krz krzVar30 = null;
                    float f10 = f;
                    int i38 = 0;
                    while (i38 < size) {
                        krz krzVar31 = (krz) arrayList4.get(i38);
                        float f11 = krzVar31.av[i];
                        if (f11 >= f) {
                            f3 = f11;
                        } else if (krxVar.s) {
                            kry[] kryVarArr4 = krzVar31.ab;
                            arrayList2 = arrayList4;
                            i13 = size;
                            kqeVar3.m(kryVarArr4[i3 + 1].h, kryVarArr4[i3].h, 0, 4);
                            z6 = false;
                            f5 = f9;
                            i14 = i38;
                            f6 = f;
                            i38 = i14 + 1;
                            arrayList4 = arrayList2;
                            size = i13;
                            f9 = f5;
                            f = f6;
                        } else {
                            f3 = 1.0f;
                        }
                        arrayList2 = arrayList4;
                        i13 = size;
                        if (f3 == f) {
                            kry[] kryVarArr5 = krzVar31.ab;
                            z6 = false;
                            kqeVar3.m(kryVarArr5[i3 + 1].h, kryVarArr5[i3].h, 0, 8);
                            f5 = f9;
                            i14 = i38;
                            f6 = f;
                            i38 = i14 + 1;
                            arrayList4 = arrayList2;
                            size = i13;
                            f9 = f5;
                            f = f6;
                        } else {
                            if (krzVar30 != null) {
                                int i39 = i3 + 1;
                                kry[] kryVarArr6 = krzVar30.ab;
                                f4 = f3;
                                kqj kqjVar9 = kryVarArr6[i3].h;
                                kqj kqjVar10 = kryVarArr6[i39].h;
                                kry[] kryVarArr7 = krzVar31.ab;
                                kqj kqjVar11 = kryVarArr7[i3].h;
                                kqj kqjVar12 = kryVarArr7[i39].h;
                                f5 = f9;
                                kqc kqcVarA = kqeVar3.a();
                                krzVar13 = krzVar31;
                                float f12 = f;
                                kqcVarA.b = f12;
                                f6 = f12;
                                if (f5 == f12 || f10 == f4) {
                                    i14 = i38;
                                    kqcVarA.e.g(kqjVar9, 1.0f);
                                    kqcVarA.e.g(kqjVar10, -1.0f);
                                    kqcVarA.e.g(kqjVar12, 1.0f);
                                    kqcVarA.e.g(kqjVar11, -1.0f);
                                } else {
                                    if (f10 == f6) {
                                        kqcVarA.e.g(kqjVar9, 1.0f);
                                        kqcVarA.e.g(kqjVar10, -1.0f);
                                    } else if (f3 == f) {
                                        kqcVarA.e.g(kqjVar11, 1.0f);
                                        kqcVarA.e.g(kqjVar12, -1.0f);
                                    } else {
                                        i14 = i38;
                                        kqcVarA.e.g(kqjVar9, 1.0f);
                                        kqcVarA.e.g(kqjVar10, -1.0f);
                                        float f13 = (f10 / f5) / (f4 / f5);
                                        kqcVarA.e.g(kqjVar12, f13);
                                        kqcVarA.e.g(kqjVar11, -f13);
                                    }
                                    i14 = i38;
                                }
                                kqeVar3.e(kqcVarA);
                            } else {
                                f4 = f3;
                                f5 = f9;
                                krzVar13 = krzVar31;
                                i14 = i38;
                                f6 = f;
                            }
                            f10 = f4;
                            krzVar30 = krzVar13;
                            i38 = i14 + 1;
                            arrayList4 = arrayList2;
                            size = i13;
                            f9 = f5;
                            f = f6;
                        }
                    }
                }
                if (krzVar25 == null || !(krzVar25 == krzVar26 || z13)) {
                    krzVar2 = krzVar25;
                    krzVar3 = krzVar26;
                    if (!z) {
                        krzVar4 = krzVar2;
                    } else if (krzVar2 != null) {
                        int i40 = krxVar.j;
                        boolean z14 = i40 > 0 && krxVar.i == i40;
                        krz krzVar32 = krzVar2;
                        krz krzVar33 = krzVar32;
                        while (krzVar33 != null) {
                            krz krzVar34 = krzVar33.ax[i];
                            while (true) {
                                if (krzVar34 == null) {
                                    i9 = 8;
                                    break;
                                }
                                i9 = 8;
                                if (krzVar34.ar != 8) {
                                    break;
                                } else {
                                    krzVar34 = krzVar34.ax[i];
                                }
                            }
                            if (krzVar34 != null || krzVar33 == krzVar3) {
                                int i41 = i3 + 1;
                                kry[] kryVarArr8 = krzVar33.ab;
                                kry kryVar13 = kryVarArr8[i3];
                                kqj kqjVar13 = kryVar13.h;
                                kry kryVar14 = kryVar13.e;
                                kqj kqjVar14 = kryVar14 != null ? kryVar14.h : null;
                                if (krzVar32 != krzVar33) {
                                    kqjVar14 = krzVar32.ab[i41].h;
                                } else if (krzVar33 == krzVar2) {
                                    kry kryVar15 = krzVar23.ab[i3].e;
                                    kqjVar14 = kryVar15 != null ? kryVar15.h : null;
                                }
                                int iB5 = kryVar13.b();
                                int iB6 = kryVarArr8[i41].b();
                                if (krzVar34 != null) {
                                    kryVar2 = krzVar34.ab[i3];
                                    krzVar11 = krzVar34;
                                    kqjVar5 = kryVar2.h;
                                } else {
                                    krzVar11 = krzVar34;
                                    kryVar2 = krzVar24.ab[i41].e;
                                    kqjVar5 = kryVar2 != null ? kryVar2.h : null;
                                }
                                kqj kqjVar15 = kryVarArr8[i41].h;
                                if (kryVar2 != null) {
                                    iB6 += kryVar2.b();
                                }
                                int iB7 = iB5 + krzVar32.ab[i41].b();
                                if (kqjVar13 == null || kqjVar14 == null || kqjVar5 == null || kqjVar15 == null) {
                                    krzVar12 = krzVar32;
                                    z5 = z14;
                                    i10 = 8;
                                } else {
                                    if (krzVar33 == krzVar2) {
                                        iB7 = krzVar2.ab[i3].b();
                                    }
                                    if (krzVar33 == krzVar3) {
                                        iB6 = krzVar3.ab[i41].b();
                                    }
                                    if (true != z14) {
                                        kqjVar6 = kqjVar14;
                                        i11 = iB6;
                                        i12 = 5;
                                    } else {
                                        kqjVar6 = kqjVar14;
                                        i11 = iB6;
                                        i12 = 8;
                                    }
                                    krzVar12 = krzVar32;
                                    z5 = z14;
                                    i10 = 8;
                                    kqeVar.d(kqjVar13, kqjVar6, iB7, 0.5f, kqjVar5, kqjVar15, i11, i12);
                                }
                            } else {
                                krzVar12 = krzVar32;
                                krzVar11 = krzVar34;
                                z5 = z14;
                                i10 = i9;
                            }
                            krzVar32 = krzVar33.ar != i10 ? krzVar33 : krzVar12;
                            krzVar33 = krzVar11;
                            z14 = z5;
                        }
                    } else {
                        krzVar4 = null;
                    }
                    int i42 = 8;
                    if (!z2 || krzVar2 == null) {
                        kqeVar2 = kqeVar;
                        krzVar5 = krzVar4;
                    } else {
                        int i43 = i3 + 1;
                        int i44 = krxVar.j;
                        boolean z15 = i44 > 0 && krxVar.i == i44;
                        krz krzVar35 = krzVar2;
                        krz krzVar36 = krzVar35;
                        while (krzVar35 != null) {
                            krz krzVar37 = krzVar35.ax[i];
                            while (krzVar37 != null && krzVar37.ar == i42) {
                                krzVar37 = krzVar37.ax[i];
                            }
                            if (krzVar35 == krzVar2 || krzVar35 == krzVar3 || krzVar37 == null) {
                                z4 = z15;
                                krzVar7 = krzVar35;
                                krzVar8 = krzVar36;
                                krzVar35 = krzVar37;
                            } else {
                                if (krzVar37 == krzVar3) {
                                    krzVar37 = null;
                                }
                                kry[] kryVarArr9 = krzVar35.ab;
                                kry kryVar16 = kryVarArr9[i3];
                                krz krzVar38 = krzVar35;
                                kqj kqjVar16 = kryVar16.h;
                                kry kryVar17 = kryVar16.e;
                                kry[] kryVarArr10 = krzVar36.ab;
                                kqj kqjVar17 = kryVarArr10[i43].h;
                                int iB8 = kryVar16.b();
                                int iB9 = kryVarArr9[i43].b();
                                if (krzVar37 != null) {
                                    kryVar = krzVar37.ab[i3];
                                    kqjVar2 = kryVar.h;
                                    kqjVar = kqjVar16;
                                    kry kryVar18 = kryVar.e;
                                    kqjVar3 = kryVar18 != null ? kryVar18.h : null;
                                } else {
                                    kqjVar = kqjVar16;
                                    kry kryVar19 = krzVar3.ab[i3];
                                    kqjVar2 = kryVar19 != null ? kryVar19.h : null;
                                    kqj kqjVar18 = kryVarArr9[i43].h;
                                    kryVar = kryVar19;
                                    kqjVar3 = kqjVar18;
                                }
                                if (kryVar != null) {
                                    iB9 += kryVar.b();
                                }
                                int iB10 = iB8 + kryVarArr10[i43].b();
                                if (true != z15) {
                                    krzVar9 = krzVar36;
                                    kqjVar4 = kqjVar17;
                                    i8 = 4;
                                } else {
                                    krzVar9 = krzVar36;
                                    kqjVar4 = kqjVar17;
                                    i8 = 8;
                                }
                                if (kqjVar == null || kqjVar4 == null || kqjVar2 == null || kqjVar3 == null) {
                                    z4 = z15;
                                    krzVar10 = krzVar37;
                                    krzVar7 = krzVar38;
                                    krzVar8 = krzVar9;
                                } else {
                                    kqj kqjVar19 = kqjVar3;
                                    kqj kqjVar20 = kqjVar;
                                    krzVar8 = krzVar9;
                                    int i45 = iB9;
                                    krzVar10 = krzVar37;
                                    kqj kqjVar21 = kqjVar2;
                                    krzVar7 = krzVar38;
                                    z4 = z15;
                                    kqeVar.d(kqjVar20, kqjVar4, iB10, 0.5f, kqjVar21, kqjVar19, i45, i8);
                                }
                                krzVar35 = krzVar10;
                            }
                            krzVar36 = krzVar7.ar != 8 ? krzVar7 : krzVar8;
                            i42 = 8;
                            z15 = z4;
                        }
                        kqeVar2 = kqeVar;
                        kry kryVar20 = krzVar2.ab[i3];
                        kry kryVar21 = krzVar23.ab[i3].e;
                        kry kryVar22 = krzVar3.ab[i43];
                        kry kryVar23 = krzVar24.ab[i43].e;
                        if (kryVar21 != null) {
                            if (krzVar2 != krzVar3) {
                                i7 = 5;
                                kqeVar2.m(kryVar20.h, kryVar21.h, kryVar20.b(), 5);
                            } else {
                                i7 = 5;
                                if (kryVar23 != null) {
                                    krzVar5 = krzVar4;
                                    i6 = 5;
                                    kqeVar2.d(kryVar20.h, kryVar21.h, kryVar20.b(), 0.5f, kryVar22.h, kryVar23.h, kryVar22.b(), 5);
                                }
                            }
                            krzVar5 = krzVar4;
                            i6 = i7;
                        } else {
                            krzVar5 = krzVar4;
                            i6 = 5;
                        }
                        if (kryVar23 != null && krzVar2 != krzVar3) {
                            kqeVar2.m(kryVar22.h, kryVar23.h, -kryVar22.b(), i6);
                        }
                    }
                    krzVar6 = krzVar5;
                    if ((z || z2) && krzVar6 != null && krzVar6 != krzVar3) {
                        int i46 = i3 + 1;
                        kry[] kryVarArr11 = krzVar6.ab;
                        kry kryVar24 = kryVarArr11[i3];
                        if (krzVar3 == null) {
                            krzVar3 = krzVar6;
                        }
                        kry[] kryVarArr12 = krzVar3.ab;
                        kry kryVar25 = kryVarArr12[i46];
                        kry kryVar26 = kryVar24.e;
                        kqj kqjVar22 = kryVar26 != null ? kryVar26.h : null;
                        kry kryVar27 = kryVar25.e;
                        kqj kqjVar23 = kryVar27 != null ? kryVar27.h : null;
                        if (krzVar24 == krzVar3) {
                            kqjVar7 = kqjVar23;
                            if (krzVar6 == krzVar3) {
                                kryVar25 = kryVarArr11[i46];
                            }
                            if (kqjVar22 == null && kqjVar7 != null) {
                                kqeVar2.d(kryVar24.h, kqjVar22, kryVar24.b(), 0.5f, kqjVar7, kryVar25.h, kryVarArr12[i46].b(), 5);
                            }
                        } else {
                            kry kryVar28 = krzVar24.ab[i46].e;
                            if (kryVar28 != null) {
                                kqjVar23 = kryVar28.h;
                                kqjVar7 = kqjVar23;
                            }
                            if (krzVar6 == krzVar3) {
                            }
                            if (kqjVar22 == null) {
                            }
                        }
                    }
                } else {
                    int i47 = i3 + 1;
                    kry kryVar29 = krzVar23.ab[i3];
                    kry kryVar30 = krzVar24.ab[i47];
                    kry kryVar31 = kryVar29.e;
                    kqj kqjVar24 = kryVar31 != null ? kryVar31.h : null;
                    kry kryVar32 = kryVar30.e;
                    kqj kqjVar25 = kryVar32 != null ? kryVar32.h : null;
                    kry kryVar33 = krzVar25.ab[i3];
                    if (krzVar26 != null) {
                        kryVar30 = krzVar26.ab[i47];
                    }
                    if (kqjVar24 == null || kqjVar25 == null) {
                        krzVar2 = krzVar25;
                        krzVar3 = krzVar26;
                    } else {
                        krzVar2 = krzVar25;
                        float f14 = i == 0 ? krzVar27.ao : krzVar27.ap;
                        krzVar3 = krzVar26;
                        kqeVar3.d(kryVar33.h, kqjVar24, kryVar33.b(), f14, kqjVar25, kryVar30.h, kryVar30.b(), 7);
                    }
                }
                kqeVar2 = kqeVar;
                krzVar6 = krzVar2;
                if (z) {
                    int i462 = i3 + 1;
                    kry[] kryVarArr112 = krzVar6.ab;
                    kry kryVar242 = kryVarArr112[i3];
                    if (krzVar3 == null) {
                    }
                    kry[] kryVarArr122 = krzVar3.ab;
                    kry kryVar252 = kryVarArr122[i462];
                    kry kryVar262 = kryVar242.e;
                    if (kryVar262 != null) {
                    }
                    kry kryVar272 = kryVar252.e;
                    if (kryVar272 != null) {
                    }
                    if (krzVar24 == krzVar3) {
                    }
                } else {
                    int i4622 = i3 + 1;
                    kry[] kryVarArr1122 = krzVar6.ab;
                    kry kryVar2422 = kryVarArr1122[i3];
                    if (krzVar3 == null) {
                    }
                    kry[] kryVarArr1222 = krzVar3.ab;
                    kry kryVar2522 = kryVarArr1222[i4622];
                    kry kryVar2622 = kryVar2422.e;
                    if (kryVar2622 != null) {
                    }
                    kry kryVar2722 = kryVar2522.e;
                    if (kryVar2722 != null) {
                    }
                    if (krzVar24 == krzVar3) {
                    }
                }
            } else {
                i4 = i21;
                i5 = i20;
                krxVarArr2 = krxVarArr4;
            }
            i21 = i4 + 1;
            ksaVar2 = ksaVar;
            kqeVar3 = kqeVar;
            arrayList3 = arrayList;
            i20 = i5;
            krxVarArr4 = krxVarArr2;
            i19 = 2;
        }
    }
}
