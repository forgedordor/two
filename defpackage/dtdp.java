package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtdp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:139:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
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
    public static final void a(final boolean z, final fdap fdapVar, ics icsVar, boolean z2, gbn gbnVar, ebk ebkVar, hml hmlVar, final int i, final int i2) {
        boolean z3;
        int i3;
        fdap fdapVar2;
        ics icsVar2;
        int i4;
        final gbn gbnVar2;
        int i5;
        ebk ebkVar2;
        int i6;
        boolean z4;
        ics icsVar3;
        gbn gbnVar3;
        ics icsVar4;
        ebk ebkVar3;
        gbn gbnVar4;
        boolean z5;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        final ics icsVar5;
        final boolean z6;
        final ebk ebkVar4;
        hpx hpxVarL;
        int i7 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1240960925);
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
            fdapVar2 = fdapVar;
        } else {
            fdapVar2 = fdapVar;
            if ((i & 48) == 0) {
                i3 |= true != hmlVarC.F(fdapVar2) ? 16 : 32;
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
                    gbnVar2 = gbnVar;
                    if (hmlVarC.D(gbnVar2)) {
                        i9 = 16384;
                    }
                } else {
                    gbnVar2 = gbnVar;
                }
                i3 |= i9;
            } else {
                gbnVar2 = gbnVar;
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
                            hmlVarC.v(840789202);
                            float f = dtir.a;
                            long jC = dtdu.c(dtir.c, hmlVarC);
                            long jC2 = dtdu.c(dtir.g, hmlVarC);
                            long jC3 = dtdu.c(dtir.e, hmlVarC);
                            z4 = z8;
                            long jC4 = dtdu.c(dtir.d, hmlVarC);
                            long jF = ijg.f(ije.d(jC4), ije.c(jC4), ije.b(jC4), dtir.a, ije.f(jC4));
                            long jC5 = dtdu.c(dtir.f, hmlVarC);
                            long jF2 = ijg.f(ije.d(jC5), ije.c(jC5), ije.b(jC5), dtir.b, ije.f(jC5));
                            gda gdaVarA = glz.a(hmlVarC);
                            gbn gbnVar5 = gdaVarA.S;
                            if (gbnVar5 == null) {
                                float f2 = hlj.a;
                                long jF3 = gdd.f(gdaVarA, hlj.d);
                                long j8 = ije.g;
                                int i11 = hlj.b;
                                long jF4 = gdd.f(gdaVarA, i11);
                                j = jF2;
                                int i12 = hlj.c;
                                icsVar3 = icsVar6;
                                j2 = jC;
                                long jF5 = gdd.f(gdaVarA, i12);
                                long jF6 = ijg.f(ije.d(jF5), ije.c(jF5), ije.b(jF5), 0.38f, ije.f(jF5));
                                long jF7 = gdd.f(gdaVarA, i12);
                                long jF8 = ijg.f(ije.d(jF7), ije.c(jF7), ije.b(jF7), 0.38f, ije.f(jF7));
                                long jF9 = gdd.f(gdaVarA, i11);
                                long jF10 = gdd.f(gdaVarA, hlj.f);
                                long jF11 = gdd.f(gdaVarA, i12);
                                long jF12 = ijg.f(ije.d(jF11), ije.c(jF11), ije.b(jF11), 0.38f, ije.f(jF11));
                                long jF13 = gdd.f(gdaVarA, hlj.e);
                                long jF14 = ijg.f(ije.d(jF13), ije.c(jF13), ije.b(jF13), 0.38f, ije.f(jF13));
                                long jF15 = gdd.f(gdaVarA, i12);
                                gbnVar5 = new gbn(jF3, j8, jF4, j8, jF6, j8, jF8, jF9, jF10, jF12, jF14, ijg.f(ije.d(jF15), ije.c(jF15), ije.b(jF15), 0.38f, ije.f(jF15)));
                                gdaVarA.S = gbnVar5;
                            } else {
                                j = jF2;
                                icsVar3 = icsVar6;
                                j2 = jC;
                            }
                            long j9 = ije.g;
                            if (jC3 != 16) {
                                j4 = jC3;
                                j3 = 16;
                            } else {
                                j3 = 16;
                                j4 = gbnVar5.a;
                            }
                            if (j9 != j3) {
                                j5 = j9;
                            } else {
                                j5 = gbnVar5.b;
                                j9 = j3;
                            }
                            if (j2 != j3) {
                                j6 = j2;
                            } else {
                                j6 = gbnVar5.c;
                                j2 = j3;
                            }
                            long j10 = j9 != j3 ? j9 : gbnVar5.d;
                            if (jF != j3) {
                                j7 = jF;
                            } else {
                                j7 = gbnVar5.e;
                                jF = j3;
                            }
                            if (j9 == j3) {
                                j9 = gbnVar5.f;
                            }
                            long j11 = j9;
                            long j12 = jF != j3 ? jF : gbnVar5.g;
                            long j13 = j2 != j3 ? j2 : gbnVar5.h;
                            if (jC2 == j3) {
                                jC2 = gbnVar5.i;
                            }
                            gbnVar3 = new gbn(j4, j5, j6, j10, j7, j11, j12, j13, jC2, jF != j3 ? jF : gbnVar5.j, j != j3 ? j : gbnVar5.k, jF != j3 ? jF : gbnVar5.l);
                            ((hmw) hmlVarC).ab();
                            i3 = i10;
                        } else {
                            z4 = z8;
                            icsVar3 = icsVar6;
                            gbnVar3 = gbnVar2;
                        }
                        if (i5 == 0) {
                            z5 = z4;
                            icsVar4 = icsVar3;
                            ebkVar3 = null;
                            gbnVar4 = gbnVar3;
                        } else {
                            icsVar4 = icsVar3;
                            ebkVar3 = ebkVar2;
                            gbnVar4 = gbnVar3;
                            z5 = z4;
                        }
                    } else {
                        hmlVarC.s();
                        if (i6 != 0) {
                            i3 &= -57345;
                        }
                        icsVar4 = icsVar2;
                        gbnVar4 = gbnVar2;
                        ebkVar3 = ebkVar2;
                        z5 = z2;
                    }
                    hmlVarC.l();
                    gbv.b(z3, fdapVar2, icsVar4, z5, gbnVar4, ebkVar3, hmlVarC, i3 & 524286);
                    icsVar5 = icsVar4;
                    z6 = z5;
                    gbnVar2 = gbnVar4;
                    ebkVar4 = ebkVar3;
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dtdo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            boolean z9 = z;
                            fdap fdapVar3 = fdapVar;
                            ics icsVar7 = icsVar5;
                            boolean z10 = z6;
                            gbn gbnVar6 = gbnVar2;
                            dtdp.a(z9, fdapVar3, icsVar7, z10, gbnVar6, ebkVar4, (hml) obj, hpy.a(i | 1), i2);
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
                    gbv.b(z3, fdapVar2, icsVar4, z5, gbnVar4, ebkVar3, hmlVarC, i3 & 524286);
                    icsVar5 = icsVar4;
                    z6 = z5;
                    gbnVar2 = gbnVar4;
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
