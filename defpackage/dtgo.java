package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtgo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final boolean z, final fdae fdaeVar, ics icsVar, boolean z2, gqt gqtVar, ebk ebkVar, hml hmlVar, final int i, final int i2) {
        boolean z3;
        int i3;
        fdae fdaeVar2;
        ics icsVar2;
        int i4;
        final gqt gqtVar2;
        int i5;
        ebk ebkVar2;
        int i6;
        boolean z4;
        ics icsVar3;
        gqt gqtVar3;
        ebk ebkVar3;
        ics icsVar4;
        gqt gqtVar4;
        boolean z5;
        long j;
        final ics icsVar5;
        final boolean z6;
        final ebk ebkVar4;
        hpx hpxVarL;
        int i7 = i2 & 1;
        hml hmlVarC = hmlVar.c(528231714);
        if (i7 != 0) {
            i3 = i | 6;
            z3 = z;
        } else {
            z3 = z;
            if ((i & 6) == 0) {
                i3 = (true != hmlVarC.E(z3) ? 2 : 4) | i;
            } else {
                i3 = i;
            }
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i & 48) == 0) {
                i3 |= true != hmlVarC.F(fdaeVar2) ? 16 : 32;
            }
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            i4 = i2 & 8;
            boolean z7 = i4 != 0;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= true != hmlVarC.E(z2) ? 1024 : 2048;
            }
            if ((i & 24576) != 0) {
                int i9 = 8192;
                if ((i2 & 16) == 0) {
                    gqtVar2 = gqtVar;
                    if (hmlVarC.D(gqtVar2)) {
                        i9 = 16384;
                    }
                } else {
                    gqtVar2 = gqtVar;
                }
                i3 |= i9;
            } else {
                gqtVar2 = gqtVar;
            }
            i5 = i2 & 32;
            if (i5 != 0) {
                if ((196608 & i) == 0) {
                    ebkVar2 = ebkVar;
                    i3 |= true != hmlVarC.D(ebkVar2) ? 65536 : 131072;
                }
                if ((74899 & i3) == 74898 && hmlVarC.I()) {
                    hmlVarC.s();
                    icsVar5 = icsVar2;
                    ebkVar4 = ebkVar2;
                    z6 = z2;
                } else {
                    i6 = i2 & 16;
                    hmlVarC.t();
                    if ((i & 1) != 0 || hmlVarC.G()) {
                        ics icsVar6 = i8 == 0 ? ics.e : icsVar2;
                        boolean z8 = z2 | (true ^ z7);
                        if (i6 == 0) {
                            int i10 = i3 & (-57345);
                            hmlVarC.v(708255984);
                            long jC = dtdu.c(26, hmlVarC);
                            long jC2 = dtdu.c(19, hmlVarC);
                            long jC3 = dtdu.c(18, hmlVarC);
                            long jF = ijg.f(ije.d(jC3), ije.c(jC3), ije.b(jC3), 0.38f, ije.f(jC3));
                            z4 = z8;
                            long jC4 = dtdu.c(18, hmlVarC);
                            long jF2 = ijg.f(ije.d(jC4), ije.c(jC4), ije.b(jC4), 0.38f, ije.f(jC4));
                            gda gdaVarA = glz.a(hmlVarC);
                            gqt gqtVar5 = gdaVarA.aa;
                            if (gqtVar5 == null) {
                                long jF3 = gdd.f(gdaVarA, 26);
                                long jF4 = gdd.f(gdaVarA, 19);
                                j = jF2;
                                long jF5 = gdd.f(gdaVarA, 18);
                                icsVar3 = icsVar6;
                                long jF6 = ijg.f(ije.d(jF5), ije.c(jF5), ije.b(jF5), 0.38f, ije.f(jF5));
                                long jF7 = gdd.f(gdaVarA, 18);
                                gqtVar5 = new gqt(jF3, jF4, jF6, ijg.f(ije.d(jF7), ije.c(jF7), ije.b(jF7), 0.38f, ije.f(jF7)));
                                gdaVarA.aa = gqtVar5;
                            } else {
                                j = jF2;
                                icsVar3 = icsVar6;
                            }
                            if (jC == 16) {
                                jC = gqtVar5.a;
                            }
                            long j2 = jC;
                            if (jC2 == 16) {
                                jC2 = gqtVar5.b;
                            }
                            long j3 = jC2;
                            if (jF == 16) {
                                jF = gqtVar5.c;
                            }
                            gqtVar3 = new gqt(j2, j3, jF, j != 16 ? j : gqtVar5.d);
                            ((hmw) hmlVarC).ab();
                            i3 = i10;
                        } else {
                            z4 = z8;
                            icsVar3 = icsVar6;
                            gqtVar3 = gqtVar2;
                        }
                        if (i5 == 0) {
                            z5 = z4;
                            ebkVar3 = null;
                            icsVar4 = icsVar3;
                            gqtVar4 = gqtVar3;
                        } else {
                            ebkVar3 = ebkVar2;
                            icsVar4 = icsVar3;
                            gqtVar4 = gqtVar3;
                            z5 = z4;
                        }
                    } else {
                        hmlVarC.s();
                        if (i6 != 0) {
                            i3 &= -57345;
                        }
                        icsVar4 = icsVar2;
                        gqtVar4 = gqtVar2;
                        ebkVar3 = ebkVar2;
                        z5 = z2;
                    }
                    hmlVarC.l();
                    gqw.a(z3, fdaeVar2, icsVar4, z5, gqtVar4, ebkVar3, hmlVarC, i3 & 524286);
                    icsVar5 = icsVar4;
                    z6 = z5;
                    gqtVar2 = gqtVar4;
                    ebkVar4 = ebkVar3;
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dtgn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            boolean z9 = z;
                            fdae fdaeVar3 = fdaeVar;
                            ics icsVar7 = icsVar5;
                            boolean z10 = z6;
                            gqt gqtVar6 = gqtVar2;
                            dtgo.a(z9, fdaeVar3, icsVar7, z10, gqtVar6, ebkVar4, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 196608;
            ebkVar2 = ebkVar;
            if ((74899 & i3) == 74898) {
                i6 = i2 & 16;
                hmlVarC.t();
                if ((i & 1) != 0) {
                    if (i8 == 0) {
                    }
                    boolean z82 = z2 | (true ^ z7);
                    if (i6 == 0) {
                    }
                    if (i5 == 0) {
                    }
                    hmlVarC.l();
                    gqw.a(z3, fdaeVar2, icsVar4, z5, gqtVar4, ebkVar3, hmlVarC, i3 & 524286);
                    icsVar5 = icsVar4;
                    z6 = z5;
                    gqtVar2 = gqtVar4;
                    ebkVar4 = ebkVar3;
                }
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 8;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i & 24576) != 0) {
        }
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        ebkVar2 = ebkVar;
        if ((74899 & i3) == 74898) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }
}
