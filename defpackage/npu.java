package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class npu implements nnr {
    private final byte[] a;
    private final mfr b;
    private final nnx c;
    private nnu d;
    private nox e;
    private int f;
    private mbt g;
    private noc h;
    private int i;
    private int j;
    private npt k;
    private int l;
    private long m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public npu() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long h(mfr mfrVar, boolean z) {
        boolean zC;
        mee.f(this.h);
        int i = mfrVar.b;
        while (i <= mfrVar.c - 16) {
            mfrVar.K(i);
            noc nocVar = this.h;
            int i2 = this.j;
            nnx nnxVar = this.c;
            if (nny.c(mfrVar, nocVar, i2, nnxVar)) {
                mfrVar.K(i);
                return nnxVar.a;
            }
            i++;
        }
        if (!z) {
            mfrVar.K(i);
            return -1L;
        }
        while (true) {
            int i3 = mfrVar.c;
            if (i > i3 - this.i) {
                mfrVar.K(i3);
                return -1L;
            }
            mfrVar.K(i);
            try {
                zC = nny.c(mfrVar, this.h, this.j, this.c);
            } catch (IndexOutOfBoundsException unused) {
                zC = false;
            }
            if (mfrVar.b <= mfrVar.c && zC) {
                mfrVar.K(i);
                return this.c.a;
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i() {
        long j = this.m * 1000000;
        noc nocVar = this.h;
        String str = mgb.a;
        this.e.o(j / nocVar.e, 1, this.l, 0, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r25v0, resolved type: nns */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0286 A[LOOP:0: B:74:0x016a->B:91:0x0286, LOOP_END] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // defpackage.nnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(nns nnsVar, non nonVar) throws mby {
        int i;
        boolean z;
        noc nocVar;
        noq nopVar;
        boolean z2;
        int i2 = this.f;
        ?? r4 = 0;
        if (i2 == 0) {
            nnsVar.k();
            long jE = nnsVar.e();
            mbt mbtVarA = nnz.a(nnsVar, true);
            nnsVar.l((int) (nnsVar.e() - jE));
            this.g = mbtVarA;
            this.f = 1;
            return 0;
        }
        if (i2 == 1) {
            nnsVar.i(this.a, 0, 42);
            nnsVar.k();
            this.f = 2;
            return 0;
        }
        int i3 = 3;
        if (i2 == 2) {
            mfr mfrVar = new mfr(4);
            nnsVar.j(mfrVar.a, 0, 4);
            if (mfrVar.r() != 1716281667) {
                throw new mby("Failed to read FLAC stream marker.", null, true, 1);
            }
            this.f = 3;
            return 0;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                nnsVar.k();
                mfr mfrVar2 = new mfr(2);
                nnsVar.i(mfrVar2.a, 0, 2);
                int iN = mfrVar2.n();
                if ((iN >> 2) != 16382) {
                    nnsVar.k();
                    throw new mby("First frame does not start with sync code.", null, true, 1);
                }
                nnsVar.k();
                this.j = iN;
                nnu nnuVar = this.d;
                String str = mgb.a;
                nni nniVar = (nni) nnsVar;
                long j = nniVar.b;
                long j2 = nniVar.a;
                mee.f(this.h);
                noc nocVar2 = this.h;
                if (nocVar2.k != null) {
                    nopVar = new noa(nocVar2, j);
                } else if (j2 == -1 || nocVar2.j <= 0) {
                    nopVar = new nop(nocVar2.a());
                } else {
                    npt nptVar = new npt(nocVar2, this.j, j, j2);
                    this.k = nptVar;
                    nopVar = nptVar.a;
                }
                nnuVar.w(nopVar);
                this.f = 5;
                return 0;
            }
            mee.f(this.e);
            mee.f(this.h);
            npt nptVar2 = this.k;
            if (nptVar2 != null && nptVar2.c()) {
                return nptVar2.a(nnsVar, nonVar);
            }
            if (this.m == -1) {
                noc nocVar3 = this.h;
                nnsVar.k();
                nnsVar.g(1);
                byte[] bArr = new byte[1];
                nnsVar.i(bArr, 0, 1);
                int i4 = bArr[0] & 1;
                boolean z3 = 1 == i4;
                nnsVar.g(2);
                int i5 = 1 != i4 ? 6 : 7;
                mfr mfrVar3 = new mfr(i5);
                mfrVar3.J(nnv.a(nnsVar, mfrVar3.a, 0, i5));
                nnsVar.k();
                nnx nnxVar = new nnx();
                if (!nny.b(mfrVar3, nocVar3, z3, nnxVar)) {
                    throw new mby(null, null, true, 1);
                }
                this.m = nnxVar.a;
                return 0;
            }
            mfr mfrVar4 = this.b;
            int i6 = mfrVar4.c;
            if (i6 < 32768) {
                int iA = nnsVar.a(mfrVar4.a, i6, 32768 - i6);
                z2 = iA == -1;
                if (!z2) {
                    mfrVar4.J(i6 + iA);
                } else if (mfrVar4.a() == 0) {
                    i();
                    return -1;
                }
            } else {
                z2 = false;
            }
            int i7 = mfrVar4.b;
            int i8 = this.l;
            int i9 = this.i;
            if (i8 < i9) {
                mfrVar4.L(Math.min(i9 - i8, mfrVar4.a()));
            }
            long jH = h(mfrVar4, z2);
            int i10 = mfrVar4.b - i7;
            mfrVar4.K(i7);
            this.e.m(mfrVar4, i10);
            this.l += i10;
            if (jH != -1) {
                i();
                this.l = 0;
                this.m = jH;
            }
            int length = mfrVar4.a.length - mfrVar4.c;
            if (mfrVar4.a() >= 16 || length >= 16) {
                return 0;
            }
            int iA2 = mfrVar4.a();
            byte[] bArr2 = mfrVar4.a;
            System.arraycopy(bArr2, mfrVar4.b, bArr2, 0, iA2);
            mfrVar4.K(0);
            mfrVar4.J(iA2);
            return 0;
        }
        noc nocVarE = this.h;
        while (true) {
            nnsVar.k();
            mfq mfqVar = new mfq(new byte[4]);
            nnsVar.i(mfqVar.a, r4, 4);
            boolean zP = mfqVar.p();
            int iD = mfqVar.d(7);
            int iD2 = mfqVar.d(24) + 4;
            if (iD == 0) {
                byte[] bArr3 = new byte[38];
                nnsVar.j(bArr3, r4, 38);
                nocVarE = new noc(bArr3, 4);
            } else {
                if (nocVarE == null) {
                    throw new IllegalArgumentException();
                }
                if (iD == i3) {
                    mfr mfrVar5 = new mfr(iD2);
                    nnsVar.j(mfrVar5.a, r4, iD2);
                    nocVarE = nocVarE.e(nnz.b(mfrVar5));
                } else {
                    if (iD == 4) {
                        mfr mfrVar6 = new mfr(iD2);
                        nnsVar.j(mfrVar6.a, r4, iD2);
                        mfrVar6.L(4);
                        nocVar = new noc(nocVarE.a, nocVarE.b, nocVarE.c, nocVarE.d, nocVarE.e, nocVarE.g, nocVarE.h, nocVarE.j, nocVarE.k, nocVarE.d(npd.b(Arrays.asList(npd.c(mfrVar6, r4, r4).a))));
                        i = r4;
                        z = zP;
                    } else if (iD == 6) {
                        mfr mfrVar7 = new mfr(iD2);
                        nnsVar.j(mfrVar7.a, r4, iD2);
                        mfrVar7.L(4);
                        i = r4;
                        z = zP;
                        nocVar = new noc(nocVarE.a, nocVarE.b, nocVarE.c, nocVarE.d, nocVarE.e, nocVarE.g, nocVarE.h, nocVarE.j, nocVarE.k, nocVarE.d(new mbt(ekgb.r(nqs.d(mfrVar7)))));
                    } else {
                        i = r4;
                        z = zP;
                        nnsVar.l(iD2);
                        String str2 = mgb.a;
                        this.h = nocVarE;
                        if (z) {
                            mee.f(nocVarE);
                            this.i = Math.max(this.h.c, 6);
                            mau mauVarC = this.h.c(this.a, this.g);
                            nox noxVar = this.e;
                            mat matVar = new mat(mauVarC);
                            matVar.a("audio/flac");
                            noxVar.i(new mau(matVar));
                            nox noxVar2 = this.e;
                            this.h.a();
                            noxVar2.v();
                            this.f = 4;
                            return i;
                        }
                        r4 = i;
                        i3 = 3;
                    }
                    nocVarE = nocVar;
                    String str22 = mgb.a;
                    this.h = nocVarE;
                    if (z) {
                    }
                }
            }
            i = r4;
            z = zP;
            String str222 = mgb.a;
            this.h = nocVarE;
            if (z) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void c(nnu nnuVar) {
        this.d = nnuVar;
        this.e = nnuVar.p(0, 1);
        nnuVar.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void e(long j, long j2) {
        if (j == 0) {
            this.f = 0;
        } else {
            npt nptVar = this.k;
            if (nptVar != null) {
                nptVar.b(j2);
            }
        }
        this.m = j2 != 0 ? -1L : 0L;
        this.l = 0;
        this.b.G(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final boolean f(nns nnsVar) {
        nnz.a(nnsVar, false);
        mfr mfrVar = new mfr(4);
        nnsVar.i(mfrVar.a, 0, 4);
        return mfrVar.r() == 1716281667;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final /* synthetic */ List x() {
        int i = ekgb.d;
        return ekoe.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public npu(byte[] bArr) {
        this.a = new byte[42];
        this.b = new mfr(new byte[32768], 0);
        this.c = new nnx();
        this.f = 0;
    }

    @Override // defpackage.nnr
    public final void d() {
    }

    @Override // defpackage.nnr
    public final /* synthetic */ void g() {
    }
}
