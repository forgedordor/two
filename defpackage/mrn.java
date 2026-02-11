package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.metrics.MediaMetricsManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mrn extends mae implements ExoPlayer {
    public static final /* synthetic */ int F = 0;
    public mde A;
    public mbr B;
    public mta C;
    public int D;
    public long E;
    private final mem G = new mem();
    private final mth[] H;
    private final mth[] I;
    private final nim J;
    private final CopyOnWriteArraySet K;
    private final mcj L;
    private final boolean M;
    private final nem N;
    private final nit O;
    private final long P;
    private final long Q;
    private final long R;
    private final mrl S;
    private final mts T;
    private final mtt U;
    private final long V;
    private int W;
    private boolean X;
    private boolean Y;
    private ekhx Z;
    private mtp aa;
    private mtq ab;
    private mqa ac;
    private Surface ad;
    private SurfaceHolder ae;
    private nmo af;
    private int ag;
    private mft ah;
    private boolean ai;
    private boolean aj;
    private int ak;
    private final mqm al;
    private ngf am;
    final nin b;
    final mcc c;
    public final Context d;
    public final mcg e;
    public final mew f;
    public final mry g;
    public final mfc h;
    public final List i;
    public final mtu j;
    public final Looper k;
    public final mej l;
    public final mrk m;
    public final meh n;
    public int o;
    public int p;
    public boolean q;
    public mcc r;
    public mbr s;
    public Object t;
    public boolean u;
    public TextureView v;
    public mac w;
    public boolean x;
    public mdw y;
    public boolean z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        mbp.b("media3.exoplayer");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object, mtu] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Object, nit] */
    public mrn(mpz mpzVar) {
        try {
            mff.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.6.1] [" + mgb.a + "]");
            this.d = mpzVar.a.getApplicationContext();
            this.j = mpzVar.h.apply(mpzVar.b);
            this.ak = mpzVar.j;
            this.w = mpzVar.k;
            this.ag = mpzVar.l;
            this.x = false;
            this.V = mpzVar.t;
            mrk mrkVar = new mrk(this);
            this.m = mrkVar;
            this.S = new mrl();
            Handler handler = new Handler(mpzVar.i);
            mtn mtnVar = (mtn) mpzVar.c.get();
            mth[] mthVarArrB = mtnVar.b(handler, mrkVar, mrkVar, mrkVar, mrkVar);
            this.H = mthVarArrB;
            mee.c(mthVarArrB.length > 0);
            this.I = new mth[mthVarArrB.length];
            int i = 0;
            while (true) {
                mth[] mthVarArr = this.I;
                if (i >= mthVarArr.length) {
                    break;
                }
                mtnVar.a(this.H[i]);
                mthVarArr[i] = null;
                i++;
            }
            this.J = (nim) mpzVar.e.get();
            this.N = (nem) mpzVar.d.get();
            this.O = mpzVar.g.get();
            this.M = mpzVar.m;
            this.ab = mpzVar.n;
            this.P = mpzVar.p;
            this.Q = mpzVar.q;
            this.R = mpzVar.r;
            this.aa = mpzVar.o;
            Looper looper = mpzVar.i;
            this.k = looper;
            mej mejVar = mpzVar.b;
            this.l = mejVar;
            this.e = this;
            this.h = new mfc(looper, mejVar, new mfa() { // from class: mql
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.mfa
                public final void a(Object obj, mar marVar) {
                    ((mce) obj).D(new mcd(marVar));
                }
            });
            this.K = new CopyOnWriteArraySet();
            this.i = new ArrayList();
            this.am = new ngf();
            this.ac = mqa.a;
            int length = this.H.length;
            this.b = new nin(new mtl[length], new nif[length], mcs.a, null);
            this.L = new mcj();
            maq maqVar = new maq();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            for (int i2 = 0; i2 < 20; i2++) {
                maqVar.b(iArr[i2]);
            }
            this.J.l();
            mcb.c(29, true, maqVar);
            mcb.c(23, false, maqVar);
            mcb.c(25, false, maqVar);
            mcb.c(33, false, maqVar);
            mcb.c(26, false, maqVar);
            mcb.c(34, false, maqVar);
            mcc mccVarA = mcb.a(maqVar);
            this.c = mccVarA;
            maq maqVar2 = new maq();
            mcb.b(mccVarA, maqVar2);
            maqVar2.b(4);
            maqVar2.b(10);
            this.r = mcb.a(maqVar2);
            this.f = this.l.b(this.k, null);
            mqm mqmVar = new mqm(this);
            this.al = mqmVar;
            this.C = mta.i(this.b);
            mtu mtuVar = this.j;
            final mcg mcgVar = this.e;
            Looper looper2 = this.k;
            mee.c(((mwk) mtuVar).e == null || ((mwk) mtuVar).b.b.isEmpty());
            mee.f(mcgVar);
            ((mwk) mtuVar).e = mcgVar;
            ((mwk) mtuVar).f = ((mwk) mtuVar).a.b(looper2, null);
            final mwk mwkVar = (mwk) mtuVar;
            ((mwk) mtuVar).d = ((mwk) mtuVar).d.a(looper2, new mfa() { // from class: mum
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.mfa
                public final void a(Object obj, mar marVar) {
                    ((mtx) obj).b(mcgVar, new mtw(marVar, mwkVar.c));
                }
            });
            final mwx mwxVar = new mwx(mpzVar.w);
            mry mryVar = new mry(this.d, this.H, this.I, this.J, this.b, (mpi) mpzVar.f.get(), this.O, this.W, this.X, this.j, this.ab, mpzVar.x, mpzVar.s, this.k, this.l, mqmVar, mwxVar, this.ac, this.S);
            this.g = mryVar;
            Looper looper3 = mryVar.f;
            this.W = 0;
            mbr mbrVar = mbr.a;
            this.s = mbrVar;
            this.B = mbrVar;
            this.D = -1;
            this.y = mdw.a;
            this.ai = true;
            M(this.j);
            nit nitVar = this.O;
            Handler handler2 = new Handler(this.k);
            mtu mtuVar2 = this.j;
            mee.f(mtuVar2);
            mee.f(mtuVar2);
            nir nirVar = ((niw) nitVar).g;
            nirVar.a(mtuVar2);
            nirVar.a.add(new niq(handler2, mtuVar2));
            this.K.add(this.m);
            if (Build.VERSION.SDK_INT >= 31) {
                final Context context = this.d;
                final boolean z = mpzVar.u;
                this.l.b(mryVar.f, null).b(new Runnable() { // from class: mrc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context2 = context;
                        MediaMetricsManager mediaMetricsManagerM570m = kvh$$ExternalSyntheticApiModelOutline1.m570m(context2.getSystemService("media_metrics"));
                        mwt mwtVar = mediaMetricsManagerM570m == null ? null : new mwt(context2, mediaMetricsManagerM570m.createPlaybackSession());
                        if (mwtVar == null) {
                            mff.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                            return;
                        }
                        if (z) {
                            this.Z(mwtVar);
                        }
                        mwxVar.b(mwtVar.a.getSessionId());
                    }
                });
            }
            meh mehVar = new meh(0, looper3, this.k, this.l, new mqn(this));
            this.n = mehVar;
            mehVar.a.b(new Runnable() { // from class: mqo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    String str = mgb.a;
                    mrn mrnVar = this.a;
                    final Integer numValueOf = Integer.valueOf(mdh.a(mrnVar.d).generateAudioSessionId());
                    final meh mehVar2 = mrnVar.n;
                    mehVar2.d = numValueOf;
                    mehVar2.b.b(new Runnable() { // from class: meg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            meh mehVar3 = mehVar2;
                            Object obj = mehVar3.c;
                            Object obj2 = numValueOf;
                            mehVar3.c = obj2;
                            if (obj.equals(obj2)) {
                                return;
                            }
                            mqn mqnVar = mehVar3.e;
                            ((Integer) obj).intValue();
                            Integer num = (Integer) obj2;
                            final int iIntValue = num.intValue();
                            mrn mrnVar2 = mqnVar.a;
                            mrnVar2.ap();
                            mrnVar2.ai(1, 10, num);
                            mrnVar2.ai(2, 10, num);
                            mrnVar2.h.f(21, new mez() { // from class: mqp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.mez
                                public final void a(Object obj3) {
                                    int i3 = mrn.F;
                                    ((mce) obj3).b(iIntValue);
                                }
                            });
                        }
                    });
                }
            });
            Context context2 = mpzVar.a;
            Looper looper4 = mpzVar.i;
            mej mejVar2 = this.l;
            context2.getApplicationContext();
            mejVar2.b(looper3, null);
            new mox(mejVar2.b(looper4, null));
            this.T = new mts(mpzVar.a, looper3, this.l);
            this.U = new mtt(mpzVar.a, looper3, this.l);
            int i3 = mak.a;
            this.A = mde.a;
            this.ah = mft.a;
            mryVar.e.d(38, this.aa).b();
            mryVar.e(this.w, false);
            ai(1, 3, this.w);
            ai(2, 4, Integer.valueOf(this.ag));
            ai(2, 5, 0);
            ai(1, 9, Boolean.valueOf(this.x));
            ai(6, 8, this.S);
            ai(-1, 16, Integer.valueOf(this.ak));
        } finally {
            this.G.e();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aA(SurfaceHolder surfaceHolder) {
        this.u = false;
        this.ae = surfaceHolder;
        surfaceHolder.addCallback(this.m);
        Surface surface = this.ae.getSurface();
        if (surface == null || !surface.isValid()) {
            ag(0, 0);
        } else {
            Rect surfaceFrame = this.ae.getSurfaceFrame();
            ag(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aB() {
        mcc mccVar = this.r;
        String str = mgb.a;
        mcg mcgVar = this.e;
        boolean zY = mcgVar.Y();
        boolean zP = mcgVar.p();
        boolean zL = mcgVar.l();
        boolean zK = mcgVar.k();
        boolean zO = mcgVar.o();
        boolean zN = mcgVar.n();
        boolean zQ = mcgVar.H().q();
        maq maqVar = new maq();
        mcb.b(this.c, maqVar);
        boolean z = !zY;
        mcb.c(4, z, maqVar);
        boolean z2 = false;
        mcb.c(5, zP && !zY, maqVar);
        mcb.c(6, zL && !zY, maqVar);
        mcb.c(7, !zQ && (zL || !zO || zP) && !zY, maqVar);
        mcb.c(8, zK && !zY, maqVar);
        mcb.c(9, !zQ && (zK || (zO && zN)) && !zY, maqVar);
        mcb.c(10, z, maqVar);
        mcb.c(11, zP && !zY, maqVar);
        if (zP && !zY) {
            z2 = true;
        }
        mcb.c(12, z2, maqVar);
        mcc mccVarA = mcb.a(maqVar);
        this.r = mccVarA;
        if (mccVarA.equals(mccVar)) {
            return;
        }
        this.h.d(13, new mez() { // from class: mqu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.mez
            public final void a(Object obj) {
                ((mce) obj).c(this.a.r);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int ar(mta mtaVar) {
        mcl mclVar = mtaVar.b;
        return mclVar.q() ? this.D : mclVar.o(mtaVar.c.a, this.L).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long as(mta mtaVar) {
        nen nenVar = mtaVar.c;
        if (!nenVar.b()) {
            return mgb.B(at(mtaVar));
        }
        mcl mclVar = mtaVar.b;
        Object obj = nenVar.a;
        mcj mcjVar = this.L;
        mclVar.o(obj, mcjVar);
        long j = mtaVar.d;
        return j == -9223372036854775807L ? mclVar.p(ar(mtaVar), this.a).a() : mcjVar.f() + mgb.B(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long at(mta mtaVar) {
        mcl mclVar = mtaVar.b;
        if (mclVar.q()) {
            return mgb.w(this.E);
        }
        boolean z = mtaVar.q;
        long j = mtaVar.t;
        nen nenVar = mtaVar.c;
        return nenVar.b() ? j : ab(mclVar, nenVar, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static long au(mta mtaVar) {
        mck mckVar = new mck();
        mcj mcjVar = new mcj();
        mcl mclVar = mtaVar.b;
        mclVar.o(mtaVar.c.a, mcjVar);
        long j = mtaVar.d;
        return j == -9223372036854775807L ? mclVar.p(mcjVar.c, mckVar).l : mcjVar.e + j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Pair av(mcl mclVar, int i, long j) {
        if (mclVar.q()) {
            this.D = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.E = j;
            return null;
        }
        if (i == -1 || i >= mclVar.c()) {
            i = mclVar.g(this.X);
            j = mclVar.p(i, this.a).a();
        }
        return mclVar.l(this.a, this.L, i, mgb.w(j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static mcq aw(mcq mcqVar, ekhx ekhxVar) {
        mcp mcpVarA = mcqVar.a();
        ekqg ekqgVarListIterator = ekhxVar.listIterator();
        while (ekqgVarListIterator.hasNext()) {
            mcpVarA.e(((Integer) ekqgVarListIterator.next()).intValue(), true);
        }
        return mcpVarA.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static mta ax(mta mtaVar, int i) {
        mta mtaVarG = mtaVar.g(i);
        return (i == 1 || i == 4) ? mtaVarG.a(false) : mtaVarG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final mta ay(mta mtaVar, mcl mclVar, Pair pair) {
        List list;
        mee.a(mclVar.q() || pair != null);
        mcl mclVar2 = mtaVar.b;
        long jAs = as(mtaVar);
        mta mtaVarH = mtaVar.h(mclVar);
        if (mclVar.q()) {
            nen nenVar = mta.a;
            long jW = mgb.w(this.E);
            nin ninVar = this.b;
            ngo ngoVar = ngo.a;
            int i = ekgb.d;
            mta mtaVarB = mtaVarH.c(nenVar, jW, jW, jW, 0L, ngoVar, ninVar, ekoe.a).b(nenVar);
            mtaVarB.r = mtaVarB.t;
            return mtaVarB;
        }
        nen nenVar2 = mtaVarH.c;
        Object obj = nenVar2.a;
        String str = mgb.a;
        boolean zEquals = obj.equals(pair.first);
        nen nenVar3 = !zEquals ? new nen(pair.first) : nenVar2;
        long jLongValue = ((Long) pair.second).longValue();
        long jW2 = mgb.w(jAs);
        if (!mclVar2.q()) {
            jW2 -= mclVar2.o(obj, this.L).e;
        }
        if (!zEquals || jLongValue < jW2) {
            nen nenVar4 = nenVar3;
            mee.c(!nenVar4.b());
            ngo ngoVar2 = !zEquals ? ngo.a : mtaVarH.i;
            nin ninVar2 = !zEquals ? this.b : mtaVarH.j;
            if (zEquals) {
                list = mtaVarH.k;
            } else {
                int i2 = ekgb.d;
                list = ekoe.a;
            }
            mta mtaVarB2 = mtaVarH.c(nenVar4, jLongValue, jLongValue, jLongValue, 0L, ngoVar2, ninVar2, list).b(nenVar4);
            mtaVarB2.r = jLongValue;
            return mtaVarB2;
        }
        if (jLongValue != jW2) {
            nen nenVar5 = nenVar3;
            mee.c(!nenVar5.b());
            long jMax = Math.max(0L, mtaVarH.s - (jLongValue - jW2));
            long j = mtaVarH.r;
            if (mtaVarH.l.equals(nenVar2)) {
                j = jLongValue + jMax;
            }
            mta mtaVarC = mtaVarH.c(nenVar5, jLongValue, jLongValue, jLongValue, jMax, mtaVarH.i, mtaVarH.j, mtaVarH.k);
            mtaVarC.r = j;
            return mtaVarC;
        }
        int iA = mclVar.a(mtaVarH.l.a);
        if (iA != -1) {
            mcj mcjVar = this.L;
            if (mclVar.n(iA, mcjVar).c == mclVar.o(nenVar3.a, mcjVar).c) {
                return mtaVarH;
            }
        }
        Object obj2 = nenVar3.a;
        mcj mcjVar2 = this.L;
        mclVar.o(obj2, mcjVar2);
        long jE = nenVar3.b() ? mcjVar2.e(nenVar3.b, nenVar3.c) : mcjVar2.d;
        nen nenVar6 = nenVar3;
        mta mtaVarB3 = mtaVarH.c(nenVar6, mtaVarH.t, mtaVarH.t, mtaVarH.e, jE - mtaVarH.t, mtaVarH.i, mtaVarH.j, mtaVarH.k).b(nenVar6);
        mtaVarB3.r = jE;
        return mtaVarB3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final mte az(mtd mtdVar) {
        ar(this.C);
        mcl mclVar = this.C.b;
        mry mryVar = this.g;
        return new mte(mryVar, mtdVar, mryVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final long A() {
        ap();
        return this.R;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final long B() {
        ap();
        return this.P;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final long C() {
        ap();
        return this.Q;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final Looper D() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final mbr E() {
        ap();
        return this.s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final mca F() {
        ap();
        return this.C.p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final mcc G() {
        ap();
        return this.r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final mcl H() {
        ap();
        return this.C.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final mcq I() {
        ap();
        mcq mcqVarC = this.J.c();
        if (!this.Y) {
            return mcqVarC;
        }
        nhr nhrVar = new nhr((nhs) mcqVarC);
        nhrVar.g(this.Z);
        return new nhs(nhrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final mcs J() {
        ap();
        return this.C.j.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final mde K() {
        ap();
        return this.A;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final mdw L() {
        ap();
        return this.y;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final void M(mce mceVar) {
        mee.f(mceVar);
        this.h.b(mceVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final void N(SurfaceView surfaceView) {
        ap();
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        ap();
        if (holder == null || holder != this.ae) {
            return;
        }
        af();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final void O() {
        ap();
        mta mtaVar = this.C;
        if (mtaVar.f != 1) {
            return;
        }
        mta mtaVarE = mtaVar.e(null);
        mta mtaVarAx = ax(mtaVarE, true != mtaVarE.b.q() ? 2 : 4);
        this.o++;
        this.g.e.c(29).b();
        an(mtaVarAx, 1, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final void P(mce mceVar) {
        ap();
        mee.f(mceVar);
        mfc mfcVar = this.h;
        mfcVar.g();
        CopyOnWriteArraySet copyOnWriteArraySet = mfcVar.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            mfb mfbVar = (mfb) it.next();
            if (mfbVar.a.equals(mceVar)) {
                mfbVar.a(mfcVar.b);
                copyOnWriteArraySet.remove(mfbVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final void Q(boolean z) {
        ap();
        am(z, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final void R(final int i) {
        ap();
        if (this.W != i) {
            this.W = i;
            this.g.e.e(11, i, 0).b();
            mfc mfcVar = this.h;
            mfcVar.d(8, new mez() { // from class: mqj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.mez
                public final void a(Object obj) {
                    int i2 = mrn.F;
                    ((mce) obj).v(i);
                }
            });
            aB();
            mfcVar.c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final void S(final boolean z) {
        ap();
        if (this.X != z) {
            this.X = z;
            this.g.e.e(12, z ? 1 : 0, 0).b();
            mfc mfcVar = this.h;
            mfcVar.d(9, new mez() { // from class: mqk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.mez
                public final void a(Object obj) {
                    int i = mrn.F;
                    ((mce) obj).w(z);
                }
            });
            aB();
            mfcVar.c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final void T(final mcq mcqVar) {
        mcq mcqVarAw;
        ap();
        nim nimVar = this.J;
        nimVar.l();
        mcq mcqVarI = I();
        if (this.Y) {
            this.Z = mcqVar.E;
            mcqVarAw = aw(mcqVar, this.aa.b);
        } else {
            mcqVarAw = mcqVar;
        }
        if (!mcqVarAw.equals(nimVar.c())) {
            nimVar.j(mcqVarAw);
        }
        if (mcqVarI.equals(mcqVar)) {
            return;
        }
        this.h.f(19, new mez() { // from class: mqs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.mez
            public final void a(Object obj) {
                int i = mrn.F;
                ((mce) obj).A(mcqVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final void U(SurfaceView surfaceView) {
        ap();
        if (surfaceView instanceof nky) {
            ah();
            al(surfaceView);
            aA(surfaceView.getHolder());
            return;
        }
        if (surfaceView instanceof nmo) {
            ah();
            this.af = (nmo) surfaceView;
            mte mteVarAz = az(this.S);
            mteVarAz.e(10000);
            mteVarAz.d(this.af);
            mteVarAz.c();
            this.af.a.add(this.m);
            al(this.af.e);
            aA(surfaceView.getHolder());
            return;
        }
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        ap();
        if (holder == null) {
            af();
            return;
        }
        ah();
        this.u = true;
        this.ae = holder;
        holder.addCallback(this.m);
        Surface surface = holder.getSurface();
        if (surface == null || !surface.isValid()) {
            al(null);
            ag(0, 0);
        } else {
            al(surface);
            Rect surfaceFrame = holder.getSurfaceFrame();
            ag(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final void V(TextureView textureView) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final boolean W() {
        ap();
        return this.C.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final boolean X() {
        ap();
        return this.X;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final boolean Y() {
        ap();
        return this.C.c.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void Z(mtx mtxVar) {
        ((mwk) this.j).d.b(mtxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final int aC() {
        ap();
        if (Y()) {
            return this.C.c.b;
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final int aD() {
        ap();
        if (Y()) {
            return this.C.c.c;
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final int aE() {
        ap();
        int iAr = ar(this.C);
        if (iAr == -1) {
            return 0;
        }
        return iAr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final int aF() {
        ap();
        if (this.C.b.q()) {
            return 0;
        }
        mta mtaVar = this.C;
        return mtaVar.b.a(mtaVar.c.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void aa() {
        mff.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.6.1] [" + mgb.a + "] [" + mbp.a() + "]");
        ap();
        this.T.a(false);
        this.U.a(false);
        mry mryVar = this.g;
        if (!mryVar.k && mryVar.f.getThread().isAlive()) {
            mryVar.k = true;
            mej mejVar = mryVar.g;
            mem memVar = new mem();
            mryVar.e.d(7, memVar).b();
            if (!memVar.c(mryVar.i)) {
                this.h.f(10, new mez() { // from class: mqh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.mez
                    public final void a(Object obj) {
                        int i = mrn.F;
                        ((mce) obj).p(new mpn(2, new mrz(1), 1003));
                    }
                });
            }
        }
        this.h.e();
        this.f.i();
        nit nitVar = this.O;
        mtu mtuVar = this.j;
        ((niw) nitVar).g.a(mtuVar);
        boolean z = this.C.q;
        mta mtaVarAx = ax(this.C, 1);
        this.C = mtaVarAx;
        mta mtaVarB = mtaVarAx.b(mtaVarAx.c);
        this.C = mtaVarB;
        mtaVarB.r = mtaVarB.t;
        this.C.s = 0L;
        final mwk mwkVar = (mwk) mtuVar;
        mew mewVar = mwkVar.f;
        mee.g(mewVar);
        mewVar.b(new Runnable() { // from class: mvw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                mwk mwkVar2 = mwkVar;
                mwkVar2.J(mwkVar2.E(), 1028, new mez() { // from class: mua
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.mez
                    public final void a(Object obj) {
                    }
                });
                mwkVar2.d.e();
            }
        });
        ah();
        Surface surface = this.ad;
        if (surface != null) {
            surface.release();
            this.ad = null;
        }
        this.y = mdw.a;
        this.z = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long ab(mcl mclVar, nen nenVar, long j) {
        Object obj = nenVar.a;
        mcj mcjVar = this.L;
        mclVar.o(obj, mcjVar);
        return j + mcjVar.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method mae.ac()V */
    public final mbr ac() {
        mcl mclVarH = H();
        if (mclVarH.q()) {
            return this.B;
        }
        mbo mboVar = mclVarH.p(aE(), this.a).d;
        mbq mbqVar = new mbq(this.B);
        mbr mbrVar = mboVar.d;
        if (mbrVar != null) {
            CharSequence charSequence = mbrVar.b;
            if (charSequence != null) {
                mbqVar.a = charSequence;
            }
            CharSequence charSequence2 = mbrVar.c;
            if (charSequence2 != null) {
                mbqVar.b = charSequence2;
            }
            CharSequence charSequence3 = mbrVar.d;
            if (charSequence3 != null) {
                mbqVar.c = charSequence3;
            }
            CharSequence charSequence4 = mbrVar.e;
            if (charSequence4 != null) {
                mbqVar.d = charSequence4;
            }
            CharSequence charSequence5 = mbrVar.f;
            if (charSequence5 != null) {
                mbqVar.e = charSequence5;
            }
            byte[] bArr = mbrVar.g;
            if (bArr != null) {
                Integer num = mbrVar.h;
                mbqVar.f = (byte[]) bArr.clone();
                mbqVar.g = num;
            }
            Integer num2 = mbrVar.i;
            if (num2 != null) {
                mbqVar.h = num2;
            }
            Integer num3 = mbrVar.j;
            if (num3 != null) {
                mbqVar.i = num3;
            }
            Integer num4 = mbrVar.k;
            if (num4 != null) {
                mbqVar.j = num4;
            }
            Boolean bool = mbrVar.l;
            if (bool != null) {
                mbqVar.k = bool;
            }
            Integer num5 = mbrVar.m;
            if (num5 != null) {
                mbqVar.l = num5;
            }
            Integer num6 = mbrVar.n;
            if (num6 != null) {
                mbqVar.l = num6;
            }
            Integer num7 = mbrVar.o;
            if (num7 != null) {
                mbqVar.m = num7;
            }
            Integer num8 = mbrVar.p;
            if (num8 != null) {
                mbqVar.n = num8;
            }
            Integer num9 = mbrVar.q;
            if (num9 != null) {
                mbqVar.o = num9;
            }
            Integer num10 = mbrVar.r;
            if (num10 != null) {
                mbqVar.p = num10;
            }
            Integer num11 = mbrVar.s;
            if (num11 != null) {
                mbqVar.q = num11;
            }
            CharSequence charSequence6 = mbrVar.t;
            if (charSequence6 != null) {
                mbqVar.r = charSequence6;
            }
            CharSequence charSequence7 = mbrVar.u;
            if (charSequence7 != null) {
                mbqVar.s = charSequence7;
            }
            CharSequence charSequence8 = mbrVar.v;
            if (charSequence8 != null) {
                mbqVar.t = charSequence8;
            }
            Integer num12 = mbrVar.w;
            if (num12 != null) {
                mbqVar.u = num12;
            }
            Integer num13 = mbrVar.x;
            if (num13 != null) {
                mbqVar.v = num13;
            }
            CharSequence charSequence9 = mbrVar.y;
            if (charSequence9 != null) {
                mbqVar.w = charSequence9;
            }
            CharSequence charSequence10 = mbrVar.z;
            if (charSequence10 != null) {
                mbqVar.x = charSequence10;
            }
            Integer num14 = mbrVar.A;
            if (num14 != null) {
                mbqVar.y = num14;
            }
            ekgb ekgbVar = mbrVar.B;
            if (!ekgbVar.isEmpty()) {
                mbqVar.z = ekgb.n(ekgbVar);
            }
        }
        return new mbr(mbqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final mpn ad() {
        ap();
        return this.C.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List ae(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ((ekoe) list).c; i++) {
            arrayList.add(this.N.b((mbo) list.get(i)));
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void af() {
        ap();
        ah();
        al(null);
        ag(0, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ag(final int i, final int i2) {
        mft mftVar = this.ah;
        if (i == mftVar.c && i2 == mftVar.d) {
            return;
        }
        this.ah = new mft(i, i2);
        this.h.f(24, new mez() { // from class: mqg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.mez
            public final void a(Object obj) {
                int i3 = mrn.F;
                ((mce) obj).y(i, i2);
            }
        });
        ai(2, 14, new mft(i, i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ah() {
        if (this.af != null) {
            mte mteVarAz = az(this.S);
            mteVarAz.e(10000);
            mteVarAz.d(null);
            mteVarAz.c();
            nmo nmoVar = this.af;
            nmoVar.a.remove(this.m);
            this.af = null;
        }
        TextureView textureView = this.v;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.m) {
                mff.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.v.setSurfaceTextureListener(null);
            }
            this.v = null;
        }
        SurfaceHolder surfaceHolder = this.ae;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.m);
            this.ae = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ai(int i, int i2, Object obj) {
        for (mth mthVar : this.H) {
            if (i == -1 || mthVar.eM() == i) {
                mte mteVarAz = az(mthVar);
                mteVarAz.e(i2);
                mteVarAz.d(obj);
                mteVarAz.c();
            }
        }
        for (mth mthVar2 : this.I) {
            if (mthVar2 != null && (i == -1 || mthVar2.eM() == i)) {
                mte mteVarAz2 = az(mthVar2);
                mteVarAz2.e(i2);
                mteVarAz2.d(obj);
                mteVarAz2.c();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aj(List list, int i, long j, boolean z) {
        long j2;
        int iG = i;
        int iAr = ar(this.C);
        long jY = y();
        this.o++;
        List list2 = this.i;
        if (!list2.isEmpty()) {
            int size = list2.size();
            for (int i2 = size - 1; i2 >= 0; i2--) {
                list2.remove(i2);
            }
            ngf ngfVar = this.am;
            int[] iArr = ngfVar.b;
            int[] iArr2 = new int[iArr.length - size];
            int i3 = 0;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 < 0 || i5 >= size) {
                    int i6 = i4 - i3;
                    if (i5 >= 0) {
                        i5 -= size;
                    }
                    iArr2[i6] = i5;
                } else {
                    i3++;
                }
            }
            this.am = new ngf(iArr2, new Random(ngfVar.a.nextLong()));
        }
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < list.size(); i7++) {
            msx msxVar = new msx((nep) list.get(i7), this.M);
            arrayList.add(msxVar);
            list2.add(i7, new mrm(msxVar.b, msxVar.a));
        }
        this.am = this.am.b(arrayList.size());
        mtg mtgVar = new mtg(list2, this.am);
        if (!mtgVar.q() && iG >= mtgVar.b) {
            throw new mba();
        }
        if (z) {
            iG = mtgVar.g(this.X);
            j2 = -9223372036854775807L;
        } else if (iG == -1) {
            iG = iAr;
            j2 = jY;
        } else {
            j2 = j;
        }
        mta mtaVarAy = ay(this.C, mtgVar, av(mtgVar, iG, j2));
        int i8 = mtaVarAy.f;
        if (iG != -1 && i8 != 1) {
            i8 = 4;
            if (!mtgVar.q() && iG < mtgVar.b) {
                i8 = 2;
            }
        }
        mta mtaVarAx = ax(mtaVarAy, i8);
        this.g.e.d(17, new mrt(arrayList, this.am, iG, mgb.w(j2))).b();
        an(mtaVarAx, 0, (this.C.c.a.equals(mtaVarAx.c.a) || this.C.b.q()) ? false : true, 4, at(mtaVarAx), -1, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ak(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        al(surface);
        this.ad = surface;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void al(Object obj) {
        boolean zC;
        Object obj2 = this.t;
        boolean z = false;
        if (obj2 != null && obj2 != obj) {
            z = true;
        }
        long j = z ? this.V : -9223372036854775807L;
        mry mryVar = this.g;
        if (mryVar.k || !mryVar.f.getThread().isAlive()) {
            zC = true;
        } else {
            mej mejVar = mryVar.g;
            mem memVar = new mem();
            mryVar.e.d(30, new Pair(obj, memVar)).b();
            if (j != -9223372036854775807L) {
                zC = memVar.c(j);
            }
        }
        if (z) {
            Object obj3 = this.t;
            Surface surface = this.ad;
            if (obj3 == surface) {
                surface.release();
                this.ad = null;
            }
        }
        this.t = obj;
        if (zC) {
            return;
        }
        mpn mpnVar = new mpn(2, new mrz(3), 1003);
        mta mtaVar = this.C;
        mta mtaVarB = mtaVar.b(mtaVar.c);
        mtaVarB.r = mtaVarB.t;
        mtaVarB.s = 0L;
        mta mtaVarE = ax(mtaVarB, 1).e(mpnVar);
        this.o++;
        mryVar.e.c(6).b();
        an(mtaVarE, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void am(boolean z, int i) {
        int i2;
        if (this.Y) {
            i2 = 4;
        } else {
            i2 = 0;
            if (this.C.o == 1 && !z) {
                i2 = 1;
            }
        }
        mta mtaVar = this.C;
        if (mtaVar.m == z && mtaVar.o == i2 && mtaVar.n == i) {
            return;
        }
        this.o++;
        boolean z2 = mtaVar.q;
        mta mtaVarD = mtaVar.d(z, i, i2);
        this.g.e.e(1, z ? 1 : 0, (i2 << 4) | i).b();
        an(mtaVarD, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void an(final mta mtaVar, final int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        boolean z4;
        Pair pair;
        boolean z5;
        int i9;
        boolean zBooleanValue;
        final mbo mboVar;
        List list;
        int i10;
        boolean zEquals;
        int i11;
        int i12;
        int i13;
        mpn mpnVar;
        mpn mpnVar2;
        nin ninVar;
        nin ninVar2;
        int i14;
        Object obj;
        mbo mboVar2;
        Object obj2;
        int i15;
        long jAu;
        long jAu2;
        Object obj3;
        mbo mboVar3;
        Object obj4;
        int i16;
        final int i17 = i2;
        mta mtaVar2 = this.C;
        this.C = mtaVar;
        mcl mclVar = mtaVar2.b;
        mcl mclVar2 = mtaVar.b;
        boolean zEquals2 = mclVar.equals(mclVar2);
        if (mclVar2.q() && mclVar.q()) {
            pair = new Pair(false, -1);
            i6 = 0;
            i4 = 3;
        } else {
            i4 = 3;
            if (mclVar2.q() == mclVar.q()) {
                nen nenVar = mtaVar2.c;
                Object obj5 = nenVar.a;
                i5 = 2;
                mcj mcjVar = this.L;
                int i18 = mclVar.o(obj5, mcjVar).c;
                mck mckVar = this.a;
                Object obj6 = mclVar.p(i18, mckVar).b;
                i6 = 0;
                nen nenVar2 = mtaVar.c;
                if (obj6.equals(mclVar2.p(mclVar2.o(nenVar2.a, mcjVar).c, mckVar).b)) {
                    if (z) {
                        if (i17 != 0) {
                            i7 = i17;
                        } else if (nenVar.d < nenVar2.d) {
                            pair = new Pair(true, 0);
                            i17 = 0;
                            z4 = true;
                        } else {
                            i7 = 0;
                        }
                        i8 = i7;
                        z3 = true;
                        z4 = true;
                    } else {
                        i7 = i17;
                        i8 = i7;
                        z3 = false;
                        z4 = false;
                    }
                    if (!z3) {
                        i7 = i8;
                    } else if (i7 == 1) {
                        if (z2) {
                            int i19 = i8;
                            pair = new Pair(true, 2);
                            i17 = i19;
                        } else {
                            i7 = 1;
                        }
                    }
                    pair = new Pair(false, -1);
                    z4 = z3;
                    i17 = i7;
                } else {
                    if (!z) {
                        z4 = false;
                        z5 = false;
                    } else if (i17 == 0) {
                        i17 = 0;
                        z4 = true;
                        i9 = 1;
                        pair = new Pair(true, Integer.valueOf(i9));
                    } else {
                        z4 = true;
                        z5 = true;
                    }
                    if (z4 && i17 == 1) {
                        z4 = z5;
                        i9 = 2;
                    } else {
                        if (zEquals2) {
                            throw new IllegalStateException();
                        }
                        i9 = 3;
                    }
                    pair = new Pair(true, Integer.valueOf(i9));
                }
                zBooleanValue = ((Boolean) pair.first).booleanValue();
                final int iIntValue = ((Integer) pair.second).intValue();
                if (zBooleanValue) {
                    mboVar = null;
                } else {
                    mboVar = !mclVar2.q() ? mclVar2.p(mclVar2.o(mtaVar.c.a, this.L).c, this.a).d : null;
                    this.B = mbr.a;
                }
                if (!zBooleanValue || !ekjz.h(mtaVar2.k, mtaVar.k)) {
                    mbq mbqVar = new mbq(this.B);
                    list = mtaVar.k;
                    for (i10 = i6; i10 < ((ekoe) list).c; i10++) {
                        mbt mbtVar = (mbt) list.get(i10);
                        for (int i20 = i6; i20 < mbtVar.a(); i20++) {
                            mbtVar.b(i20).b(mbqVar);
                        }
                    }
                    this.B = new mbr(mbqVar);
                }
                mbr mbrVarAc = ac();
                zEquals = mbrVarAc.equals(this.s);
                this.s = mbrVarAc;
                i11 = mtaVar2.m == mtaVar.m ? 1 : i6;
                i12 = mtaVar2.f == mtaVar.f ? 1 : i6;
                if (i12 == 0 || i11 != 0) {
                    ao();
                }
                i13 = mtaVar2.h == mtaVar.h ? 1 : i6;
                if (!zEquals2) {
                    this.h.d(i6, new mez() { // from class: mqb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj7) {
                            int i21 = mrn.F;
                            ((mce) obj7).z(mtaVar.b, i);
                        }
                    });
                }
                if (z4) {
                    mcj mcjVar2 = new mcj();
                    if (mclVar.q()) {
                        i14 = i3;
                        obj = null;
                        mboVar2 = null;
                        obj2 = null;
                        i15 = -1;
                    } else {
                        Object obj7 = mtaVar2.c.a;
                        mclVar.o(obj7, mcjVar2);
                        int i21 = mcjVar2.c;
                        int iA = mclVar.a(obj7);
                        mck mckVar2 = this.a;
                        obj = mclVar.p(i21, mckVar2).b;
                        mboVar2 = mckVar2.d;
                        i14 = i21;
                        i15 = iA;
                        obj2 = obj7;
                    }
                    if (i17 == 0) {
                        nen nenVar3 = mtaVar2.c;
                        if (nenVar3.b()) {
                            jAu = mcjVar2.e(nenVar3.b, nenVar3.c);
                            jAu2 = au(mtaVar2);
                            String str = mgb.a;
                            nen nenVar4 = mtaVar2.c;
                            final mcf mcfVar = new mcf(obj, i14, mboVar2, obj2, i15, mgb.B(jAu), mgb.B(jAu2), nenVar4.b, nenVar4.c);
                            int iAE = aE();
                            if (this.C.b.q()) {
                                mta mtaVar3 = this.C;
                                Object obj8 = mtaVar3.c.a;
                                mtaVar3.b.o(obj8, this.L);
                                int iA2 = this.C.b.a(obj8);
                                mcl mclVar3 = this.C.b;
                                mck mckVar3 = this.a;
                                Object obj9 = mclVar3.p(iAE, mckVar3).b;
                                i16 = iA2;
                                mboVar3 = mckVar3.d;
                                obj4 = obj8;
                                obj3 = obj9;
                            } else {
                                obj3 = null;
                                mboVar3 = null;
                                obj4 = null;
                                i16 = -1;
                            }
                            long jB = mgb.B(j);
                            long jB2 = !this.C.c.b() ? mgb.B(au(this.C)) : jB;
                            nen nenVar5 = this.C.c;
                            final mcf mcfVar2 = new mcf(obj3, iAE, mboVar3, obj4, i16, jB, jB2, nenVar5.b, nenVar5.c);
                            this.h.d(11, new mez() { // from class: mqx
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.mez
                                public final void a(Object obj10) {
                                    mce mceVar = (mce) obj10;
                                    int i22 = mrn.F;
                                    int i23 = i17;
                                    mceVar.s(i23);
                                    mceVar.t(mcfVar, mcfVar2, i23);
                                }
                            });
                        } else {
                            jAu = nenVar3.e != -1 ? au(this.C) : mcjVar2.d + mcjVar2.e;
                            jAu2 = jAu;
                            String str2 = mgb.a;
                            nen nenVar42 = mtaVar2.c;
                            final mcf mcfVar3 = new mcf(obj, i14, mboVar2, obj2, i15, mgb.B(jAu), mgb.B(jAu2), nenVar42.b, nenVar42.c);
                            int iAE2 = aE();
                            if (this.C.b.q()) {
                            }
                            long jB3 = mgb.B(j);
                            if (!this.C.c.b()) {
                            }
                            nen nenVar52 = this.C.c;
                            final mcf mcfVar22 = new mcf(obj3, iAE2, mboVar3, obj4, i16, jB3, jB2, nenVar52.b, nenVar52.c);
                            this.h.d(11, new mez() { // from class: mqx
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.mez
                                public final void a(Object obj10) {
                                    mce mceVar = (mce) obj10;
                                    int i22 = mrn.F;
                                    int i23 = i17;
                                    mceVar.s(i23);
                                    mceVar.t(mcfVar3, mcfVar22, i23);
                                }
                            });
                        }
                    } else if (mtaVar2.c.b()) {
                        jAu = mtaVar2.t;
                        jAu2 = au(mtaVar2);
                        String str22 = mgb.a;
                        nen nenVar422 = mtaVar2.c;
                        final mcf mcfVar32 = new mcf(obj, i14, mboVar2, obj2, i15, mgb.B(jAu), mgb.B(jAu2), nenVar422.b, nenVar422.c);
                        int iAE22 = aE();
                        if (this.C.b.q()) {
                        }
                        long jB32 = mgb.B(j);
                        if (!this.C.c.b()) {
                        }
                        nen nenVar522 = this.C.c;
                        final mcf mcfVar222 = new mcf(obj3, iAE22, mboVar3, obj4, i16, jB32, jB2, nenVar522.b, nenVar522.c);
                        this.h.d(11, new mez() { // from class: mqx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.mez
                            public final void a(Object obj10) {
                                mce mceVar = (mce) obj10;
                                int i22 = mrn.F;
                                int i23 = i17;
                                mceVar.s(i23);
                                mceVar.t(mcfVar32, mcfVar222, i23);
                            }
                        });
                    } else {
                        jAu = mcjVar2.e + mtaVar2.t;
                        jAu2 = jAu;
                        String str222 = mgb.a;
                        nen nenVar4222 = mtaVar2.c;
                        final mcf mcfVar322 = new mcf(obj, i14, mboVar2, obj2, i15, mgb.B(jAu), mgb.B(jAu2), nenVar4222.b, nenVar4222.c);
                        int iAE222 = aE();
                        if (this.C.b.q()) {
                        }
                        long jB322 = mgb.B(j);
                        if (!this.C.c.b()) {
                        }
                        nen nenVar5222 = this.C.c;
                        final mcf mcfVar2222 = new mcf(obj3, iAE222, mboVar3, obj4, i16, jB322, jB2, nenVar5222.b, nenVar5222.c);
                        this.h.d(11, new mez() { // from class: mqx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.mez
                            public final void a(Object obj10) {
                                mce mceVar = (mce) obj10;
                                int i22 = mrn.F;
                                int i23 = i17;
                                mceVar.s(i23);
                                mceVar.t(mcfVar322, mcfVar2222, i23);
                            }
                        });
                    }
                }
                if (zBooleanValue) {
                    this.h.d(1, new mez() { // from class: mqy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj10) {
                            int i22 = mrn.F;
                            ((mce) obj10).i(mboVar, iIntValue);
                        }
                    });
                }
                mpnVar = mtaVar2.g;
                mpnVar2 = mtaVar.g;
                if (mpnVar != mpnVar2) {
                    mfc mfcVar = this.h;
                    mfcVar.d(10, new mez() { // from class: mqz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj10) {
                            int i22 = mrn.F;
                            ((mce) obj10).q(mtaVar.g);
                        }
                    });
                    if (mpnVar2 != null) {
                        mfcVar.d(10, new mez() { // from class: mra
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.mez
                            public final void a(Object obj10) {
                                int i22 = mrn.F;
                                ((mce) obj10).p(mtaVar.g);
                            }
                        });
                    }
                }
                ninVar = mtaVar2.j;
                ninVar2 = mtaVar.j;
                if (ninVar != ninVar2) {
                    nim nimVar = this.J;
                    Object obj10 = ninVar2.e;
                    nimVar.m();
                    this.h.d(i5, new mez() { // from class: mrb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj11) {
                            int i22 = mrn.F;
                            ((mce) obj11).B(mtaVar.j.d);
                        }
                    });
                }
                if (!zEquals) {
                    final mbr mbrVar = this.s;
                    this.h.d(14, new mez() { // from class: mqc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj11) {
                            int i22 = mrn.F;
                            ((mce) obj11).j(mbrVar);
                        }
                    });
                }
                if (i13 != 0) {
                    this.h.d(i4, new mez() { // from class: mqd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj11) {
                            mce mceVar = (mce) obj11;
                            int i22 = mrn.F;
                            boolean z6 = mtaVar.h;
                            mceVar.h(z6);
                            mceVar.f(z6);
                        }
                    });
                }
                if (i12 == 0 || i11 != 0) {
                    this.h.d(-1, new mez() { // from class: mqe
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj11) {
                            int i22 = mrn.F;
                            mta mtaVar4 = mtaVar;
                            ((mce) obj11).r(mtaVar4.m, mtaVar4.f);
                        }
                    });
                }
                if (i12 != 0) {
                    this.h.d(4, new mez() { // from class: mqf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj11) {
                            int i22 = mrn.F;
                            ((mce) obj11).n(mtaVar.f);
                        }
                    });
                }
                if (i11 == 0 || mtaVar2.n != mtaVar.n) {
                    this.h.d(5, new mez() { // from class: mqi
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj11) {
                            int i22 = mrn.F;
                            mta mtaVar4 = mtaVar;
                            ((mce) obj11).l(mtaVar4.m, mtaVar4.n);
                        }
                    });
                }
                if (mtaVar2.o != mtaVar.o) {
                    this.h.d(6, new mez() { // from class: mqr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj11) {
                            int i22 = mrn.F;
                            ((mce) obj11).o(mtaVar.o);
                        }
                    });
                }
                if (mtaVar2.j() != mtaVar.j()) {
                    this.h.d(7, new mez() { // from class: mqv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj11) {
                            int i22 = mrn.F;
                            ((mce) obj11).g(mtaVar.j());
                        }
                    });
                }
                if (!mtaVar2.p.equals(mtaVar.p)) {
                    this.h.d(12, new mez() { // from class: mqw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj11) {
                            int i22 = mrn.F;
                            ((mce) obj11).m(mtaVar.p);
                        }
                    });
                }
                aB();
                this.h.c();
                boolean z6 = mtaVar2.q;
                boolean z7 = mtaVar.q;
            }
            pair = new Pair(true, 3);
            i6 = 0;
        }
        i5 = 2;
        z4 = z;
        zBooleanValue = ((Boolean) pair.first).booleanValue();
        final int iIntValue2 = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
        }
        if (!zBooleanValue) {
            mbq mbqVar2 = new mbq(this.B);
            list = mtaVar.k;
            while (i10 < ((ekoe) list).c) {
            }
            this.B = new mbr(mbqVar2);
        }
        mbr mbrVarAc2 = ac();
        zEquals = mbrVarAc2.equals(this.s);
        this.s = mbrVarAc2;
        if (mtaVar2.m == mtaVar.m) {
        }
        if (mtaVar2.f == mtaVar.f) {
        }
        if (i12 == 0) {
            ao();
        }
        if (mtaVar2.h == mtaVar.h) {
        }
        if (!zEquals2) {
        }
        if (z4) {
        }
        if (zBooleanValue) {
        }
        mpnVar = mtaVar2.g;
        mpnVar2 = mtaVar.g;
        if (mpnVar != mpnVar2) {
        }
        ninVar = mtaVar2.j;
        ninVar2 = mtaVar.j;
        if (ninVar != ninVar2) {
        }
        if (!zEquals) {
        }
        if (i13 != 0) {
        }
        if (i12 == 0) {
            this.h.d(-1, new mez() { // from class: mqe
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.mez
                public final void a(Object obj11) {
                    int i22 = mrn.F;
                    mta mtaVar4 = mtaVar;
                    ((mce) obj11).r(mtaVar4.m, mtaVar4.f);
                }
            });
        }
        if (i12 != 0) {
        }
        if (i11 == 0) {
            this.h.d(5, new mez() { // from class: mqi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.mez
                public final void a(Object obj11) {
                    int i22 = mrn.F;
                    mta mtaVar4 = mtaVar;
                    ((mce) obj11).l(mtaVar4.m, mtaVar4.n);
                }
            });
        }
        if (mtaVar2.o != mtaVar.o) {
        }
        if (mtaVar2.j() != mtaVar.j()) {
        }
        if (!mtaVar2.p.equals(mtaVar.p)) {
        }
        aB();
        this.h.c();
        boolean z62 = mtaVar2.q;
        boolean z72 = mtaVar.q;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ao() {
        int iT = t();
        if (iT != 2 && iT != 3) {
            this.T.a(false);
            this.U.a(false);
        } else {
            ap();
            boolean z = this.C.q;
            this.T.a(W());
            this.U.a(W());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ap() {
        this.G.b();
        Looper looper = this.k;
        if (Thread.currentThread() != looper.getThread()) {
            String strI = mgb.I("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), looper.getThread().getName());
            if (this.ai) {
                throw new IllegalStateException(strI);
            }
            mff.g("ExoPlayerImpl", strI, this.aj ? null : new IllegalStateException());
            this.aj = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aq(List list, long j) {
        ap();
        aj(list, 0, j, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.exoplayer.ExoPlayer
    public final boolean isScrubbingModeEnabled() {
        ap();
        return this.Y;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mae
    public final void r(int i, long j, boolean z) {
        ap();
        if (i == -1) {
            return;
        }
        mee.a(i >= 0);
        mcl mclVar = this.C.b;
        if (mclVar.q() || i < mclVar.c()) {
            mwk mwkVar = (mwk) this.j;
            if (!mwkVar.g) {
                mtv mtvVarE = mwkVar.E();
                mwkVar.g = true;
                mwkVar.J(mtvVarE, -1, new mez() { // from class: mvr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.mez
                    public final void a(Object obj) {
                    }
                });
            }
            this.o++;
            if (Y()) {
                mff.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                mrw mrwVar = new mrw(this.C);
                mrwVar.a(1);
                this.al.a(mrwVar);
                return;
            }
            mta mtaVarAx = this.C;
            int i2 = mtaVarAx.f;
            if (i2 == 3 || (i2 == 4 && !mclVar.q())) {
                mtaVarAx = ax(this.C, 2);
            }
            int iAE = aE();
            mta mtaVarAy = ay(mtaVarAx, mclVar, av(mclVar, i, j));
            this.g.e.d(3, new mrx(mclVar, i, mgb.w(j))).b();
            an(mtaVarAy, 0, true, 1, at(mtaVarAy), iAE, z);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setImageOutput(ImageOutput imageOutput) {
        ap();
        ai(4, 15, imageOutput);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setScrubbingModeEnabled(boolean z) {
        mcq mcqVarAw;
        ap();
        if (z == this.Y) {
            return;
        }
        this.Y = z;
        if (!this.aa.b.isEmpty()) {
            nim nimVar = this.J;
            nimVar.l();
            mcq mcqVarC = nimVar.c();
            if (z) {
                this.Z = mcqVarC.E;
                mcqVarAw = aw(mcqVarC, this.aa.b);
            } else {
                nhr nhrVar = new nhr((nhs) mcqVarC);
                nhrVar.d(this.Z);
                nhs nhsVar = new nhs(nhrVar);
                this.Z = null;
                mcqVarAw = nhsVar;
            }
            if (!mcqVarAw.equals(mcqVarC)) {
                nimVar.j(mcqVarAw);
            }
        }
        mry mryVar = this.g;
        mryVar.e.d(36, Boolean.valueOf(z)).b();
        mta mtaVar = this.C;
        am(mtaVar.m, mtaVar.n);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final int t() {
        ap();
        return this.C.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final int u() {
        ap();
        return this.C.o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final int v() {
        ap();
        return this.W;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final long w() {
        ap();
        if (this.C.b.q()) {
            return this.E;
        }
        mta mtaVar = this.C;
        if (mtaVar.l.d != mtaVar.c.d) {
            return mtaVar.b.p(aE(), this.a).b();
        }
        long j = mtaVar.r;
        if (this.C.l.b()) {
            mta mtaVar2 = this.C;
            mtaVar2.b.o(mtaVar2.l.a, this.L).h(this.C.l.b);
            j = 0;
        }
        mta mtaVar3 = this.C;
        return mgb.B(ab(mtaVar3.b, mtaVar3.l, j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final long x() {
        ap();
        return as(this.C);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final long y() {
        ap();
        return mgb.B(at(this.C));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mcg
    public final long z() {
        ap();
        if (!Y()) {
            return c();
        }
        mta mtaVar = this.C;
        nen nenVar = mtaVar.c;
        mcl mclVar = mtaVar.b;
        Object obj = nenVar.a;
        mcj mcjVar = this.L;
        mclVar.o(obj, mcjVar);
        return mgb.B(mcjVar.e(nenVar.b, nenVar.c));
    }
}
