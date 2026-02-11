package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nfq implements nel, nnu, nja, njd, nga {
    public static final Map a;
    public static final mau b;
    private final mhl A;
    private final nap B;
    private final nak C;
    private final mau D;
    private final long E;
    private boolean H;
    private boolean I;
    private boolean J;
    private nfp K;
    private boolean M;
    private boolean N;
    private int O;
    private final niu Q;
    public final nex c;
    public final nfm d;
    public final nff g;
    public nek k;
    public nqv l;
    public boolean n;
    public noq o;
    public long p;
    public boolean q;
    public boolean r;
    public boolean s;
    public long t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    private final Uri z;
    public final long e = 1048576;
    public final njg f = new njg(new njl(mgb.R("ExoPlayer:Loader:ProgressiveMediaPeriod"), new meo() { // from class: niz
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.meo
        public final void a(Object obj) {
            ((ExecutorService) obj).shutdown();
        }
    }));
    private final mem F = new mem();
    public final Runnable h = new Runnable() { // from class: nfh
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.lang.Runnable
        public final void run() {
            this.a.s();
        }
    };
    public final Runnable i = new Runnable() { // from class: nfi
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.lang.Runnable
        public final void run() {
            nfq nfqVar = this.a;
            if (nfqVar.x) {
                return;
            }
            nek nekVar = nfqVar.k;
            mee.f(nekVar);
            nekVar.b(nfqVar);
        }
    };
    public final Handler j = mgb.E();
    private nfo[] G = new nfo[0];
    public ngb[] m = new ngb[0];
    private long P = -9223372036854775807L;
    private int L = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        a = DesugarCollections.unmodifiableMap(map);
        mat matVar = new mat();
        matVar.a = "icy";
        matVar.c("application/x-icy");
        b = new mau(matVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nfq(Uri uri, mhl mhlVar, nff nffVar, nap napVar, nak nakVar, nex nexVar, nfm nfmVar, niu niuVar, int i, mau mauVar, long j) {
        this.z = uri;
        this.A = mhlVar;
        this.B = napVar;
        this.C = nakVar;
        this.c = nexVar;
        this.d = nfmVar;
        this.Q = niuVar;
        this.D = mauVar;
        this.g = nffVar;
        this.E = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void A() {
        mee.c(this.n);
        mee.f(this.K);
        mee.f(this.o);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void B() {
        nfl nflVar = new nfl(this, this.z, this.A, this.g, this, this.F);
        if (this.n) {
            mee.c(C());
            long j = this.p;
            if (j != -9223372036854775807L && this.P > j) {
                this.w = true;
                this.P = -9223372036854775807L;
                return;
            }
            noq noqVar = this.o;
            mee.f(noqVar);
            nflVar.b(noqVar.b(this.P).a.c, this.P);
            for (ngb ngbVar : this.m) {
                ngbVar.g = this.P;
            }
            this.P = -9223372036854775807L;
        }
        this.v = b();
        njg njgVar = this.f;
        Looper looperMyLooper = Looper.myLooper();
        mee.g(looperMyLooper);
        njgVar.d = null;
        SystemClock.elapsedRealtime();
        new njc(njgVar, looperMyLooper, nflVar, this).b(0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean C() {
        return this.P != -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084 A[RETURN] */
    @Override // defpackage.nel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(long j, mtq mtqVar) {
        A();
        if (!this.o.y()) {
            return 0L;
        }
        noo nooVarB = this.o.b(j);
        nor norVar = nooVarB.a;
        nor norVar2 = nooVarB.b;
        long j2 = mtqVar.c;
        if (j2 == 0) {
            if (mtqVar.d == 0) {
                return j;
            }
            j2 = 0;
        }
        long j3 = norVar.b;
        String str = mgb.a;
        long j4 = j - j2;
        long j5 = mtqVar.d;
        long j6 = j + j5;
        long j7 = j ^ j6;
        long j8 = j5 ^ j6;
        if (((j2 ^ j) & (j ^ j4)) < 0) {
            j4 = Long.MIN_VALUE;
        }
        if ((j7 & j8) < 0) {
            j6 = Long.MAX_VALUE;
        }
        boolean z = j4 <= j3 && j3 <= j6;
        long j9 = norVar2.b;
        boolean z2 = j4 <= j9 && j9 <= j6;
        if (!z || !z2) {
            if (!z) {
                return z2 ? j9 : j4;
            }
            return j3;
        }
        if (Math.abs(j3 - j) <= Math.abs(j9 - j)) {
            return j3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        int iC = 0;
        for (ngb ngbVar : this.m) {
            iC += ngbVar.c();
        }
        return iC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel, defpackage.nge
    public final long c() {
        long jD;
        A();
        if (this.w || this.O == 0) {
            return Long.MIN_VALUE;
        }
        if (C()) {
            return this.P;
        }
        if (this.I) {
            int length = this.m.length;
            jD = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                nfp nfpVar = this.K;
                if (nfpVar.b[i] && nfpVar.c[i] && !this.m[i].q()) {
                    jD = Math.min(jD, this.m[i].f());
                }
            }
        } else {
            jD = Long.MAX_VALUE;
        }
        if (jD == Long.MAX_VALUE) {
            jD = d(false);
        }
        return jD == Long.MIN_VALUE ? this.t : jD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long d(boolean z) {
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.m.length; i++) {
            if (!z) {
                nfp nfpVar = this.K;
                mee.f(nfpVar);
                if (nfpVar.c[i]) {
                    jMax = Math.max(jMax, this.m[i].f());
                }
            }
        }
        return jMax;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel, defpackage.nge
    public final long e() {
        return c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final long f() {
        if (this.N) {
            this.N = false;
        } else {
            if (!this.r) {
                return -9223372036854775807L;
            }
            if (!this.w && b() <= this.v) {
                return -9223372036854775807L;
            }
            this.r = false;
        }
        return this.t;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
    @Override // defpackage.nel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long g(long j) {
        njg njgVar;
        A();
        boolean[] zArr = this.K.b;
        if (true != this.o.y()) {
            j = 0;
        }
        int i = 0;
        this.r = false;
        long j2 = this.t;
        this.t = j;
        if (C()) {
            this.P = j;
            return j;
        }
        if (this.L == 7 || !(this.w || this.f.b())) {
            this.u = false;
            this.P = j;
            this.w = false;
            this.N = false;
            njgVar = this.f;
            if (!njgVar.b()) {
                ngb[] ngbVarArr = this.m;
                int length = ngbVarArr.length;
                while (i < length) {
                    ngbVarArr[i].h();
                    i++;
                }
                njgVar.a();
                return j;
            }
            njgVar.d = null;
            ngb[] ngbVarArr2 = this.m;
            int length2 = ngbVarArr2.length;
            while (i < length2) {
                ngbVarArr2[i].k();
                i++;
            }
        } else {
            int length3 = this.m.length;
            for (int i2 = 0; i2 < length3; i2++) {
                ngb ngbVar = this.m[i2];
                if (ngbVar.a() != 0 || j2 != j) {
                    if (!(this.J ? ngbVar.s(ngbVar.e) : ngbVar.t(j, false)) && (zArr[i2] || !this.I)) {
                        this.u = false;
                        this.P = j;
                        this.w = false;
                        this.N = false;
                        njgVar = this.f;
                        if (!njgVar.b()) {
                        }
                    }
                }
            }
        }
        return j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final long h(nif[] nifVarArr, boolean[] zArr, ngc[] ngcVarArr, boolean[] zArr2, long j) {
        nif nifVar;
        A();
        nfp nfpVar = this.K;
        ngo ngoVar = nfpVar.a;
        boolean[] zArr3 = nfpVar.c;
        int i = this.O;
        int i2 = 0;
        for (int i3 = 0; i3 < nifVarArr.length; i3++) {
            ngc ngcVar = ngcVarArr[i3];
            if (ngcVar != null && (nifVarArr[i3] == null || !zArr[i3])) {
                int i4 = ((nfn) ngcVar).a;
                mee.c(zArr3[i4]);
                this.O--;
                zArr3[i4] = false;
                ngcVarArr[i3] = null;
            }
        }
        boolean z = !this.M ? j == 0 || this.J : i != 0;
        for (int i5 = 0; i5 < nifVarArr.length; i5++) {
            if (ngcVarArr[i5] == null && (nifVar = nifVarArr[i5]) != null) {
                mee.c(nifVar.h() == 1);
                mee.c(nifVar.e(0) == 0);
                int iA = ngoVar.a(nifVar.c());
                mee.c(!zArr3[iA]);
                this.O++;
                zArr3[iA] = true;
                this.N = nifVar.b().u | this.N;
                ngcVarArr[i5] = new nfn(this, iA);
                zArr2[i5] = true;
                if (!z) {
                    ngb ngbVar = this.m[iA];
                    z = (ngbVar.a() == 0 || ngbVar.t(j, true)) ? false : true;
                }
            }
        }
        if (this.O == 0) {
            this.u = false;
            this.r = false;
            this.N = false;
            njg njgVar = this.f;
            if (njgVar.b()) {
                ngb[] ngbVarArr = this.m;
                int length = ngbVarArr.length;
                while (i2 < length) {
                    ngbVarArr[i2].h();
                    i2++;
                }
                njgVar.a();
            } else {
                this.w = false;
                ngb[] ngbVarArr2 = this.m;
                int length2 = ngbVarArr2.length;
                while (i2 < length2) {
                    ngbVarArr2[i2].k();
                    i2++;
                }
            }
        } else if (z) {
            j = g(j);
            while (i2 < ngcVarArr.length) {
                if (ngcVarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.M = true;
        return j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final ngo i() {
        A();
        return this.K.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final void j() throws IOException {
        v();
        if (this.w && !this.n) {
            throw new mby("Loading finished before preparation is complete.", null, true, 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final void k(nek nekVar, long j) {
        this.k = nekVar;
        mau mauVar = this.D;
        if (mauVar == null) {
            this.F.e();
            B();
        } else {
            p(0, 3).i(mauVar);
            x(new noi(new long[]{0}, new long[]{0}, -9223372036854775807L));
            r();
            this.P = j;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final nox m(nfo nfoVar) {
        int length = this.m.length;
        for (int i = 0; i < length; i++) {
            if (nfoVar.equals(this.G[i])) {
                return this.m[i];
            }
        }
        if (this.H) {
            mff.f("ProgressiveMediaPeriod", "Extractor added new track (id=" + nfoVar.a + ") after finishing tracks.");
            return new nno();
        }
        ngb ngbVar = new ngb(this.Q, this.B, this.C);
        ngbVar.c = this;
        int i2 = length + 1;
        nfo[] nfoVarArr = (nfo[]) Arrays.copyOf(this.G, i2);
        nfoVarArr[length] = nfoVar;
        String str = mgb.a;
        this.G = nfoVarArr;
        ngb[] ngbVarArr = (ngb[]) Arrays.copyOf(this.m, i2);
        ngbVarArr[length] = ngbVar;
        this.m = ngbVarArr;
        return ngbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel, defpackage.nge
    public final boolean n(msd msdVar) {
        if (this.w) {
            return false;
        }
        njg njgVar = this.f;
        if (njgVar.d != null || this.u) {
            return false;
        }
        if ((this.n || this.D != null) && this.O == 0) {
            return false;
        }
        boolean zE = this.F.e();
        if (njgVar.b()) {
            return zE;
        }
        B();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel, defpackage.nge
    public final boolean o() {
        return this.f.b() && this.F.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnu
    public final nox p(int i, int i2) {
        return m(new nfo(i, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nel
    public final void q(long j) {
        if (this.J) {
            return;
        }
        A();
        if (C()) {
            return;
        }
        boolean[] zArr = this.K.c;
        int length = this.m.length;
        for (int i = 0; i < length; i++) {
            ngb ngbVar = this.m[i];
            ngbVar.a.c(ngbVar.u(j, zArr[i]));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnu
    public final void r() {
        this.H = true;
        this.j.post(this.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void s() {
        int i;
        if (this.x || this.n || !this.H || this.o == null) {
            return;
        }
        for (ngb ngbVar : this.m) {
            if (ngbVar.g() == null) {
                return;
            }
        }
        this.F.f();
        int length = this.m.length;
        mcm[] mcmVarArr = new mcm[length];
        boolean[] zArr = new boolean[length];
        for (int i2 = 0; i2 < length; i2++) {
            mau mauVarG = this.m[i2].g();
            mee.f(mauVarG);
            String str = mauVarG.o;
            boolean zI = mbw.i(str);
            boolean z = zI || mbw.l(str);
            zArr[i2] = z;
            this.I = z | this.I;
            this.J = this.E != -9223372036854775807L && length == 1 && mbw.j(str);
            nqv nqvVar = this.l;
            if (nqvVar != null) {
                if (zI || this.G[i2].b) {
                    mbt mbtVar = mauVarG.l;
                    mbt mbtVar2 = mbtVar == null ? new mbt(nqvVar) : mbtVar.c(nqvVar);
                    mat matVar = new mat(mauVarG);
                    matVar.k = mbtVar2;
                    mauVarG = new mau(matVar);
                }
                if (zI && mauVarG.h == -1 && mauVarG.i == -1 && (i = nqvVar.a) != -1) {
                    mat matVar2 = new mat(mauVarG);
                    matVar2.h = i;
                    mauVarG = new mau(matVar2);
                }
            }
            mau mauVarB = mauVarG.b(this.B.a(mauVarG));
            mcmVarArr[i2] = new mcm(Integer.toString(i2), mauVarB);
            this.N = mauVarB.u | this.N;
        }
        this.K = new nfp(new ngo(mcmVarArr), zArr);
        if (this.J && this.p == -9223372036854775807L) {
            this.p = this.E;
            this.o = new nfk(this, this.o);
        }
        this.d.a(this.p, this.o, this.q);
        this.n = true;
        nek nekVar = this.k;
        mee.f(nekVar);
        nekVar.d(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void t(int i) {
        A();
        nfp nfpVar = this.K;
        boolean[] zArr = nfpVar.d;
        if (zArr[i]) {
            return;
        }
        mau mauVarA = nfpVar.a.b(i).a(0);
        this.c.b(new nej(mbw.b(mauVarA.o), mauVarA, mgb.B(this.t), -9223372036854775807L));
        zArr[i] = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void u(int i) {
        A();
        if (this.u) {
            if (!this.I || this.K.b[i]) {
                if (this.m[i].r(false)) {
                    return;
                }
                this.P = 0L;
                this.u = false;
                this.r = true;
                this.t = 0L;
                this.v = 0;
                for (ngb ngbVar : this.m) {
                    ngbVar.k();
                }
                nek nekVar = this.k;
                mee.f(nekVar);
                nekVar.b(this);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void v() throws IOException {
        IOException iOException;
        int iA = nix.a(this.L);
        njg njgVar = this.f;
        IOException iOException2 = njgVar.d;
        if (iOException2 != null) {
            throw iOException2;
        }
        njc njcVar = njgVar.c;
        if (njcVar != null && (iOException = njcVar.a) != null && njcVar.b > iA) {
            throw iOException;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnu
    public final void w(final noq noqVar) {
        this.j.post(new Runnable() { // from class: nfj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.x(noqVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void x(noq noqVar) {
        this.o = this.l == null ? noqVar : new nop(-9223372036854775807L);
        this.p = noqVar.w();
        boolean z = false;
        if (!this.s && noqVar.w() == -9223372036854775807L) {
            z = true;
        }
        this.q = z;
        this.L = true == z ? 7 : 1;
        if (this.n) {
            this.d.a(this.p, noqVar, z);
        } else {
            s();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean y() {
        return this.r || C();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nja
    public final /* bridge */ /* synthetic */ void z(nfl nflVar, boolean z) {
        mim mimVar = nflVar.c;
        long j = nflVar.a;
        mht mhtVar = nflVar.k;
        this.c.c(new nee(), new nej(-1, null, mgb.B(nflVar.j), mgb.B(this.p)));
        if (z) {
            return;
        }
        for (ngb ngbVar : this.m) {
            ngbVar.k();
        }
        if (this.O > 0) {
            nek nekVar = this.k;
            mee.f(nekVar);
            nekVar.b(this);
        }
    }

    @Override // defpackage.nel, defpackage.nge
    public final void l(long j) {
    }
}
