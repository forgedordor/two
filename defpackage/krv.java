package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class krv extends kse {
    public int a = 0;
    public boolean b = true;
    public int c = 0;
    boolean d = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e4 A[PHI: r14
      0x00e4: PHI (r14v8 boolean) = (r14v2 boolean), (r14v9 boolean) binds: [B:74:0x00df, B:76:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ed  */
    @Override // defpackage.krz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(kqe kqeVar, boolean z) {
        boolean z2;
        int i;
        int i2;
        int i3;
        kry[] kryVarArr = this.ab;
        kry kryVar = this.T;
        kryVarArr[0] = kryVar;
        kry kryVar2 = this.U;
        int i4 = 2;
        kryVarArr[2] = kryVar2;
        kry kryVar3 = this.V;
        kryVarArr[1] = kryVar3;
        kry kryVar4 = this.W;
        kryVarArr[3] = kryVar4;
        int i5 = 0;
        while (true) {
            int length = kryVarArr.length;
            if (i5 >= 6) {
                break;
            }
            kry kryVar5 = kryVarArr[i5];
            kryVar5.h = kqeVar.b(kryVar5);
            i5++;
        }
        int i6 = this.a;
        if (i6 < 0 || i6 >= 4) {
            return;
        }
        kry kryVar6 = kryVarArr[i6];
        if (!this.d) {
            c();
        }
        if (this.d) {
            this.d = false;
            int i7 = this.a;
            if (i7 == 0 || i7 == 1) {
                kqeVar.f(kryVar.h, this.aj);
                kqeVar.f(kryVar3.h, this.aj);
                return;
            } else {
                if (i7 == 2 || i7 == 3) {
                    kqeVar.f(kryVar2.h, this.ak);
                    kqeVar.f(kryVar4.h, this.ak);
                    return;
                }
                return;
            }
        }
        for (int i8 = 0; i8 < this.aM; i8++) {
            krz krzVar = this.aL[i8];
            if ((this.b || krzVar.ay()) && ((((i2 = this.a) == 0 || i2 == 1) && krzVar.X() == 3 && krzVar.T.e != null && krzVar.V.e != null) || (((i3 = this.a) == 2 || i3 == 3) && krzVar.Y() == 3 && krzVar.U.e != null && krzVar.W.e != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = kryVar.h() || kryVar3.h();
        boolean z4 = kryVar2.h() || kryVar4.h();
        if (!z2) {
            int i9 = this.a;
            i = 5;
            if (i9 != 0) {
                if (i9 != 2) {
                    if ((i9 == 1 || !z3) && (i9 != 3 || !z4)) {
                    }
                } else if (!z4) {
                    z4 = false;
                    i = i9 == 1 ? 4 : 4;
                }
            } else if (!z3) {
                i9 = 0;
                z3 = false;
                if (i9 != 2) {
                }
            }
        }
        int i10 = 0;
        while (i10 < this.aM) {
            krz krzVar2 = this.aL[i10];
            if (this.b || krzVar2.ay()) {
                kry[] kryVarArr2 = krzVar2.ab;
                kqj kqjVarB = kqeVar.b(kryVarArr2[this.a]);
                int i11 = this.a;
                kry kryVar7 = kryVarArr2[i11];
                kryVar7.h = kqjVarB;
                kry kryVar8 = kryVar7.e;
                int i12 = (kryVar8 == null || kryVar8.d != this) ? 0 : kryVar7.f;
                if (i11 == 0 || i11 == i4) {
                    kqj kqjVar = kryVar6.h;
                    int i13 = this.c - i12;
                    kqc kqcVarA = kqeVar.a();
                    kqj kqjVarC = kqeVar.c();
                    kqjVarC.e = 0;
                    kqcVarA.i(kqjVar, kqjVarB, kqjVarC, i13);
                    kqeVar.e(kqcVarA);
                } else {
                    kqj kqjVar2 = kryVar6.h;
                    int i14 = this.c + i12;
                    kqc kqcVarA2 = kqeVar.a();
                    kqj kqjVarC2 = kqeVar.c();
                    kqjVarC2.e = 0;
                    kqcVarA2.h(kqjVar2, kqjVarB, kqjVarC2, i14);
                    kqeVar.e(kqcVarA2);
                }
                kqeVar.m(kryVar6.h, kqjVarB, this.c + i12, i);
            }
            i10++;
            i4 = 2;
        }
        int i15 = this.a;
        if (i15 == 0) {
            kqeVar.m(kryVar3.h, kryVar.h, 0, 8);
            kqeVar.m(kryVar.h, this.ae.V.h, 0, 4);
            kqeVar.m(kryVar.h, this.ae.T.h, 0, 0);
            return;
        }
        if (i15 == 1) {
            kqeVar.m(kryVar.h, kryVar3.h, 0, 8);
            kqeVar.m(kryVar.h, this.ae.T.h, 0, 4);
            kqeVar.m(kryVar.h, this.ae.V.h, 0, 0);
        } else if (i15 == 2) {
            kqeVar.m(kryVar4.h, kryVar2.h, 0, 8);
            kqeVar.m(kryVar2.h, this.ae.W.h, 0, 4);
            kqeVar.m(kryVar2.h, this.ae.U.h, 0, 0);
        } else if (i15 == 3) {
            kqeVar.m(kryVar2.h, kryVar4.h, 0, 8);
            kqeVar.m(kryVar2.h, this.ae.U.h, 0, 4);
            kqeVar.m(kryVar2.h, this.ae.W.h, 0, 0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.krz
    public final boolean ay() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method krz.b()V */
    public final int b() {
        int i = this.a;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        boolean z = true;
        while (true) {
            i = this.aM;
            if (i4 >= i) {
                break;
            }
            krz krzVar = this.aL[i4];
            if ((this.b || krzVar.ay()) && ((((i2 = this.a) == 0 || i2 == 1) && !krzVar.e()) || (((i3 = this.a) == 2 || i3 == 3) && !krzVar.f()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.aM; i5++) {
            krz krzVar2 = this.aL[i5];
            if (this.b || krzVar2.ay()) {
                if (!z2) {
                    int i6 = this.a;
                    if (i6 == 0) {
                        iMax = krzVar2.V(2).a();
                    } else if (i6 == 1) {
                        iMax = krzVar2.V(4).a();
                    } else if (i6 == 2) {
                        iMax = krzVar2.V(3).a();
                    } else if (i6 == 3) {
                        iMax = krzVar2.V(5).a();
                    }
                }
                int i7 = this.a;
                if (i7 == 0) {
                    iMax = Math.min(iMax, krzVar2.V(2).a());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, krzVar2.V(4).a());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, krzVar2.V(3).a());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, krzVar2.V(5).a());
                }
                z2 = true;
            }
        }
        int i8 = iMax + this.c;
        int i9 = this.a;
        if (i9 == 0 || i9 == 1) {
            A(i8, i8);
        } else {
            B(i8, i8);
        }
        this.d = true;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.krz
    public final boolean e() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.krz
    public final boolean f() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.krz
    public final String toString() {
        String strConcat = "[Barrier] " + this.as + " {";
        for (int i = 0; i < this.aM; i++) {
            krz krzVar = this.aL[i];
            if (i > 0) {
                strConcat = strConcat.concat(", ");
            }
            strConcat = strConcat.concat(String.valueOf(krzVar.as));
        }
        return strConcat.concat("}");
    }
}
