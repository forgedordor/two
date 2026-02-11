package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ksc extends ksg {
    public krz[] aJ;
    public int a = -1;
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public int f = -1;
    public float g = 0.5f;
    public float h = 0.5f;
    public float i = 0.5f;
    public float j = 0.5f;
    public float k = 0.5f;
    public float aB = 0.5f;
    public int aC = 0;
    public int aD = 0;
    public int aE = 2;
    public int aF = 2;
    public int aG = 0;
    public int aH = -1;
    public int aI = 0;
    private final ArrayList aY = new ArrayList();
    private krz[] aZ = null;
    private krz[] ba = null;
    private int[] bb = null;
    public int aK = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.krz
    public final void a(kqe kqeVar, boolean z) {
        krz krzVar;
        float f;
        int i;
        super.a(kqeVar, z);
        krz krzVar2 = this.ae;
        boolean z2 = krzVar2 != null && ((ksa) krzVar2).e;
        int i2 = this.aG;
        if (i2 == 0) {
            ArrayList arrayList = this.aY;
            if (arrayList.size() > 0) {
                ((ksb) arrayList.get(0)).d(z2, 0, true);
            }
        } else if (i2 == 1) {
            ArrayList arrayList2 = this.aY;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                ((ksb) arrayList2.get(i3)).d(z2, i3, i3 == size + (-1));
                i3++;
            }
        } else if (i2 != 2) {
            if (i2 == 3) {
                ArrayList arrayList3 = this.aY;
                int size2 = arrayList3.size();
                int i4 = 0;
                while (i4 < size2) {
                    ((ksb) arrayList3.get(i4)).d(z2, i4, i4 == size2 + (-1));
                    i4++;
                }
            }
        } else if (this.bb != null && this.ba != null && this.aZ != null) {
            for (int i5 = 0; i5 < this.aK; i5++) {
                this.aJ[i5].v();
            }
            int[] iArr = this.bb;
            int i6 = iArr[0];
            int i7 = iArr[1];
            float f2 = this.g;
            krz krzVar3 = null;
            int i8 = 0;
            while (i8 < i6) {
                if (z2) {
                    i = (i6 - i8) - 1;
                    f = 1.0f - this.g;
                } else {
                    f = f2;
                    i = i8;
                }
                krz krzVar4 = this.ba[i];
                if (krzVar4 != null && krzVar4.ar != 8) {
                    if (i8 == 0) {
                        krzVar4.q(krzVar4.T, this.T, this.aR);
                        krzVar4.at = this.a;
                        krzVar4.ao = f;
                        i8 = 0;
                    }
                    if (i8 == i6 - 1) {
                        krzVar4.q(krzVar4.V, this.V, this.aS);
                    }
                    if (i8 > 0 && krzVar3 != null) {
                        kry kryVar = krzVar4.T;
                        int i9 = this.aC;
                        kry kryVar2 = krzVar3.V;
                        krzVar4.q(kryVar, kryVar2, i9);
                        krzVar3.q(kryVar2, kryVar, 0);
                    }
                    krzVar3 = krzVar4;
                }
                i8++;
                f2 = f;
            }
            int i10 = 0;
            while (i10 < i7) {
                krz krzVar5 = this.aZ[i10];
                if (krzVar5 != null && krzVar5.ar != 8) {
                    if (i10 == 0) {
                        krzVar5.q(krzVar5.U, this.U, this.aN);
                        krzVar5.au = this.b;
                        krzVar5.ap = this.h;
                        i10 = 0;
                    }
                    if (i10 == i7 - 1) {
                        krzVar5.q(krzVar5.W, this.W, this.aO);
                    }
                    if (i10 > 0 && krzVar3 != null) {
                        kry kryVar3 = krzVar5.U;
                        int i11 = this.aD;
                        kry kryVar4 = krzVar3.W;
                        krzVar5.q(kryVar3, kryVar4, i11);
                        krzVar3.q(kryVar4, kryVar3, 0);
                    }
                    krzVar3 = krzVar5;
                }
                i10++;
            }
            for (int i12 = 0; i12 < i6; i12++) {
                for (int i13 = 0; i13 < i7; i13++) {
                    int i14 = (i13 * i6) + i12;
                    if (this.aI == 1) {
                        i14 = (i12 * i7) + i13;
                    }
                    krz[] krzVarArr = this.aJ;
                    if (i14 < krzVarArr.length && (krzVar = krzVarArr[i14]) != null && krzVar.ar != 8) {
                        krz krzVar6 = this.ba[i12];
                        krz krzVar7 = this.aZ[i13];
                        if (krzVar != krzVar6) {
                            krzVar.q(krzVar.T, krzVar6.T, 0);
                            krzVar.q(krzVar.V, krzVar6.V, 0);
                        }
                        if (krzVar != krzVar7) {
                            krzVar.q(krzVar.U, krzVar7.U, 0);
                            krzVar.q(krzVar.W, krzVar7.W, 0);
                        }
                    }
                }
            }
        }
        this.aT = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int ae(krz krzVar, int i) {
        krz krzVar2;
        if (krzVar == null) {
            return 0;
        }
        if (krzVar.X() == 3) {
            int i2 = krzVar.C;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (krzVar.H * i);
                if (i3 != krzVar.j()) {
                    krzVar.r = true;
                    ak(krzVar, 1, i3, krzVar.Y(), krzVar.h());
                }
                return i3;
            }
            krzVar2 = krzVar;
            if (i2 != 1 && i2 == 3) {
                return (int) ((krzVar2.h() * krzVar2.ah) + 0.5f);
            }
        } else {
            krzVar2 = krzVar;
        }
        return krzVar2.j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r14v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r14v3, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:273:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f7  */
    @Override // defpackage.ksg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        ksb ksbVar;
        char c;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        krz krzVar;
        int i15;
        int iCeil;
        int iCeil2;
        Object obj;
        krz krzVar2;
        int i16;
        kry kryVar;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        if (this.aM > 0) {
            krz krzVar3 = this.ae;
            ksk kskVar = krzVar3 != null ? ((ksa) krzVar3).d : null;
            if (kskVar == null) {
                ai(0, 0);
                this.aT = false;
                return;
            }
            for (int i25 = 0; i25 < this.aM; i25++) {
                krz krzVar4 = this.aL[i25];
                if (krzVar4 != null && !(krzVar4 instanceof ksd)) {
                    int iW = krzVar4.W(0);
                    int iW2 = krzVar4.W(1);
                    if (iW != 3 || krzVar4.C == 1 || iW2 != 3) {
                        i24 = iW2;
                    } else if (krzVar4.D == 1) {
                        i24 = 3;
                    }
                    if (iW == 3) {
                        iW = 2;
                    }
                    if (iW2 == 3) {
                        i24 = 2;
                    }
                    ksj ksjVar = this.aW;
                    ksjVar.i = iW;
                    ksjVar.j = i24;
                    ksjVar.a = krzVar4.j();
                    ksjVar.b = krzVar4.h();
                    kskVar.b(krzVar4, ksjVar);
                    krzVar4.N(ksjVar.c);
                    krzVar4.C(ksjVar.d);
                    krzVar4.y(ksjVar.e);
                }
            }
        }
        int i26 = this.aR;
        int i27 = this.aS;
        int i28 = this.aN;
        int i29 = this.aO;
        int[] iArr2 = new int[2];
        int i30 = (i2 - i26) - i27;
        int i31 = this.aI;
        if (i31 == 1) {
            i30 = (i4 - i28) - i29;
            i31 = 1;
        }
        if (i31 == 0) {
            if (this.a == -1) {
                this.a = 0;
            }
            if (this.b == -1) {
                this.b = 0;
            }
        } else {
            if (this.a == -1) {
                this.a = 0;
            }
            if (this.b == -1) {
                this.b = 0;
            }
        }
        krz[] krzVarArr = this.aL;
        int i32 = 0;
        int i33 = 0;
        int i34 = 0;
        while (true) {
            i5 = this.aM;
            if (i32 >= i5) {
                break;
            }
            if (this.aL[i32].ar == 8) {
                i33++;
            }
            i32++;
        }
        if (i33 > 0) {
            krzVarArr = new krz[i5 - i33];
            int i35 = 0;
            i5 = 0;
            while (i35 < this.aM) {
                krz krzVar5 = this.aL[i35];
                int i36 = i26;
                if (krzVar5.ar != 8) {
                    krzVarArr[i5] = krzVar5;
                    i5++;
                }
                i35++;
                i26 = i36;
            }
        }
        int i37 = i26;
        krz[] krzVarArr2 = krzVarArr;
        this.aJ = krzVarArr2;
        this.aK = i5;
        int i38 = this.aG;
        if (i38 != 0) {
            if (i38 == 1) {
                i6 = i27;
                i7 = i28;
                i8 = i29;
                iArr = iArr2;
                i9 = i37;
                int i39 = this.aI;
                if (i5 != 0) {
                    ArrayList arrayList = this.aY;
                    arrayList.clear();
                    kry kryVar2 = this.T;
                    kry kryVar3 = this.U;
                    kry kryVar4 = this.V;
                    kry kryVar5 = this.W;
                    ksb ksbVar2 = new ksb(this, i39, kryVar2, kryVar3, kryVar4, kryVar5, i30);
                    arrayList.add(ksbVar2);
                    if (i39 == 0) {
                        i11 = 0;
                        int i40 = 0;
                        int i41 = 0;
                        while (i40 < i5) {
                            int i42 = i11;
                            krz krzVar6 = krzVarArr2[i40];
                            int iAe = ae(krzVar6, i30);
                            kry kryVar6 = kryVar2;
                            if (krzVar6.X() == 3) {
                                i42++;
                            }
                            if (((i41 == i30 || this.aC + i41 + iAe > i30) && ksbVar2.a != null) || (i40 > 0 && (i15 = this.aH) > 0 && i40 % i15 == 0)) {
                                kryVar2 = kryVar6;
                                ksbVar2 = new ksb(this, 0, kryVar2, kryVar3, kryVar4, kryVar5, i30);
                                ksbVar2.e = i40;
                                arrayList.add(ksbVar2);
                                i41 = iAe;
                                krzVar = krzVar6;
                            } else {
                                krzVar = krzVar6;
                                kryVar2 = kryVar6;
                                ksb ksbVar3 = ksbVar2;
                                if (i40 > 0) {
                                    i41 += this.aC + iAe;
                                    ksbVar2 = ksbVar3;
                                } else {
                                    i41 = iAe;
                                }
                            }
                            ksbVar2.c(krzVar);
                            i40++;
                            i11 = i42;
                        }
                        i10 = 0;
                    } else {
                        i10 = i39;
                        int i43 = 0;
                        int i44 = 0;
                        int i45 = 0;
                        while (i44 < i5) {
                            krz[] krzVarArr3 = krzVarArr2;
                            krz krzVar7 = krzVarArr3[i44];
                            int iC = c(krzVar7, i30);
                            kry kryVar7 = kryVar2;
                            int i46 = i45;
                            if (krzVar7.Y() == 3) {
                                i46++;
                            }
                            if (((i43 == i30 || this.aD + i43 + iC > i30) && ksbVar2.a != null) || (i44 > 0 && (i12 = this.aH) > 0 && i44 % i12 == 0)) {
                                kryVar2 = kryVar7;
                                ksbVar2 = new ksb(this, i10, kryVar2, kryVar3, kryVar4, kryVar5, i30);
                                ksbVar2.e = i44;
                                arrayList.add(ksbVar2);
                            } else {
                                kryVar2 = kryVar7;
                                if (i44 > 0) {
                                    i43 += this.aD + iC;
                                }
                                ksbVar2.c(krzVar7);
                                i44++;
                                i45 = i46;
                                krzVarArr2 = krzVarArr3;
                            }
                            i43 = iC;
                            ksbVar2.c(krzVar7);
                            i44++;
                            i45 = i46;
                            krzVarArr2 = krzVarArr3;
                        }
                        i11 = i45;
                    }
                    int size = arrayList.size();
                    int i47 = this.aR;
                    int i48 = this.aN;
                    int i49 = this.aS;
                    int i50 = this.aO;
                    int i51 = i11;
                    kry kryVar8 = kryVar2;
                    boolean z = X() == 2 || Y() == 2;
                    if (i51 > 0 && z) {
                        int i52 = 0;
                        while (i52 < size) {
                            ksb ksbVar4 = (ksb) arrayList.get(i52);
                            if (i10 == 0) {
                                i14 = i52;
                                ksbVar4.e(i30 - ksbVar4.b());
                            } else {
                                i14 = i52;
                                ksbVar4.e(i30 - ksbVar4.a());
                            }
                            i52 = i14 + 1;
                        }
                    }
                    kry kryVar9 = kryVar3;
                    kry kryVar10 = kryVar5;
                    int i53 = i47;
                    int i54 = i48;
                    int i55 = i49;
                    int i56 = i50;
                    kry kryVar11 = kryVar8;
                    int i57 = 0;
                    int iB = 0;
                    int iMax = 0;
                    kry kryVar12 = kryVar4;
                    while (i57 < size) {
                        int i58 = size - 1;
                        ksb ksbVar5 = (ksb) arrayList.get(i57);
                        if (i10 == 0) {
                            if (i57 < i58) {
                                kryVar10 = ((ksb) arrayList.get(i57 + 1)).a.U;
                                i56 = 0;
                            } else {
                                kryVar10 = kryVar5;
                                i56 = this.aO;
                            }
                            kry kryVar13 = ksbVar5.a.W;
                            ksbVar5.f(0, kryVar11, kryVar9, kryVar12, kryVar10, i53, i54, i55, i56, i30);
                            iB = Math.max(iB, ksbVar5.b());
                            iMax += ksbVar5.a();
                            if (i57 > 0) {
                                iMax += this.aD;
                            }
                            kryVar9 = kryVar13;
                            i13 = i10;
                            i54 = 0;
                        } else {
                            if (i57 < i58) {
                                kryVar12 = ((ksb) arrayList.get(i57 + 1)).a.T;
                                i55 = 0;
                            } else {
                                kryVar12 = kryVar4;
                                i55 = this.aS;
                            }
                            kry kryVar14 = ksbVar5.a.V;
                            i13 = i10;
                            ksbVar5.f(i13, kryVar11, kryVar9, kryVar12, kryVar10, i53, i54, i55, i56, i30);
                            iB += ksbVar5.b();
                            iMax = Math.max(iMax, ksbVar5.a());
                            if (i57 > 0) {
                                iB += this.aC;
                            }
                            kryVar11 = kryVar14;
                            i53 = 0;
                        }
                        i57++;
                        i10 = i13;
                    }
                    iArr[0] = iB;
                    iArr[1] = iMax;
                }
            } else if (i38 == 2) {
                i6 = i27;
                i7 = i28;
                i8 = i29;
                iArr = iArr2;
                i9 = i37;
                int i59 = this.aI;
                if (i59 == 0) {
                    int i60 = this.aH;
                    if (i60 <= 0) {
                        iCeil2 = 0;
                        int iAe2 = 0;
                        for (int i61 = 0; i61 < i5; i61++) {
                            if (i61 > 0) {
                                iAe2 += this.aC;
                            }
                            krz krzVar8 = krzVarArr2[i61];
                            if (krzVar8 != null) {
                                iAe2 += ae(krzVar8, i30);
                                if (iAe2 > i30) {
                                    break;
                                } else {
                                    iCeil2++;
                                }
                            }
                        }
                    } else {
                        iCeil2 = i60;
                    }
                    iCeil = 0;
                } else {
                    int i62 = this.aH;
                    if (i62 <= 0) {
                        int iC2 = 0;
                        iCeil = 0;
                        for (int i63 = 0; i63 < i5; i63++) {
                            if (i63 > 0) {
                                iC2 += this.aD;
                            }
                            krz krzVar9 = krzVarArr2[i63];
                            if (krzVar9 != null) {
                                iC2 += c(krzVar9, i30);
                                if (iC2 > i30) {
                                    break;
                                } else {
                                    iCeil++;
                                }
                            }
                        }
                    } else {
                        iCeil = i62;
                    }
                    iCeil2 = 0;
                }
                if (this.bb == null) {
                    this.bb = new int[2];
                }
                boolean z2 = (iCeil == 0 && i59 == 1) || (iCeil2 == 0 && i59 == 0);
                while (!z2) {
                    float f = i5;
                    if (i59 == 0) {
                        iCeil = (int) Math.ceil(f / iCeil2);
                    } else {
                        iCeil2 = (int) Math.ceil(f / iCeil);
                    }
                    krz[] krzVarArr4 = this.ba;
                    if (krzVarArr4 == null || krzVarArr4.length < iCeil2) {
                        obj = null;
                        this.ba = new krz[iCeil2];
                    } else {
                        obj = null;
                        Arrays.fill(krzVarArr4, (Object) null);
                    }
                    krz[] krzVarArr5 = this.aZ;
                    if (krzVarArr5 == null || krzVarArr5.length < iCeil) {
                        this.aZ = new krz[iCeil];
                    } else {
                        Arrays.fill(krzVarArr5, obj);
                    }
                    for (int i64 = 0; i64 < iCeil2; i64++) {
                        int i65 = 0;
                        while (i65 < iCeil) {
                            int i66 = (i65 * iCeil2) + i64;
                            if (i59 == 1) {
                                i66 = (i64 * iCeil) + i65;
                            }
                            if (i66 < krzVarArr2.length && (krzVar2 = krzVarArr2[i66]) != null) {
                                int iAe3 = ae(krzVar2, i30);
                                krz[] krzVarArr6 = this.ba;
                                krz krzVar10 = krzVarArr6[i64];
                                i16 = i59;
                                if (krzVar10 == null || krzVar10.j() < iAe3) {
                                    krzVarArr6[i64] = krzVar2;
                                }
                                int iC3 = c(krzVar2, i30);
                                krz[] krzVarArr7 = this.aZ;
                                krz krzVar11 = krzVarArr7[i65];
                                if (krzVar11 == null || krzVar11.h() < iC3) {
                                    krzVarArr7[i65] = krzVar2;
                                }
                            } else {
                                i16 = i59;
                            }
                            i65++;
                            i59 = i16;
                        }
                    }
                    int i67 = i59;
                    int iAe4 = 0;
                    for (int i68 = 0; i68 < iCeil2; i68++) {
                        krz krzVar12 = this.ba[i68];
                        if (krzVar12 != null) {
                            if (i68 > 0) {
                                iAe4 += this.aC;
                            }
                            iAe4 += ae(krzVar12, i30);
                        }
                    }
                    int iC4 = 0;
                    for (int i69 = 0; i69 < iCeil; i69++) {
                        krz krzVar13 = this.aZ[i69];
                        if (krzVar13 != null) {
                            if (i69 > 0) {
                                iC4 += this.aD;
                            }
                            iC4 += c(krzVar13, i30);
                        }
                    }
                    iArr[0] = iAe4;
                    iArr[1] = iC4;
                    if (i67 == 0) {
                        if (iAe4 <= i30 || iCeil2 <= 1) {
                            z2 = true;
                        } else {
                            iCeil2--;
                        }
                    } else if (iC4 > i30 && iCeil > 1) {
                        iCeil--;
                    }
                    i59 = i67;
                }
                int[] iArr3 = this.bb;
                iArr3[0] = iCeil2;
                iArr3[1] = iCeil;
                c = 1;
            } else if (i38 != 3) {
                i6 = i27;
                i7 = i28;
                i8 = i29;
                iArr = iArr2;
                i9 = i37;
            } else {
                int i70 = this.aI;
                if (i5 != 0) {
                    ArrayList arrayList2 = this.aY;
                    arrayList2.clear();
                    kry kryVar15 = this.T;
                    kry kryVar16 = this.U;
                    kry kryVar17 = this.V;
                    kry kryVar18 = this.W;
                    i7 = i28;
                    i8 = i29;
                    int i71 = i37;
                    iArr = iArr2;
                    i6 = i27;
                    ksb ksbVar6 = new ksb(this, i70, kryVar15, kryVar16, kryVar17, kryVar18, i30);
                    arrayList2.add(ksbVar6);
                    if (i70 == 0) {
                        kryVar = kryVar15;
                        int i72 = 0;
                        int i73 = 0;
                        int i74 = 0;
                        i18 = 0;
                        while (i72 < i5) {
                            int i75 = i72;
                            int i76 = i74 + 1;
                            int i77 = i71;
                            krz krzVar14 = krzVarArr2[i75];
                            int iAe5 = ae(krzVar14, i30);
                            kry kryVar19 = kryVar16;
                            kry kryVar20 = kryVar17;
                            if (krzVar14.X() == 3) {
                                i18++;
                            }
                            if (((i73 == i30 || this.aC + i73 + iAe5 > i30) && ksbVar6.a != null) || (i75 > 0 && (i23 = this.aH) > 0 && i76 > i23)) {
                                i22 = i75;
                                kryVar16 = kryVar19;
                                kryVar17 = kryVar20;
                                ksbVar6 = new ksb(this, 0, kryVar, kryVar16, kryVar17, kryVar18, i30);
                                ksbVar6.e = i22;
                                arrayList2.add(ksbVar6);
                                i73 = iAe5;
                                i74 = 1;
                            } else {
                                i22 = i75;
                                kryVar16 = kryVar19;
                                kryVar17 = kryVar20;
                                ksb ksbVar7 = ksbVar6;
                                if (i22 > 0) {
                                    i73 += this.aC + iAe5;
                                    i74 = i76;
                                    ksbVar6 = ksbVar7;
                                } else {
                                    i73 = iAe5;
                                    i74 = i76;
                                }
                            }
                            ksbVar6.c(krzVar14);
                            i72 = i22 + 1;
                            i71 = i77;
                        }
                        i9 = i71;
                        i17 = 0;
                    } else {
                        kryVar = kryVar15;
                        i9 = i71;
                        i17 = i70;
                        int i78 = 0;
                        int i79 = 0;
                        int i80 = 0;
                        int i81 = 0;
                        while (i80 < i5) {
                            i79++;
                            int i82 = i81;
                            krz krzVar15 = krzVarArr2[i80];
                            int iC5 = c(krzVar15, i30);
                            kry kryVar21 = kryVar16;
                            kry kryVar22 = kryVar17;
                            if (krzVar15.Y() == 3) {
                                i82++;
                            }
                            if (((i78 == i30 || this.aD + i78 + iC5 > i30) && ksbVar6.a != null) || (i80 > 0 && (i19 = this.aH) > 0 && i79 > i19)) {
                                kryVar16 = kryVar21;
                                kryVar17 = kryVar22;
                                ksbVar6 = new ksb(this, i17, kryVar, kryVar16, kryVar17, kryVar18, i30);
                                ksbVar6.e = i80;
                                arrayList2.add(ksbVar6);
                                i78 = iC5;
                                i79 = 1;
                            } else {
                                kryVar16 = kryVar21;
                                kryVar17 = kryVar22;
                                ksb ksbVar8 = ksbVar6;
                                if (i80 > 0) {
                                    i78 += this.aD + iC5;
                                    ksbVar6 = ksbVar8;
                                } else {
                                    i78 = iC5;
                                }
                            }
                            ksbVar6.c(krzVar15);
                            i80++;
                            i81 = i82;
                        }
                        i18 = i81;
                    }
                    int size2 = arrayList2.size();
                    int i83 = this.aR;
                    int i84 = this.aN;
                    int i85 = this.aS;
                    int i86 = this.aO;
                    boolean z3 = X() == 2 || Y() == 2;
                    if (i18 > 0 && z3) {
                        int i87 = 0;
                        while (i87 < size2) {
                            ksb ksbVar9 = (ksb) arrayList2.get(i87);
                            if (i17 == 0) {
                                i21 = i83;
                                ksbVar9.e(i30 - ksbVar9.b());
                            } else {
                                i21 = i83;
                                ksbVar9.e(i30 - ksbVar9.a());
                            }
                            i87++;
                            i83 = i21;
                        }
                    }
                    int i88 = i84;
                    kry kryVar23 = kryVar17;
                    kry kryVar24 = kryVar18;
                    int i89 = i85;
                    int i90 = i86;
                    int i91 = i83;
                    kry kryVar25 = kryVar;
                    int i92 = 0;
                    int iB2 = 0;
                    kry kryVar26 = kryVar16;
                    int iMax2 = 0;
                    while (i92 < size2) {
                        int i93 = size2 - 1;
                        ksb ksbVar10 = (ksb) arrayList2.get(i92);
                        if (i17 == 0) {
                            if (i92 < i93) {
                                kryVar24 = ((ksb) arrayList2.get(i92 + 1)).a.U;
                                i90 = 0;
                            } else {
                                kryVar24 = kryVar18;
                                i90 = this.aO;
                            }
                            kry kryVar27 = ksbVar10.a.W;
                            ksbVar10.f(0, kryVar25, kryVar26, kryVar23, kryVar24, i91, i88, i89, i90, i30);
                            iB2 = Math.max(iB2, ksbVar10.b());
                            iMax2 += ksbVar10.a();
                            if (i92 > 0) {
                                iMax2 += this.aD;
                            }
                            kryVar26 = kryVar27;
                            i20 = i17;
                            i88 = 0;
                        } else {
                            if (i92 < i93) {
                                kryVar23 = ((ksb) arrayList2.get(i92 + 1)).a.T;
                                i89 = 0;
                            } else {
                                kryVar23 = kryVar17;
                                i89 = this.aS;
                            }
                            kry kryVar28 = ksbVar10.a.V;
                            i20 = i17;
                            ksbVar10.f(i20, kryVar25, kryVar26, kryVar23, kryVar24, i91, i88, i89, i90, i30);
                            iB2 += ksbVar10.b();
                            iMax2 = Math.max(iMax2, ksbVar10.a());
                            if (i92 > 0) {
                                iB2 += this.aC;
                            }
                            kryVar25 = kryVar28;
                            i91 = 0;
                        }
                        i92++;
                        i17 = i20;
                    }
                    iArr[0] = iB2;
                    iArr[1] = iMax2;
                }
            }
            c = 1;
        } else {
            i6 = i27;
            i7 = i28;
            i8 = i29;
            iArr = iArr2;
            i9 = i37;
            int i94 = this.aI;
            if (i5 != 0) {
                ArrayList arrayList3 = this.aY;
                if (arrayList3.size() == 0) {
                    ksbVar = new ksb(this, i94, this.T, this.U, this.V, this.W, i30);
                    arrayList3.add(ksbVar);
                } else {
                    ksb ksbVar11 = (ksb) arrayList3.get(0);
                    ksbVar11.b = 0;
                    ksbVar11.a = null;
                    ksbVar11.c = 0;
                    ksbVar11.d = 0;
                    ksbVar11.e = 0;
                    ksbVar11.f = 0;
                    ksbVar11.g = 0;
                    ksbVar11.f(i94, this.T, this.U, this.V, this.W, this.aR, this.aN, this.aS, this.aO, i30);
                    ksbVar = ksbVar11;
                }
                for (int i95 = 0; i95 < i5; i95++) {
                    ksbVar.c(krzVarArr2[i95]);
                }
                i34 = 0;
                iArr[0] = ksbVar.b();
                c = 1;
                iArr[1] = ksbVar.a();
            } else {
                c = 1;
            }
        }
        int iMin = iArr[i34] + i9 + i6;
        int iMin2 = iArr[c] + i7 + i8;
        if (i == 1073741824) {
            iMin = i2;
        } else if (i == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i2);
        } else if (i != 0) {
            iMin = i34;
        }
        if (i3 == 1073741824) {
            iMin2 = i4;
        } else if (i3 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i4);
        } else if (i3 != 0) {
            iMin2 = i34;
        }
        ai(iMin, iMin2);
        N(iMin);
        C(iMin2);
        this.aT = this.aM > 0 ? c : i34;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c(krz krzVar, int i) {
        krz krzVar2;
        if (krzVar == null) {
            return 0;
        }
        if (krzVar.Y() == 3) {
            int i2 = krzVar.D;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (krzVar.K * i);
                if (i3 != krzVar.h()) {
                    krzVar.r = true;
                    ak(krzVar, krzVar.X(), krzVar.j(), 1, i3);
                }
                return i3;
            }
            krzVar2 = krzVar;
            if (i2 != 1 && i2 == 3) {
                return (int) ((krzVar2.j() * krzVar2.ah) + 0.5f);
            }
        } else {
            krzVar2 = krzVar;
        }
        return krzVar2.h();
    }
}
