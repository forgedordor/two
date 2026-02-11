package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class egs extends icr implements jcd {
    public float a;
    public float b;
    public float c;
    public float d;
    public boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egs(float f, float f2, float f3, float f4, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final long a(kio kioVar) {
        int iEp;
        int iEp2;
        int iEp3;
        int i = 0;
        if (Float.isNaN(this.c)) {
            iEp = Integer.MAX_VALUE;
        } else {
            iEp = kioVar.ep(this.c);
            if (iEp < 0) {
                iEp = 0;
            }
        }
        if (Float.isNaN(this.d)) {
            iEp2 = Integer.MAX_VALUE;
        } else {
            iEp2 = kioVar.ep(this.d);
            if (iEp2 < 0) {
                iEp2 = 0;
            }
        }
        if (Float.isNaN(this.a)) {
            iEp3 = 0;
        } else {
            iEp3 = kioVar.ep(this.a);
            if (iEp3 < 0) {
                iEp3 = 0;
            }
            if (iEp3 > iEp) {
                iEp3 = iEp;
            }
            if (iEp3 == Integer.MAX_VALUE) {
            }
        }
        if (!Float.isNaN(this.b)) {
            int iEp4 = kioVar.ep(this.b);
            if (iEp4 < 0) {
                iEp4 = 0;
            }
            if (iEp4 > iEp2) {
                iEp4 = iEp2;
            }
            if (iEp4 != Integer.MAX_VALUE) {
                i = iEp4;
            }
        }
        return kim.d(iEp3, iEp, i, iEp2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final ixn b(ixp ixpVar, ixk ixkVar, long j) {
        int iD;
        int iB;
        int iC;
        int iA;
        long jD;
        long jA = a(ixpVar);
        if (this.e) {
            jD = kim.f(j, jA);
        } else {
            if (Float.isNaN(this.a)) {
                iD = kil.d(j);
                int iB2 = kil.b(jA);
                if (iD > iB2) {
                    iD = iB2;
                }
            } else {
                iD = kil.d(jA);
            }
            if (Float.isNaN(this.c)) {
                iB = kil.b(j);
                int iD2 = kil.d(jA);
                if (iB < iD2) {
                    iB = iD2;
                }
            } else {
                iB = kil.b(jA);
            }
            if (Float.isNaN(this.b)) {
                iC = kil.c(j);
                int iA2 = kil.a(jA);
                if (iC > iA2) {
                    iC = iA2;
                }
            } else {
                iC = kil.c(jA);
            }
            if (Float.isNaN(this.d)) {
                iA = kil.a(j);
                int iC2 = kil.c(jA);
                if (iA < iC2) {
                    iA = iC2;
                }
            } else {
                iA = kil.a(jA);
            }
            jD = kim.d(iD, iB, iC, iA);
        }
        final iyl iylVarE = ixkVar.e(jD);
        return ixpVar.ej(iylVarE.a, iylVarE.b, fcvp.a, new fdap() { // from class: egr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                iyk.A((iyk) obj, iylVarE, 0, 0);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int e(ivu ivuVar, ivt ivtVar, int i) {
        long jA = a(ivuVar);
        if (kil.j(jA)) {
            return kil.a(jA);
        }
        if (!this.e) {
            i = kim.c(jA, i);
        }
        return kim.b(jA, ivtVar.a(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int f(ivu ivuVar, ivt ivtVar, int i) {
        long jA = a(ivuVar);
        if (kil.k(jA)) {
            return kil.b(jA);
        }
        if (!this.e) {
            i = kim.b(jA, i);
        }
        return kim.c(jA, ivtVar.b(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int g(ivu ivuVar, ivt ivtVar, int i) {
        long jA = a(ivuVar);
        if (kil.j(jA)) {
            return kil.a(jA);
        }
        if (!this.e) {
            i = kim.c(jA, i);
        }
        return kim.b(jA, ivtVar.c(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int h(ivu ivuVar, ivt ivtVar, int i) {
        long jA = a(ivuVar);
        if (kil.k(jA)) {
            return kil.b(jA);
        }
        if (!this.e) {
            i = kim.b(jA, i);
        }
        return kim.c(jA, ivtVar.d(i));
    }
}
