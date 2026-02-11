package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ksx extends kta {
    public final ksp a;
    ksq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ksx(krz krzVar) {
        super(krzVar);
        ksp kspVar = new ksp(this);
        this.a = kspVar;
        this.b = null;
        this.i.l = 6;
        this.j.l = 7;
        kspVar.l = 8;
        this.g = 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.kta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        krz krzVar;
        kry kryVar;
        krz krzVar2;
        krz krzVar3;
        krz krzVar4 = this.d;
        if (krzVar4.l) {
            this.f.c(krzVar4.h());
        }
        ksq ksqVar = this.f;
        if (!ksqVar.i) {
            this.k = this.d.Y();
            if (this.d.P) {
                this.b = new ksi(this);
            }
            if (this.k != 3) {
                if (this.k == 4 && (krzVar3 = this.d.ae) != null && krzVar3.Y() == 1) {
                    int iH = (krzVar3.h() - this.d.U.b()) - this.d.W.b();
                    j(this.i, krzVar3.p.i, this.d.U.b());
                    j(this.j, krzVar3.p.j, -this.d.W.b());
                    ksqVar.c(iH);
                    return;
                }
                if (this.k == 1) {
                    ksqVar.c(this.d.h());
                }
            }
        } else if (this.k == 4 && (krzVar = this.d.ae) != null && krzVar.Y() == 1) {
            j(this.i, krzVar.p.i, this.d.U.b());
            j(this.j, krzVar.p.j, -this.d.W.b());
            return;
        }
        if (!ksqVar.i) {
            if (this.k == 3) {
                krz krzVar5 = this.d;
                int i = krzVar5.D;
                if (i == 2) {
                    krz krzVar6 = krzVar5.ae;
                    if (krzVar6 != null) {
                        ksq ksqVar2 = krzVar6.p.f;
                        ksqVar.k.add(ksqVar2);
                        ksqVar2.j.add(ksqVar);
                        ksqVar.b = true;
                        ksp kspVar = this.i;
                        List list = ksqVar.j;
                        list.add(kspVar);
                        list.add(this.j);
                    }
                } else if (i == 3 && !krzVar5.T()) {
                    krz krzVar7 = this.d;
                    if (krzVar7.C != 3) {
                        ksq ksqVar3 = krzVar7.o.f;
                        ksqVar.k.add(ksqVar3);
                        ksqVar3.j.add(ksqVar);
                        ksqVar.b = true;
                        ksp kspVar2 = this.i;
                        List list2 = ksqVar.j;
                        list2.add(kspVar2);
                        list2.add(this.j);
                    }
                }
            }
            krz krzVar8 = this.d;
            kry[] kryVarArr = krzVar8.ab;
            kry kryVar2 = kryVarArr[2];
            kryVar = kryVar2.e;
            if (kryVar == null && kryVarArr[3].e != null) {
                if (krzVar8.T()) {
                    this.i.e = this.d.ab[2].b();
                    this.j.e = -this.d.ab[3].b();
                } else {
                    ksp kspVarK = k(this.d.ab[2]);
                    ksp kspVarK2 = k(this.d.ab[3]);
                    if (kspVarK != null) {
                        kspVarK.a(this);
                    }
                    if (kspVarK2 != null) {
                        kspVarK2.a(this);
                    }
                    this.l = 4;
                }
                if (this.d.P) {
                    i(this.a, this.i, 1, this.b);
                }
            } else if (kryVar == null) {
                ksp kspVarK3 = k(kryVar2);
                if (kspVarK3 != null) {
                    ksp kspVar3 = this.i;
                    j(kspVar3, kspVarK3, this.d.ab[2].b());
                    i(this.j, kspVar3, 1, ksqVar);
                    if (this.d.P) {
                        i(this.a, kspVar3, 1, this.b);
                    }
                    if (this.k == 3) {
                        krz krzVar9 = this.d;
                        if (krzVar9.ah > 0.0f) {
                            ksv ksvVar = krzVar9.o;
                            if (ksvVar.k == 3) {
                                ksvVar.f.j.add(ksqVar);
                                ksqVar.k.add(this.d.o.f);
                                ksqVar.a = this;
                            }
                        }
                    }
                }
            } else {
                kry kryVar3 = kryVarArr[3];
                if (kryVar3.e != null) {
                    ksp kspVarK4 = k(kryVar3);
                    if (kspVarK4 != null) {
                        ksp kspVar4 = this.j;
                        j(kspVar4, kspVarK4, -this.d.ab[3].b());
                        ksp kspVar5 = this.i;
                        i(kspVar5, kspVar4, -1, ksqVar);
                        if (this.d.P) {
                            i(this.a, kspVar5, 1, this.b);
                        }
                    }
                } else {
                    kry kryVar4 = kryVarArr[4];
                    if (kryVar4.e != null) {
                        ksp kspVarK5 = k(kryVar4);
                        if (kspVarK5 != null) {
                            ksp kspVar6 = this.a;
                            j(kspVar6, kspVarK5, 0);
                            ksp kspVar7 = this.i;
                            i(kspVar7, kspVar6, -1, this.b);
                            i(this.j, kspVar7, 1, ksqVar);
                        }
                    } else if (!(krzVar8 instanceof kse) && (krzVar2 = krzVar8.ae) != null) {
                        ksp kspVar8 = krzVar2.p.i;
                        ksp kspVar9 = this.i;
                        j(kspVar9, kspVar8, krzVar8.l());
                        i(this.j, kspVar9, 1, ksqVar);
                        if (this.d.P) {
                            i(this.a, kspVar9, 1, this.b);
                        }
                        if (this.k == 3) {
                            krz krzVar10 = this.d;
                            if (krzVar10.ah > 0.0f) {
                                ksv ksvVar2 = krzVar10.o;
                                if (ksvVar2.k == 3) {
                                    ksvVar2.f.j.add(ksqVar);
                                    ksqVar.k.add(this.d.o.f);
                                    ksqVar.a = this;
                                }
                            }
                        }
                    }
                }
            }
            if (ksqVar.k.size() != 0) {
                ksqVar.c = true;
                return;
            }
            return;
        }
        krz krzVar11 = this.d;
        if (krzVar11.l) {
            kry[] kryVarArr2 = krzVar11.ab;
            kry kryVar5 = kryVarArr2[2];
            kry kryVar6 = kryVar5.e;
            if (kryVar6 != null && kryVarArr2[3].e != null) {
                if (krzVar11.T()) {
                    this.i.e = this.d.ab[2].b();
                    this.j.e = -this.d.ab[3].b();
                } else {
                    ksp kspVarK6 = k(this.d.ab[2]);
                    if (kspVarK6 != null) {
                        j(this.i, kspVarK6, this.d.ab[2].b());
                    }
                    ksp kspVarK7 = k(this.d.ab[3]);
                    if (kspVarK7 != null) {
                        j(this.j, kspVarK7, -this.d.ab[3].b());
                    }
                    this.i.b = true;
                    this.j.b = true;
                }
                krz krzVar12 = this.d;
                if (krzVar12.P) {
                    j(this.a, this.i, krzVar12.al);
                    return;
                }
                return;
            }
            if (kryVar6 != null) {
                ksp kspVarK8 = k(kryVar5);
                if (kspVarK8 != null) {
                    ksp kspVar10 = this.i;
                    j(kspVar10, kspVarK8, this.d.ab[2].b());
                    j(this.j, kspVar10, ksqVar.f);
                    krz krzVar13 = this.d;
                    if (krzVar13.P) {
                        j(this.a, kspVar10, krzVar13.al);
                        return;
                    }
                    return;
                }
                return;
            }
            kry kryVar7 = kryVarArr2[3];
            if (kryVar7.e != null) {
                ksp kspVarK9 = k(kryVar7);
                if (kspVarK9 != null) {
                    ksp kspVar11 = this.j;
                    j(kspVar11, kspVarK9, -this.d.ab[3].b());
                    j(this.i, kspVar11, -ksqVar.f);
                }
                krz krzVar14 = this.d;
                if (krzVar14.P) {
                    j(this.a, this.i, krzVar14.al);
                    return;
                }
                return;
            }
            kry kryVar8 = kryVarArr2[4];
            if (kryVar8.e != null) {
                ksp kspVarK10 = k(kryVar8);
                if (kspVarK10 != null) {
                    ksp kspVar12 = this.a;
                    j(kspVar12, kspVarK10, 0);
                    ksp kspVar13 = this.i;
                    j(kspVar13, kspVar12, -this.d.al);
                    j(this.j, kspVar13, ksqVar.f);
                    return;
                }
                return;
            }
            if ((krzVar11 instanceof kse) || krzVar11.ae == null || krzVar11.V(7).e != null) {
                return;
            }
            krz krzVar15 = this.d;
            ksp kspVar14 = krzVar15.ae.p.i;
            ksp kspVar15 = this.i;
            j(kspVar15, kspVar14, krzVar15.l());
            j(this.j, kspVar15, ksqVar.f);
            krz krzVar16 = this.d;
            if (krzVar16.P) {
                j(this.a, kspVar15, krzVar16.al);
                return;
            }
            return;
        }
        ksqVar.a(this);
        krz krzVar82 = this.d;
        kry[] kryVarArr3 = krzVar82.ab;
        kry kryVar22 = kryVarArr3[2];
        kryVar = kryVar22.e;
        if (kryVar == null) {
            if (kryVar == null) {
            }
        }
        if (ksqVar.k.size() != 0) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kta
    public final void c() {
        ksp kspVar = this.i;
        if (kspVar.i) {
            this.d.ak = kspVar.f;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kta
    public final void d() {
        this.e = null;
        this.i.b();
        this.j.b();
        this.a.b();
        this.f.b();
        this.h = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kta
    public final boolean e() {
        return this.k != 3 || this.d.D == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kta, defpackage.ksn
    public final void f() {
        float f;
        int i = this.l;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i2 == 3) {
            krz krzVar = this.d;
            m(krzVar.U, krzVar.W, 1);
            return;
        }
        ksq ksqVar = this.f;
        if (ksqVar.c && !ksqVar.i && this.k == 3) {
            krz krzVar2 = this.d;
            int i3 = krzVar2.D;
            if (i3 == 2) {
                krz krzVar3 = krzVar2.ae;
                if (krzVar3 != null) {
                    if (krzVar3.p.f.i) {
                        ksqVar.c((int) ((r5.f * krzVar2.K) + 0.5f));
                    }
                }
            } else if (i3 == 3) {
                ksq ksqVar2 = krzVar2.o.f;
                if (ksqVar2.i) {
                    int i4 = krzVar2.ai;
                    if (i4 == -1 || i4 != 0) {
                        float f2 = ksqVar2.f;
                        float f3 = krzVar2.ah;
                        f = f2 / f3;
                        ksqVar.c((int) (f + 0.5f));
                    } else {
                        f = ksqVar2.f * krzVar2.ah;
                        ksqVar.c((int) (f + 0.5f));
                    }
                }
            }
        }
        ksp kspVar = this.i;
        if (kspVar.c) {
            ksp kspVar2 = this.j;
            if (kspVar2.c) {
                if (kspVar.i && kspVar2.i && ksqVar.i) {
                    return;
                }
                if (!ksqVar.i && this.k == 3) {
                    krz krzVar4 = this.d;
                    if (krzVar4.C == 0 && !krzVar4.T()) {
                        ksp kspVar3 = (ksp) kspVar.k.get(0);
                        ksp kspVar4 = (ksp) kspVar2.k.get(0);
                        int i5 = kspVar3.f + kspVar.e;
                        int i6 = kspVar4.f + kspVar2.e;
                        kspVar.c(i5);
                        kspVar2.c(i6);
                        ksqVar.c(i6 - i5);
                        return;
                    }
                }
                if (!ksqVar.i && this.k == 3 && this.c == 1) {
                    List list = kspVar.k;
                    if (list.size() > 0) {
                        List list2 = kspVar2.k;
                        if (list2.size() > 0) {
                            ksp kspVar5 = (ksp) list.get(0);
                            ksp kspVar6 = (ksp) list2.get(0);
                            int i7 = kspVar5.f + kspVar.e;
                            int i8 = kspVar6.f + kspVar2.e;
                            int i9 = ksqVar.m;
                            int i10 = i8 - i7;
                            if (i10 < i9) {
                                ksqVar.c(i10);
                            } else {
                                ksqVar.c(i9);
                            }
                        }
                    }
                }
                if (ksqVar.i) {
                    List list3 = kspVar.k;
                    if (list3.size() > 0) {
                        List list4 = kspVar2.k;
                        if (list4.size() > 0) {
                            ksp kspVar7 = (ksp) list3.get(0);
                            ksp kspVar8 = (ksp) list4.get(0);
                            int i11 = kspVar7.f;
                            int i12 = kspVar.e + i11;
                            int i13 = kspVar8.f;
                            int i14 = kspVar2.e + i13;
                            float f4 = this.d.ap;
                            if (kspVar7 == kspVar8) {
                                f4 = 0.5f;
                            }
                            if (kspVar7 != kspVar8) {
                                i13 = i14;
                            }
                            if (kspVar7 != kspVar8) {
                                i11 = i12;
                            }
                            kspVar.c((int) (i11 + 0.5f + (((i13 - i11) - ksqVar.f) * f4)));
                            kspVar2.c(kspVar.f + ksqVar.f);
                        }
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        this.h = false;
        ksp kspVar = this.i;
        kspVar.b();
        kspVar.i = false;
        ksp kspVar2 = this.j;
        kspVar2.b();
        kspVar2.i = false;
        ksp kspVar3 = this.a;
        kspVar3.b();
        kspVar3.i = false;
        this.f.i = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "VerticalRun ".concat(String.valueOf(this.d.as));
    }
}
