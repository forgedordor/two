package defpackage;

import androidx.compose.material3.internal.ChildSemanticsNodeElement;
import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gjz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final fdae fdaeVar, ics icsVar, boolean z, ikp ikpVar, gjk gjkVar, final fdat fdatVar, hml hmlVar, final int i, final int i2) {
        fdae fdaeVar2;
        int i3;
        ics icsVar2;
        int i4;
        ikp ikpVar2;
        gjk gjkVarB;
        final boolean z2;
        final ics icsVar3;
        final ikp ikpVar3;
        final gjk gjkVar2;
        hpx hpxVarL;
        ikp ikpVarE;
        boolean z3;
        int i5;
        gjk gjkVar3;
        ikp ikpVar4;
        ics icsVar4;
        int i6 = i2 & 1;
        hml hmlVarC = hmlVar.c(947208840);
        if (i6 != 0) {
            i3 = i | 6;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i & 6) == 0) {
                i3 = (true != hmlVarC.F(fdaeVar2) ? 2 : 4) | i;
            } else {
                i3 = i;
            }
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i4 = i2 & 4;
            boolean z4 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i8 = 1024;
                if ((i2 & 8) == 0) {
                    ikpVar2 = ikpVar;
                    if (hmlVarC.D(ikpVar2)) {
                        i8 = 2048;
                    }
                } else {
                    ikpVar2 = ikpVar;
                }
                i3 |= i8;
            } else {
                ikpVar2 = ikpVar;
            }
            if ((i & 24576) != 0) {
                int i9 = 8192;
                if ((i2 & 16) == 0) {
                    gjkVarB = gjkVar;
                    if (hmlVarC.D(gjkVarB)) {
                        i9 = 16384;
                    }
                } else {
                    gjkVarB = gjkVar;
                }
                i3 |= i9;
            } else {
                gjkVarB = gjkVar;
            }
            if ((i2 & 32) == 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                i3 |= true != hmlVarC.D(null) ? 65536 : 131072;
            }
            if ((1572864 & i) == 0) {
                i3 |= true != hmlVarC.F(fdatVar) ? 524288 : 1048576;
            }
            if (hmlVarC.J((599187 & i3) != 599186, i3 & 1)) {
                hmlVarC.s();
                z2 = z;
                icsVar3 = icsVar2;
                ikpVar3 = ikpVar2;
                gjkVar2 = gjkVarB;
            } else {
                int i10 = i2 & 16;
                int i11 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) == 0 || hmlVarC.G()) {
                    ics icsVar5 = i7 != 0 ? ics.e : icsVar2;
                    boolean z5 = z | (true ^ z4);
                    if (i11 != 0) {
                        i3 &= -7169;
                        ikpVarE = gsc.e(7, hmlVarC);
                    } else {
                        ikpVarE = ikpVar2;
                    }
                    if (i10 != 0) {
                        i3 &= -57345;
                        gjkVarB = gjm.b(glz.a(hmlVarC));
                    }
                    gjk gjkVar4 = gjkVarB;
                    z3 = z5;
                    i5 = 196608;
                    gjkVar3 = gjkVar4;
                    ikpVar4 = ikpVarE;
                    icsVar4 = icsVar5;
                } else {
                    hmlVarC.s();
                    if (i11 != 0) {
                        i3 &= -7169;
                    }
                    if (i10 != 0) {
                        i3 &= -57345;
                    }
                    gjk gjkVar5 = gjkVarB;
                    z3 = z;
                    i5 = 196608;
                    gjkVar3 = gjkVar5;
                    icsVar4 = icsVar2;
                    ikpVar4 = ikpVar2;
                }
                hmlVarC.l();
                int i12 = i3 << 3;
                d(fdaeVar2, icsVar4, z3, ikpVar4, gjkVar3, null, fdatVar, hmlVarC, i5 | (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (i3 & 57344) | (3670016 & i12) | (29360128 & i12));
                icsVar3 = icsVar4;
                z2 = z3;
                ikpVar3 = ikpVar4;
                gjkVar2 = gjkVar3;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: gjw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        fdae fdaeVar3 = fdaeVar;
                        ics icsVar6 = icsVar3;
                        boolean z6 = z2;
                        ikp ikpVar5 = ikpVar3;
                        gjk gjkVar6 = gjkVar2;
                        gjz.a(fdaeVar3, icsVar6, z6, ikpVar5, gjkVar6, fdatVar, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i & 3072) != 0) {
        }
        if ((i & 24576) != 0) {
        }
        if ((i2 & 32) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if (hmlVarC.J((599187 & i3) != 599186, i3 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final fdae fdaeVar, ics icsVar, boolean z, gjk gjkVar, ikp ikpVar, final fdat fdatVar, hml hmlVar, final int i, final int i2) {
        fdae fdaeVar2;
        int i3;
        ics icsVar2;
        int i4;
        gjk gjkVar2;
        ikp ikpVar2;
        final boolean z2;
        final ics icsVar3;
        final gjk gjkVar3;
        final ikp ikpVar3;
        hpx hpxVarL;
        gjk gjkVar4;
        ics icsVar4;
        ikp ikpVarE;
        gjk gjkVar5;
        boolean z3;
        boolean z4 = z;
        int i5 = i2 & 1;
        hml hmlVarC = hmlVar.c(1413012038);
        if (i5 != 0) {
            i3 = i | 6;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i & 6) == 0) {
                i3 = (true != hmlVarC.F(fdaeVar2) ? 2 : 4) | i;
            } else {
                i3 = i;
            }
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i4 = i2 & 4;
            boolean z5 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z4) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i7 = 1024;
                if ((i2 & 8) == 0) {
                    gjkVar2 = gjkVar;
                    if (hmlVarC.D(gjkVar2)) {
                        i7 = 2048;
                    }
                } else {
                    gjkVar2 = gjkVar;
                }
                i3 |= i7;
            } else {
                gjkVar2 = gjkVar;
            }
            if ((i2 & 16) == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                i3 |= true != hmlVarC.D(null) ? 8192 : 16384;
            }
            if ((196608 & i) != 0) {
                int i8 = 65536;
                if ((i2 & 32) == 0) {
                    ikpVar2 = ikpVar;
                    if (hmlVarC.D(ikpVar2)) {
                        i8 = 131072;
                    }
                } else {
                    ikpVar2 = ikpVar;
                }
                i3 |= i8;
            } else {
                ikpVar2 = ikpVar;
            }
            if ((1572864 & i) == 0) {
                i3 |= true != hmlVarC.F(fdatVar) ? 524288 : 1048576;
            }
            if (hmlVarC.J((599187 & i3) != 599186, i3 & 1)) {
                hmlVarC.s();
                z2 = z4;
                icsVar3 = icsVar2;
                gjkVar3 = gjkVar2;
                ikpVar3 = ikpVar2;
            } else {
                int i9 = i2 & 32;
                int i10 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) == 0 || hmlVarC.G()) {
                    ics icsVar5 = i6 != 0 ? ics.e : icsVar2;
                    z4 |= true ^ z5;
                    if (i10 != 0) {
                        i3 &= -7169;
                        long j = ((ije) hmlVarC.e(gea.a)).i;
                        gjk gjkVarA = gjm.a(glz.a(hmlVarC), j);
                        if (!fcts.a(gjkVarA.b, j)) {
                            gjkVarA = gjk.d(gjkVarA, 0L, j, ijg.f(ije.d(j), ije.c(j), ije.b(j), 0.38f, ije.f(j)), 5);
                        }
                        gjkVar4 = gjkVarA;
                    } else {
                        gjkVar4 = gjkVar2;
                    }
                    if (i9 != 0) {
                        i3 &= -458753;
                        z3 = z4;
                        ikpVarE = gsc.e(7, hmlVarC);
                        icsVar4 = icsVar5;
                        gjkVar5 = gjkVar4;
                        hmlVarC.l();
                        int i11 = i3 << 3;
                        c(icsVar4, fdaeVar2, z3, ikpVarE, gjkVar5, fdatVar, hmlVarC, ((i3 >> 6) & 7168) | ((i3 >> 3) & 14) | (i11 & 112) | (i3 & 896) | (57344 & i11) | (458752 & i11) | (i3 & 3670016));
                        icsVar3 = icsVar4;
                        z2 = z3;
                        ikpVar3 = ikpVarE;
                        gjkVar3 = gjkVar5;
                    } else {
                        icsVar4 = icsVar5;
                        ikpVarE = ikpVar2;
                        gjkVar5 = gjkVar4;
                    }
                } else {
                    hmlVarC.s();
                    if (i10 != 0) {
                        i3 &= -7169;
                    }
                    if (i9 != 0) {
                        i3 &= -458753;
                    }
                    icsVar4 = icsVar2;
                    gjkVar5 = gjkVar2;
                    ikpVarE = ikpVar2;
                }
                z3 = z4;
                hmlVarC.l();
                int i112 = i3 << 3;
                c(icsVar4, fdaeVar2, z3, ikpVarE, gjkVar5, fdatVar, hmlVarC, ((i3 >> 6) & 7168) | ((i3 >> 3) & 14) | (i112 & 112) | (i3 & 896) | (57344 & i112) | (458752 & i112) | (i3 & 3670016));
                icsVar3 = icsVar4;
                z2 = z3;
                ikpVar3 = ikpVarE;
                gjkVar3 = gjkVar5;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: gjv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        fdae fdaeVar3 = fdaeVar;
                        ics icsVar6 = icsVar3;
                        boolean z6 = z2;
                        gjk gjkVar6 = gjkVar3;
                        ikp ikpVar4 = ikpVar3;
                        gjz.b(fdaeVar3, icsVar6, z6, gjkVar6, ikpVar4, fdatVar, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i & 3072) != 0) {
        }
        if ((i2 & 16) == 0) {
        }
        if ((196608 & i) != 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if (hmlVarC.J((599187 & i3) != 599186, i3 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: gjm.c():long */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(ics icsVar, final fdae fdaeVar, final boolean z, final ikp ikpVar, final gjk gjkVar, final fdat fdatVar, hml hmlVar, final int i) {
        ics icsVar2;
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1134296466);
        if (i3 == 0) {
            icsVar2 = icsVar;
            i2 = (true != hmlVarC.D(icsVar2) ? 2 : 4) | i;
        } else {
            icsVar2 = icsVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(ikpVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.D(gjkVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.D(null) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 524288 : 1048576;
        }
        int i4 = i2;
        if (hmlVarC.J((599187 & i4) != 599186, i4 & 1)) {
            hmlVarC.v(977030605);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                objS = new ebk();
                hmwVar.af(objS);
            }
            hmwVar.ab();
            ics icsVarA = dli.c(dkl.a(iex.a(egq.l(gks.a(icsVar2), kis.a((gjl.a(0) ? 8.0f : gjl.a(1) ? 16.0f : gjl.a(2) ? 28.0f : 0.0f) + 24.0f, 40.0f)), ikpVar), gjkVar.a(z), ikpVar), (ebk) objS, grb.a(false, 0.0f, 0L, 7), z, null, new jrw(0), fdaeVar, 8).a(new ChildSemanticsNodeElement(new fdap() { // from class: hhw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    return fctx.a;
                }
            }));
            ixm ixmVarA = ecz.a(ibw.e, false);
            int iA = hmg.a(hmlVarC);
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarA);
            fdae fdaeVar2 = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar2);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar2 = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar2);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            hnj.a(gea.a.c(new ije(gjkVar.b(z))), fdatVar, hmlVarC, ((i4 >> 15) & 112) | 8);
            hmlVarC.n();
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            final ics icsVar3 = icsVar2;
            hpxVarL.d = new fdat() { // from class: gjn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ics icsVar4 = icsVar3;
                    fdae fdaeVar3 = fdaeVar;
                    boolean z2 = z;
                    ikp ikpVar2 = ikpVar;
                    gjk gjkVar2 = gjkVar;
                    gjz.c(icsVar4, fdaeVar3, z2, ikpVar2, gjkVar2, fdatVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(final fdae fdaeVar, final ics icsVar, final boolean z, final ikp ikpVar, final gjk gjkVar, final dky dkyVar, final fdat fdatVar, hml hmlVar, final int i) {
        fdae fdaeVar2;
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-171935091);
        if (i3 == 0) {
            fdaeVar2 = fdaeVar;
            i2 = (true != hmlVarC.F(fdaeVar2) ? 2 : 4) | i;
        } else {
            fdaeVar2 = fdaeVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(ikpVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.D(gjkVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.D(dkyVar) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != hmlVarC.D(null) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if (hmlVarC.J((4793491 & i2) != 4793490, 1 & i2)) {
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                objS = new fdap() { // from class: gjt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        jtk.q((jto) obj, 0);
                        return fctx.a;
                    }
                };
                hmwVar.af(objS);
            }
            gvk.e(fdaeVar2, jsh.c(icsVar, false, (fdap) objS), z, ikpVar, gjkVar.a(z), gjkVar.b(z), 0.0f, dkyVar, null, hxe.d(669231714, new gjx(fdatVar), hmlVarC), hmlVarC, 192);
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gju
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    fdae fdaeVar3 = fdaeVar;
                    ics icsVar2 = icsVar;
                    boolean z2 = z;
                    ikp ikpVar2 = ikpVar;
                    gjk gjkVar2 = gjkVar;
                    dky dkyVar2 = dkyVar;
                    gjz.d(fdaeVar3, icsVar2, z2, ikpVar2, gjkVar2, dkyVar2, fdatVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final boolean z, final fdap fdapVar, final ics icsVar, final boolean z2, final ikp ikpVar, final gke gkeVar, final dky dkyVar, final fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        char c;
        ics icsVar2;
        long j;
        long j2;
        long j3;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1118363928);
        if (i3 == 0) {
            i2 = (true != hmlVarC.E(z) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdapVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.E(z2) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.D(ikpVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.D(gkeVar) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != hmlVarC.D(dkyVar) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i2 |= true != hmlVarC.D(null) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if (hmlVarC.J((38347923 & i2) != 38347922, i2 & 1)) {
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = new fdap() { // from class: gjp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        jtk.q((jto) obj2, 1);
                        return fctx.a;
                    }
                };
                hmwVar.af(objS);
            }
            ics icsVarC = jsh.c(icsVar, false, (fdap) objS);
            if (z2) {
                c = 1;
                icsVar2 = icsVarC;
                j = !z ? gkeVar.a : gkeVar.e;
            } else {
                c = 1;
                icsVar2 = icsVarC;
                j = gkeVar.c;
            }
            long j4 = ((ije) hsc.a(new ije(j), hmlVarC).a()).i;
            if (z2) {
                j2 = j4;
                j3 = !z ? gkeVar.b : gkeVar.f;
            } else {
                j2 = j4;
                j3 = gkeVar.d;
            }
            long j5 = ((ije) hsc.a(new ije(j3), hmlVarC).a()).i;
            hwv hwvVarD = hxe.d(1492028158, new gjy(fdatVar), hmlVarC);
            hpt hptVar = gvk.a;
            hmlVarC.v(643420425);
            Object objS2 = hmwVar.S();
            if (objS2 == obj) {
                objS2 = new ebk();
                hmwVar.af(objS2);
            }
            ebk ebkVar = (ebk) objS2;
            hmwVar.ab();
            hpt hptVar2 = gvk.a;
            float f = ((kir) hmlVarC.e(hptVar2)).a + 0.0f;
            hpu[] hpuVarArr = new hpu[2];
            hpuVarArr[0] = gea.a.c(new ije(j5));
            hpuVarArr[c] = hptVar2.c(new kir(f));
            hmlVar2 = hmlVarC;
            hnj.b(hpuVarArr, hxe.d(-1839065134, new gvj(icsVar2, ikpVar, j2, f, dkyVar, z, ebkVar, z2, fdapVar, hwvVarD), hmlVar2), hmlVar2, 56);
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gjq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    boolean z3 = z;
                    fdap fdapVar2 = fdapVar;
                    ics icsVar3 = icsVar;
                    boolean z4 = z2;
                    ikp ikpVar2 = ikpVar;
                    gke gkeVar2 = gkeVar;
                    dky dkyVar2 = dkyVar;
                    gjz.e(z3, fdapVar2, icsVar3, z4, ikpVar2, gkeVar2, dkyVar2, fdatVar, (hml) obj2, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(final fdae fdaeVar, final ics icsVar, boolean z, final ikp ikpVar, final gjk gjkVar, final dky dkyVar, final fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        final boolean z2;
        boolean z3;
        hml hmlVarC = hmlVar.c(-1481353380);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.F(fdaeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= true != hmlVarC.D(ikpVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i3 |= true != hmlVarC.D(gjkVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i3 |= true != hmlVarC.D(dkyVar) ? 65536 : 131072;
        }
        int i4 = i3 | 1572864;
        if ((12582912 & i) == 0) {
            i4 |= true != hmlVarC.F(fdatVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if (hmlVarC.J((4793491 & i4) != 4793490, i4 & 1)) {
            hmlVarC.t();
            if ((i & 1) == 0 || hmlVarC.G()) {
                z3 = true;
            } else {
                hmlVarC.s();
                z3 = z;
            }
            hmlVarC.l();
            hmlVar2 = hmlVarC;
            d(fdaeVar, icsVar, z3, ikpVar, gjkVar, dkyVar, fdatVar, hmlVar2, i4 & 33554430);
            z2 = z3;
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
            z2 = z;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gjo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    fdae fdaeVar2 = fdaeVar;
                    ics icsVar2 = icsVar;
                    boolean z4 = z2;
                    ikp ikpVar2 = ikpVar;
                    gjk gjkVar2 = gjkVar;
                    dky dkyVar2 = dkyVar;
                    gjz.f(fdaeVar2, icsVar2, z4, ikpVar2, gjkVar2, dkyVar2, fdatVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void g(final boolean z, final fdap fdapVar, final ics icsVar, boolean z2, final ikp ikpVar, final gke gkeVar, final dky dkyVar, final fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        final boolean z3;
        boolean z4;
        hml hmlVarC = hmlVar.c(-1703707081);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.E(z) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdapVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            i3 |= true != hmlVarC.D(ikpVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i3 |= true != hmlVarC.D(gkeVar) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i3 |= true != hmlVarC.D(dkyVar) ? 524288 : 1048576;
        }
        int i4 = i3 | 12582912;
        if ((100663296 & i) == 0) {
            i4 |= true != hmlVarC.F(fdatVar) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if (hmlVarC.J((38347923 & i4) != 38347922, i4 & 1)) {
            hmlVarC.t();
            if ((i & 1) == 0 || hmlVarC.G()) {
                z4 = true;
            } else {
                hmlVarC.s();
                z4 = z2;
            }
            hmlVarC.l();
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                objS = new fdap() { // from class: gjr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        jtk.q((jto) obj, 1);
                        return fctx.a;
                    }
                };
                hmwVar.af(objS);
            }
            hmlVar2 = hmlVarC;
            e(z, fdapVar, jsh.c(icsVar, false, (fdap) objS), z4, ikpVar, gkeVar, dkyVar, fdatVar, hmlVar2, i4 & 268434558);
            z3 = z4;
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
            z3 = z2;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gjs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    boolean z5 = z;
                    fdap fdapVar2 = fdapVar;
                    ics icsVar2 = icsVar;
                    boolean z6 = z3;
                    ikp ikpVar2 = ikpVar;
                    gke gkeVar2 = gkeVar;
                    dky dkyVar2 = dkyVar;
                    gjz.g(z5, fdapVar2, icsVar2, z6, ikpVar2, gkeVar2, dkyVar2, fdatVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
