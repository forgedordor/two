package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ksb {
    public krz a = null;
    int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    final /* synthetic */ ksc h;
    private int i;
    private kry j;
    private kry k;
    private kry l;
    private kry m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ksb(ksc kscVar, int i, kry kryVar, kry kryVar2, kry kryVar3, kry kryVar4, int i2) {
        this.h = kscVar;
        this.o = 0;
        this.q = 0;
        this.i = i;
        this.j = kryVar;
        this.k = kryVar2;
        this.l = kryVar3;
        this.m = kryVar4;
        this.n = kscVar.aR;
        this.o = kscVar.aN;
        this.p = kscVar.aS;
        this.q = kscVar.aO;
        this.r = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return this.i == 1 ? this.d - this.h.aD : this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        return this.i == 0 ? this.c - this.h.aC : this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(krz krzVar) {
        if (this.i == 0) {
            ksc kscVar = this.h;
            int iAe = kscVar.ae(krzVar, this.r);
            if (krzVar.X() == 3) {
                this.g++;
                iAe = 0;
            }
            this.c += iAe + (krzVar.ar != 8 ? kscVar.aC : 0);
            int iC = kscVar.c(krzVar, this.r);
            if (this.a == null || this.b < iC) {
                this.a = krzVar;
                this.b = iC;
                this.d = iC;
            }
        } else {
            ksc kscVar2 = this.h;
            int iAe2 = kscVar2.ae(krzVar, this.r);
            int iC2 = kscVar2.c(krzVar, this.r);
            if (krzVar.Y() == 3) {
                this.g++;
                iC2 = 0;
            }
            this.d += iC2 + (krzVar.ar != 8 ? kscVar2.aD : 0);
            if (this.a == null || this.b < iAe2) {
                this.a = krzVar;
                this.b = iAe2;
                this.c = iAe2;
            }
        }
        this.f++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(boolean z, int i, boolean z2) {
        int i2;
        boolean z3;
        int i3;
        krz krzVar;
        boolean z4;
        int i4;
        char c;
        int i5;
        int i6;
        int i7 = this.f;
        boolean z5 = false;
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = this.e + i8;
            ksc kscVar = this.h;
            if (i9 >= kscVar.aK) {
                break;
            }
            krz krzVar2 = kscVar.aJ[i9];
            if (krzVar2 != null) {
                krzVar2.v();
            }
        }
        if (i7 == 0 || this.a == null) {
            return;
        }
        if (z2 && i == 0) {
            i2 = 0;
            z3 = true;
        } else {
            i2 = i;
            z3 = false;
        }
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < i7; i12++) {
            int i13 = this.e + (z ? (i7 - 1) - i12 : i12);
            ksc kscVar2 = this.h;
            if (i13 >= kscVar2.aK) {
                break;
            }
            krz krzVar3 = kscVar2.aJ[i13];
            if (krzVar3 != null && krzVar3.ar == 0) {
                if (i10 == -1) {
                    i10 = i12;
                }
                i11 = i12;
            }
        }
        krz krzVar4 = null;
        if (this.i != 0) {
            krz krzVar5 = this.a;
            ksc kscVar3 = this.h;
            krzVar5.at = kscVar3.a;
            int i14 = this.n;
            if (i2 > 0) {
                i14 += kscVar3.aC;
            }
            if (z) {
                kry kryVar = krzVar5.V;
                kryVar.l(this.l, i14);
                if (z2) {
                    krzVar5.T.l(this.j, this.p);
                }
                if (i2 > 0) {
                    this.l.d.T.l(kryVar, 0);
                }
            } else {
                kry kryVar2 = krzVar5.T;
                kryVar2.l(this.j, i14);
                if (z2) {
                    krzVar5.V.l(this.l, this.p);
                }
                if (i2 > 0) {
                    this.j.d.V.l(kryVar2, 0);
                }
            }
            int i15 = 0;
            while (i15 < i7) {
                int i16 = this.e + i15;
                if (i16 >= kscVar3.aK) {
                    return;
                }
                krz krzVar6 = kscVar3.aJ[i16];
                if (krzVar6 != null) {
                    if (i15 == 0) {
                        krzVar6.q(krzVar6.U, this.k, this.o);
                        int i17 = kscVar3.b;
                        float f = kscVar3.h;
                        if (this.e == 0) {
                            int i18 = kscVar3.d;
                            i3 = -1;
                            if (i18 != -1) {
                                f = kscVar3.j;
                            }
                            i17 = i18;
                            krzVar6.au = i17;
                            krzVar6.ap = f;
                            i15 = 0;
                        } else {
                            i3 = -1;
                        }
                        if (z2 && (i18 = kscVar3.f) != i3) {
                            f = kscVar3.aB;
                            i17 = i18;
                        }
                        krzVar6.au = i17;
                        krzVar6.ap = f;
                        i15 = 0;
                    }
                    if (i15 == i7 - 1) {
                        krzVar6.q(krzVar6.W, this.m, this.q);
                    }
                    if (krzVar4 != null) {
                        int i19 = i11 + 1;
                        kry kryVar3 = krzVar6.U;
                        int i20 = kscVar3.aD;
                        kry kryVar4 = krzVar4.W;
                        kryVar3.l(kryVar4, i20);
                        if (i15 == i10) {
                            kryVar3.g(this.o);
                        }
                        kryVar4.l(kryVar3, 0);
                        if (i15 == i19) {
                            kryVar4.g(this.q);
                        }
                    }
                    if (krzVar6 == krzVar5) {
                        krzVar4 = krzVar6;
                    } else if (z) {
                        int i21 = kscVar3.aE;
                        if (i21 == 0) {
                            krzVar6.V.l(krzVar5.V, 0);
                        } else if (i21 == 1) {
                            krzVar6.T.l(krzVar5.T, 0);
                        } else if (i21 == 2) {
                            krzVar6.T.l(krzVar5.T, 0);
                            krzVar6.V.l(krzVar5.V, 0);
                        }
                        krzVar4 = krzVar6;
                    } else {
                        int i22 = kscVar3.aE;
                        if (i22 == 0) {
                            krzVar6.T.l(krzVar5.T, 0);
                        } else if (i22 == 1) {
                            krzVar6.V.l(krzVar5.V, 0);
                        } else if (i22 == 2) {
                            if (z3) {
                                krzVar6.T.l(this.j, this.n);
                                krzVar6.V.l(this.l, this.p);
                            } else {
                                krzVar6.T.l(krzVar5.T, 0);
                                krzVar6.V.l(krzVar5.V, 0);
                            }
                        }
                        krzVar4 = krzVar6;
                    }
                }
                i15++;
            }
            return;
        }
        krz krzVar7 = this.a;
        ksc kscVar4 = this.h;
        krzVar7.au = kscVar4.b;
        int i23 = this.o;
        if (i2 > 0) {
            i23 += kscVar4.aD;
        }
        kry kryVar5 = krzVar7.U;
        kryVar5.l(this.k, i23);
        if (z2) {
            krzVar7.W.l(this.m, this.q);
        }
        if (i2 > 0) {
            this.k.d.W.l(kryVar5, 0);
        }
        if (kscVar4.aF != 3 || krzVar7.P) {
            krzVar = krzVar7;
        } else {
            for (int i24 = 0; i24 < i7; i24++) {
                int i25 = this.e + (z ? (i7 - 1) - i24 : i24);
                if (i25 >= kscVar4.aK) {
                    break;
                }
                krzVar = kscVar4.aJ[i25];
                if (krzVar.P) {
                    break;
                }
            }
            krzVar = krzVar7;
        }
        int i26 = 0;
        while (i26 < i7) {
            if (z) {
                i4 = (i7 - 1) - i26;
                z4 = true;
            } else {
                z4 = z5;
                i4 = i26;
            }
            int i27 = this.e + i4;
            if (i27 >= kscVar4.aK) {
                return;
            }
            krz krzVar8 = kscVar4.aJ[i27];
            if (krzVar8 != null) {
                int i28 = i7 - 1;
                if (i26 == 0) {
                    krzVar8.q(krzVar8.T, this.j, this.n);
                    i26 = 0;
                }
                if (i4 == 0) {
                    int i29 = kscVar4.a;
                    float f2 = z4 ? 1.0f - kscVar4.g : kscVar4.g;
                    if (this.e == 0) {
                        int i30 = kscVar4.c;
                        i5 = i29;
                        if (i30 != -1) {
                            f2 = z4 ? 1.0f - kscVar4.i : kscVar4.i;
                            i6 = i30;
                        }
                        krzVar8.at = i6;
                        krzVar8.ao = f2;
                    } else {
                        i5 = i29;
                    }
                    if (!z2 || (i6 = kscVar4.e) == -1) {
                        i6 = i5;
                    } else {
                        float f3 = kscVar4.k;
                        if (z4) {
                            f3 = 1.0f - f3;
                        }
                        f2 = f3;
                    }
                    krzVar8.at = i6;
                    krzVar8.ao = f2;
                }
                if (i26 == i28) {
                    krzVar8.q(krzVar8.V, this.l, this.p);
                }
                if (krzVar4 != null) {
                    int i31 = i11 + 1;
                    kry kryVar6 = krzVar8.T;
                    int i32 = kscVar4.aC;
                    kry kryVar7 = krzVar4.V;
                    kryVar6.l(kryVar7, i32);
                    if (i26 == i10) {
                        kryVar6.g(this.n);
                    }
                    kryVar7.l(kryVar6, 0);
                    if (i26 == i31) {
                        kryVar7.g(this.p);
                    }
                }
                if (krzVar8 != krzVar7) {
                    int i33 = kscVar4.aF;
                    c = 3;
                    if (i33 == 3) {
                        if (krzVar.P && krzVar8 != krzVar && krzVar8.P) {
                            krzVar8.X.l(krzVar.X, 0);
                        } else if (z3) {
                            krzVar8.U.l(this.k, this.o);
                            krzVar8.W.l(this.m, this.q);
                        } else {
                            krzVar8.U.l(kryVar5, 0);
                            krzVar8.W.l(krzVar7.W, 0);
                        }
                    } else if (i33 == 0) {
                        krzVar8.U.l(kryVar5, 0);
                    } else if (i33 == 1) {
                        krzVar8.W.l(krzVar7.W, 0);
                    }
                } else {
                    c = 3;
                }
                krzVar4 = krzVar8;
            } else {
                c = 3;
            }
            i26++;
            z5 = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(int i) {
        int i2 = this.g;
        if (i2 == 0) {
            return;
        }
        int i3 = this.f;
        int i4 = i / i2;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = this.e + i5;
            ksc kscVar = this.h;
            if (i6 >= kscVar.aK) {
                break;
            }
            krz krzVar = kscVar.aJ[i6];
            if (this.i == 0) {
                if (krzVar != null && krzVar.X() == 3 && krzVar.C == 0) {
                    kscVar.ak(krzVar, 1, i4, krzVar.Y(), krzVar.h());
                }
            } else if (krzVar != null && krzVar.Y() == 3 && krzVar.D == 0) {
                int i7 = i4;
                kscVar.ak(krzVar, krzVar.X(), krzVar.j(), 1, i7);
                i4 = i7;
            }
        }
        this.c = 0;
        this.d = 0;
        this.a = null;
        this.b = 0;
        int i8 = this.f;
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.e + i9;
            ksc kscVar2 = this.h;
            if (i10 >= kscVar2.aK) {
                return;
            }
            krz krzVar2 = kscVar2.aJ[i10];
            if (this.i == 0) {
                int iJ = krzVar2.j();
                int i11 = kscVar2.aC;
                if (krzVar2.ar == 8) {
                    i11 = 0;
                }
                this.c += iJ + i11;
                int iC = kscVar2.c(krzVar2, this.r);
                if (this.a == null || this.b < iC) {
                    this.a = krzVar2;
                    this.b = iC;
                    this.d = iC;
                }
            } else {
                int iAe = kscVar2.ae(krzVar2, this.r);
                int iC2 = kscVar2.c(krzVar2, this.r);
                int i12 = kscVar2.aD;
                if (krzVar2.ar == 8) {
                    i12 = 0;
                }
                this.d += iC2 + i12;
                if (this.a == null || this.b < iAe) {
                    this.a = krzVar2;
                    this.b = iAe;
                    this.c = iAe;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(int i, kry kryVar, kry kryVar2, kry kryVar3, kry kryVar4, int i2, int i3, int i4, int i5, int i6) {
        this.i = i;
        this.j = kryVar;
        this.k = kryVar2;
        this.l = kryVar3;
        this.m = kryVar4;
        this.n = i2;
        this.o = i3;
        this.p = i4;
        this.q = i5;
        this.r = i6;
    }
}
