package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class baj extends bdr {
    public static final /* synthetic */ int c = 0;
    bak a;
    bmd b;
    private final Object d;
    private Rect e;
    private Matrix f;
    private bjz g;
    private bme h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        bko bkoVar = bah.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public baj(bko bkoVar) {
        super(bkoVar);
        this.d = new Object();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return ((bko) this.l).H();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        return ((Integer) blz.c((bko) this.l, bko.b, 6)).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c() {
        return ((Integer) blz.c((bko) this.l, bko.d, 1)).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    public final bms d(bjq bjqVar) {
        this.b.h(bjqVar);
        R(bac.a(this.b.b()));
        bmr bmrVarG = this.m.g();
        ((bhn) bmrVarG).b = bjqVar;
        return bmrVarG.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    public final bnh e(bjq bjqVar) {
        return bag.a(bjqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    public final bni f(boolean z, bnm bnmVar) {
        bko bkoVar = bah.a;
        bjq bjqVarA = bnmVar.a(bnf.g(bkoVar), 1);
        if (z) {
            bjqVarA = bjn.a(bjqVarA, bkoVar);
        }
        if (bjqVarA == null) {
            return null;
        }
        return bag.a(bjqVarA).c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    protected final bni g(bir birVar, bnh bnhVar) {
        synchronized (this.d) {
        }
        return bnhVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Boolean h() {
        return (Boolean) blz.c((bko) this.l, bko.e, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void i() {
        box.b();
        bme bmeVar = this.h;
        if (bmeVar != null) {
            bmeVar.b();
            this.h = null;
        }
        bjz bjzVar = this.g;
        if (bjzVar != null) {
            bjzVar.d();
            this.g = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    public final void j() {
        i();
        synchronized (this.d) {
            bak bakVar = this.a;
            bakVar.m = false;
            bakVar.d();
            this.a = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    public final void k(Matrix matrix) {
        super.k(matrix);
        synchronized (this.d) {
            bak bakVar = this.a;
            if (bakVar != null) {
                bakVar.f(matrix);
            }
            this.f = matrix;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    public final void l(Rect rect) {
        this.n = rect;
        synchronized (this.d) {
            bak bakVar = this.a;
            if (bakVar != null) {
                bakVar.g(rect);
            }
            this.e = rect;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        synchronized (this.d) {
            biu biuVarF = F();
            if (biuVarF != null) {
                this.a.a = A(biuVarF);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean n() {
        return ((Boolean) blz.c((bko) this.l, bko.f, false)).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final bmd o(bko bkoVar, bms bmsVar) {
        final bco bcoVar;
        final bak bakVar;
        boolean z;
        boolean z2;
        final bco bcoVar2;
        bjz bjzVar;
        bme bmeVar;
        box.b();
        Size sizeD = bmsVar.d();
        Executor executorA = brn.a(bkoVar, bpk.a());
        lcg.i(executorA);
        boolean z3 = true;
        int iB = a() == 1 ? b() : 4;
        if (bkoVar.D() != null) {
            bbn bbnVarD = bkoVar.D();
            sizeD.getWidth();
            sizeD.getHeight();
            y();
            bcoVar = new bco(bbnVarD.a());
        } else {
            bcoVar = new bco(bbo.a(sizeD.getWidth(), sizeD.getHeight(), y(), iB));
        }
        Object obj = this.d;
        synchronized (obj) {
            synchronized (obj) {
                bko bkoVar2 = (bko) this.l;
                if (bkoVar2.H() == 1) {
                    this.a = new bam();
                } else {
                    this.a = new bar(brn.a(bkoVar2, bpk.a()));
                }
                this.a.b = c();
                this.a.c = n();
                biu biuVarF = F();
                Boolean boolH = h();
                boolean zD = biuVarF != null ? biuVarF.f().h().d(OnePixelShiftQuirk.class) : false;
                bak bakVar2 = this.a;
                if (boolH != null) {
                    zD = boolH.booleanValue();
                }
                bakVar2.d = zD;
                if (biuVarF != null) {
                    this.a.a = A(biuVarF);
                }
                Rect rect = this.e;
                if (rect != null) {
                    this.a.g(rect);
                }
                Matrix matrix = this.f;
                if (matrix != null) {
                    this.a.f(matrix);
                }
            }
            if (F() == null) {
                z = n() && A(F()) % 180 != 0;
            }
            int height = !z ? sizeD.getHeight() : sizeD.getWidth();
            int width = !z ? sizeD.getWidth() : sizeD.getHeight();
            int i = c() != 2 ? 1 : 35;
            z2 = y() != 35 && c() == 2;
            boolean z4 = y() != 35 && c() == 3;
            if (y() == 35 || ((F() == null || A(F()) == 0) && !Boolean.TRUE.equals(h()))) {
                z3 = false;
            }
            if (z2) {
                bcoVar2 = null;
                if (z3 && !z4) {
                    bcoVar2 = new bco(bbo.a(height, width, i, bcoVar.c()));
                }
            }
            if (bcoVar2 != null) {
                synchronized (bakVar.l) {
                    bakVar.e = bcoVar2;
                }
            }
            m();
            bcoVar.j(bakVar, executorA);
            bmd bmdVarA = bmd.a(bkoVar, bmsVar.d());
            if (bmsVar.f() != null) {
                bmdVarA.h(bmsVar.f());
            }
            bjzVar = this.g;
            if (bjzVar != null) {
                bjzVar.d();
            }
            bkx bkxVar = new bkx(bcoVar.e(), sizeD, y());
            this.g = bkxVar;
            bkxVar.c().b(new Runnable() { // from class: bad
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = baj.c;
                    bcoVar.k();
                    bco bcoVar3 = bcoVar2;
                    if (bcoVar3 != null) {
                        bcoVar3.k();
                    }
                }
            }, bpn.a());
            bmdVarA.h = bmsVar.a();
            J(bmdVarA, bmsVar);
            bmdVarA.n(this.g, bmsVar.e(), -1);
            bmeVar = this.h;
            if (bmeVar != null) {
                bmeVar.b();
            }
            bme bmeVar2 = new bme(new bmf() { // from class: bae
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.bmf
                public final void a(bml bmlVar) {
                    baj bajVar = this.a;
                    if (bajVar.F() == null) {
                        return;
                    }
                    bak bakVar3 = bakVar;
                    bajVar.i();
                    bakVar3.d();
                    bajVar.H();
                    bko bkoVar3 = (bko) bajVar.l;
                    bms bmsVar2 = bajVar.m;
                    lcg.i(bmsVar2);
                    bajVar.b = bajVar.o(bkoVar3, bmsVar2);
                    bajVar.R(bac.a(bajVar.b.b()));
                    bajVar.L();
                }
            });
            this.h = bmeVar2;
            bmdVarA.f = bmeVar2;
            return bmdVarA;
        }
        bakVar = this.a;
        if (F() == null) {
        }
        if (!z) {
        }
        if (!z) {
        }
        if (c() != 2) {
        }
        if (y() != 35) {
        }
        if (y() != 35) {
        }
        if (y() == 35) {
            z3 = false;
        }
        if (z2) {
        }
        if (bcoVar2 != null) {
        }
        m();
        bcoVar.j(bakVar, executorA);
        bmd bmdVarA2 = bmd.a(bkoVar, bmsVar.d());
        if (bmsVar.f() != null) {
        }
        bjzVar = this.g;
        if (bjzVar != null) {
        }
        bkx bkxVar2 = new bkx(bcoVar.e(), sizeD, y());
        this.g = bkxVar2;
        bkxVar2.c().b(new Runnable() { // from class: bad
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = baj.c;
                bcoVar.k();
                bco bcoVar3 = bcoVar2;
                if (bcoVar3 != null) {
                    bcoVar3.k();
                }
            }
        }, bpn.a());
        bmdVarA2.h = bmsVar.a();
        J(bmdVarA2, bmsVar);
        bmdVarA2.n(this.g, bmsVar.e(), -1);
        bmeVar = this.h;
        if (bmeVar != null) {
        }
        bme bmeVar22 = new bme(new bmf() { // from class: bae
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.bmf
            public final void a(bml bmlVar) {
                baj bajVar = this.a;
                if (bajVar.F() == null) {
                    return;
                }
                bak bakVar3 = bakVar;
                bajVar.i();
                bakVar3.d();
                bajVar.H();
                bko bkoVar3 = (bko) bajVar.l;
                bms bmsVar2 = bajVar.m;
                lcg.i(bmsVar2);
                bajVar.b = bajVar.o(bkoVar3, bmsVar2);
                bajVar.R(bac.a(bajVar.b.b()));
                bajVar.L();
            }
        });
        this.h = bmeVar22;
        bmdVarA2.f = bmeVar22;
        return bmdVarA2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    protected final void p(bms bmsVar, bms bmsVar2) {
        bbs.a("ImageAnalysis", a.i(null, bmsVar, "onSuggestedStreamSpecUpdated: primaryStreamSpec = ", ", secondaryStreamSpec "));
        bko bkoVar = (bko) this.l;
        H();
        bmd bmdVarO = o(bkoVar, bmsVar);
        this.b = bmdVarO;
        R(bac.a(bmdVarO.b()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ImageAnalysis:".concat(I());
    }
}
