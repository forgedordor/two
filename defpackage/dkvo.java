package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkvo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dkvs dkvsVar, ics icsVar, final long j, boolean z, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        long j2;
        int i4;
        boolean z2;
        final ics icsVar3;
        hpx hpxVarL;
        boolean z3 = z;
        int i5 = i2 & 1;
        hml hmlVarC = hmlVar.c(-451178888);
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.B(dkvsVar.ordinal()) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i2 & 4) == 0) {
                i3 |= 384;
                j2 = j;
            } else {
                j2 = j;
                if ((i & 384) == 0) {
                    i3 |= true != hmlVarC.C(j2) ? 128 : 256;
                }
            }
            i4 = i2 & 8;
            z2 = i4 != 0;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= true != hmlVarC.E(z3) ? 1024 : 2048;
            }
            if ((i3 & 1171) == 1170 || !hmlVarC.I()) {
                ics icsVar4 = i6 == 0 ? ics.e : icsVar2;
                z3 |= true ^ z2;
                ics icsVarK = egq.k(icsVar4, 36.0f);
                if (!z3) {
                    icsVarK = icsVarK.a(ien.a(ics.e, 0.38f));
                }
                dtfn.a(djrs.b(dkvsVar.e, hmlVarC), null, icsVarK, j2, hmlVarC, (i3 << 3) & 7168, 0);
                icsVar3 = icsVar4;
            } else {
                hmlVarC.s();
                icsVar3 = icsVar2;
            }
            final boolean z4 = z3;
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dkvb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        dkvs dkvsVar2 = dkvsVar;
                        ics icsVar5 = icsVar3;
                        long j3 = j;
                        dkvo.a(dkvsVar2, icsVar5, j3, z4, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        icsVar2 = icsVar;
        if ((i2 & 4) == 0) {
        }
        i4 = i2 & 8;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i3 & 1171) == 1170) {
            if (i6 == 0) {
            }
            z3 |= true ^ z2;
            ics icsVarK2 = egq.k(icsVar4, 36.0f);
            if (!z3) {
            }
            dtfn.a(djrs.b(dkvsVar.e, hmlVarC), null, icsVarK2, j2, hmlVarC, (i3 << 3) & 7168, 0);
            icsVar3 = icsVar4;
        }
        final boolean z42 = z3;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final ics icsVar, final fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1349920005);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                objS = dkvj.a;
                hmwVar.af(objS);
            }
            ixm ixmVar = (ixm) objS;
            hmwVar.ab();
            int iA = dkus.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVar);
            int i4 = (((((i2 << 3) & 112) | (((i2 >> 3) & 14) | 384)) << 6) & 896) | 6;
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVar, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar2 = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar2);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            fdatVar.a(hmlVarC, Integer.valueOf((i4 >> 6) & 14));
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkuv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ics icsVar2 = icsVar;
                    int i5 = i;
                    dkvo.b(icsVar2, fdatVar, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final dkvr dkvrVar, final boolean z, ics icsVar, hml hmlVar, final int i, final int i2) {
        int i3;
        int i4;
        ics icsVar2;
        ics icsVarD;
        dkvz dkvzVarA;
        fdae fdaeVar;
        fdae fdaeVar2;
        fdae fdaeVar3;
        hmw hmwVar;
        boolean z2;
        dkvl dkvlVar;
        int iA;
        fdat fdatVar;
        hml hmlVar2;
        boolean z3;
        hmw hmwVar2;
        final ics icsVar3;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(-822350534);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dkvrVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                i3 |= true != hmlVarC.E(z) ? 16 : 32;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    icsVar2 = icsVar;
                    i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
                }
                if ((i3 & 147) == 146 && hmlVarC.I()) {
                    hmlVarC.s();
                    hmlVar2 = hmlVarC;
                    icsVar3 = icsVar2;
                } else {
                    ics icsVar4 = i4 == 0 ? ics.e : icsVar2;
                    if (!(dkvrVar instanceof dkvp)) {
                        icsVarD = egq.b(egq.o(ics.e, 128.0f), 1.0f);
                    } else {
                        if (!(dkvrVar instanceof dkvq)) {
                            throw new fctg();
                        }
                        icsVarD = egq.d(egq.e(ics.e, ((dkvq) dkvrVar).a), 1.0f);
                    }
                    ics icsVar5 = icsVarD;
                    dkvzVarA = dkvrVar.a();
                    Uri uriA = dkvzVarA.a();
                    if (!(dkvzVarA instanceof dkvv)) {
                        throw null;
                    }
                    boolean z4 = dkvzVarA instanceof dkvw;
                    if (z4) {
                        fdaeVar2 = ((dkvw) dkvzVarA).b;
                    } else if (dkvzVarA instanceof dkvx) {
                        fdaeVar2 = ((dkvx) dkvzVarA).c;
                    } else {
                        if (dkvzVarA instanceof dkvt) {
                            dkvt dkvtVar = (dkvt) dkvzVarA;
                            if (dkvtVar.a == dkvs.b) {
                                fdaeVar2 = dkvtVar.d;
                            }
                        }
                        fdaeVar = null;
                        fdae fdaeVar4 = !z4 ? ((dkvw) dkvzVarA).a : dkvzVarA instanceof dkvx ? ((dkvx) dkvzVarA).b : null;
                        hmlVarC.v(-4834389);
                        hmlVarC.v(-4838828);
                        ics icsVarA = uriA != null ? icsVar4.a(dkl.a(ics.e, glz.a(hmlVarC).I, ikj.a)) : icsVar4;
                        hmw hmwVar3 = (hmw) hmlVarC;
                        hmwVar3.ab();
                        ics icsVarA2 = icsVarA.a(icsVar5);
                        if (fdaeVar == null) {
                            hmlVarC.v(1849434622);
                            Object objS = hmwVar3.S();
                            Object obj = hmk.a;
                            fdaeVar3 = fdaeVar4;
                            dkvlVar = null;
                            if (objS == obj) {
                                objS = grb.a(false, 0.0f, ije.d, 3);
                                hmwVar3.af(objS);
                            }
                            dnk dnkVar = (dnk) objS;
                            hmwVar3.ab();
                            hmlVarC.v(1849434622);
                            Object objS2 = hmwVar3.S();
                            if (objS2 == obj) {
                                objS2 = new ebk();
                                hmwVar3.af(objS2);
                            }
                            ebk ebkVar = (ebk) objS2;
                            hmwVar3.ab();
                            hmwVar = hmwVar3;
                            z2 = false;
                            icsVarA2 = icsVarA2.a(dli.c(ics.e, ebkVar, dnkVar, false, null, null, fdaeVar, 28));
                        } else {
                            fdaeVar3 = fdaeVar4;
                            hmwVar = hmwVar3;
                            z2 = false;
                            dkvlVar = null;
                        }
                        hmwVar.ab();
                        ixm ixmVarA = ecz.a(ibw.a, z2);
                        iA = dkus.a(hmg.b(hmlVarC));
                        hxi hxiVarAk = hmwVar.ak();
                        ics icsVarB = icj.b(hmlVarC, icsVarA2);
                        fdae fdaeVar5 = jbb.a;
                        hmlVarC.x();
                        if (hmwVar.z) {
                            hmlVarC.z();
                        } else {
                            hmlVarC.j(fdaeVar5);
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
                        hmlVarC.v(-1445948607);
                        if (uriA == null) {
                            hmlVarC.v(5004770);
                            fdae fdaeVar6 = fdaeVar3;
                            boolean zD = hmlVarC.D(fdaeVar6);
                            Object objS3 = hmwVar.S();
                            if (zD || objS3 == hmk.a) {
                                dkvl dkvlVar2 = fdaeVar6 == null ? dkvlVar : new dkvl(fdaeVar6);
                                hmwVar.af(dkvlVar2);
                                objS3 = dkvlVar2;
                            }
                            hmwVar.ab();
                            hmwVar2 = hmwVar;
                            z3 = z4;
                            djrv.a(uriA, null, icsVar5, null, null, null, iuz.a, null, 0.0f, null, null, null, null, null, (dkvl) objS3, null, hmlVarC, 12582960, 0, 393080);
                            hmlVar2 = hmlVarC;
                        } else {
                            hmlVar2 = hmlVarC;
                            z3 = z4;
                            hmwVar2 = hmwVar;
                        }
                        hmwVar2.ab();
                        if (!z3) {
                            hmlVar2.v(-1874108864);
                            hmwVar2.ab();
                        } else if (dkvzVarA instanceof dkvx) {
                            hmlVar2.v(-1445922750);
                            f(edfVar, (dkvx) dkvzVarA, hmlVar2, 6);
                            hmwVar2.ab();
                        } else if (dkvzVarA instanceof dkvt) {
                            hmlVar2.v(-1445920125);
                            d(edfVar, (dkvt) dkvzVarA, hmlVar2, 6);
                            hmwVar2.ab();
                        } else if (dkvzVarA instanceof dkvy) {
                            hmlVar2.v(-1445917634);
                            g(edfVar, (dkvy) dkvzVarA, hmlVar2, 6);
                            hmwVar2.ab();
                        } else {
                            if (!(dkvzVarA instanceof dkvu)) {
                                hmlVar2.v(-1445930021);
                                hmwVar2.ab();
                                throw new fctg();
                            }
                            hmlVar2.v(-1445915364);
                            e(edfVar, (dkvu) dkvzVarA, hmlVar2, 6);
                            hmwVar2.ab();
                        }
                        hmlVar2.n();
                        icsVar3 = icsVar4;
                    }
                    fdaeVar = fdaeVar2;
                    if (!z4) {
                    }
                    hmlVarC.v(-4834389);
                    hmlVarC.v(-4838828);
                    if (uriA != null) {
                    }
                    hmw hmwVar32 = (hmw) hmlVarC;
                    hmwVar32.ab();
                    ics icsVarA22 = icsVarA.a(icsVar5);
                    if (fdaeVar == null) {
                    }
                    hmwVar.ab();
                    ixm ixmVarA2 = ecz.a(ibw.a, z2);
                    iA = dkus.a(hmg.b(hmlVarC));
                    hxi hxiVarAk2 = hmwVar.ak();
                    ics icsVarB2 = icj.b(hmlVarC, icsVarA22);
                    fdae fdaeVar52 = jbb.a;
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
                        hmlVarC.v(-1445948607);
                        if (uriA == null) {
                        }
                        hmwVar2.ab();
                        if (!z3) {
                        }
                        hmlVar2.n();
                        icsVar3 = icsVar4;
                    }
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dkux
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj2, Object obj3) {
                            ((Integer) obj3).intValue();
                            dkvr dkvrVar2 = dkvrVar;
                            boolean z5 = z;
                            dkvo.c(dkvrVar2, z5, icsVar3, (hml) obj2, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 384;
            icsVar2 = icsVar;
            if ((i3 & 147) == 146) {
                if (i4 == 0) {
                }
                if (!(dkvrVar instanceof dkvp)) {
                }
                ics icsVar52 = icsVarD;
                dkvzVarA = dkvrVar.a();
                Uri uriA2 = dkvzVarA.a();
                if (!(dkvzVarA instanceof dkvv)) {
                }
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        icsVar2 = icsVar;
        if ((i3 & 147) == 146) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(final ede edeVar, final dkvt dkvtVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(594215712);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dkvtVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            dknl dknlVar = new dknl(dkvtVar.c, dkvtVar.d);
            ico icoVar = ics.e;
            h(dkvtVar.a, edeVar.a(icoVar, ibw.e), dkvtVar.b != null, hmlVarC, 3072);
            dknc.g(dknlVar, edeVar.a(efy.d(icoVar, 12.0f), ibw.g), hmlVarC, 0);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkuu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ede edeVar2 = edeVar;
                    int i4 = i;
                    dkvo.d(edeVar2, dkvtVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final ede edeVar, final dkvu dkvuVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1969352288);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dkvuVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            dknk dknkVar = new dknk(dkvuVar.b, new dknj(true), 2);
            ico icoVar = ics.e;
            a(dkvuVar.a, edeVar.a(icoVar, ibw.e), glz.a(hmlVarC).q, false, hmlVarC, 3072, 0);
            dknc.g(dknkVar, edeVar.a(efy.d(icoVar, 12.0f), ibw.g), hmlVarC, 0);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkuy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ede edeVar2 = edeVar;
                    int i4 = i;
                    dkvo.e(edeVar2, dkvuVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(final ede edeVar, final dkvx dkvxVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(835759556);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dkvxVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            long j = ije.a;
            long jF = ijg.f(ije.d(j), ije.c(j), ije.b(j), 0.3f, ije.f(j));
            long j2 = ije.d;
            ico icoVar = ics.e;
            a(dkvs.b, edeVar.a(icoVar, ibw.e), j2, false, hmlVarC, 390, 8);
            String str = dkvxVar.a;
            if (str != null) {
                gvk.c(edeVar.a(efy.d(icoVar, 12.0f), ibw.i), evn.a, jF, 0L, 0.0f, 0.0f, null, hxe.d(-1307453731, new dkvm(str, j2), hmlVarC), hmlVarC, 120);
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkve
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ede edeVar2 = edeVar;
                    int i4 = i;
                    dkvo.f(edeVar2, dkvxVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void g(final ede edeVar, final dkvy dkvyVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(2092948408);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dkvyVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            Float f = dkvyVar.c;
            dknq dknqVar = new dknq(Float.valueOf(f != null ? f.floatValue() : Float.POSITIVE_INFINITY), dkvyVar.d);
            ico icoVar = ics.e;
            h(dkvyVar.a, edeVar.a(icoVar, ibw.e), dkvyVar.b != null, hmlVarC, 3072);
            dknc.g(dknqVar, edeVar.a(efy.d(icoVar, 12.0f), ibw.g), hmlVarC, 0);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkva
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ede edeVar2 = edeVar;
                    int i4 = i;
                    dkvo.g(edeVar2, dkvyVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void h(dkvs dkvsVar, ics icsVar, final boolean z, hml hmlVar, final int i) {
        int i2;
        final dkvs dkvsVar2;
        final ics icsVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1050992813);
        if (i3 == 0) {
            i2 = (true != hmlVarC.B(dkvsVar.ordinal()) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.E(false) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
            dkvsVar2 = dkvsVar;
            icsVar2 = icsVar;
        } else {
            hmlVarC.v(-686773367);
            long j = z ? ije.d : ((ije) hmlVarC.e(gea.a)).i;
            ((hmw) hmlVarC).ab();
            dkvsVar2 = dkvsVar;
            icsVar2 = icsVar;
            a(dkvsVar2, icsVar2, j, false, hmlVarC, i2 & 7294, 0);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkvf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkvs dkvsVar3 = dkvsVar2;
                    ics icsVar3 = icsVar2;
                    int i4 = i;
                    dkvo.h(dkvsVar3, icsVar3, z, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void i(final dkxr dkxrVar, final boolean z, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(86223704);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkxrVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            j(dihi.d(egq.d(icsVar, 1.0f), dkxrVar.c, null, 6), z, hxe.d(1545038536, new dkvi(dkxrVar, z), hmlVarC), hmlVarC, (i2 & 112) | 384);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkvg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkxr dkxrVar2 = dkxrVar;
                    boolean z2 = z;
                    int i4 = i;
                    dkvo.i(dkxrVar2, z2, icsVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void j(final ics icsVar, final boolean z, fdau fdauVar, hml hmlVar, final int i) {
        int i2;
        final fdau fdauVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1469305845);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(fdauVar) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
            fdauVar2 = fdauVar;
        } else {
            int i4 = (i2 << 9) & 458752;
            if (z) {
                hmlVarC.v(-2078536142);
                fdauVar2 = fdauVar;
                dtdn.a(joj.a(icsVar, "rich_card"), null, dtdj.b(n(hmlVarC), 0L, hmlVarC, 14), null, null, fdauVar2, hmlVarC, i4, 26);
                ((hmw) hmlVarC).ab();
            } else {
                hmlVarC.v(-2078334332);
                ics icsVarA = joj.a(icsVar, "rich_card");
                long jO = o(hmlVarC);
                hmlVarC.v(-976332415);
                long jA = dtdu.a(jO, hmlVarC);
                gba gbaVarA = gbb.a(jO, jA, jO, ijg.f(ije.d(jA), ije.c(jA), ije.b(jA), 0.38f, ije.f(jA)), hmlVarC);
                hmlVarC = hmlVarC;
                hmw hmwVar = (hmw) hmlVarC;
                hmwVar.ab();
                fdauVar2 = fdauVar;
                dtdn.c(icsVarA, null, gbaVarA, null, null, fdauVar2, hmlVarC, i4);
                hmwVar.ab();
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkvc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ics icsVar2 = icsVar;
                    boolean z2 = z;
                    int i5 = i;
                    dkvo.j(icsVar2, z2, fdauVar2, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void k(final dkxv dkxvVar, boolean z, boolean z2, ics icsVar, hml hmlVar, final int i) {
        int i2;
        final ics icsVar2;
        final boolean z3;
        final boolean z4;
        dkxvVar.getClass();
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1562106572);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkxvVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z2) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
            icsVar2 = icsVar;
            z3 = z2;
            z4 = z;
        } else {
            hmlVarC.v(5004770);
            int i4 = i2 & 14;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (i4 == 4 || objS == hmk.a) {
                objS = new dkvk(dkxvVar, null);
                hmwVar.af(objS);
            }
            hmwVar.ab();
            hob.g(dkxvVar, (fdat) objS, hmlVarC);
            if (dkxvVar instanceof dkxu) {
                hmlVarC.v(2054146329);
                l((dkxu) dkxvVar, z, z2, icsVar, hmlVarC, i2 & 8176);
                z4 = z;
                z3 = z2;
                icsVar2 = icsVar;
                hmwVar.ab();
            } else {
                icsVar2 = icsVar;
                z3 = z2;
                z4 = z;
                if (!(dkxvVar instanceof dkxr)) {
                    hmlVarC.v(2054144800);
                    hmwVar.ab();
                    throw new fctg();
                }
                hmlVarC.v(2054152918);
                i((dkxr) dkxvVar, z3, icsVar2, hmlVarC, (i2 >> 3) & 1008);
                hmwVar.ab();
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkuw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkxv dkxvVar2 = dkxvVar;
                    boolean z5 = z4;
                    boolean z6 = z3;
                    dkvo.k(dkxvVar2, z5, z6, icsVar2, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void l(final dkxu dkxuVar, final boolean z, final boolean z2, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1603705868);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkxuVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z2) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            j(dihi.d(egq.x(icsVar, 0.0f, 480.0f, 1), dkxuVar.f, null, 6), z2, hxe.d(-812651676, new dkvn(dkxuVar, z2, z), hmlVarC), hmlVarC, ((i2 >> 3) & 112) | 384);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkut
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkxu dkxuVar2 = dkxuVar;
                    boolean z3 = z;
                    boolean z4 = z2;
                    dkvo.l(dkxuVar2, z3, z4, icsVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ ics m(ics icsVar, boolean z, hml hmlVar) {
        hmlVar.v(454748592);
        if (z) {
            icsVar = dkl.a(ics.e, p(hmlVar), ikj.a);
        }
        hmlVar.o();
        return icsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long n(hml hmlVar) {
        hmlVar.v(-2014094095);
        long j = glz.a(hmlVar).F;
        ((hmw) hmlVar).ab();
        return j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long o(hml hmlVar) {
        hmlVar.v(-1160007933);
        long j = glz.a(hmlVar).p;
        ((hmw) hmlVar).ab();
        return j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long p(hml hmlVar) {
        hmlVar.v(-1338134557);
        long j = glz.a(hmlVar).a;
        long jF = ijg.f(ije.d(j), ije.c(j), ije.b(j), 0.3f, ije.f(j));
        hmlVar.o();
        return jF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void q(dkxv dkxvVar, ics icsVar, final boolean z, hml hmlVar, final int i) {
        int i2;
        final dkxv dkxvVar2;
        final ics icsVar2;
        hml hmlVarC = hmlVar.c(303079072);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.D(dkxvVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
            dkxvVar2 = dkxvVar;
            icsVar2 = icsVar;
        } else {
            int i3 = i2 & (-897);
            hmlVarC.t();
            if ((i & 1) == 0 || hmlVarC.G()) {
                z = ((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue();
            } else {
                hmlVarC.s();
            }
            boolean z2 = z;
            hmlVarC.l();
            dkxvVar2 = dkxvVar;
            icsVar2 = icsVar;
            k(dkxvVar2, false, z2, icsVar2, hmlVarC, (i2 & 14) | 48 | ((i3 << 6) & 7168));
            z = z2;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkuz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkxv dkxvVar3 = dkxvVar2;
                    ics icsVar3 = icsVar2;
                    int i4 = i;
                    dkvo.q(dkxvVar3, icsVar3, z, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
