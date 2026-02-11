package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class kta implements ksn {
    public int c;
    public krz d;
    ksw e;
    protected int k;
    public final ksq f = new ksq(this);
    public int g = 0;
    public boolean h = false;
    public final ksp i = new ksp(this);
    public final ksp j = new ksp(this);
    protected int l = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kta(krz krzVar) {
        this.d = krzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static final void j(ksp kspVar, ksp kspVar2, int i) {
        kspVar.k.add(kspVar2);
        kspVar.e = i;
        kspVar2.j.add(kspVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static final ksp k(kry kryVar) {
        kry kryVar2 = kryVar.e;
        if (kryVar2 == null) {
            return null;
        }
        int i = kryVar2.i;
        krz krzVar = kryVar2.d;
        int i2 = i - 1;
        if (i2 == 1) {
            return krzVar.o.i;
        }
        if (i2 == 2) {
            return krzVar.p.i;
        }
        if (i2 == 3) {
            return krzVar.o.j;
        }
        if (i2 == 4) {
            return krzVar.p.j;
        }
        if (i2 != 5) {
            return null;
        }
        return krzVar.p.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static final ksp l(kry kryVar, int i) {
        kry kryVar2 = kryVar.e;
        if (kryVar2 == null) {
            return null;
        }
        krz krzVar = kryVar2.d;
        kta ktaVar = i == 0 ? krzVar.o : krzVar.p;
        int i2 = kryVar2.i - 1;
        if (i2 == 1 || i2 == 2) {
            return ktaVar.i;
        }
        if (i2 == 3 || i2 == 4) {
            return ktaVar.j;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public long a() {
        if (this.f.i) {
            return r0.f;
        }
        return 0L;
    }

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public abstract boolean e();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ksn
    public void f() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final int h(int i, int i2) {
        if (i2 == 0) {
            krz krzVar = this.d;
            int i3 = krzVar.G;
            int iMax = Math.max(krzVar.F, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax != i) {
                return iMax;
            }
        } else {
            krz krzVar2 = this.d;
            int i4 = krzVar2.J;
            int iMax2 = Math.max(krzVar2.I, i);
            if (i4 > 0) {
                iMax2 = Math.min(i4, i);
            }
            if (iMax2 != i) {
                return iMax2;
            }
        }
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void i(ksp kspVar, ksp kspVar2, int i, ksq ksqVar) {
        List list = kspVar.k;
        list.add(kspVar2);
        list.add(this.f);
        kspVar.g = i;
        kspVar.h = ksqVar;
        kspVar2.j.add(kspVar);
        ksqVar.j.add(kspVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a4 A[PHI: r9
      0x00a4: PHI (r9v3 int) = (r9v2 int), (r9v5 int) binds: [B:44:0x008c, B:32:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void m(kry kryVar, kry kryVar2, int i) {
        kta ktaVar;
        kta ktaVar2;
        ksp kspVarK = k(kryVar);
        ksp kspVarK2 = k(kryVar2);
        if (kspVarK.i && kspVarK2.i) {
            int iB = kspVarK.f + kryVar.b();
            int iB2 = kspVarK2.f - kryVar2.b();
            ksq ksqVar = this.f;
            int i2 = iB2 - iB;
            if (!ksqVar.i && this.k == 3) {
                int i3 = this.c;
                if (i3 != 0) {
                    int i4 = 1;
                    if (i3 != 1) {
                        int i5 = 0;
                        if (i3 == 2) {
                            krz krzVar = this.d;
                            krz krzVar2 = krzVar.ae;
                            if (krzVar2 != null) {
                                if (i == 0) {
                                    ktaVar = krzVar2.o;
                                    i4 = 0;
                                } else {
                                    ktaVar = krzVar2.p;
                                    i5 = 1;
                                }
                                if (ktaVar.f.i) {
                                    ksqVar.c(h((int) ((r15.f * (i4 == 0 ? krzVar.H : krzVar.K)) + 0.5f), i4));
                                    i = i4;
                                }
                            }
                        } else if (i3 == 3) {
                            krz krzVar3 = this.d;
                            ksv ksvVar = krzVar3.o;
                            if (ksvVar.k == 3 && ksvVar.c == 3) {
                                ksx ksxVar = krzVar3.p;
                                if (ksxVar.k != 3 || ksxVar.c != 3) {
                                }
                            } else {
                                if (i == 0) {
                                    i = 0;
                                    ktaVar2 = krzVar3.p;
                                } else {
                                    i = 1;
                                    i5 = 1;
                                    ktaVar2 = ksvVar;
                                }
                                if (ktaVar2.f.i) {
                                    float f = krzVar3.ah;
                                    ksqVar.c(i == 1 ? (int) ((r6.f / f) + 0.5f) : (int) ((f * r6.f) + 0.5f));
                                } else {
                                    i = i5;
                                }
                            }
                        }
                    } else {
                        ksqVar.c(Math.min(h(ksqVar.m, i), i2));
                    }
                } else {
                    ksqVar.c(h(i2, i));
                }
            }
            if (ksqVar.i) {
                if (ksqVar.f == i2) {
                    this.i.c(iB);
                    this.j.c(iB2);
                    return;
                }
                float f2 = i == 0 ? this.d.ao : this.d.ap;
                if (kspVarK == kspVarK2) {
                    iB = kspVarK.f;
                    iB2 = kspVarK2.f;
                    f2 = 0.5f;
                }
                ksp kspVar = this.i;
                kspVar.c((int) (iB + 0.5f + (((iB2 - iB) - r4) * f2)));
                this.j.c(kspVar.f + ksqVar.f);
            }
        }
    }
}
