package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gvp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final gvs gvsVar, final fdau fdauVar, ics icsVar, boolean z, final boolean z2, boolean z3, fdau fdauVar2, hml hmlVar, final int i) {
        int i2;
        final boolean z4;
        final ics icsVar2;
        final boolean z5;
        final fdau fdauVar3;
        hgn hgnVar;
        int iA;
        boolean zE;
        boolean z6;
        boolean z7;
        Object objS;
        int iA2;
        fdau fdauVar4 = fdauVar2;
        hml hmlVarC = hmlVar.c(-1807005299);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.D(gvsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdauVar) ? 16 : 32;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= true != hmlVarC.E(z) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i3 |= true != hmlVarC.E(z2) ? 8192 : 16384;
        }
        int i4 = i3 | 196608;
        if ((1572864 & i) == 0) {
            i4 |= true != hmlVarC.F(fdauVar4) ? 524288 : 1048576;
        }
        if (hmlVarC.J((599187 & i4) != 599186, i4 & 1)) {
            ico icoVar = ics.e;
            final boolean z8 = hmlVarC.e(jmh.j) == kji.b;
            hgn hgnVar2 = gvsVar.b;
            dwm dwmVar = dwm.b;
            ics icsVarA = dvc.a(icoVar, hgnVar2.d, dwmVar, gvsVar.a() == gvt.c, null, hgnVar2.o(), new hfo(hgnVar2, null), false, 32);
            ixm ixmVarA = ecz.a(ibw.a, true);
            int iA3 = hmg.a(hmlVarC);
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
            fdat fdatVar = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar);
            fdat fdatVar2 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar2);
            fdat fdatVar3 = jbb.f;
            if (hmwVar.z) {
                hgnVar = hgnVar2;
            } else {
                hgnVar = hgnVar2;
                if (!fdbq.f(hmwVar.S(), Integer.valueOf(iA3))) {
                }
                fdat fdatVar4 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar4);
                ics icsVarB2 = edf.a.b(icoVar);
                int i5 = (i4 << 6) & 7168;
                eci eciVar = ecr.a;
                icc iccVar = ibw.m;
                ixm ixmVarA2 = egk.a(eciVar, iccVar, hmlVarC, 0);
                iA = hmg.a(hmlVarC);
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
                egp egpVar = egp.a;
                fdauVar.a(egpVar, hmlVarC, Integer.valueOf(((i5 >> 6) & 112) | 6));
                hmlVarC.n();
                zE = ((i4 & 7168) != 2048) | hmlVarC.E(z8);
                z6 = (57344 & i4) != 16384;
                z7 = (i4 & 14) != 4;
                objS = hmwVar.S();
                if ((!z7 && !(zE | z6)) || objS == hmk.a) {
                    z4 = z;
                    objS = new fdat() { // from class: gvm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            long j = ((kjg) obj).a >> 32;
                            final boolean z9 = z4;
                            final boolean z10 = z8;
                            final float f = (int) j;
                            final boolean z11 = z2;
                            return new fcti(hfw.d(new fdap() { // from class: gvo
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj3) {
                                    hif hifVar = (hif) obj3;
                                    hifVar.a(gvt.c, 0.0f);
                                    boolean z12 = z10;
                                    float f2 = f;
                                    if (z9) {
                                        hifVar.a(gvt.a, z12 ? -f2 : f2);
                                    }
                                    if (z11) {
                                        gvt gvtVar = gvt.b;
                                        if (!z12) {
                                            f2 = -f2;
                                        }
                                        hifVar.a(gvtVar, f2);
                                    }
                                    return fctx.a;
                                }
                            }), (gvt) gvsVar.b.j());
                        }
                    };
                    hmwVar.af(objS);
                } else {
                    z4 = z;
                }
                ics icsVarA2 = hfw.a(icoVar, hgnVar, dwmVar, (fdat) objS);
                int i6 = (i4 >> 9) & 7168;
                ixm ixmVarA3 = egk.a(eciVar, iccVar, hmlVarC, 0);
                iA2 = hmg.a(hmlVarC);
                hxi hxiVarAk3 = hmwVar.ak();
                ics icsVarB4 = icj.b(hmlVarC, icsVarA2);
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
                hsk.b(hmlVarC, icsVarB4, fdatVar4);
                fdau fdauVar5 = fdauVar2;
                fdauVar5.a(egpVar, hmlVarC, Integer.valueOf(((i6 >> 6) & 112) | 6));
                hmlVarC.n();
                hmlVarC.n();
                icsVar2 = icoVar;
                z5 = true;
                fdauVar3 = fdauVar5;
            }
            Integer numValueOf3 = Integer.valueOf(iA3);
            hmwVar.af(numValueOf3);
            hmlVarC.h(numValueOf3, fdatVar3);
            fdat fdatVar42 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar42);
            ics icsVarB22 = edf.a.b(icoVar);
            int i52 = (i4 << 6) & 7168;
            eci eciVar2 = ecr.a;
            icc iccVar2 = ibw.m;
            ixm ixmVarA22 = egk.a(eciVar2, iccVar2, hmlVarC, 0);
            iA = hmg.a(hmlVarC);
            hxi hxiVarAk22 = hmwVar.ak();
            ics icsVarB32 = icj.b(hmlVarC, icsVarB22);
            hmlVarC.x();
            if (hmwVar.z) {
            }
            hsk.b(hmlVarC, ixmVarA22, fdatVar);
            hsk.b(hmlVarC, hxiVarAk22, fdatVar2);
            if (!hmwVar.z) {
                Integer numValueOf4 = Integer.valueOf(iA);
                hmwVar.af(numValueOf4);
                hmlVarC.h(numValueOf4, fdatVar3);
                hsk.b(hmlVarC, icsVarB32, fdatVar42);
                egp egpVar2 = egp.a;
                fdauVar.a(egpVar2, hmlVarC, Integer.valueOf(((i52 >> 6) & 112) | 6));
                hmlVarC.n();
                zE = ((i4 & 7168) != 2048) | hmlVarC.E(z8);
                if ((57344 & i4) != 16384) {
                }
                if ((i4 & 14) != 4) {
                }
                objS = hmwVar.S();
                if (!(z7 | zE | z6)) {
                    z4 = z;
                    objS = new fdat() { // from class: gvm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            long j = ((kjg) obj).a >> 32;
                            final boolean z9 = z4;
                            final boolean z10 = z8;
                            final float f = (int) j;
                            final boolean z11 = z2;
                            return new fcti(hfw.d(new fdap() { // from class: gvo
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj3) {
                                    hif hifVar = (hif) obj3;
                                    hifVar.a(gvt.c, 0.0f);
                                    boolean z12 = z10;
                                    float f2 = f;
                                    if (z9) {
                                        hifVar.a(gvt.a, z12 ? -f2 : f2);
                                    }
                                    if (z11) {
                                        gvt gvtVar = gvt.b;
                                        if (!z12) {
                                            f2 = -f2;
                                        }
                                        hifVar.a(gvtVar, f2);
                                    }
                                    return fctx.a;
                                }
                            }), (gvt) gvsVar.b.j());
                        }
                    };
                    hmwVar.af(objS);
                    ics icsVarA22 = hfw.a(icoVar, hgnVar, dwmVar, (fdat) objS);
                    int i62 = (i4 >> 9) & 7168;
                    ixm ixmVarA32 = egk.a(eciVar2, iccVar2, hmlVarC, 0);
                    iA2 = hmg.a(hmlVarC);
                    hxi hxiVarAk32 = hmwVar.ak();
                    ics icsVarB42 = icj.b(hmlVarC, icsVarA22);
                    hmlVarC.x();
                    if (hmwVar.z) {
                    }
                    hsk.b(hmlVarC, ixmVarA32, fdatVar);
                    hsk.b(hmlVarC, hxiVarAk32, fdatVar2);
                    if (!hmwVar.z) {
                        Integer numValueOf22 = Integer.valueOf(iA2);
                        hmwVar.af(numValueOf22);
                        hmlVarC.h(numValueOf22, fdatVar3);
                        hsk.b(hmlVarC, icsVarB42, fdatVar42);
                        fdau fdauVar52 = fdauVar2;
                        fdauVar52.a(egpVar2, hmlVarC, Integer.valueOf(((i62 >> 6) & 112) | 6));
                        hmlVarC.n();
                        hmlVarC.n();
                        icsVar2 = icoVar;
                        z5 = true;
                        fdauVar3 = fdauVar52;
                    }
                }
            }
        } else {
            z4 = z;
            hmlVarC.s();
            icsVar2 = icsVar;
            z5 = z3;
            fdauVar3 = fdauVar4;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            final boolean z9 = z4;
            hpxVarL.d = new fdat() { // from class: gvn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    gvs gvsVar2 = gvsVar;
                    fdau fdauVar6 = fdauVar;
                    ics icsVar3 = icsVar2;
                    boolean z10 = z9;
                    boolean z11 = z2;
                    boolean z12 = z5;
                    gvp.a(gvsVar2, fdauVar6, icsVar3, z10, z11, z12, fdauVar3, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
