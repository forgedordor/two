package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dleh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dldx dldxVar, ics icsVar, dpn dpnVar, boolean z, fdat fdatVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        dpn dpnVarA;
        int i4;
        int i5;
        fdat fdatVar2;
        int i6;
        final boolean z2;
        int i7;
        int i8;
        final ics icsVar3;
        final dpn dpnVar2;
        final fdat fdatVar3;
        hpx hpxVarL;
        boolean z3 = z;
        int i9 = i2 & 1;
        hml hmlVarC = hmlVar.c(1870578178);
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dldxVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i & 384) != 0) {
                int i11 = 128;
                if ((i2 & 4) == 0) {
                    dpnVarA = dpnVar;
                    if (hmlVarC.D(dpnVarA)) {
                        i11 = 256;
                    }
                } else {
                    dpnVarA = dpnVar;
                }
                i3 |= i11;
            } else {
                dpnVarA = dpnVar;
            }
            i4 = i2 & 8;
            boolean z4 = i4 != 0;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= true != hmlVarC.E(z3) ? 1024 : 2048;
            }
            i5 = i2 & 16;
            if (i5 != 0) {
                if ((i & 24576) == 0) {
                    fdatVar2 = fdatVar;
                    i3 |= true != hmlVarC.F(fdatVar2) ? 8192 : 16384;
                }
                if ((i3 & 9363) == 9362 && hmlVarC.I()) {
                    hmlVarC.s();
                    icsVar3 = icsVar2;
                    dpnVar2 = dpnVarA;
                } else {
                    i6 = i2 & 4;
                    hmlVarC.t();
                    if ((i & 1) != 0 || hmlVarC.G()) {
                        ics icsVar4 = i10 == 0 ? ics.e : icsVar2;
                        if (i6 != 0) {
                            i3 &= -897;
                            dpnVarA = dpc.a(0, hmlVarC, 0, 1);
                        }
                        boolean z5 = z3 & z4;
                        if (i5 == 0) {
                            z2 = z5;
                            i7 = i3;
                            icsVar3 = icsVar4;
                            fdatVar3 = dlcx.a;
                        } else {
                            z2 = z5;
                            i7 = i3;
                            i8 = 2;
                            icsVar3 = icsVar4;
                            dpnVar2 = dpnVarA;
                            fdatVar3 = fdatVar2;
                            hmlVarC.l();
                            hmlVarC.v(-1965659499);
                            if ((dldxVar == null ? dldxVar.b : null) != null) {
                                b(dldxVar, icsVar3, dpnVar2, hmlVarC, i7 & 1022);
                                ((hmw) hmlVarC).ab();
                                hpx hpxVarL2 = hmlVarC.L();
                                if (hpxVarL2 != null) {
                                    hpxVarL2.d = new fdat() { // from class: dldz
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdat
                                        public final Object a(Object obj, Object obj2) {
                                            ((Integer) obj2).intValue();
                                            dldx dldxVar2 = dldxVar;
                                            ics icsVar5 = icsVar3;
                                            dpn dpnVar3 = dpnVar2;
                                            boolean z6 = z2;
                                            dleh.a(dldxVar2, icsVar5, dpnVar3, z6, fdatVar3, (hml) obj, hpy.a(i | 1), i2);
                                            return fctx.a;
                                        }
                                    };
                                    return;
                                }
                                return;
                            }
                            z3 = z2;
                            fdatVar2 = fdatVar3;
                            ((hmw) hmlVarC).ab();
                            diig.a(new dlct(dldxVar.a, z3), dldxVar.b, dae.k(dea.c(350, 0, new den(0.2f, 0.0f, 0.0f, 1.0f), i8), null, 10), dae.q(new dia(250, 150, new den(0.2f, 0.0f, 0.0f, 1.0f)), null, 10), null, hxe.d(872364696, new dleg(icsVar3, dpnVar2, fdatVar2, dldxVar), hmlVarC), hmlVarC, 196992, 16);
                        }
                    } else {
                        hmlVarC.s();
                        if (i6 != 0) {
                            i3 &= -897;
                        }
                        z2 = z3;
                        i7 = i3;
                        icsVar3 = icsVar2;
                        fdatVar3 = fdatVar2;
                    }
                    i8 = 2;
                    dpnVar2 = dpnVarA;
                    hmlVarC.l();
                    hmlVarC.v(-1965659499);
                    if ((dldxVar == null ? dldxVar.b : null) != null) {
                    }
                }
                final boolean z6 = z3;
                final fdat fdatVar4 = fdatVar2;
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dlea
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            dldx dldxVar2 = dldxVar;
                            ics icsVar5 = icsVar3;
                            dpn dpnVar3 = dpnVar2;
                            boolean z7 = z6;
                            dleh.a(dldxVar2, icsVar5, dpnVar3, z7, fdatVar4, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 24576;
            fdatVar2 = fdatVar;
            if ((i3 & 9363) == 9362) {
                i6 = i2 & 4;
                hmlVarC.t();
                if ((i & 1) != 0) {
                    if (i10 == 0) {
                    }
                    if (i6 != 0) {
                    }
                    boolean z52 = z3 & z4;
                    if (i5 == 0) {
                    }
                }
            }
            final boolean z62 = z3;
            final fdat fdatVar42 = fdatVar2;
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        if ((i & 384) != 0) {
        }
        i4 = i2 & 8;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        fdatVar2 = fdatVar;
        if ((i3 & 9363) == 9362) {
        }
        final boolean z622 = z3;
        final fdat fdatVar422 = fdatVar2;
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final dldx dldxVar, final ics icsVar, final dpn dpnVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(2136604572);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dldxVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(dpnVar) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            diig.a(dldxVar != null ? dldxVar.a : null, dldxVar != null ? dldxVar.b : null, dae.k(dea.c(350, 0, new den(0.2f, 0.0f, 0.0f, 1.0f), 2), null, 10), dae.q(new dia(250, 150, new den(0.2f, 0.0f, 0.0f, 1.0f)), null, 10), null, hxe.d(1373340897, new dled(icsVar, dpnVar, dldxVar), hmlVarC), hmlVarC, 196992, 16);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dldy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dldx dldxVar2 = dldxVar;
                    ics icsVar2 = icsVar;
                    int i4 = i;
                    dleh.b(dldxVar2, icsVar2, dpnVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
