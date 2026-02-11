package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctna {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(hml hmlVar, int i) {
        hml hmlVarC = hmlVar.c(2029967448);
        final int i2 = 0;
        if (i != 0) {
            djzp.d(hmlVarC, 0);
            i2 = i;
        } else if (hmlVarC.I()) {
            hmlVarC.s();
        } else {
            i = 0;
            djzp.d(hmlVarC, 0);
            i2 = i;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: ctmx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ctna.a((hml) obj, hpy.a(i2 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008d, code lost:
    
        if (defpackage.fdbq.f(((defpackage.ctnc) r14).a, r13.c) == false) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final ctmw ctmwVar, final ctnf ctnfVar, final boolean z, boolean z2, hml hmlVar, final int i) {
        int i2;
        hpx hpxVarL;
        ctmwVar.getClass();
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(772352981);
        final boolean z3 = true;
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(ctmwVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != ((i & 64) == 0 ? hmlVarC.D(ctnfVar) : hmlVarC.F(ctnfVar)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.E(z2) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            if (!fdbq.f(ctnfVar, ctnd.a)) {
                if (!fdbq.f(ctnfVar, ctne.a)) {
                    if (!(ctnfVar instanceof ctnc)) {
                        throw new fctg();
                    }
                }
                hmlVarC.v(1028201268);
                hmlVarC.v(-798116645);
                if (z2) {
                    egt.a(egq.e(ics.e, 2.0f), hmlVarC);
                }
                hmw hmwVar = (hmw) hmlVarC;
                hmwVar.ab();
                djyu djyuVar = ctmwVar.b;
                String str = ctmwVar.a;
                ico icoVar = ics.e;
                ics icsVarA = joj.a(icoVar, "contact_row_test_prefix_".concat(str));
                if (z2) {
                    icsVarA = icsVarA.a(efy.i(icoVar, 12.0f, 0.0f, 2));
                }
                hmlVarC.v(-798102989);
                eve eveVarA = null;
                ije ijeVar = z2 ? new ije(dljt.a(hmlVarC).F) : null;
                hmwVar.ab();
                hmlVarC.v(-798098148);
                if (z2) {
                    eveVarA = djyh.a(false, z, hmlVarC);
                } else {
                    z3 = false;
                }
                hmwVar.ab();
                djyg.e(djyuVar, icsVarA, ijeVar, eveVarA, hmlVarC, 0, 0);
                hmwVar.ab();
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                    hpxVarL.d = new fdat() { // from class: ctmy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            ctmw ctmwVar2 = ctmwVar;
                            ctnf ctnfVar2 = ctnfVar;
                            boolean z4 = z;
                            ctna.b(ctmwVar2, ctnfVar2, z4, z3, (hml) obj, hpy.a(i | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            hmlVarC.v(1028077547);
            c(ctmwVar, z2, z, hmlVarC, (i2 & 896) | (i2 & 14) | ((i2 >> 6) & 112));
            ((hmw) hmlVarC).ab();
        }
        z3 = z2;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [ics] */
    public static final void c(final ctmw ctmwVar, boolean z, final boolean z2, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1008856662);
        final boolean z3 = true;
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(ctmwVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z2) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
            z3 = z;
        } else {
            ico icoVar = ics.e;
            ics icsVarD = egq.d(icoVar, 1.0f);
            ixm ixmVarA = edl.a(ecr.c, ibw.j, hmlVarC, 0);
            long jB = hmg.b(hmlVarC);
            long j = (jB >>> 32) ^ jB;
            hmw hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarD);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            int i4 = (int) j;
            hsk.b(hmlVarC, ixmVarA, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i4))) {
                Integer numValueOf = Integer.valueOf(i4);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            djyg.e(new djyp(ctmwVar.c), z ? efy.j(icoVar, 2.0f, 0.0f, 0.0f, 0.0f, 14) : icoVar, null, null, hmlVarC, 0, 12);
            djyu djyuVar = ctmwVar.b;
            ics icsVarA = joj.a(icoVar, "contact_row_test_prefix_".concat(ctmwVar.a));
            if (z) {
                icsVarA = icsVarA.a(efy.i(icoVar, 12.0f, 0.0f, 2));
            }
            hmlVarC.v(241997642);
            eve eveVarA = null;
            ije ijeVar = z ? new ije(dljt.a(hmlVarC).F) : null;
            hmwVar.ab();
            hmlVarC.v(242002482);
            if (z) {
                eveVarA = djyh.a(true, z2, hmlVarC);
            } else {
                z3 = false;
            }
            hmwVar.ab();
            djyg.e(djyuVar, icsVarA, ijeVar, eveVarA, hmlVarC, 0, 0);
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: ctmz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ctmw ctmwVar2 = ctmwVar;
                    boolean z4 = z3;
                    int i5 = i;
                    ctna.c(ctmwVar2, z4, z2, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
