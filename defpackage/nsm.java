package defpackage;

import java.io.EOFException;
import java.math.RoundingMode;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nsm implements nnr {
    public boolean a;
    private final mfr b;
    private final noj c;
    private final nof d;
    private final noh e;
    private final nox f;
    private nnu g;
    private nox h;
    private nox i;
    private int j;
    private mbt k;
    private long l;
    private long m;
    private long n;
    private long o;
    private int p;
    private nso q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nsm() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r3v46. Raw type applied. Possible types: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36, types: [noq, nso] */
    /* JADX WARN: Type inference failed for: r3v38, types: [nsn] */
    /* JADX WARN: Type inference failed for: r5v18, types: [nnu] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int h(nns nnsVar) throws Throwable {
        long j;
        Throwable th;
        int i;
        long[] jArr;
        mfr mfrVar;
        int i2;
        int i3;
        long j2;
        Object nsjVar;
        mbt mbtVar;
        Object nslVar;
        ?? nsjVar2;
        long jW;
        long j3;
        long jMax;
        int iJ;
        Object nspVar;
        if (this.j == 0) {
            try {
                m(nnsVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.q == null) {
            noj nojVar = this.c;
            mfr mfrVar2 = new mfr(nojVar.c);
            nnsVar.i(mfrVar2.a, 0, nojVar.c);
            if ((nojVar.a & 1) != 0) {
                i = nojVar.e != 1 ? 36 : 21;
                long j4 = 0;
                j = -9223372036854775807L;
                if (mfrVar2.c < i + 4) {
                    mfrVar2.K(i);
                    int iE = mfrVar2.e();
                    if (iE != 1483304551) {
                        if (iE == 1231971951) {
                            iE = 1231971951;
                        } else if (mfrVar2.c >= 40) {
                            mfrVar2.K(36);
                            iE = mfrVar2.e() == 1447187017 ? 1447187017 : 0;
                        }
                    }
                    if (iE == 1231971951) {
                        th = null;
                        int iE2 = mfrVar2.e();
                        int iM = (iE2 & 1) != 0 ? mfrVar2.m() : -1;
                        long jR = (iE2 & 2) != 0 ? mfrVar2.r() : -1L;
                        if ((iE2 & 4) == 4) {
                            long[] jArr2 = new long[100];
                            for (int i4 = 0; i4 < 100; i4++) {
                                jArr2[i4] = mfrVar2.j();
                            }
                            jArr = jArr2;
                        } else {
                            jArr = null;
                        }
                        if ((iE2 & 8) != 0) {
                            mfrVar = mfrVar2;
                            mfrVar.L(4);
                        } else {
                            mfrVar = mfrVar2;
                        }
                        if (mfrVar.a() >= 24) {
                            mfrVar.L(21);
                            int iL = mfrVar.l();
                            i3 = iL >> 12;
                            i2 = iL & 4095;
                        } else {
                            i2 = -1;
                            i3 = -1;
                        }
                        long j5 = iM;
                        noj nojVar2 = new noj(nojVar);
                        nof nofVar = this.d;
                        if (!nofVar.a() && i3 != -1) {
                            nofVar.a = i3;
                            nofVar.b = i2;
                        }
                        nni nniVar = (nni) nnsVar;
                        long j6 = nniVar.b;
                        long j7 = nniVar.a;
                        if (j7 != -1 && jR != -1) {
                            long j8 = j6 + jR;
                            if (j7 != j8) {
                                mff.e("Mp3Extractor", "Data size mismatch between stream (" + j7 + ") and Xing frame (" + j8 + "), using Xing value.");
                            }
                        }
                        nnsVar.l(nojVar.c);
                        if (iE == 1483304551) {
                            long jA = nsq.a(nojVar2, j5);
                            nsjVar = jA == -9223372036854775807L ? null : new nsr(j6, nojVar2.c, jA, nojVar2.f, jR, jArr);
                            mbtVar = this.k;
                            nni nniVar2 = (nni) nnsVar;
                            long j9 = nniVar2.b;
                            if (mbtVar == null) {
                                int iA = mbtVar.a();
                                for (int i5 = 0; i5 < iA; i5++) {
                                    mbs mbsVarB = mbtVar.b(i5);
                                    if (mbsVarB instanceof nrj) {
                                        nrj nrjVar = (nrj) mbsVarB;
                                        int iA2 = mbtVar.a();
                                        int i6 = 0;
                                        while (true) {
                                            if (i6 >= iA2) {
                                                jW = -9223372036854775807L;
                                                break;
                                            }
                                            mbs mbsVarB2 = mbtVar.b(i6);
                                            if (mbsVarB2 instanceof nrl) {
                                                nrl nrlVar = (nrl) mbsVarB2;
                                                if (nrlVar.f.equals("TLEN")) {
                                                    jW = mgb.w(Long.parseLong((String) nrlVar.b.get(0)));
                                                    break;
                                                }
                                            }
                                            i6++;
                                        }
                                        int[] iArr = nrjVar.d;
                                        int length = iArr.length;
                                        int i7 = length + 1;
                                        long[] jArr3 = new long[i7];
                                        long[] jArr4 = new long[i7];
                                        jArr3[0] = j9;
                                        jArr4[0] = 0;
                                        int i8 = 1;
                                        while (i8 <= length) {
                                            int i9 = i8 - 1;
                                            j9 += nrjVar.b + iArr[i9];
                                            j4 += nrjVar.c + nrjVar.e[i9];
                                            jArr3[i8] = j9;
                                            jArr4[i8] = j4;
                                            i8++;
                                            iArr = iArr;
                                        }
                                        nslVar = new nsl(jArr3, jArr4, jW);
                                        Object obj = nsjVar;
                                        if (this.a) {
                                            nsjVar2 = new nsn();
                                        } else {
                                            if (nslVar != null) {
                                                obj = nslVar;
                                            } else if (nsjVar == null) {
                                                obj = th;
                                            }
                                            if (obj == null) {
                                                mfr mfrVar3 = this.b;
                                                nnsVar.i(mfrVar3.a, 0, 4);
                                                mfrVar3.K(0);
                                                nojVar.a(mfrVar3.e());
                                                nsjVar2 = new nsj(nniVar2.a, nniVar2.b, nojVar.f, nojVar.c);
                                            } else {
                                                nsjVar2 = obj;
                                            }
                                            this.h.v();
                                        }
                                        this.q = nsjVar2;
                                        this.g.w(nsjVar2);
                                        mat matVar = new mat();
                                        matVar.a("audio/mpeg");
                                        matVar.c(nojVar.b);
                                        matVar.n = 4096;
                                        matVar.E = nojVar.e;
                                        matVar.F = nojVar.d;
                                        nof nofVar2 = this.d;
                                        matVar.H = nofVar2.a;
                                        matVar.I = nofVar2.b;
                                        matVar.k = this.k;
                                        if (this.q.e() != -2147483647) {
                                            matVar.h = this.q.e();
                                        }
                                        this.i.i(new mau(matVar));
                                        this.n = nniVar2.b;
                                    }
                                }
                                nslVar = th;
                                Object obj2 = nsjVar;
                                if (this.a) {
                                }
                                this.q = nsjVar2;
                                this.g.w(nsjVar2);
                                mat matVar2 = new mat();
                                matVar2.a("audio/mpeg");
                                matVar2.c(nojVar.b);
                                matVar2.n = 4096;
                                matVar2.E = nojVar.e;
                                matVar2.F = nojVar.d;
                                nof nofVar22 = this.d;
                                matVar2.H = nofVar22.a;
                                matVar2.I = nofVar22.b;
                                matVar2.k = this.k;
                                if (this.q.e() != -2147483647) {
                                }
                                this.i.i(new mau(matVar2));
                                this.n = nniVar2.b;
                            } else {
                                nslVar = th;
                                Object obj22 = nsjVar;
                                if (this.a) {
                                }
                                this.q = nsjVar2;
                                this.g.w(nsjVar2);
                                mat matVar22 = new mat();
                                matVar22.a("audio/mpeg");
                                matVar22.c(nojVar.b);
                                matVar22.n = 4096;
                                matVar22.E = nojVar.e;
                                matVar22.F = nojVar.d;
                                nof nofVar222 = this.d;
                                matVar22.H = nofVar222.a;
                                matVar22.I = nofVar222.b;
                                matVar22.k = this.k;
                                if (this.q.e() != -2147483647) {
                                }
                                this.i.i(new mau(matVar22));
                                this.n = nniVar2.b;
                            }
                        } else {
                            long jA2 = nsq.a(nojVar2, j5);
                            if (jA2 != -9223372036854775807L) {
                                if (jR != -1) {
                                    j7 = j6 + jR;
                                    j2 = jR - nojVar2.c;
                                } else {
                                    if (j7 != -1) {
                                        j2 = (j7 - j6) - nojVar2.c;
                                    }
                                    mbtVar = this.k;
                                    nni nniVar22 = (nni) nnsVar;
                                    long j92 = nniVar22.b;
                                    if (mbtVar == null) {
                                    }
                                }
                                long j10 = j2;
                                nsjVar = new nsj(j7, j6 + nojVar2.c, eonc.a(mgb.z(j10, 8000000L, jA2, RoundingMode.HALF_UP)), eonc.a(eolp.e(j10, j5, RoundingMode.HALF_UP)));
                                mbtVar = this.k;
                                nni nniVar222 = (nni) nnsVar;
                                long j922 = nniVar222.b;
                                if (mbtVar == null) {
                                }
                            }
                        }
                    } else {
                        if (iE == 1447187017) {
                            nni nniVar3 = (nni) nnsVar;
                            long j11 = nniVar3.a;
                            long j12 = nniVar3.b;
                            mfrVar2.L(6);
                            long j13 = nojVar.c + j12;
                            th = null;
                            long jE = mfrVar2.e();
                            if (mfrVar2.e() <= 0) {
                                nspVar = null;
                                nnsVar.l(nojVar.c);
                                nsjVar = nspVar;
                            } else {
                                long jX = mgb.x((r5 * nojVar.g) - 1, nojVar.d);
                                int iN = mfrVar2.n();
                                int iN2 = mfrVar2.n();
                                int iN3 = mfrVar2.n();
                                mfrVar2.L(2);
                                long j14 = j12 + nojVar.c;
                                long[] jArr5 = new long[iN];
                                long[] jArr6 = new long[iN];
                                int i10 = 0;
                                while (i10 < iN) {
                                    mfr mfrVar4 = mfrVar2;
                                    long j15 = j11;
                                    jArr5[i10] = (i10 * jX) / iN;
                                    jArr6[i10] = j14;
                                    if (iN3 == 1) {
                                        iJ = mfrVar4.j();
                                    } else if (iN3 == 2) {
                                        iJ = mfrVar4.n();
                                    } else if (iN3 == 3) {
                                        iJ = mfrVar4.l();
                                    } else {
                                        if (iN3 != 4) {
                                            nspVar = null;
                                            break;
                                        }
                                        iJ = mfrVar4.m();
                                    }
                                    j14 += iJ * iN2;
                                    i10++;
                                    mfrVar2 = mfrVar4;
                                    j11 = j15;
                                }
                                long j16 = j11;
                                long j17 = j13 + jE;
                                if (j16 == -1 || j16 == j17) {
                                    j3 = j17;
                                } else {
                                    j3 = j17;
                                    mff.f("VbriSeeker", a.F(j17, j16, "VBRI data size mismatch: ", ", "));
                                }
                                if (j3 != j14) {
                                    mff.f("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + j3 + ", " + j14 + "\nSeeking will be inaccurate.");
                                    jMax = Math.max(j3, j14);
                                } else {
                                    jMax = j3;
                                }
                                nspVar = new nsp(jArr5, jArr6, jX, jMax, nojVar.f);
                                nnsVar.l(nojVar.c);
                                nsjVar = nspVar;
                            }
                        } else if (iE != 1483304551) {
                            nnsVar.k();
                            th = null;
                            nsjVar = null;
                        }
                        mbtVar = this.k;
                        nni nniVar2222 = (nni) nnsVar;
                        long j9222 = nniVar2222.b;
                        if (mbtVar == null) {
                        }
                    }
                }
            } else {
                if (nojVar.e == 1) {
                    i = 13;
                }
                long j42 = 0;
                j = -9223372036854775807L;
                if (mfrVar2.c < i + 4) {
                }
            }
        } else {
            j = -9223372036854775807L;
            th = null;
            long j18 = this.n;
            if (j18 != 0) {
                long j19 = ((nni) nnsVar).b;
                if (j19 < j18) {
                    nnsVar.l((int) (j18 - j19));
                }
            }
        }
        int i11 = this.p;
        if (i11 == 0) {
            nnsVar.k();
            if (l(nnsVar)) {
                return -1;
            }
            mfr mfrVar5 = this.b;
            mfrVar5.K(0);
            int iE3 = mfrVar5.e();
            if (!k(iE3, this.j) || nok.a(iE3) == -1) {
                nnsVar.l(1);
                this.j = 0;
                return 0;
            }
            noj nojVar3 = this.c;
            nojVar3.a(iE3);
            if (this.l == j) {
                this.l = this.q.g(((nni) nnsVar).b);
            }
            i11 = nojVar3.c;
            this.p = i11;
            this.o = ((nni) nnsVar).b + i11;
            nso nsoVar = this.q;
            if (nsoVar instanceof nsk) {
                i(this.m + nojVar3.g);
                throw th;
            }
        }
        int iE4 = this.i.e(nnsVar, i11, true);
        if (iE4 == -1) {
            return -1;
        }
        int i12 = this.p - iE4;
        this.p = i12;
        if (i12 > 0) {
            return 0;
        }
        this.i.o(i(this.m), 1, this.c.c, 0, null);
        this.m += r1.g;
        this.p = 0;
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long i(long j) {
        return this.l + ((j * 1000000) / this.c.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void j() {
        nso nsoVar = this.q;
        if ((nsoVar instanceof nsj) && nsoVar.y()) {
            long j = this.o;
            if (j == -1 || j == this.q.f()) {
                return;
            }
            nsj nsjVar = (nsj) this.q;
            this.q = new nsj(this.o, nsjVar.a, nsjVar.b, nsjVar.c);
            nnu nnuVar = this.g;
            mee.f(nnuVar);
            nnuVar.w(this.q);
            mee.f(this.h);
            this.q.w();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean k(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean l(nns nnsVar) {
        nso nsoVar = this.q;
        if (nsoVar != null) {
            long jF = nsoVar.f();
            if (jF != -1 && nnsVar.e() > jF - 4) {
                return true;
            }
        }
        try {
            return !nnsVar.n(this.b.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean m(nns nnsVar, boolean z) throws EOFException {
        int iE;
        int i;
        int iA;
        nnsVar.k();
        if (((nni) nnsVar).b == 0) {
            mbt mbtVarA = this.e.a(nnsVar, null);
            this.k = mbtVarA;
            if (mbtVarA != null) {
                this.d.b(mbtVarA);
            }
            iE = (int) nnsVar.e();
            if (!z) {
                nnsVar.l(iE);
            }
            i = 0;
        } else {
            iE = 0;
            i = 0;
        }
        int i2 = i;
        int i3 = i2;
        while (true) {
            if (!l(nnsVar)) {
                mfr mfrVar = this.b;
                mfrVar.K(0);
                int iE2 = mfrVar.e();
                if ((i == 0 || k(iE2, i)) && (iA = nok.a(iE2)) != -1) {
                    i2++;
                    if (i2 != 1) {
                        if (i2 == 4) {
                            break;
                        }
                    } else {
                        this.c.a(iE2);
                        i = iE2;
                    }
                    nnsVar.g(iA - 4);
                } else {
                    int i4 = i3 + 1;
                    if (i3 == (true != z ? 131072 : 32768)) {
                        if (z) {
                            return false;
                        }
                        j();
                        throw new EOFException();
                    }
                    if (z) {
                        nnsVar.k();
                        nnsVar.g(iE + i4);
                    } else {
                        nnsVar.l(1);
                    }
                    i = 0;
                    i3 = i4;
                    i2 = 0;
                }
            } else if (i2 <= 0) {
                j();
                throw new EOFException();
            }
        }
        if (z) {
            nnsVar.l(iE + i3);
        } else {
            nnsVar.k();
        }
        this.j = i;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final int a(nns nnsVar, non nonVar) throws Throwable {
        mee.g(this.h);
        String str = mgb.a;
        int iH = h(nnsVar);
        if (iH == -1 && (this.q instanceof nsk)) {
            if (this.q.w() != i(this.m)) {
                throw null;
            }
        }
        return iH;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void c(nnu nnuVar) {
        this.g = nnuVar;
        nox noxVarP = nnuVar.p(0, 1);
        this.h = noxVarP;
        this.i = noxVarP;
        this.g.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void e(long j, long j2) {
        this.j = 0;
        this.l = -9223372036854775807L;
        this.m = 0L;
        this.p = 0;
        nso nsoVar = this.q;
        if (nsoVar instanceof nsk) {
            throw null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final boolean f(nns nnsVar) {
        return m(nnsVar, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final /* synthetic */ List x() {
        int i = ekgb.d;
        return ekoe.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public nsm(byte[] bArr) {
        this.b = new mfr(10);
        this.c = new noj();
        this.d = new nof();
        this.l = -9223372036854775807L;
        this.e = new noh();
        nno nnoVar = new nno();
        this.f = nnoVar;
        this.i = nnoVar;
        this.o = -1L;
    }

    @Override // defpackage.nnr
    public final void d() {
    }

    @Override // defpackage.nnr
    public final /* synthetic */ void g() {
    }
}
