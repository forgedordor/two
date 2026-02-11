package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class npw implements nnr {
    private nnu f;
    private boolean h;
    private long i;
    private int j;
    private int k;
    private int l;
    private long m;
    private boolean n;
    private npv o;
    private nqa p;
    private final mfr a = new mfr(4);
    private final mfr b = new mfr(9);
    private final mfr c = new mfr(11);
    private final mfr d = new mfr();
    private final npx e = new npx();
    private int g = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final mfr h(nns nnsVar) {
        mfr mfrVar = this.d;
        if (this.l > mfrVar.b()) {
            int iB = mfrVar.b();
            mfrVar.I(new byte[Math.max(iB + iB, this.l)], 0);
        } else {
            mfrVar.K(0);
        }
        mfrVar.J(this.l);
        nnsVar.j(mfrVar.a, 0, this.l);
        return mfrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i() {
        if (this.n) {
            return;
        }
        this.f.w(new nop(-9223372036854775807L));
        this.n = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0009 A[SYNTHETIC] */
    @Override // defpackage.nnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(nns nnsVar, non nonVar) {
        boolean zC;
        boolean z;
        mee.g(this.f);
        while (true) {
            int i = this.g;
            int i2 = 8;
            if (i == 1) {
                mfr mfrVar = this.b;
                if (!nnsVar.o(mfrVar.a, 0, 9, true)) {
                    return -1;
                }
                mfrVar.K(0);
                mfrVar.L(4);
                int iJ = mfrVar.j();
                int i3 = iJ & 4;
                int i4 = iJ & 1;
                if (i3 != 0 && this.o == null) {
                    this.o = new npv(this.f.p(8, 1));
                }
                if (i4 != 0 && this.p == null) {
                    this.p = new nqa(this.f.p(9, 2));
                }
                this.f.r();
                this.j = mfrVar.e() - 5;
                this.g = 2;
            } else if (i == 2) {
                nnsVar.l(this.j);
                this.j = 0;
                this.g = 3;
            } else if (i == 3) {
                mfr mfrVar2 = this.c;
                if (!nnsVar.o(mfrVar2.a, 0, 11, true)) {
                    return -1;
                }
                mfrVar2.K(0);
                this.k = mfrVar2.j();
                this.l = mfrVar2.l();
                this.m = mfrVar2.l();
                this.m = (this.m | (mfrVar2.j() << 24)) * 1000;
                mfrVar2.L(3);
                this.g = 4;
            } else {
                if (i != 4) {
                    throw new IllegalStateException();
                }
                long j = this.h ? this.i + this.m : this.e.a == -9223372036854775807L ? 0L : this.m;
                int i5 = this.k;
                if (i5 == 8) {
                    if (this.o != null) {
                        i();
                        zC = this.o.c(h(nnsVar), j);
                    }
                    z = true;
                    if (!this.h && zC) {
                        this.h = true;
                        this.i = this.e.a != -9223372036854775807L ? -this.m : 0L;
                    }
                    this.j = 4;
                    this.g = 2;
                    if (!z) {
                        return 0;
                    }
                } else {
                    i2 = i5;
                }
                if (i2 == 9) {
                    if (this.p != null) {
                        i();
                        zC = this.p.c(h(nnsVar), j);
                        z = true;
                    }
                    nnsVar.l(this.l);
                    zC = false;
                    z = false;
                } else {
                    if (i2 == 18 && !this.n) {
                        npx npxVar = this.e;
                        zC = npxVar.c(h(nnsVar), j);
                        long j2 = npxVar.a;
                        if (j2 != -9223372036854775807L) {
                            this.f.w(new noi(npxVar.c, npxVar.b, j2));
                            this.n = true;
                        }
                        z = true;
                    }
                    nnsVar.l(this.l);
                    zC = false;
                    z = false;
                }
                if (!this.h) {
                    this.h = true;
                    this.i = this.e.a != -9223372036854775807L ? -this.m : 0L;
                }
                this.j = 4;
                this.g = 2;
                if (!z) {
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void c(nnu nnuVar) {
        this.f = nnuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void e(long j, long j2) {
        if (j == 0) {
            this.g = 1;
            this.h = false;
        } else {
            this.g = 3;
        }
        this.j = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final boolean f(nns nnsVar) {
        mfr mfrVar = this.a;
        nnsVar.i(mfrVar.a, 0, 3);
        mfrVar.K(0);
        if (mfrVar.l() != 4607062) {
            return false;
        }
        nnsVar.i(mfrVar.a, 0, 2);
        mfrVar.K(0);
        if ((mfrVar.n() & 250) != 0) {
            return false;
        }
        nnsVar.i(mfrVar.a, 0, 4);
        mfrVar.K(0);
        int iE = mfrVar.e();
        nnsVar.k();
        nnsVar.g(iE);
        nnsVar.i(mfrVar.a, 0, 4);
        mfrVar.K(0);
        return mfrVar.e() == 0;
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
