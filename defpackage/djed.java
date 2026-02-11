package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djed {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(fdae fdaeVar, hml hmlVar, final int i) {
        int i2;
        final fdae fdaeVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1182849633);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(fdaeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            dtfk.b(fdaeVar2, null, false, null, null, djan.a, hmlVarC, (i2 & 14) | 1572864, 62);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djeb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    djed.a(fdaeVar2, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:58:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final djcs djcsVar, int i, final float f, hml hmlVar, final int i2) {
        int i3;
        final int i4;
        long jL;
        ico icoVar;
        int iA;
        int i5;
        Object objS;
        int i6;
        djcsVar.getClass();
        int i7 = i2 & 6;
        hml hmlVarC = hmlVar.c(-2034405639);
        if (i7 == 0) {
            i3 = (true != hmlVarC.D(djcsVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            if (i == 0) {
                i6 = -1;
                i4 = 0;
            } else {
                i6 = i - 1;
                i4 = i;
            }
            i3 |= true != hmlVarC.B(i6) ? 16 : 32;
        } else {
            i4 = i;
        }
        if ((i2 & 384) == 0) {
            i3 |= true != hmlVarC.A(f) ? 128 : 256;
        }
        if ((i3 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ico icoVar2 = ics.e;
            hmlVarC.v(-853691596);
            hmlVarC.v(-853691492);
            boolean zBooleanValue = ((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue();
            hmw hmwVar = (hmw) hmlVarC;
            hmwVar.ab();
            if (zBooleanValue) {
                hmlVarC.v(-694591616);
                jL = djco.l(i4 != 0 ? i4 : 1, f, hmlVarC);
                hmwVar.ab();
            } else {
                hmlVarC.v(-853683920);
                boolean z = dljt.a(hmlVarC).m;
                hmwVar.ab();
                if (z) {
                    hmlVarC.v(-694368199);
                    jL = djco.l(1, f, hmlVarC);
                    hmwVar.ab();
                } else {
                    hmlVarC.v(-694190755);
                    jL = glz.a(hmlVarC).G;
                    hmwVar.ab();
                }
            }
            hmwVar.ab();
            ics icsVarA = joj.a(egq.d(dkl.a(efy.f(dkl.a(icoVar2, jL, evn.d(24.0f, 24.0f, 0.0f, 0.0f, 12)), 8.0f, 8.0f, 8.0f, 0.0f), glz.a(hmlVarC).n, evn.c(16.0f, 16.0f, 8.0f, 8.0f)), 1.0f), "Compose:Draft:Header:ReplySnippet");
            eci eciVar = ecr.a;
            icc iccVar = ibw.m;
            ixm ixmVarA = egk.a(eciVar, iccVar, hmlVarC, 0);
            int iA2 = djdz.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarA);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar);
            fdat fdatVar2 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar2);
            fdat fdatVar3 = jbb.f;
            int i8 = i3;
            if (hmwVar.z) {
                icoVar = icoVar2;
            } else {
                icoVar = icoVar2;
                if (!fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                }
                fdat fdatVar4 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar4);
                ics icsVarB2 = dihi.b(egp.a.a(efy.j(icoVar, 12.0f, 12.0f, 0.0f, 12.0f, 4), 1.0f, true));
                ixm ixmVarA2 = egk.a(eciVar, iccVar, hmlVarC, 0);
                iA = djdz.a(hmg.b(hmlVarC));
                hxi hxiVarAk2 = hmwVar.ak();
                ics icsVarB3 = icj.b(hmlVarC, icsVarB2);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA2, fdatVar);
                hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar3);
                }
                hsk.b(hmlVarC, icsVarB3, fdatVar4);
                dkzr.a(djcsVar.a, false, hmlVarC, 0, 2);
                hmlVarC.n();
                a(djcsVar.b, hmlVarC, 0);
                hmlVarC.n();
                hmlVarC.v(5004770);
                i5 = i8 & 14;
                objS = hmwVar.S();
                if (i5 != 4 || objS == hmk.a) {
                    objS = new djec(djcsVar, null);
                    hmwVar.af(objS);
                }
                hmwVar.ab();
                hob.g(djcsVar, (fdat) objS, hmlVarC);
            }
            Integer numValueOf2 = Integer.valueOf(iA2);
            hmwVar.af(numValueOf2);
            hmlVarC.h(numValueOf2, fdatVar3);
            fdat fdatVar42 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar42);
            ics icsVarB22 = dihi.b(egp.a.a(efy.j(icoVar, 12.0f, 12.0f, 0.0f, 12.0f, 4), 1.0f, true));
            ixm ixmVarA22 = egk.a(eciVar, iccVar, hmlVarC, 0);
            iA = djdz.a(hmg.b(hmlVarC));
            hxi hxiVarAk22 = hmwVar.ak();
            ics icsVarB32 = icj.b(hmlVarC, icsVarB22);
            hmlVarC.x();
            if (hmwVar.z) {
            }
            hsk.b(hmlVarC, ixmVarA22, fdatVar);
            hsk.b(hmlVarC, hxiVarAk22, fdatVar2);
            if (!hmwVar.z) {
                Integer numValueOf3 = Integer.valueOf(iA);
                hmwVar.af(numValueOf3);
                hmlVarC.h(numValueOf3, fdatVar3);
                hsk.b(hmlVarC, icsVarB32, fdatVar42);
                dkzr.a(djcsVar.a, false, hmlVarC, 0, 2);
                hmlVarC.n();
                a(djcsVar.b, hmlVarC, 0);
                hmlVarC.n();
                hmlVarC.v(5004770);
                i5 = i8 & 14;
                objS = hmwVar.S();
                if (i5 != 4) {
                    objS = new djec(djcsVar, null);
                    hmwVar.af(objS);
                    hmwVar.ab();
                    hob.g(djcsVar, (fdat) objS, hmlVarC);
                }
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djea
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    djcs djcsVar2 = djcsVar;
                    int i9 = i4;
                    int i10 = i2;
                    djed.b(djcsVar2, i9, f, (hml) obj, hpy.a(i10 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
