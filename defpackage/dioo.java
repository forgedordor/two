package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dioo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0277  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final diot diotVar, ics icsVar, final ikp ikpVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        ics icsVar3;
        int i4;
        hmw hmwVar;
        Object objS;
        dky dkyVarA;
        evm evmVar;
        kio kioVar;
        float fEn;
        hmw hmwVar2;
        long j;
        char c;
        eve eveVarD;
        long j2;
        dilm dilmVar;
        float fC;
        boolean zBooleanValue;
        hmw hmwVar3;
        int i5;
        fdat fdatVar;
        final ics icsVar4;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(-1139610542);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(diotVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i & 384) == 0) {
                i3 |= true != hmlVarC.D(ikpVar) ? 128 : 256;
            }
            if ((i3 & 147) == 146 || !hmlVarC.I()) {
                hmlVarC.t();
                if ((i & 1) != 0 || hmlVarC.G()) {
                    if (i6 == 0) {
                        icsVar3 = ics.e;
                    }
                    hmlVarC.l();
                    hmlVarC.v(5004770);
                    i4 = i3 & 14;
                    hmwVar = (hmw) hmlVarC;
                    objS = hmwVar.S();
                    dkyVarA = null;
                    if (i4 == 4 || objS == hmk.a) {
                        objS = new dion(diotVar, null);
                        hmwVar.af(objS);
                    }
                    hmwVar.ab();
                    hob.g(diotVar, (fdat) objS, hmlVarC);
                    evmVar = (evm) ikpVar;
                    hmlVarC.v(-1102938489);
                    kioVar = (kio) hmlVarC.e(jmh.e);
                    fEn = kioVar.en(12.0f);
                    if (evmVar.a.a(9205357640488583168L, kioVar) <= fEn) {
                        hmwVar2 = hmwVar;
                        j = 9205357640488583168L;
                        c = ' ';
                        eveVarD = eve.d(evmVar, new evi(12.0f), null, null, null, 14);
                    } else {
                        hmwVar2 = hmwVar;
                        j = 9205357640488583168L;
                        c = ' ';
                        eveVarD = evmVar;
                    }
                    if (evmVar.b.a(j, kioVar) > fEn) {
                        eveVarD = eve.d(eveVarD, null, new evi(12.0f), null, null, 13);
                    }
                    eve eveVarD2 = eveVarD;
                    if (evmVar.d.a(j, kioVar) > fEn) {
                        eveVarD2 = eve.d(eveVarD2, null, null, null, new evi(12.0f), 7);
                    }
                    eve eveVarD3 = eveVarD2;
                    if (evmVar.c.a(j, kioVar) > fEn) {
                        eveVarD3 = eve.d(eveVarD3, null, null, new evi(12.0f), null, 11);
                    }
                    ikp ikpVar2 = eveVarD3;
                    hmwVar2.ab();
                    if (((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue()) {
                        hmlVarC.v(1579294289);
                        j2 = glz.a(hmlVarC).p;
                        hmwVar2.ab();
                    } else {
                        hmlVarC.v(1579217192);
                        j2 = glz.a(hmlVarC).F;
                        hmwVar2.ab();
                    }
                    ics icsVarA = dihi.a(dkl.a(icsVar3, j2, ikpVar2), diotVar.c, true);
                    dios diosVar = diotVar.b;
                    hmlVarC.v(-1597982359);
                    dilmVar = diotVar.a;
                    boolean z = diosVar.a;
                    if (dilmVar instanceof diks) {
                        hmlVarC.v(1937257605);
                        fC = dkkg.c(0.0f, z, false, hmlVarC, 5);
                        hmwVar2.ab();
                    } else {
                        hmlVarC.v(1937251327);
                        fC = dkkg.c(296.0f, z, false, hmlVarC, 4);
                        hmwVar2.ab();
                    }
                    hmwVar2.ab();
                    ics icsVarX = egq.x(icsVarA, 0.0f, fC, 1);
                    if (!c(diotVar)) {
                        icsVarX = icsVarX.a(iex.a(ics.e, ikpVar2));
                    }
                    hmlVarC.v(-1376304807);
                    hmlVarC.v(221010524);
                    zBooleanValue = ((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue();
                    hmwVar2.ab();
                    if (!zBooleanValue) {
                        hmlVarC.v(221012336);
                        boolean zH = dljt.h(hmlVarC);
                        hmwVar2.ab();
                        if (!zH && !(dilmVar instanceof dikl) && !(dilmVar instanceof dikp)) {
                            hmlVarC.v(221017605);
                            dkyVarA = dkz.a(1.0f, glz.a(hmlVarC).B);
                            hmwVar2.ab();
                        }
                    }
                    hmwVar2.ab();
                    if (dkyVarA != null) {
                        icsVarX = icsVarX.a(dkr.b(ics.e, dkyVarA, ikpVar2));
                    }
                    ixm ixmVarA = ecz.a(ibw.a, false);
                    long jB = hmg.b(hmlVarC);
                    long j3 = jB ^ (jB >>> c);
                    hxi hxiVarAk = hmwVar2.ak();
                    ics icsVarB = icj.b(hmlVarC, icsVarX);
                    fdae fdaeVar = jbb.a;
                    hmlVarC.x();
                    hmwVar3 = hmwVar2;
                    if (hmwVar3.z) {
                        hmlVarC.z();
                    } else {
                        hmlVarC.j(fdaeVar);
                    }
                    i5 = (int) j3;
                    hsk.b(hmlVarC, ixmVarA, jbb.e);
                    hsk.b(hmlVarC, hxiVarAk, jbb.d);
                    fdatVar = jbb.f;
                    if (!hmwVar3.z || !fdbq.f(hmwVar3.S(), Integer.valueOf(i5))) {
                        Integer numValueOf = Integer.valueOf(i5);
                        hmwVar3.af(numValueOf);
                        hmlVarC.h(numValueOf, fdatVar);
                    }
                    hsk.b(hmlVarC, icsVarB, jbb.c);
                    edf edfVar = edf.a;
                    hmlVarC.v(-348282416);
                    if (diotVar.d) {
                        b(edfVar, ikpVar2, hmlVarC, 6);
                    }
                    hmwVar3.ab();
                    if (!c(diotVar)) {
                        ikpVar2 = ikj.a;
                    }
                    dikd.a(dilmVar, ikpVar2, hmlVarC, 0, 0);
                    hmlVarC.n();
                    icsVar4 = icsVar3;
                } else {
                    hmlVarC.s();
                }
                icsVar3 = icsVar2;
                hmlVarC.l();
                hmlVarC.v(5004770);
                i4 = i3 & 14;
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                dkyVarA = null;
                if (i4 == 4) {
                    objS = new dion(diotVar, null);
                    hmwVar.af(objS);
                    hmwVar.ab();
                    hob.g(diotVar, (fdat) objS, hmlVarC);
                    evmVar = (evm) ikpVar;
                    hmlVarC.v(-1102938489);
                    kioVar = (kio) hmlVarC.e(jmh.e);
                    fEn = kioVar.en(12.0f);
                    if (evmVar.a.a(9205357640488583168L, kioVar) <= fEn) {
                    }
                    if (evmVar.b.a(j, kioVar) > fEn) {
                    }
                    eve eveVarD22 = eveVarD;
                    if (evmVar.d.a(j, kioVar) > fEn) {
                    }
                    eve eveVarD32 = eveVarD22;
                    if (evmVar.c.a(j, kioVar) > fEn) {
                    }
                    ikp ikpVar22 = eveVarD32;
                    hmwVar2.ab();
                    if (((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue()) {
                    }
                    ics icsVarA2 = dihi.a(dkl.a(icsVar3, j2, ikpVar22), diotVar.c, true);
                    dios diosVar2 = diotVar.b;
                    hmlVarC.v(-1597982359);
                    dilmVar = diotVar.a;
                    boolean z2 = diosVar2.a;
                    if (dilmVar instanceof diks) {
                    }
                    hmwVar2.ab();
                    ics icsVarX2 = egq.x(icsVarA2, 0.0f, fC, 1);
                    if (!c(diotVar)) {
                    }
                    hmlVarC.v(-1376304807);
                    hmlVarC.v(221010524);
                    zBooleanValue = ((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue();
                    hmwVar2.ab();
                    if (!zBooleanValue) {
                    }
                    hmwVar2.ab();
                    if (dkyVarA != null) {
                    }
                    ixm ixmVarA2 = ecz.a(ibw.a, false);
                    long jB2 = hmg.b(hmlVarC);
                    long j32 = jB2 ^ (jB2 >>> c);
                    hxi hxiVarAk2 = hmwVar2.ak();
                    ics icsVarB2 = icj.b(hmlVarC, icsVarX2);
                    fdae fdaeVar2 = jbb.a;
                    hmlVarC.x();
                    hmwVar3 = hmwVar2;
                    if (hmwVar3.z) {
                    }
                    i5 = (int) j32;
                    hsk.b(hmlVarC, ixmVarA2, jbb.e);
                    hsk.b(hmlVarC, hxiVarAk2, jbb.d);
                    fdatVar = jbb.f;
                    if (!hmwVar3.z) {
                        Integer numValueOf2 = Integer.valueOf(i5);
                        hmwVar3.af(numValueOf2);
                        hmlVarC.h(numValueOf2, fdatVar);
                        hsk.b(hmlVarC, icsVarB2, jbb.c);
                        edf edfVar2 = edf.a;
                        hmlVarC.v(-348282416);
                        if (diotVar.d) {
                        }
                        hmwVar3.ab();
                        if (!c(diotVar)) {
                        }
                        dikd.a(dilmVar, ikpVar22, hmlVarC, 0, 0);
                        hmlVarC.n();
                        icsVar4 = icsVar3;
                    }
                }
            } else {
                hmlVarC.s();
                icsVar4 = icsVar2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: diol
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        diot diotVar2 = diotVar;
                        ics icsVar5 = icsVar4;
                        dioo.a(diotVar2, icsVar5, ikpVar, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        icsVar2 = icsVar;
        if ((i & 384) == 0) {
        }
        if ((i3 & 147) == 146) {
            hmlVarC.t();
            if ((i & 1) != 0) {
                if (i6 == 0) {
                    icsVar3 = icsVar2;
                }
                hmlVarC.l();
                hmlVarC.v(5004770);
                i4 = i3 & 14;
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                dkyVarA = null;
                if (i4 == 4) {
                }
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final ede edeVar, final ikp ikpVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-125455114);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(ikpVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ics icsVarB = edeVar.b(ics.e);
            long j = glz.a(hmlVarC).a;
            ecz.b(dkl.a(icsVarB, ijg.f(ije.d(j), ije.c(j), ije.b(j), 0.3f, ije.f(j)), ikpVar), hmlVarC, 0);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: diom
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ede edeVar2 = edeVar;
                    int i4 = i;
                    dioo.b(edeVar2, ikpVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean c(diot diotVar) {
        dilm dilmVar = diotVar.a;
        return (dilmVar instanceof diks) && ((diks) dilmVar).d() != null;
    }
}
