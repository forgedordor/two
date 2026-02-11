package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xxa {
    private static final djcq a = new djcq(fcvo.a, new fdap() { // from class: xws
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            ((Integer) obj).intValue();
            return fctx.a;
        }
    }, new fdap() { // from class: xwt
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            ((Integer) obj).intValue();
            return fctx.a;
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final dijt dijtVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-704691465);
        if (i3 == 0) {
            i2 = i | (true != hmlVarC.D(dijtVar) ? 2 : 4);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ics icsVarE = efy.e(egq.d(ics.e, 1.0f), 30.0f, 20.0f);
            ixm ixmVarA = ecz.a(ibw.d, false);
            int iA = xwr.a(hmg.b(hmlVarC));
            hmw hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarE);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            dijr.f(dijtVar, null, null, 0L, null, null, 0L, null, false, null, null, null, null, hmlVarC, i2 & 14, 0, 8190);
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: xwu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    xxa.a(dijtVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    public static final void b(final xxd xxdVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1476726928);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(xxdVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            final fdci fdciVar = new fdci();
            fdciVar.a = "";
            final dpfy dpfyVar = new dpfy(new dnjk() { // from class: xww
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.dnjk
                public final void a(String str) {
                    str.getClass();
                    fdciVar.a = str;
                }
            }, xxdVar.f, 2);
            djcv djcvVar = new djcv(dpfyVar, "", jqu.b(R.string.full_screen_message_compose_row_text_hint, hmlVarC), null, 0, false, null, null, 248);
            djcq djcqVar = a;
            djew djewVar = new djew(djrr.dA, new fdae() { // from class: xwx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    xxd xxdVar2 = xxdVar;
                    auvw.k(xxdVar2.a, null, null, new xwz(xxdVar2, fdciVar, dpfyVar, null), 3);
                    return fctx.a;
                }
            }, (fdae) null, (String) null, false, (djev) null, 124);
            xxc xxcVar = xxdVar.h;
            ybw.c(new yby(new djcy(djcvVar, djcqVar, null, djewVar, new djcx(xxcVar.c), 52), new ybm(xxcVar.b)), null, null, hmlVarC, 8);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: xwy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    xxa.b(xxdVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final dpmc dpmcVar, final ics icsVar, xxd xxdVar, hml hmlVar, final int i) {
        int i2;
        boolean z;
        Boolean boolValueOf;
        final xxd xxdVar2;
        xwn xwnVar;
        fdat fdatVar;
        fdat fdatVar2;
        egp egpVar;
        float f;
        fdat fdatVar3;
        icsVar.getClass();
        int i3 = i & 48;
        hml hmlVarC = hmlVar.c(-856871384);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(icsVar) ? 16 : 32) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(xxdVar) ? 128 : 256;
        }
        if ((i2 & 145) == 144 && hmlVarC.I()) {
            hmlVarC.s();
            xxdVar2 = xxdVar;
        } else {
            hmlVarC.v(1180325187);
            diwu diwuVar = null;
            if (xxdVar == null) {
                boolValueOf = null;
            } else {
                hmlVarC.v(2104910503);
                xwn xwnVar2 = xxdVar.c;
                hsf hsfVarB = hsb.b(xwnVar2.b, null, null, hmlVarC, 2);
                hsf hsfVarA = hro.a(xwnVar2.f, hmlVarC);
                ybf ybfVar = (ybf) hsfVarB.a();
                if (ybfVar == null || !ybfVar.c) {
                    z = false;
                    ((hmw) hmlVarC).ab();
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    wgl wglVar = (wgl) hsfVarA.a();
                    if ((wglVar != null ? wglVar.a : null) != null) {
                        z = true;
                    }
                    ((hmw) hmlVarC).ab();
                    boolValueOf = Boolean.valueOf(z);
                }
            }
            hmw hmwVar = (hmw) hmlVarC;
            hmwVar.ab();
            boolean zF = fdbq.f(boolValueOf, true);
            ics icsVarD = egq.d(efy.i(egq.u(ehr.a(ehr.b(icsVar)), 72.0f, 0.0f, 2), 8.0f, 0.0f, 2), 1.0f);
            ixm ixmVarA = egk.a(ecr.a, zF ? ibw.n : ibw.o, hmlVarC, 0);
            int iA = xwr.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarD);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar4 = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar4);
            fdat fdatVar5 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar5);
            fdat fdatVar6 = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar6);
            }
            fdat fdatVar7 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar7);
            egp egpVar2 = egp.a;
            hmlVarC.v(-1446721804);
            if (xxdVar != null) {
                xwn xwnVar3 = xxdVar.c;
                hsf hsfVarA2 = hro.a(xwnVar3.f, hmlVarC);
                int i4 = i2;
                diwu diwuVar2 = (diwu) hsb.b(xwnVar3.e, null, null, hmlVarC, 2).a();
                hmlVarC.v(-1446713347);
                if (diwuVar2 == null) {
                    xwnVar = xwnVar3;
                    fdatVar = fdatVar5;
                    fdatVar2 = fdatVar4;
                    egpVar = egpVar2;
                    f = 0.0f;
                    fdatVar3 = fdatVar6;
                } else {
                    xxc xxcVar = xxdVar.h;
                    hmlVarC.v(2110464540);
                    if (xxcVar.b) {
                        boolean zD = dpip.d(hmlVarC);
                        xwnVar = xwnVar3;
                        fdatVar = fdatVar5;
                        fdatVar2 = fdatVar4;
                        f = 0.0f;
                        egpVar = egpVar2;
                        fdatVar3 = fdatVar6;
                        hsf hsfVarB2 = dcs.b(zD ? ije.a : ije.d, null, hmlVarC, 0, 14);
                        hsf hsfVarC = ddu.c(true != zD ? 0.15f : 0.8f, null, null, hmlVarC, 0, 30);
                        ije ijeVar = new ije(((ije) hsfVarB2.a()).i);
                        long j = ije.d;
                        diwuVar2 = new diwu(diwuVar2.a, diwuVar2.b, diwuVar2.c, diwuVar2.d, ijeVar, new ije(ijg.f(ije.d(j), ije.c(j), ije.b(j), ((Number) hsfVarC.a()).floatValue(), ije.f(j))), diwuVar2.g, diwuVar2.h);
                    } else {
                        xwnVar = xwnVar3;
                        fdatVar = fdatVar5;
                        fdatVar2 = fdatVar4;
                        egpVar = egpVar2;
                        f = 0.0f;
                        fdatVar3 = fdatVar6;
                    }
                    hmwVar.ab();
                    diwuVar = diwuVar2;
                }
                hmwVar.ab();
                hmlVarC.v(-1446710130);
                if (diwuVar != null) {
                    diwt.b(diwuVar, efy.j(ics.e, 8.0f, 0.0f, 0.0f, true != zF ? 12.0f : f, 6), hmlVarC, 0);
                }
                hmwVar.ab();
                ybf ybfVar2 = (ybf) hsb.b(xwnVar.b, null, null, hmlVarC, 2).a();
                if (ybfVar2 == null || !ybfVar2.c) {
                    xxdVar2 = xxdVar;
                    if (d(hsfVarA2) == null) {
                        hmlVarC.v(-1897389709);
                        dpip.b(hmlVarC, 0);
                        dkzf dkzfVar = (dkzf) hsb.b(xwnVar.d, null, null, hmlVarC, 2).a();
                        if (dkzfVar != null) {
                            egt.a(egpVar.a(ics.e, 1.0f, true), hmlVarC);
                            dkzb.c(dkzfVar, null, hmlVarC, 0, 2);
                        }
                        hmwVar.ab();
                    } else {
                        hmlVarC.v(-1897033891);
                        dpip.b(hmlVarC, 0);
                        hmwVar.ab();
                    }
                } else {
                    hmlVarC.v(-1897926071);
                    wgl wglVarD = d(hsfVarA2);
                    dijt dijtVar = wglVarD != null ? wglVarD.a : null;
                    if (dijtVar != null) {
                        hmlVarC.v(-1897787098);
                        a(dijtVar, hmlVarC, 0);
                        hmwVar.ab();
                        xxdVar2 = xxdVar;
                    } else {
                        hmlVarC.v(-1897718743);
                        ics icsVarJ = efy.j(ics.e, 0.0f, 0.0f, 0.0f, 4.0f, 7);
                        ixm ixmVarA2 = ecz.a(ibw.a, false);
                        int iA2 = xwr.a(hmg.b(hmlVarC));
                        hxi hxiVarAk2 = hmwVar.ak();
                        ics icsVarB2 = icj.b(hmlVarC, icsVarJ);
                        hmlVarC.x();
                        if (hmwVar.z) {
                            hmlVarC.j(fdaeVar);
                        } else {
                            hmlVarC.z();
                        }
                        hsk.b(hmlVarC, ixmVarA2, fdatVar2);
                        hsk.b(hmlVarC, hxiVarAk2, fdatVar);
                        if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                            Integer numValueOf2 = Integer.valueOf(iA2);
                            hmwVar.af(numValueOf2);
                            hmlVarC.h(numValueOf2, fdatVar3);
                        }
                        hsk.b(hmlVarC, icsVarB2, fdatVar7);
                        xxdVar2 = xxdVar;
                        if (xxdVar2.h.a) {
                            hmlVarC.v(1053648897);
                            ybw.c(xxdVar2.d, null, null, hmlVarC, 8);
                            hmwVar.ab();
                        } else {
                            hmlVarC.v(1053737216);
                            b(xxdVar2, hmlVarC, (i4 >> 6) & 14);
                            hmwVar.ab();
                        }
                        hmlVarC.n();
                        hmwVar.ab();
                    }
                    hmwVar.ab();
                }
            } else {
                xxdVar2 = xxdVar;
            }
            hmwVar.ab();
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: xwv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dpmc dpmcVar2 = dpmcVar;
                    ics icsVar2 = icsVar;
                    int i5 = i;
                    xxa.c(dpmcVar2, icsVar2, xxdVar2, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final wgl d(hsf hsfVar) {
        return (wgl) hsfVar.a();
    }
}
