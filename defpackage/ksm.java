package defpackage;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ksm extends kta {
    ArrayList a;
    private int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ksm(krz krzVar, int i) {
        krz krzVar2;
        super(krzVar);
        this.a = new ArrayList();
        this.g = i;
        krz krzVar3 = this.d;
        krz krzVarN = krzVar3.n(i);
        while (true) {
            krz krzVar4 = krzVarN;
            krzVar2 = krzVar3;
            krzVar3 = krzVar4;
            if (krzVar3 == null) {
                break;
            } else {
                krzVarN = krzVar3.n(this.g);
            }
        }
        this.d = krzVar2;
        this.a.add(krzVar2.o(this.g));
        krz krzVarM = krzVar2.m(this.g);
        while (krzVarM != null) {
            this.a.add(krzVarM.o(this.g));
            krzVarM = krzVarM.m(this.g);
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            kta ktaVar = (kta) arrayList.get(i2);
            int i3 = this.g;
            if (i3 == 0) {
                ktaVar.d.m = this;
            } else if (i3 == 1) {
                ktaVar.d.n = this;
            }
        }
        if (this.g == 0 && ((ksa) this.d.ae).e && this.a.size() > 1) {
            this.d = ((kta) this.a.get(r6.size() - 1)).d;
        }
        this.b = this.g == 0 ? this.d.at : this.d.au;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final krz g() {
        for (int i = 0; i < this.a.size(); i++) {
            krz krzVar = ((kta) this.a.get(i)).d;
            if (krzVar.ar != 8) {
                return krzVar;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final krz n() {
        krz krzVar;
        int size = this.a.size();
        do {
            size--;
            if (size < 0) {
                return null;
            }
            krzVar = ((kta) this.a.get(size)).d;
        } while (krzVar.ar == 8);
        return krzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kta
    public final long a() {
        int size = this.a.size();
        long jA = 0;
        for (int i = 0; i < size; i++) {
            jA = jA + r4.i.e + ((kta) this.a.get(i)).a() + r4.j.e;
        }
        return jA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kta
    public final void b() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((kta) arrayList.get(i)).b();
        }
        int size2 = this.a.size();
        if (size2 <= 0) {
            return;
        }
        krz krzVar = ((kta) this.a.get(0)).d;
        krz krzVar2 = ((kta) this.a.get(size2 - 1)).d;
        if (this.g == 0) {
            kry kryVar = krzVar.T;
            kry kryVar2 = krzVar2.V;
            ksp kspVarL = l(kryVar, 0);
            int iB = kryVar.b();
            krz krzVarG = g();
            if (krzVarG != null) {
                iB = krzVarG.T.b();
            }
            if (kspVarL != null) {
                j(this.i, kspVarL, iB);
            }
            ksp kspVarL2 = l(kryVar2, 0);
            int iB2 = kryVar2.b();
            krz krzVarN = n();
            if (krzVarN != null) {
                iB2 = krzVarN.V.b();
            }
            if (kspVarL2 != null) {
                j(this.j, kspVarL2, -iB2);
            }
        } else {
            kry kryVar3 = krzVar.U;
            kry kryVar4 = krzVar2.W;
            ksp kspVarL3 = l(kryVar3, 1);
            int iB3 = kryVar3.b();
            krz krzVarG2 = g();
            if (krzVarG2 != null) {
                iB3 = krzVarG2.U.b();
            }
            if (kspVarL3 != null) {
                j(this.i, kspVarL3, iB3);
            }
            ksp kspVarL4 = l(kryVar4, 1);
            int iB4 = kryVar4.b();
            krz krzVarN2 = n();
            if (krzVarN2 != null) {
                iB4 = krzVarN2.W.b();
            }
            if (kspVarL4 != null) {
                j(this.j, kspVarL4, -iB4);
            }
        }
        this.i.a = this;
        this.j.a = this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kta
    public final void c() {
        for (int i = 0; i < this.a.size(); i++) {
            ((kta) this.a.get(i)).c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kta
    public final void d() {
        this.e = null;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((kta) arrayList.get(i)).d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kta
    public final boolean e() {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            if (!((kta) this.a.get(i)).e()) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0197  */
    @Override // defpackage.kta, defpackage.ksn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f() {
        int i;
        boolean z;
        float f;
        float f2;
        int i2;
        int i3;
        int i4;
        int i5;
        float f3;
        int i6;
        int i7;
        int i8;
        float f4;
        int i9;
        int i10;
        boolean z2;
        boolean z3;
        ksp kspVar = this.i;
        if (!kspVar.i) {
            return;
        }
        ksp kspVar2 = this.j;
        if (!kspVar2.i) {
            return;
        }
        krz krzVar = this.d.ae;
        boolean z4 = krzVar instanceof ksa ? ((ksa) krzVar).e : false;
        int i11 = kspVar2.f - kspVar.f;
        int size = this.a.size();
        int i12 = 0;
        while (true) {
            i = 8;
            if (i12 >= size) {
                i12 = -1;
                break;
            } else if (((kta) this.a.get(i12)).d.ar != 8) {
                break;
            } else {
                i12++;
            }
        }
        int i13 = size - 1;
        int i14 = i13;
        while (true) {
            if (i14 < 0) {
                i14 = -1;
                break;
            } else if (((kta) this.a.get(i14)).d.ar != 8) {
                break;
            } else {
                i14--;
            }
        }
        int i15 = 0;
        while (i15 < 2) {
            i3 = 0;
            int i16 = 0;
            f = 0.0f;
            int i17 = 0;
            int i18 = 0;
            f2 = 0.0f;
            while (i16 < size) {
                kta ktaVar = (kta) this.a.get(i16);
                krz krzVar2 = ktaVar.d;
                if (krzVar2.ar != i) {
                    i18++;
                    if (i16 > 0 && i16 >= i12) {
                        i3 += ktaVar.i.e;
                    }
                    ksq ksqVar = ktaVar.f;
                    int i19 = ksqVar.f;
                    z2 = z4;
                    int i20 = i3;
                    boolean z5 = ktaVar.k != 3;
                    if (z5) {
                        int i21 = this.g;
                        if (i21 == 0) {
                            if (!krzVar2.o.f.i) {
                                return;
                            }
                        } else if (i21 == 1 && !krzVar2.p.f.i) {
                            return;
                        }
                        z3 = z5;
                    } else {
                        z3 = z5;
                        if (ktaVar.c == 1 && i15 == 0) {
                            i19 = ksqVar.m;
                            i17++;
                        } else if (ksqVar.i) {
                        }
                        z3 = true;
                    }
                    if (z3) {
                        i3 = i20 + i19;
                    } else {
                        i17++;
                        float f5 = krzVar2.av[this.g];
                        if (f5 >= 0.0f) {
                            f2 += f5;
                        }
                        i3 = i20;
                    }
                    if (i16 < i13 && i16 < i14) {
                        i3 += -ktaVar.j.e;
                    }
                } else {
                    z2 = z4;
                }
                i16++;
                z4 = z2;
                i = 8;
            }
            z = z4;
            if (i3 < i11 || i17 == 0) {
                i2 = i17;
                i4 = i18;
                break;
            } else {
                i15++;
                z4 = z;
                i = 8;
            }
        }
        z = z4;
        f = 0.0f;
        f2 = 0.0f;
        i2 = 0;
        i3 = 0;
        i4 = 0;
        int i22 = kspVar.f;
        if (z) {
            i22 = kspVar2.f;
        }
        float f6 = 0.5f;
        if (i3 > i11) {
            float f7 = i3 - i11;
            i22 = z ? i22 + ((int) ((f7 / 2.0f) + 0.5f)) : i22 - ((int) ((f7 / 2.0f) + 0.5f));
        }
        if (i2 > 0) {
            float f8 = i11 - i3;
            float f9 = (f8 / i2) + 0.5f;
            int i23 = 0;
            int i24 = 0;
            while (i23 < size) {
                kta ktaVar2 = (kta) this.a.get(i23);
                float f10 = f6;
                krz krzVar3 = ktaVar2.d;
                int i25 = i22;
                int i26 = i2;
                if (krzVar3.ar == 8 || ktaVar2.k != 3) {
                    i8 = i3;
                    f4 = f8;
                } else {
                    ksq ksqVar2 = ktaVar2.f;
                    if (!ksqVar2.i) {
                        int i27 = (int) f9;
                        if (f2 > f) {
                            i27 = (int) (((krzVar3.av[this.g] * f8) / f2) + f10);
                        }
                        i8 = i3;
                        if (this.g == 0) {
                            i9 = krzVar3.G;
                            i10 = krzVar3.F;
                        } else {
                            i9 = krzVar3.J;
                            i10 = krzVar3.I;
                        }
                        f4 = f8;
                        int iMax = Math.max(i10, ktaVar2.c == 1 ? Math.min(i27, ksqVar2.m) : i27);
                        if (i9 > 0) {
                            iMax = Math.min(i9, iMax);
                        }
                        if (iMax != i27) {
                            i24++;
                            i27 = iMax;
                        }
                        ksqVar2.c(i27);
                    }
                }
                i23++;
                f6 = f10;
                i22 = i25;
                i2 = i26;
                i3 = i8;
                f8 = f4;
            }
            i5 = i22;
            f3 = f6;
            int i28 = i2;
            int i29 = i3;
            if (i24 > 0) {
                i2 = i28 - i24;
                int i30 = 0;
                for (int i31 = 0; i31 < size; i31++) {
                    kta ktaVar3 = (kta) this.a.get(i31);
                    if (ktaVar3.d.ar != 8) {
                        if (i31 > 0 && i31 >= i12) {
                            i30 += ktaVar3.i.e;
                        }
                        i30 += ktaVar3.f.f;
                        if (i31 < i13 && i31 < i14) {
                            i30 += -ktaVar3.j.e;
                        }
                    }
                }
                i3 = i30;
            } else {
                i2 = i28;
                i3 = i29;
            }
            i7 = 2;
            if (this.b == 2 && i24 == 0) {
                i6 = 0;
                this.b = 0;
            } else {
                i6 = 0;
            }
        } else {
            i5 = i22;
            f3 = 0.5f;
            i6 = 0;
            i7 = 2;
        }
        if (i3 > i11) {
            this.b = i7;
        }
        if (i4 > 0 && i2 == 0) {
            if (i12 == i14) {
                this.b = i7;
            }
            i2 = i6;
        }
        int i32 = this.b;
        if (i32 == 1) {
            int i33 = i4 > 1 ? (i11 - i3) / (i4 - 1) : i4 == 1 ? (i11 - i3) / 2 : i6;
            if (i2 > 0) {
                i33 = i6;
            }
            int i34 = i5;
            for (int i35 = i6; i35 < size; i35++) {
                kta ktaVar4 = (kta) this.a.get(z ? size - (i35 + 1) : i35);
                if (ktaVar4.d.ar == 8) {
                    ktaVar4.i.c(i34);
                    ktaVar4.j.c(i34);
                } else {
                    if (i35 > 0) {
                        i34 = z ? i34 - i33 : i34 + i33;
                    }
                    if (i35 > 0 && i35 >= i12) {
                        i34 = z ? i34 - ktaVar4.i.e : i34 + ktaVar4.i.e;
                    }
                    if (z) {
                        ktaVar4.j.c(i34);
                    } else {
                        ktaVar4.i.c(i34);
                    }
                    ksq ksqVar3 = ktaVar4.f;
                    int i36 = ksqVar3.f;
                    if (ktaVar4.k == 3 && ktaVar4.c == 1) {
                        i36 = ksqVar3.m;
                    }
                    i34 = z ? i34 - i36 : i34 + i36;
                    if (z) {
                        ktaVar4.i.c(i34);
                    } else {
                        ktaVar4.j.c(i34);
                    }
                    ktaVar4.h = true;
                    if (i35 < i13 && i35 < i14) {
                        i34 = z ? i34 - (-ktaVar4.j.e) : i34 + (-ktaVar4.j.e);
                    }
                }
            }
            return;
        }
        if (i32 == 0) {
            int i37 = (i11 - i3) / (i4 + 1);
            if (i2 > 0) {
                i37 = i6;
            }
            int i38 = i5;
            for (int i39 = i6; i39 < size; i39++) {
                kta ktaVar5 = (kta) this.a.get(z ? size - (i39 + 1) : i39);
                if (ktaVar5.d.ar == 8) {
                    ktaVar5.i.c(i38);
                    ktaVar5.j.c(i38);
                } else {
                    int i40 = z ? i38 - i37 : i38 + i37;
                    if (i39 > 0 && i39 >= i12) {
                        i40 = z ? i40 - ktaVar5.i.e : i40 + ktaVar5.i.e;
                    }
                    if (z) {
                        ktaVar5.j.c(i40);
                    } else {
                        ktaVar5.i.c(i40);
                    }
                    ksq ksqVar4 = ktaVar5.f;
                    int iMin = ksqVar4.f;
                    if (ktaVar5.k == 3 && ktaVar5.c == 1) {
                        iMin = Math.min(iMin, ksqVar4.m);
                    }
                    i38 = z ? i40 - iMin : i40 + iMin;
                    if (z) {
                        ktaVar5.i.c(i38);
                    } else {
                        ktaVar5.j.c(i38);
                    }
                    if (i39 < i13 && i39 < i14) {
                        i38 = z ? i38 - (-ktaVar5.j.e) : i38 + (-ktaVar5.j.e);
                    }
                }
            }
            return;
        }
        if (i32 != 2) {
            return;
        }
        int i41 = i11 - i3;
        float f11 = this.g == 0 ? this.d.ao : this.d.ap;
        if (z) {
            f11 = 1.0f - f11;
        }
        int i42 = (int) ((i41 * f11) + f3);
        if (i42 < 0 || i2 > 0) {
            i42 = i6;
        }
        int i43 = z ? i5 - i42 : i5 + i42;
        while (true) {
            int i44 = i6;
            if (i44 >= size) {
                return;
            }
            i6 = i44 + 1;
            kta ktaVar6 = (kta) this.a.get(z ? size - i6 : i44);
            if (ktaVar6.d.ar == 8) {
                ktaVar6.i.c(i43);
                ktaVar6.j.c(i43);
            } else {
                if (i44 > 0 && i44 >= i12) {
                    i43 = z ? i43 - ktaVar6.i.e : i43 + ktaVar6.i.e;
                }
                if (z) {
                    ktaVar6.j.c(i43);
                } else {
                    ktaVar6.i.c(i43);
                }
                ksq ksqVar5 = ktaVar6.f;
                int i45 = ksqVar5.f;
                if (ktaVar6.k == 3 && ktaVar6.c == 1) {
                    i45 = ksqVar5.m;
                }
                i43 = z ? i43 - i45 : i43 + i45;
                if (z) {
                    ktaVar6.i.c(i43);
                } else {
                    ktaVar6.j.c(i43);
                }
                if (i44 < i13 && i44 < i14) {
                    i43 = z ? i43 - (-ktaVar6.j.e) : i43 + (-ktaVar6.j.e);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.g == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            kta ktaVar = (kta) arrayList.get(i);
            sb.append("<");
            sb.append(ktaVar);
            sb.append("> ");
        }
        return sb.toString();
    }
}
