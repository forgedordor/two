package defpackage;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mry implements Handler.Callback, nek, nil, msy, mpj, mtc, mpa, nkz {
    private static final long n = mgb.B(10000);
    private final mpb A;
    private mtq B;
    private boolean D;
    private boolean E;
    private mrx F;
    private mta G;
    private mrw H;
    private boolean J;
    private boolean K;
    private boolean M;
    private int N;
    private boolean O;
    private boolean P;
    private int Q;
    private mrx R;
    private long S;
    private long T;
    private int U;
    private boolean V;
    private mpn W;
    private boolean Z;
    public final mtm[] a;
    private final mqm ab;
    private final mpf ac;
    public final mtk[] b;
    public final nim c;
    public final nin d;
    public final mew e;
    public final Looper f;
    public final mej g;
    public final msz h;
    public final long i;
    public final mtu j;
    public boolean k;
    public mqa l;
    public final mpi m;
    private final boolean[] o;
    private final nit p;
    private final mtb q;
    private final mck r;
    private final mcj s;
    private final long t;
    private final mpk u;
    private final ArrayList v;
    private final msi w;
    private final mwx x;
    private final mew y;
    private final boolean z;
    private long Y = -9223372036854775807L;
    private boolean I = false;
    private float aa = 1.0f;
    private mtp C = mtp.a;
    private long X = -9223372036854775807L;
    private long L = -9223372036854775807L;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mry(Context context, mth[] mthVarArr, mth[] mthVarArr2, nim nimVar, nin ninVar, mpi mpiVar, nit nitVar, int i, boolean z, mtu mtuVar, mtq mtqVar, mpf mpfVar, long j, Looper looper, mej mejVar, mqm mqmVar, mwx mwxVar, mqa mqaVar, final nkz nkzVar) {
        Looper looper2;
        this.ab = mqmVar;
        this.c = nimVar;
        this.d = ninVar;
        this.m = mpiVar;
        this.p = nitVar;
        this.N = i;
        this.O = z;
        this.B = mtqVar;
        this.ac = mpfVar;
        this.i = j;
        boolean z2 = false;
        this.g = mejVar;
        this.x = mwxVar;
        this.l = mqaVar;
        this.j = mtuVar;
        this.t = mpiVar.d;
        mcl mclVar = mcl.a;
        this.G = mta.i(ninVar);
        this.H = new mrw(this.G);
        int length = mthVarArr.length;
        this.b = new mtk[length];
        this.o = new boolean[length];
        mtj mtjVarD = nimVar.d();
        this.a = new mtm[length];
        boolean z3 = false;
        for (int i2 = 0; i2 < mthVarArr.length; i2++) {
            mthVarArr[i2].s(i2, mwxVar, mejVar);
            this.b[i2] = mthVarArr[i2].l();
            this.b[i2].H(mtjVarD);
            mth mthVar = mthVarArr2[i2];
            if (mthVar != null) {
                mthVar.s(i2, mwxVar, mejVar);
                z3 = true;
            }
            this.a[i2] = new mtm(mthVarArr[i2], mthVarArr2[i2], i2);
        }
        this.z = z3;
        this.u = new mpk(this);
        this.v = new ArrayList();
        this.r = new mck();
        this.s = new mcj();
        nimVar.g = this;
        nimVar.h = nitVar;
        this.V = true;
        mew mewVarB = mejVar.b(looper, null);
        this.y = mewVarB;
        this.w = new msi(mtuVar, mewVarB, new mrq(this), mqaVar);
        this.h = new msz(this, mtuVar, mewVarB, mwxVar);
        mtb mtbVar = new mtb();
        this.q = mtbVar;
        synchronized (mtbVar.a) {
            if (mtbVar.b == null) {
                if (mtbVar.d == 0 && mtbVar.c == null) {
                    z2 = true;
                }
                mee.c(z2);
                mtbVar.c = new HandlerThread("ExoPlayer:Playback", -16);
                mtbVar.c.start();
                mtbVar.b = mtbVar.c.getLooper();
            }
            mtbVar.d++;
            looper2 = mtbVar.b;
        }
        this.f = looper2;
        mew mewVarB2 = mejVar.b(looper2, this);
        this.e = mewVarB2;
        this.A = new mpb(context, looper2, this);
        mewVarB2.d(35, new nkz() { // from class: mrr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.nkz
            public final void c(long j2, long j3, mau mauVar, MediaFormat mediaFormat) {
                nkzVar.c(j2, j3, mauVar, mediaFormat);
                this.a.c(j2, j3, mauVar, mediaFormat);
            }
        }).b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void A(mca mcaVar, boolean z) {
        B(mcaVar, mcaVar.b, true, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void B(mca mcaVar, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.H.a(1);
            }
            this.G = this.G.f(mcaVar);
        }
        float f2 = mcaVar.b;
        msf msfVar = this.w.e;
        while (true) {
            i = 0;
            if (msfVar == null) {
                break;
            }
            nif[] nifVarArr = msfVar.k.c;
            int length = nifVarArr.length;
            while (i < length) {
                nif nifVar = nifVarArr[i];
                i++;
            }
            msfVar = msfVar.i;
        }
        mtm[] mtmVarArr = this.a;
        while (i < mtmVarArr.length) {
            mtm mtmVar = mtmVarArr[i];
            mtmVar.a.I(f, f2);
            mth mthVar = mtmVar.c;
            if (mthVar != null) {
                mthVar.I(f, f2);
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void C() {
        boolean zE;
        msi msiVar = this.w;
        if (aj(msiVar.h)) {
            msf msfVar = msiVar.h;
            long j = j(msfVar.c());
            if (msfVar == msiVar.e) {
                msfVar.e(this.S);
            } else {
                msfVar.e(this.S);
                long j2 = msfVar.g.b;
            }
            long j3 = ai(this.G.b, msfVar.g.a) ? this.ac.l : -9223372036854775807L;
            mwx mwxVar = this.x;
            mcl mclVar = this.G.b;
            nen nenVar = msfVar.g.a;
            float f = this.u.b().b;
            boolean z = this.G.m;
            msb msbVar = new msb(mwxVar, j, f, this.K, j3);
            mpi mpiVar = this.m;
            boolean zE2 = mpiVar.e(msbVar);
            msf msfVar2 = msiVar.e;
            if (zE2 || !msfVar2.e || j >= 500000 || this.t <= 0) {
                zE = zE2;
            } else {
                msfVar2.a.q(this.G.t);
                zE = mpiVar.e(msbVar);
            }
        } else {
            zE = false;
        }
        this.M = zE;
        if (zE) {
            msf msfVar3 = msiVar.h;
            mee.f(msfVar3);
            msc mscVar = new msc();
            mscVar.a = msfVar3.e(this.S);
            mscVar.b(this.u.b().b);
            mscVar.a(this.L);
            msfVar3.g(new msd(mscVar));
        }
        X();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void D() {
        msi msiVar = this.w;
        msiVar.i();
        msf msfVar = msiVar.i;
        if (msfVar != null) {
            if (!msfVar.d || msfVar.e) {
                nel nelVar = msfVar.a;
                if (nelVar.o()) {
                    return;
                }
                mpi mpiVar = this.m;
                mcl mclVar = this.G.b;
                nen nenVar = msfVar.g.a;
                if (msfVar.e) {
                    nelVar.c();
                }
                Iterator it = mpiVar.e.values().iterator();
                while (it.hasNext()) {
                    if (((mph) it.next()).a) {
                        return;
                    }
                }
                if (!msfVar.d) {
                    msfVar.h(this, msfVar.g.b);
                    return;
                }
                msc mscVar = new msc();
                mscVar.a = msfVar.e(this.S);
                mscVar.b(this.u.b().b);
                mscVar.a(this.L);
                msfVar.g(new msd(mscVar));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void E() {
        mrw mrwVar = this.H;
        mta mtaVar = this.G;
        boolean z = mrwVar.a | (mrwVar.b != mtaVar);
        mrwVar.a = z;
        mrwVar.b = mtaVar;
        if (z) {
            this.ab.a(mrwVar);
            this.H = new mrw(this.G);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void F(int i) {
        mtm mtmVar = this.a[i];
        try {
            msf msfVar = this.w.e;
            mee.f(msfVar);
            mth mthVarD = mtmVar.d(msfVar);
            mee.f(mthVarD);
            mthVarD.t();
        } catch (IOException | RuntimeException e) {
            int iB = mtmVar.b();
            if (iB != 3 && iB != 5) {
                throw e;
            }
            msi msiVar = this.w;
            nin ninVar = msiVar.e.k;
            nif[] nifVarArr = ninVar.c;
            mff.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(mau.c(nifVarArr[i].b())), e);
            nin ninVar2 = new nin((mtl[]) ninVar.b.clone(), (nif[]) nifVarArr.clone(), ninVar.d, ninVar.e);
            ninVar2.b[i] = null;
            ninVar2.c[i] = null;
            r(i);
            msiVar.e.o(ninVar2, this.G.t);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void G(final int i, final boolean z) {
        boolean[] zArr = this.o;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.y.b(new Runnable() { // from class: mro
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    mry mryVar = this.a;
                    mryVar.a[i].b();
                    mwk mwkVar = (mwk) mryVar.j;
                    mwkVar.J(mwkVar.I(), 1033, new mez() { // from class: muz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj) {
                        }
                    });
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void H() {
        mry mryVar;
        mpk mpkVar = this.u;
        float f = mpkVar.b().b;
        msi msiVar = this.w;
        msf msfVar = msiVar.e;
        msf msfVar2 = msiVar.f;
        nin ninVar = null;
        boolean z = true;
        while (msfVar != null && msfVar.e) {
            mta mtaVar = this.G;
            mcl mclVar = mtaVar.b;
            boolean z2 = mtaVar.m;
            nin ninVarQ = msfVar.q();
            nin ninVar2 = msfVar == msiVar.e ? ninVarQ : ninVar;
            nin ninVar3 = msfVar.k;
            if (ninVar3 != null) {
                nif[] nifVarArr = ninVarQ.c;
                if (ninVar3.c.length == nifVarArr.length) {
                    for (int i = 0; i < nifVarArr.length; i++) {
                        if (ninVarQ.a(ninVar3, i)) {
                        }
                    }
                    z &= msfVar != msfVar2;
                    msfVar = msfVar.i;
                    ninVar = ninVar2;
                }
            }
            if (z) {
                msf msfVar3 = msiVar.e;
                boolean z3 = 1 == (msiVar.a(msfVar3) & 1);
                mtm[] mtmVarArr = this.a;
                int length = mtmVarArr.length;
                boolean[] zArr = new boolean[length];
                mee.f(ninVar2);
                long jA = msfVar3.a(ninVar2, this.G.t, z3, zArr);
                mta mtaVar2 = this.G;
                boolean z4 = (mtaVar2.f == 4 || jA == mtaVar2.t) ? false : true;
                mta mtaVar3 = this.G;
                boolean z5 = z4;
                mryVar = this;
                mryVar.G = o(mtaVar3.c, jA, mtaVar3.d, mtaVar3.e, z5, 5);
                if (z5) {
                    mryVar.L(jA);
                }
                mryVar.q();
                boolean[] zArr2 = new boolean[length];
                int i2 = 0;
                while (i2 < mtmVarArr.length) {
                    int iA = mtmVarArr[i2].a();
                    zArr2[i2] = mtmVarArr[i2].o();
                    mtm mtmVar = mtmVarArr[i2];
                    ngc ngcVar = msfVar3.c[i2];
                    long j = mryVar.S;
                    boolean z6 = zArr[i2];
                    mpk mpkVar2 = mpkVar;
                    mtmVar.f(mtmVar.a, ngcVar, mpkVar2, j, z6);
                    mth mthVar = mtmVar.c;
                    if (mthVar != null) {
                        mtmVar.f(mthVar, ngcVar, mpkVar2, j, z6);
                    }
                    if (iA - mtmVarArr[i2].a() > 0) {
                        mryVar.G(i2, false);
                    }
                    mryVar.Q -= iA - mtmVarArr[i2].a();
                    i2++;
                    mpkVar = mpkVar2;
                }
                mryVar.w(zArr2, mryVar.S);
                msfVar3.h = true;
            } else {
                mryVar = this;
                msiVar.a(msfVar);
                if (msfVar.e) {
                    long jMax = Math.max(msfVar.g.b, msfVar.e(mryVar.S));
                    if (mryVar.z && mryVar.ae() && msiVar.g == msfVar) {
                        mryVar.q();
                    }
                    msfVar.o(ninVarQ, jMax);
                }
            }
            mryVar.y(true);
            if (mryVar.G.f != 4) {
                mryVar.C();
                mryVar.ab();
                mryVar.e.j(2);
                return;
            }
            return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void I() {
        H();
        O(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0093 A[PHI: r2 r6 r8
      0x0093: PHI (r2v2 nen) = (r2v1 nen), (r2v21 nen) binds: [B:26:0x006b, B:28:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0093: PHI (r6v3 long) = (r6v2 long), (r6v14 long) binds: [B:26:0x006b, B:28:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0093: PHI (r8v2 long) = (r8v1 long), (r8v9 long) binds: [B:26:0x006b, B:28:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed A[PHI: r6
      0x00ed: PHI (r6v7 mcl) = (r6v6 mcl), (r6v6 mcl), (r6v13 mcl), (r6v13 mcl) binds: [B:32:0x00a1, B:34:0x00a5, B:40:0x00cd, B:42:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void J(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        nen nenVar;
        List list;
        this.e.a(2);
        this.E = false;
        this.F = null;
        this.W = null;
        ad(false, true);
        this.u.f();
        this.S = 1000000000000L;
        try {
            s();
        } catch (RuntimeException | mpn e) {
            mff.d("ExoPlayerImplInternal", "Disable failed.", e);
        }
        if (z) {
            for (mtm mtmVar : this.a) {
                try {
                    mtmVar.h();
                } catch (RuntimeException e2) {
                    mff.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.Q = 0;
        mta mtaVar = this.G;
        nen nenVar2 = mtaVar.c;
        long jLongValue = mtaVar.t;
        long j = (this.G.c.b() || ag(this.G, this.s)) ? this.G.d : this.G.t;
        if (z2) {
            this.R = null;
            Pair pairM = m(this.G.b);
            nenVar2 = (nen) pairM.first;
            jLongValue = ((Long) pairM.second).longValue();
            j = -9223372036854775807L;
            z5 = nenVar2.equals(this.G.c) ? false : true;
        }
        long j2 = jLongValue;
        long j3 = j;
        msi msiVar = this.w;
        msiVar.h();
        this.M = false;
        mcl mtgVar = this.G.b;
        if (z3 && (mtgVar instanceof mtg)) {
            mtg mtgVar2 = (mtg) mtgVar;
            msz mszVar = this.h;
            mcl[] mclVarArr = mtgVar2.c;
            int length = mclVarArr.length;
            ngf ngfVar = mszVar.k;
            mcl[] mclVarArr2 = new mcl[length];
            for (int i = 0; i < mclVarArr.length; i++) {
                mclVarArr2[i] = new mtf(mclVarArr[i]);
            }
            mtgVar = new mtg(mclVarArr2, mtgVar2.d, ngfVar);
            if (nenVar2.b != -1) {
                Object obj = nenVar2.a;
                mcj mcjVar = this.s;
                mtgVar.o(obj, mcjVar);
                if (mtgVar.p(mcjVar.c, this.r).c()) {
                    nenVar = new nen(obj, nenVar2.d);
                }
            }
        } else {
            nenVar = nenVar2;
        }
        mcl mclVar = mtgVar;
        mta mtaVar2 = this.G;
        int i2 = mtaVar2.f;
        mpn mpnVar = z4 ? null : mtaVar2.g;
        ngo ngoVar = z5 ? ngo.a : mtaVar2.i;
        nin ninVar = z5 ? this.d : this.G.j;
        if (z5) {
            int i3 = ekgb.d;
            list = ekoe.a;
        } else {
            list = this.G.k;
        }
        List list2 = list;
        mta mtaVar3 = this.G;
        this.G = new mta(mclVar, nenVar, j3, j2, i2, mpnVar, false, ngoVar, ninVar, list2, nenVar, mtaVar3.m, mtaVar3.n, mtaVar3.o, mtaVar3.p, j2, 0L, j2, 0L, false);
        if (z3) {
            msiVar.l();
            msz mszVar2 = this.h;
            for (msw mswVar : mszVar2.e.values()) {
                try {
                    mswVar.a.m(mswVar.b);
                } catch (RuntimeException e3) {
                    mff.d("MediaSourceList", "Failed to release child source.", e3);
                }
                nep nepVar = mswVar.a;
                msv msvVar = mswVar.c;
                nepVar.p(msvVar);
                nepVar.o(msvVar);
            }
            mszVar2.e.clear();
            mszVar2.f.clear();
            mszVar2.i = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void K() {
        msf msfVar = this.w.e;
        boolean z = false;
        if (msfVar != null && msfVar.g.i && this.I) {
            z = true;
        }
        this.J = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void L(long j) {
        msf msfVar = this.w.e;
        long jF = msfVar == null ? j + 1000000000000L : msfVar.f(j);
        this.S = jF;
        this.u.a.c(jF);
        for (mtm mtmVar : this.a) {
            long j2 = this.S;
            mth mthVarD = mtmVar.d(msfVar);
            if (mthVarD != null) {
                mthVarD.F(j2);
            }
        }
        for (msf msfVar2 = r0.e; msfVar2 != null; msfVar2 = msfVar2.i) {
            for (nif nifVar : msfVar2.k.c) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void M(mcl mclVar, mcl mclVar2) {
        if (mclVar.q() && mclVar2.q()) {
            return;
        }
        ArrayList arrayList = this.v;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
            return;
        }
        mrv mrvVar = (mrv) arrayList.get(size);
        Object obj = mrvVar.b;
        mte mteVar = mrvVar.a;
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void N(long j) {
        ((mfw) this.e).b.sendEmptyMessageAtTime(2, j + ((this.G.f != 3 || ah()) ? n : 1000L));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void O(boolean z) {
        nen nenVar = this.w.e.g.a;
        long jL = l(nenVar, this.G.t, true, false);
        if (jL != this.G.t) {
            mta mtaVar = this.G;
            this.G = o(nenVar, jL, mtaVar.d, mtaVar.e, z, 5);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void P(mrx mrxVar, boolean z) throws Throwable {
        long jLongValue;
        long j;
        long j2;
        nen nenVarG;
        boolean z2;
        nen nenVar;
        long j3;
        boolean z3;
        long j4;
        long jA;
        nen nenVar2;
        long j5;
        long j6;
        boolean z4;
        mta mtaVar;
        int i;
        this.H.a(z ? 1 : 0);
        if (this.E) {
            this.F = mrxVar;
            return;
        }
        mcl mclVar = this.G.b;
        int i2 = this.N;
        boolean z5 = this.O;
        mck mckVar = this.r;
        mcj mcjVar = this.s;
        Pair pairN = n(mclVar, mrxVar, true, i2, z5, mckVar, mcjVar);
        if (pairN == null) {
            Pair pairM = m(this.G.b);
            nenVarG = (nen) pairM.first;
            jLongValue = ((Long) pairM.second).longValue();
            z2 = !this.G.b.q();
            j = -9223372036854775807L;
            j2 = 0;
        } else {
            Object obj = pairN.first;
            jLongValue = ((Long) pairN.second).longValue();
            long j7 = mrxVar.c;
            j = j7 == -9223372036854775807L ? -9223372036854775807L : jLongValue;
            j2 = 0;
            nenVarG = this.w.g(this.G.b, obj, jLongValue);
            if (nenVarG.b()) {
                this.G.b.o(nenVarG.a, mcjVar);
                if (mcjVar.d(nenVarG.b) == nenVarG.c) {
                    mcjVar.i();
                }
                z2 = true;
                jLongValue = 0;
            } else {
                z2 = j7 == -9223372036854775807L;
            }
        }
        try {
            if (this.G.b.q()) {
                this.R = mrxVar;
            } else if (pairN == null) {
                if (this.G.f != 1) {
                    S(4);
                }
                J(false, true, false, true);
            } else {
                if (nenVarG.equals(this.G.c)) {
                    msf msfVar = this.w.e;
                    if (msfVar == null || !msfVar.e || jLongValue == j2) {
                        jA = jLongValue;
                    } else {
                        nel nelVar = msfVar.a;
                        long j8 = mckVar.m;
                        if (this.D && j8 != -9223372036854775807L) {
                            Double d = this.C.c;
                        }
                        jA = nelVar.a(jLongValue, this.B);
                    }
                    if (mgb.B(jA) == mgb.B(this.G.t) && ((i = (mtaVar = this.G).f) == 2 || i == 3)) {
                        jLongValue = mtaVar.t;
                    }
                } else {
                    jA = jLongValue;
                }
                this.E = this.D;
                long jK = k(nenVarG, jA, this.G.f == 4);
                boolean z6 = z2 | (jLongValue != jK);
                try {
                    mta mtaVar2 = this.G;
                    mcl mclVar2 = mtaVar2.b;
                    nen nenVar3 = nenVarG;
                    long j9 = j;
                    try {
                        ac(mclVar2, nenVar3, mclVar2, mtaVar2.c, j9, true);
                        nenVar2 = nenVar3;
                        j5 = j9;
                        j6 = jK;
                        z4 = z6;
                        this.G = o(nenVar2, j6, j5, j6, z4, 2);
                    } catch (Throwable th) {
                        th = th;
                        nenVar = nenVar3;
                        j3 = j9;
                        j4 = jK;
                        z3 = z6;
                        this.G = o(nenVar, j4, j3, j4, z3, 2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    nenVar = nenVarG;
                    j3 = j;
                }
            }
            z4 = z2;
            nenVar2 = nenVarG;
            j6 = jLongValue;
            j5 = j;
            this.G = o(nenVar2, j6, j5, j6, z4, 2);
        } catch (Throwable th3) {
            th = th3;
            nenVar = nenVarG;
            j3 = j;
            z3 = z2;
            j4 = jLongValue;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void Q(mca mcaVar) {
        this.e.a(16);
        this.u.d(mcaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void R(boolean z, int i, boolean z2, int i2) {
        this.H.a(z2 ? 1 : 0);
        Z(z, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void S(int i) {
        mta mtaVar = this.G;
        if (mtaVar.f != i) {
            if (i != 2) {
                this.X = -9223372036854775807L;
            }
            this.G = mtaVar.g(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void T(float f) {
        this.aa = f;
        float f2 = f * this.A.d;
        int i = 0;
        while (true) {
            mtm[] mtmVarArr = this.a;
            if (i >= mtmVarArr.length) {
                return;
            }
            mtm mtmVar = mtmVarArr[i];
            if (mtmVar.b() == 1) {
                mth mthVar = mtmVar.a;
                Float fValueOf = Float.valueOf(f2);
                mthVar.r(2, fValueOf);
                mth mthVar2 = mtmVar.c;
                if (mthVar2 != null) {
                    mthVar2.r(2, fValueOf);
                }
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void U() {
        msf msfVar = this.w.e;
        if (msfVar == null) {
            return;
        }
        nin ninVar = msfVar.k;
        int i = 0;
        while (true) {
            mtm[] mtmVarArr = this.a;
            if (i >= mtmVarArr.length) {
                return;
            }
            if (ninVar.b(i)) {
                mtmVarArr[i].i();
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void V(boolean z, boolean z2) {
        J(z || !this.P, false, true, false);
        this.H.a(z2 ? 1 : 0);
        this.m.c(this.x);
        this.A.a(this.G.m, 1);
        S(1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void W() {
        this.u.f();
        int i = 0;
        while (true) {
            mtm[] mtmVarArr = this.a;
            if (i >= mtmVarArr.length) {
                return;
            }
            mtm mtmVar = mtmVarArr[i];
            mth mthVar = mtmVar.a;
            if (mtm.p(mthVar)) {
                mtm.s(mthVar);
            }
            mth mthVar2 = mtmVar.c;
            if (mthVar2 != null && mtm.p(mthVar2)) {
                mtm.s(mthVar2);
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void X() {
        msf msfVar = this.w.h;
        boolean z = true;
        if (!this.M && (msfVar == null || !msfVar.a.o())) {
            z = false;
        }
        mta mtaVar = this.G;
        if (z != mtaVar.h) {
            this.G = mtaVar.a(z);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void Y() {
        mta mtaVar = this.G;
        Z(mtaVar.m, mtaVar.o, mtaVar.n);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void Z(boolean z, int i, int i2) {
        aa(z, this.A.a(z, this.G.f), i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static int a(mck mckVar, mcj mcjVar, int i, boolean z, Object obj, mcl mclVar, mcl mclVar2) {
        mcj mcjVar2;
        Object obj2 = mclVar.p(mclVar.o(obj, mcjVar).c, mckVar).b;
        int i2 = 0;
        for (int i3 = 0; i3 < mclVar2.c(); i3++) {
            if (mclVar2.p(i3, mckVar).b.equals(obj2)) {
                return i3;
            }
        }
        int iA = mclVar.a(obj);
        int iB = mclVar.b();
        int i4 = iA;
        int iA2 = -1;
        while (i2 < iB && iA2 == -1) {
            mck mckVar2 = mckVar;
            mcjVar2 = mcjVar;
            int i5 = i;
            boolean z2 = z;
            mcl mclVar3 = mclVar;
            i4 = mclVar3.i(i4, mcjVar2, mckVar2, i5, z2);
            if (i4 == -1) {
                iA2 = -1;
                break;
            }
            iA2 = mclVar2.a(mclVar3.f(i4));
            i2++;
            mclVar = mclVar3;
            mcjVar = mcjVar2;
            mckVar = mckVar2;
            i = i5;
            z = z2;
        }
        mcjVar2 = mcjVar;
        if (iA2 == -1) {
            return -1;
        }
        return mclVar2.n(iA2, mcjVar2).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aa(boolean z, int i, int i2, int i3) {
        boolean z2;
        if (!z) {
            z2 = false;
        } else if (i != -1) {
            z2 = true;
        } else {
            i = -1;
            z2 = false;
        }
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            i2 = 0;
        }
        mta mtaVar = this.G;
        if (mtaVar.m == z2 && mtaVar.o == i2 && mtaVar.n == i3) {
            return;
        }
        this.G = mtaVar.d(z2, i3, i2);
        ad(false, false);
        msi msiVar = this.w;
        for (msf msfVar = msiVar.e; msfVar != null; msfVar = msfVar.i) {
            for (nif nifVar : msfVar.k.c) {
            }
        }
        if (!ah()) {
            W();
            ab();
            msiVar.k(this.S);
            return;
        }
        int i4 = this.G.f;
        if (i4 == 3) {
            this.u.e();
            U();
            this.e.j(2);
        } else if (i4 == 2) {
            this.e.j(2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:69:0x0153) to fix multi-entry loop: BACK_EDGE: B:69:0x0153 -> B:60:0x0136 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r5v9, resolved type: java.lang.Object[] */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0136, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void ab() {
        long j;
        boolean z;
        boolean z2;
        mrv mrvVar;
        mtr mtrVar;
        mca mcaVarB;
        boolean z3;
        float f;
        long jS;
        msi msiVar = this.w;
        msf msfVar = msiVar.e;
        if (msfVar == null) {
            return;
        }
        long jF = msfVar.e ? msfVar.a.f() : -9223372036854775807L;
        if (jF != -9223372036854775807L) {
            if (!msfVar.l()) {
                msiVar.a(msfVar);
                y(false);
                C();
            }
            L(jF);
            if (jF != this.G.t) {
                mta mtaVar = this.G;
                j = -9223372036854775807L;
                z = true;
                z2 = false;
                this.G = o(mtaVar.c, jF, mtaVar.d, jF, true, 5);
            } else {
                j = -9223372036854775807L;
                z = true;
                z2 = false;
            }
        } else {
            j = -9223372036854775807L;
            z = true;
            z2 = false;
            mpk mpkVar = this.u;
            Object[] objArr = msfVar != msiVar.f;
            mth mthVar = mpkVar.c;
            if (mthVar == null || mthVar.T() || ((objArr == true && mpkVar.c.eL() != 2) || (!mpkVar.c.U() && (objArr == true || mpkVar.c.M())))) {
                mpkVar.e = true;
                if (mpkVar.f) {
                    mpkVar.a.e();
                }
            } else {
                mse mseVar = mpkVar.d;
                mee.f(mseVar);
                long jA = mseVar.a();
                if (mpkVar.e) {
                    mtr mtrVar2 = mpkVar.a;
                    if (jA < mtrVar2.a()) {
                        mtrVar2.f();
                    } else {
                        mpkVar.e = false;
                        if (mpkVar.f) {
                            mtrVar2.e();
                        }
                        mtrVar = mpkVar.a;
                        mtrVar.c(jA);
                        mcaVarB = mseVar.b();
                        if (!mcaVarB.equals(mtrVar.a)) {
                            mtrVar.d(mcaVarB);
                            ((mry) mpkVar.b).e.d(16, mcaVarB).b();
                        }
                    }
                } else {
                    mtrVar = mpkVar.a;
                    mtrVar.c(jA);
                    mcaVarB = mseVar.b();
                    if (!mcaVarB.equals(mtrVar.a)) {
                    }
                }
            }
            long jA2 = mpkVar.a();
            this.S = jA2;
            long jE = msfVar.e(jA2);
            long j2 = this.G.t;
            ArrayList arrayList = this.v;
            if (!arrayList.isEmpty() && !this.G.c.b()) {
                if (this.V) {
                    j2--;
                    this.V = false;
                }
                mta mtaVar2 = this.G;
                int iA = mtaVar2.b.a(mtaVar2.c.a);
                int iMin = Math.min(this.U, arrayList.size());
                if (iMin > 0) {
                    mrvVar = (mrv) arrayList.get(iMin - 1);
                    while (mrvVar != null && (iA < 0 || (iA == 0 && j2 < 0))) {
                        int i = iMin - 1;
                        if (i > 0) {
                            mrvVar = (mrv) arrayList.get(iMin - 2);
                            iMin = i;
                        } else {
                            iMin = i;
                        }
                    }
                    if (iMin < arrayList.size()) {
                    }
                    this.U = iMin;
                }
                mrvVar = null;
            }
            if (mpkVar.g()) {
                boolean z4 = !this.H.d;
                mta mtaVar3 = this.G;
                this.G = o(mtaVar3.c, jE, mtaVar3.d, jE, z4, 6);
            } else {
                mta mtaVar4 = this.G;
                mtaVar4.t = jE;
                mtaVar4.u = SystemClock.elapsedRealtime();
            }
        }
        this.G.r = msiVar.h.b();
        this.G.s = i();
        mta mtaVar5 = this.G;
        if (mtaVar5.m && mtaVar5.f == 3 && ai(mtaVar5.b, mtaVar5.c)) {
            mta mtaVar6 = this.G;
            float fA = 1.0f;
            if (mtaVar6.p.b == 1.0f) {
                mpf mpfVar = this.ac;
                long jG = g(mtaVar6.b, mtaVar6.c.a, mtaVar6.t);
                long j3 = this.G.s;
                if (mpfVar.h == j) {
                    z3 = z2;
                } else {
                    long j4 = jG - j3;
                    long j5 = mpfVar.q;
                    if (j5 == j) {
                        mpfVar.q = j4;
                        mpfVar.r = 0L;
                    } else {
                        float f2 = mpfVar.g;
                        long jMax = Math.max(j4, mpf.c(j5, j4));
                        mpfVar.q = jMax;
                        mpfVar.r = mpf.c(mpfVar.r, Math.abs(j4 - jMax));
                    }
                    if (mpfVar.p != j) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - mpfVar.p;
                        long j6 = mpfVar.c;
                        if (jElapsedRealtime < 1000) {
                            fA = mpfVar.o;
                            z3 = z2;
                        }
                    }
                    mpfVar.p = SystemClock.elapsedRealtime();
                    long j7 = mpfVar.q + (mpfVar.r * 3);
                    if (mpfVar.l > j7) {
                        long j8 = mpfVar.c;
                        long jW = mgb.w(1000L);
                        float f3 = mpfVar.o - 1.0f;
                        float f4 = mpfVar.m - 1.0f;
                        long j9 = mpfVar.i;
                        f = 1.0E-7f;
                        float f5 = jW;
                        float f6 = f4 * f5;
                        long j10 = (long) (f3 * f5);
                        boolean z5 = z;
                        z3 = z2;
                        long j11 = mpfVar.l - (j10 + ((long) f6));
                        long[] jArr = new long[3];
                        jArr[z3 ? 1 : 0] = j7;
                        jArr[z5 ? 1 : 0] = j9;
                        jArr[2] = j11;
                        ejwl.a(z5);
                        jS = jArr[z3 ? 1 : 0];
                        for (int i2 = z5 ? 1 : 0; i2 < 3; i2++) {
                            long j12 = jArr[i2];
                            if (j12 > jS) {
                                jS = j12;
                            }
                        }
                        mpfVar.l = jS;
                    } else {
                        z3 = z2;
                        f = 1.0E-7f;
                        float f7 = mpfVar.o - 1.0f;
                        float f8 = mpfVar.d;
                        jS = mgb.s(jG - ((long) (Math.max(0.0f, f7) / 1.0E-7f)), mpfVar.l, j7);
                        mpfVar.l = jS;
                        long j13 = mpfVar.k;
                        if (j13 != j && jS > j13) {
                            mpfVar.l = j13;
                            jS = j13;
                        }
                    }
                    long j14 = jG - jS;
                    if (Math.abs(j14) < mpfVar.e) {
                        mpfVar.o = 1.0f;
                    } else {
                        float f9 = mpfVar.d;
                        fA = mgb.a((j14 * f) + 1.0f, mpfVar.n, mpfVar.m);
                        mpfVar.o = fA;
                    }
                }
                mpk mpkVar2 = this.u;
                if (mpkVar2.b().b != fA) {
                    Q(this.G.p.a(fA));
                    B(this.G.p, mpkVar2.b().b, z3, z3);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ac(mcl mclVar, nen nenVar, mcl mclVar2, nen nenVar2, long j, boolean z) {
        if (!ai(mclVar, nenVar)) {
            mca mcaVar = nenVar.b() ? mca.a : this.G.p;
            if (this.u.b().equals(mcaVar)) {
                return;
            }
            Q(mcaVar);
            B(this.G.p, mcaVar.b, false, false);
            return;
        }
        Object obj = nenVar.a;
        mcj mcjVar = this.s;
        int i = mclVar.o(obj, mcjVar).c;
        mck mckVar = this.r;
        mclVar.p(i, mckVar);
        mpf mpfVar = this.ac;
        mbk mbkVar = mckVar.j;
        String str = mgb.a;
        mpfVar.h = mgb.w(mbkVar.a);
        mpfVar.j = mgb.w(mbkVar.b);
        mpfVar.k = mgb.w(mbkVar.c);
        float f = mbkVar.d;
        if (f == -3.4028235E38f) {
            float f2 = mpfVar.a;
            f = 0.97f;
        }
        mpfVar.n = f;
        float f3 = mbkVar.e;
        if (f3 == -3.4028235E38f) {
            float f4 = mpfVar.b;
            f3 = 1.03f;
        }
        mpfVar.m = f3;
        if (f == 1.0f && f3 == 1.0f) {
            mpfVar.h = -9223372036854775807L;
        }
        mpfVar.a();
        if (j != -9223372036854775807L) {
            mpfVar.b(g(mclVar, obj, j));
            return;
        }
        if (!Objects.equals(!mclVar2.q() ? mclVar2.p(mclVar2.o(nenVar2.a, mcjVar).c, mckVar).b : null, mckVar.b) || z) {
            mpfVar.b(-9223372036854775807L);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ad(boolean z, boolean z2) {
        this.K = z;
        long jElapsedRealtime = -9223372036854775807L;
        if (z && !z2) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.L = jElapsedRealtime;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean ae() {
        if (!this.z) {
            return false;
        }
        for (mtm mtmVar : this.a) {
            if (mtmVar.l()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean af() {
        msf msfVar = this.w.e;
        long j = msfVar.g.e;
        if (msfVar.e) {
            return j == -9223372036854775807L || this.G.t < j || !ah();
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean ag(mta mtaVar, mcj mcjVar) {
        nen nenVar = mtaVar.c;
        mcl mclVar = mtaVar.b;
        return mclVar.q() || mclVar.o(nenVar.a, mcjVar).f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean ah() {
        mta mtaVar = this.G;
        return mtaVar.m && mtaVar.o == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean ai(mcl mclVar, nen nenVar) {
        if (!nenVar.b() && !mclVar.q()) {
            int i = mclVar.o(nenVar.a, this.s).c;
            mck mckVar = this.r;
            mclVar.p(i, mckVar);
            if (mckVar.c() && mckVar.i && mckVar.f != -9223372036854775807L) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean aj(msf msfVar) {
        if (msfVar != null) {
            try {
                if (msfVar.e) {
                    for (ngc ngcVar : msfVar.c) {
                        if (ngcVar != null) {
                            ngcVar.c();
                        }
                    }
                } else {
                    msfVar.a.j();
                }
                if (msfVar.c() != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ak(nin ninVar) {
        msi msiVar = this.w;
        msf msfVar = msiVar.h;
        mee.f(msfVar);
        if (msfVar != msiVar.e) {
            long j = msfVar.g.b;
        }
        long j2 = j(msfVar.b());
        long j3 = ai(this.G.b, msfVar.g.a) ? this.ac.l : -9223372036854775807L;
        mpi mpiVar = this.m;
        mwx mwxVar = this.x;
        mcl mclVar = this.G.b;
        float f = this.u.b().b;
        boolean z = this.G.m;
        msb msbVar = new msb(mwxVar, j2, f, this.K, j3);
        nif[] nifVarArr = ninVar.c;
        mph mphVar = (mph) mpiVar.e.get(msbVar.a);
        mee.f(mphVar);
        int length = nifVarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = 13107200;
            if (i >= length) {
                mphVar.b = Math.max(13107200, i2);
                mpiVar.d();
                return;
            }
            nif nifVar = nifVarArr[i];
            if (nifVar != null) {
                switch (nifVar.c().c) {
                    case -1:
                    case 1:
                        break;
                    case 0:
                        i3 = 144310272;
                        break;
                    case 2:
                        i3 = 131072000;
                        break;
                    case 3:
                    case 4:
                    case 5:
                    default:
                        i3 = 131072;
                        break;
                }
                i2 += i3;
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(mte mteVar) {
        mteVar.b();
        try {
            mteVar.a.r(mteVar.b, mteVar.c);
        } finally {
            mteVar.a(true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long g(mcl mclVar, Object obj, long j) {
        mcj mcjVar = this.s;
        int i = mclVar.o(obj, mcjVar).c;
        mck mckVar = this.r;
        mclVar.p(i, mckVar);
        if (mckVar.f == -9223372036854775807L || !mckVar.c() || !mckVar.i) {
            return -9223372036854775807L;
        }
        long j2 = mckVar.g;
        String str = mgb.a;
        return mgb.w((j2 == -9223372036854775807L ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - mckVar.f) - (j + mcjVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long h(msf msfVar) {
        long jMax = msfVar.l;
        if (msfVar.e) {
            int i = 0;
            while (true) {
                mtm[] mtmVarArr = this.a;
                if (i >= mtmVarArr.length) {
                    break;
                }
                if (mtmVarArr[i].n(msfVar)) {
                    mth mthVarD = mtmVarArr[i].d(msfVar);
                    mthVarD.getClass();
                    long jF = mthVarD.f();
                    if (jF == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    jMax = Math.max(jF, jMax);
                }
                i++;
            }
        }
        return jMax;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long i() {
        return j(this.G.r);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long j(long j) {
        msf msfVar = this.w.h;
        if (msfVar == null) {
            return 0L;
        }
        return Math.max(0L, j - msfVar.e(this.S));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long k(nen nenVar, long j, boolean z) {
        msi msiVar = this.w;
        return l(nenVar, j, msiVar.e != msiVar.f, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long l(nen nenVar, long j, boolean z, boolean z2) {
        W();
        ad(false, true);
        if (z2 || this.G.f == 3) {
            S(2);
        }
        msi msiVar = this.w;
        msf msfVar = msiVar.e;
        msf msfVar2 = msfVar;
        while (msfVar2 != null && !nenVar.equals(msfVar2.g.a)) {
            msfVar2 = msfVar2.i;
        }
        if (z || msfVar != msfVar2 || (msfVar2 != null && msfVar2.f(j) < 0)) {
            s();
            if (msfVar2 != null) {
                while (msiVar.e != msfVar2) {
                    msiVar.c();
                }
                msiVar.a(msfVar2);
                msfVar2.l = 1000000000000L;
                v();
                msfVar2.h = true;
            }
        }
        q();
        if (msfVar2 != null) {
            msiVar.a(msfVar2);
            if (!msfVar2.e) {
                msfVar2.g = msfVar2.g.b(j);
            } else if (msfVar2.f) {
                nel nelVar = msfVar2.a;
                j = nelVar.g(j);
                nelVar.q(j - this.t);
            }
            L(j);
            C();
        } else {
            msiVar.h();
            L(j);
        }
        y(false);
        this.e.j(2);
        return j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Pair m(mcl mclVar) {
        long j = 0;
        if (mclVar.q()) {
            return Pair.create(mta.a, 0L);
        }
        int iG = mclVar.g(this.O);
        mck mckVar = this.r;
        mcj mcjVar = this.s;
        Pair pairL = mclVar.l(mckVar, mcjVar, iG, -9223372036854775807L);
        nen nenVarG = this.w.g(mclVar, pairL.first, 0L);
        long jLongValue = ((Long) pairL.second).longValue();
        if (nenVarG.b()) {
            mclVar.o(nenVarG.a, mcjVar);
            if (nenVarG.c == mcjVar.d(nenVarG.b)) {
                mcjVar.i();
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(nenVarG, Long.valueOf(j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Pair n(mcl mclVar, mrx mrxVar, boolean z, int i, boolean z2, mck mckVar, mcj mcjVar) {
        Pair pairL;
        mcl mclVar2;
        mcl mclVar3 = mrxVar.a;
        if (mclVar.q()) {
            return null;
        }
        if (true == mclVar3.q()) {
            mclVar3 = mclVar;
        }
        try {
            pairL = mclVar3.l(mckVar, mcjVar, mrxVar.b, mrxVar.c);
            mclVar2 = mclVar3;
        } catch (IndexOutOfBoundsException unused) {
        }
        if (!mclVar.equals(mclVar2)) {
            if (mclVar.a(pairL.first) == -1) {
                int iA = a(mckVar, mcjVar, i, z2, pairL.first, mclVar2, mclVar);
                if (iA != -1) {
                    return mclVar.l(mckVar, mcjVar, iA, -9223372036854775807L);
                }
                return null;
            }
            if (mclVar2.o(pairL.first, mcjVar).f && mclVar2.p(mcjVar.c, mckVar).n == mclVar2.a(pairL.first)) {
                return mclVar.l(mckVar, mcjVar, mclVar.o(pairL.first, mcjVar).c, mrxVar.c);
            }
        }
        return pairL;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final mta o(nen nenVar, long j, long j2, long j3, boolean z, int i) {
        ngo ngoVar;
        nin ninVar;
        List list;
        ekgb ekgbVarG;
        ngo ngoVar2;
        this.V = (!this.V && j == this.G.t && nenVar.equals(this.G.c)) ? false : true;
        K();
        mta mtaVar = this.G;
        ngo ngoVar3 = mtaVar.i;
        nin ninVar2 = mtaVar.j;
        List list2 = mtaVar.k;
        if (this.h.i) {
            msi msiVar = this.w;
            msf msfVar = msiVar.e;
            ngo ngoVar4 = msfVar == null ? ngo.a : msfVar.j;
            nin ninVar3 = msfVar == null ? this.d : msfVar.k;
            nif[] nifVarArr = ninVar3.c;
            ekfw ekfwVar = new ekfw();
            int length = nifVarArr.length;
            int i2 = 0;
            boolean z2 = false;
            while (i2 < length) {
                nif nifVar = nifVarArr[i2];
                if (nifVar != null) {
                    mbt mbtVar = nifVar.a(0).l;
                    if (mbtVar == null) {
                        ngoVar2 = ngoVar4;
                        ekfwVar.h(new mbt(new mbs[0]));
                    } else {
                        ngoVar2 = ngoVar4;
                        ekfwVar.h(mbtVar);
                        z2 = true;
                    }
                } else {
                    ngoVar2 = ngoVar4;
                }
                i2++;
                ngoVar4 = ngoVar2;
            }
            ngo ngoVar5 = ngoVar4;
            if (z2) {
                ekgbVarG = ekfwVar.g();
            } else {
                int i3 = ekgb.d;
                ekgbVarG = ekoe.a;
            }
            if (msfVar != null) {
                msg msgVar = msfVar.g;
                if (msgVar.c != j2) {
                    msfVar.g = msgVar.a(j2);
                }
            }
            msf msfVar2 = msiVar.e;
            if (msfVar2 == msiVar.f && msfVar2 != null) {
                nin ninVar4 = msfVar2.k;
                int i4 = 0;
                while (true) {
                    mtm[] mtmVarArr = this.a;
                    if (i4 >= mtmVarArr.length) {
                        break;
                    }
                    if (ninVar4.b(i4)) {
                        if (mtmVarArr[i4].b() != 1) {
                            break;
                        }
                        int i5 = ninVar4.b[i4].b;
                    }
                    i4++;
                }
            }
            list = ekgbVarG;
            ninVar = ninVar3;
            ngoVar = ngoVar5;
        } else {
            if (!nenVar.equals(mtaVar.c)) {
                ninVar2 = this.d;
                ngoVar3 = ngo.a;
                int i6 = ekgb.d;
                list2 = ekoe.a;
            }
            ngoVar = ngoVar3;
            ninVar = ninVar2;
            list = list2;
        }
        if (z) {
            mrw mrwVar = this.H;
            if (!mrwVar.d || mrwVar.e == 5) {
                mrwVar.a = true;
                mrwVar.d = true;
                mrwVar.e = i;
            } else {
                mee.a(i == 5);
            }
        }
        return this.G.c(nenVar, j, j2, j3, i(), ngoVar, ninVar, list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p() {
        int i = 0;
        while (true) {
            mtm[] mtmVarArr = this.a;
            if (i >= mtmVarArr.length) {
                return;
            }
            mtm mtmVar = mtmVarArr[i];
            mtp mtpVar = this.D ? this.C : null;
            mtmVar.a.r(18, mtpVar);
            mth mthVar = mtmVar.c;
            if (mthVar != null) {
                mthVar.r(18, mtpVar);
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void q() {
        boolean z;
        mth mthVar;
        if (this.z && ae()) {
            for (mtm mtmVar : this.a) {
                int iA = mtmVar.a();
                mpk mpkVar = this.u;
                if (mtmVar.l()) {
                    int i = mtmVar.d;
                    if (i == 4) {
                        z = true;
                        if (z) {
                            mthVar = mtmVar.a;
                        } else {
                            mthVar = mtmVar.c;
                            mee.f(mthVar);
                        }
                        mtmVar.e(mthVar, mpkVar);
                        mtmVar.g(z);
                        mtmVar.d = i != 4 ? 0 : 1;
                    } else if (i == 2) {
                        i = 2;
                        z = true;
                        if (z) {
                        }
                        mtmVar.e(mthVar, mpkVar);
                        mtmVar.g(z);
                        mtmVar.d = i != 4 ? 0 : 1;
                    } else {
                        z = false;
                        if (z) {
                        }
                        mtmVar.e(mthVar, mpkVar);
                        mtmVar.g(z);
                        mtmVar.d = i != 4 ? 0 : 1;
                    }
                }
                this.Q -= iA - mtmVar.a();
            }
            this.Y = -9223372036854775807L;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(int i) {
        mtm[] mtmVarArr = this.a;
        int iA = mtmVarArr[i].a();
        mtm mtmVar = mtmVarArr[i];
        mth mthVar = mtmVar.a;
        mpk mpkVar = this.u;
        mtmVar.e(mthVar, mpkVar);
        mth mthVar2 = mtmVar.c;
        if (mthVar2 != null) {
            boolean z = mtm.p(mthVar2) && mtmVar.d != 3;
            mtmVar.e(mthVar2, mpkVar);
            mtmVar.g(false);
            if (z) {
                mtmVar.j(true);
            }
        }
        mtmVar.d = 0;
        G(i, false);
        this.Q -= iA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void s() {
        for (int i = 0; i < this.a.length; i++) {
            r(i);
        }
        this.Y = -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0767 A[PHI: r12
      0x0767: PHI (r12v3 long) = (r12v4 long), (r12v4 long), (r12v4 long), (r12v4 long), (r12v4 long), (r12v5 long) binds: [B:440:0x0714, B:446:0x0721, B:444:0x071e, B:437:0x0700, B:438:0x0702, B:390:0x0622] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x076f  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0415 A[EDGE_INSN: B:516:0x0415->B:240:0x0415 BREAK  A[LOOP:1: B:233:0x03e3->B:239:0x0403], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:568:0x05e8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void t() {
        boolean z;
        boolean z2;
        long j;
        int i;
        int i2;
        boolean zAf;
        boolean z3;
        msi msiVar;
        msg msgVarD;
        long j2;
        long j3;
        msf msfVar;
        int length;
        int i3;
        int i4;
        boolean z4;
        int i5;
        msf msfVar2;
        boolean z5;
        msf msfVar3;
        msf msfVar4;
        msf msfVarC;
        boolean z6;
        int i6;
        mtm[] mtmVarArr;
        int i7;
        int i8;
        mtm[] mtmVarArr2;
        msf msfVar5;
        msf msfVar6;
        int i9;
        mew mewVar = this.e;
        long jUptimeMillis = SystemClock.uptimeMillis();
        mewVar.a(2);
        if (!this.G.b.q() && this.h.i) {
            msi msiVar2 = this.w;
            msiVar2.k(this.S);
            msf msfVar7 = msiVar2.h;
            if (msfVar7 == null || (!msfVar7.g.j && msfVar7.l() && msiVar2.h.g.e != -9223372036854775807L && msiVar2.j < 100)) {
                long j4 = this.S;
                mta mtaVar = this.G;
                msf msfVar8 = msiVar2.h;
                if (msfVar8 == null) {
                    msgVarD = msiVar2.e(mtaVar.b, mtaVar.c, mtaVar.d, mtaVar.t);
                    msiVar = msiVar2;
                } else {
                    msiVar = msiVar2;
                    msgVarD = msiVar.d(mtaVar.b, msfVar8, j4);
                }
                if (msgVarD != null) {
                    msf msfVar9 = msiVar.h;
                    if (msfVar9 == null) {
                        j3 = 1000000000000L;
                        j2 = -9223372036854775807L;
                    } else {
                        j2 = -9223372036854775807L;
                        j3 = (msfVar9.l + msfVar9.g.e) - msgVarD.b;
                    }
                    int i10 = 0;
                    while (true) {
                        if (i10 >= msiVar.l.size()) {
                            msfVar = null;
                            break;
                        }
                        msg msgVar = ((msf) msiVar.l.get(i10)).g;
                        long j5 = msgVar.e;
                        long j6 = msgVarD.e;
                        if ((j5 == j2 || j5 == j6) && msgVar.b == msgVarD.b && msgVar.a.equals(msgVarD.a)) {
                            msfVar = (msf) msiVar.l.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (msfVar == null) {
                        mry mryVar = msiVar.m.a;
                        long j7 = mryVar.l.b;
                        msfVar = new msf(mryVar.b, j3, mryVar.c, mryVar.m.a, mryVar.h, msgVarD, mryVar.d);
                    } else {
                        msfVar.g = msgVarD;
                        msfVar.l = j3;
                    }
                    msf msfVar10 = msiVar.h;
                    if (msfVar10 != null) {
                        msfVar10.j(msfVar);
                    } else {
                        msiVar.e = msfVar;
                        msiVar.f = msfVar;
                        msiVar.g = msfVar;
                    }
                    msiVar.k = null;
                    msiVar.h = msfVar;
                    msiVar.j++;
                    msiVar.j();
                    if (!msfVar.d) {
                        msfVar.h(this, msgVarD.b);
                    } else if (msfVar.e) {
                        mewVar.d(8, msfVar.a).b();
                    }
                    if (msiVar.e == msfVar) {
                        L(msgVarD.b);
                    }
                    y(false);
                } else {
                    j2 = -9223372036854775807L;
                }
            } else {
                msiVar = msiVar2;
                j2 = -9223372036854775807L;
            }
            if (this.M) {
                this.M = aj(msiVar.h);
                X();
            } else {
                C();
            }
            if (!this.J && this.z && !this.Z && !ae() && (msfVar5 = msiVar.g) != null && msfVar5 == msiVar.f && (msfVar6 = msfVar5.i) != null && msfVar6.e) {
                msiVar.g = msfVar6;
                msiVar.j();
                mee.g(msiVar.g);
                msf msfVar11 = msiVar.g;
                if (msfVar11 != null) {
                    nin ninVar = msfVar11.k;
                    int i11 = 0;
                    while (true) {
                        mtm[] mtmVarArr3 = this.a;
                        if (i11 >= mtmVarArr3.length) {
                            break;
                        }
                        if (ninVar.b(i11)) {
                            mtm mtmVar = mtmVarArr3[i11];
                            if (mtmVar.c != null && !mtmVar.l()) {
                                mtm mtmVar2 = mtmVarArr3[i11];
                                mee.c(!mtmVar2.l());
                                if (mtm.p(mtmVar2.a)) {
                                    i9 = 3;
                                } else {
                                    mth mthVar = mtmVar2.c;
                                    i9 = (mthVar == null || !mtm.p(mthVar)) ? 2 : 4;
                                }
                                mtmVar2.d = i9;
                                u(msfVar11, i11, false, msfVar11.d());
                            }
                        }
                        i11++;
                    }
                    if (ae()) {
                        this.Y = msfVar11.a.f();
                        if (!msfVar11.l()) {
                            msiVar.a(msfVar11);
                            y(false);
                            C();
                        }
                    }
                }
            }
            msf msfVar12 = msiVar.f;
            if (msfVar12 != null) {
                if (msfVar12.i == null || this.J) {
                    if (msfVar12.g.j || this.J) {
                        for (mtm mtmVar3 : this.a) {
                            if (mtmVar3.n(msfVar12)) {
                                mth mthVarD = mtmVar3.d(msfVar12);
                                mee.f(mthVarD);
                                if (mthVarD.M()) {
                                    long j8 = msfVar12.g.e;
                                    long j9 = (j8 == -9223372036854775807L || j8 == Long.MIN_VALUE) ? -9223372036854775807L : j8 + msfVar12.l;
                                    mth mthVarD2 = mtmVar3.d(msfVar12);
                                    mee.f(mthVarD2);
                                    mtm.t(mthVarD2, j9);
                                }
                            }
                        }
                    }
                } else if (msfVar12.e) {
                    int i12 = 0;
                    while (true) {
                        mtm[] mtmVarArr4 = this.a;
                        if (i12 < mtmVarArr4.length) {
                            mtm mtmVar4 = mtmVarArr4[i12];
                            if (!mtmVar4.k(msfVar12, mtmVar4.a) || !mtmVar4.k(msfVar12, mtmVar4.c)) {
                                break;
                            } else {
                                i12++;
                            }
                        } else if (!ae() || msiVar.g != msiVar.f) {
                            msf msfVar13 = msfVar12.i;
                            if (msfVar13.e || this.S >= msfVar13.d()) {
                                nin ninVar2 = msfVar12.k;
                                msf msfVar14 = msiVar.g;
                                msf msfVar15 = msiVar.f;
                                if (msfVar14 == msfVar15) {
                                    mee.g(msfVar15);
                                    msiVar.g = msfVar15.i;
                                }
                                msf msfVar16 = msiVar.f;
                                mee.g(msfVar16);
                                msiVar.f = msfVar16.i;
                                msiVar.j();
                                msf msfVar17 = msiVar.f;
                                mee.g(msfVar17);
                                nin ninVar3 = msfVar17.k;
                                mcl mclVar = this.G.b;
                                long j10 = j2;
                                ac(mclVar, msfVar17.g.a, mclVar, msfVar12.g.a, -9223372036854775807L, false);
                                if (!msfVar17.e || ((!(z4 = this.z) || this.Y == j10) && msfVar17.a.f() == j10)) {
                                    length = mtmVarArr4.length;
                                    i3 = 0;
                                    while (i3 < length) {
                                        mtm mtmVar5 = mtmVarArr4[i3];
                                        long jD = msfVar17.d();
                                        int i13 = mtmVar5.b;
                                        boolean zB = ninVar2.b(i13);
                                        boolean zB2 = ninVar3.b(i13);
                                        mth mthVar2 = mtmVar5.c;
                                        int i14 = length;
                                        if (mthVar2 != null) {
                                            int i15 = mtmVar5.d;
                                            i4 = i13;
                                            if (i15 == 3 || (i15 == 0 && mtm.p(mtmVar5.a))) {
                                            }
                                            if (!zB && !mthVar2.N()) {
                                                mtmVar5.b();
                                                mtl mtlVar = ninVar2.b[i4];
                                                mtl mtlVar2 = ninVar3.b[i4];
                                                if (!zB2 || !Objects.equals(mtlVar2, mtlVar) || mtmVar5.l()) {
                                                    mtm.t(mthVar2, jD);
                                                }
                                            }
                                            i3++;
                                            length = i14;
                                        } else {
                                            i4 = i13;
                                        }
                                        mthVar2 = mtmVar5.a;
                                        if (!zB) {
                                        }
                                        i3++;
                                        length = i14;
                                    }
                                } else {
                                    this.Y = j10;
                                    if (z4 && !this.Z) {
                                        for (int i16 = 0; i16 < mtmVarArr4.length; i16++) {
                                            if (ninVar3.b(i16)) {
                                                mtmVarArr4[i16].b();
                                                nif[] nifVarArr = ninVar3.c;
                                                if (mbw.g(nifVarArr[i16].b().o, nifVarArr[i16].b().k) || mtmVarArr4[i16].l()) {
                                                }
                                            }
                                        }
                                        length = mtmVarArr4.length;
                                        i3 = 0;
                                        while (i3 < length) {
                                        }
                                    }
                                    long jD2 = msfVar17.d();
                                    for (mtm mtmVar6 : mtmVarArr4) {
                                        mth mthVar3 = mtmVar6.a;
                                        if (mtm.p(mthVar3) && (i5 = mtmVar6.d) != 4 && i5 != 2) {
                                            mtm.t(mthVar3, jD2);
                                        }
                                        mth mthVar4 = mtmVar6.c;
                                        if (mthVar4 != null && mtm.p(mthVar4) && mtmVar6.d != 3) {
                                            mtm.t(mthVar4, jD2);
                                        }
                                    }
                                    if (!msfVar17.l()) {
                                        msiVar.a(msfVar17);
                                        y(false);
                                        C();
                                    }
                                }
                            }
                        }
                    }
                    msfVar2 = msiVar.f;
                    if (msfVar2 != null && msiVar.e != msfVar2 && !msfVar2.h) {
                        nin ninVar4 = msfVar2.k;
                        i7 = 1;
                        i8 = 0;
                        while (true) {
                            mtmVarArr2 = this.a;
                            if (i8 < mtmVarArr2.length) {
                                break;
                            }
                            int iA = mtmVarArr2[i8].a();
                            mtm mtmVar7 = mtmVarArr2[i8];
                            mpk mpkVar = this.u;
                            int iC = mtmVar7.c(mtmVar7.a, msfVar2, ninVar4, mpkVar);
                            int iC2 = mtmVar7.c(mtmVar7.c, msfVar2, ninVar4, mpkVar);
                            if (iC == 1) {
                                iC = iC2;
                            }
                            this.Q -= iA - mtmVarArr2[i8].a();
                            i7 &= iC & 1;
                            i8++;
                        }
                        if (i7 != 0) {
                            for (int i17 = 0; i17 < mtmVarArr2.length; i17++) {
                                if (ninVar4.b(i17) && !mtmVarArr2[i17].n(msfVar2)) {
                                    u(msfVar2, i17, false, msfVar2.d());
                                }
                            }
                            msiVar.f.h = true;
                        }
                    }
                    z5 = false;
                    while (ah() && !this.J && (msfVar3 = msiVar.e) != null && (msfVar4 = msfVar3.i) != null && this.S >= msfVar4.d() && msfVar4.h) {
                        if (z5) {
                            E();
                        }
                        this.Z = false;
                        msfVarC = msiVar.c();
                        mee.f(msfVarC);
                        if (!this.G.c.a.equals(msfVarC.g.a.a)) {
                            nen nenVar = this.G.c;
                            if (nenVar.b == -1) {
                                nen nenVar2 = msfVarC.g.a;
                                z6 = nenVar2.b == -1 && nenVar.e != nenVar2.e;
                            }
                        }
                        msg msgVar2 = msfVarC.g;
                        nen nenVar3 = msgVar2.a;
                        long j11 = msgVar2.b;
                        this.G = o(nenVar3, j11, msgVar2.c, j11, !z6, 0);
                        K();
                        ab();
                        if (ae() && msfVarC == msiVar.g) {
                            for (mtm mtmVar8 : this.a) {
                                int i18 = mtmVar8.d;
                                if (i18 == 3 || i18 == 4) {
                                    mtmVar8.j(i18 == 4);
                                    mtmVar8.d = mtmVar8.d == 4 ? 0 : 1;
                                } else if (i18 == 2) {
                                    mtmVar8.d = 0;
                                }
                            }
                        }
                        if (this.G.f == 3) {
                            U();
                        }
                        nin ninVar5 = msiVar.e.k;
                        i6 = 0;
                        while (true) {
                            mtmVarArr = this.a;
                            if (i6 >= mtmVarArr.length) {
                                if (ninVar5.b(i6)) {
                                    mtm mtmVar9 = mtmVarArr[i6];
                                    mth mthVar5 = mtmVar9.a;
                                    if (mtm.p(mthVar5)) {
                                        mthVar5.q();
                                    } else {
                                        mth mthVar6 = mtmVar9.c;
                                        if (mthVar6 != null && mtm.p(mthVar6)) {
                                            mthVar6.q();
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        z5 = true;
                    }
                    long j12 = this.l.b;
                }
                msfVar2 = msiVar.f;
                if (msfVar2 != null) {
                    nin ninVar42 = msfVar2.k;
                    i7 = 1;
                    i8 = 0;
                    while (true) {
                        mtmVarArr2 = this.a;
                        if (i8 < mtmVarArr2.length) {
                        }
                        this.Q -= iA - mtmVarArr2[i8].a();
                        i7 &= iC & 1;
                        i8++;
                    }
                    if (i7 != 0) {
                    }
                }
                z5 = false;
                while (ah()) {
                    if (z5) {
                    }
                    this.Z = false;
                    msfVarC = msiVar.c();
                    mee.f(msfVarC);
                    if (!this.G.c.a.equals(msfVarC.g.a.a)) {
                    }
                    msg msgVar22 = msfVarC.g;
                    nen nenVar32 = msgVar22.a;
                    long j112 = msgVar22.b;
                    this.G = o(nenVar32, j112, msgVar22.c, j112, !z6, 0);
                    K();
                    ab();
                    if (ae()) {
                        while (i < r1.length) {
                        }
                    }
                    if (this.G.f == 3) {
                    }
                    nin ninVar52 = msiVar.e.k;
                    i6 = 0;
                    while (true) {
                        mtmVarArr = this.a;
                        if (i6 >= mtmVarArr.length) {
                            break;
                        }
                        i6++;
                    }
                    z5 = true;
                }
                long j122 = this.l.b;
            } else {
                msfVar2 = msiVar.f;
                if (msfVar2 != null) {
                }
                z5 = false;
                while (ah()) {
                }
                long j1222 = this.l.b;
            }
        }
        int i19 = this.G.f;
        if (i19 == 1 || i19 == 4) {
            return;
        }
        msi msiVar3 = this.w;
        msf msfVar18 = msiVar3.e;
        if (msfVar18 == null) {
            N(jUptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        ab();
        if (msfVar18.e) {
            this.T = mgb.w(SystemClock.elapsedRealtime());
            msfVar18.a.q(this.G.t - this.t);
            z = true;
            z2 = true;
            int i20 = 0;
            while (true) {
                mtm[] mtmVarArr5 = this.a;
                if (i20 >= mtmVarArr5.length) {
                    break;
                }
                mtm mtmVar10 = mtmVarArr5[i20];
                if (mtmVar10.a() == 0) {
                    G(i20, false);
                } else {
                    long j13 = this.S;
                    long j14 = this.T;
                    mth mthVar7 = mtmVar10.a;
                    if (mtm.p(mthVar7)) {
                        mthVar7.S(j13, j14);
                    }
                    mth mthVar8 = mtmVar10.c;
                    if (mthVar8 != null && mtm.p(mthVar8)) {
                        mthVar8.S(j13, j14);
                    }
                    if (z2) {
                        boolean zT = mtm.p(mthVar7) ? mthVar7.T() : true;
                        if (mthVar8 != null && mtm.p(mthVar8)) {
                            zT &= mthVar8.T();
                        }
                        if (zT) {
                            z2 = true;
                        }
                        mth mthVarD3 = mtmVar10.d(msfVar18);
                        if (mthVarD3 != null) {
                            G(i20, z3);
                            if (z) {
                                if (z3) {
                                }
                            }
                        }
                    } else {
                        z2 = false;
                        mth mthVarD32 = mtmVar10.d(msfVar18);
                        z3 = mthVarD32 != null || mthVarD32.M() || mthVarD32.U() || mthVarD32.T();
                        G(i20, z3);
                        z = !z && z3;
                        if (z3) {
                            F(i20);
                        }
                    }
                }
                i20++;
            }
        } else {
            msfVar18.a.j();
            z = true;
            z2 = true;
        }
        long j15 = msfVar18.g.e;
        if (z2 && msfVar18.e) {
            j = -9223372036854775807L;
            if (j15 == -9223372036854775807L || j15 <= this.G.t) {
                if (this.J) {
                    this.J = false;
                    R(false, this.G.o, false, 5);
                }
                if (msfVar18.g.j) {
                    S(4);
                    W();
                }
                i = 0;
            }
            if (this.G.f != 2) {
                int i21 = i;
                while (true) {
                    mtm[] mtmVarArr6 = this.a;
                    if (i21 >= mtmVarArr6.length) {
                        break;
                    }
                    if (mtmVarArr6[i21].n(msfVar18)) {
                        F(i21);
                    }
                    i21++;
                }
                mta mtaVar2 = this.G;
                if (mtaVar2.h || mtaVar2.s >= 500000 || !aj(msiVar3.h) || !ah()) {
                    this.X = j;
                } else if (this.X == j) {
                    this.X = SystemClock.elapsedRealtime();
                } else if (SystemClock.elapsedRealtime() - this.X >= 4000) {
                    throw new IllegalStateException("Playback stuck buffering and not loading");
                }
            }
            int i22 = (ah() || this.G.f != 3) ? i : 1;
            boolean z7 = this.G.q;
            i2 = this.G.f;
            if (i2 != 4 && (i22 != 0 || i2 == 2 || (i2 == 3 && this.Q != 0))) {
                N(jUptimeMillis);
            }
            Trace.endSection();
        }
        j = -9223372036854775807L;
        mta mtaVar3 = this.G;
        if (mtaVar3.f == 2) {
            if (this.Q == 0) {
                zAf = af();
            } else {
                if (z) {
                    if (mtaVar3.h) {
                        msf msfVar19 = msiVar3.e;
                        long j16 = ai(mtaVar3.b, msfVar19.g.a) ? this.ac.l : j;
                        msf msfVar20 = msiVar3.h;
                        boolean z8 = msfVar20.l() && msfVar20.g.j;
                        boolean z9 = msfVar20.g.a.b() && !msfVar20.e;
                        if (!z8 && !z9) {
                            long j17 = j(msfVar20.b());
                            mpi mpiVar = this.m;
                            mwx mwxVar = this.x;
                            mcl mclVar2 = this.G.b;
                            nen nenVar4 = msfVar19.g.a;
                            msfVar19.e(this.S);
                            float f = this.u.b().b;
                            boolean z10 = this.G.m;
                            msb msbVar = new msb(mwxVar, j17, f, this.K, j16);
                            long j18 = msbVar.b;
                            float f2 = msbVar.c;
                            boolean z11 = msbVar.d;
                            long jV = mgb.v(j18, f2);
                            long jMin = z11 ? mpiVar.c : mpiVar.b;
                            long j19 = msbVar.e;
                            if (j19 != j) {
                                jMin = Math.min(j19 / 2, jMin);
                            }
                            zAf = jMin <= 0 || jV >= jMin || mpiVar.a.a() >= mpiVar.a();
                        }
                    }
                    S(3);
                    this.W = null;
                    if (ah()) {
                        ad(false, false);
                        this.u.e();
                        U();
                    }
                    i = 0;
                }
                if (this.G.f == 3) {
                    i = 0;
                }
            }
            if (zAf) {
                S(3);
                this.W = null;
                if (ah()) {
                }
            }
            i = 0;
        } else if (this.G.f == 3 || (this.Q != 0 ? z : af())) {
            i = 0;
        } else {
            i = 0;
            ad(ah(), false);
            S(2);
            if (this.K) {
                for (msf msfVar21 = msiVar3.e; msfVar21 != null; msfVar21 = msfVar21.i) {
                    for (nif nifVar : msfVar21.k.c) {
                    }
                }
                mpf mpfVar = this.ac;
                long j20 = mpfVar.l;
                if (j20 != j) {
                    long j21 = j20 + mpfVar.f;
                    mpfVar.l = j21;
                    long j22 = mpfVar.k;
                    if (j22 != j && j21 > j22) {
                        mpfVar.l = j22;
                    }
                    mpfVar.p = j;
                }
            }
            W();
        }
        if (this.G.f != 2) {
        }
        if (ah()) {
        }
        boolean z72 = this.G.q;
        i2 = this.G.f;
        if (i2 != 4) {
            N(jUptimeMillis);
        }
        Trace.endSection();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void u(msf msfVar, int i, boolean z, long j) {
        mtm mtmVar = this.a[i];
        if (mtmVar.o()) {
            return;
        }
        boolean z2 = msfVar == this.w.e;
        nin ninVar = msfVar.k;
        mtl mtlVar = ninVar.b[i];
        nif nifVar = ninVar.c[i];
        boolean z3 = ah() && this.G.f == 3;
        boolean z4 = !z && z3;
        this.Q++;
        ngc ngcVar = msfVar.c[i];
        long j2 = msfVar.l;
        nen nenVar = msfVar.g.a;
        mpk mpkVar = this.u;
        mau[] mauVarArrR = mtm.r(nifVar);
        int i2 = mtmVar.d;
        if (i2 == 0 || i2 == 2 || i2 == 4) {
            mtmVar.e = true;
            mth mthVar = mtmVar.a;
            mthVar.P(mtlVar, mauVarArrR, ngcVar, z4, z2, j, j2, nenVar);
            mpkVar.c(mthVar);
        } else {
            mtmVar.f = true;
            mth mthVar2 = mtmVar.c;
            mee.f(mthVar2);
            mthVar2.P(mtlVar, mauVarArrR, ngcVar, z4, z2, j, j2, nenVar);
            mpkVar.c(mthVar2);
        }
        mrs mrsVar = new mrs(this);
        mth mthVarD = mtmVar.d(msfVar);
        mee.f(mthVarD);
        mthVarD.r(11, mrsVar);
        if (z3 && z2) {
            mtmVar.i();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void v() {
        w(new boolean[this.a.length], this.w.f.d());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void w(boolean[] zArr, long j) {
        mtm[] mtmVarArr;
        long j2;
        msf msfVar = this.w.f;
        nin ninVar = msfVar.k;
        int i = 0;
        while (true) {
            mtmVarArr = this.a;
            if (i >= mtmVarArr.length) {
                break;
            }
            if (!ninVar.b(i)) {
                mtmVarArr[i].h();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < mtmVarArr.length) {
            if (!ninVar.b(i2) || mtmVarArr[i2].n(msfVar)) {
                j2 = j;
            } else {
                j2 = j;
                u(msfVar, i2, zArr[i2], j2);
            }
            i2++;
            j = j2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void x(IOException iOException, int i) {
        mpn mpnVar = new mpn(0, iOException, i);
        msf msfVar = this.w.e;
        if (msfVar != null) {
            mpnVar = mpnVar.a(msfVar.g.a);
        }
        mff.d("ExoPlayerImplInternal", "Playback error", mpnVar);
        V(false, false);
        this.G = this.G.e(mpnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void y(boolean z) {
        msf msfVar = this.w.h;
        nen nenVar = msfVar == null ? this.G.c : msfVar.g.a;
        boolean zEquals = this.G.l.equals(nenVar);
        if (!zEquals) {
            this.G = this.G.b(nenVar);
        }
        mta mtaVar = this.G;
        mtaVar.r = msfVar == null ? mtaVar.t : msfVar.b();
        this.G.s = i();
        if ((!zEquals || z) && msfVar != null && msfVar.e) {
            nen nenVar2 = msfVar.g.a;
            ak(msfVar.k);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x02e3, code lost:
    
        r7 = r9.a(r14);
     */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0415  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void z(mcl mclVar, boolean z) throws Throwable {
        nen nenVar;
        mck mckVar;
        long j;
        Object obj;
        int i;
        long jLongValue;
        long jLongValue2;
        boolean z2;
        boolean z3;
        int iG;
        boolean z4;
        boolean z5;
        mcj mcjVar;
        mcl mclVar2;
        long j2;
        nen nenVar2;
        long jK;
        boolean z6;
        boolean z7;
        boolean z8;
        int i2;
        Object obj2;
        long jLongValue3;
        int iG2;
        int i3;
        int i4;
        int i5;
        mcl mclVar3;
        int i6;
        nen nenVar3;
        int iA;
        long j3;
        msg msgVarF;
        msf msfVar;
        mta mtaVar = this.G;
        mrx mrxVar = this.R;
        msi msiVar = this.w;
        int i7 = this.N;
        boolean z9 = this.O;
        if (mclVar.q()) {
            mclVar2 = mclVar;
            nenVar2 = mta.a;
            z7 = false;
            z6 = true;
            z8 = false;
            jK = 0;
            j = -9223372036854775807L;
            j2 = -9223372036854775807L;
        } else {
            mcj mcjVar2 = this.s;
            nen nenVar4 = mtaVar.c;
            Object obj3 = nenVar4.a;
            boolean zAg = ag(mtaVar, mcjVar2);
            long j4 = (nenVar4.b() || zAg) ? mtaVar.d : mtaVar.t;
            mck mckVar2 = this.r;
            if (mrxVar != null) {
                nenVar = nenVar4;
                z2 = true;
                j = -9223372036854775807L;
                Pair pairN = n(mclVar, mrxVar, true, i7, z9, mckVar2, mcjVar2);
                if (pairN == null) {
                    iG2 = mclVar.g(z9);
                    obj2 = obj3;
                    jLongValue3 = j4;
                    z3 = false;
                    z5 = false;
                } else {
                    if (mrxVar.c == -9223372036854775807L) {
                        iG2 = mclVar.o(pairN.first, mcjVar2).c;
                        obj2 = obj3;
                        jLongValue3 = j4;
                        z3 = false;
                    } else {
                        obj2 = pairN.first;
                        jLongValue3 = ((Long) pairN.second).longValue();
                        iG2 = -1;
                        z3 = true;
                    }
                    z5 = mtaVar.f == 4;
                    z2 = false;
                }
                obj = obj2;
                mckVar = mckVar2;
                jLongValue2 = jLongValue3;
                i = iG2;
            } else {
                nenVar = nenVar4;
                mckVar = mckVar2;
                j = -9223372036854775807L;
                mcl mclVar4 = mtaVar.b;
                if (mclVar4.q()) {
                    iG = mclVar.g(z9);
                } else if (mclVar.a(obj3) == -1) {
                    int iA2 = a(mckVar, mcjVar2, i7, z9, obj3, mclVar4, mclVar);
                    mckVar = mckVar;
                    mcjVar2 = mcjVar2;
                    obj3 = obj3;
                    if (iA2 == -1) {
                        iA2 = mclVar.g(z9);
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    i = iA2;
                    z2 = z4;
                    obj = obj3;
                    jLongValue2 = j4;
                    z3 = false;
                    z5 = false;
                } else if (j4 == -9223372036854775807L) {
                    iG = mclVar.o(obj3, mcjVar2).c;
                } else if (zAg) {
                    mclVar4.o(obj3, mcjVar2);
                    if (mclVar4.p(mcjVar2.c, mckVar).n == mclVar4.a(obj3)) {
                        Pair pairL = mclVar.l(mckVar, mcjVar2, mclVar.o(obj3, mcjVar2).c, j4 + mcjVar2.e);
                        obj = pairL.first;
                        jLongValue = ((Long) pairL.second).longValue();
                    } else {
                        obj = obj3;
                        jLongValue = j4;
                    }
                    jLongValue2 = jLongValue;
                    i = -1;
                    z2 = false;
                    z3 = true;
                    z5 = false;
                } else {
                    obj = obj3;
                    i = -1;
                    jLongValue2 = j4;
                    z2 = false;
                    z3 = false;
                    z5 = false;
                }
                i = iG;
                obj = obj3;
                jLongValue2 = j4;
                z2 = false;
                z3 = false;
                z5 = false;
            }
            if (i != -1) {
                mcjVar = mcjVar2;
                Pair pairL2 = mclVar.l(mckVar, mcjVar, i, -9223372036854775807L);
                mclVar2 = mclVar;
                obj = pairL2.first;
                jLongValue2 = ((Long) pairL2.second).longValue();
                j2 = j;
            } else {
                mcjVar = mcjVar2;
                mclVar2 = mclVar;
                j2 = jLongValue2;
            }
            nen nenVarG = msiVar.g(mclVar2, obj, jLongValue2);
            int i8 = nenVarG.e;
            boolean z10 = obj3.equals(obj) && !nenVar.b() && !nenVarG.b() && (i8 == -1 || ((i2 = nenVar.e) != -1 && i8 >= i2));
            mcj mcjVarO = mclVar2.o(obj, mcjVar);
            if (!zAg && j4 == j2 && obj3.equals(nenVarG.a)) {
                if (nenVar.b()) {
                    mcjVarO.k(nenVar.b);
                }
                if (nenVarG.b()) {
                    mcjVarO.k(nenVarG.b);
                }
            }
            if (true == z10) {
                nenVarG = nenVar;
            }
            if (nenVarG.b()) {
                if (nenVarG.equals(nenVar)) {
                    jLongValue2 = mtaVar.t;
                } else {
                    mclVar2.o(nenVarG.a, mcjVar);
                    if (nenVarG.c == mcjVar.d(nenVarG.b)) {
                        mcjVar.i();
                    }
                    jLongValue2 = 0;
                }
            }
            nenVar2 = nenVarG;
            jK = jLongValue2;
            z6 = z2;
            z7 = z3;
            z8 = z5;
        }
        boolean z11 = (this.G.c.equals(nenVar2) && jK == this.G.t) ? false : true;
        if (z6) {
            try {
                if (this.G.f != 1) {
                    i3 = 4;
                    try {
                        S(4);
                    } catch (Throwable th) {
                        th = th;
                        i5 = 4;
                        mclVar3 = mclVar2;
                        i6 = 2;
                        mta mtaVar2 = this.G;
                        mcl mclVar5 = mtaVar2.b;
                        nen nenVar5 = mtaVar2.c;
                        if (true == z7) {
                        }
                        nenVar3 = nenVar2;
                        ac(mclVar3, nenVar3, mclVar5, nenVar5, j, false);
                        if (!z11) {
                        }
                        K();
                        M(mclVar3, this.G.b);
                        this.G = this.G.h(mclVar3);
                        if (!mclVar3.q()) {
                        }
                        y(false);
                        this.e.j(i6);
                        throw th;
                    }
                } else {
                    i3 = 4;
                }
                i4 = 2;
                try {
                    J(false, false, false, true);
                } catch (Throwable th2) {
                    th = th2;
                    i5 = i3;
                    mclVar3 = mclVar2;
                    i6 = i4;
                    mta mtaVar22 = this.G;
                    mcl mclVar52 = mtaVar22.b;
                    nen nenVar52 = mtaVar22.c;
                    long j5 = true == z7 ? j : jK;
                    nenVar3 = nenVar2;
                    ac(mclVar3, nenVar3, mclVar52, nenVar52, j5, false);
                    if (!z11 || j2 != this.G.d) {
                        mta mtaVar3 = this.G;
                        Object obj4 = mtaVar3.c.a;
                        mcl mclVar6 = mtaVar3.b;
                        this.G = o(nenVar3, jK, j2, this.G.e, (z11 || !z || mclVar6.q() || mclVar6.o(obj4, this.s).f) ? false : true, mclVar3.a(obj4) != -1 ? i5 : 3);
                    }
                    K();
                    M(mclVar3, this.G.b);
                    this.G = this.G.h(mclVar3);
                    if (!mclVar3.q()) {
                        this.R = null;
                    }
                    y(false);
                    this.e.j(i6);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                i3 = 4;
                i4 = 2;
                i5 = i3;
                mclVar3 = mclVar2;
                i6 = i4;
                mta mtaVar222 = this.G;
                mcl mclVar522 = mtaVar222.b;
                nen nenVar522 = mtaVar222.c;
                if (true == z7) {
                }
                nenVar3 = nenVar2;
                ac(mclVar3, nenVar3, mclVar522, nenVar522, j5, false);
                if (!z11) {
                    mta mtaVar32 = this.G;
                    Object obj42 = mtaVar32.c.a;
                    mcl mclVar62 = mtaVar32.b;
                    if (z11) {
                        this.G = o(nenVar3, jK, j2, this.G.e, (z11 || !z || mclVar62.q() || mclVar62.o(obj42, this.s).f) ? false : true, mclVar3.a(obj42) != -1 ? i5 : 3);
                    }
                }
                K();
                M(mclVar3, this.G.b);
                this.G = this.G.h(mclVar3);
                if (!mclVar3.q()) {
                }
                y(false);
                this.e.j(i6);
                throw th;
            }
        } else {
            i3 = 4;
            i4 = 2;
        }
        for (mtm mtmVar : this.a) {
            try {
                mtmVar.a.J(mclVar2);
                mth mthVar = mtmVar.c;
                if (mthVar != null) {
                    mthVar.J(mclVar2);
                }
            } catch (Throwable th4) {
                th = th4;
                mclVar3 = mclVar2;
                i6 = i4;
                i5 = 4;
                mta mtaVar2222 = this.G;
                mcl mclVar5222 = mtaVar2222.b;
                nen nenVar5222 = mtaVar2222.c;
                if (true == z7) {
                }
                nenVar3 = nenVar2;
                ac(mclVar3, nenVar3, mclVar5222, nenVar5222, j5, false);
                if (!z11) {
                }
                K();
                M(mclVar3, this.G.b);
                this.G = this.G.h(mclVar3);
                if (!mclVar3.q()) {
                }
                y(false);
                this.e.j(i6);
                throw th;
            }
        }
        if (!z11) {
            msf msfVar2 = msiVar.f;
            long jH = msfVar2 == null ? 0L : h(msfVar2);
            long jH2 = (!ae() || (msfVar = msiVar.g) == null) ? 0L : h(msfVar);
            long j6 = this.S;
            msf msfVar3 = msiVar.e;
            msf msfVar4 = null;
            while (true) {
                if (msfVar3 == null) {
                    iA = 0;
                    break;
                }
                msg msgVar = msfVar3.g;
                if (msfVar4 != null) {
                    msg msgVarD = msiVar.d(mclVar2, msfVar4, j6);
                    if (msgVarD == null) {
                        break;
                    }
                    j3 = jH;
                    if (msgVar.b != msgVarD.b || !msgVar.a.equals(msgVarD.a)) {
                        break;
                    } else {
                        msgVarF = msgVarD;
                    }
                } else {
                    msgVarF = msiVar.f(mclVar2, msgVar);
                    j3 = jH;
                }
                msfVar3.g = msgVarF.a(msgVar.c);
                long j7 = msgVar.e;
                long j8 = msgVarF.e;
                if (j7 != j8) {
                    msfVar3.k();
                    long jF = j8 == j ? Long.MAX_VALUE : msfVar3.f(j8);
                    if (msfVar3 == msiVar.f) {
                        boolean z12 = msfVar3.g.g;
                        boolean z13 = j3 == Long.MIN_VALUE || j3 >= jF;
                        boolean z14 = msfVar3 == msiVar.g && (jH2 == Long.MIN_VALUE || jH2 >= jF);
                        iA = msiVar.a(msfVar3);
                        if (iA == 0) {
                            if (j7 == j) {
                                long j9 = msgVar.d;
                                j7 = j;
                            }
                            int i9 = (!z13 || j7 == j) ? 0 : 1;
                            iA = z14 ? i9 | 2 : i9;
                        }
                    }
                } else {
                    msfVar4 = msfVar3;
                    msfVar3 = msfVar3.i;
                    jH = j3;
                }
            }
            if ((iA & 1) != 0) {
                O(false);
            } else if ((iA & 2) != 0) {
                q();
            }
        } else if (!mclVar2.q()) {
            for (msf msfVar5 = msiVar.e; msfVar5 != null; msfVar5 = msfVar5.i) {
                if (msfVar5.g.a.equals(nenVar2)) {
                    msfVar5.g = msiVar.f(mclVar2, msfVar5.g);
                    msfVar5.k();
                }
            }
            jK = k(nenVar2, jK, z8);
        }
        mta mtaVar4 = this.G;
        mcl mclVar7 = mtaVar4.b;
        nen nenVar6 = mtaVar4.c;
        long j10 = true != z7 ? j : jK;
        nen nenVar7 = nenVar2;
        int i10 = i4;
        ac(mclVar, nenVar7, mclVar7, nenVar6, j10, false);
        if (z11 || j2 != this.G.d) {
            mta mtaVar5 = this.G;
            Object obj5 = mtaVar5.c.a;
            mcl mclVar8 = mtaVar5.b;
            this.G = o(nenVar7, jK, j2, this.G.e, z11 && z && !mclVar8.q() && !mclVar8.o(obj5, this.s).f, mclVar.a(obj5) == -1 ? 4 : 3);
        }
        K();
        M(mclVar, this.G.b);
        this.G = this.G.h(mclVar);
        if (!mclVar.q()) {
            this.R = null;
        }
        y(false);
        this.e.j(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngd
    public final /* bridge */ /* synthetic */ void b(nge ngeVar) {
        this.e.d(9, (nel) ngeVar).b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nkz
    public final void c(long j, long j2, mau mauVar, MediaFormat mediaFormat) {
        if (this.E) {
            this.e.c(37).b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nek
    public final void d(nel nelVar) {
        this.e.d(8, nelVar).b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(mac macVar, boolean z) {
        this.e.g(31, z ? 1 : 0, macVar).b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:212:0x04c5 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:246:0x05a9 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:248:0x05ab */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:250:0x05ad */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:252:0x05af */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:254:0x05b1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:256:0x05b3 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:258:0x05b5 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:334:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0705  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r19v0, types: [mry] */
    /* JADX WARN: Type inference failed for: r4v6, types: [min, nit] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) throws Throwable {
        boolean z;
        int i;
        boolean z2;
        mpn mpnVar;
        int i2;
        nen nenVar;
        msf msfVar;
        msf msfVar2;
        msz mszVar;
        int i3;
        mac macVar;
        ?? r14 = 4;
        r14 = 4;
        r14 = 4;
        r14 = 4;
        r14 = 4;
        r14 = 4;
        r14 = 4;
        int i4 = 0;
        try {
            try {
                try {
                    msfVar2 = null;
                    macVar = null;
                } catch (RuntimeException e) {
                    e = e;
                    z2 = false;
                    r14 = 1;
                }
            } catch (mpn e2) {
                e = e2;
                z = false;
                i = 4;
            }
        } catch (mby e3) {
            e = e3;
            r14 = 1;
        } catch (mhp e4) {
            e = e4;
            r14 = 1;
        } catch (nac e5) {
            e = e5;
            r14 = 1;
        } catch (nde e6) {
            e = e6;
            r14 = 1;
        } catch (IOException e7) {
            e = e7;
            r14 = 1;
        }
        try {
            try {
            } catch (mpn e8) {
                e = e8;
            }
        } catch (mby e9) {
            e = e9;
            x(e, e.b == r14 ? r14 != e.a ? 3003 : 3001 : 1000);
            E();
            return r14;
        } catch (mhp e10) {
            e = e10;
            x(e, e.a);
            E();
            return r14;
        } catch (IOException e11) {
            e = e11;
            x(e, 2000);
            E();
            return r14;
        } catch (RuntimeException e12) {
            e = e12;
        } catch (mpn e13) {
            e = e13;
        } catch (nac e14) {
            e = e14;
            x(e, e.a);
            E();
            return r14;
        } catch (nde e15) {
            e = e15;
            x(e, 1002);
            E();
            return r14;
        }
        switch (message.what) {
            case 1:
                r14 = 1;
                R(message.arg1 != 0, message.arg2 >> 4, true, message.arg2 & 15);
                E();
                return r14;
            case 2:
                r14 = 1;
                t();
                E();
                return r14;
            case 3:
                r14 = 1;
                P((mrx) message.obj, true);
                E();
                return r14;
            case 4:
                r14 = 1;
                Q((mca) message.obj);
                A(this.u.b(), true);
                E();
                return r14;
            case 5:
                r14 = 1;
                this.B = (mtq) message.obj;
                E();
                return r14;
            case 6:
                r14 = 1;
                V(false, true);
                E();
                return r14;
            case 7:
                mem memVar = (mem) message.obj;
                try {
                    J(true, false, true, false);
                    int i5 = 0;
                    while (true) {
                        mtm[] mtmVarArr = this.a;
                        if (i5 >= mtmVarArr.length) {
                            mpi mpiVar = this.m;
                            mpiVar.c(this.x);
                            if (mpiVar.e.isEmpty()) {
                                mpiVar.f = -1L;
                            }
                            mpb mpbVar = this.A;
                            mpbVar.a = null;
                            mpbVar.b();
                            mpbVar.d(0);
                            this.c.h();
                            S(1);
                            return true;
                        }
                        this.b[i5].o();
                        mtm mtmVar = mtmVarArr[i5];
                        mtmVar.a.C();
                        mtmVar.e = false;
                        mth mthVar = mtmVar.c;
                        if (mthVar != null) {
                            mthVar.C();
                            mtmVar.f = false;
                        }
                        i5++;
                    }
                } finally {
                    this.q.a();
                    memVar.e();
                }
            case 8:
                i = 4;
                nel nelVar = (nel) message.obj;
                msi msiVar = this.w;
                if (msiVar.m(nelVar)) {
                    msf msfVar3 = msiVar.h;
                    mee.f(msfVar3);
                    if (!msfVar3.e) {
                        float f = this.u.b().b;
                        mta mtaVar = this.G;
                        mcl mclVar = mtaVar.b;
                        boolean z3 = mtaVar.m;
                        msfVar3.p(mclVar);
                    }
                    nen nenVar2 = msfVar3.g.a;
                    ak(msfVar3.k);
                    if (msfVar3 == msiVar.e) {
                        L(msfVar3.g.b);
                        v();
                        msfVar3.h = true;
                        mta mtaVar2 = this.G;
                        try {
                            nen nenVar3 = mtaVar2.c;
                            long j = msfVar3.g.b;
                            r14 = 1;
                            this.G = o(nenVar3, j, mtaVar2.d, j, false, 5);
                        } catch (RuntimeException e16) {
                            e = e16;
                            r14 = 1;
                            z2 = false;
                            int i6 = 1004;
                            if (!(e instanceof IllegalStateException) && !(e instanceof IllegalArgumentException)) {
                                i6 = 1000;
                            }
                            mpn mpnVar2 = new mpn(2, e, i6);
                            mff.d("ExoPlayerImplInternal", "Playback error", mpnVar2);
                            V(r14, z2);
                            this.G = this.G.e(mpnVar2);
                            E();
                            return r14;
                        } catch (mpn e17) {
                            e = e17;
                            r14 = 1;
                            z = false;
                            if (e.c == r14) {
                                e = e.a(msfVar.g.a);
                                break;
                            }
                            if (e.c == r14) {
                                mpnVar = this.W;
                                if (mpnVar != null) {
                                }
                                if (e.c == r14) {
                                }
                                if (e.i) {
                                    mff.d("ExoPlayerImplInternal", "Playback error", e);
                                    V(r14, z);
                                    this.G = this.G.e(e);
                                    break;
                                }
                                break;
                            }
                            E();
                            return r14;
                        }
                    } else {
                        r14 = 1;
                    }
                    C();
                } else {
                    r14 = 1;
                    while (true) {
                        if (i4 < msiVar.l.size()) {
                            msf msfVar4 = (msf) msiVar.l.get(i4);
                            if (msfVar4.a == nelVar) {
                                msfVar2 = msfVar4;
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (msfVar2 != null) {
                        mee.c(!msfVar2.e);
                        float f2 = this.u.b().b;
                        mta mtaVar3 = this.G;
                        mcl mclVar2 = mtaVar3.b;
                        boolean z4 = mtaVar3.m;
                        msfVar2.p(mclVar2);
                        if (msiVar.n(nelVar)) {
                            D();
                        }
                    }
                }
                E();
                return r14;
            case 9:
                nel nelVar2 = (nel) message.obj;
                msi msiVar2 = this.w;
                if (msiVar2.m(nelVar2)) {
                    msiVar2.k(this.S);
                    C();
                } else if (msiVar2.n(nelVar2)) {
                    D();
                }
                r14 = 1;
                E();
                return r14;
            case 10:
                H();
                r14 = 1;
                E();
                return r14;
            case 11:
                int i7 = message.arg1;
                this.N = i7;
                msi msiVar3 = this.w;
                mcl mclVar3 = this.G.b;
                msiVar3.b = i7;
                int iB = msiVar3.b(mclVar3);
                if ((iB & 1) != 0) {
                    O(true);
                } else if ((iB & 2) != 0) {
                    q();
                }
                y(false);
                r14 = 1;
                E();
                return r14;
            case 12:
                boolean z5 = message.arg1 != 0;
                this.O = z5;
                msi msiVar4 = this.w;
                mcl mclVar4 = this.G.b;
                msiVar4.c = z5;
                int iB2 = msiVar4.b(mclVar4);
                if ((iB2 & 1) != 0) {
                    O(true);
                } else if ((iB2 & 2) != 0) {
                    q();
                }
                y(false);
                r14 = 1;
                E();
                return r14;
            case 13:
                boolean z6 = message.arg1 != 0;
                mem memVar2 = (mem) message.obj;
                if (this.P != z6) {
                    this.P = z6;
                    if (!z6) {
                        for (mtm mtmVar2 : this.a) {
                            mtmVar2.h();
                        }
                    }
                }
                if (memVar2 != null) {
                    memVar2.e();
                }
                r14 = 1;
                E();
                return r14;
            case 14:
                mte mteVar = (mte) message.obj;
                long j2 = mteVar.e;
                if (mteVar.d == this.f) {
                    f(mteVar);
                    int i8 = this.G.f;
                    if (i8 == 3 || i8 == 2) {
                        this.e.j(2);
                    }
                } else {
                    this.e.d(15, mteVar).b();
                }
                r14 = 1;
                E();
                return r14;
            case 15:
                final mte mteVar2 = (mte) message.obj;
                Looper looper = mteVar2.d;
                if (looper.getThread().isAlive()) {
                    this.g.b(looper, null).b(new Runnable() { // from class: mrp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                mry.f(mteVar2);
                            } catch (mpn e18) {
                                mff.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e18);
                                throw new RuntimeException(e18);
                            }
                        }
                    });
                } else {
                    mff.f("TAG", "Trying to send message on a dead thread.");
                    mteVar2.a(false);
                }
                r14 = 1;
                E();
                return r14;
            case 16:
                A((mca) message.obj, false);
                r14 = 1;
                E();
                return r14;
            case 17:
                mrt mrtVar = (mrt) message.obj;
                this.H.a(1);
                int i9 = mrtVar.b;
                if (i9 != -1) {
                    this.R = new mrx(new mtg(mrtVar.a, mrtVar.d), i9, mrtVar.c);
                }
                msz mszVar2 = this.h;
                List list = mrtVar.a;
                ngf ngfVar = mrtVar.d;
                List list2 = mszVar2.a;
                mszVar2.f(0, list2.size());
                z(mszVar2.g(list2.size(), list, ngfVar), false);
                r14 = 1;
                E();
                return r14;
            case 18:
                mrt mrtVar2 = (mrt) message.obj;
                int iA = message.arg1;
                this.H.a(1);
                msz mszVar3 = this.h;
                if (iA == -1) {
                    iA = mszVar3.a();
                }
                z(mszVar3.g(iA, mrtVar2.a, mrtVar2.d), false);
                r14 = 1;
                E();
                return r14;
            case 19:
                mru mruVar = (mru) message.obj;
                this.H.a(1);
                msz mszVar4 = this.h;
                int i10 = mruVar.a;
                int i11 = mruVar.b;
                int i12 = mruVar.c;
                ngf ngfVar2 = mruVar.d;
                mee.a(mszVar4.a() >= 0);
                mszVar4.k = null;
                z(mszVar4.b(), false);
                r14 = 1;
                E();
                return r14;
            case 20:
                int i13 = message.arg1;
                int i14 = message.arg2;
                ngf ngfVar3 = (ngf) message.obj;
                this.H.a(1);
                msz mszVar5 = this.h;
                mee.a(i13 >= 0 && i13 <= i14 && i14 <= mszVar5.a());
                mszVar5.k = ngfVar3;
                mszVar5.f(i13, i14);
                z(mszVar5.b(), false);
                r14 = 1;
                E();
                return r14;
            case 21:
                ngf ngfVarB = (ngf) message.obj;
                this.H.a(1);
                msz mszVar6 = this.h;
                int iA2 = mszVar6.a();
                if (ngfVarB.a() != iA2) {
                    ngfVarB = new ngf(new Random(ngfVarB.a.nextLong())).b(iA2);
                }
                mszVar6.k = ngfVarB;
                z(mszVar6.b(), false);
                r14 = 1;
                E();
                return r14;
            case 22:
                z(this.h.b(), true);
                r14 = 1;
                E();
                return r14;
            case 23:
                this.I = message.arg1 != 0;
                K();
                if (this.J) {
                    msi msiVar5 = this.w;
                    if (msiVar5.f != msiVar5.e) {
                        O(true);
                        y(false);
                    }
                }
                r14 = 1;
                E();
                return r14;
            case 24:
            default:
                return false;
            case 25:
                I();
                r14 = 1;
                E();
                return r14;
            case 26:
                I();
                r14 = 1;
                E();
                return r14;
            case 27:
                int i15 = message.arg1;
                int i16 = message.arg2;
                List list3 = (List) message.obj;
                this.H.a(1);
                msz mszVar7 = this.h;
                mee.a(i15 >= 0 && i15 <= i16 && i16 <= mszVar7.a());
                mee.a(list3.size() == i16 - i15);
                for (int i17 = i15; i17 < i16; i17++) {
                    ((msx) mszVar7.a.get(i17)).a.q((mbo) list3.get(i17 - i15));
                }
                z(mszVar7.b(), false);
                r14 = 1;
                E();
                return r14;
            case 28:
                mqa mqaVar = (mqa) message.obj;
                this.l = mqaVar;
                msi msiVar6 = this.w;
                mcl mclVar5 = this.G.b;
                msiVar6.d = mqaVar;
                long j3 = msiVar6.d.b;
                msiVar6.l();
                r14 = 1;
                E();
                return r14;
            case 29:
                try {
                    this.H.a(1);
                    J(false, false, false, true);
                    mpi mpiVar2 = this.m;
                    mwx mwxVar = this.x;
                    long id = Thread.currentThread().getId();
                    long j4 = mpiVar2.f;
                    mee.d(j4 == -1 || j4 == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
                    mpiVar2.f = id;
                    HashMap map = mpiVar2.e;
                    if (!map.containsKey(mwxVar)) {
                        map.put(mwxVar, new mph());
                    }
                    mph mphVar = (mph) map.get(mwxVar);
                    mee.f(mphVar);
                    mphVar.b = 13107200;
                    mphVar.a = false;
                    S(true != this.G.b.q() ? 2 : 4);
                    Y();
                    mszVar = this.h;
                    ?? r4 = this.p;
                    mee.c(!mszVar.i);
                    mszVar.j = r4;
                    i3 = 0;
                } catch (mpn e18) {
                    e = e18;
                    i = 4;
                    z = false;
                    r14 = 1;
                    if (e.c == r14 && (msfVar = this.w.f) != null && e.h == null) {
                        e = e.a(msfVar.g.a);
                    }
                    if (e.c == r14 || (nenVar = e.h) == null) {
                        mpnVar = this.W;
                        if (mpnVar != null) {
                            mpnVar.addSuppressed(e);
                            e = this.W;
                        }
                        if (e.c == r14) {
                            msi msiVar7 = this.w;
                            if (msiVar7.e != msiVar7.f) {
                                while (true) {
                                    msf msfVar5 = msiVar7.e;
                                    if (msfVar5 != msiVar7.f) {
                                        msiVar7.c();
                                    } else {
                                        mee.f(msfVar5);
                                        E();
                                        msg msgVar = msfVar5.g;
                                        nen nenVar4 = msgVar.a;
                                        long j5 = msgVar.b;
                                        this.G = o(nenVar4, j5, msgVar.c, j5, true, 0);
                                    }
                                }
                            }
                        }
                        if (e.i || !(this.W == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                            mff.d("ExoPlayerImplInternal", "Playback error", e);
                            V(r14, z);
                            this.G = this.G.e(e);
                        } else {
                            mff.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                            if (this.W == null) {
                                this.W = e;
                            }
                            mew mewVar = this.e;
                            mewVar.k(mewVar.d(25, e));
                        }
                    } else {
                        int i18 = e.e;
                        msi msiVar8 = this.w;
                        msf msfVar6 = msiVar8.g;
                        if (msfVar6 != null && msfVar6.g.a.equals(nenVar)) {
                            mtm mtmVar3 = this.a[i18];
                            msf msfVar7 = msiVar8.g;
                            boolean z7 = (mtmVar3.m() && mtmVar3.d(msfVar7) == mtmVar3.a) ? r14 == true ? 1 : 0 : z;
                            boolean z8 = (mtmVar3.q() && mtmVar3.d(msfVar7) == mtmVar3.c) ? r14 == true ? 1 : 0 : z;
                            if (z7 || z8) {
                                this.Z = r14;
                                q();
                                msf msfVar8 = msiVar8.g;
                                msf msfVar9 = msiVar8.e;
                                if (msfVar9 != msfVar8) {
                                    while (msfVar9 != null) {
                                        msf msfVar10 = msfVar9.i;
                                        if (msfVar10 != msfVar8) {
                                            msfVar9 = msfVar10;
                                        }
                                    }
                                }
                                msiVar8.a(msfVar9);
                                if (this.G.f != i) {
                                    C();
                                    this.e.j(2);
                                }
                            }
                        }
                    }
                    E();
                    return r14;
                }
                while (true) {
                    List list4 = mszVar.a;
                    if (i3 >= list4.size()) {
                        mszVar.i = true;
                        this.e.j(2);
                        r14 = 1;
                        E();
                        return r14;
                    }
                    msx msxVar = (msx) list4.get(i3);
                    mszVar.d(msxVar);
                    mszVar.f.add(msxVar);
                    i3++;
                }
                break;
            case 30:
                Pair pair = (Pair) message.obj;
                Object obj = pair.first;
                mem memVar3 = (mem) pair.second;
                for (mtm mtmVar4 : this.a) {
                    if (mtmVar4.b() == 2) {
                        int i19 = mtmVar4.d;
                        if (i19 == 4 || i19 == 1) {
                            mth mthVar2 = mtmVar4.c;
                            mee.f(mthVar2);
                            mthVar2.r(1, obj);
                        } else {
                            mtmVar4.a.r(1, obj);
                        }
                    }
                }
                int i20 = this.G.f;
                if (i20 == 3 || i20 == 2) {
                    this.e.j(2);
                }
                if (memVar3 != null) {
                    memVar3.e();
                }
                r14 = 1;
                E();
                return r14;
            case 31:
                mac macVar2 = (mac) message.obj;
                int i21 = message.arg1;
                this.c.i(macVar2);
                mpb mpbVar2 = this.A;
                if (i21 != 0) {
                    macVar = macVar2;
                }
                if (!Objects.equals(mpbVar2.b, macVar)) {
                    mpbVar2.b = macVar;
                    mpbVar2.c = macVar == null ? 0 : 1;
                    mee.b(true, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
                }
                Y();
                r14 = 1;
                E();
                return r14;
            case 32:
                T(((Float) message.obj).floatValue());
                r14 = 1;
                E();
                return r14;
            case 33:
                int i22 = message.arg1;
                mta mtaVar4 = this.G;
                aa(mtaVar4.m, i22, mtaVar4.o, mtaVar4.n);
                r14 = 1;
                E();
                return r14;
            case 34:
                T(this.aa);
                r14 = 1;
                E();
                return r14;
            case 35:
                nkz nkzVar = (nkz) message.obj;
                for (mtm mtmVar5 : this.a) {
                    if (mtmVar5.b() == 2) {
                        mtmVar5.a.r(7, nkzVar);
                        mth mthVar3 = mtmVar5.c;
                        if (mthVar3 != null) {
                            mthVar3.r(7, nkzVar);
                        }
                    }
                }
                r14 = 1;
                E();
                return r14;
            case 36:
                boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                if (!zBooleanValue) {
                    this.E = false;
                    this.e.a(37);
                    mrx mrxVar = this.F;
                    if (mrxVar != null) {
                        P(mrxVar, false);
                        this.F = null;
                    }
                }
                this.D = zBooleanValue;
                p();
                r14 = 1;
                E();
                return r14;
            case 37:
                this.E = false;
                mrx mrxVar2 = this.F;
                if (mrxVar2 != null) {
                    P(mrxVar2, false);
                    this.F = null;
                }
                r14 = 1;
                E();
                return r14;
            case 38:
                this.C = (mtp) message.obj;
                p();
                r14 = 1;
                E();
                return r14;
        }
    }
}
