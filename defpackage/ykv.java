package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ykv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dkgq dkgqVar, final eve eveVar, evxl evxlVar, dkgv dkgvVar, Object obj, hml hmlVar, final int i, final int i2) {
        int i3;
        evxl evxlVar2;
        int i4;
        int i5;
        Object obj2;
        Object obj3;
        dkgv dkgvVar2;
        final dkgv dkgvVar3;
        hml hmlVar2;
        final Object obj4;
        final evxl evxlVar3;
        hpx hpxVarL;
        int i6 = i2 & 1;
        hml hmlVarC = hmlVar.c(-928205736);
        if (i6 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dkgqVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.D(eveVar) ? 16 : 32;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                evxlVar2 = evxlVar;
                i3 |= true != hmlVarC.D(evxlVar2) ? 128 : 256;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= true != hmlVarC.B(dkgvVar == null ? -1 : dkgvVar.ordinal()) ? 1024 : 2048;
            }
            i5 = i2 & 16;
            if (i5 != 0) {
                if ((i & 24576) == 0) {
                    obj2 = obj;
                    i3 |= true != hmlVarC.F(obj2) ? 8192 : 16384;
                }
                if ((i3 & 9363) == 9362 && hmlVarC.I()) {
                    hmlVarC.s();
                    dkgvVar3 = dkgvVar;
                    hmlVar2 = hmlVarC;
                    evxlVar3 = evxlVar2;
                    obj4 = obj2;
                } else {
                    evxl evxlVar4 = i7 == 0 ? null : evxlVar2;
                    dkgv dkgvVar4 = i4 == 0 ? dkgv.c : dkgvVar;
                    Object obj5 = i5 == 0 ? fctx.a : obj2;
                    if (!(dkgqVar instanceof dlhm)) {
                        int i8 = (i3 << 3) & 896;
                        hmlVarC.v(1347494689);
                        dlhh.b(evxlVar4 != null ? dlhm.l((dlhm) dkgqVar, null, null, null, null, evxlVar4, false, false, 4161535) : (dlhm) dkgqVar, null, eveVar, hxe.d(-2045016647, new yku(dkgqVar, eveVar), hmlVarC), hmlVarC, i8 | 3072, 2);
                        hmlVarC = hmlVarC;
                        ((hmw) hmlVarC).ab();
                    } else if (dkgqVar instanceof djpa) {
                        int i9 = (i3 << 3) & 896;
                        hmlVarC.v(1347500137);
                        djpa djpaVarL = (djpa) dkgqVar;
                        if (evxlVar4 != null) {
                            djpaVarL = djpa.l(djpaVarL, evxlVar4, false, false, 524283);
                        }
                        djow.b(djpaVarL, null, eveVar, hmlVarC, i9, 2);
                        ((hmw) hmlVarC).ab();
                    } else if (dkgqVar instanceof djtg) {
                        hmlVarC.v(1347503760);
                        djto.e((djtg) dkgqVar, obj5, eveVar, hmlVarC, ((i3 >> 9) & 112) | 3072 | ((i3 << 3) & 896));
                        ((hmw) hmlVarC).ab();
                    } else if (dkgqVar instanceof zij) {
                        hmlVarC.v(1347506485);
                        zgx.a((zij) dkgqVar, eveVar, obj5, hmlVarC, ((i3 >> 6) & 896) | (i3 & 112));
                        ((hmw) hmlVarC).ab();
                    } else if (dkgqVar instanceof diot) {
                        hmlVarC.v(1347508737);
                        dioo.a((diot) dkgqVar, egq.d(ics.e, 1.0f), eveVar, hmlVarC, ((i3 << 3) & 896) | 48, 0);
                        ((hmw) hmlVarC).ab();
                    } else if (dkgqVar instanceof ypn) {
                        hmlVarC.v(1347512155);
                        ypn ypnVar = (ypn) dkgqVar;
                        ypi.f(ypnVar, eveVar, ypnVar.i, hmlVarC, i3 & 112);
                        ((hmw) hmlVarC).ab();
                    } else if (dkgqVar instanceof dksx) {
                        hmlVarC.v(1347515243);
                        dksp.c((dksx) dkgqVar, null, hmlVarC, 0);
                        ((hmw) hmlVarC).ab();
                    } else if (dkgqVar instanceof djrj) {
                        hmlVarC.v(1347516850);
                        djre.f((djrj) dkgqVar, eveVar, hmlVarC, i3 & 112);
                        ((hmw) hmlVarC).ab();
                    } else if (dkgqVar instanceof dkxv) {
                        hmlVarC.v(1347518538);
                        dkvo.q((dkxv) dkgqVar, egq.d(ics.e, 1.0f), false, hmlVarC, 48);
                        ((hmw) hmlVarC).ab();
                    } else if (dkgqVar instanceof dkur) {
                        hmlVarC.v(1347521198);
                        dkun.a((dkur) dkgqVar, null, null, false, hmlVarC, 0);
                        hmlVarC = hmlVarC;
                        ((hmw) hmlVarC).ab();
                        obj3 = obj5;
                        dkgvVar2 = dkgvVar4;
                        dkgvVar3 = dkgvVar2;
                        hmlVar2 = hmlVarC;
                        obj4 = obj3;
                        evxlVar3 = evxlVar4;
                    } else {
                        Object obj6 = obj5;
                        if (dkgqVar instanceof yrx) {
                            hmlVarC.v(1347523188);
                            obj3 = obj6;
                            dkgv dkgvVar5 = dkgvVar4;
                            c((yrx) dkgqVar, eveVar, evxlVar4, dkgvVar5, obj3, hmlVarC, i3 & 65520);
                            dkgvVar2 = dkgvVar5;
                            hmlVarC = hmlVarC;
                            ((hmw) hmlVarC).ab();
                        } else {
                            obj3 = obj6;
                            dkgvVar2 = dkgvVar4;
                            hmlVarC.v(-1176392502);
                            ((hmw) hmlVarC).ab();
                        }
                        dkgvVar3 = dkgvVar2;
                        hmlVar2 = hmlVarC;
                        obj4 = obj3;
                        evxlVar3 = evxlVar4;
                    }
                    obj3 = obj5;
                    dkgvVar2 = dkgvVar4;
                    dkgvVar3 = dkgvVar2;
                    hmlVar2 = hmlVarC;
                    obj4 = obj3;
                    evxlVar3 = evxlVar4;
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: ykr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj7, Object obj8) {
                            ((Integer) obj8).intValue();
                            dkgq dkgqVar2 = dkgqVar;
                            eve eveVar2 = eveVar;
                            evxl evxlVar5 = evxlVar3;
                            dkgv dkgvVar6 = dkgvVar3;
                            ykv.a(dkgqVar2, eveVar2, evxlVar5, dkgvVar6, obj4, (hml) obj7, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 24576;
            obj2 = obj;
            if ((i3 & 9363) == 9362) {
                if (i7 == 0) {
                }
                if (i4 == 0) {
                }
                if (i5 == 0) {
                }
                if (!(dkgqVar instanceof dlhm)) {
                }
                obj3 = obj5;
                dkgvVar2 = dkgvVar4;
                dkgvVar3 = dkgvVar2;
                hmlVar2 = hmlVarC;
                obj4 = obj3;
                evxlVar3 = evxlVar4;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        evxlVar2 = evxlVar;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        obj2 = obj;
        if ((i3 & 9363) == 9362) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final dlhu dlhuVar, eve eveVar, hml hmlVar, final int i) {
        int i2;
        final eve eveVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-2094734603);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(dlhuVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(eveVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
            eveVar2 = eveVar;
        } else if (dlhuVar instanceof djvm) {
            hmlVarC.v(1299713495);
            eveVar2 = eveVar;
            djvc.e((djvm) dlhuVar, null, eve.d(eveVar2, new evi(0.0f), new evi(0.0f), null, null, 12), hmlVarC, 0);
            ((hmw) hmlVarC).ab();
        } else {
            eveVar2 = eveVar;
            if (dlhuVar instanceof zgm) {
                hmlVarC.v(1299718581);
                zgk.a((zgm) dlhuVar, null, hmlVarC, 0);
                ((hmw) hmlVarC).ab();
            } else {
                hmlVarC.v(1636614059);
                ((hmw) hmlVarC).ab();
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: ykq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dlhu dlhuVar2 = dlhuVar;
                    int i4 = i;
                    ykv.b(dlhuVar2, eveVar2, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final yrx yrxVar, final eve eveVar, final evxl evxlVar, final dkgv dkgvVar, final Object obj, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1066737490);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(yrxVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(eveVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(evxlVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.B(dkgvVar.ordinal()) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.F(obj) ? 8192 : 16384;
        }
        int i4 = i2;
        if ((i4 & 9363) == 9362 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            dkgq dkgqVar = yrxVar.b;
            if (dkgqVar != null) {
                hmlVarC.v(713830501);
                dkgm.f(dkgvVar, null, hxe.d(-1661764345, new ykt(dkgqVar, eveVar, evxlVar, dkgvVar, obj, yrxVar), hmlVarC), hmlVarC, ((i4 >> 9) & 14) | 384);
                ((hmw) hmlVarC).ab();
            } else {
                hmlVarC.v(714033148);
                divm.a(yrxVar.a, null, eveVar, hmlVarC, (i4 << 3) & 896);
                ((hmw) hmlVarC).ab();
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: yks
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    yrx yrxVar2 = yrxVar;
                    eve eveVar2 = eveVar;
                    evxl evxlVar2 = evxlVar;
                    dkgv dkgvVar2 = dkgvVar;
                    ykv.c(yrxVar2, eveVar2, evxlVar2, dkgvVar2, obj, (hml) obj2, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
