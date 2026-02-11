package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nkq implements nlx, nkr {
    public mau a;
    final /* synthetic */ nkw b;
    private final int c;
    private ekgb d;
    private int e;
    private long f;
    private long g;
    private nlu h;
    private Executor i;
    private boolean j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nkq(nkw nkwVar, Context context) {
        this.b = nkwVar;
        this.c = mgb.m(context);
        int i = ekgb.d;
        this.d = ekoe.a;
        this.g = -9223372036854775807L;
        this.h = nlu.b;
        this.i = nkw.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void D(mau mauVar) {
        mat matVar = new mat(mauVar);
        matVar.C = nkw.f(mauVar.E);
        mau mauVar2 = new mau(matVar);
        int i = 1 != this.e ? 2 : 1;
        mdd mddVar = this.b.m;
        mee.f(mddVar);
        mddVar.g(0, i, mauVar2, this.d, 0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nkr
    public final void A() {
        nlu nluVar = this.h;
        Executor executor = this.i;
        nluVar.getClass();
        executor.execute(new Runnable() { // from class: nkp
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nkr
    public final void B() {
        final nlu nluVar = this.h;
        Executor executor = this.i;
        nluVar.getClass();
        executor.execute(new Runnable() { // from class: nkm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                nluVar.d();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nkr
    public final void C(final mde mdeVar) {
        final nlu nluVar = this.h;
        this.i.execute(new Runnable() { // from class: nko
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                nluVar.e(mdeVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final Surface a() {
        mee.c(this.j);
        mdd mddVar = this.b.m;
        mee.f(mddVar);
        return mddVar.b(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void b() {
        nkw nkwVar = this.b;
        if (nkwVar.i.a() == 0) {
            nkwVar.g();
            return;
        }
        mfx mfxVar = new mfx();
        boolean z = true;
        while (nkwVar.i.a() > 0) {
            nkv nkvVar = (nkv) nkwVar.i.c();
            mee.f(nkvVar);
            if (z) {
                int i = nkvVar.b;
                if (i == 0 || i == 1) {
                    nkvVar = new nkv(nkvVar.a, 0, nkvVar.c);
                } else {
                    nkwVar.g();
                }
            }
            mfxVar.e(nkvVar.c, nkvVar);
            z = false;
        }
        nkwVar.i = mfxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void c() {
        mft mftVar = mft.a;
        int i = mftVar.c;
        int i2 = mftVar.d;
        nkw nkwVar = this.b;
        nkwVar.i(null, i, i2);
        nkwVar.o = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void d(boolean z) {
        if (this.j) {
            mdd mddVar = this.b.m;
            mee.f(mddVar);
            mddVar.c();
        }
        this.g = -9223372036854775807L;
        this.b.h(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void e(boolean z) {
        nkw nkwVar = this.b;
        if (nkwVar.e) {
            nkwVar.f.e(z);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void f() {
        if (this.j) {
            nkw nkwVar = this.b;
            long j = nkwVar.r;
            nkwVar.h(false);
            mdd mddVar = nkwVar.m;
            mee.f(mddVar);
            mddVar.e();
            nkwVar.r = j;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void g() {
        nkw nkwVar = this.b;
        if (nkwVar.q == 2) {
            return;
        }
        mew mewVar = nkwVar.l;
        if (mewVar != null) {
            mewVar.i();
        }
        mdd mddVar = nkwVar.m;
        if (mddVar != null) {
            mddVar.h();
        }
        nkwVar.o = null;
        nkwVar.q = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void h(long j, long j2) {
        this.b.f.h(j + this.f, j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void i(long j) {
        this.f = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void j(int i) {
        this.b.f.j(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void k(nlu nluVar, Executor executor) {
        this.h = nluVar;
        this.i = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void l(Surface surface, mft mftVar) {
        nkw nkwVar = this.b;
        Pair pair = nkwVar.o;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((mft) nkwVar.o.second).equals(mftVar)) {
            return;
        }
        nkwVar.o = Pair.create(surface, mftVar);
        nkwVar.i(surface, mftVar.c, mftVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void m(float f) {
        this.b.f.m(f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void n(List list) {
        if (ekjz.h(this.d, list)) {
            return;
        }
        this.d = ekgb.n(list);
        mau mauVar = this.a;
        if (mauVar != null) {
            D(mauVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void o(nkz nkzVar) {
        nkw nkwVar = this.b;
        nkwVar.n = nkzVar;
        ((njt) nkwVar.f).e = nkzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void p() {
        nkw nkwVar = this.b;
        long j = this.g;
        nkwVar.s = j;
        if (nkwVar.r >= j) {
            nkwVar.j();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void q() {
        nkw nkwVar = this.b;
        if (nkwVar.e) {
            nkwVar.f.q();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void r() {
        nkw nkwVar = this.b;
        if (nkwVar.e) {
            nkwVar.f.r();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final boolean s(long j, nlv nlvVar) {
        mee.c(this.j);
        nkw nkwVar = this.b;
        int i = nkwVar.u;
        if (i != -1 && i == nkwVar.v) {
            mdd mddVar = nkwVar.m;
            mee.f(mddVar);
            if (mddVar.a(0) < this.c) {
                mdd mddVar2 = nkwVar.m;
                mee.f(mddVar2);
                if (mddVar2.m(0)) {
                    long j2 = j + this.f;
                    this.g = j2;
                    nlvVar.a(j2 * 1000);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final boolean t() {
        if (!this.j) {
            return false;
        }
        nkw nkwVar = this.b;
        return nkwVar.p == 0 && nkwVar.t && nkwVar.f.t();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final boolean u() {
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final boolean v(boolean z) {
        boolean z2 = z && this.j;
        nkw nkwVar = this.b;
        return nkwVar.f.v(z2 && nkwVar.p == 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlx
    public final void w(mau mauVar, long j, int i, List list) {
        mee.c(this.j);
        this.d = ekgb.n(list);
        this.e = 1;
        this.a = mauVar;
        nkw nkwVar = this.b;
        nkwVar.s = -9223372036854775807L;
        nkwVar.t = false;
        D(mauVar);
        long j2 = this.g;
        long j3 = -4611686018427387904L;
        if (nkwVar.e) {
            if (j2 != -9223372036854775807L) {
                j3 = j2 + 1;
            }
        } else if (j2 != -9223372036854775807L) {
            return;
        }
        long j4 = j3;
        nkwVar.i.e(j4, new nkv(j + this.f, i, j4));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    @Override // defpackage.nlx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(mau mauVar) throws nlw {
        boolean zX;
        mag magVar;
        mee.c(!this.j);
        nkw nkwVar = this.b;
        mee.c(nkwVar.q == 0);
        mag magVarF = nkw.f(mauVar.E);
        int i = magVarF.e;
        if (i != 7) {
            int[] iArr = mev.a;
            if (i != 6) {
                zX = mev.y();
            } else {
                if (i == 7) {
                    zX = mev.x();
                }
                magVar = magVarF;
            }
            if (!zX && Build.VERSION.SDK_INT >= 29) {
                mff.f("PlaybackVidGraphWrapper", mgb.I("Color transfer %d is not supported. Falling back to OpenGl tone mapping.", Integer.valueOf(i)));
                magVarF = mag.a;
            }
            magVar = magVarF;
        } else if (Build.VERSION.SDK_INT >= 34 || !mev.y()) {
            i = 7;
            int[] iArr2 = mev.a;
            if (i != 6) {
            }
            if (!zX) {
                mff.f("PlaybackVidGraphWrapper", mgb.I("Color transfer %d is not supported. Falling back to OpenGl tone mapping.", Integer.valueOf(i)));
                magVarF = mag.a;
            }
            magVar = magVarF;
        } else {
            magVar = new mag(magVarF.c, magVarF.d, 6, magVarF.f, magVarF.g, magVarF.h);
        }
        mej mejVar = nkwVar.g;
        Looper looperMyLooper = Looper.myLooper();
        mee.g(looperMyLooper);
        nkwVar.l = mejVar.b(looperMyLooper, null);
        try {
            mdb mdbVar = nkwVar.c;
            Context context = nkwVar.b;
            maj majVar = maj.a;
            final mew mewVar = nkwVar.l;
            mewVar.getClass();
            nkwVar.m = mdbVar.a(context, magVar, majVar, nkwVar, new Executor() { // from class: nkh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    mewVar.b(runnable);
                }
            }, nkwVar.j, nkwVar.k, false);
            nkwVar.m.d();
            Pair pair = nkwVar.o;
            if (pair != null) {
                Surface surface = (Surface) pair.first;
                mft mftVar = (mft) nkwVar.o.second;
                nkwVar.i(surface, mftVar.c, mftVar.d);
            }
            nlx nlxVar = nkwVar.f;
            nkk nkkVar = new nkk(nkwVar);
            final mew mewVar2 = nkwVar.l;
            mewVar2.getClass();
            nlxVar.k(nkkVar, new Executor() { // from class: nkh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    mewVar2.b(runnable);
                }
            });
            nkwVar.q = 1;
            try {
                mdd mddVar = nkwVar.m;
                mee.f(mddVar);
                mddVar.f(0);
                nkwVar.v++;
                this.j = true;
            } catch (mcw e) {
                throw new nlw(e, mauVar);
            }
        } catch (mcw e2) {
            throw new nlw(e2, mauVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nkr
    public final void y(final mcw mcwVar) {
        final nlu nluVar = this.h;
        this.i.execute(new Runnable() { // from class: nkl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                mau mauVar = this.a.a;
                mee.g(mauVar);
                nluVar.a(new nlw(mcwVar, mauVar));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nkr
    public final void z() {
        final nlu nluVar = this.h;
        Executor executor = this.i;
        nluVar.getClass();
        executor.execute(new Runnable() { // from class: nkn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                nluVar.b();
            }
        });
    }
}
