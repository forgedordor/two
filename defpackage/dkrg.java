package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkrg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final dkri dkriVar, ics icsVar, int i, boolean z, hml hmlVar, final int i2, final int i3) {
        int i4;
        ics icsVarA;
        final boolean z2;
        int i5 = i3 & 1;
        hml hmlVarC = hmlVar.c(92906746);
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.D(dkriVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.B(i) ? 128 : 256;
        }
        int i8 = i3 & 8;
        boolean z3 = i8 == 0;
        if (i8 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= true != hmlVarC.E(z) ? 1024 : 2048;
        }
        if ((i4 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
            z2 = z;
        } else {
            if (i6 != 0) {
                icsVar = ics.e;
            }
            if (i7 != 0) {
                i = 4;
            }
            boolean z4 = z3 & z;
            hmlVarC.v(-910923272);
            if (z4) {
                ico icoVar = ics.e;
                hmlVarC.v(1849434622);
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                if (objS == hmk.a) {
                    objS = new fdap() { // from class: dkqt
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            ikl iklVar = (ikl) obj;
                            iklVar.getClass();
                            iklVar.s(1);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                }
                hmwVar.ab();
                icsVarA = icsVar.a(ijn.a(icoVar, (fdap) objS));
            } else {
                icsVarA = icsVar;
            }
            ((hmw) hmlVarC).ab();
            djus.a(icsVarA, hxe.d(534478007, new dkrf(dkriVar, i, z4), hmlVarC), hmlVarC, 432);
            z2 = z4;
        }
        final int i9 = i;
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            final ics icsVar2 = icsVar;
            hpxVarL.d = new fdat() { // from class: dkqu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkri dkriVar2 = dkriVar;
                    ics icsVar3 = icsVar2;
                    int i10 = i9;
                    dkrg.a(dkriVar2, icsVar3, i10, z2, (hml) obj, hpy.a(i2 | 1), i3);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final boolean z, final fdau fdauVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1801762240);
        if (i3 == 0) {
            i2 = (true != hmlVarC.E(z) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdauVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            edj.a(null, null, hxe.d(-1207309014, new dkrc(z, fdauVar), hmlVarC), hmlVarC, 3072, 7);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkqv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    boolean z2 = z;
                    int i4 = i;
                    dkrg.b(z2, fdauVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(ics icsVar, int i, final fdau fdauVar, hml hmlVar, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        final int i7;
        fdauVar.getClass();
        int i8 = i3 & 1;
        hml hmlVarC = hmlVar.c(523461458);
        if (i8 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            if (i == 0) {
                i6 = -1;
                i5 = 0;
            } else {
                i5 = i;
                i6 = i - 1;
            }
            i4 |= true != hmlVarC.B(i6) ? 16 : 32;
            i = i5;
        }
        if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.F(fdauVar) ? 128 : 256;
        }
        if ((i4 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
            i7 = i;
        } else {
            if (i8 != 0) {
                icsVar = ics.e;
            }
            i7 = i9 == 0 ? i : 1;
            hmlVarC.v(-1518019052);
            ics icsVarA = iex.a(ecs.a(egq.z(icsVar, null, 3), 1.0f, false), i(i7));
            ixm ixmVarA = ecz.a(ibw.a, false);
            int iA = dkqs.a(hmg.b(hmlVarC));
            hmw hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarA);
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
            fdauVar.a(edf.a, hmlVarC, Integer.valueOf((((((i4 & 1022) << 3) & 7168) >> 6) & 112) | 6));
            hmlVarC.n();
            hmwVar.ab();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            final ics icsVar2 = icsVar;
            hpxVarL.d = new fdat() { // from class: dkqx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ics icsVar3 = icsVar2;
                    int i10 = i7;
                    dkrg.d(icsVar3, i10, fdauVar, (hml) obj, hpy.a(i2 | 1), i3);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final fdat fdatVar, fdat fdatVar2, final float f, final ics icsVar, final int i, hml hmlVar, final int i2) {
        int i3;
        final fdat fdatVar3;
        fdat fdatVar4 = fdatVar2;
        fdatVar.getClass();
        fdatVar4.getClass();
        int i4 = i2 & 6;
        hml hmlVarC = hmlVar.c(-1238085463);
        if (i4 == 0) {
            i3 = (true != hmlVarC.F(fdatVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != hmlVarC.F(fdatVar4) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i3 |= true != hmlVarC.A(f) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i3 |= true != hmlVarC.B(i + (-1)) ? 8192 : 16384;
        }
        if ((i3 & 9363) == 9362 && hmlVarC.I()) {
            hmlVarC.s();
            fdatVar3 = fdatVar4;
        } else {
            float fH = h(f);
            hmlVarC.v(-1518019052);
            ics icsVarA = iex.a(ecs.a(egq.z(icsVar, null, 3), 1.0f, false), i(i));
            iby ibyVar = ibw.a;
            ixm ixmVarA = ecz.a(ibyVar, false);
            int iA = dkqs.a(hmg.b(hmlVarC));
            hmw hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarA);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar5 = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar5);
            fdat fdatVar6 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar6);
            fdat fdatVar7 = jbb.f;
            int i5 = i3;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar7);
            }
            fdat fdatVar8 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar8);
            ico icoVar = ics.e;
            ics icsVarC = egq.c(icoVar, 1.0f);
            ixm ixmVarA2 = egk.a(ecr.a, ibw.m, hmlVarC, 0);
            int iA2 = dkqs.a(hmg.b(hmlVarC));
            hxi hxiVarAk2 = hmwVar.ak();
            ics icsVarB2 = icj.b(hmlVarC, icsVarC);
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA2, fdatVar5);
            hsk.b(hmlVarC, hxiVarAk2, fdatVar6);
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                Integer numValueOf2 = Integer.valueOf(iA2);
                hmwVar.af(numValueOf2);
                hmlVarC.h(numValueOf2, fdatVar7);
            }
            hsk.b(hmlVarC, icsVarB2, fdatVar8);
            egp egpVar = egp.a;
            ics icsVarA2 = egpVar.a(icoVar, fH, true);
            ixm ixmVarA3 = ecz.a(ibyVar, false);
            int iA3 = dkqs.a(hmg.b(hmlVarC));
            hxi hxiVarAk3 = hmwVar.ak();
            ics icsVarB3 = icj.b(hmlVarC, icsVarA2);
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA3, fdatVar5);
            hsk.b(hmlVarC, hxiVarAk3, fdatVar6);
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA3))) {
                Integer numValueOf3 = Integer.valueOf(iA3);
                hmwVar.af(numValueOf3);
                hmlVarC.h(numValueOf3, fdatVar7);
            }
            hsk.b(hmlVarC, icsVarB3, fdatVar8);
            fdatVar.a(hmlVarC, Integer.valueOf(i5 & 14));
            hmlVarC.n();
            egt.a(egpVar.a(icoVar, f, true), hmlVarC);
            ics icsVarA3 = egpVar.a(icoVar, fH, true);
            ixm ixmVarA4 = ecz.a(ibyVar, false);
            int iA4 = dkqs.a(hmg.b(hmlVarC));
            hxi hxiVarAk4 = hmwVar.ak();
            ics icsVarB4 = icj.b(hmlVarC, icsVarA3);
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA4, fdatVar5);
            hsk.b(hmlVarC, hxiVarAk4, fdatVar6);
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA4))) {
                Integer numValueOf4 = Integer.valueOf(iA4);
                hmwVar.af(numValueOf4);
                hmlVarC.h(numValueOf4, fdatVar7);
            }
            hsk.b(hmlVarC, icsVarB4, fdatVar8);
            fdat fdatVar9 = fdatVar2;
            fdatVar9.a(hmlVarC, Integer.valueOf((i5 >> 3) & 14));
            hmlVarC.n();
            hmlVarC.n();
            hmlVarC.n();
            hmwVar.ab();
            fdatVar3 = fdatVar9;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkqz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    fdat fdatVar10 = fdatVar;
                    fdat fdatVar11 = fdatVar3;
                    float f2 = f;
                    ics icsVar2 = icsVar;
                    dkrg.e(fdatVar10, fdatVar11, f2, icsVar2, i, (hml) obj, hpy.a(i2 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final fdat fdatVar, final fdat fdatVar2, fdat fdatVar3, fdat fdatVar4, float f, final ics icsVar, final int i, hml hmlVar, final int i2) {
        int i3;
        int i4;
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        final fdat fdatVar5;
        final fdat fdatVar6;
        fdat fdatVar7 = fdatVar3;
        fdat fdatVar8 = fdatVar4;
        final float f2 = f;
        fdatVar.getClass();
        fdatVar2.getClass();
        fdatVar7.getClass();
        fdatVar8.getClass();
        int i5 = i2 & 6;
        hml hmlVarC = hmlVar.c(726106781);
        if (i5 == 0) {
            i3 = (true != hmlVarC.F(fdatVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != hmlVarC.F(fdatVar2) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i3 |= true != hmlVarC.F(fdatVar7) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i3 |= true != hmlVarC.F(fdatVar8) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i3 |= true != hmlVarC.A(f2) ? 8192 : 16384;
        }
        if ((196608 & i2) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 65536 : 131072;
        }
        if ((1572864 & i2) == 0) {
            i3 |= true != hmlVarC.B(i + (-1)) ? 524288 : 1048576;
        }
        if ((599187 & i3) == 599186 && hmlVarC.I()) {
            hmlVarC.s();
            fdatVar6 = fdatVar7;
            fdatVar5 = fdatVar8;
        } else {
            float fH = h(f2);
            hmlVarC.v(-1518019052);
            ics icsVarA = iex.a(ecs.a(egq.z(icsVar, null, 3), 1.0f, false), i(i));
            iby ibyVar = ibw.a;
            ixm ixmVarA = ecz.a(ibyVar, false);
            int iA8 = dkqs.a(hmg.b(hmlVarC));
            hmw hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarA);
            int i6 = i3;
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar9 = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar9);
            fdat fdatVar10 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar10);
            fdat fdatVar11 = jbb.f;
            if (hmwVar.z) {
                i4 = iA8;
            } else {
                i4 = iA8;
                if (!fdbq.f(hmwVar.S(), Integer.valueOf(i4))) {
                }
                fdat fdatVar12 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar12);
                ico icoVar = ics.e;
                ics icsVarC = egq.c(icoVar, 1.0f);
                ixm ixmVarA2 = egk.a(ecr.a, ibw.m, hmlVarC, 0);
                iA = dkqs.a(hmg.b(hmlVarC));
                hxi hxiVarAk2 = hmwVar.ak();
                ics icsVarB2 = icj.b(hmlVarC, icsVarC);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA2, fdatVar9);
                hsk.b(hmlVarC, hxiVarAk2, fdatVar10);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar11);
                }
                hsk.b(hmlVarC, icsVarB2, fdatVar12);
                egp egpVar = egp.a;
                ics icsVarA2 = egpVar.a(icoVar, fH, true);
                ecq ecqVar = ecr.c;
                ibx ibxVar = ibw.j;
                ixm ixmVarA3 = edl.a(ecqVar, ibxVar, hmlVarC, 0);
                iA2 = dkqs.a(hmg.b(hmlVarC));
                hxi hxiVarAk3 = hmwVar.ak();
                ics icsVarB3 = icj.b(hmlVarC, icsVarA2);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA3, fdatVar9);
                hsk.b(hmlVarC, hxiVarAk3, fdatVar10);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                    Integer numValueOf2 = Integer.valueOf(iA2);
                    hmwVar.af(numValueOf2);
                    hmlVarC.h(numValueOf2, fdatVar11);
                }
                hsk.b(hmlVarC, icsVarB3, fdatVar12);
                ics icsVarB4 = edp.b(icoVar, fH, true);
                ixm ixmVarA4 = ecz.a(ibyVar, false);
                iA3 = dkqs.a(hmg.b(hmlVarC));
                hxi hxiVarAk4 = hmwVar.ak();
                ics icsVarB5 = icj.b(hmlVarC, icsVarB4);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA4, fdatVar9);
                hsk.b(hmlVarC, hxiVarAk4, fdatVar10);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA3))) {
                    Integer numValueOf3 = Integer.valueOf(iA3);
                    hmwVar.af(numValueOf3);
                    hmlVarC.h(numValueOf3, fdatVar11);
                }
                hsk.b(hmlVarC, icsVarB5, fdatVar12);
                fdatVar.a(hmlVarC, Integer.valueOf(i6 & 14));
                hmlVarC.n();
                f2 = f;
                egt.a(edp.b(icoVar, f2, true), hmlVarC);
                ics icsVarB6 = edp.b(icoVar, fH, true);
                ixm ixmVarA5 = ecz.a(ibyVar, false);
                iA4 = dkqs.a(hmg.b(hmlVarC));
                hxi hxiVarAk5 = hmwVar.ak();
                ics icsVarB7 = icj.b(hmlVarC, icsVarB6);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA5, fdatVar9);
                hsk.b(hmlVarC, hxiVarAk5, fdatVar10);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA4))) {
                    Integer numValueOf4 = Integer.valueOf(iA4);
                    hmwVar.af(numValueOf4);
                    hmlVarC.h(numValueOf4, fdatVar11);
                }
                hsk.b(hmlVarC, icsVarB7, fdatVar12);
                fdatVar2.a(hmlVarC, Integer.valueOf((i6 >> 3) & 14));
                hmlVarC.n();
                hmlVarC.n();
                egt.a(egpVar.a(icoVar, f2, true), hmlVarC);
                ics icsVarA3 = egpVar.a(icoVar, fH, true);
                ixm ixmVarA6 = edl.a(ecqVar, ibxVar, hmlVarC, 0);
                iA5 = dkqs.a(hmg.b(hmlVarC));
                hxi hxiVarAk6 = hmwVar.ak();
                ics icsVarB8 = icj.b(hmlVarC, icsVarA3);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA6, fdatVar9);
                hsk.b(hmlVarC, hxiVarAk6, fdatVar10);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA5))) {
                    Integer numValueOf5 = Integer.valueOf(iA5);
                    hmwVar.af(numValueOf5);
                    hmlVarC.h(numValueOf5, fdatVar11);
                }
                hsk.b(hmlVarC, icsVarB8, fdatVar12);
                ics icsVarB9 = edp.b(icoVar, fH, true);
                ixm ixmVarA7 = ecz.a(ibyVar, false);
                iA6 = dkqs.a(hmg.b(hmlVarC));
                hxi hxiVarAk7 = hmwVar.ak();
                ics icsVarB10 = icj.b(hmlVarC, icsVarB9);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA7, fdatVar9);
                hsk.b(hmlVarC, hxiVarAk7, fdatVar10);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA6))) {
                    Integer numValueOf6 = Integer.valueOf(iA6);
                    hmwVar.af(numValueOf6);
                    hmlVarC.h(numValueOf6, fdatVar11);
                }
                hsk.b(hmlVarC, icsVarB10, fdatVar12);
                fdat fdatVar13 = fdatVar3;
                fdatVar13.a(hmlVarC, Integer.valueOf((i6 >> 6) & 14));
                hmlVarC.n();
                egt.a(edp.b(icoVar, f2, true), hmlVarC);
                ics icsVarB11 = edp.b(icoVar, fH, true);
                ixm ixmVarA8 = ecz.a(ibyVar, false);
                iA7 = dkqs.a(hmg.b(hmlVarC));
                hxi hxiVarAk8 = hmwVar.ak();
                ics icsVarB12 = icj.b(hmlVarC, icsVarB11);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA8, fdatVar9);
                hsk.b(hmlVarC, hxiVarAk8, fdatVar10);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA7))) {
                    Integer numValueOf7 = Integer.valueOf(iA7);
                    hmwVar.af(numValueOf7);
                    hmlVarC.h(numValueOf7, fdatVar11);
                }
                hsk.b(hmlVarC, icsVarB12, fdatVar12);
                fdat fdatVar14 = fdatVar4;
                fdatVar14.a(hmlVarC, Integer.valueOf((i6 >> 9) & 14));
                hmlVarC.n();
                hmlVarC.n();
                hmlVarC.n();
                hmlVarC.n();
                hmwVar.ab();
                fdatVar6 = fdatVar13;
                fdatVar5 = fdatVar14;
            }
            Integer numValueOf8 = Integer.valueOf(i4);
            hmwVar.af(numValueOf8);
            hmlVarC.h(numValueOf8, fdatVar11);
            fdat fdatVar122 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar122);
            ico icoVar2 = ics.e;
            ics icsVarC2 = egq.c(icoVar2, 1.0f);
            ixm ixmVarA22 = egk.a(ecr.a, ibw.m, hmlVarC, 0);
            iA = dkqs.a(hmg.b(hmlVarC));
            hxi hxiVarAk22 = hmwVar.ak();
            ics icsVarB22 = icj.b(hmlVarC, icsVarC2);
            hmlVarC.x();
            if (hmwVar.z) {
            }
            hsk.b(hmlVarC, ixmVarA22, fdatVar9);
            hsk.b(hmlVarC, hxiVarAk22, fdatVar10);
            if (!hmwVar.z) {
                Integer numValueOf9 = Integer.valueOf(iA);
                hmwVar.af(numValueOf9);
                hmlVarC.h(numValueOf9, fdatVar11);
                hsk.b(hmlVarC, icsVarB22, fdatVar122);
                egp egpVar2 = egp.a;
                ics icsVarA22 = egpVar2.a(icoVar2, fH, true);
                ecq ecqVar2 = ecr.c;
                ibx ibxVar2 = ibw.j;
                ixm ixmVarA32 = edl.a(ecqVar2, ibxVar2, hmlVarC, 0);
                iA2 = dkqs.a(hmg.b(hmlVarC));
                hxi hxiVarAk32 = hmwVar.ak();
                ics icsVarB32 = icj.b(hmlVarC, icsVarA22);
                hmlVarC.x();
                if (hmwVar.z) {
                }
                hsk.b(hmlVarC, ixmVarA32, fdatVar9);
                hsk.b(hmlVarC, hxiVarAk32, fdatVar10);
                if (!hmwVar.z) {
                    Integer numValueOf22 = Integer.valueOf(iA2);
                    hmwVar.af(numValueOf22);
                    hmlVarC.h(numValueOf22, fdatVar11);
                    hsk.b(hmlVarC, icsVarB32, fdatVar122);
                    ics icsVarB42 = edp.b(icoVar2, fH, true);
                    ixm ixmVarA42 = ecz.a(ibyVar, false);
                    iA3 = dkqs.a(hmg.b(hmlVarC));
                    hxi hxiVarAk42 = hmwVar.ak();
                    ics icsVarB52 = icj.b(hmlVarC, icsVarB42);
                    hmlVarC.x();
                    if (hmwVar.z) {
                    }
                    hsk.b(hmlVarC, ixmVarA42, fdatVar9);
                    hsk.b(hmlVarC, hxiVarAk42, fdatVar10);
                    if (!hmwVar.z) {
                        Integer numValueOf32 = Integer.valueOf(iA3);
                        hmwVar.af(numValueOf32);
                        hmlVarC.h(numValueOf32, fdatVar11);
                        hsk.b(hmlVarC, icsVarB52, fdatVar122);
                        fdatVar.a(hmlVarC, Integer.valueOf(i6 & 14));
                        hmlVarC.n();
                        f2 = f;
                        egt.a(edp.b(icoVar2, f2, true), hmlVarC);
                        ics icsVarB62 = edp.b(icoVar2, fH, true);
                        ixm ixmVarA52 = ecz.a(ibyVar, false);
                        iA4 = dkqs.a(hmg.b(hmlVarC));
                        hxi hxiVarAk52 = hmwVar.ak();
                        ics icsVarB72 = icj.b(hmlVarC, icsVarB62);
                        hmlVarC.x();
                        if (hmwVar.z) {
                        }
                        hsk.b(hmlVarC, ixmVarA52, fdatVar9);
                        hsk.b(hmlVarC, hxiVarAk52, fdatVar10);
                        if (!hmwVar.z) {
                            Integer numValueOf42 = Integer.valueOf(iA4);
                            hmwVar.af(numValueOf42);
                            hmlVarC.h(numValueOf42, fdatVar11);
                            hsk.b(hmlVarC, icsVarB72, fdatVar122);
                            fdatVar2.a(hmlVarC, Integer.valueOf((i6 >> 3) & 14));
                            hmlVarC.n();
                            hmlVarC.n();
                            egt.a(egpVar2.a(icoVar2, f2, true), hmlVarC);
                            ics icsVarA32 = egpVar2.a(icoVar2, fH, true);
                            ixm ixmVarA62 = edl.a(ecqVar2, ibxVar2, hmlVarC, 0);
                            iA5 = dkqs.a(hmg.b(hmlVarC));
                            hxi hxiVarAk62 = hmwVar.ak();
                            ics icsVarB82 = icj.b(hmlVarC, icsVarA32);
                            hmlVarC.x();
                            if (hmwVar.z) {
                            }
                            hsk.b(hmlVarC, ixmVarA62, fdatVar9);
                            hsk.b(hmlVarC, hxiVarAk62, fdatVar10);
                            if (!hmwVar.z) {
                                Integer numValueOf52 = Integer.valueOf(iA5);
                                hmwVar.af(numValueOf52);
                                hmlVarC.h(numValueOf52, fdatVar11);
                                hsk.b(hmlVarC, icsVarB82, fdatVar122);
                                ics icsVarB92 = edp.b(icoVar2, fH, true);
                                ixm ixmVarA72 = ecz.a(ibyVar, false);
                                iA6 = dkqs.a(hmg.b(hmlVarC));
                                hxi hxiVarAk72 = hmwVar.ak();
                                ics icsVarB102 = icj.b(hmlVarC, icsVarB92);
                                hmlVarC.x();
                                if (hmwVar.z) {
                                }
                                hsk.b(hmlVarC, ixmVarA72, fdatVar9);
                                hsk.b(hmlVarC, hxiVarAk72, fdatVar10);
                                if (!hmwVar.z) {
                                    Integer numValueOf62 = Integer.valueOf(iA6);
                                    hmwVar.af(numValueOf62);
                                    hmlVarC.h(numValueOf62, fdatVar11);
                                    hsk.b(hmlVarC, icsVarB102, fdatVar122);
                                    fdat fdatVar132 = fdatVar3;
                                    fdatVar132.a(hmlVarC, Integer.valueOf((i6 >> 6) & 14));
                                    hmlVarC.n();
                                    egt.a(edp.b(icoVar2, f2, true), hmlVarC);
                                    ics icsVarB112 = edp.b(icoVar2, fH, true);
                                    ixm ixmVarA82 = ecz.a(ibyVar, false);
                                    iA7 = dkqs.a(hmg.b(hmlVarC));
                                    hxi hxiVarAk82 = hmwVar.ak();
                                    ics icsVarB122 = icj.b(hmlVarC, icsVarB112);
                                    hmlVarC.x();
                                    if (hmwVar.z) {
                                    }
                                    hsk.b(hmlVarC, ixmVarA82, fdatVar9);
                                    hsk.b(hmlVarC, hxiVarAk82, fdatVar10);
                                    if (!hmwVar.z) {
                                        Integer numValueOf72 = Integer.valueOf(iA7);
                                        hmwVar.af(numValueOf72);
                                        hmlVarC.h(numValueOf72, fdatVar11);
                                        hsk.b(hmlVarC, icsVarB122, fdatVar122);
                                        fdat fdatVar142 = fdatVar4;
                                        fdatVar142.a(hmlVarC, Integer.valueOf((i6 >> 9) & 14));
                                        hmlVarC.n();
                                        hmlVarC.n();
                                        hmlVarC.n();
                                        hmlVarC.n();
                                        hmwVar.ab();
                                        fdatVar6 = fdatVar132;
                                        fdatVar5 = fdatVar142;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkqy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    fdat fdatVar15 = fdatVar;
                    fdat fdatVar16 = fdatVar2;
                    fdat fdatVar17 = fdatVar6;
                    fdat fdatVar18 = fdatVar5;
                    float f3 = f2;
                    ics icsVar2 = icsVar;
                    dkrg.f(fdatVar15, fdatVar16, fdatVar17, fdatVar18, f3, icsVar2, i, (hml) obj, hpy.a(i2 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void g(final fdat fdatVar, fdat fdatVar2, fdat fdatVar3, final float f, final ics icsVar, final int i, hml hmlVar, final int i2) {
        int i3;
        final fdat fdatVar4;
        final fdat fdatVar5;
        fdat fdatVar6 = fdatVar2;
        fdat fdatVar7 = fdatVar3;
        fdatVar.getClass();
        fdatVar6.getClass();
        fdatVar7.getClass();
        int i4 = i2 & 6;
        hml hmlVarC = hmlVar.c(165983605);
        if (i4 == 0) {
            i3 = (true != hmlVarC.F(fdatVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != hmlVarC.F(fdatVar6) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i3 |= true != hmlVarC.F(fdatVar7) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i3 |= true != hmlVarC.A(f) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 8192 : 16384;
        }
        if ((196608 & i2) == 0) {
            i3 |= true != hmlVarC.B(i + (-1)) ? 65536 : 131072;
        }
        if ((74899 & i3) == 74898 && hmlVarC.I()) {
            hmlVarC.s();
            fdatVar5 = fdatVar6;
            fdatVar4 = fdatVar7;
        } else {
            float fH = h(f);
            hmlVarC.v(-1518019052);
            ics icsVarA = iex.a(ecs.a(egq.z(icsVar, null, 3), 1.0f, false), i(i));
            iby ibyVar = ibw.a;
            ixm ixmVarA = ecz.a(ibyVar, false);
            int iA = dkqs.a(hmg.b(hmlVarC));
            hmw hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarA);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            int i5 = i3;
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar8 = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar8);
            fdat fdatVar9 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar9);
            fdat fdatVar10 = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar10);
            }
            fdat fdatVar11 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar11);
            ico icoVar = ics.e;
            ics icsVarC = egq.c(icoVar, 1.0f);
            ixm ixmVarA2 = egk.a(ecr.a, ibw.m, hmlVarC, 0);
            int iA2 = dkqs.a(hmg.b(hmlVarC));
            hxi hxiVarAk2 = hmwVar.ak();
            ics icsVarB2 = icj.b(hmlVarC, icsVarC);
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA2, fdatVar8);
            hsk.b(hmlVarC, hxiVarAk2, fdatVar9);
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                Integer numValueOf2 = Integer.valueOf(iA2);
                hmwVar.af(numValueOf2);
                hmlVarC.h(numValueOf2, fdatVar10);
            }
            hsk.b(hmlVarC, icsVarB2, fdatVar11);
            egp egpVar = egp.a;
            ics icsVarA2 = egpVar.a(icoVar, fH, true);
            ixm ixmVarA3 = ecz.a(ibyVar, false);
            int iA3 = dkqs.a(hmg.b(hmlVarC));
            hxi hxiVarAk3 = hmwVar.ak();
            ics icsVarB3 = icj.b(hmlVarC, icsVarA2);
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA3, fdatVar8);
            hsk.b(hmlVarC, hxiVarAk3, fdatVar9);
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA3))) {
                Integer numValueOf3 = Integer.valueOf(iA3);
                hmwVar.af(numValueOf3);
                hmlVarC.h(numValueOf3, fdatVar10);
            }
            hsk.b(hmlVarC, icsVarB3, fdatVar11);
            fdatVar.a(hmlVarC, Integer.valueOf(i5 & 14));
            hmlVarC.n();
            egt.a(egpVar.a(icoVar, f, true), hmlVarC);
            ics icsVarA3 = egpVar.a(icoVar, fH, true);
            ixm ixmVarA4 = edl.a(ecr.c, ibw.j, hmlVarC, 0);
            int iA4 = dkqs.a(hmg.b(hmlVarC));
            hxi hxiVarAk4 = hmwVar.ak();
            ics icsVarB4 = icj.b(hmlVarC, icsVarA3);
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA4, fdatVar8);
            hsk.b(hmlVarC, hxiVarAk4, fdatVar9);
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA4))) {
                Integer numValueOf4 = Integer.valueOf(iA4);
                hmwVar.af(numValueOf4);
                hmlVarC.h(numValueOf4, fdatVar10);
            }
            hsk.b(hmlVarC, icsVarB4, fdatVar11);
            ics icsVarB5 = edp.b(icoVar, fH, true);
            ixm ixmVarA5 = ecz.a(ibyVar, false);
            int iA5 = dkqs.a(hmg.b(hmlVarC));
            hxi hxiVarAk5 = hmwVar.ak();
            ics icsVarB6 = icj.b(hmlVarC, icsVarB5);
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA5, fdatVar8);
            hsk.b(hmlVarC, hxiVarAk5, fdatVar9);
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA5))) {
                Integer numValueOf5 = Integer.valueOf(iA5);
                hmwVar.af(numValueOf5);
                hmlVarC.h(numValueOf5, fdatVar10);
            }
            hsk.b(hmlVarC, icsVarB6, fdatVar11);
            fdat fdatVar12 = fdatVar2;
            fdatVar12.a(hmlVarC, Integer.valueOf((i5 >> 3) & 14));
            hmlVarC.n();
            egt.a(edp.b(icoVar, f, true), hmlVarC);
            ics icsVarB7 = edp.b(icoVar, fH, true);
            ixm ixmVarA6 = ecz.a(ibyVar, false);
            int iA6 = dkqs.a(hmg.b(hmlVarC));
            hxi hxiVarAk6 = hmwVar.ak();
            ics icsVarB8 = icj.b(hmlVarC, icsVarB7);
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA6, fdatVar8);
            hsk.b(hmlVarC, hxiVarAk6, fdatVar9);
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA6))) {
                Integer numValueOf6 = Integer.valueOf(iA6);
                hmwVar.af(numValueOf6);
                hmlVarC.h(numValueOf6, fdatVar10);
            }
            hsk.b(hmlVarC, icsVarB8, fdatVar11);
            fdat fdatVar13 = fdatVar3;
            fdatVar13.a(hmlVarC, Integer.valueOf((i5 >> 6) & 14));
            hmlVarC.n();
            hmlVarC.n();
            hmlVarC.n();
            hmlVarC.n();
            hmwVar.ab();
            fdatVar5 = fdatVar12;
            fdatVar4 = fdatVar13;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkqw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    fdat fdatVar14 = fdatVar;
                    fdat fdatVar15 = fdatVar5;
                    fdat fdatVar16 = fdatVar4;
                    float f2 = f;
                    ics icsVar2 = icsVar;
                    dkrg.g(fdatVar14, fdatVar15, fdatVar16, f2, icsVar2, i, (hml) obj, hpy.a(i2 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final float h(float f) {
        return (1.0f - f) / 2.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final ikp i(int i) {
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        return i2 != 0 ? i2 != 1 ? evn.b(24.0f) : ikj.a : evn.a;
    }
}
