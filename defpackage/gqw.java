package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gqw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final boolean z, final fdae fdaeVar, final ics icsVar, boolean z2, final gqt gqtVar, final ebk ebkVar, hml hmlVar, final int i) {
        int i2;
        final boolean z3;
        long j;
        boolean z4;
        boolean z5;
        final hsf hsfVarA;
        boolean zD;
        hmw hmwVar;
        Object objS;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(408580840);
        if (i3 == 0) {
            i2 = (true != hmlVarC.E(z) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.E(z2) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.D(gqtVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.D(ebkVar) ? 65536 : 131072;
        }
        if (hmlVarC.J((74899 & i2) != 74898, i2 & 1)) {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            final hsf hsfVarB = ddu.b(z ? 6.0f : 0.0f, gpg.b(2, hmlVarC), hmlVarC, 0, 12);
            if (z2 && z) {
                j = gqtVar.a;
            } else if (z2) {
                j = gqtVar.b;
            } else if (z) {
                j = gqtVar.c;
            } else {
                j = gqtVar.d;
                z4 = false;
                if (z4) {
                    z5 = false;
                    hmlVarC.v(1194874138);
                    hsfVarA = hsc.a(new ije(j), hmlVarC);
                    ((hmw) hmlVarC).ab();
                } else {
                    hmlVarC.v(1194696477);
                    z5 = false;
                    hsfVarA = dcs.b(j, gpg.b(4, hmlVarC), hmlVarC, 0, 12);
                    ((hmw) hmlVarC).ab();
                }
                ico icoVar = ics.e;
                boolean z6 = z5;
                ics icsVarH = egq.h(efy.d(egq.z(gks.a(icoVar).a(eut.a(icoVar, z, ebkVar, grb.a(z5, 20.0f, 0L, 4), z2, new jrw(3), fdaeVar)), ibw.e, 2), 2.0f), 20.0f);
                zD = hmlVarC.D(hsfVarA) | hmlVarC.D(hsfVarB);
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                if (!zD || objS == hmk.a) {
                    objS = new fdap() { // from class: gqu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            imz imzVar = (imz) obj;
                            float fEn = imzVar.en(2.0f);
                            hsf hsfVar = hsfVarA;
                            float f = fEn / 2.0f;
                            imy.e(imzVar, ((ije) hsfVar.a()).i, imzVar.en(10.0f) - f, 0L, new ind(fEn, 0.0f, 0, 0, 30), 0, 108);
                            hsf hsfVar2 = hsfVarB;
                            if (Float.compare(((kir) hsfVar2.a()).a, 0.0f) > 0) {
                                imy.e(imzVar, ((ije) hsfVar.a()).i, imzVar.en(((kir) hsfVar2.a()).a) - f, 0L, inc.a, 0, 108);
                            }
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                }
                dlb.a(icsVarH, (fdap) objS, hmlVarC, z6 ? 1 : 0);
                z3 = z4;
            }
            z4 = z2;
            if (z4) {
            }
            ico icoVar2 = ics.e;
            boolean z62 = z5;
            ics icsVarH2 = egq.h(efy.d(egq.z(gks.a(icoVar2).a(eut.a(icoVar2, z, ebkVar, grb.a(z5, 20.0f, 0L, 4), z2, new jrw(3), fdaeVar)), ibw.e, 2), 2.0f), 20.0f);
            zD = hmlVarC.D(hsfVarA) | hmlVarC.D(hsfVarB);
            hmwVar = (hmw) hmlVarC;
            objS = hmwVar.S();
            if (!zD) {
                objS = new fdap() { // from class: gqu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        imz imzVar = (imz) obj;
                        float fEn = imzVar.en(2.0f);
                        hsf hsfVar = hsfVarA;
                        float f = fEn / 2.0f;
                        imy.e(imzVar, ((ije) hsfVar.a()).i, imzVar.en(10.0f) - f, 0L, new ind(fEn, 0.0f, 0, 0, 30), 0, 108);
                        hsf hsfVar2 = hsfVarB;
                        if (Float.compare(((kir) hsfVar2.a()).a, 0.0f) > 0) {
                            imy.e(imzVar, ((ije) hsfVar.a()).i, imzVar.en(((kir) hsfVar2.a()).a) - f, 0L, inc.a, 0, 108);
                        }
                        return fctx.a;
                    }
                };
                hmwVar.af(objS);
                dlb.a(icsVarH2, (fdap) objS, hmlVarC, z62 ? 1 : 0);
                z3 = z4;
            }
        } else {
            hmlVarC.s();
            z3 = z2;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gqv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    boolean z7 = z;
                    fdae fdaeVar2 = fdaeVar;
                    ics icsVar2 = icsVar;
                    boolean z8 = z3;
                    gqt gqtVar2 = gqtVar;
                    gqw.a(z7, fdaeVar2, icsVar2, z8, gqtVar2, ebkVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
