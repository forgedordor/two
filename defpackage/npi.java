package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class npi implements nnr {
    public npl[] a;
    private final mfr b;
    private final nph c;
    private final boolean d;
    private final nvl e;
    private int f;
    private nnu g;
    private npj h;
    private long i;
    private long j;
    private npl k;
    private int l;
    private long m;
    private long n;
    private int o;
    private boolean p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public npi() {
        this(1, nvl.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final npl h(int i) {
        for (npl nplVar : this.a) {
            if (nplVar.c == i || nplVar.d == i) {
                return nplVar;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:160:0x034d  */
    @Override // defpackage.nnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(nns nnsVar, non nonVar) throws mby {
        boolean z;
        npl nplVar;
        long j;
        int i;
        long j2 = this.j;
        if (j2 != -1) {
            long j3 = ((nni) nnsVar).b;
            if (j2 < j3 || j2 > 262144 + j3) {
                nonVar.a = j2;
                z = true;
            } else {
                nnsVar.l((int) (j2 - j3));
                z = false;
            }
        } else {
            z = false;
        }
        this.j = -1L;
        if (z) {
            return 1;
        }
        int i2 = this.f;
        npl nplVar2 = null;
        if (i2 == 0) {
            if (!f(nnsVar)) {
                throw new mby("AVI Header List not found", null, true, 1);
            }
            nnsVar.l(12);
            this.f = 1;
            return 0;
        }
        int i3 = 2;
        if (i2 == 1) {
            mfr mfrVar = this.b;
            nnsVar.j(mfrVar.a, 0, 12);
            mfrVar.K(0);
            nph nphVar = this.c;
            nphVar.a(mfrVar);
            int i4 = nphVar.a;
            if (i4 != 1414744396) {
                throw new mby(a.g(i4, "LIST expected, found: "), null, true, 1);
            }
            int iF = mfrVar.f();
            if (iF != 1819436136) {
                throw new mby(a.g(iF, "hdrl expected, found: "), null, true, 1);
            }
            this.l = nphVar.b;
            this.f = 2;
            return 0;
        }
        if (i2 == 2) {
            int i5 = this.l - 4;
            mfr mfrVar2 = new mfr(i5);
            nnsVar.j(mfrVar2.a, 0, i5);
            npm npmVarC = npm.c(1819436136, mfrVar2);
            int i6 = npmVarC.b;
            if (i6 != 1819436136) {
                throw new mby(a.g(i6, "Unexpected header list type "), null, true, 1);
            }
            npj npjVar = (npj) npmVarC.b(npj.class);
            if (npjVar == null) {
                throw new mby("AviHeader not found", null, true, 1);
            }
            this.h = npjVar;
            this.i = npjVar.c * npjVar.a;
            ArrayList arrayList = new ArrayList();
            ekgb ekgbVar = npmVarC.a;
            int i7 = 0;
            int i8 = 0;
            while (i7 < ((ekoe) ekgbVar).c) {
                npf npfVar = (npf) ekgbVar.get(i7);
                if (npfVar.a() == 1819440243) {
                    npm npmVar = (npm) npfVar;
                    int i9 = i8 + 1;
                    npk npkVar = (npk) npmVar.b(npk.class);
                    npn npnVar = (npn) npmVar.b(npn.class);
                    if (npkVar == null) {
                        mff.f("AviExtractor", "Missing Stream Header");
                    } else if (npnVar == null) {
                        mff.f("AviExtractor", "Missing Stream Format");
                    } else {
                        long jC = npkVar.c();
                        mau mauVar = npnVar.a;
                        mat matVar = new mat(mauVar);
                        matVar.b(i8);
                        int i10 = npkVar.e;
                        if (i10 != 0) {
                            matVar.n = i10;
                        }
                        npo npoVar = (npo) npmVar.b(npo.class);
                        if (npoVar != null) {
                            matVar.b = npoVar.a;
                        }
                        int iB = mbw.b(mauVar.o);
                        if (iB == 1) {
                            nox noxVarP = this.g.p(i8, iB);
                            noxVarP.i(new mau(matVar));
                            noxVarP.v();
                            this.i = Math.max(this.i, jC);
                            nplVar = new npl(i8, npkVar, noxVarP);
                            if (nplVar != null) {
                                arrayList.add(nplVar);
                            }
                            i8 = i9;
                        } else if (iB == i3) {
                            iB = i3;
                            nox noxVarP2 = this.g.p(i8, iB);
                            noxVarP2.i(new mau(matVar));
                            noxVarP2.v();
                            this.i = Math.max(this.i, jC);
                            nplVar = new npl(i8, npkVar, noxVarP2);
                            if (nplVar != null) {
                            }
                            i8 = i9;
                        } else {
                            nplVar = null;
                            if (nplVar != null) {
                            }
                            i8 = i9;
                        }
                    }
                    nplVar = nplVar2;
                    if (nplVar != null) {
                    }
                    i8 = i9;
                }
                i7++;
                nplVar2 = null;
                i3 = 2;
            }
            this.a = (npl[]) arrayList.toArray(new npl[0]);
            this.g.r();
            this.f = 3;
            return 0;
        }
        int i11 = 4;
        if (i2 == 3) {
            long j4 = this.m;
            if (j4 != -1 && ((nni) nnsVar).b != j4) {
                this.j = j4;
                return 0;
            }
            mfr mfrVar3 = this.b;
            nnsVar.i(mfrVar3.a, 0, 12);
            nnsVar.k();
            mfrVar3.K(0);
            nph nphVar2 = this.c;
            nphVar2.a(mfrVar3);
            int iF2 = mfrVar3.f();
            int i12 = nphVar2.a;
            if (i12 == 1179011410) {
                nnsVar.l(12);
                return 0;
            }
            if (i12 != 1414744396 || iF2 != 1769369453) {
                this.j = ((nni) nnsVar).b + nphVar2.b + 8;
                return 0;
            }
            nni nniVar = (nni) nnsVar;
            long j5 = nniVar.b;
            this.m = j5;
            this.n = j5 + nphVar2.b + 8;
            if (!this.p) {
                npj npjVar2 = this.h;
                mee.f(npjVar2);
                if ((npjVar2.b & 16) == 16) {
                    this.f = 4;
                    this.j = this.n;
                    return 0;
                }
                this.g.w(new nop(this.i));
                this.p = true;
            }
            this.j = nniVar.b + 12;
            this.f = 6;
            return 0;
        }
        if (i2 == 4) {
            mfr mfrVar4 = this.b;
            nnsVar.j(mfrVar4.a, 0, 8);
            mfrVar4.K(0);
            int iF3 = mfrVar4.f();
            int iF4 = mfrVar4.f();
            if (iF3 == 829973609) {
                this.f = 5;
                this.o = iF4;
            } else {
                this.j = ((nni) nnsVar).b + iF4;
            }
            return 0;
        }
        if (i2 != 5) {
            nni nniVar2 = (nni) nnsVar;
            long j6 = nniVar2.b;
            if (j6 >= this.n) {
                return -1;
            }
            npl nplVar3 = this.k;
            if (nplVar3 != null) {
                int i13 = nplVar3.g;
                nox noxVar = nplVar3.b;
                int iE = i13 - noxVar.e(nnsVar, i13, false);
                nplVar3.g = iE;
                if (iE == 0) {
                    if (nplVar3.f > 0) {
                        noxVar.o(nplVar3.a(nplVar3.h), Arrays.binarySearch(nplVar3.m, nplVar3.h) >= 0 ? 1 : 0, nplVar3.f, 0, null);
                    }
                    nplVar3.h++;
                    this.k = null;
                }
                return 0;
            }
            if ((j6 & 1) == 1) {
                nnsVar.l(1);
            }
            mfr mfrVar5 = this.b;
            nnsVar.i(mfrVar5.a, 0, 12);
            mfrVar5.K(0);
            int iF5 = mfrVar5.f();
            if (iF5 == 1414744396) {
                mfrVar5.K(8);
                nnsVar.l(mfrVar5.f() != 1769369453 ? 8 : 12);
                nnsVar.k();
                return 0;
            }
            int iF6 = mfrVar5.f();
            if (iF5 == 1263424842) {
                this.j = nniVar2.b + iF6 + 8;
                return 0;
            }
            nnsVar.l(8);
            nnsVar.k();
            npl nplVarH = h(iF5);
            if (nplVarH == null) {
                this.j = nniVar2.b + iF6;
                return 0;
            }
            nplVarH.f = iF6;
            nplVarH.g = iF6;
            this.k = nplVarH;
            return 0;
        }
        mfr mfrVar6 = new mfr(this.o);
        nnsVar.j(mfrVar6.a, 0, this.o);
        if (mfrVar6.a() < 16) {
            j = 0;
        } else {
            int i14 = mfrVar6.b;
            mfrVar6.L(8);
            long jF = mfrVar6.f();
            long j7 = this.m;
            j = jF > j7 ? 0L : j7 + 8;
            mfrVar6.K(i14);
        }
        while (mfrVar6.a() >= 16) {
            int iF7 = mfrVar6.f();
            int iF8 = mfrVar6.f();
            long jF2 = mfrVar6.f() + j;
            mfrVar6.L(i11);
            npl nplVarH2 = h(iF7);
            if (nplVarH2 != null) {
                int i15 = iF8 & 16;
                if (nplVarH2.k == -1) {
                    nplVarH2.k = jF2;
                }
                if (i15 == 16) {
                    if (nplVarH2.j == nplVarH2.m.length) {
                        long[] jArr = nplVarH2.l;
                        nplVarH2.l = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                        int[] iArr = nplVarH2.m;
                        nplVarH2.m = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                    }
                    long[] jArr2 = nplVarH2.l;
                    int i16 = nplVarH2.j;
                    jArr2[i16] = jF2;
                    nplVarH2.m[i16] = nplVarH2.i;
                    nplVarH2.j = i16 + 1;
                }
                nplVarH2.i++;
            }
            i11 = 4;
        }
        for (npl nplVar4 : this.a) {
            nplVar4.l = Arrays.copyOf(nplVar4.l, nplVar4.j);
            nplVar4.m = Arrays.copyOf(nplVar4.m, nplVar4.j);
            if ((nplVar4.c & 1651965952) == 1651965952 && nplVar4.a.f != 0 && (i = nplVar4.j) > 0) {
                nplVar4.e = i;
            }
        }
        this.p = true;
        if (this.a.length == 0) {
            this.g.w(new nop(this.i));
        } else {
            this.g.w(new npg(this, this.i));
        }
        this.f = 6;
        this.j = this.m;
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void c(nnu nnuVar) {
        this.f = 0;
        if (this.d) {
            nnuVar = new nvo(nnuVar, this.e);
        }
        this.g = nnuVar;
        this.j = -1L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void e(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (npl nplVar : this.a) {
            if (nplVar.j == 0) {
                nplVar.h = 0;
            } else {
                nplVar.h = nplVar.m[mgb.al(nplVar.l, j, true)];
            }
        }
        if (j == 0) {
            this.f = this.a.length != 0 ? 3 : 0;
        } else {
            this.f = 6;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final boolean f(nns nnsVar) {
        mfr mfrVar = this.b;
        nnsVar.i(mfrVar.a, 0, 12);
        mfrVar.K(0);
        if (mfrVar.f() != 1179011410) {
            return false;
        }
        mfrVar.L(4);
        return mfrVar.f() == 541677121;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final /* synthetic */ List x() {
        int i = ekgb.d;
        return ekoe.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public npi(int i, nvl nvlVar) {
        this.e = nvlVar;
        this.d = 1 == (i ^ 1);
        this.b = new mfr(12);
        this.c = new nph();
        this.g = new nol();
        this.a = new npl[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.i = -9223372036854775807L;
    }

    @Override // defpackage.nnr
    public final void d() {
    }

    @Override // defpackage.nnr
    public final /* synthetic */ void g() {
    }
}
