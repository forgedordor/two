package defpackage;

import androidx.compose.material3.ThumbElement;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gvx {
    public static final dgg a = new dgg((byte[]) null);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final boolean z, final fdap fdapVar, final ics icsVar, final boolean z2, final gvu gvuVar, hml hmlVar, final int i) {
        boolean z3;
        int i2;
        ebk ebkVar;
        ics icsVarA;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-263339167);
        if (i3 == 0) {
            z3 = z;
            i2 = (true != hmlVarC.E(z3) ? 2 : 4) | i;
        } else {
            z3 = z;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdapVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.F(null) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.E(z2) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.D(gvuVar) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != hmlVarC.D(null) ? 524288 : 1048576;
        }
        int i4 = i2;
        if (hmlVarC.J((599187 & i4) != 599186, i4 & 1)) {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            hmlVarC.v(1768604058);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                objS = new ebk();
                hmwVar.af(objS);
            }
            ebk ebkVar2 = (ebk) objS;
            hmwVar.ab();
            if (fdapVar != null) {
                ebkVar = ebkVar2;
                icsVarA = euy.a(gks.a(ics.e), z3, ebkVar, null, z2, new jrw(2), fdapVar);
            } else {
                ebkVar = ebkVar2;
                icsVarA = ics.e;
            }
            int i5 = i4 << 3;
            int i6 = i4 >> 6;
            b(egq.i(egq.z(icsVarA, ibw.e, 2), 52.0f, 32.0f), z, z2, gvuVar, ebkVar, gsc.e(7, hmlVarC), hmlVarC, (i6 & 7168) | (i5 & 112) | (i6 & 896) | (i5 & 57344));
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gvv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar2 = (hml) obj;
                    ((Integer) obj2).intValue();
                    boolean z4 = z;
                    fdap fdapVar2 = fdapVar;
                    ics icsVar2 = icsVar;
                    int i7 = i;
                    gvx.a(z4, fdapVar2, icsVar2, z2, gvuVar, hmlVar2, hpy.a(i7 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final ics icsVar, boolean z, boolean z2, final gvu gvuVar, final ebk ebkVar, final ikp ikpVar, hml hmlVar, final int i) {
        int i2;
        final boolean z3;
        final boolean z4;
        long j;
        boolean z5;
        long j2;
        long j3;
        boolean z6;
        boolean z7;
        hmw hmwVar;
        boolean z8;
        int iA;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-670917213);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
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
            i2 |= true != hmlVarC.D(gvuVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.F(null) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.D(ebkVar) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != hmlVarC.D(ikpVar) ? 524288 : 1048576;
        }
        if (hmlVarC.J((599187 & i2) != 599186, i2 & 1)) {
            if (z2) {
                if (z) {
                    j = gvuVar.b;
                    z5 = true;
                } else {
                    j = gvuVar.e;
                    z5 = false;
                }
            } else if (z) {
                j = gvuVar.h;
                z5 = true;
            } else {
                j = gvuVar.k;
                z5 = false;
            }
            long j4 = z2 ? z5 ? gvuVar.a : gvuVar.d : z5 ? gvuVar.g : gvuVar.j;
            ikp ikpVarE = gsc.e(7, hmlVarC);
            if (!z2) {
                j2 = j4;
                if (z5) {
                    j3 = gvuVar.i;
                    z6 = false;
                    z7 = true;
                    ics icsVarA = dkl.a(dkr.c(icsVar, 2.0f, j3, ikpVarE), j, ikpVarE);
                    ixm ixmVarA = ecz.a(ibw.a, false);
                    int iA2 = hmg.a(hmlVarC);
                    hmwVar = (hmw) hmlVarC;
                    hxi hxiVarAk = hmwVar.ak();
                    ics icsVarB = icj.b(hmlVarC, icsVarA);
                    fdae fdaeVar = jbb.a;
                    hmlVarC.x();
                    if (hmwVar.z) {
                    }
                    fdat fdatVar = jbb.e;
                    hsk.b(hmlVarC, ixmVarA, fdatVar);
                    fdat fdatVar2 = jbb.d;
                    hsk.b(hmlVarC, hxiVarAk, fdatVar2);
                    fdat fdatVar3 = jbb.f;
                    if (hmwVar.z) {
                    }
                    Integer numValueOf = Integer.valueOf(iA2);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar3);
                    fdat fdatVar4 = jbb.c;
                    hsk.b(hmlVarC, icsVarB, fdatVar4);
                    boolean z9 = z7;
                    ics icsVarA2 = dkl.a(dnh.a(edf.a.a(ics.e, ibw.d).a(new ThumbElement(ebkVar, z5, gpg.b(2, hmlVarC))), ebkVar, grb.a(false, 20.0f, 0L, 4)), j2, ikpVar);
                    ixm ixmVarA2 = ecz.a(ibw.e, false);
                    iA = hmg.a(hmlVarC);
                    hxi hxiVarAk2 = hmwVar.ak();
                    ics icsVarB2 = icj.b(hmlVarC, icsVarA2);
                    hmlVarC.x();
                    if (hmwVar.z) {
                    }
                    hsk.b(hmlVarC, ixmVarA2, fdatVar);
                    hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
                    if (hmwVar.z) {
                    }
                } else {
                    j3 = gvuVar.l;
                    z6 = false;
                    z7 = false;
                    ics icsVarA3 = dkl.a(dkr.c(icsVar, 2.0f, j3, ikpVarE), j, ikpVarE);
                    ixm ixmVarA3 = ecz.a(ibw.a, false);
                    int iA22 = hmg.a(hmlVarC);
                    hmwVar = (hmw) hmlVarC;
                    hxi hxiVarAk3 = hmwVar.ak();
                    ics icsVarB3 = icj.b(hmlVarC, icsVarA3);
                    fdae fdaeVar2 = jbb.a;
                    hmlVarC.x();
                    if (hmwVar.z) {
                    }
                    fdat fdatVar5 = jbb.e;
                    hsk.b(hmlVarC, ixmVarA3, fdatVar5);
                    fdat fdatVar22 = jbb.d;
                    hsk.b(hmlVarC, hxiVarAk3, fdatVar22);
                    fdat fdatVar32 = jbb.f;
                    if (hmwVar.z) {
                    }
                    Integer numValueOf2 = Integer.valueOf(iA22);
                    hmwVar.af(numValueOf2);
                    hmlVarC.h(numValueOf2, fdatVar32);
                    fdat fdatVar42 = jbb.c;
                    hsk.b(hmlVarC, icsVarB3, fdatVar42);
                    boolean z92 = z7;
                    ics icsVarA22 = dkl.a(dnh.a(edf.a.a(ics.e, ibw.d).a(new ThumbElement(ebkVar, z5, gpg.b(2, hmlVarC))), ebkVar, grb.a(false, 20.0f, 0L, 4)), j2, ikpVar);
                    ixm ixmVarA22 = ecz.a(ibw.e, false);
                    iA = hmg.a(hmlVarC);
                    hxi hxiVarAk22 = hmwVar.ak();
                    ics icsVarB22 = icj.b(hmlVarC, icsVarA22);
                    hmlVarC.x();
                    if (hmwVar.z) {
                    }
                    hsk.b(hmlVarC, ixmVarA22, fdatVar5);
                    hsk.b(hmlVarC, hxiVarAk22, fdatVar22);
                    if (hmwVar.z) {
                    }
                }
            } else if (z5) {
                j2 = j4;
                j3 = gvuVar.c;
                z6 = true;
                z7 = true;
                ics icsVarA32 = dkl.a(dkr.c(icsVar, 2.0f, j3, ikpVarE), j, ikpVarE);
                ixm ixmVarA32 = ecz.a(ibw.a, false);
                int iA222 = hmg.a(hmlVarC);
                hmwVar = (hmw) hmlVarC;
                hxi hxiVarAk32 = hmwVar.ak();
                ics icsVarB32 = icj.b(hmlVarC, icsVarA32);
                fdae fdaeVar22 = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar22);
                }
                fdat fdatVar52 = jbb.e;
                hsk.b(hmlVarC, ixmVarA32, fdatVar52);
                fdat fdatVar222 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk32, fdatVar222);
                fdat fdatVar322 = jbb.f;
                if (hmwVar.z) {
                    z8 = z6;
                    if (!fdbq.f(hmwVar.S(), Integer.valueOf(iA222))) {
                    }
                    fdat fdatVar422 = jbb.c;
                    hsk.b(hmlVarC, icsVarB32, fdatVar422);
                    boolean z922 = z7;
                    ics icsVarA222 = dkl.a(dnh.a(edf.a.a(ics.e, ibw.d).a(new ThumbElement(ebkVar, z5, gpg.b(2, hmlVarC))), ebkVar, grb.a(false, 20.0f, 0L, 4)), j2, ikpVar);
                    ixm ixmVarA222 = ecz.a(ibw.e, false);
                    iA = hmg.a(hmlVarC);
                    hxi hxiVarAk222 = hmwVar.ak();
                    ics icsVarB222 = icj.b(hmlVarC, icsVarA222);
                    hmlVarC.x();
                    if (hmwVar.z) {
                        hmlVarC.j(fdaeVar22);
                    } else {
                        hmlVarC.z();
                    }
                    hsk.b(hmlVarC, ixmVarA222, fdatVar52);
                    hsk.b(hmlVarC, hxiVarAk222, fdatVar222);
                    if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                        Integer numValueOf3 = Integer.valueOf(iA);
                        hmwVar.af(numValueOf3);
                        hmlVarC.h(numValueOf3, fdatVar322);
                    }
                    hsk.b(hmlVarC, icsVarB222, fdatVar422);
                    hmlVarC.v(1236070419);
                    hmwVar.ab();
                    hmlVarC.n();
                    hmlVarC.n();
                    z3 = z8;
                    z4 = z922;
                } else {
                    z8 = z6;
                }
                Integer numValueOf22 = Integer.valueOf(iA222);
                hmwVar.af(numValueOf22);
                hmlVarC.h(numValueOf22, fdatVar322);
                fdat fdatVar4222 = jbb.c;
                hsk.b(hmlVarC, icsVarB32, fdatVar4222);
                boolean z9222 = z7;
                ics icsVarA2222 = dkl.a(dnh.a(edf.a.a(ics.e, ibw.d).a(new ThumbElement(ebkVar, z5, gpg.b(2, hmlVarC))), ebkVar, grb.a(false, 20.0f, 0L, 4)), j2, ikpVar);
                ixm ixmVarA2222 = ecz.a(ibw.e, false);
                iA = hmg.a(hmlVarC);
                hxi hxiVarAk2222 = hmwVar.ak();
                ics icsVarB2222 = icj.b(hmlVarC, icsVarA2222);
                hmlVarC.x();
                if (hmwVar.z) {
                }
                hsk.b(hmlVarC, ixmVarA2222, fdatVar52);
                hsk.b(hmlVarC, hxiVarAk2222, fdatVar222);
                if (hmwVar.z) {
                    Integer numValueOf32 = Integer.valueOf(iA);
                    hmwVar.af(numValueOf32);
                    hmlVarC.h(numValueOf32, fdatVar322);
                    hsk.b(hmlVarC, icsVarB2222, fdatVar4222);
                    hmlVarC.v(1236070419);
                    hmwVar.ab();
                    hmlVarC.n();
                    hmlVarC.n();
                    z3 = z8;
                    z4 = z9222;
                }
            } else {
                j2 = j4;
                j3 = gvuVar.f;
                z7 = false;
                z6 = true;
                ics icsVarA322 = dkl.a(dkr.c(icsVar, 2.0f, j3, ikpVarE), j, ikpVarE);
                ixm ixmVarA322 = ecz.a(ibw.a, false);
                int iA2222 = hmg.a(hmlVarC);
                hmwVar = (hmw) hmlVarC;
                hxi hxiVarAk322 = hmwVar.ak();
                ics icsVarB322 = icj.b(hmlVarC, icsVarA322);
                fdae fdaeVar222 = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                }
                fdat fdatVar522 = jbb.e;
                hsk.b(hmlVarC, ixmVarA322, fdatVar522);
                fdat fdatVar2222 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk322, fdatVar2222);
                fdat fdatVar3222 = jbb.f;
                if (hmwVar.z) {
                }
                Integer numValueOf222 = Integer.valueOf(iA2222);
                hmwVar.af(numValueOf222);
                hmlVarC.h(numValueOf222, fdatVar3222);
                fdat fdatVar42222 = jbb.c;
                hsk.b(hmlVarC, icsVarB322, fdatVar42222);
                boolean z92222 = z7;
                ics icsVarA22222 = dkl.a(dnh.a(edf.a.a(ics.e, ibw.d).a(new ThumbElement(ebkVar, z5, gpg.b(2, hmlVarC))), ebkVar, grb.a(false, 20.0f, 0L, 4)), j2, ikpVar);
                ixm ixmVarA22222 = ecz.a(ibw.e, false);
                iA = hmg.a(hmlVarC);
                hxi hxiVarAk22222 = hmwVar.ak();
                ics icsVarB22222 = icj.b(hmlVarC, icsVarA22222);
                hmlVarC.x();
                if (hmwVar.z) {
                }
                hsk.b(hmlVarC, ixmVarA22222, fdatVar522);
                hsk.b(hmlVarC, hxiVarAk22222, fdatVar2222);
                if (hmwVar.z) {
                }
            }
        } else {
            hmlVarC.s();
            z3 = z2;
            z4 = z;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gvw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar2 = (hml) obj;
                    ((Integer) obj2).intValue();
                    ics icsVar2 = icsVar;
                    boolean z10 = z4;
                    boolean z11 = z3;
                    gvu gvuVar2 = gvuVar;
                    int i4 = i;
                    gvx.b(icsVar2, z10, z11, gvuVar2, ebkVar, ikpVar, hmlVar2, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
