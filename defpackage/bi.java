package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bi extends bm {
    int ag;
    int ah;
    private bl am;
    protected final bc af = new bc();
    private int an = 0;
    private int ao = 0;
    private bh[] ap = new bh[4];
    private bh[] aq = new bh[4];
    private bh[] ar = new bh[4];
    public int ai = 2;
    private final boolean[] as = new boolean[3];
    private final bh[] at = new bh[4];
    public boolean aj = false;
    public boolean ak = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:119:0x0169 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014e  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int G(bc bcVar, bh[] bhVarArr, bh bhVar, int i, boolean[] zArr) {
        bg bgVar;
        ?? r16;
        bh bhVar2;
        bg bgVar2;
        bg bgVar3;
        boolean z = false;
        zArr[0] = true;
        zArr[1] = false;
        bh bhVar3 = null;
        bhVarArr[0] = null;
        bhVarArr[2] = null;
        bhVarArr[1] = null;
        bhVarArr[3] = null;
        int i2 = 8;
        if (i == 0) {
            bg bgVar4 = bhVar.i;
            bg bgVar5 = bgVar4.b;
            boolean z2 = bgVar5 == null || bgVar5.a == this;
            bhVar.ab = null;
            bh bhVar4 = bhVar.K != 8 ? bhVar : null;
            bh bhVar5 = bhVar;
            int i3 = 0;
            bh bhVar6 = null;
            bh bhVar7 = bhVar4;
            while (true) {
                bgVar3 = bhVar5.k;
                if (bgVar3.b == null) {
                    break;
                }
                bhVar5.ab = bhVar3;
                if (bhVar5.K != 8) {
                    if (bhVar4 == null) {
                        bhVar4 = bhVar5;
                    }
                    if (bhVar7 != null && bhVar7 != bhVar5) {
                        bhVar7.ab = bhVar5;
                    }
                    bhVar7 = bhVar5;
                } else {
                    bg bgVar6 = bhVar5.i;
                    bcVar.n(bgVar6.f, bgVar6.b.f, 0, 5);
                    bcVar.n(bgVar3.f, bgVar6.f, 0, 5);
                }
                if (bhVar5.K != 8 && bhVar5.ad == 3) {
                    if (bhVar5.ae == 3) {
                        zArr[0] = false;
                    }
                    if (bhVar5.u <= 0.0f) {
                        zArr[0] = false;
                        int i4 = i3 + 1;
                        bh[] bhVarArr2 = this.ap;
                        int length = bhVarArr2.length;
                        if (i4 >= length) {
                            this.ap = (bh[]) Arrays.copyOf(bhVarArr2, length + length);
                        }
                        this.ap[i3] = bhVar5;
                        i3 = i4;
                    }
                }
                bh bhVar8 = bgVar3.b.a;
                bg bgVar7 = bhVar8.i.b;
                if (bgVar7 == null || bgVar7.a != bhVar5 || bhVar8 == bhVar5) {
                    break;
                }
                bhVar6 = bhVar8;
                bhVar5 = bhVar6;
                bhVar3 = null;
            }
            bg bgVar8 = bgVar3.b;
            if (bgVar8 != null && bgVar8.a != this) {
                z2 = false;
            }
            if (bgVar4.b == null || bhVar6.k.b == null) {
                zArr[1] = true;
            }
            bhVar.X = z2;
            bhVar6.ab = null;
            bhVarArr[0] = bhVar;
            bhVarArr[2] = bhVar4;
            bhVarArr[1] = bhVar6;
            bhVarArr[3] = bhVar7;
            return i3;
        }
        bg bgVar9 = bhVar.j;
        bg bgVar10 = bgVar9.b;
        boolean z3 = bgVar10 == null || bgVar10.a == this;
        bh bhVar9 = null;
        bhVar.ac = null;
        bh bhVar10 = bhVar;
        int i5 = 0;
        bh bhVar11 = null;
        bh bhVar12 = bhVar.K != 8 ? bhVar : null;
        bh bhVar13 = bhVar12;
        while (true) {
            bgVar = bhVar10.l;
            if (bgVar.b == null) {
                r16 = z ? 1 : 0;
                break;
            }
            bhVar10.ac = bhVar9;
            if (bhVar10.K != i2) {
                if (bhVar12 == null) {
                    bhVar12 = bhVar10;
                }
                if (bhVar13 != null && bhVar13 != bhVar10) {
                    bhVar13.ac = bhVar10;
                }
                bhVar13 = bhVar10;
            } else {
                bg bgVar11 = bhVar10.j;
                bcVar.n(bgVar11.f, bgVar11.b.f, z ? 1 : 0, 5);
                bcVar.n(bgVar.f, bgVar11.f, z ? 1 : 0, 5);
            }
            i2 = 8;
            if (bhVar10.K == 8 || bhVar10.ae != 3) {
                r16 = z ? 1 : 0;
                bhVar2 = bgVar.b.a;
                bgVar2 = bhVar2.j.b;
                if (bgVar2 != null || bgVar2.a != bhVar10 || bhVar2 == bhVar10) {
                    break;
                }
                bhVar11 = bhVar2;
                bhVar10 = bhVar11;
                z = r16 == true ? 1 : 0;
                bhVar9 = null;
            } else {
                if (bhVar10.ad == 3) {
                    zArr[z ? 1 : 0] = z;
                }
                if (bhVar10.u <= 0.0f) {
                    zArr[z ? 1 : 0] = z;
                    int i6 = i5 + 1;
                    bh[] bhVarArr3 = this.ap;
                    r16 = z ? 1 : 0;
                    int length2 = bhVarArr3.length;
                    if (i6 >= length2) {
                        this.ap = (bh[]) Arrays.copyOf(bhVarArr3, length2 + length2);
                    }
                    this.ap[i5] = bhVar10;
                    i5 = i6;
                }
                bhVar2 = bgVar.b.a;
                bgVar2 = bhVar2.j.b;
                if (bgVar2 != null) {
                    break;
                }
                bhVar11 = bhVar2;
                bhVar10 = bhVar11;
                z = r16 == true ? 1 : 0;
                bhVar9 = null;
            }
        }
        bg bgVar12 = bgVar.b;
        if (bgVar12 != null && bgVar12.a != this) {
            z3 = r16;
        }
        if (bgVar9.b == null || bhVar11.l.b == null) {
            zArr[1] = true;
        }
        bhVar.Y = z3;
        bhVar11.ac = null;
        bhVarArr[r16] = bhVar;
        bhVarArr[2] = bhVar12;
        bhVarArr[1] = bhVar11;
        bhVarArr[3] = bhVar13;
        return i5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04c6 A[PHI: r4
      0x04c6: PHI (r4v9 bh) = (r4v8 bh), (r4v20 bh) binds: [B:256:0x04b8, B:259:0x04c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04f7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(bc bcVar) {
        int iG;
        float f;
        float f2;
        bg bgVar;
        float fH;
        bg bgVar2;
        int i;
        int i2;
        bh[] bhVarArr;
        int i3;
        bh bhVar;
        bh bhVar2;
        bh bhVar3;
        int i4;
        int i5;
        bh bhVar4;
        bh bhVar5;
        be beVar;
        int i6;
        bg bgVar3;
        bg bgVar4;
        bg bgVar5;
        bg bgVar6;
        bh bhVar6;
        bg bgVar7;
        bg bgVar8;
        int iA;
        int i7;
        bi biVar = this;
        int i8 = 0;
        while (i8 < biVar.an) {
            bh bhVar7 = biVar.ar[i8];
            bh[] bhVarArr2 = biVar.at;
            boolean[] zArr = biVar.as;
            int iG2 = biVar.G(bcVar, bhVarArr2, bhVar7, 0, zArr);
            bi biVar2 = biVar;
            bh[] bhVarArr3 = bhVarArr2;
            bh bhVar8 = bhVar7;
            bh bhVar9 = bhVarArr3[2];
            if (bhVar9 == null) {
                i = i8;
            } else {
                boolean z = true;
                if (zArr[1]) {
                    int iB = bhVar8.b();
                    while (bhVar9 != null) {
                        bg bgVar9 = bhVar9.i;
                        bcVar.h(bgVar9.f, iB);
                        bh bhVar10 = bhVar9.ab;
                        iB += bgVar9.a() + bhVar9.h() + bhVar9.k.a();
                        bhVar9 = bhVar10;
                    }
                    i = i8;
                } else {
                    int i9 = bhVar8.V;
                    boolean z2 = i9 == 0;
                    boolean z3 = i9 == 2;
                    int i10 = biVar2.ad;
                    int i11 = biVar2.ai;
                    int i12 = 0;
                    char c = 3;
                    if ((i11 == 2 || i11 == 8) && zArr[0] && bhVar8.X && !z3 && i10 != 2 && i9 == 0) {
                        bh bhVar11 = bhVar8;
                        float f3 = 0.0f;
                        int i13 = 0;
                        int iA2 = 0;
                        bh bhVar12 = null;
                        while (bhVar11 != null) {
                            if (bhVar11.K != 8) {
                                i13++;
                                if (bhVar11.ad != 3) {
                                    int iH = iA2 + bhVar11.h();
                                    bg bgVar10 = bhVar11.i;
                                    int iA3 = iH + (bgVar10.b != null ? bgVar10.a() : 0);
                                    bg bgVar11 = bhVar11.k;
                                    iA2 = iA3 + (bgVar11.b != null ? bgVar11.a() : 0);
                                } else {
                                    f3 += bhVar11.Z;
                                }
                            }
                            bg bgVar12 = bhVar11.k.b;
                            bh bhVar13 = bgVar12 != null ? bgVar12.a : null;
                            if (bhVar13 != null && ((bgVar2 = bhVar13.i.b) == null || bgVar2.a != bhVar11)) {
                                bhVar13 = null;
                            }
                            bh bhVar14 = bhVar11;
                            bhVar11 = bhVar13;
                            bhVar12 = bhVar14;
                        }
                        int i14 = i13 + 1;
                        if (bhVar12 != null) {
                            bg bgVar13 = bhVar12.k.b;
                            iG = bgVar13 != null ? bgVar13.a.w : 0;
                            if (bgVar13 != null && bgVar13.a == biVar2) {
                                iG = biVar2.g();
                            }
                        } else {
                            iG = 0;
                        }
                        float f4 = i14;
                        float f5 = iG - iA2;
                        if (iG2 == 0) {
                            f2 = f5 / f4;
                            f = f2;
                        } else {
                            f = f5 / iG2;
                            f2 = 0.0f;
                        }
                        while (bhVar8 != null) {
                            bg bgVar14 = bhVar8.i;
                            int iA4 = bgVar14.b != null ? bgVar14.a() : 0;
                            bg bgVar15 = bhVar8.k;
                            int iA5 = bgVar15.b != null ? bgVar15.a() : 0;
                            if (bhVar8.K != 8) {
                                float f6 = iA5;
                                float f7 = iA4;
                                float f8 = f2 + f7;
                                bcVar.h(bgVar14.f, (int) (f8 + 0.5f));
                                if (bhVar8.ad == 3) {
                                    fH = (f3 == 0.0f ? f - f7 : ((bhVar8.Z * f5) / f3) - f7) - f6;
                                } else {
                                    fH = bhVar8.h();
                                }
                                float f9 = f8 + fH;
                                bcVar.h(bgVar15.f, (int) (f9 + 0.5f));
                                if (iG2 == 0) {
                                    f9 += f;
                                }
                                f2 = f9 + f6;
                            } else {
                                int i15 = (int) ((f2 - (f / 2.0f)) + 0.5f);
                                bcVar.h(bgVar14.f, i15);
                                bcVar.h(bgVar15.f, i15);
                            }
                            bg bgVar16 = bgVar15.b;
                            bh bhVar15 = bgVar16 != null ? bgVar16.a : null;
                            bhVar8 = (bhVar15 == null || (bgVar = bhVar15.i.b) == null || bgVar.a == bhVar8) ? bhVar15 : null;
                            if (bhVar8 == biVar2) {
                                bhVar8 = null;
                            }
                        }
                    } else {
                        if (iG2 == 0) {
                            i2 = 3;
                            i = i8;
                            bhVarArr = bhVarArr3;
                            i3 = 1;
                            bhVar = bhVar9;
                            bhVar2 = null;
                            bhVar3 = null;
                            i4 = 0;
                        } else if (z3) {
                            i2 = 3;
                            i = i8;
                            bhVarArr = bhVarArr3;
                            bhVar = bhVar9;
                            i3 = 1;
                            i4 = 0;
                            bhVar2 = null;
                            bhVar3 = null;
                        } else {
                            float f10 = 0.0f;
                            bh bhVar16 = null;
                            while (bhVar9 != null) {
                                if (bhVar9.ad != 3) {
                                    bg bgVar17 = bhVar9.i;
                                    int iA6 = bgVar17.a();
                                    if (bhVar16 != null) {
                                        iA6 += bhVar16.k.a();
                                    }
                                    bg bgVar18 = bgVar17.b;
                                    bcVar.i(bgVar17.f, bgVar18.f, iA6, bgVar18.a.ad == 3 ? 2 : 3);
                                    bg bgVar19 = bhVar9.k;
                                    int iA7 = bgVar19.a();
                                    bg bgVar20 = bgVar19.b.a.i;
                                    bg bgVar21 = bgVar20.b;
                                    if (bgVar21 != null && bgVar21.a == bhVar9) {
                                        iA7 += bgVar20.a();
                                    }
                                    bg bgVar22 = bgVar19.b;
                                    bcVar.j(bgVar19.f, bgVar22.f, -iA7, bgVar22.a.ad == 3 ? 2 : 3);
                                    i7 = i12;
                                } else {
                                    f10 += bhVar9.Z;
                                    bg bgVar23 = bhVar9.k;
                                    if (bgVar23.b != null) {
                                        iA = bgVar23.a();
                                        if (bhVar9 != bhVarArr3[3]) {
                                            iA += bgVar23.b.a.i.a();
                                        }
                                    } else {
                                        iA = i12;
                                    }
                                    i7 = i12;
                                    bcVar.i(bgVar23.f, bhVar9.i.f, i7, 1);
                                    bcVar.j(bgVar23.f, bgVar23.b.f, -iA, 1);
                                }
                                bh bhVar17 = bhVar9;
                                bhVar9 = bhVar9.ab;
                                bhVar16 = bhVar17;
                                i12 = i7;
                            }
                            int i16 = i12;
                            if (iG2 == 1) {
                                bh bhVar18 = biVar2.ap[i16];
                                bg bgVar24 = bhVar18.i;
                                int iA8 = bgVar24.a();
                                bg bgVar25 = bgVar24.b;
                                if (bgVar25 != null) {
                                    iA8 += bgVar25.a();
                                }
                                bg bgVar26 = bhVar18.k;
                                int iA9 = bgVar26.a();
                                bg bgVar27 = bgVar26.b;
                                if (bgVar27 != null) {
                                    iA9 += bgVar27.a();
                                }
                                bg bgVar28 = bhVar8.k;
                                be beVar2 = bgVar28.b.f;
                                if (bhVar18 == bhVarArr3[3]) {
                                    beVar2 = bhVarArr3[1].k.b.f;
                                }
                                int i17 = -iA9;
                                if (bhVar18.c == 1) {
                                    bg bgVar29 = bhVar8.i;
                                    bcVar.i(bgVar29.f, bgVar29.b.f, iA8, 1);
                                    bcVar.j(bgVar28.f, beVar2, i17, 1);
                                    bcVar.n(bgVar28.f, bgVar29.f, bhVar8.h(), 2);
                                } else {
                                    bcVar.n(bgVar24.f, bgVar24.b.f, iA8, 1);
                                    bcVar.n(bgVar26.f, beVar2, i17, 1);
                                }
                            } else {
                                int i18 = i16;
                                while (true) {
                                    int i19 = iG2 - 1;
                                    if (i18 >= i19) {
                                        break;
                                    }
                                    bh[] bhVarArr4 = biVar2.ap;
                                    bh bhVar19 = bhVarArr4[i18];
                                    i18++;
                                    bh bhVar20 = bhVarArr4[i18];
                                    bg bgVar30 = bhVar19.i;
                                    be beVar3 = bgVar30.f;
                                    bg bgVar31 = bhVar19.k;
                                    boolean z4 = z;
                                    be beVar4 = bgVar31.f;
                                    char c2 = c;
                                    bg bgVar32 = bhVar20.i;
                                    be beVar5 = bgVar32.f;
                                    int i20 = iG2;
                                    bg bgVar33 = bhVar20.k;
                                    int i21 = i8;
                                    be beVar6 = bgVar33.f;
                                    if (bhVar20 == bhVarArr3[c2]) {
                                        beVar6 = bhVarArr3[z4 ? 1 : 0].k.f;
                                    }
                                    int iA10 = bgVar30.a();
                                    bg bgVar34 = bgVar30.b;
                                    bh[] bhVarArr5 = bhVarArr3;
                                    bcVar.i(beVar3, bgVar30.b.f, (bgVar34 == null || (bgVar8 = (bgVar7 = bgVar34.a.k).b) == null || bgVar8.a != bhVar19) ? iA10 : iA10 + bgVar7.a(), 2);
                                    int iA11 = bgVar31.a();
                                    if (bgVar31.b != null && (bhVar6 = bhVar19.ab) != null) {
                                        bg bgVar35 = bhVar6.i;
                                        iA11 += bgVar35.b != null ? bgVar35.a() : 0;
                                    }
                                    bcVar.j(beVar4, bgVar31.b.f, -iA11, 2);
                                    if (i18 == i19) {
                                        int iA12 = bgVar32.a();
                                        bg bgVar36 = bgVar32.b;
                                        if (bgVar36 != null && (bgVar6 = (bgVar5 = bgVar36.a.k).b) != null && bgVar6.a == bhVar20) {
                                            iA12 += bgVar5.a();
                                        }
                                        bcVar.i(beVar5, bgVar32.b.f, iA12, 2);
                                        bg bgVar37 = bhVar20 == bhVarArr5[c2] ? bhVarArr5[z4 ? 1 : 0].k : bgVar33;
                                        int iA13 = bgVar37.a();
                                        bg bgVar38 = bgVar37.b;
                                        if (bgVar38 != null && (bgVar4 = (bgVar3 = bgVar38.a.i).b) != null && bgVar4.a == bhVar20) {
                                            iA13 += bgVar3.a();
                                        }
                                        i6 = 2;
                                        bcVar.j(beVar6, bgVar37.b.f, -iA13, 2);
                                    } else {
                                        i6 = 2;
                                    }
                                    int i22 = bhVar8.f;
                                    if (i22 > 0) {
                                        bcVar.j(beVar4, beVar3, i22, i6);
                                    }
                                    az azVarA = bcVar.a();
                                    azVarA.f(bhVar19.Z, f10, bhVar20.Z, beVar3, bgVar30.a(), beVar4, bgVar31.a(), beVar5, bgVar32.a(), beVar6, bgVar33.a());
                                    bcVar.g(azVarA);
                                    biVar2 = this;
                                    z = z4 ? 1 : 0;
                                    c = c2;
                                    iG2 = i20;
                                    i8 = i21;
                                    bhVarArr3 = bhVarArr5;
                                    i16 = 0;
                                }
                                i = i8;
                            }
                        }
                        while (bhVar != null) {
                            bh bhVar21 = bhVar.ab;
                            if (bhVar21 == null) {
                                bhVar2 = bhVarArr[i3];
                                i5 = i3;
                            } else {
                                i5 = i4;
                            }
                            bh bhVar22 = bhVar2;
                            if (z3) {
                                bg bgVar39 = bhVar.i;
                                int iA14 = bgVar39.a();
                                if (bhVar3 != null) {
                                    iA14 += bhVar3.k.a();
                                }
                                bcVar.i(bgVar39.f, bgVar39.b.f, iA14, bhVar9 != bhVar ? i2 : i3);
                                int i23 = i2;
                                if (bhVar.ad == i23) {
                                    bg bgVar40 = bhVar.k;
                                    if (bhVar.c == i3) {
                                        bcVar.n(bgVar40.f, bgVar39.f, Math.max(bhVar.e, bhVar.h()), i23);
                                    } else {
                                        bcVar.i(bgVar39.f, bgVar39.b.f, bgVar39.c, i23);
                                        bcVar.j(bgVar40.f, bgVar39.f, bhVar.e, i23);
                                    }
                                }
                            } else {
                                if (z2 || i5 == 0) {
                                    if (z2 && i5 == 0 && bhVar3 == null) {
                                        bg bgVar41 = bhVar.i;
                                        if (bgVar41.b == null) {
                                            bcVar.h(bgVar41.f, bhVar.b());
                                        } else {
                                            bcVar.n(bgVar41.f, bhVar8.i.b.f, bgVar41.a(), 5);
                                        }
                                    } else {
                                        bg bgVar42 = bhVar.i;
                                        bg bgVar43 = bhVar.k;
                                        bhVar4 = bhVar3;
                                        int iA15 = bgVar42.a();
                                        int iA16 = bgVar43.a();
                                        bcVar.i(bgVar42.f, bgVar42.b.f, iA15, 1);
                                        bcVar.j(bgVar43.f, bgVar43.b.f, -iA16, 1);
                                        bg bgVar44 = bgVar42.b;
                                        be beVar7 = bgVar44 == null ? bgVar44.f : null;
                                        if (bhVar4 == null) {
                                            bg bgVar45 = bhVar8.i.b;
                                            beVar7 = bgVar45 != null ? bgVar45.f : null;
                                        }
                                        if (bhVar21 != null) {
                                            bhVar5 = bhVar21;
                                            if (bhVar5 != null) {
                                                be beVar8 = bhVar5.i.f;
                                                if (i5 == 0) {
                                                    beVar = beVar8;
                                                    if (beVar7 != null && beVar != null) {
                                                        bcVar.m(bgVar42.f, beVar7, iA15, 0.5f, beVar, bgVar43.f, iA16);
                                                    }
                                                    bhVar21 = bhVar5;
                                                } else {
                                                    bg bgVar46 = bhVar22.k.b;
                                                    if (bgVar46 != null) {
                                                        beVar8 = bgVar46.f;
                                                        beVar = beVar8;
                                                        if (beVar7 != null) {
                                                            bhVar21 = bhVar5;
                                                        }
                                                    } else {
                                                        beVar = null;
                                                        if (beVar7 != null) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            bg bgVar47 = bhVar22.k.b;
                                            if (bgVar47 != null) {
                                                bhVar21 = bgVar47.a;
                                                bhVar5 = bhVar21;
                                                if (bhVar5 != null) {
                                                }
                                            } else {
                                                bhVar5 = null;
                                                if (bhVar5 != null) {
                                                }
                                            }
                                        }
                                    }
                                } else if (bhVar3 != null) {
                                    bg bgVar48 = bhVar.k;
                                    if (bgVar48.b == null) {
                                        bcVar.h(bgVar48.f, bhVar.b() + bhVar.y);
                                    } else {
                                        bcVar.n(bgVar48.f, bhVar22.k.b.f, -bgVar48.a(), 5);
                                    }
                                } else {
                                    bhVar3 = null;
                                    if (z2) {
                                    }
                                    bg bgVar422 = bhVar.i;
                                    bg bgVar432 = bhVar.k;
                                    bhVar4 = bhVar3;
                                    int iA152 = bgVar422.a();
                                    int iA162 = bgVar432.a();
                                    bcVar.i(bgVar422.f, bgVar422.b.f, iA152, 1);
                                    bcVar.j(bgVar432.f, bgVar432.b.f, -iA162, 1);
                                    bg bgVar442 = bgVar422.b;
                                    if (bgVar442 == null) {
                                    }
                                    if (bhVar4 == null) {
                                    }
                                    if (bhVar21 != null) {
                                    }
                                }
                                if (1 != i5) {
                                    bhVar21 = null;
                                }
                                bhVar3 = bhVar;
                                i4 = i5;
                                bhVar2 = bhVar22;
                                i3 = 1;
                                i2 = 3;
                                bhVar = bhVar21;
                            }
                            if (1 != i5) {
                            }
                            bhVar3 = bhVar;
                            i4 = i5;
                            bhVar2 = bhVar22;
                            i3 = 1;
                            i2 = 3;
                            bhVar = bhVar21;
                        }
                        if (z3) {
                            bg bgVar49 = bhVar9.i;
                            bg bgVar50 = bhVar2.k;
                            int iA17 = bgVar49.a();
                            int iA18 = bgVar50.a();
                            bg bgVar51 = bhVar8.i.b;
                            be beVar9 = bgVar51 != null ? bgVar51.f : null;
                            bg bgVar52 = bgVar50.b;
                            be beVar10 = bgVar52 != null ? bgVar52.f : null;
                            if (beVar9 != null && beVar10 != null) {
                                bcVar.j(bgVar50.f, beVar10, -iA18, 1);
                                bcVar.m(bgVar49.f, beVar9, iA17, bhVar8.H, beVar10, bgVar50.f, iA18);
                            }
                        }
                    }
                    i = i8;
                }
            }
            i8 = i + 1;
            biVar = this;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void A(bh bhVar, int i) {
        int i2 = 0;
        if (i == 0) {
            while (true) {
                bg bgVar = bhVar.i;
                bg bgVar2 = bgVar.b;
                if (bgVar2 == null) {
                    break;
                }
                bh bhVar2 = bgVar2.a;
                bg bgVar3 = bhVar2.k.b;
                if (bgVar3 == null || bgVar3 != bgVar || bhVar2 == bhVar) {
                    break;
                } else {
                    bhVar = bhVar2;
                }
            }
            while (true) {
                int i3 = this.an;
                if (i2 >= i3) {
                    int i4 = i3 + 1;
                    bh[] bhVarArr = this.ar;
                    int length = bhVarArr.length;
                    if (i4 >= length) {
                        this.ar = (bh[]) Arrays.copyOf(bhVarArr, length + length);
                    }
                    bh[] bhVarArr2 = this.ar;
                    int i5 = this.an;
                    bhVarArr2[i5] = bhVar;
                    this.an = i5 + 1;
                    return;
                }
                if (this.ar[i2] == bhVar) {
                    return;
                } else {
                    i2++;
                }
            }
        } else {
            while (true) {
                bg bgVar4 = bhVar.j;
                bg bgVar5 = bgVar4.b;
                if (bgVar5 == null) {
                    break;
                }
                bh bhVar3 = bgVar5.a;
                bg bgVar6 = bhVar3.l.b;
                if (bgVar6 == null || bgVar6 != bgVar4 || bhVar3 == bhVar) {
                    break;
                } else {
                    bhVar = bhVar3;
                }
            }
            while (true) {
                int i6 = this.ao;
                if (i2 >= i6) {
                    int i7 = i6 + 1;
                    bh[] bhVarArr3 = this.aq;
                    int length2 = bhVarArr3.length;
                    if (i7 >= length2) {
                        this.aq = (bh[]) Arrays.copyOf(bhVarArr3, length2 + length2);
                    }
                    bh[] bhVarArr4 = this.aq;
                    int i8 = this.ao;
                    bhVarArr4[i8] = bhVar;
                    this.ao = i8 + 1;
                    return;
                }
                if (this.aq[i2] == bhVar) {
                    return;
                } else {
                    i2++;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003f A[PHI: r0 r7
      0x003f: PHI (r0v7 int) = (r0v2 int), (r0v2 int), (r0v3 int), (r0v3 int), (r0v8 int) binds: [B:95:0x0100, B:97:0x0106, B:114:0x0133, B:119:0x013e, B:26:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x003f: PHI (r7v13 int) = (r7v2 int), (r7v2 int), (r7v2 int), (r7v2 int), (r7v16 int) binds: [B:95:0x0100, B:97:0x0106, B:114:0x0133, B:119:0x013e, B:26:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(bh bhVar, boolean[] zArr) {
        int iA;
        bh bhVar2;
        int iF;
        bg bgVar;
        int iF2;
        boolean z;
        bg bgVar2;
        bg bgVar3;
        bh bhVar3;
        boolean z2 = false;
        i = 0;
        int i = 0;
        z2 = false;
        z2 = false;
        if (bhVar.ad == 3 && bhVar.ae == 3 && bhVar.u > 0.0f) {
            zArr[0] = false;
            return;
        }
        int iF3 = bhVar.f();
        if (bhVar.ad == 3 && bhVar.ae != 3 && bhVar.u > 0.0f) {
            zArr[0] = false;
            return;
        }
        bhVar.T = true;
        if (bhVar instanceof bj) {
            bj bjVar = (bj) bhVar;
            if (bjVar.ai == 1) {
                iF3 = bjVar.ag;
                if (iF3 != -1) {
                    iA = 0;
                    i = iF3;
                } else {
                    int i2 = bjVar.ah;
                    if (i2 != -1) {
                        iA = i2;
                    }
                }
            } else {
                i = iF3;
            }
            iA = i;
        } else {
            bg bgVar4 = bhVar.k;
            if (bgVar4.c() || bhVar.i.c()) {
                bg bgVar5 = bgVar4.b;
                if (bgVar5 != null && (bgVar3 = bhVar.i.b) != null && (bgVar5 == bgVar3 || ((bhVar3 = bgVar5.a) == bgVar3.a && bhVar3 != bhVar.r))) {
                    zArr[0] = false;
                    return;
                }
                bh bhVar4 = null;
                if (bgVar5 != null) {
                    iA = bgVar4.a() + iF3;
                    bhVar2 = bgVar5.a;
                    if (!bhVar2.t() && !bhVar2.T) {
                        B(bhVar2, zArr);
                    }
                } else {
                    iA = iF3;
                    bhVar2 = null;
                }
                bg bgVar6 = bhVar.i;
                bg bgVar7 = bgVar6.b;
                if (bgVar7 != null) {
                    iF3 += bgVar6.a();
                    bhVar4 = bgVar7.a;
                    if (!bhVar4.t() && !bhVar4.T) {
                        B(bhVar4, zArr);
                    }
                }
                if (bgVar4.b != null && !bhVar2.t()) {
                    int i3 = bgVar4.b.g;
                    if (i3 == 4) {
                        iF2 = bhVar2.N - bhVar2.f();
                    } else {
                        if (i3 == 2) {
                            iF2 = bhVar2.N;
                        }
                        z = (bhVar2.Q && (bhVar2.i.b == null || bhVar2.k.b == null || bhVar2.ad == 3)) ? false : true;
                        bhVar.Q = z;
                        if (z && ((bgVar2 = bhVar2.i.b) == null || bgVar2.a != bhVar)) {
                            iA += iA - bhVar2.N;
                        }
                    }
                    iA += iF2;
                    if (bhVar2.Q) {
                        bhVar.Q = z;
                        if (z) {
                            iA += iA - bhVar2.N;
                        }
                    }
                }
                if (bgVar6.b == null || bhVar4.t()) {
                    i = iF3;
                } else {
                    int i4 = bgVar6.b.g;
                    if (i4 == 2) {
                        iF = bhVar4.M - bhVar4.f();
                    } else {
                        if (i4 == 4) {
                            iF = bhVar4.M;
                        }
                        if (!bhVar4.P || (bhVar4.i.b != null && bhVar4.k.b != null && bhVar4.ad != 3)) {
                            z2 = true;
                        }
                        bhVar.P = z2;
                        if (!z2 && ((bgVar = bhVar4.k.b) == null || bgVar.a != bhVar)) {
                            i = iF3 + (iF3 - bhVar4.M);
                        }
                    }
                    iF3 += iF;
                    if (!bhVar4.P) {
                        z2 = true;
                        bhVar.P = z2;
                        if (!z2) {
                            i = iF3;
                        }
                    }
                }
            } else {
                i = iF3 + bhVar.w;
                iA = iF3;
            }
        }
        if (bhVar.K == 8) {
            int i5 = bhVar.s;
            i -= i5;
            iA -= i5;
        }
        bhVar.M = i;
        bhVar.N = iA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(bh bhVar, boolean[] zArr) {
        int iA;
        bh bhVar2;
        int iE;
        bg bgVar;
        bg bgVar2;
        bg bgVar3;
        int iE2;
        boolean z;
        bg bgVar4;
        bg bgVar5;
        bg bgVar6;
        bg bgVar7;
        bh bhVar3;
        boolean z2 = false;
        i = 0;
        int i = 0;
        z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        if (bhVar.ae == 3 && bhVar.ad != 3 && bhVar.u > 0.0f) {
            zArr[0] = false;
            return;
        }
        int iE3 = bhVar.e();
        bhVar.U = true;
        if (bhVar instanceof bj) {
            bj bjVar = (bj) bhVar;
            if (bjVar.ai == 0) {
                int i2 = bjVar.ag;
                if (i2 != -1) {
                    iA = i2;
                } else {
                    int i3 = bjVar.ah;
                    iA = 0;
                    if (i3 != -1) {
                        i = i3;
                    }
                }
            } else {
                i = iE3;
                iA = i;
            }
        } else {
            bg bgVar8 = bhVar.m;
            if (bgVar8.b == null && bhVar.j.b == null && bhVar.l.b == null) {
                iA = iE3 + bhVar.x;
            } else {
                bg bgVar9 = bhVar.l;
                bg bgVar10 = bgVar9.b;
                if (bgVar10 != null && (bgVar7 = bhVar.j.b) != null && (bgVar10 == bgVar7 || ((bhVar3 = bgVar10.a) == bgVar7.a && bhVar3 != bhVar.r))) {
                    zArr[0] = false;
                    return;
                }
                if (bgVar8.c()) {
                    bh bhVar4 = bgVar8.b.a;
                    if (!bhVar4.U) {
                        C(bhVar4, zArr);
                    }
                    int iMax = Math.max((bhVar4.L - bhVar4.t) + iE3, iE3);
                    int iMax2 = Math.max((bhVar4.O - bhVar4.t) + iE3, iE3);
                    if (bhVar.K == 8) {
                        int i4 = bhVar.t;
                        iMax -= i4;
                        iMax2 -= i4;
                    }
                    bhVar.L = iMax;
                    bhVar.O = iMax2;
                    return;
                }
                bg bgVar11 = bhVar.j;
                bh bhVar5 = null;
                if (bgVar11.c()) {
                    bhVar2 = bgVar11.b.a;
                    iA = bgVar11.a() + iE3;
                    if (!bhVar2.t() && !bhVar2.U) {
                        C(bhVar2, zArr);
                    }
                } else {
                    iA = iE3;
                    bhVar2 = null;
                }
                if (bgVar9.c()) {
                    bhVar5 = bgVar9.b.a;
                    iE3 += bgVar9.a();
                    if (!bhVar5.t() && !bhVar5.U) {
                        C(bhVar5, zArr);
                    }
                }
                if (bgVar11.b != null && !bhVar2.t()) {
                    int i5 = bgVar11.b.g;
                    if (i5 == 3) {
                        iE2 = bhVar2.L - bhVar2.e();
                    } else {
                        if (i5 == 5) {
                            iE2 = bhVar2.L;
                        }
                        z = (bhVar2.R && ((bgVar5 = bhVar2.j.b) == null || bgVar5.a == bhVar || (bgVar6 = bhVar2.l.b) == null || bgVar6.a == bhVar || bhVar2.ae == 3)) ? false : true;
                        bhVar.R = z;
                        if (z && ((bgVar4 = bhVar2.l.b) == null || bgVar4.a != bhVar)) {
                            iA += iA - bhVar2.L;
                        }
                    }
                    iA += iE2;
                    if (bhVar2.R) {
                        bhVar.R = z;
                        if (z) {
                            iA += iA - bhVar2.L;
                        }
                    }
                }
                if (bgVar9.b != null && !bhVar5.t()) {
                    int i6 = bgVar9.b.g;
                    if (i6 == 5) {
                        iE = bhVar5.O - bhVar5.e();
                    } else {
                        if (i6 == 3) {
                            iE = bhVar5.O;
                        }
                        if (!bhVar5.S || ((bgVar2 = bhVar5.j.b) != null && bgVar2.a != bhVar && (bgVar3 = bhVar5.l.b) != null && bgVar3.a != bhVar && bhVar5.ae != 3)) {
                            z2 = true;
                        }
                        bhVar.S = z2;
                        if (!z2 && ((bgVar = bhVar5.j.b) == null || bgVar.a != bhVar)) {
                            i = iE3 + (iE3 - bhVar5.O);
                        }
                    }
                    iE3 += iE;
                    if (!bhVar5.S) {
                        z2 = true;
                        bhVar.S = z2;
                        if (!z2) {
                        }
                    }
                }
            }
            i = iE3;
        }
        if (bhVar.K == 8) {
            int i7 = bhVar.t;
            iA -= i7;
            i -= i7;
        }
        bhVar.L = iA;
        bhVar.O = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05af A[LOOP:16: B:274:0x05ad->B:275:0x05af, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x039b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:337:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0258  */
    /* JADX WARN: Type inference failed for: r0v12, types: [bh] */
    /* JADX WARN: Type inference failed for: r0v126 */
    /* JADX WARN: Type inference failed for: r0v127 */
    /* JADX WARN: Type inference failed for: r0v36, types: [int] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r2v4, types: [bh] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25, types: [int] */
    /* JADX WARN: Type inference failed for: r4v29, types: [int] */
    @Override // defpackage.bm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D() {
        int i;
        int i2;
        boolean z;
        int size;
        int i3;
        boolean z2;
        boolean z3;
        bi biVar;
        bi biVar2;
        boolean z4;
        boolean z5;
        char c;
        int i4;
        boolean z6;
        int iMax;
        ?? r13;
        boolean z7;
        int iMax2;
        boolean z8;
        boolean z9;
        boolean z10;
        char c2;
        boolean z11;
        boolean z12;
        int i5;
        int i6;
        int i7;
        float f;
        int i8;
        boolean[] zArr;
        boolean[] zArr2;
        int i9;
        int i10;
        int i11 = this.w;
        int i12 = this.x;
        int iMax3 = 0;
        int iMax4 = Math.max(0, h());
        int iMax5 = Math.max(0, d());
        this.aj = false;
        this.ak = false;
        if (this.r != null) {
            if (this.am == null) {
                this.am = new bl(this);
            }
            bl blVar = this.am;
            blVar.a = this.w;
            blVar.b = this.x;
            blVar.c = h();
            blVar.d = d();
            int size2 = blVar.e.size();
            for (int i13 = 0; i13 < size2; i13++) {
                bk bkVar = (bk) blVar.e.get(i13);
                bkVar.a = u(bkVar.a.g);
                bg bgVar = bkVar.a;
                if (bgVar != null) {
                    bkVar.b = bgVar.b;
                    bkVar.c = bgVar.a();
                    bkVar.e = bgVar.h;
                    bkVar.d = bgVar.e;
                } else {
                    bkVar.b = null;
                    bkVar.c = 0;
                    bkVar.e = 2;
                    bkVar.d = 0;
                }
            }
            this.w = 0;
            this.x = 0;
            ArrayList arrayList = this.q;
            int size3 = arrayList.size();
            for (int i14 = 0; i14 < size3; i14++) {
                ((bg) arrayList.get(i14)).b();
            }
            j(this.af.g);
        } else {
            this.w = 0;
            this.x = 0;
        }
        int i15 = this.ae;
        int i16 = this.ad;
        if (this.ai == 2) {
            if (i15 != 2) {
                if (i16 != 2) {
                    i = i12;
                    i2 = i16;
                    z = false;
                    this.an = iMax3;
                    this.ao = iMax3;
                    ArrayList arrayList2 = this.al;
                    size = arrayList2.size();
                    for (i3 = 0; i3 < size; i3++) {
                        bh bhVar = (bh) arrayList2.get(i3);
                        if (bhVar instanceof bm) {
                            ((bm) bhVar).D();
                        }
                    }
                    boolean z13 = z;
                    int i17 = 0;
                    z2 = true;
                    while (z2) {
                        int i18 = i17 + 1;
                        try {
                            bc bcVar = this.af;
                            bcVar.l();
                            boolean zE = E(bcVar);
                            if (zE) {
                                try {
                                    bb bbVar = bcVar.b;
                                    bbVar.a(bcVar);
                                    bcVar.o(bbVar);
                                    for (int i19 = 0; i19 < bcVar.e; i19++) {
                                        bcVar.d[i19] = false;
                                    }
                                    int i20 = 0;
                                    boolean z14 = false;
                                    while (!z14) {
                                        ArrayList arrayList3 = bbVar.a;
                                        int size4 = arrayList3.size();
                                        int i21 = i20;
                                        be beVar = null;
                                        int i22 = 0;
                                        int i23 = 0;
                                        while (i22 < size4) {
                                            z4 = z13;
                                            try {
                                                be beVar2 = (be) arrayList3.get(i22);
                                                int i24 = i23;
                                                be beVar3 = beVar;
                                                int i25 = i24;
                                                z11 = zE;
                                                int i26 = 5;
                                                while (i26 >= 0) {
                                                    ArrayList arrayList4 = arrayList3;
                                                    try {
                                                        float f2 = beVar2.e[i26];
                                                        if (beVar3 == null && f2 < 0.0f && i26 >= i25) {
                                                            beVar3 = beVar2;
                                                            i25 = i26;
                                                        }
                                                        if (f2 > 0.0f && i26 > i25) {
                                                            i25 = i26;
                                                            beVar3 = null;
                                                        }
                                                        i26--;
                                                        arrayList3 = arrayList4;
                                                    } catch (Exception e) {
                                                        e = e;
                                                        z2 = z11;
                                                        e.printStackTrace();
                                                        if (z2) {
                                                        }
                                                        if (i18 >= i4) {
                                                            z6 = z5;
                                                        }
                                                        iMax = Math.max(this.D, h());
                                                        if (iMax > h()) {
                                                        }
                                                        iMax2 = Math.max(this.E, d());
                                                        if (iMax2 > d()) {
                                                        }
                                                        if (!z9) {
                                                        }
                                                        z2 = z8;
                                                        z13 = z9;
                                                        i17 = i18;
                                                    }
                                                }
                                                i22++;
                                                be beVar4 = beVar3;
                                                i23 = i25;
                                                beVar = beVar4;
                                                zE = z11;
                                                z13 = z4;
                                            } catch (Exception e2) {
                                                e = e2;
                                                z11 = zE;
                                                z2 = z11;
                                                e.printStackTrace();
                                                if (z2) {
                                                }
                                                if (i18 >= i4) {
                                                }
                                                iMax = Math.max(this.D, h());
                                                if (iMax > h()) {
                                                }
                                                iMax2 = Math.max(this.E, d());
                                                if (iMax2 > d()) {
                                                }
                                                if (!z9) {
                                                }
                                                z2 = z8;
                                                z13 = z9;
                                                i17 = i18;
                                            }
                                        }
                                        z4 = z13;
                                        z11 = zE;
                                        if (beVar != null) {
                                            boolean[] zArr3 = bcVar.d;
                                            int i27 = beVar.a;
                                            if (zArr3[i27]) {
                                                i5 = i21;
                                                beVar = null;
                                            } else {
                                                zArr3[i27] = true;
                                                i5 = i21 + 1;
                                                boolean z15 = i5 >= bcVar.e;
                                                if (beVar == null) {
                                                    float f3 = Float.MAX_VALUE;
                                                    int i28 = 0;
                                                    int i29 = -1;
                                                    while (i28 < bcVar.f) {
                                                        az azVar = bcVar.c[i28];
                                                        int i30 = i5;
                                                        boolean z16 = z15;
                                                        if (azVar.a.h != 1) {
                                                            ay ayVar = azVar.d;
                                                            int i31 = ayVar.f;
                                                            i7 = i28;
                                                            int i32 = -1;
                                                            f = f3;
                                                            if (i31 != -1) {
                                                                int i33 = i31;
                                                                int i34 = 0;
                                                                while (true) {
                                                                    if (i33 == i32 || i34 >= ayVar.a) {
                                                                        break;
                                                                    }
                                                                    int i35 = i34;
                                                                    if (ayVar.c[i33] == beVar.a) {
                                                                        float fA = ayVar.a(beVar);
                                                                        if (fA < 0.0f) {
                                                                            float f4 = (-azVar.b) / fA;
                                                                            if (f4 < f) {
                                                                                f3 = f4;
                                                                                i29 = i7;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        i33 = ayVar.d[i33];
                                                                        i34 = i35 + 1;
                                                                        i32 = -1;
                                                                    }
                                                                }
                                                                i28 = i7 + 1;
                                                                i5 = i30;
                                                                z15 = z16;
                                                            }
                                                        } else {
                                                            i7 = i28;
                                                            f = f3;
                                                        }
                                                        f3 = f;
                                                        i28 = i7 + 1;
                                                        i5 = i30;
                                                        z15 = z16;
                                                    }
                                                    i6 = i5;
                                                    boolean z17 = z15;
                                                    int i36 = i29;
                                                    if (i36 >= 0) {
                                                        az azVar2 = bcVar.c[i36];
                                                        azVar2.a.b = -1;
                                                        azVar2.a(beVar);
                                                        azVar2.a.b = i36;
                                                        for (int i37 = 0; i37 < bcVar.f; i37++) {
                                                            bcVar.c[i37].k(azVar2);
                                                        }
                                                        bbVar.a(bcVar);
                                                        try {
                                                            bcVar.o(bbVar);
                                                        } catch (Exception e3) {
                                                            e3.printStackTrace();
                                                        }
                                                        i20 = i6;
                                                        zE = z11;
                                                        z13 = z4;
                                                        z14 = z17;
                                                    }
                                                } else {
                                                    i6 = i5;
                                                }
                                                i20 = i6;
                                                zE = z11;
                                                z13 = z4;
                                                z14 = true;
                                            }
                                        } else {
                                            i5 = i21;
                                        }
                                        if (beVar == null) {
                                        }
                                        i20 = i6;
                                        zE = z11;
                                        z13 = z4;
                                        z14 = true;
                                    }
                                    z4 = z13;
                                    z12 = zE;
                                    for (int i38 = 0; i38 < bcVar.f; i38++) {
                                        az azVar3 = bcVar.c[i38];
                                        azVar3.a.d = azVar3.b;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    z4 = z13;
                                }
                            } else {
                                z4 = z13;
                                z12 = zE;
                            }
                            z2 = z12;
                        } catch (Exception e5) {
                            e = e5;
                            z4 = z13;
                        }
                        if (z2) {
                            boolean[] zArr4 = this.as;
                            z5 = false;
                            zArr4[2] = false;
                            z();
                            ArrayList arrayList5 = this.al;
                            int size5 = arrayList5.size();
                            for (int i39 = 0; i39 < size5; i39++) {
                                bh bhVar2 = (bh) arrayList5.get(i39);
                                bhVar2.z();
                                if (bhVar2.ad != 3 || bhVar2.h() >= bhVar2.F) {
                                    z10 = true;
                                    c2 = 2;
                                } else {
                                    z10 = true;
                                    c2 = 2;
                                    zArr4[2] = true;
                                }
                                if (bhVar2.ae == 3 && bhVar2.d() < bhVar2.G) {
                                    zArr4[c2] = z10;
                                }
                            }
                            i4 = 8;
                            c = 2;
                        } else {
                            z5 = false;
                            z();
                            int i40 = 0;
                            while (true) {
                                if (i40 >= size) {
                                    c = 2;
                                    break;
                                }
                                bh bhVar3 = (bh) this.al.get(i40);
                                if (bhVar3.ad == 3 && bhVar3.h() < bhVar3.F) {
                                    c = 2;
                                    this.as[2] = true;
                                    break;
                                }
                                c = 2;
                                if (bhVar3.ae == 3 && bhVar3.d() < bhVar3.G) {
                                    this.as[2] = true;
                                    break;
                                }
                                i40++;
                            }
                            i4 = 8;
                        }
                        if (i18 >= i4 || !this.as[c]) {
                            z6 = z5;
                        } else {
                            boolean z18 = z5;
                            ?? r4 = z18;
                            int iMax6 = r4;
                            ?? r0 = z18;
                            while (r4 < size) {
                                bh bhVar4 = (bh) this.al.get(r4);
                                int iMax7 = Math.max((int) r0, bhVar4.w + bhVar4.h());
                                iMax6 = Math.max(iMax6, bhVar4.x + bhVar4.d());
                                r4++;
                                r0 = iMax7;
                            }
                            int iMax8 = Math.max(this.D, (int) r0);
                            int iMax9 = Math.max(this.E, iMax6);
                            if (i2 != 2 || h() >= iMax8) {
                                z6 = z5;
                            } else {
                                q(iMax8);
                                this.ad = 2;
                                z6 = true;
                                z4 = true;
                            }
                            if (i15 == 2 && d() < iMax9) {
                                k(iMax9);
                                this.ae = 2;
                                z6 = true;
                                z4 = true;
                            }
                        }
                        iMax = Math.max(this.D, h());
                        if (iMax > h()) {
                            q(iMax);
                            r13 = 1;
                            this.ad = 1;
                            z6 = true;
                            z7 = true;
                        } else {
                            r13 = 1;
                            z7 = z4;
                        }
                        iMax2 = Math.max(this.E, d());
                        if (iMax2 > d()) {
                            k(iMax2);
                            this.ae = r13;
                            z9 = r13;
                            z8 = z9;
                        } else {
                            z8 = z6;
                            z9 = z7;
                        }
                        if (!z9) {
                            if (this.ad == 2 && iMax4 > 0 && h() > iMax4) {
                                this.aj = r13;
                                this.ad = r13;
                                q(iMax4);
                                z9 = true;
                                z8 = true;
                            }
                            if (this.ae == 2 && iMax5 > 0 && d() > iMax5) {
                                this.ak = true;
                                this.ae = 1;
                                k(iMax5);
                                z13 = true;
                                z2 = true;
                                i17 = i18;
                            }
                        }
                        z2 = z8;
                        z13 = z9;
                        i17 = i18;
                    }
                    z3 = z13;
                    if (this.r == null) {
                        int iMax10 = Math.max(this.D, h());
                        int iMax11 = Math.max(this.E, d());
                        bl blVar2 = this.am;
                        this.w = blVar2.a;
                        this.x = blVar2.b;
                        q(blVar2.c);
                        k(blVar2.d);
                        int size6 = blVar2.e.size();
                        for (int i41 = 0; i41 < size6; i41++) {
                            bk bkVar2 = (bk) blVar2.e.get(i41);
                            u(bkVar2.a.g).d(bkVar2.b, bkVar2.c, -1, bkVar2.e, bkVar2.d, false);
                        }
                        q(iMax10);
                        k(iMax11);
                    } else {
                        this.w = i11;
                        this.x = i;
                    }
                    if (z3) {
                        this.ad = i2;
                        this.ae = i15;
                    }
                    j(this.af.g);
                    biVar = this;
                    for (biVar2 = this.r; biVar2 != null; biVar2 = biVar2.r) {
                        biVar = biVar2;
                    }
                    if (this != biVar) {
                        r();
                        return;
                    }
                    return;
                }
                i16 = 2;
            }
            ArrayList arrayList6 = this.al;
            boolean[] zArr5 = this.as;
            int size7 = arrayList6.size();
            zArr5[0] = true;
            int iMax12 = 0;
            int iMax13 = 0;
            int iMax14 = 0;
            int i42 = 0;
            int i43 = 0;
            int iMax15 = 0;
            while (true) {
                if (i42 < size7) {
                    bh bhVar5 = (bh) arrayList6.get(i42);
                    if (bhVar5.t()) {
                        i8 = i16;
                        i10 = i12;
                        zArr2 = zArr5;
                        i9 = i42;
                    } else {
                        i8 = i16;
                        if (!bhVar5.T) {
                            B(bhVar5, zArr5);
                        }
                        if (!bhVar5.U) {
                            C(bhVar5, zArr5);
                        }
                        if (!zArr5[0]) {
                            i = i12;
                            zArr = zArr5;
                            break;
                        }
                        int iH = (bhVar5.M + bhVar5.N) - bhVar5.h();
                        int iD = (bhVar5.L + bhVar5.O) - bhVar5.d();
                        zArr2 = zArr5;
                        int iH2 = bhVar5.ad == 4 ? bhVar5.h() + bhVar5.i.c + bhVar5.k.c : iH;
                        int iD2 = bhVar5.ae == 4 ? bhVar5.d() + bhVar5.j.c + bhVar5.l.c : iD;
                        int i44 = bhVar5.K;
                        i9 = i42;
                        if (i44 == 8) {
                            iD2 = 0;
                        }
                        int i45 = i44 == 8 ? 0 : iH2;
                        iMax12 = Math.max(iMax12, bhVar5.M);
                        iMax14 = Math.max(iMax14, bhVar5.N);
                        i10 = i12;
                        int iMax16 = Math.max(i43, bhVar5.O);
                        iMax3 = Math.max(iMax3, bhVar5.L);
                        iMax13 = Math.max(iMax13, i45);
                        iMax15 = Math.max(iMax15, iD2);
                        i43 = iMax16;
                    }
                    i42 = i9 + 1;
                    i16 = i8;
                    i12 = i10;
                    zArr5 = zArr2;
                } else {
                    i8 = i16;
                    i = i12;
                    zArr = zArr5;
                    this.ag = Math.max(this.D, Math.max(Math.max(iMax12, iMax14), iMax13));
                    this.ah = Math.max(this.E, Math.max(Math.max(iMax3, i43), iMax15));
                    for (int i46 = 0; i46 < size7; i46++) {
                        bh bhVar6 = (bh) arrayList6.get(i46);
                        bhVar6.T = false;
                        bhVar6.U = false;
                        bhVar6.P = false;
                        bhVar6.Q = false;
                        bhVar6.R = false;
                        bhVar6.S = false;
                    }
                }
            }
            z = zArr[0];
            if (iMax4 > 0 && iMax5 > 0 && (this.ag > iMax4 || this.ah > iMax5)) {
                z = false;
            }
            if (z) {
                if (this.ad == 2) {
                    this.ad = 1;
                    if (iMax4 <= 0 || iMax4 >= this.ag) {
                        q(Math.max(this.D, this.ag));
                    } else {
                        this.aj = true;
                        q(iMax4);
                    }
                }
                if (this.ae == 2) {
                    this.ae = 1;
                    if (iMax5 <= 0 || iMax5 >= this.ah) {
                        k(Math.max(this.E, this.ah));
                    } else {
                        this.ak = true;
                        k(iMax5);
                    }
                }
            }
            i2 = i8;
        } else {
            i = i12;
            i2 = i16;
            z = false;
        }
        iMax3 = 0;
        this.an = iMax3;
        this.ao = iMax3;
        ArrayList arrayList22 = this.al;
        size = arrayList22.size();
        while (i3 < size) {
        }
        boolean z132 = z;
        int i172 = 0;
        z2 = true;
        while (z2) {
        }
        z3 = z132;
        if (this.r == null) {
        }
        if (z3) {
        }
        j(this.af.g);
        biVar = this;
        while (biVar2 != null) {
        }
        if (this != biVar) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:587:0x0732 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0a1e  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0b1f  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0b22  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0b25  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0b31  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0b3d  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0b41  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0b6c  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0b78  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0b85  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0bbe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0b79 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [bi] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r2v26, types: [bh] */
    /* JADX WARN: Type inference failed for: r2v4, types: [bh[]] */
    /* JADX WARN: Type inference failed for: r3v1, types: [bh] */
    /* JADX WARN: Type inference failed for: r6v44, types: [bh] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(bc bcVar) {
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        bg bgVar;
        float f2;
        bg bgVar2;
        bg bgVar3;
        int iD;
        int i6;
        float f3;
        bg bgVar4;
        bg bgVar5;
        int iH;
        float f4;
        int iA;
        float f5;
        float f6;
        bg bgVar6;
        bg bgVar7;
        int i7;
        bh bhVar;
        boolean z;
        bh bhVar2;
        bh bhVar3;
        bh bhVar4;
        bh bhVar5;
        bh bhVar6;
        bh bhVar7;
        boolean z2;
        be beVar;
        be beVar2;
        int i8;
        bg bgVar8;
        bg bgVar9;
        bg bgVar10;
        bg bgVar11;
        bh bhVar8;
        bg bgVar12;
        bg bgVar13;
        int i9;
        int iA2;
        bi biVar = this;
        bc bcVar2 = bcVar;
        y(bcVar);
        ArrayList arrayList = biVar.al;
        int size = arrayList.size();
        int i10 = biVar.ai;
        int i11 = 4;
        int i12 = 3;
        int i13 = 1;
        int i14 = 2;
        if (i10 == 2 || i10 == 4) {
            int size2 = arrayList.size();
            int i15 = 0;
            while (true) {
                i = -1;
                if (i15 >= size2) {
                    break;
                }
                bh bhVar9 = (bh) arrayList.get(i15);
                bhVar9.a = -1;
                bhVar9.b = -1;
                if (bhVar9.ad == 3 || bhVar9.ae == 3) {
                    bhVar9.a = 1;
                    bhVar9.b = 1;
                }
                i15++;
            }
            boolean z3 = false;
            int i16 = 0;
            int i17 = 0;
            while (!z3) {
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                while (i18 < size2) {
                    bh bhVar10 = (bh) arrayList.get(i18);
                    if (bhVar10.a != i) {
                        i3 = i14;
                    } else {
                        int i21 = biVar.ad;
                        if (i21 == i14 || (i6 = bhVar10.ad) == i12) {
                            bhVar10.a = i13;
                        } else if (i21 == i14 || i6 != i11) {
                            bg bgVar14 = bhVar10.i;
                            bg bgVar15 = bgVar14.b;
                            if (bgVar15 == null || (bgVar5 = (bgVar4 = bhVar10.k).b) == null) {
                                if (bgVar15 == null || bgVar15.a != biVar) {
                                    bg bgVar16 = bhVar10.k;
                                    bg bgVar17 = bgVar16.b;
                                    if (bgVar17 != null && bgVar17.a == biVar) {
                                        bgVar14.f = bcVar2.e(bgVar14);
                                        bgVar16.f = bcVar2.e(bgVar16);
                                        int iH2 = biVar.h() - bgVar16.a();
                                        int iH3 = iH2 - bhVar10.h();
                                        bcVar2.h(bgVar14.f, iH3);
                                        bcVar2.h(bgVar16.f, iH2);
                                        i14 = 2;
                                        bhVar10.a = 2;
                                        bhVar10.l(iH3, iH2);
                                    } else if (bgVar15 != null && bgVar15.a.a == 2) {
                                        be beVar3 = bgVar15.f;
                                        bgVar14.f = bcVar2.e(bgVar14);
                                        bgVar16.f = bcVar2.e(bgVar16);
                                        int iA3 = (int) (beVar3.d + bgVar14.a() + 0.5f);
                                        int iH4 = bhVar10.h() + iA3;
                                        bcVar2.h(bgVar14.f, iA3);
                                        bcVar2.h(bgVar16.f, iH4);
                                        i14 = 2;
                                        bhVar10.a = 2;
                                        bhVar10.l(iA3, iH4);
                                    } else if (bgVar17 != null && bgVar17.a.a == 2) {
                                        be beVar4 = bgVar17.f;
                                        bgVar14.f = bcVar2.e(bgVar14);
                                        bgVar16.f = bcVar2.e(bgVar16);
                                        int iA4 = (int) ((beVar4.d - bgVar16.a()) + 0.5f);
                                        int iH5 = iA4 - bhVar10.h();
                                        bcVar2.h(bgVar14.f, iH5);
                                        bcVar2.h(bgVar16.f, iA4);
                                        bhVar10.a = 2;
                                        bhVar10.l(iH5, iA4);
                                    } else if (bgVar15 == null && bgVar17 == null) {
                                        if (bhVar10 instanceof bj) {
                                            bj bjVar = (bj) bhVar10;
                                            if (bjVar.ai == 1) {
                                                bgVar14.f = bcVar2.e(bgVar14);
                                                bgVar16.f = bcVar2.e(bgVar16);
                                                int i22 = bjVar.ag;
                                                if (i22 != -1) {
                                                    f3 = i22;
                                                } else {
                                                    f3 = bjVar.ah != -1 ? biVar.h() - r10 : bjVar.af * biVar.h();
                                                }
                                                int i23 = (int) (f3 + 0.5f);
                                                bcVar2.h(bgVar14.f, i23);
                                                bcVar2.h(bgVar16.f, i23);
                                                bhVar10.a = 2;
                                                bhVar10.b = 2;
                                                bhVar10.l(i23, i23);
                                                bhVar10.p(0, biVar.d());
                                            }
                                        } else {
                                            bgVar14.f = bcVar2.e(bgVar14);
                                            bgVar16.f = bcVar2.e(bgVar16);
                                            int i24 = bhVar10.w;
                                            int iH6 = bhVar10.h() + i24;
                                            bcVar2.h(bgVar14.f, i24);
                                            bcVar2.h(bgVar16.f, iH6);
                                            i3 = 2;
                                            bhVar10.a = 2;
                                        }
                                    }
                                } else {
                                    int iA5 = bgVar14.a();
                                    int iH7 = bhVar10.h() + iA5;
                                    bgVar14.f = bcVar2.e(bgVar14);
                                    bg bgVar18 = bhVar10.k;
                                    bgVar18.f = bcVar2.e(bgVar18);
                                    bcVar2.h(bgVar14.f, iA5);
                                    bcVar2.h(bgVar18.f, iH7);
                                    bhVar10.a = 2;
                                    bhVar10.l(iA5, iH7);
                                }
                            } else if (bgVar15.a == biVar && bgVar5.a == biVar) {
                                int iA6 = bgVar14.a();
                                int iA7 = bgVar4.a();
                                if (biVar.ad == i12) {
                                    iH = biVar.h() - iA7;
                                } else {
                                    iA6 += (int) (((((biVar.h() - iA6) - iA7) - bhVar10.h()) * bhVar10.H) + 0.5f);
                                    iH = iA6 + bhVar10.h();
                                }
                                bgVar14.f = bcVar2.e(bgVar14);
                                bgVar4.f = bcVar2.e(bgVar4);
                                bcVar2.h(bgVar14.f, iA6);
                                bcVar2.h(bgVar4.f, iH);
                                bhVar10.a = 2;
                                bhVar10.l(iA6, iH);
                            } else {
                                bhVar10.a = 1;
                            }
                            i3 = 2;
                        } else {
                            bg bgVar19 = bhVar10.i;
                            bgVar19.f = bcVar2.e(bgVar19);
                            bg bgVar20 = bhVar10.k;
                            bgVar20.f = bcVar2.e(bgVar20);
                            int i25 = bgVar19.c;
                            int iH8 = biVar.h() - bgVar20.c;
                            bcVar2.h(bgVar19.f, i25);
                            bcVar2.h(bgVar20.f, iH8);
                            bhVar10.l(i25, iH8);
                            bhVar10.a = i14;
                        }
                        i3 = i14;
                    }
                    if (bhVar10.b != -1) {
                        i4 = i18;
                    } else {
                        int i26 = biVar.ae;
                        if (i26 == i3 || (i5 = bhVar10.ae) == 3) {
                            bhVar10.b = 1;
                        } else if (i26 == i3 || i5 != 4) {
                            bg bgVar21 = bhVar10.j;
                            bg bgVar22 = bgVar21.b;
                            if (bgVar22 == null || (bgVar3 = (bgVar2 = bhVar10.l).b) == null) {
                                if (bgVar22 == null || bgVar22.a != biVar) {
                                    bg bgVar23 = bhVar10.l;
                                    bg bgVar24 = bgVar23.b;
                                    if (bgVar24 != null && bgVar24.a == biVar) {
                                        bgVar21.f = bcVar2.e(bgVar21);
                                        bgVar23.f = bcVar2.e(bgVar23);
                                        int iD2 = biVar.d() - bgVar23.a();
                                        int iD3 = iD2 - bhVar10.d();
                                        bcVar2.h(bgVar21.f, iD3);
                                        bcVar2.h(bgVar23.f, iD2);
                                        if (bhVar10.C > 0 || bhVar10.K == 8) {
                                            bg bgVar25 = bhVar10.m;
                                            bgVar25.f = bcVar2.e(bgVar25);
                                            bcVar2.h(bgVar25.f, bhVar10.C + iD3);
                                        }
                                        bhVar10.b = 2;
                                        bhVar10.p(iD3, iD2);
                                    } else if (bgVar22 != null && bgVar22.a.b == 2) {
                                        be beVar5 = bgVar22.f;
                                        bgVar21.f = bcVar2.e(bgVar21);
                                        bgVar23.f = bcVar2.e(bgVar23);
                                        int iA8 = (int) (beVar5.d + bgVar21.a() + 0.5f);
                                        int iD4 = bhVar10.d() + iA8;
                                        bcVar2.h(bgVar21.f, iA8);
                                        bcVar2.h(bgVar23.f, iD4);
                                        if (bhVar10.C > 0 || bhVar10.K == 8) {
                                            bg bgVar26 = bhVar10.m;
                                            bgVar26.f = bcVar2.e(bgVar26);
                                            bcVar2.h(bgVar26.f, bhVar10.C + iA8);
                                        }
                                        bhVar10.b = 2;
                                        bhVar10.p(iA8, iD4);
                                    } else if (bgVar24 == null || bgVar24.a.b != 2) {
                                        bg bgVar27 = bhVar10.m;
                                        bg bgVar28 = bgVar27.b;
                                        i4 = i18;
                                        if (bgVar28 != null) {
                                            bgVar = bgVar22;
                                            if (bgVar28.a.b == 2) {
                                                be beVar6 = bgVar28.f;
                                                bgVar21.f = bcVar2.e(bgVar21);
                                                bgVar23.f = bcVar2.e(bgVar23);
                                                int i27 = (int) ((beVar6.d - bhVar10.C) + 0.5f);
                                                int iD5 = bhVar10.d() + i27;
                                                bcVar2.h(bgVar21.f, i27);
                                                bcVar2.h(bgVar23.f, iD5);
                                                bgVar27.f = bcVar2.e(bgVar27);
                                                bcVar2.h(bgVar27.f, bhVar10.C + i27);
                                                bhVar10.b = 2;
                                                bhVar10.p(i27, iD5);
                                            }
                                        } else {
                                            bgVar = bgVar22;
                                        }
                                        if (bgVar28 == null && bgVar == null && bgVar24 == null) {
                                            if (bhVar10 instanceof bj) {
                                                bj bjVar2 = (bj) bhVar10;
                                                if (bjVar2.ai == 0) {
                                                    bgVar21.f = bcVar2.e(bgVar21);
                                                    bgVar23.f = bcVar2.e(bgVar23);
                                                    int i28 = bjVar2.ag;
                                                    if (i28 != -1) {
                                                        f2 = i28;
                                                    } else {
                                                        f2 = bjVar2.ah != -1 ? biVar.d() - r7 : bjVar2.af * biVar.d();
                                                    }
                                                    int i29 = (int) (f2 + 0.5f);
                                                    bcVar2.h(bgVar21.f, i29);
                                                    bcVar2.h(bgVar23.f, i29);
                                                    bhVar10.b = 2;
                                                    bhVar10.a = 2;
                                                    bhVar10.p(i29, i29);
                                                    bhVar10.l(0, biVar.h());
                                                }
                                            } else {
                                                bgVar21.f = bcVar2.e(bgVar21);
                                                bgVar23.f = bcVar2.e(bgVar23);
                                                int i30 = bhVar10.x;
                                                int iD6 = bhVar10.d() + i30;
                                                bcVar2.h(bgVar21.f, i30);
                                                bcVar2.h(bgVar23.f, iD6);
                                                if (bhVar10.C > 0 || bhVar10.K == 8) {
                                                    bgVar27.f = bcVar2.e(bgVar27);
                                                    bcVar2.h(bgVar27.f, i30 + bhVar10.C);
                                                }
                                                bhVar10.b = 2;
                                            }
                                        }
                                    } else {
                                        be beVar7 = bgVar24.f;
                                        bgVar21.f = bcVar2.e(bgVar21);
                                        bgVar23.f = bcVar2.e(bgVar23);
                                        int iA9 = (int) ((beVar7.d - bgVar23.a()) + 0.5f);
                                        int iD7 = iA9 - bhVar10.d();
                                        bcVar2.h(bgVar21.f, iD7);
                                        bcVar2.h(bgVar23.f, iA9);
                                        if (bhVar10.C > 0 || bhVar10.K == 8) {
                                            bg bgVar29 = bhVar10.m;
                                            bgVar29.f = bcVar2.e(bgVar29);
                                            bcVar2.h(bgVar29.f, bhVar10.C + iD7);
                                        }
                                        bhVar10.b = 2;
                                        bhVar10.p(iD7, iA9);
                                    }
                                } else {
                                    int iA10 = bgVar21.a();
                                    int iD8 = bhVar10.d() + iA10;
                                    bgVar21.f = bcVar2.e(bgVar21);
                                    bg bgVar30 = bhVar10.l;
                                    bgVar30.f = bcVar2.e(bgVar30);
                                    bcVar2.h(bgVar21.f, iA10);
                                    bcVar2.h(bgVar30.f, iD8);
                                    if (bhVar10.C > 0 || bhVar10.K == 8) {
                                        bg bgVar31 = bhVar10.m;
                                        bgVar31.f = bcVar2.e(bgVar31);
                                        bcVar2.h(bgVar31.f, bhVar10.C + iA10);
                                    }
                                    bhVar10.b = 2;
                                    bhVar10.p(iA10, iD8);
                                }
                            } else if (bgVar22.a == biVar && bgVar3.a == biVar) {
                                int iA11 = bgVar21.a();
                                int iA12 = bgVar2.a();
                                if (biVar.ae == 3) {
                                    iD = bhVar10.d();
                                } else {
                                    float fD = iA11 + ((((biVar.d() - iA11) - iA12) - bhVar10.d()) * bhVar10.I) + 0.5f;
                                    iD = bhVar10.d();
                                    iA11 = (int) fD;
                                }
                                int i31 = iD + iA11;
                                bgVar21.f = bcVar2.e(bgVar21);
                                bgVar2.f = bcVar2.e(bgVar2);
                                bcVar2.h(bgVar21.f, iA11);
                                bcVar2.h(bgVar2.f, i31);
                                if (bhVar10.C > 0 || bhVar10.K == 8) {
                                    bg bgVar32 = bhVar10.m;
                                    bgVar32.f = bcVar2.e(bgVar32);
                                    bcVar2.h(bgVar32.f, bhVar10.C + iA11);
                                }
                                bhVar10.b = 2;
                                bhVar10.p(iA11, i31);
                            } else {
                                bhVar10.b = 1;
                            }
                        } else {
                            bg bgVar33 = bhVar10.j;
                            bgVar33.f = bcVar2.e(bgVar33);
                            bg bgVar34 = bhVar10.l;
                            bgVar34.f = bcVar2.e(bgVar34);
                            int i32 = bgVar33.c;
                            int iD9 = biVar.d() - bgVar34.c;
                            bcVar2.h(bgVar33.f, i32);
                            bcVar2.h(bgVar34.f, iD9);
                            if (bhVar10.C > 0 || bhVar10.K == 8) {
                                bg bgVar35 = bhVar10.m;
                                bgVar35.f = bcVar2.e(bgVar35);
                                bcVar2.h(bgVar35.f, bhVar10.C + i32);
                            }
                            bhVar10.p(i32, iD9);
                            bhVar10.b = 2;
                        }
                        i4 = i18;
                    }
                    if (bhVar10.b == -1) {
                        i20++;
                    }
                    if (bhVar10.a == -1) {
                        i19++;
                    }
                    i18 = i4 + 1;
                    i11 = 4;
                    i = -1;
                    i12 = 3;
                    i13 = 1;
                    i14 = 2;
                }
                if (i20 == 0) {
                    if (i19 != 0) {
                        i2 = 0;
                    }
                    i17 = i19;
                    i16 = i20;
                    i11 = 4;
                    i = -1;
                    i12 = 3;
                    i13 = 1;
                    i14 = 2;
                } else {
                    i2 = i20;
                }
                z3 = i16 == i2 && i17 == i19;
                i17 = i19;
                i16 = i20;
                i11 = 4;
                i = -1;
                i12 = 3;
                i13 = 1;
                i14 = 2;
            }
            f = 0.5f;
            int i33 = 0;
            int i34 = 0;
            for (int i35 = 0; i35 < size2; i35++) {
                bh bhVar11 = (bh) arrayList.get(i35);
                int i36 = bhVar11.a;
                if (i36 == 1 || i36 == -1) {
                    i33++;
                }
                int i37 = bhVar11.b;
                if (i37 == 1 || i37 == -1) {
                    i34++;
                }
            }
            if (i33 == 0 && i34 == 0) {
                return false;
            }
            i13 = 0;
        } else {
            f = 0.5f;
        }
        for (int i38 = 0; i38 < size; i38++) {
            bh bhVar12 = (bh) arrayList.get(i38);
            if (bhVar12 instanceof bi) {
                int i39 = bhVar12.ad;
                int i40 = bhVar12.ae;
                if (i39 == 2) {
                    bhVar12.w(1);
                    i39 = 2;
                }
                if (i40 == 2) {
                    bhVar12.x(1);
                    i40 = 2;
                }
                bhVar12.y(bcVar2);
                if (i39 == 2) {
                    bhVar12.w(2);
                }
                if (i40 == 2) {
                    bhVar12.x(2);
                }
            } else {
                int i41 = 2;
                if (i13 == 0) {
                    bhVar12.y(bcVar2);
                } else {
                    if (biVar.ad != 2) {
                        if (bhVar12.ad == 4) {
                            bg bgVar36 = bhVar12.i;
                            bgVar36.f = bcVar2.e(bgVar36);
                            bg bgVar37 = bhVar12.k;
                            bgVar37.f = bcVar2.e(bgVar37);
                            int i42 = bgVar36.c;
                            int iH9 = biVar.h() - bgVar37.c;
                            bcVar2.h(bgVar36.f, i42);
                            bcVar2.h(bgVar37.f, iH9);
                            bhVar12.l(i42, iH9);
                            i41 = 2;
                            bhVar12.a = 2;
                        } else {
                            i41 = 2;
                        }
                    }
                    if (biVar.ae != i41) {
                        if (bhVar12.ae == 4) {
                            bg bgVar38 = bhVar12.j;
                            bgVar38.f = bcVar2.e(bgVar38);
                            bg bgVar39 = bhVar12.l;
                            bgVar39.f = bcVar2.e(bgVar39);
                            int i43 = bgVar38.c;
                            int iD10 = biVar.d() - bgVar39.c;
                            bcVar2.h(bgVar38.f, i43);
                            bcVar2.h(bgVar39.f, iD10);
                            if (bhVar12.C > 0 || bhVar12.K == 8) {
                                bg bgVar40 = bhVar12.m;
                                bgVar40.f = bcVar2.e(bgVar40);
                                bcVar2.h(bgVar40.f, bhVar12.C + i43);
                            }
                            bhVar12.p(i43, iD10);
                            bhVar12.b = 2;
                        }
                    }
                    bhVar12.y(bcVar2);
                }
            }
        }
        if (biVar.an > 0) {
            H(bcVar);
        }
        if (biVar.ao <= 0) {
            return true;
        }
        int i44 = 0;
        ?? r0 = biVar;
        while (i44 < r0.ao) {
            ?? r3 = r0.aq[i44];
            bh[] bhVarArr = r0.at;
            boolean[] zArr = r0.as;
            int iG = r0.G(bcVar2, bhVarArr, r3, 1, zArr);
            bi biVar2 = r0;
            bc bcVar3 = bcVar2;
            bi biVar3 = r3;
            bh bhVar13 = bhVarArr[2];
            if (bhVar13 != null) {
                if (zArr[1]) {
                    int iC = biVar3.c();
                    while (bhVar13 != null) {
                        bg bgVar41 = bhVar13.j;
                        bcVar3.h(bgVar41.f, iC);
                        bh bhVar14 = bhVar13.ac;
                        iC += bgVar41.a() + bhVar13.d() + bhVar13.l.a();
                        bhVar13 = bhVar14;
                    }
                } else {
                    int i45 = biVar3.W;
                    boolean z4 = i45 == 0;
                    boolean z5 = i45 == 2;
                    int i46 = biVar2.ae;
                    int i47 = biVar2.ai;
                    if (i47 != 2) {
                        f4 = 0.0f;
                        if (i47 == 8) {
                        }
                        if (iG != 0 || z5) {
                            i7 = i44;
                            bhVar = bhVar13;
                            z = false;
                            bhVar2 = null;
                            bhVar3 = null;
                            while (bhVar != null) {
                                bh bhVar15 = bhVar.ac;
                                if (bhVar15 == null) {
                                    bhVar2 = bhVarArr[1];
                                    z = true;
                                }
                                if (z5) {
                                    bg bgVar42 = bhVar.j;
                                    int iA13 = bgVar42.a();
                                    if (bhVar3 != null) {
                                        iA13 += bhVar3.l.a();
                                    }
                                    int i48 = bhVar13 != bhVar ? 3 : 1;
                                    bg bgVar43 = bgVar42.b;
                                    if (bgVar43 != null) {
                                        beVar2 = bgVar42.f;
                                        beVar = bgVar43.f;
                                    } else {
                                        bg bgVar44 = bhVar.m;
                                        bg bgVar45 = bgVar44.b;
                                        if (bgVar45 != null) {
                                            be beVar8 = bgVar44.f;
                                            be beVar9 = bgVar45.f;
                                            iA13 -= bgVar42.a();
                                            beVar2 = beVar8;
                                            beVar = beVar9;
                                        } else {
                                            beVar = null;
                                            beVar2 = null;
                                        }
                                    }
                                    if (beVar2 != null && beVar != null) {
                                        bcVar3.i(beVar2, beVar, iA13, i48);
                                    }
                                    if (bhVar.ae == 3) {
                                        bg bgVar46 = bhVar.l;
                                        if (bhVar.d == 1) {
                                            bcVar3.n(bgVar46.f, bgVar42.f, Math.max(bhVar.g, bhVar.d()), 3);
                                        } else {
                                            bcVar3.i(bgVar42.f, bgVar42.b.f, bgVar42.c, 3);
                                            bcVar3.j(bgVar46.f, bgVar42.f, bhVar.g, 3);
                                        }
                                    }
                                } else {
                                    if (z4 || !z) {
                                        if (z4 && !z && bhVar3 == null) {
                                            bg bgVar47 = bhVar.j;
                                            if (bgVar47.b == null) {
                                                bcVar3.h(bgVar47.f, bhVar.c());
                                            } else {
                                                bcVar3.n(bgVar47.f, biVar3.j.b.f, bgVar47.a(), 5);
                                            }
                                        } else {
                                            bg bgVar48 = bhVar.j;
                                            bg bgVar49 = bhVar.l;
                                            bhVar4 = bhVar3;
                                            int iA14 = bgVar48.a();
                                            int iA15 = bgVar49.a();
                                            boolean z6 = z;
                                            bcVar3.i(bgVar48.f, bgVar48.b.f, iA14, 1);
                                            bcVar3.j(bgVar49.f, bgVar49.b.f, -iA15, 1);
                                            bg bgVar50 = bgVar48.b;
                                            be beVar10 = bgVar50 == null ? bgVar50.f : null;
                                            if (bhVar4 == null) {
                                                bg bgVar51 = biVar3.j.b;
                                                beVar10 = bgVar51 != null ? bgVar51.f : null;
                                            }
                                            if (bhVar15 != null) {
                                                bg bgVar52 = bhVar2.l.b;
                                                bhVar5 = bgVar52 != null ? bgVar52.a : null;
                                            } else {
                                                bhVar5 = bhVar15;
                                            }
                                            if (bhVar5 == null) {
                                                be beVar11 = bhVar5.j.f;
                                                if (z6) {
                                                    bg bgVar53 = bhVar2.l.b;
                                                    beVar11 = bgVar53 != null ? bgVar53.f : null;
                                                }
                                                if (beVar10 == null || beVar11 == null) {
                                                    bhVar6 = bhVar2;
                                                    bhVar7 = bhVar;
                                                    z2 = z6;
                                                } else {
                                                    bhVar6 = bhVar2;
                                                    bhVar7 = bhVar;
                                                    z2 = z6;
                                                    bcVar3.m(bgVar48.f, beVar10, iA14, 0.5f, beVar11, bgVar49.f, iA15);
                                                }
                                                bhVar15 = bhVar5;
                                            }
                                        }
                                    } else if (bhVar3 != null) {
                                        bg bgVar54 = bhVar.l;
                                        if (bgVar54.b == null) {
                                            bcVar3.h(bgVar54.f, bhVar.c() + bhVar.z);
                                        } else {
                                            bcVar3.n(bgVar54.f, bhVar2.l.b.f, -bgVar54.a(), 5);
                                        }
                                    } else {
                                        bhVar3 = null;
                                        if (z4) {
                                        }
                                        bg bgVar482 = bhVar.j;
                                        bg bgVar492 = bhVar.l;
                                        bhVar4 = bhVar3;
                                        int iA142 = bgVar482.a();
                                        int iA152 = bgVar492.a();
                                        boolean z62 = z;
                                        bcVar3.i(bgVar482.f, bgVar482.b.f, iA142, 1);
                                        bcVar3.j(bgVar492.f, bgVar492.b.f, -iA152, 1);
                                        bg bgVar502 = bgVar482.b;
                                        if (bgVar502 == null) {
                                        }
                                        if (bhVar4 == null) {
                                        }
                                        if (bhVar15 != null) {
                                        }
                                        if (bhVar5 == null) {
                                        }
                                    }
                                    if (true != z2) {
                                        bhVar15 = null;
                                    }
                                    z = z2;
                                    bhVar2 = bhVar6;
                                    bhVar3 = bhVar7;
                                    bhVar = bhVar15;
                                }
                                bhVar6 = bhVar2;
                                bhVar7 = bhVar;
                                z2 = z;
                                if (true != z2) {
                                }
                                z = z2;
                                bhVar2 = bhVar6;
                                bhVar3 = bhVar7;
                                bhVar = bhVar15;
                            }
                            if (!z5) {
                                bg bgVar55 = bhVar13.j;
                                bg bgVar56 = bhVar2.l;
                                int iA16 = bgVar55.a();
                                int iA17 = bgVar56.a();
                                bg bgVar57 = biVar3.j.b;
                                be beVar12 = bgVar57 != null ? bgVar57.f : null;
                                bg bgVar58 = bgVar56.b;
                                be beVar13 = bgVar58 != null ? bgVar58.f : null;
                                if (beVar12 != null && beVar13 != null) {
                                    bcVar3.j(bgVar56.f, beVar13, -iA17, 1);
                                    bcVar3.m(bgVar55.f, beVar12, iA16, biVar3.I, beVar13, bgVar56.f, iA17);
                                }
                            }
                        } else {
                            float f7 = f4;
                            bh bhVar16 = null;
                            while (bhVar13 != null) {
                                if (bhVar13.ae != 3) {
                                    bg bgVar59 = bhVar13.j;
                                    int iA18 = bgVar59.a();
                                    if (bhVar16 != null) {
                                        iA18 += bhVar16.l.a();
                                    }
                                    bg bgVar60 = bgVar59.b;
                                    bcVar3.i(bgVar59.f, bgVar60.f, iA18, bgVar60.a.ae == 3 ? 2 : 3);
                                    bg bgVar61 = bhVar13.l;
                                    int iA19 = bgVar61.a();
                                    bg bgVar62 = bgVar61.b.a.j;
                                    bg bgVar63 = bgVar62.b;
                                    if (bgVar63 != null && bgVar63.a == bhVar13) {
                                        iA19 += bgVar62.a();
                                    }
                                    bg bgVar64 = bgVar61.b;
                                    bcVar3.j(bgVar61.f, bgVar64.f, -iA19, bgVar64.a.ae == 3 ? 2 : 3);
                                } else {
                                    f7 += bhVar13.aa;
                                    bg bgVar65 = bhVar13.l;
                                    if (bgVar65.b != null) {
                                        iA2 = bgVar65.a();
                                        if (bhVar13 != bhVarArr[3]) {
                                            iA2 += bgVar65.b.a.j.a();
                                        }
                                    } else {
                                        iA2 = 0;
                                    }
                                    bcVar3.i(bgVar65.f, bhVar13.j.f, 0, 1);
                                    bcVar3.j(bgVar65.f, bgVar65.b.f, -iA2, 1);
                                }
                                bhVar16 = bhVar13;
                                bhVar13 = bhVar13.ac;
                            }
                            boolean z7 = false;
                            if (iG == 1) {
                                bh bhVar17 = biVar2.ap[0];
                                bg bgVar66 = bhVar17.j;
                                int iA20 = bgVar66.a();
                                bg bgVar67 = bgVar66.b;
                                if (bgVar67 != null) {
                                    iA20 += bgVar67.a();
                                }
                                bg bgVar68 = bhVar17.l;
                                int iA21 = bgVar68.a();
                                bg bgVar69 = bgVar68.b;
                                if (bgVar69 != null) {
                                    iA21 += bgVar69.a();
                                }
                                bg bgVar70 = biVar3.l;
                                be beVar14 = bgVar70.b.f;
                                if (bhVar17 == bhVarArr[3]) {
                                    i9 = 1;
                                    beVar14 = bhVarArr[1].l.b.f;
                                } else {
                                    i9 = 1;
                                }
                                int i49 = -iA21;
                                if (bhVar17.d == i9) {
                                    bg bgVar71 = biVar3.j;
                                    bcVar3.i(bgVar71.f, bgVar71.b.f, iA20, i9);
                                    bcVar3.j(bgVar70.f, beVar14, i49, i9);
                                    bcVar3.n(bgVar70.f, bgVar71.f, biVar3.d(), 2);
                                } else {
                                    bcVar3.n(bgVar66.f, bgVar66.b.f, iA20, i9);
                                    bcVar3.n(bgVar68.f, beVar14, i49, i9);
                                }
                                i7 = i44;
                            } else {
                                int i50 = 0;
                                while (true) {
                                    int i51 = iG - 1;
                                    if (i50 >= i51) {
                                        break;
                                    }
                                    bh[] bhVarArr2 = biVar2.ap;
                                    bh bhVar18 = bhVarArr2[i50];
                                    i50++;
                                    bh bhVar19 = bhVarArr2[i50];
                                    bg bgVar72 = bhVar18.j;
                                    be beVar15 = bgVar72.f;
                                    bg bgVar73 = bhVar18.l;
                                    be beVar16 = bgVar73.f;
                                    bg bgVar74 = bhVar19.j;
                                    be beVar17 = bgVar74.f;
                                    int i52 = iG;
                                    bg bgVar75 = bhVar19.l;
                                    int i53 = i44;
                                    be beVar18 = bgVar75.f;
                                    if (bhVar19 == bhVarArr[3]) {
                                        beVar18 = bhVarArr[1].l.f;
                                    }
                                    int iA22 = bgVar72.a();
                                    bg bgVar76 = bgVar72.b;
                                    bcVar3.i(beVar15, bgVar72.b.f, (bgVar76 == null || (bgVar13 = (bgVar12 = bgVar76.a.l).b) == null || bgVar13.a != bhVar18) ? iA22 : iA22 + bgVar12.a(), 2);
                                    int iA23 = bgVar73.a();
                                    if (bgVar73.b != null && (bhVar8 = bhVar18.ac) != null) {
                                        bg bgVar77 = bhVar8.j;
                                        iA23 += bgVar77.b != null ? bgVar77.a() : 0;
                                    }
                                    bcVar3.j(beVar16, bgVar73.b.f, -iA23, 2);
                                    if (i50 == i51) {
                                        int iA24 = bgVar74.a();
                                        bg bgVar78 = bgVar74.b;
                                        if (bgVar78 != null && (bgVar11 = (bgVar10 = bgVar78.a.l).b) != null && bgVar11.a == bhVar19) {
                                            iA24 += bgVar10.a();
                                        }
                                        bcVar3.i(beVar17, bgVar74.b.f, iA24, 2);
                                        bg bgVar79 = bhVar19 == bhVarArr[3] ? bhVarArr[1].l : bgVar75;
                                        int iA25 = bgVar79.a();
                                        bg bgVar80 = bgVar79.b;
                                        if (bgVar80 != null && (bgVar9 = (bgVar8 = bgVar80.a.j).b) != null && bgVar9.a == bhVar19) {
                                            iA25 += bgVar8.a();
                                        }
                                        i8 = 2;
                                        bcVar3.j(beVar18, bgVar79.b.f, -iA25, 2);
                                    } else {
                                        i8 = 2;
                                    }
                                    int i54 = biVar3.h;
                                    if (i54 > 0) {
                                        bcVar3.j(beVar16, beVar15, i54, i8);
                                    }
                                    az azVarA = bcVar3.a();
                                    azVarA.f(bhVar18.aa, f7, bhVar19.aa, beVar15, bgVar72.a(), beVar16, bgVar73.a(), beVar17, bgVar74.a(), beVar18, bgVar75.a());
                                    bcVar3.g(azVarA);
                                    biVar2 = this;
                                    iG = i52;
                                    i44 = i53;
                                    z7 = false;
                                }
                                i7 = i44;
                            }
                        }
                    } else {
                        f4 = 0.0f;
                    }
                    if (zArr[0] && biVar3.Y && !z5 && i46 != 2 && i45 == 0) {
                        bi biVar4 = biVar3;
                        float f8 = f4;
                        int iA26 = 0;
                        bi biVar5 = null;
                        int i55 = 0;
                        while (biVar4 != null) {
                            if (biVar4.K != 8) {
                                i55++;
                                if (biVar4.ae != 3) {
                                    int iD11 = iA26 + biVar4.d();
                                    bg bgVar81 = biVar4.j;
                                    int iA27 = iD11 + (bgVar81.b != null ? bgVar81.a() : 0);
                                    bg bgVar82 = biVar4.l;
                                    iA26 = iA27 + (bgVar82.b != null ? bgVar82.a() : 0);
                                } else {
                                    f8 += biVar4.aa;
                                }
                            }
                            bg bgVar83 = biVar4.l.b;
                            bi biVar6 = bgVar83 != null ? bgVar83.a : null;
                            if (biVar6 != null && ((bgVar7 = biVar6.j.b) == null || bgVar7.a != biVar4)) {
                                biVar6 = null;
                            }
                            bi biVar7 = biVar4;
                            biVar4 = biVar6;
                            biVar5 = biVar7;
                        }
                        int i56 = i55 + 1;
                        if (biVar5 != null) {
                            bg bgVar84 = biVar5.l.b;
                            iA = (bgVar84 == null || bgVar84.a != biVar2) ? bgVar84 != null ? bgVar84.a.w : 0 : biVar2.a();
                        } else {
                            iA = 0;
                        }
                        float f9 = i56;
                        float f10 = iA - iA26;
                        if (iG == 0) {
                            f6 = f10 / f9;
                            f5 = f6;
                        } else {
                            f5 = f10 / iG;
                            f6 = f4;
                        }
                        while (biVar3 != null) {
                            bg bgVar85 = biVar3.j;
                            int iA28 = bgVar85.b != null ? bgVar85.a() : 0;
                            bg bgVar86 = biVar3.l;
                            int iA29 = bgVar86.b != null ? bgVar86.a() : 0;
                            if (biVar3.K != 8) {
                                float f11 = iA29;
                                float f12 = iA28;
                                float f13 = f6 + f12;
                                bcVar3.h(bgVar85.f, (int) (f13 + f));
                                float fD2 = f13 + (biVar3.ae == 3 ? (f8 == f4 ? f5 - f12 : ((biVar3.aa * f10) / f8) - f12) - f11 : biVar3.d());
                                bcVar3.h(bgVar86.f, (int) (fD2 + f));
                                if (iG == 0) {
                                    fD2 += f5;
                                }
                                f6 = fD2 + f11;
                            } else {
                                int i57 = (int) ((f6 - (f5 / 2.0f)) + f);
                                bcVar3.h(bgVar85.f, i57);
                                bcVar3.h(bgVar86.f, i57);
                            }
                            bg bgVar87 = bgVar86.b;
                            bi biVar8 = bgVar87 != null ? bgVar87.a : null;
                            biVar3 = (biVar8 == null || (bgVar6 = biVar8.j.b) == null || bgVar6.a == biVar3) ? biVar8 : null;
                            if (biVar3 == biVar2) {
                                biVar3 = null;
                            }
                        }
                    } else {
                        if (iG != 0) {
                            i7 = i44;
                            bhVar = bhVar13;
                            z = false;
                            bhVar2 = null;
                            bhVar3 = null;
                        } else {
                            i7 = i44;
                            bhVar = bhVar13;
                            z = false;
                            bhVar2 = null;
                            bhVar3 = null;
                        }
                        while (bhVar != null) {
                        }
                        if (!z5) {
                        }
                    }
                }
                i7 = i44;
            } else {
                i7 = i44;
            }
            i44 = i7 + 1;
            r0 = this;
            bcVar2 = bcVar;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bm, defpackage.bh
    public final void i() {
        this.af.l();
        super.i();
    }
}
