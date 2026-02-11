package defpackage;

import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nog {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final float l;
    public final int m;
    public final String n;
    public final mgv o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private nog(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f, int i11, String str, mgv mgvVar) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = i10;
        this.l = f;
        this.m = i11;
        this.n = str;
        this.o = mgvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static nog a(mfr mfrVar) {
        return b(mfrVar, false, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r15v101, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r1v102, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r32v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r3v22, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r3v47, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r3v50, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r44v24, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r44v32, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r44v33, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r44v34, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r45v14, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r45v19, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r45v20, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r45v21, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:335:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0b19  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0b1c  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x06a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f4  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v86 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static nog b(mfr mfrVar, boolean z, mgv mgvVar) throws mby {
        boolean z2;
        ?? r15;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        mgv mgvVar2;
        int i8;
        byte[] bArr;
        mgr mgrVar;
        int i9;
        float f;
        byte[] bArr2;
        int i10;
        int[] iArr;
        mgv mgvVar3;
        int i11;
        int i12;
        int[] iArr2;
        mgu mguVar;
        boolean[][] zArr;
        int iA;
        int iA2;
        int iA3;
        ekgb ekgbVar;
        int i13;
        int i14;
        int i15;
        ekgb ekgbVar2;
        int i16;
        byte[] bArr3;
        int[] iArr3;
        int[] iArr4;
        boolean z3;
        mgv mgvVar4;
        int i17;
        int i18;
        int i19;
        boolean zH;
        int i20;
        int i21;
        int i22;
        int i23;
        int iB;
        int i24;
        int i25;
        mfr mfrVar2 = mfrVar;
        int i26 = 4;
        if (z) {
            try {
                mfrVar2.L(4);
            } catch (ArrayIndexOutOfBoundsException e) {
                e = e;
                z2 = z;
                r15 = 1;
                throw new mby("Error parsing".concat(r15 != z2 ? "HEVC config" : "L-HEVC config"), e, r15, r15);
            }
        } else {
            try {
                mfrVar2.L(21);
            } catch (ArrayIndexOutOfBoundsException e2) {
                e = e2;
                z2 = z;
                r15 = 1;
                throw new mby("Error parsing".concat(r15 != z2 ? "HEVC config" : "L-HEVC config"), e, r15, r15);
            }
        }
        int iJ = mfrVar2.j() & 3;
        int iJ2 = mfrVar2.j();
        int i27 = mfrVar2.b;
        int i28 = 0;
        int i29 = 0;
        for (int i30 = 0; i30 < iJ2; i30++) {
            mfrVar2.L(1);
            int iN = mfrVar2.n();
            for (int i31 = 0; i31 < iN; i31++) {
                int iN2 = mfrVar2.n();
                i29 += iN2 + 4;
                mfrVar2.L(iN2);
            }
        }
        mfrVar2.K(i27);
        byte[] bArr4 = new byte[i29];
        mgv mgvVar5 = mgvVar;
        int i32 = 0;
        float f2 = 1.0f;
        int i33 = -1;
        int i34 = -1;
        int i35 = -1;
        int i36 = -1;
        int i37 = -1;
        int i38 = -1;
        int i39 = -1;
        int i40 = -1;
        int i41 = -1;
        int i42 = -1;
        String strE = null;
        int i43 = 0;
        while (i43 < iJ2) {
            int iJ3 = mfrVar2.j() & 63;
            int iN3 = mfrVar2.n();
            int i44 = i28;
            mgv mgvVar6 = mgvVar5;
            int i45 = -1;
            while (i44 < iN3) {
                int iN4 = mfrVar2.n();
                System.arraycopy(mgy.a, i28, bArr4, i32, i26);
                int i46 = i32 + 4;
                boolean z4 = i28;
                System.arraycopy(mfrVar2.a, mfrVar2.b, bArr4, i46, iN4);
                int i47 = 32;
                if (iJ3 != 32) {
                    i = iJ3;
                    i47 = i;
                } else if (i44 == 0) {
                    mgz mgzVar = new mgz(bArr4, i46, i46 + iN4);
                    mgy.f(mgzVar);
                    mgzVar.f(i26);
                    boolean zH2 = mgzVar.h();
                    boolean zH3 = mgzVar.h();
                    int iA4 = mgzVar.a(6);
                    int i48 = iA4 + 1;
                    i3 = iJ;
                    int iA5 = mgzVar.a(3);
                    mgzVar.f(17);
                    i4 = iJ2;
                    mgn mgnVarG = mgy.g(mgzVar, true, iA5, null);
                    for (int i49 = true != mgzVar.h() ? iA5 : z4 ? 1 : 0; i49 <= iA5; i49++) {
                        mgzVar.b();
                        mgzVar.b();
                        mgzVar.b();
                    }
                    int iA6 = mgzVar.a(6);
                    int iB2 = mgzVar.b() + 1;
                    i5 = i29;
                    i6 = i43;
                    i = iJ3;
                    i7 = iN3;
                    mgo mgoVar = new mgo(ekgb.r(mgnVarG), new int[1]);
                    boolean z5 = (i48 < 2 || iB2 < 2) ? z4 ? 1 : 0 : true;
                    boolean z6 = (zH2 && zH3) ? true : z4 ? 1 : 0;
                    int i50 = iA6 + 1;
                    if (z5 && z6 && i50 >= i48) {
                        int[] iArr5 = new int[2];
                        iArr5[1] = i50;
                        iArr5[z4 ? 1 : 0] = iB2;
                        int[][] iArr6 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr5);
                        int[] iArr7 = new int[iB2];
                        int[] iArr8 = new int[iB2];
                        iArr6[z4 ? 1 : 0][z4 ? 1 : 0] = z4 ? 1 : 0;
                        iArr7[z4 ? 1 : 0] = 1;
                        iArr8[z4 ? 1 : 0] = z4 ? 1 : 0;
                        int i51 = 1;
                        while (i51 < iB2) {
                            int i52 = i51;
                            int i53 = z4 ? 1 : 0;
                            int i54 = i53;
                            while (i53 <= iA6) {
                                if (mgzVar.h()) {
                                    iArr6[i52][i54] = i53;
                                    iArr8[i52] = i53;
                                    i54++;
                                }
                                iArr7[i52] = i54;
                                i53++;
                            }
                            i51 = i52 + 1;
                        }
                        if (mgzVar.h()) {
                            mgzVar.f(64);
                            if (mgzVar.h()) {
                                mgzVar.b();
                            }
                            int iB3 = mgzVar.b();
                            iArr = iArr7;
                            int i55 = z4 ? 1 : 0;
                            while (i55 < iB3) {
                                mgzVar.b();
                                if (i55 == 0 || mgzVar.h()) {
                                    boolean zH4 = mgzVar.h();
                                    boolean zH5 = mgzVar.h();
                                    if (zH4 || zH5) {
                                        zH = mgzVar.h();
                                        if (zH) {
                                            i20 = iB3;
                                            mgzVar.f(19);
                                        } else {
                                            i20 = iB3;
                                        }
                                        mgzVar.f(8);
                                        if (zH) {
                                            mgzVar.f(4);
                                        }
                                        mgzVar.f(15);
                                        i22 = zH4;
                                        i21 = zH5;
                                    } else {
                                        i20 = iB3;
                                        zH = z4 ? 1 : 0;
                                        i22 = zH4;
                                        i21 = zH5;
                                    }
                                } else {
                                    i20 = iB3;
                                    boolean z7 = z4 ? 1 : 0;
                                    boolean z8 = z7 ? 1 : 0;
                                    zH = z8 ? 1 : 0;
                                    i22 = z7;
                                    i21 = z8;
                                }
                                int i56 = z4 ? 1 : 0;
                                while (i56 <= iA5) {
                                    if (mgzVar.h() || mgzVar.h()) {
                                        mgzVar.b();
                                    } else {
                                        if (mgzVar.h()) {
                                            i23 = i56;
                                            iB = z4 ? 1 : 0;
                                        }
                                        int i57 = i55;
                                        i24 = i22 + i21;
                                        i25 = z4 ? 1 : 0;
                                        while (i25 < i24) {
                                            int i58 = i25;
                                            for (int i59 = z4 ? 1 : 0; i59 <= iB; i59++) {
                                                mgzVar.b();
                                                mgzVar.b();
                                                if (zH) {
                                                    mgzVar.b();
                                                    mgzVar.b();
                                                }
                                                mgzVar.e();
                                            }
                                            i25 = i58 + 1;
                                        }
                                        i56 = i23 + 1;
                                        i55 = i57;
                                    }
                                    i23 = i56;
                                    iB = mgzVar.b();
                                    int i572 = i55;
                                    i24 = i22 + i21;
                                    i25 = z4 ? 1 : 0;
                                    while (i25 < i24) {
                                    }
                                    i56 = i23 + 1;
                                    i55 = i572;
                                }
                                i55++;
                                iB3 = i20;
                            }
                        } else {
                            iArr = iArr7;
                        }
                        if (mgzVar.h()) {
                            mgzVar.d();
                            mgn mgnVarG2 = mgy.g(mgzVar, z4, iA5, mgnVarG);
                            boolean zH6 = mgzVar.h();
                            boolean[] zArr2 = new boolean[16];
                            int i60 = 0;
                            int i61 = 0;
                            for (int i62 = 16; i61 < i62; i62 = 16) {
                                boolean zH7 = mgzVar.h();
                                zArr2[i61] = zH7;
                                if (zH7) {
                                    i60++;
                                }
                                i61++;
                            }
                            if (i60 == 0 || !zArr2[1]) {
                                i2 = iN4;
                                bArr2 = bArr4;
                                i10 = i46;
                                mgvVar3 = new mgv(null, mgoVar, null, null);
                            } else {
                                int i63 = i60 + 1;
                                int[] iArr9 = new int[i60];
                                i2 = iN4;
                                for (int i64 = 0; i64 < i60 - (zH6 ? 1 : 0); i64++) {
                                    iArr9[i64] = mgzVar.a(3);
                                }
                                int[] iArr10 = new int[i63];
                                if (zH6) {
                                    for (int i65 = 1; i65 < i60; i65++) {
                                        for (int i66 = 0; i66 < i65; i66++) {
                                            iArr10[i65] = iArr10[i65] + iArr9[i66] + 1;
                                        }
                                    }
                                    iArr10[i60] = 6;
                                }
                                int[][] iArr11 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i48, i60);
                                int[] iArr12 = new int[i48];
                                iArr12[0] = 0;
                                boolean zH8 = mgzVar.h();
                                int i67 = 1;
                                while (i67 < i48) {
                                    if (zH8) {
                                        i19 = i67;
                                        iArr12[i19] = mgzVar.a(6);
                                    } else {
                                        i19 = i67;
                                        iArr12[i19] = i19;
                                    }
                                    if (zH6) {
                                        for (int i68 = 0; i68 < i60; i68++) {
                                            iArr11[i19][i68] = (iArr12[i19] & ((1 << iArr10[r53]) - 1)) >> iArr10[i68];
                                        }
                                    } else {
                                        int i69 = 0;
                                        while (i69 < i60) {
                                            int i70 = i69;
                                            iArr11[i19][i70] = mgzVar.a(iArr9[i69] + 1);
                                            i69 = i70 + 1;
                                        }
                                    }
                                    i67 = i19 + 1;
                                }
                                int[] iArr13 = new int[i50];
                                int i71 = 0;
                                int i72 = 1;
                                while (i71 < i48) {
                                    iArr13[iArr12[i71]] = i45;
                                    int[][] iArr14 = iArr11;
                                    int[] iArr15 = iArr12;
                                    int i73 = 0;
                                    int i74 = 0;
                                    while (i73 < 16) {
                                        if (zArr2[i73]) {
                                            if (i73 == 1) {
                                                iArr13[iArr15[i71]] = iArr14[i71][i74];
                                                i73 = 1;
                                            }
                                            i74++;
                                        }
                                        i73++;
                                    }
                                    if (i71 > 0) {
                                        int i75 = 0;
                                        while (true) {
                                            if (i75 >= i71) {
                                                i18 = i71;
                                                i72++;
                                                break;
                                            }
                                            i18 = i71;
                                            if (iArr13[iArr15[i71]] == iArr13[iArr15[i75]]) {
                                                break;
                                            }
                                            i75++;
                                            i71 = i18;
                                        }
                                    } else {
                                        i18 = i71;
                                    }
                                    i71 = i18 + 1;
                                    iArr11 = iArr14;
                                    iArr12 = iArr15;
                                }
                                int[] iArr16 = iArr12;
                                int iA7 = mgzVar.a(4);
                                if (i72 >= 2 && iA7 != 0) {
                                    int[] iArr17 = new int[i72];
                                    for (int i76 = 0; i76 < i72; i76++) {
                                        iArr17[i76] = mgzVar.a(iA7);
                                    }
                                    int[] iArr18 = new int[i50];
                                    int i77 = 0;
                                    while (i77 < i48) {
                                        iArr18[Math.min(iArr16[i77], iA6)] = i77;
                                        i77++;
                                        iArr17 = iArr17;
                                    }
                                    int[] iArr19 = iArr17;
                                    ekfw ekfwVar = new ekfw();
                                    int i78 = 0;
                                    while (i78 <= iA6) {
                                        int i79 = i72;
                                        int[] iArr20 = iArr18;
                                        int iMin = Math.min(iArr13[i78], i79 - 1);
                                        int i80 = i78;
                                        ekfwVar.h(new mgl(iArr20[i80], iMin >= 0 ? iArr19[iMin] : i45));
                                        i78 = i80 + 1;
                                        i72 = i79;
                                        iArr18 = iArr20;
                                    }
                                    ekgb ekgbVarG = ekfwVar.g();
                                    if (((mgl) ekgbVarG.get(0)).b == i45) {
                                        mgvVar4 = new mgv(null, mgoVar, null, null);
                                    } else {
                                        int i81 = 1;
                                        while (true) {
                                            if (i81 > iA6) {
                                                i11 = -1;
                                                i12 = -1;
                                                break;
                                            }
                                            i12 = -1;
                                            if (((mgl) ekgbVarG.get(i81)).b != -1) {
                                                i11 = i81;
                                                break;
                                            }
                                            i81++;
                                        }
                                        if (i11 == i12) {
                                            mgvVar4 = new mgv(null, mgoVar, null, null);
                                        } else {
                                            boolean[][] zArr3 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, i48, i48);
                                            boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, i48, i48);
                                            int i82 = 1;
                                            while (i82 < i48) {
                                                boolean[][] zArr5 = zArr3;
                                                for (int i83 = 0; i83 < i82; i83++) {
                                                    boolean[] zArr6 = zArr5[i82];
                                                    boolean[] zArr7 = zArr4[i82];
                                                    boolean zH9 = mgzVar.h();
                                                    zArr7[i83] = zH9;
                                                    zArr6[i83] = zH9;
                                                }
                                                i82++;
                                                zArr3 = zArr5;
                                            }
                                            boolean[][] zArr8 = zArr3;
                                            for (int i84 = 1; i84 < i48; i84++) {
                                                int i85 = 0;
                                                while (i85 < iA4) {
                                                    boolean[][] zArr9 = zArr4;
                                                    int i86 = 0;
                                                    while (true) {
                                                        if (i86 < i84) {
                                                            boolean[] zArr10 = zArr9[i84];
                                                            if (zArr10[i86] && zArr9[i86][i85]) {
                                                                zArr10[i85] = true;
                                                                break;
                                                            }
                                                            i86++;
                                                        }
                                                    }
                                                    i85++;
                                                    zArr4 = zArr9;
                                                }
                                            }
                                            boolean[][] zArr11 = zArr4;
                                            int[] iArr21 = new int[i50];
                                            for (int i87 = 0; i87 < i48; i87++) {
                                                int i88 = 0;
                                                for (int i89 = 0; i89 < i87; i89++) {
                                                    i88 += zArr8[i87][i89] ? 1 : 0;
                                                }
                                                iArr21[iArr16[i87]] = i88;
                                            }
                                            int i90 = 0;
                                            for (int i91 = 0; i91 < i48; i91++) {
                                                if (iArr21[iArr16[i91]] == 0) {
                                                    i90++;
                                                }
                                            }
                                            if (i90 > 1) {
                                                mgvVar4 = new mgv(null, mgoVar, null, null);
                                            } else {
                                                int[] iArr22 = new int[i48];
                                                int[] iArr23 = new int[iB2];
                                                if (mgzVar.h()) {
                                                    iArr2 = iArr21;
                                                    int i92 = 0;
                                                    while (i92 < i48) {
                                                        int i93 = i92;
                                                        iArr22[i93] = mgzVar.a(3);
                                                        i92 = i93 + 1;
                                                    }
                                                } else {
                                                    iArr2 = iArr21;
                                                    Arrays.fill(iArr22, 0, i48, iA5);
                                                }
                                                int i94 = 0;
                                                while (i94 < iB2) {
                                                    int i95 = i94;
                                                    int[] iArr24 = iArr22;
                                                    int[] iArr25 = iArr23;
                                                    int iMax = 0;
                                                    for (int i96 = 0; i96 < iArr[i95]; i96++) {
                                                        iMax = Math.max(iMax, iArr24[((mgl) ekgbVarG.get(iArr6[i95][i96])).a]);
                                                    }
                                                    iArr25[i95] = iMax + 1;
                                                    i94 = i95 + 1;
                                                    iArr22 = iArr24;
                                                    iArr23 = iArr25;
                                                }
                                                int[] iArr26 = iArr23;
                                                if (mgzVar.h()) {
                                                    int i97 = 0;
                                                    while (i97 < iA4) {
                                                        int i98 = i97 + 1;
                                                        int i99 = i98;
                                                        while (i99 < i48) {
                                                            if (zArr8[i99][i97]) {
                                                                i17 = i97;
                                                                mgzVar.f(3);
                                                            } else {
                                                                i17 = i97;
                                                            }
                                                            i99++;
                                                            i97 = i17;
                                                        }
                                                        i97 = i98;
                                                    }
                                                }
                                                mgzVar.e();
                                                int iB4 = mgzVar.b() + 1;
                                                ekfw ekfwVar2 = new ekfw();
                                                ekfwVar2.h(mgnVarG);
                                                if (iB4 > 1) {
                                                    ekfwVar2.h(mgnVarG2);
                                                    for (int i100 = 2; i100 < iB4; i100++) {
                                                        mgnVarG2 = mgy.g(mgzVar, mgzVar.h(), iA5, mgnVarG2);
                                                        ekfwVar2.h(mgnVarG2);
                                                    }
                                                }
                                                ekgb ekgbVarG2 = ekfwVar2.g();
                                                int iB5 = mgzVar.b() + iB2;
                                                if (iB5 > iB2) {
                                                    mgvVar4 = new mgv(null, mgoVar, null, null);
                                                } else {
                                                    int iA8 = mgzVar.a(2);
                                                    boolean[][] zArr12 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iB5, i50);
                                                    int[] iArr27 = new int[iB5];
                                                    int[] iArr28 = new int[iB5];
                                                    int i101 = 0;
                                                    while (i101 < iB2) {
                                                        int i102 = i101;
                                                        iArr27[i102] = 0;
                                                        int i103 = iArr8[i102];
                                                        iArr28[i102] = i103;
                                                        if (iA8 == 0) {
                                                            iArr3 = iArr27;
                                                            bArr3 = bArr4;
                                                            iArr4 = iArr28;
                                                            Arrays.fill(zArr12[i102], 0, iArr[i102], true);
                                                            iArr3[i102] = iArr[i102];
                                                        } else {
                                                            bArr3 = bArr4;
                                                            iArr3 = iArr27;
                                                            iArr4 = iArr28;
                                                            if (iA8 == 1) {
                                                                for (int i104 = 0; i104 < iArr[i102]; i104++) {
                                                                    try {
                                                                        zArr12[i102][i104] = iArr6[i102][i104] == i103;
                                                                    } catch (ArrayIndexOutOfBoundsException e3) {
                                                                        e = e3;
                                                                        z3 = true;
                                                                    }
                                                                }
                                                                z3 = true;
                                                                try {
                                                                    iArr3[i102] = 1;
                                                                } catch (ArrayIndexOutOfBoundsException e4) {
                                                                    e = e4;
                                                                    z2 = z;
                                                                    r15 = z3;
                                                                    throw new mby("Error parsing".concat(r15 != z2 ? "HEVC config" : "L-HEVC config"), e, r15, r15);
                                                                }
                                                            } else {
                                                                zArr12[0][0] = true;
                                                                iArr3[0] = 1;
                                                            }
                                                        }
                                                        i101 = i102 + 1;
                                                        iArr27 = iArr3;
                                                        iArr28 = iArr4;
                                                        bArr4 = bArr3;
                                                    }
                                                    bArr2 = bArr4;
                                                    int[] iArr29 = iArr27;
                                                    int[] iArr30 = iArr28;
                                                    int[] iArr31 = new int[i50];
                                                    boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iB5, i50);
                                                    int i105 = 1;
                                                    int i106 = 0;
                                                    while (i105 < iB5) {
                                                        int i107 = iA8;
                                                        if (iA8 == 2) {
                                                            for (int i108 = 0; i108 < iArr[i105]; i108++) {
                                                                zArr12[i105][i108] = mgzVar.h();
                                                                int i109 = iArr29[i105];
                                                                boolean z9 = zArr12[i105][i108];
                                                                iArr29[i105] = i109 + (z9 ? 1 : 0);
                                                                if (z9) {
                                                                    iArr30[i105] = iArr6[i105][i108];
                                                                }
                                                            }
                                                        }
                                                        if (i106 == 0) {
                                                            if (iArr6[i105][0] == 0 && zArr12[i105][0]) {
                                                                i106 = 0;
                                                                for (int i110 = 1; i110 < iArr[i105]; i110++) {
                                                                    if (iArr6[i105][i110] == i11 && zArr12[i105][i11]) {
                                                                        i106 = i105;
                                                                    }
                                                                }
                                                            } else {
                                                                i106 = 0;
                                                            }
                                                        }
                                                        int i111 = 0;
                                                        while (i111 < iArr[i105]) {
                                                            if (iB4 > 1) {
                                                                zArr13[i105][i111] = zArr12[i105][i111];
                                                                ekgbVar2 = ekgbVarG2;
                                                                i16 = i11;
                                                                int iA9 = eolk.a(iB4, RoundingMode.CEILING);
                                                                if (zArr13[i105][i111]) {
                                                                    i15 = iB4;
                                                                    if (zArr13[i105][i111]) {
                                                                    }
                                                                } else {
                                                                    int i112 = ((mgl) ekgbVarG.get(iArr6[i105][i111])).a;
                                                                    int i113 = 0;
                                                                    while (i113 < i111) {
                                                                        i15 = iB4;
                                                                        if (zArr11[i112][((mgl) ekgbVarG.get(iArr6[i105][i113])).a]) {
                                                                            zArr13[i105][i111] = true;
                                                                            break;
                                                                        }
                                                                        i113++;
                                                                        iB4 = i15;
                                                                    }
                                                                    i15 = iB4;
                                                                    if (zArr13[i105][i111]) {
                                                                        if (i106 <= 0 || i105 != i106) {
                                                                            mgzVar.f(iA9);
                                                                        } else {
                                                                            iArr31[i111] = mgzVar.a(iA9);
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                i15 = iB4;
                                                                ekgbVar2 = ekgbVarG2;
                                                                i16 = i11;
                                                            }
                                                            i111++;
                                                            i11 = i16;
                                                            ekgbVarG2 = ekgbVar2;
                                                            iB4 = i15;
                                                        }
                                                        int i114 = iB4;
                                                        ekgb ekgbVar3 = ekgbVarG2;
                                                        int i115 = i11;
                                                        if (iArr29[i105] == 1 && iArr2[iArr30[i105]] > 0) {
                                                            mgzVar.e();
                                                        }
                                                        i105++;
                                                        iA8 = i107;
                                                        i11 = i115;
                                                        ekgbVarG2 = ekgbVar3;
                                                        iB4 = i114;
                                                    }
                                                    ekgb ekgbVar4 = ekgbVarG2;
                                                    if (i106 == 0) {
                                                        mgvVar6 = new mgv(null, mgoVar, null, null);
                                                        i10 = i46;
                                                    } else {
                                                        int iB6 = mgzVar.b();
                                                        int i116 = iB6 + 1;
                                                        ekfw ekfwVarD = ekgb.d(i116);
                                                        int[] iArr32 = new int[i48];
                                                        int i117 = 0;
                                                        while (i117 < i116) {
                                                            int iA10 = mgzVar.a(16);
                                                            int iA11 = mgzVar.a(16);
                                                            if (mgzVar.h()) {
                                                                zArr = zArr13;
                                                                iA = mgzVar.a(2);
                                                                if (iA == 3) {
                                                                    mgzVar.e();
                                                                }
                                                                iA2 = mgzVar.a(4);
                                                                iA3 = mgzVar.a(4);
                                                            } else {
                                                                zArr = zArr13;
                                                                iA = 0;
                                                                iA2 = 0;
                                                                iA3 = 0;
                                                            }
                                                            if (mgzVar.h()) {
                                                                int iB7 = mgzVar.b();
                                                                i13 = i117;
                                                                int iB8 = mgzVar.b();
                                                                i14 = i46;
                                                                int iB9 = mgzVar.b();
                                                                ekgbVar = ekgbVarG;
                                                                int iB10 = mgzVar.b();
                                                                iA10 = mgy.b(iA10, iA, iB7, iB8);
                                                                iA11 = mgy.a(iA11, iA, iB9, iB10);
                                                            } else {
                                                                ekgbVar = ekgbVarG;
                                                                i13 = i117;
                                                                i14 = i46;
                                                            }
                                                            ekfwVarD.h(new mgp(iA, iA2, iA3, iA10, iA11));
                                                            i117 = i13 + 1;
                                                            zArr13 = zArr;
                                                            i46 = i14;
                                                            ekgbVarG = ekgbVar;
                                                        }
                                                        ekgb ekgbVar5 = ekgbVarG;
                                                        boolean[][] zArr14 = zArr13;
                                                        i10 = i46;
                                                        if (i116 <= 1 || !mgzVar.h()) {
                                                            for (int i118 = 1; i118 < i48; i118++) {
                                                                iArr32[i118] = Math.min(i118, iB6);
                                                            }
                                                        } else {
                                                            int iA12 = eolk.a(i116, RoundingMode.CEILING);
                                                            for (int i119 = 1; i119 < i48; i119++) {
                                                                iArr32[i119] = mgzVar.a(iA12);
                                                            }
                                                        }
                                                        mgq mgqVar = new mgq(ekfwVarD.g(), iArr32);
                                                        mgzVar.f(2);
                                                        for (int i120 = 1; i120 < i48; i120++) {
                                                            if (iArr2[iArr16[i120]] == 0) {
                                                                mgzVar.e();
                                                            }
                                                        }
                                                        for (int i121 = 1; i121 < iB5; i121++) {
                                                            boolean zH10 = mgzVar.h();
                                                            int i122 = 0;
                                                            while (i122 < iArr26[i121]) {
                                                                if ((i122 <= 0 || !zH10) ? i122 == 0 : mgzVar.h()) {
                                                                    for (int i123 = 0; i123 < iArr[i121]; i123++) {
                                                                        if (zArr14[i121][i123]) {
                                                                            mgzVar.b();
                                                                        }
                                                                    }
                                                                    mgzVar.b();
                                                                    mgzVar.b();
                                                                }
                                                                i122++;
                                                            }
                                                        }
                                                        int iB11 = mgzVar.b() + 2;
                                                        if (mgzVar.h()) {
                                                            mgzVar.f(iB11);
                                                        } else {
                                                            for (int i124 = 1; i124 < i48; i124++) {
                                                                for (int i125 = 0; i125 < i124; i125++) {
                                                                    if (zArr8[i124][i125]) {
                                                                        mgzVar.f(iB11);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        int iB12 = mgzVar.b();
                                                        for (int i126 = 1; i126 <= iB12; i126++) {
                                                            mgzVar.f(8);
                                                        }
                                                        if (mgzVar.h()) {
                                                            mgzVar.d();
                                                            if (mgzVar.h() || mgzVar.h()) {
                                                                mgzVar.e();
                                                            }
                                                            boolean zH11 = mgzVar.h();
                                                            boolean zH12 = mgzVar.h();
                                                            if (zH11 || zH12) {
                                                                for (int i127 = 0; i127 < iB2; i127++) {
                                                                    for (int i128 = 0; i128 < iArr26[i127]; i128++) {
                                                                        boolean zH13 = zH11 ? mgzVar.h() : false;
                                                                        boolean zH14 = zH12 ? mgzVar.h() : false;
                                                                        if (zH13) {
                                                                            mgzVar.f(32);
                                                                        }
                                                                        if (zH14) {
                                                                            mgzVar.f(18);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            boolean zH15 = mgzVar.h();
                                                            int iA13 = zH15 ? mgzVar.a(4) + 1 : i48;
                                                            ekfw ekfwVarD2 = ekgb.d(iA13);
                                                            int[] iArr33 = new int[i48];
                                                            for (int i129 = 0; i129 < iA13; i129++) {
                                                                mgzVar.f(3);
                                                                int i130 = true != mgzVar.h() ? 2 : 1;
                                                                int iA14 = mag.a(mgzVar.a(8));
                                                                int iB13 = mag.b(mgzVar.a(8));
                                                                mgzVar.f(8);
                                                                ekfwVarD2.h(new mgt(iA14, i130, iB13));
                                                            }
                                                            if (zH15 && iA13 > 1) {
                                                                for (int i131 = 0; i131 < i48; i131++) {
                                                                    iArr33[i131] = mgzVar.a(4);
                                                                }
                                                            }
                                                            mguVar = new mgu(ekfwVarD2.g(), iArr33);
                                                        } else {
                                                            mguVar = null;
                                                        }
                                                        mgvVar6 = new mgv(ekgbVar5, new mgo(ekgbVar4, iArr31), mgqVar, mguVar);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    mgvVar6 = mgvVar4;
                                }
                                bArr2 = bArr4;
                                i10 = i46;
                                mgvVar3 = new mgv(null, mgoVar, null, null);
                            }
                            mgvVar6 = mgvVar3;
                        } else {
                            mgvVar6 = new mgv(null, mgoVar, null, null);
                            i2 = iN4;
                        }
                        bArr2 = bArr4;
                        i10 = i46;
                    } else {
                        i2 = iN4;
                        bArr2 = bArr4;
                        i10 = i46;
                        mgvVar6 = new mgv(null, mgoVar, null, null);
                    }
                    i8 = i10;
                    bArr = bArr2;
                    i44 = 0;
                    i9 = 0;
                    i45 = -1;
                    mfrVar.L(i2);
                    i44++;
                    i32 = i8 + i2;
                    mfrVar2 = mfrVar;
                    bArr4 = bArr;
                    i28 = i9;
                    iJ = i3;
                    iJ2 = i4;
                    i29 = i5;
                    i43 = i6;
                    iJ3 = i;
                    iN3 = i7;
                    i26 = 4;
                } else {
                    i = iJ3;
                }
                i2 = iN4;
                i3 = iJ;
                i4 = iJ2;
                byte[] bArr5 = bArr4;
                i5 = i29;
                i6 = i43;
                i7 = iN3;
                if (i47 != 33) {
                    mgvVar2 = mgvVar6;
                    i8 = i46;
                    bArr = bArr5;
                    if (i47 == 39 && i44 == 0) {
                        i45 = -1;
                        int i132 = (i8 + i2) - 1;
                        while (true) {
                            int i133 = i32 + 6;
                            byte b = bArr[i132];
                            if (b != 0) {
                                if (b == 0) {
                                    mgrVar = null;
                                    break;
                                }
                                if (i132 > i133) {
                                    mgz mgzVar2 = new mgz(bArr, i133, i132 + 1);
                                    while (mgzVar2.g(16)) {
                                        int iA15 = mgzVar2.a(8);
                                        int i134 = 0;
                                        while (iA15 == 255) {
                                            i134 += 255;
                                            iA15 = mgzVar2.a(8);
                                        }
                                        int i135 = i134 + iA15;
                                        int iA16 = mgzVar2.a(8);
                                        int i136 = 0;
                                        while (iA16 == 255) {
                                            i136 += 255;
                                            iA16 = mgzVar2.a(8);
                                        }
                                        int i137 = i136 + iA16;
                                        if (i137 == 0) {
                                            break;
                                        }
                                        if (mgzVar2.g(i137)) {
                                            if (i135 == 176) {
                                                int iB14 = mgzVar2.b();
                                                boolean zH16 = mgzVar2.h();
                                                int iB15 = zH16 ? mgzVar2.b() : 0;
                                                int iB16 = mgzVar2.b();
                                                int iB17 = -1;
                                                for (int i138 = 0; i138 <= iB16; i138++) {
                                                    iB17 = mgzVar2.b();
                                                    mgzVar2.b();
                                                    int iA17 = mgzVar2.a(6);
                                                    if (iA17 != 63) {
                                                        mgzVar2.a(iA17 == 0 ? Math.max(0, iB14 - 30) : Math.max(0, (iA17 + iB14) - 31));
                                                        if (zH16) {
                                                            int iA18 = mgzVar2.a(6);
                                                            if (iA18 != 63) {
                                                                mgzVar2.a(iA18 == 0 ? Math.max(0, iB15 - 30) : Math.max(0, (iA18 + iB15) - 31));
                                                            }
                                                        }
                                                        if (mgzVar2.h()) {
                                                            mgzVar2.f(10);
                                                        }
                                                    }
                                                    mgrVar = null;
                                                    break;
                                                }
                                                mgrVar = new mgr(iB17);
                                            }
                                        }
                                    }
                                    mgrVar = null;
                                    break;
                                }
                                mfrVar.L(i2);
                                i44++;
                                i32 = i8 + i2;
                                mfrVar2 = mfrVar;
                                bArr4 = bArr;
                                i28 = i9;
                                iJ = i3;
                                iJ2 = i4;
                                i29 = i5;
                                i43 = i6;
                                iJ3 = i;
                                iN3 = i7;
                                i26 = 4;
                            } else {
                                if (i132 <= i133) {
                                    break;
                                }
                                i132--;
                            }
                        }
                        mgrVar = null;
                        if (mgrVar == null || mgvVar2 == null) {
                            i9 = 0;
                        } else {
                            i9 = 0;
                            if (mgrVar.a == ((mgl) mgvVar2.a.get(0)).b) {
                                mgvVar6 = mgvVar2;
                                i41 = 4;
                            } else {
                                mgvVar6 = mgvVar2;
                                i41 = 5;
                            }
                            mfrVar.L(i2);
                            i44++;
                            i32 = i8 + i2;
                            mfrVar2 = mfrVar;
                            bArr4 = bArr;
                            i28 = i9;
                            iJ = i3;
                            iJ2 = i4;
                            i29 = i5;
                            i43 = i6;
                            iJ3 = i;
                            iN3 = i7;
                            i26 = 4;
                        }
                    } else {
                        i9 = 0;
                        i45 = -1;
                    }
                } else if (i44 == 0) {
                    mgv mgvVar7 = mgvVar6;
                    i8 = i46;
                    bArr = bArr5;
                    mgs mgsVarH = mgy.h(bArr, i8, i46 + i2, mgvVar7);
                    int i139 = mgsVarH.a + 1;
                    int i140 = mgsVarH.g;
                    int i141 = mgsVarH.h;
                    int i142 = mgsVarH.c + 8;
                    int i143 = mgsVarH.d + 8;
                    int i144 = mgsVarH.k;
                    int i145 = mgsVarH.l;
                    int i146 = mgsVarH.m;
                    float f3 = mgsVarH.i;
                    int i147 = mgsVarH.j;
                    mgn mgnVar = mgsVarH.b;
                    if (mgnVar != null) {
                        f = f3;
                        strE = mek.e(mgnVar.a, mgnVar.b, mgnVar.c, mgnVar.d, mgnVar.e, mgnVar.f);
                    } else {
                        f = f3;
                    }
                    mgvVar6 = mgvVar7;
                    i33 = i139;
                    i34 = i140;
                    i35 = i141;
                    i36 = i142;
                    i37 = i143;
                    i38 = i144;
                    i40 = i146;
                    i42 = i147;
                    f2 = f;
                    i9 = 0;
                    i45 = -1;
                    i39 = i145;
                    mfrVar.L(i2);
                    i44++;
                    i32 = i8 + i2;
                    mfrVar2 = mfrVar;
                    bArr4 = bArr;
                    i28 = i9;
                    iJ = i3;
                    iJ2 = i4;
                    i29 = i5;
                    i43 = i6;
                    iJ3 = i;
                    iN3 = i7;
                    i26 = 4;
                } else {
                    mgvVar2 = mgvVar6;
                    i8 = i46;
                    bArr = bArr5;
                    i9 = 0;
                    i45 = -1;
                }
                mgvVar6 = mgvVar2;
                mfrVar.L(i2);
                i44++;
                i32 = i8 + i2;
                mfrVar2 = mfrVar;
                bArr4 = bArr;
                i28 = i9;
                iJ = i3;
                iJ2 = i4;
                i29 = i5;
                i43 = i6;
                iJ3 = i;
                iN3 = i7;
                i26 = 4;
            }
            i43++;
            mgvVar5 = mgvVar6;
            mfrVar2 = mfrVar2;
            i26 = 4;
        }
        return new nog(i29 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr4), iJ + 1, i33, i34, i35, i36, i37, i38, i39, i40, i41, f2, i42, strE, mgvVar5);
    }
}
