package defpackage;

import androidx.car.app.model.Alert;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ecu extends icr implements jcd {
    public float a;
    public boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecu(float f, boolean z) {
        this.a = f;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long a(long j, boolean z) {
        int iA = kil.a(j);
        if (iA == Integer.MAX_VALUE) {
            return 0L;
        }
        int iRound = Math.round(iA * this.a);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || ecs.b(j, iRound, iA)) {
            return (iRound << 32) | iA;
        }
        return 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long i(long j, boolean z) {
        int iB = kil.b(j);
        if (iB == Integer.MAX_VALUE) {
            return 0L;
        }
        int iRound = Math.round(iB / this.a);
        if (iRound <= 0) {
            return 0L;
        }
        if (z && !ecs.b(j, iB, iRound)) {
            return 0L;
        }
        return (iB << 32) | (iRound & 4294967295L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long j(long j, boolean z) {
        int iC = kil.c(j);
        int iRound = Math.round(iC * this.a);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || ecs.b(j, iRound, iC)) {
            return (iRound << 32) | iC;
        }
        return 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long k(long j, boolean z) {
        int iD = kil.d(j);
        int iRound = Math.round(iD / this.a);
        if (iRound <= 0) {
            return 0L;
        }
        if (z && !ecs.b(j, iD, iRound)) {
            return 0L;
        }
        return (iD << 32) | (iRound & 4294967295L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    @Override // defpackage.jcd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ixn b(ixp ixpVar, ixk ixkVar, long j) {
        long jA;
        if (this.b) {
            jA = a(j, true);
            if (kjg.e(jA, 0L)) {
                jA = i(j, true);
                if (kjg.e(jA, 0L)) {
                    jA = j(j, true);
                    if (kjg.e(jA, 0L)) {
                        jA = k(j, true);
                        if (kjg.e(jA, 0L)) {
                            jA = a(j, false);
                            if (kjg.e(jA, 0L)) {
                                jA = i(j, false);
                                if (kjg.e(jA, 0L)) {
                                    jA = j(j, false);
                                    if (kjg.e(jA, 0L)) {
                                        jA = k(j, false);
                                        if (kjg.e(jA, 0L)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            jA = i(j, true);
            if (kjg.e(jA, 0L)) {
                jA = a(j, true);
                if (kjg.e(jA, 0L)) {
                    jA = k(j, true);
                    if (kjg.e(jA, 0L)) {
                        jA = j(j, true);
                        if (kjg.e(jA, 0L)) {
                            jA = i(j, false);
                            if (kjg.e(jA, 0L)) {
                                jA = a(j, false);
                                if (kjg.e(jA, 0L)) {
                                    jA = k(j, false);
                                    if (kjg.e(jA, 0L)) {
                                        jA = j(j, false);
                                        if (kjg.e(jA, 0L)) {
                                            jA = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!kjg.e(jA, 0L)) {
            j = kik.c((int) (jA >> 32), (int) (4294967295L & jA));
        }
        final iyl iylVarE = ixkVar.e(j);
        return ixpVar.ej(iylVarE.a, iylVarE.b, fcvp.a, new fdap() { // from class: ect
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
        if (i == Integer.MAX_VALUE) {
            return ivtVar.a(Alert.DURATION_SHOW_INDEFINITELY);
        }
        return Math.round(i / this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int f(ivu ivuVar, ivt ivtVar, int i) {
        if (i == Integer.MAX_VALUE) {
            return ivtVar.b(Alert.DURATION_SHOW_INDEFINITELY);
        }
        return Math.round(i * this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int g(ivu ivuVar, ivt ivtVar, int i) {
        if (i == Integer.MAX_VALUE) {
            return ivtVar.c(Alert.DURATION_SHOW_INDEFINITELY);
        }
        return Math.round(i / this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int h(ivu ivuVar, ivt ivtVar, int i) {
        if (i == Integer.MAX_VALUE) {
            return ivtVar.d(Alert.DURATION_SHOW_INDEFINITELY);
        }
        return Math.round(i * this.a);
    }
}
