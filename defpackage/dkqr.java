package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkqr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final dkpi dkpiVar, final String str, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1547857146);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkpiVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(str) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else if (dkpiVar instanceof dkpd) {
            hmlVarC.v(-1432028083);
            r((dkpd) dkpiVar, str, hmlVarC, i2 & 112);
            ((hmw) hmlVarC).ab();
        } else if (dkpiVar instanceof dkpe) {
            hmlVarC.v(-1432025554);
            q((dkpe) dkpiVar, str, null, hmlVarC, i2 & 112);
            ((hmw) hmlVarC).ab();
        } else if (dkpiVar instanceof dkpf) {
            hmlVarC.v(-1432023123);
            p((dkpf) dkpiVar, str, null, hmlVarC, i2 & 112);
            ((hmw) hmlVarC).ab();
        } else if (dkpiVar instanceof dkpg) {
            hmlVarC.v(-1432020624);
            c((dkpg) dkpiVar, str, hmlVarC, i2 & 112);
            ((hmw) hmlVarC).ab();
        } else {
            if (!(dkpiVar instanceof dkph)) {
                hmlVarC.v(-1432029308);
                ((hmw) hmlVarC).ab();
                throw new fctg();
            }
            hmlVarC.v(-1432017966);
            s((dkph) dkpiVar, str, null, hmlVarC, i2 & 112);
            ((hmw) hmlVarC).ab();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkpi dkpiVar2 = dkpiVar;
                    int i4 = i;
                    dkqr.a(dkpiVar2, str, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final long j, final inz inzVar, final long j2, ics icsVar, float f, final String str, hml hmlVar, final int i, final int i2) {
        int i3;
        inz inzVar2;
        long j3;
        ics icsVar2;
        int i4;
        final float f2;
        String str2;
        int iA;
        hmw hmwVar;
        fdat fdatVar;
        hpx hpxVarL;
        int i5 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1382292512);
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.C(j) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
            inzVar2 = inzVar;
        } else {
            inzVar2 = inzVar;
            if ((i & 48) == 0) {
                i3 |= true != hmlVarC.F(inzVar2) ? 16 : 32;
            }
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
            j3 = j2;
        } else {
            j3 = j2;
            if ((i & 384) == 0) {
                i3 |= true != hmlVarC.C(j3) ? 128 : 256;
            }
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
        } else {
            if ((i & 3072) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 1024 : 2048;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    f2 = f;
                    i3 |= true != hmlVarC.A(f2) ? 8192 : 16384;
                }
                if ((196608 & i) == 0) {
                    str2 = str;
                    i3 |= true != hmlVarC.D(str2) ? 65536 : 131072;
                } else {
                    str2 = str;
                }
                if ((74899 & i3) == 74898 && hmlVarC.I()) {
                    hmlVarC.s();
                } else {
                    if (i6 != 0) {
                        icsVar2 = ics.e;
                    }
                    if (i4 != 0) {
                        f2 = 0.6f;
                    }
                    ics icsVarA = dkl.a(egq.c(icsVar2, 1.0f), j, ikj.a);
                    ixm ixmVarA = ecz.a(ibw.a, false);
                    iA = dkpj.a(hmg.b(hmlVarC));
                    hmwVar = (hmw) hmlVarC;
                    hxi hxiVarAk = hmwVar.ak();
                    ics icsVarB = icj.b(hmlVarC, icsVarA);
                    int i7 = i3;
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
                    dtfn.a(inzVar2, str2, edf.a.a(egq.c(ics.e, f2), ibw.e), j3, hmlVarC, ((i7 >> 3) & 14) | ((i7 >> 12) & 112) | ((i7 << 3) & 7168), 0);
                    hmlVarC.n();
                }
                final ics icsVar3 = icsVar2;
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dkpk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            long j4 = j;
                            inz inzVar3 = inzVar;
                            long j5 = j2;
                            ics icsVar4 = icsVar3;
                            float f3 = f2;
                            dkqr.b(j4, inzVar3, j5, icsVar4, f3, str, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 24576;
            f2 = f;
            if ((196608 & i) == 0) {
            }
            if ((74899 & i3) == 74898) {
                if (i6 != 0) {
                }
                if (i4 != 0) {
                }
                ics icsVarA2 = dkl.a(egq.c(icsVar2, 1.0f), j, ikj.a);
                ixm ixmVarA2 = ecz.a(ibw.a, false);
                iA = dkpj.a(hmg.b(hmlVarC));
                hmwVar = (hmw) hmlVarC;
                hxi hxiVarAk2 = hmwVar.ak();
                ics icsVarB2 = icj.b(hmlVarC, icsVarA2);
                int i72 = i3;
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
                    dtfn.a(inzVar2, str2, edf.a.a(egq.c(ics.e, f2), ibw.e), j3, hmlVarC, ((i72 >> 3) & 14) | ((i72 >> 12) & 112) | ((i72 << 3) & 7168), 0);
                    hmlVarC.n();
                }
            }
            final ics icsVar32 = icsVar2;
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 16;
        if (i4 != 0) {
        }
        f2 = f;
        if ((196608 & i) == 0) {
        }
        if ((74899 & i3) == 74898) {
        }
        final ics icsVar322 = icsVar2;
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final dkpg dkpgVar, final String str, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1765858913);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkpgVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(str) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            edj.a(dihi.a(dkl.a(egq.c(ics.e, 1.0f), glz.a(hmlVarC).v, ikj.a), str, true), null, hxe.d(-852696331, new dkqg(dkpgVar), hmlVarC), hmlVarC, 3072, 6);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkpg dkpgVar2 = dkpgVar;
                    int i4 = i;
                    dkqr.c(dkpgVar2, str, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(final ede edeVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-391905410);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            dtfn.a(djrs.b(djrr.ey, hmlVarC), null, egq.k(edeVar.a(ics.e, ibw.i), 32.0f), ije.h, hmlVarC, 3120, 0);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    dkqr.d(edeVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final String str, ics icsVar, hml hmlVar, final int i) {
        int i2;
        final ics icsVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1002910246);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(str) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
            icsVar2 = icsVar;
        } else {
            icsVar2 = icsVar;
            dkrg.d(icsVar2, 0, hxe.d(-979996536, new dkqc(str), hmlVarC), hmlVarC, ((i2 >> 3) & 14) | 384, 2);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    String str2 = str;
                    int i4 = i;
                    dkqr.e(str2, icsVar2, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(final dkri dkriVar, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(990627936);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkriVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            dkrg.e(hxe.d(710069666, new dkqd(dkriVar), hmlVarC), hxe.d(959348067, new dkqe(dkriVar), hmlVarC), dkriVar.a(), t(dihi.a(icsVar, dkriVar.b(), true), dkriVar.d()), dkriVar.f(), hmlVarC, 54);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkri dkriVar2 = dkriVar;
                    int i4 = i;
                    dkqr.f(dkriVar2, icsVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void g(final ics icsVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(680419222);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ecz.b(ecs.a(egq.d(icsVar, 1.0f), 1.0f, false), hmlVarC, 0);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    dkqr.g(icsVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void h(final dkri dkriVar, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(570368049);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkriVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else if (dkriVar.e() == 2) {
            hmlVarC.v(-1632113885);
            e(dkriVar.b(), icsVar, hmlVarC, i2 & 112);
            ((hmw) hmlVarC).ab();
        } else if (dkriVar.e() == 3) {
            hmlVarC.v(-1632110138);
            i(dkriVar.b(), icsVar, hmlVarC, i2 & 112);
            ((hmw) hmlVarC).ab();
        } else if (dkriVar.e() == 4) {
            hmlVarC.v(-1632106364);
            k(dkriVar.b(), icsVar, hmlVarC, i2 & 112);
            ((hmw) hmlVarC).ab();
        } else if (dkriVar.c().isEmpty()) {
            hmlVarC.v(-1632097176);
            g(icsVar, hmlVarC, (i2 >> 3) & 14);
            ((hmw) hmlVarC).ab();
        } else if (dkriVar.c().size() == 1) {
            hmlVarC.v(-1632095199);
            o((dkpi) fcva.N(dkriVar.c()), dkriVar.b(), icsVar, dkriVar.f(), dkriVar.d(), hmlVarC, (i2 << 3) & 896, 0);
            ((hmw) hmlVarC).ab();
        } else {
            int i4 = i2 & 126;
            if (dkriVar.c().size() == 2) {
                hmlVarC.v(-1632089777);
                f(dkriVar, icsVar, hmlVarC, i4);
                ((hmw) hmlVarC).ab();
            } else if (dkriVar.c().size() == 3) {
                hmlVarC.v(-1632087889);
                l(dkriVar, icsVar, hmlVarC, i4);
                ((hmw) hmlVarC).ab();
            } else {
                hmlVarC.v(-1632086515);
                j(dkriVar, icsVar, hmlVarC, i4);
                ((hmw) hmlVarC).ab();
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkri dkriVar2 = dkriVar;
                    int i5 = i;
                    dkqr.h(dkriVar2, icsVar, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void i(final String str, ics icsVar, hml hmlVar, final int i) {
        int i2;
        final ics icsVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(569573623);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(str) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
            icsVar2 = icsVar;
        } else {
            icsVar2 = icsVar;
            dkrg.d(icsVar2, 0, hxe.d(292108169, new dkqh(str), hmlVarC), hmlVarC, ((i2 >> 3) & 14) | 384, 2);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkps
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    String str2 = str;
                    int i4 = i;
                    dkqr.i(str2, icsVar2, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void j(final dkri dkriVar, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(714597162);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkriVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            dkrg.f(hxe.d(-1174718878, new dkqi(dkriVar), hmlVarC), hxe.d(1306455715, new dkqj(dkriVar), hmlVarC), hxe.d(-507336988, new dkqk(dkriVar), hmlVarC), hxe.d(1973837605, new dkql(dkriVar), hmlVarC), dkriVar.a(), t(dihi.a(icsVar, dkriVar.b(), true), dkriVar.d()), dkriVar.f(), hmlVarC, 3510);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkri dkriVar2 = dkriVar;
                    int i4 = i;
                    dkqr.j(dkriVar2, icsVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void k(final String str, ics icsVar, hml hmlVar, final int i) {
        int i2;
        final ics icsVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(293101295);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(str) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
            icsVar2 = icsVar;
        } else {
            icsVar2 = icsVar;
            dkrg.d(icsVar2, 0, hxe.d(1003426305, new dkqm(str), hmlVarC), hmlVarC, ((i2 >> 3) & 14) | 384, 2);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    String str2 = str;
                    int i4 = i;
                    dkqr.k(str2, icsVar2, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void l(final dkri dkriVar, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1386781427);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkriVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            dkrg.g(hxe.d(130926850, new dkqo(dkriVar), hmlVarC), hxe.d(380205251, new dkqp(dkriVar), hmlVarC), hxe.d(629483652, new dkqq(dkriVar), hmlVarC), dkriVar.a(), t(dihi.a(icsVar, dkriVar.b(), true), dkriVar.d()), dkriVar.f(), hmlVarC, 438);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkri dkriVar2 = dkriVar;
                    int i4 = i;
                    dkqr.l(dkriVar2, icsVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void n(final ede edeVar, final int i, hml hmlVar, final int i2) {
        int i3;
        int i4 = i2 & 6;
        hml hmlVarC = hmlVar.c(-5691831);
        if (i4 == 0) {
            i3 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != hmlVarC.B(i + (-1)) ? 16 : 32;
        }
        if ((i3 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else if (i == 2) {
            d(edeVar, hmlVarC, i3 & 14);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkqa
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ede edeVar2 = edeVar;
                    int i5 = i2;
                    dkqr.n(edeVar2, i, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(final dkpi dkpiVar, final String str, ics icsVar, int i, fdae fdaeVar, hml hmlVar, final int i2, final int i3) {
        int i4;
        ics icsVar2;
        int i5;
        int i6;
        int i7;
        int i8;
        fdae fdaeVar2;
        int iA;
        hmw hmwVar;
        fdat fdatVar;
        final ics icsVar3;
        final int i9;
        hpx hpxVarL;
        dkpiVar.getClass();
        hml hmlVarC = hmlVar.c(-1388305716);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.D(dkpiVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.D(str) ? 16 : 32;
        }
        int i10 = i3 & 4;
        if (i10 != 0) {
            i4 |= 384;
        } else {
            if ((i2 & 384) == 0) {
                icsVar2 = icsVar;
                i4 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i2 & 3072) == 0) {
                    if (i == 0) {
                        i6 = -1;
                        i7 = 0;
                    } else {
                        i6 = i - 1;
                        i7 = i;
                    }
                    i4 |= true != hmlVarC.B(i6) ? 1024 : 2048;
                }
                i8 = i3 & 16;
                if (i8 == 0) {
                    if ((i2 & 24576) == 0) {
                        fdaeVar2 = fdaeVar;
                        i4 |= true != hmlVarC.F(fdaeVar2) ? 8192 : 16384;
                    }
                    if ((i4 & 9363) == 9362 || !hmlVarC.I()) {
                        ics icsVar4 = i10 == 0 ? ics.e : icsVar2;
                        int i11 = i5 == 0 ? 1 : i7;
                        if (i8 != 0) {
                            fdaeVar2 = null;
                        }
                        ixm ixmVarA = ecz.a(ibw.a, false);
                        iA = dkpj.a(hmg.b(hmlVarC));
                        hmwVar = (hmw) hmlVarC;
                        hxi hxiVarAk = hmwVar.ak();
                        ics icsVarB = icj.b(hmlVarC, icsVar4);
                        fdae fdaeVar3 = jbb.a;
                        hmlVarC.x();
                        if (hmwVar.z) {
                            hmlVarC.z();
                        } else {
                            hmlVarC.j(fdaeVar3);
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
                        edf edfVar = edf.a;
                        ics icsVarT = t(ics.e, fdaeVar2);
                        Boolean boolA = dkpiVar.a();
                        dkrg.d(icsVarT, !fdbq.f(boolA, true) ? 1 : fdbq.f(boolA, false) ? 2 : i11, hxe.d(-1410643148, new dkqn(dkpiVar, str), hmlVarC), hmlVarC, 384, 0);
                        n(edfVar, dkpiVar.b(), hmlVarC, 6);
                        hmlVarC.n();
                        icsVar3 = icsVar4;
                        i9 = i11;
                    } else {
                        hmlVarC.s();
                        icsVar3 = icsVar2;
                        i9 = i7;
                    }
                    final fdae fdaeVar4 = fdaeVar2;
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new fdat() { // from class: dkqb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj, Object obj2) {
                                ((Integer) obj2).intValue();
                                dkpi dkpiVar2 = dkpiVar;
                                String str2 = str;
                                ics icsVar5 = icsVar3;
                                int i12 = i9;
                                dkqr.o(dkpiVar2, str2, icsVar5, i12, fdaeVar4, (hml) obj, hpy.a(i2 | 1), i3);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i4 |= 24576;
                fdaeVar2 = fdaeVar;
                if ((i4 & 9363) == 9362) {
                    if (i10 == 0) {
                    }
                    if (i5 == 0) {
                    }
                    if (i8 != 0) {
                    }
                    ixm ixmVarA2 = ecz.a(ibw.a, false);
                    iA = dkpj.a(hmg.b(hmlVarC));
                    hmwVar = (hmw) hmlVarC;
                    hxi hxiVarAk2 = hmwVar.ak();
                    ics icsVarB2 = icj.b(hmlVarC, icsVar4);
                    fdae fdaeVar32 = jbb.a;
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
                        edf edfVar2 = edf.a;
                        ics icsVarT2 = t(ics.e, fdaeVar2);
                        Boolean boolA2 = dkpiVar.a();
                        dkrg.d(icsVarT2, !fdbq.f(boolA2, true) ? 1 : fdbq.f(boolA2, false) ? 2 : i11, hxe.d(-1410643148, new dkqn(dkpiVar, str), hmlVarC), hmlVarC, 384, 0);
                        n(edfVar2, dkpiVar.b(), hmlVarC, 6);
                        hmlVarC.n();
                        icsVar3 = icsVar4;
                        i9 = i11;
                    }
                }
                final fdae fdaeVar42 = fdaeVar2;
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                }
            }
            i7 = i;
            i8 = i3 & 16;
            if (i8 == 0) {
            }
            fdaeVar2 = fdaeVar;
            if ((i4 & 9363) == 9362) {
            }
            final fdae fdaeVar422 = fdaeVar2;
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        i7 = i;
        i8 = i3 & 16;
        if (i8 == 0) {
        }
        fdaeVar2 = fdaeVar;
        if ((i4 & 9363) == 9362) {
        }
        final fdae fdaeVar4222 = fdaeVar2;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void p(final dkpf dkpfVar, final String str, ics icsVar, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        final ics icsVar2;
        hml hmlVarC = hmlVar.c(-974161208);
        if ((i & 6) == 0) {
            i2 = i | (true != hmlVarC.D(dkpfVar) ? 2 : 4);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(str) ? 16 : 32;
        }
        int i3 = i2 | 384;
        if ((i3 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
            hmlVar2 = hmlVarC;
            icsVar2 = icsVar;
        } else {
            ico icoVar = ics.e;
            hmlVar2 = hmlVarC;
            djrv.a(dkpfVar.a, str, egq.c(icoVar, 1.0f), dkpfVar.d, null, null, iuz.a, null, 0.0f, null, null, null, "GlideMonogram", dkpfVar.c, null, null, hmlVar2, (i3 & 112) | 12582912, 196608, 425840);
            icsVar2 = icoVar;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkpf dkpfVar2 = dkpfVar;
                    String str2 = str;
                    int i4 = i;
                    dkqr.p(dkpfVar2, str2, icsVar2, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void q(final dkpe dkpeVar, final String str, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        hml hmlVarC = hmlVar.c(1710651399);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.D(dkpeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(str) ? 16 : 32;
        }
        if (((i2 | 384) & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            icsVar = ics.e;
            edj.a(dihi.a(dkl.a(egq.c(icsVar, 1.0f), ijg.c(((Number) dkpeVar.a.a(hmlVarC, 0)).intValue()), ikj.a), str, true), null, hxe.d(1175487325, new dkqf(dkpeVar), hmlVarC), hmlVarC, 3072, 6);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkpe dkpeVar2 = dkpeVar;
                    String str2 = str;
                    int i3 = i;
                    dkqr.q(dkpeVar2, str2, icsVar, (hml) obj, hpy.a(i3 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void r(final dkpd dkpdVar, final String str, hml hmlVar, final int i) {
        int i2;
        hml hmlVarC = hmlVar.c(-9502403);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.D(dkpdVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(str) ? 16 : 32;
        }
        if (((i2 | 384) & 147) != 146 || !hmlVarC.I()) {
            egq.c(ics.e, 1.0f);
            throw null;
        }
        hmlVarC.s();
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkpd dkpdVar2 = dkpdVar;
                    int i3 = i;
                    dkqr.r(dkpdVar2, str, (hml) obj, hpy.a(i3 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void s(final dkph dkphVar, final String str, ics icsVar, hml hmlVar, final int i) {
        int i2;
        final ics icsVar2;
        hml hmlVarC = hmlVar.c(-1057156266);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.D(dkphVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(str) ? 16 : 32;
        }
        int i3 = i2 | 384;
        if ((i3 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
            icsVar2 = icsVar;
        } else {
            icsVar2 = ics.e;
            b(ijg.c(((Number) dkphVar.a.a(hmlVarC, 0)).intValue()), djrs.b(djrr.B, hmlVarC), glz.a(hmlVarC).v, icsVar2, 1.0f, str, hmlVarC, ((i3 << 3) & 7168) | 24576 | ((i3 << 12) & 458752), 0);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkpz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkph dkphVar2 = dkphVar;
                    String str2 = str;
                    int i4 = i;
                    dkqr.s(dkphVar2, str2, icsVar2, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final ics t(ics icsVar, fdae fdaeVar) {
        ics icsVarE;
        return (fdaeVar == null || (icsVarE = dli.e(icsVar, false, null, fdaeVar, 15)) == null) ? icsVar : icsVarE;
    }
}
