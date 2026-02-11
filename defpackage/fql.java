package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fql {
    public static final /* synthetic */ int a = 0;
    private static final ics b = egq.k(ics.e, 24.0f);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final inz inzVar, final ics icsVar, final long j, hml hmlVar, final int i) {
        inz inzVar2;
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1142959010);
        boolean z = true;
        if (i3 == 0) {
            inzVar2 = inzVar;
            i2 = (true != hmlVarC.F(inzVar2) ? 2 : 4) | i;
        } else {
            inzVar2 = inzVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D("account") ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.C(j) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            if ((((i2 & 7168) ^ 3072) <= 2048 || !hmlVarC.C(j)) && (i2 & 3072) != 2048) {
                z = false;
            }
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (z || objS == hmk.a) {
                objS = fcts.a(j, ije.h) ? null : new iit(j, 5);
                hmwVar.af(objS);
            }
            ijf ijfVar = (ijf) objS;
            hmlVarC.v(609230694);
            int i4 = i2 & 112;
            ics icsVar2 = ics.e;
            Object objS2 = hmwVar.S();
            if (i4 == 32 || objS2 == hmk.a) {
                objS2 = new fdap() { // from class: fqj
                    public final /* synthetic */ String a = "account";

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        jto jtoVar = (jto) obj;
                        int i5 = fql.a;
                        jtk.k(jtoVar, this.a);
                        jtk.q(jtoVar, 5);
                        return fctx.a;
                    }
                };
                hmwVar.af(objS2);
            }
            ics icsVarC = jsh.c(icsVar2, false, (fdap) objS2);
            hmwVar.ab();
            if (!ihz.f(inzVar2.a(), 9205357640488583168L)) {
                long jA = inzVar2.a();
                if (Float.isInfinite(ihz.c(jA)) && Float.isInfinite(ihz.a(jA))) {
                    icsVar2 = b;
                }
                ecz.b(iff.a(icsVar.a(icsVar2), inzVar2, null, iuz.b, 0.0f, ijfVar, 22).a(icsVarC), hmlVarC, 0);
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: fqk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar2 = (hml) obj;
                    ((Integer) obj2).intValue();
                    inz inzVar3 = inzVar;
                    int i5 = i;
                    fql.a(inzVar3, icsVar, j, hmlVar2, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
