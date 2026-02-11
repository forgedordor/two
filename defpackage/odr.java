package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class odr implements oal {
    final /* synthetic */ odu a;
    private final long b;
    private final boolean c;
    private final boolean d;
    private final mau e;
    private final mau f;
    private boolean g;
    private boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public odr(odu oduVar, long j) {
        this.a = oduVar;
        this.b = j;
        boolean z = oduVar.r;
        this.c = z;
        boolean z2 = oduVar.s;
        this.d = z2;
        boolean z3 = true;
        if (!z && !z2) {
            z3 = false;
        }
        mee.c(z3);
        mat matVar = new mat();
        matVar.c("audio/raw");
        this.e = new mau(matVar);
        mat matVar2 = new mat();
        matVar2.c("audio/raw");
        matVar2.F = 44100;
        matVar2.E = 2;
        matVar2.G = 2;
        this.f = new mau(matVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0063 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z = false;
        boolean z2 = this.c && !this.g;
        boolean z3 = this.d && !this.h;
        mee.c(z2 || z3);
        if (z2) {
            try {
                odt odtVarJ = this.a.j(this.f);
                if (odtVarJ == null) {
                    z = true;
                } else {
                    odu oduVar = odtVarJ.c;
                    if (oduVar.h.decrementAndGet() == 0 && !oduVar.m()) {
                        odtVarJ.d();
                    }
                    this.g = true;
                }
            } catch (RuntimeException e) {
                this.a.b(new ocp("Asset loader error", e, 1000));
                return;
            } catch (ocp e2) {
                this.a.b(e2);
                return;
            }
        }
        if (z3) {
            odu oduVar2 = this.a;
            if (oduVar2.j(odu.a) != null) {
                oduVar2.l(odu.i());
                this.h = true;
                if (!z) {
                    return;
                }
            }
        } else if (!z) {
        }
        this.a.e.h(new Runnable() { // from class: odq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oal
    public final int e(odj odjVar) {
        boolean z = this.c && !this.g;
        boolean z2 = this.d && !this.h;
        if (z && z2) {
            odjVar.a = 0;
            return 2;
        }
        if (z || z2) {
            odjVar.a = 50;
            return 2;
        }
        odjVar.a = 99;
        return 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oal
    public final ekgp f() {
        return ekoj.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oal
    public final void h() {
        odu oduVar = this.a;
        oduVar.a(this.b);
        boolean z = this.c;
        int i = 1;
        if (z && this.d) {
            i = 2;
        }
        oduVar.c(i);
        if (z) {
            oduVar.d(this.e, 2);
        }
        if (this.d) {
            oduVar.d(odu.a, 2);
        }
        a();
    }

    @Override // defpackage.oal
    public final void g() {
    }
}
