package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nuf implements nnr {
    private nnu a;
    private num b;
    private boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean h(nns nnsVar) {
        nuh nuhVar = new nuh();
        if (nuhVar.b(nnsVar, true) && (nuhVar.a & 2) == 2) {
            int iMin = Math.min(nuhVar.e, 8);
            mfr mfrVar = new mfr(iMin);
            nnsVar.i(mfrVar.a, 0, iMin);
            i(mfrVar);
            if (mfrVar.a() >= 5 && mfrVar.j() == 127 && mfrVar.r() == 1179402563) {
                this.b = new nue();
            } else {
                i(mfrVar);
                if (npd.d(1, mfrVar, true)) {
                    this.b = new nuo();
                } else {
                    i(mfrVar);
                    if (nuj.d(mfrVar, nuj.a)) {
                        this.b = new nuj();
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void i(mfr mfrVar) {
        mfrVar.K(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015e  */
    @Override // defpackage.nnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(nns nnsVar, non nonVar) throws mby {
        mfr mfrVar;
        int i;
        byte[] bArr;
        mee.g(this.a);
        if (this.b == null) {
            if (!h(nnsVar)) {
                throw new mby("Failed to determine bitstream type", null, true, 1);
            }
            nnsVar.k();
        }
        if (!this.c) {
            nox noxVarP = this.a.p(0, 1);
            this.a.r();
            num numVar = this.b;
            numVar.d = this.a;
            numVar.c = noxVarP;
            numVar.b(true);
            this.c = true;
        }
        num numVar2 = this.b;
        mee.g(numVar2.c);
        String str = mgb.a;
        int i2 = numVar2.i;
        if (i2 != 0) {
            if (i2 == 1) {
                nnsVar.l((int) numVar2.g);
                numVar2.i = 2;
                return 0;
            }
            if (i2 != 2) {
                return -1;
            }
            long jA = numVar2.e.a(nnsVar);
            if (jA >= 0) {
                nonVar.a = jA;
                return 1;
            }
            if (jA < -1) {
                numVar2.g(-(jA + 2));
            }
            if (!numVar2.m) {
                noq noqVarB = numVar2.e.b();
                mee.g(noqVarB);
                numVar2.d.w(noqVarB);
                nox noxVar = numVar2.c;
                noqVarB.w();
                noxVar.v();
                numVar2.m = true;
            }
            if (numVar2.l <= 0 && !numVar2.b.a(nnsVar)) {
                numVar2.i = 3;
                return -1;
            }
            numVar2.l = 0L;
            mfr mfrVar2 = numVar2.b.b;
            long jA2 = numVar2.a(mfrVar2);
            if (jA2 >= 0) {
                long j = numVar2.h;
                if (j + jA2 >= numVar2.f) {
                    long jE = numVar2.e(j);
                    numVar2.c.m(mfrVar2, mfrVar2.c);
                    numVar2.c.o(jE, 1, mfrVar2.c, 0, null);
                    numVar2.f = -1L;
                }
            }
            numVar2.h += jA2;
            return 0;
        }
        while (true) {
            nug nugVar = numVar2.b;
            if (!nugVar.a(nnsVar)) {
                numVar2.i = 3;
                return -1;
            }
            nni nniVar = (nni) nnsVar;
            long j2 = nniVar.b;
            long j3 = numVar2.g;
            numVar2.l = j2 - j3;
            mfr mfrVar3 = nugVar.b;
            if (numVar2.c(mfrVar3, j3, numVar2.k)) {
                numVar2.g = nniVar.b;
            } else {
                mau mauVar = numVar2.k.a;
                numVar2.j = mauVar.H;
                if (!numVar2.n) {
                    numVar2.c.i(mauVar);
                    numVar2.n = true;
                }
                nui nuiVar = numVar2.k.b;
                if (nuiVar != null) {
                    numVar2.e = nuiVar;
                } else {
                    long j4 = nniVar.a;
                    if (j4 != -1) {
                        nuh nuhVar = nugVar.a;
                        boolean z = (nuhVar.a & 4) != 0;
                        long j5 = numVar2.g;
                        int i3 = nuhVar.d + nuhVar.e;
                        long j6 = nuhVar.b;
                        mfrVar = mfrVar3;
                        i = 2;
                        numVar2.e = new nuc(numVar2, j5, j4, i3, j6, z);
                        numVar2.i = i;
                        bArr = mfrVar.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        mfrVar.I(Arrays.copyOf(bArr, Math.max(65025, mfrVar.c)), mfrVar.c);
                        return 0;
                    }
                    numVar2.e = new nul();
                }
                i = 2;
                mfrVar = mfrVar3;
                numVar2.i = i;
                bArr = mfrVar.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void c(nnu nnuVar) {
        this.a = nnuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void e(long j, long j2) {
        num numVar = this.b;
        if (numVar != null) {
            nug nugVar = numVar.b;
            nugVar.a.a();
            nugVar.b.G(0);
            nugVar.c = -1;
            nugVar.d = false;
            if (j == 0) {
                numVar.b(!numVar.m);
                return;
            }
            if (numVar.i != 0) {
                numVar.f = numVar.f(j2);
                nui nuiVar = numVar.e;
                String str = mgb.a;
                nuiVar.c(numVar.f);
                numVar.i = 2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final boolean f(nns nnsVar) {
        try {
            return h(nnsVar);
        } catch (mby unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final /* synthetic */ List x() {
        int i = ekgb.d;
        return ekoe.a;
    }

    @Override // defpackage.nnr
    public final void d() {
    }

    @Override // defpackage.nnr
    public final /* synthetic */ void g() {
    }
}
