package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djgw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(hml hmlVar, int i) {
        int i2;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(1875835042);
        final int i3 = 0;
        if (i != 0) {
            i2 = i;
        } else {
            if (hmlVarC.I()) {
                hmlVarC.s();
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                    hpxVarL.d = new fdat() { // from class: djgn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            djgw.a((hml) obj, hpy.a(i3 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i2 = 0;
        }
        hsf hsfVarA = dfq.a(dfq.b(hmlVarC), 0.85f, 1.0f, (dff) dljt.d(hmlVarC).f.invoke(Float.valueOf(0.925f)), hmlVarC);
        ics icsVarK = egq.k(ijn.c(ics.e, k(hsfVarA), k(hsfVarA), 0.0f, 0.0f, 0.0f, 0.0f, 0L, evn.a, true, 0, 518140), djib.a(hmlVarC));
        long j = dtey.a;
        ecz.b(dkl.a(icsVarK, dtey.c, ikj.a), hmlVarC, 0);
        i3 = i2;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(hml hmlVar, int i) {
        int i2;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(-1369299553);
        final int i3 = 0;
        if (i != 0) {
            i2 = i;
        } else {
            if (hmlVarC.I()) {
                hmlVarC.s();
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                    hpxVarL.d = new fdat() { // from class: djge
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            djgw.b((hml) obj, hpy.a(i3 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i2 = 0;
        }
        dfm dfmVarB = dfq.b(hmlVarC);
        hsf hsfVarA = dfq.a(dfmVarB, 0.85f, 2.5f, dljt.d(hmlVarC).g, hmlVarC);
        ecz.b(dkl.a(egq.k(ien.a(ijn.c(ics.e, l(hsfVarA), l(hsfVarA), 0.0f, 0.0f, 0.0f, 0.0f, 0L, evn.a, true, 0, 518140), ((Number) dfq.a(dfmVarB, 1.0f, 0.0f, dljt.d(hmlVarC).g, hmlVarC).a()).floatValue()), djib.a(hmlVarC)), dljt.a(hmlVarC).p, ikj.a), hmlVarC, 0);
        i3 = i2;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final ego egoVar, final boolean z, final dipg dipgVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-25590888);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(egoVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(dipgVar) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            final boolean z2 = hmlVarC.e(jmh.j) == kji.a;
            ics icsVarA = egoVar.a(ics.e, 1.0f, true);
            hmlVarC.v(-827861630);
            float fA = djib.a(hmlVarC) - djib.b(hmlVarC);
            hmw hmwVar = (hmw) hmlVarC;
            hmwVar.ab();
            ics icsVarJ = efy.j(icsVarA, 16.0f, 0.0f, fA + 8.0f, 0.0f, 10);
            hmlVarC.v(5004770);
            boolean zE = hmlVarC.E(z2);
            Object objS = hmwVar.S();
            if (zE || objS == hmk.a) {
                objS = new fdap() { // from class: djgh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        int iIntValue = ((Integer) obj).intValue();
                        if (!z2) {
                            iIntValue = -iIntValue;
                        }
                        return Integer.valueOf(iIntValue);
                    }
                };
                hmwVar.af(objS);
            }
            hmwVar.ab();
            dgi dgiVar = dae.a;
            ihu ihuVar = djm.a;
            cye.c(egoVar, z, icsVarJ, dae.d(dea.b(0.0f, 400.0f, new kjb(4294967297L), 1), new dab((fdap) objS)).a(dae.l(null, 3)), dar.a, null, hxe.d(841052096, new djgq(egoVar, dipgVar), hmlVarC), hmlVarC, (i2 & 14) | 1572864 | (i2 & 112), 16);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djgi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ego egoVar2 = egoVar;
                    boolean z3 = z;
                    int i4 = i;
                    djgw.c(egoVar2, z3, dipgVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(hml hmlVar, int i) {
        int iA;
        hmw hmwVar;
        fdat fdatVar;
        hml hmlVarC = hmlVar.c(2064232287);
        final int i2 = 0;
        if (i != 0) {
            ics icsVarK = egq.k(ics.e, djib.a(hmlVarC));
            ixm ixmVarA = ecz.a(ibw.e, false);
            iA = djgc.a(hmg.b(hmlVarC));
            hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarK);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.z();
            } else {
                hmlVarC.j(fdaeVar);
            }
            hsk.b(hmlVarC, ixmVarA, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdatVar = jbb.f;
            if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            b(hmlVarC, 0);
            a(hmlVarC, 0);
            djco.a(djrs.b(djrr.aB, hmlVarC), jqu.b(R.string.compose_icon_recording_voice_message_content_description, hmlVarC), null, ije.d, hmlVarC, 3072, 4);
            hmlVarC.n();
            i2 = i;
        } else if (hmlVarC.I()) {
            hmlVarC.s();
        } else {
            i = 0;
            ics icsVarK2 = egq.k(ics.e, djib.a(hmlVarC));
            ixm ixmVarA2 = ecz.a(ibw.e, false);
            iA = djgc.a(hmg.b(hmlVarC));
            hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk2 = hmwVar.ak();
            ics icsVarB2 = icj.b(hmlVarC, icsVarK2);
            fdae fdaeVar2 = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
            }
            hsk.b(hmlVarC, ixmVarA2, jbb.e);
            hsk.b(hmlVarC, hxiVarAk2, jbb.d);
            fdatVar = jbb.f;
            if (!hmwVar.z) {
                Integer numValueOf2 = Integer.valueOf(iA);
                hmwVar.af(numValueOf2);
                hmlVarC.h(numValueOf2, fdatVar);
                hsk.b(hmlVarC, icsVarB2, jbb.c);
                b(hmlVarC, 0);
                a(hmlVarC, 0);
                djco.a(djrs.b(djrr.aB, hmlVarC), jqu.b(R.string.compose_icon_recording_voice_message_content_description, hmlVarC), null, ije.d, hmlVarC, 3072, 4);
                hmlVarC.n();
                i2 = i;
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djgg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    djgw.d((hml) obj, hpy.a(i2 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final ego egoVar, final dipg dipgVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(886913687);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(egoVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dipgVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ico icoVar = ics.e;
            ics icsVarE = egq.e(egoVar.a(icoVar, 1.0f, true), djbc.a(hmlVarC));
            ixm ixmVarA = egk.a(ecr.g, ibw.n, hmlVarC, 54);
            int iA = djgc.a(hmg.b(hmlVarC));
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
            fdat fdatVar = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar);
            fdat fdatVar2 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar2);
            fdat fdatVar3 = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar3);
            }
            fdat fdatVar4 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar4);
            dipe.b(dipgVar, null, hmlVarC, (i2 >> 3) & 14);
            ixm ixmVarA2 = egk.a(ecr.a, ibw.m, hmlVarC, 0);
            int iA2 = djgc.a(hmg.b(hmlVarC));
            hxi hxiVarAk2 = hmwVar.ak();
            ics icsVarB2 = icj.b(hmlVarC, icoVar);
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA2, fdatVar);
            hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                Integer numValueOf2 = Integer.valueOf(iA2);
                hmwVar.af(numValueOf2);
                hmlVarC.h(numValueOf2, fdatVar3);
            }
            hsk.b(hmlVarC, icsVarB2, fdatVar4);
            djco.a(djrs.b(djrr.aG, hmlVarC), jqu.b(R.string.compose_icon_cancel_voice_message_content_description, hmlVarC), null, 0L, hmlVarC, 0, 12);
            djco.a(djrs.b(djrr.ai, hmlVarC), jqu.b(R.string.compose_icon_swipe_to_cancel_voice_message_content_description, hmlVarC), null, 0L, hmlVarC, 0, 12);
            hmlVarC.n();
            f(hmlVarC, 0);
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djgo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ego egoVar2 = egoVar;
                    int i4 = i;
                    djgw.e(egoVar2, dipgVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(hml hmlVar, int i) {
        int i2;
        hml hmlVar2;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(1928319262);
        final int i3 = 0;
        if (i != 0) {
            i2 = i;
        } else {
            if (hmlVarC.I()) {
                hmlVarC.s();
                hmlVar2 = hmlVarC;
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                    hpxVarL.d = new fdat() { // from class: djgl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            djgw.f((hml) obj, hpy.a(i3 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i2 = 0;
        }
        String strB = jqu.b(R.string.slide_to_cancel_text, hmlVarC);
        final String strB2 = jqu.b(R.string.slide_to_cancel_text_short, hmlVarC);
        hmlVarC.v(1849434622);
        hmw hmwVar = (hmw) hmlVarC;
        Object objS = hmwVar.S();
        Object obj = hmk.a;
        if (objS == obj) {
            hpl hplVar = new hpl(false, hsi.a);
            hmwVar.af(hplVar);
            objS = hplVar;
        }
        final hox hoxVar = (hox) objS;
        hmwVar.ab();
        hmlVarC.v(1849434622);
        Object objS2 = hmwVar.S();
        if (objS2 == obj) {
            hpl hplVar2 = new hpl(strB, hsi.a);
            hmwVar.af(hplVar2);
            objS2 = hplVar2;
        }
        final hox hoxVar2 = (hox) objS2;
        hmwVar.ab();
        ico icoVar = ics.e;
        hmlVarC.v(5004770);
        Object objS3 = hmwVar.S();
        if (objS3 == obj) {
            objS3 = new fdap() { // from class: djgj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    imw imwVar = (imw) obj2;
                    imwVar.getClass();
                    if (((Boolean) hoxVar.a()).booleanValue()) {
                        imwVar.p();
                    }
                    return fctx.a;
                }
            };
            hmwVar.af(objS3);
        }
        hmwVar.ab();
        ics icsVarC = ifb.c(icoVar, (fdap) objS3);
        String str = (String) hoxVar2.a();
        long j = glz.a(hmlVarC).s;
        jyq jyqVar = glz.d(hmlVarC).j;
        hmlVarC.v(-1746271574);
        boolean zD = hmlVarC.D(strB2);
        Object objS4 = hmwVar.S();
        if (zD || objS4 == obj) {
            objS4 = new fdap() { // from class: djgk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    jyi jyiVar = (jyi) obj2;
                    jyiVar.getClass();
                    if (jyiVar.r()) {
                        hoxVar2.b(strB2);
                    }
                    hoxVar.b(true);
                    return fctx.a;
                }
            };
            hmwVar.af(objS4);
        }
        hmwVar.ab();
        hmlVar2 = hmlVarC;
        dthx.b(str, icsVarC, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, (fdap) objS4, jyqVar, hmlVar2, 0, 0, 32760);
        i3 = i2;
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(hml hmlVar, int i) {
        int i2;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(-605220577);
        final int i3 = 0;
        if (i != 0) {
            i2 = i;
        } else {
            if (hmlVarC.I()) {
                hmlVarC.s();
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                    hpxVarL.d = new fdat() { // from class: djgf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            djgw.g((hml) obj, hpy.a(i3 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i2 = 0;
        }
        ico icoVar = ics.e;
        ics icsVarO = egq.o(icoVar, djib.a(hmlVarC));
        ibx ibxVar = ibw.k;
        ecq ecqVar = ecr.c;
        ixm ixmVarA = edl.a(ecqVar, ibxVar, hmlVarC, 48);
        int iA = djgc.a(hmg.b(hmlVarC));
        hmw hmwVar = (hmw) hmlVarC;
        hxi hxiVarAk = hmwVar.ak();
        ics icsVarB = icj.b(hmlVarC, icsVarO);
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
        if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
            Integer numValueOf = Integer.valueOf(iA);
            hmwVar.af(numValueOf);
            hmlVarC.h(numValueOf, fdatVar3);
        }
        fdat fdatVar4 = jbb.c;
        hsk.b(hmlVarC, icsVarB, fdatVar4);
        evm evmVar = evn.a;
        ics icsVarA = dkl.a(iex.a(ifl.a(icoVar, 2.0f, evmVar, 0L, 0L, 28), evmVar), dljt.a(hmlVarC).q, ikj.a);
        ixm ixmVarA2 = ecz.a(ibw.a, false);
        int iA2 = djgc.a(hmg.b(hmlVarC));
        hxi hxiVarAk2 = hmwVar.ak();
        ics icsVarB2 = icj.b(hmlVarC, icsVarA);
        hmlVarC.x();
        if (hmwVar.z) {
            hmlVarC.j(fdaeVar);
        } else {
            hmlVarC.z();
        }
        hsk.b(hmlVarC, ixmVarA2, fdatVar);
        hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
        if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
            Integer numValueOf2 = Integer.valueOf(iA2);
            hmwVar.af(numValueOf2);
            hmlVarC.h(numValueOf2, fdatVar3);
        }
        hsk.b(hmlVarC, icsVarB2, fdatVar4);
        ics icsVarD = efy.d(icoVar, 10.0f);
        ixm ixmVarA3 = edl.a(ecqVar, ibw.j, hmlVarC, 0);
        int iA3 = djgc.a(hmg.b(hmlVarC));
        hxi hxiVarAk3 = hmwVar.ak();
        ics icsVarB3 = icj.b(hmlVarC, icsVarD);
        hmlVarC.x();
        if (hmwVar.z) {
            hmlVarC.j(fdaeVar);
        } else {
            hmlVarC.z();
        }
        hsk.b(hmlVarC, ixmVarA3, fdatVar);
        hsk.b(hmlVarC, hxiVarAk3, fdatVar2);
        if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA3))) {
            Integer numValueOf3 = Integer.valueOf(iA3);
            hmwVar.af(numValueOf3);
            hmlVarC.h(numValueOf3, fdatVar3);
        }
        hsk.b(hmlVarC, icsVarB3, fdatVar4);
        djco.a(djrs.b(djrr.cl, hmlVarC), jqu.b(R.string.compose_icon_lock_recording_voice_message_content_description, hmlVarC), djrq.a(icoVar, (kji) hmlVarC.e(jmh.j)), dljt.a(hmlVarC).r, hmlVarC, 0, 0);
        djco.a(djrs.b(djrr.bc, hmlVarC), jqu.b(R.string.compose_icon_swipe_up_to_lock_recording_content_description, hmlVarC), null, dljt.a(hmlVarC).r, hmlVarC, 0, 4);
        hmlVarC.n();
        hmlVarC.n();
        egt.a(egq.e(icoVar, 20.0f), hmlVarC);
        hmlVarC.n();
        i3 = i2;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean h(hsf hsfVar) {
        return ((Boolean) hsfVar.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void i(final boolean z, final djis djisVar, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-817835909);
        if (i3 == 0) {
            i2 = (true != hmlVarC.E(z) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(djisVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hsf hsfVarC = ddu.c(true != z ? 0.0f : 100.0f, dljt.d(hmlVarC).h, null, hmlVarC, 0, 28);
            boolean z2 = z && djisVar != null;
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                objS = new fdap() { // from class: djgp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        Integer num = (Integer) obj;
                        num.intValue();
                        return num;
                    }
                };
                hmwVar.af(objS);
            }
            hmwVar.ab();
            cye.b(z2, idb.a(icsVar, ((Number) hsfVarC.a()).floatValue()), dae.r((fdap) objS), null, null, hxe.d(212840099, new djgt(djisVar), hmlVarC), hmlVarC, 196992, 24);
            hmlVarC = hmlVarC;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djgd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    boolean z3 = z;
                    djis djisVar2 = djisVar;
                    int i4 = i;
                    djgw.i(z3, djisVar2, icsVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(final dipg dipgVar, final djis djisVar, final int i, final float f, final ics icsVar, hml hmlVar, final int i2) {
        int i3;
        int i4;
        int iA;
        int iA2;
        int iA3;
        int i5 = i2 & 6;
        hml hmlVarC = hmlVar.c(1294516863);
        if (i5 == 0) {
            i3 = (true != hmlVarC.D(dipgVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != hmlVarC.D(djisVar) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i3 |= true != hmlVarC.B(i + (-1)) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i3 |= true != hmlVarC.A(f) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 8192 : 16384;
        }
        if ((i3 & 9363) == 9362 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                objS = new djgv(null);
                hmwVar.af(objS);
            }
            hmwVar.ab();
            hsf hsfVarA = hrt.a(false, (fdat) objS, hmlVarC);
            ibx ibxVar = ibw.l;
            ico icoVar = ics.e;
            ixm ixmVarA = edl.a(ecr.c, ibxVar, hmlVarC, 48);
            int iA4 = djgc.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icoVar);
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
            if (hmwVar.z) {
                i4 = i3;
            } else {
                i4 = i3;
                if (!fdbq.f(hmwVar.S(), Integer.valueOf(iA4))) {
                }
                fdat fdatVar4 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar4);
                i(h(hsfVarA), djisVar, efy.j(icoVar, 0.0f, 0.0f, 8.0f, 0.0f, 11), hmlVarC, (i4 & 112) | 384);
                iby ibyVar = ibw.a;
                ixm ixmVarA2 = ecz.a(ibyVar, false);
                iA = djgc.a(hmg.b(hmlVarC));
                hxi hxiVarAk2 = hmwVar.ak();
                ics icsVarB2 = icj.b(hmlVarC, icoVar);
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
                hsk.b(hmlVarC, icsVarB2, fdatVar4);
                edf edfVar = edf.a;
                ics icsVarI = efy.i(icsVar, 0.0f, 8.0f, 1);
                ixm ixmVarA3 = egk.a(ecr.a, ibw.o, hmlVarC, 48);
                iA2 = djgc.a(hmg.b(hmlVarC));
                hxi hxiVarAk3 = hmwVar.ak();
                ics icsVarB3 = icj.b(hmlVarC, icsVarI);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA3, fdatVar);
                hsk.b(hmlVarC, hxiVarAk3, fdatVar2);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                    Integer numValueOf2 = Integer.valueOf(iA2);
                    hmwVar.af(numValueOf2);
                    hmlVarC.h(numValueOf2, fdatVar3);
                }
                hsk.b(hmlVarC, icsVarB3, fdatVar4);
                int i6 = i4 >> 3;
                djaw.b(null, i, f, true, hxe.d(1779391624, new djgu(egp.a, dipgVar, hsfVarA), hmlVarC), hmlVarC, (i6 & 896) | (i6 & 112) | 27648, 1);
                hmlVarC.n();
                ics icsVarA = edfVar.a(efy.j(icoVar, 0.0f, 0.0f, 8.0f, 0.0f, 11), ibw.f);
                ixm ixmVarA4 = ecz.a(ibyVar, false);
                iA3 = djgc.a(hmg.b(hmlVarC));
                hxi hxiVarAk4 = hmwVar.ak();
                ics icsVarB4 = icj.b(hmlVarC, icsVarA);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA4, fdatVar);
                hsk.b(hmlVarC, hxiVarAk4, fdatVar2);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA3))) {
                    Integer numValueOf3 = Integer.valueOf(iA3);
                    hmwVar.af(numValueOf3);
                    hmlVarC.h(numValueOf3, fdatVar3);
                }
                hsk.b(hmlVarC, icsVarB4, fdatVar4);
                d(hmlVarC, 0);
                hmlVarC.n();
                hmlVarC.n();
                hmlVarC.n();
            }
            Integer numValueOf4 = Integer.valueOf(iA4);
            hmwVar.af(numValueOf4);
            hmlVarC.h(numValueOf4, fdatVar3);
            fdat fdatVar42 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar42);
            i(h(hsfVarA), djisVar, efy.j(icoVar, 0.0f, 0.0f, 8.0f, 0.0f, 11), hmlVarC, (i4 & 112) | 384);
            iby ibyVar2 = ibw.a;
            ixm ixmVarA22 = ecz.a(ibyVar2, false);
            iA = djgc.a(hmg.b(hmlVarC));
            hxi hxiVarAk22 = hmwVar.ak();
            ics icsVarB22 = icj.b(hmlVarC, icoVar);
            hmlVarC.x();
            if (hmwVar.z) {
            }
            hsk.b(hmlVarC, ixmVarA22, fdatVar);
            hsk.b(hmlVarC, hxiVarAk22, fdatVar2);
            if (!hmwVar.z) {
                Integer numValueOf5 = Integer.valueOf(iA);
                hmwVar.af(numValueOf5);
                hmlVarC.h(numValueOf5, fdatVar3);
                hsk.b(hmlVarC, icsVarB22, fdatVar42);
                edf edfVar2 = edf.a;
                ics icsVarI2 = efy.i(icsVar, 0.0f, 8.0f, 1);
                ixm ixmVarA32 = egk.a(ecr.a, ibw.o, hmlVarC, 48);
                iA2 = djgc.a(hmg.b(hmlVarC));
                hxi hxiVarAk32 = hmwVar.ak();
                ics icsVarB32 = icj.b(hmlVarC, icsVarI2);
                hmlVarC.x();
                if (hmwVar.z) {
                }
                hsk.b(hmlVarC, ixmVarA32, fdatVar);
                hsk.b(hmlVarC, hxiVarAk32, fdatVar2);
                if (!hmwVar.z) {
                    Integer numValueOf22 = Integer.valueOf(iA2);
                    hmwVar.af(numValueOf22);
                    hmlVarC.h(numValueOf22, fdatVar3);
                    hsk.b(hmlVarC, icsVarB32, fdatVar42);
                    int i62 = i4 >> 3;
                    djaw.b(null, i, f, true, hxe.d(1779391624, new djgu(egp.a, dipgVar, hsfVarA), hmlVarC), hmlVarC, (i62 & 896) | (i62 & 112) | 27648, 1);
                    hmlVarC.n();
                    ics icsVarA2 = edfVar2.a(efy.j(icoVar, 0.0f, 0.0f, 8.0f, 0.0f, 11), ibw.f);
                    ixm ixmVarA42 = ecz.a(ibyVar2, false);
                    iA3 = djgc.a(hmg.b(hmlVarC));
                    hxi hxiVarAk42 = hmwVar.ak();
                    ics icsVarB42 = icj.b(hmlVarC, icsVarA2);
                    hmlVarC.x();
                    if (hmwVar.z) {
                    }
                    hsk.b(hmlVarC, ixmVarA42, fdatVar);
                    hsk.b(hmlVarC, hxiVarAk42, fdatVar2);
                    if (!hmwVar.z) {
                        Integer numValueOf32 = Integer.valueOf(iA3);
                        hmwVar.af(numValueOf32);
                        hmlVarC.h(numValueOf32, fdatVar3);
                        hsk.b(hmlVarC, icsVarB42, fdatVar42);
                        d(hmlVarC, 0);
                        hmlVarC.n();
                        hmlVarC.n();
                        hmlVarC.n();
                    }
                }
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djgm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dipg dipgVar2 = dipgVar;
                    djis djisVar2 = djisVar;
                    int i7 = i;
                    float f2 = f;
                    djgw.j(dipgVar2, djisVar2, i7, f2, icsVar, (hml) obj, hpy.a(i2 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final float k(hsf hsfVar) {
        return ((Number) hsfVar.a()).floatValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final float l(hsf hsfVar) {
        return ((Number) hsfVar.a()).floatValue();
    }
}
