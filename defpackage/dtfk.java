package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtfk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final fdae fdaeVar, ics icsVar, boolean z, ikp ikpVar, final gjk gjkVar, final fdat fdatVar, hml hmlVar, final int i, final int i2) {
        fdae fdaeVar2;
        int i3;
        ics icsVar2;
        int i4;
        boolean z2;
        int i5;
        ikp ikpVar2;
        ics icsVar3;
        final ics icsVar4;
        final boolean z3;
        final ikp ikpVar3;
        hpx hpxVarL;
        boolean z4 = z;
        fdaeVar.getClass();
        int i6 = i2 & 1;
        hml hmlVarC = hmlVar.c(-239788390);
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
            z2 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z4) ? 128 : 256;
            }
            if ((i & 3072) == 0) {
                i3 |= 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= true != hmlVarC.D(gjkVar) ? 8192 : 16384;
            }
            i5 = i3 | 196608;
            if ((1572864 & i) == 0) {
                i5 |= true != hmlVarC.F(fdatVar) ? 524288 : 1048576;
            }
            if ((599187 & i5) == 599186 || !hmlVarC.I()) {
                hmlVarC.t();
                if ((i & 1) != 0 || hmlVarC.G()) {
                    ics icsVar5 = i7 == 0 ? ics.e : icsVar2;
                    z4 |= true ^ z2;
                    hmlVarC.v(-1002735619);
                    ikp ikpVarB = dtgs.b(7, hmlVarC);
                    ((hmw) hmlVarC).ab();
                    ikpVar2 = ikpVarB;
                    icsVar3 = icsVar5;
                } else {
                    hmlVarC.s();
                    ikpVar2 = ikpVar;
                    icsVar3 = icsVar2;
                }
                boolean z5 = z4;
                hmlVarC.l();
                gjz.a(fdaeVar2, icsVar3, z5, ikpVar2, gjkVar, fdatVar, hmlVarC, i5 & 4187134, 0);
                icsVar4 = icsVar3;
                z3 = z5;
                ikpVar3 = ikpVar2;
            } else {
                hmlVarC.s();
                z3 = z4;
                icsVar4 = icsVar2;
                ikpVar3 = ikpVar;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dtfi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        fdae fdaeVar3 = fdaeVar;
                        ics icsVar6 = icsVar4;
                        boolean z6 = z3;
                        ikp ikpVar4 = ikpVar3;
                        gjk gjkVar2 = gjkVar;
                        dtfk.a(fdaeVar3, icsVar6, z6, ikpVar4, gjkVar2, fdatVar, (hml) obj, hpy.a(i | 1), i2);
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
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        i5 = i3 | 196608;
        if ((1572864 & i) == 0) {
        }
        if ((599187 & i5) == 599186) {
            hmlVarC.t();
            if ((i & 1) != 0) {
                if (i7 == 0) {
                }
                z4 |= true ^ z2;
                hmlVarC.v(-1002735619);
                ikp ikpVarB2 = dtgs.b(7, hmlVarC);
                ((hmw) hmlVarC).ab();
                ikpVar2 = ikpVarB2;
                icsVar3 = icsVar5;
                boolean z52 = z4;
                hmlVarC.l();
                gjz.a(fdaeVar2, icsVar3, z52, ikpVar2, gjkVar, fdatVar, hmlVarC, i5 & 4187134, 0);
                icsVar4 = icsVar3;
                z3 = z52;
                ikpVar3 = ikpVar2;
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final fdae fdaeVar, ics icsVar, boolean z, gjk gjkVar, ikp ikpVar, final fdat fdatVar, hml hmlVar, final int i, final int i2) {
        fdae fdaeVar2;
        int i3;
        ics icsVar2;
        int i4;
        boolean z2;
        gjk gjkVar2;
        ikp ikpVar2;
        int i5;
        int i6;
        gjk gjkVarB;
        ikp ikpVar3;
        boolean z3;
        gjk gjkVar3;
        ics icsVar3;
        final ics icsVar4;
        final boolean z4;
        final gjk gjkVar4;
        final ikp ikpVar4;
        hpx hpxVarL;
        fdaeVar.getClass();
        fdatVar.getClass();
        int i7 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1600044516);
        if (i7 != 0) {
            i3 = i | 6;
            fdaeVar2 = fdaeVar;
        } else if ((i & 6) == 0) {
            fdaeVar2 = fdaeVar;
            i3 = (true != hmlVarC.F(fdaeVar2) ? 2 : 4) | i;
        } else {
            fdaeVar2 = fdaeVar;
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i4 = i2 & 4;
            z2 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i9 = 1024;
                if ((i2 & 8) == 0) {
                    gjkVar2 = gjkVar;
                    if (hmlVarC.D(gjkVar2)) {
                        i9 = 2048;
                    }
                } else {
                    gjkVar2 = gjkVar;
                }
                i3 |= i9;
            } else {
                gjkVar2 = gjkVar;
            }
            if ((i2 & 16) == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                i3 |= true != hmlVarC.D(null) ? 8192 : 16384;
            }
            if ((196608 & i) != 0) {
                int i10 = 65536;
                if ((i2 & 32) == 0) {
                    ikpVar2 = ikpVar;
                    if (hmlVarC.D(ikpVar2)) {
                        i10 = 131072;
                    }
                } else {
                    ikpVar2 = ikpVar;
                }
                i3 |= i10;
            } else {
                ikpVar2 = ikpVar;
            }
            if ((1572864 & i) == 0) {
                i3 |= true != hmlVarC.F(fdatVar) ? 524288 : 1048576;
            }
            if ((599187 & i3) == 599186 || !hmlVarC.I()) {
                i5 = i2 & 32;
                i6 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) != 0 || hmlVarC.G()) {
                    ics icsVar5 = i8 == 0 ? ics.e : icsVar2;
                    boolean z5 = z | (true ^ z2);
                    if (i6 == 0) {
                        i3 &= -7169;
                        gjkVarB = dtfh.b(0L, 0L, 0L, hmlVarC, 15);
                    } else {
                        gjkVarB = gjkVar2;
                    }
                    if (i5 == 0) {
                        hmlVarC.v(-1129505105);
                        ikp ikpVarB = dtgs.b(7, hmlVarC);
                        ((hmw) hmlVarC).ab();
                        i3 &= -458753;
                        z3 = z5;
                        gjkVar3 = gjkVarB;
                        icsVar3 = icsVar5;
                        ikpVar3 = ikpVarB;
                    } else {
                        ikpVar3 = ikpVar;
                        z3 = z5;
                        gjkVar3 = gjkVarB;
                        icsVar3 = icsVar5;
                    }
                } else {
                    hmlVarC.s();
                    if (i6 != 0) {
                        i3 &= -7169;
                    }
                    if (i5 != 0) {
                        i3 &= -458753;
                    }
                    z3 = z;
                    gjkVar3 = gjkVar2;
                    ikpVar3 = ikpVar2;
                    icsVar3 = icsVar2;
                }
                hmlVarC.l();
                gjz.b(fdaeVar2, icsVar3, z3, gjkVar3, ikpVar3, fdatVar, hmlVarC, i3 & 4194302, 0);
                icsVar4 = icsVar3;
                z4 = z3;
                gjkVar4 = gjkVar3;
                ikpVar4 = ikpVar3;
            } else {
                hmlVarC.s();
                z4 = z;
                icsVar4 = icsVar2;
                gjkVar4 = gjkVar2;
                ikpVar4 = ikpVar2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dtfj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        fdae fdaeVar3 = fdaeVar;
                        ics icsVar6 = icsVar4;
                        boolean z6 = z4;
                        gjk gjkVar5 = gjkVar4;
                        ikp ikpVar5 = ikpVar4;
                        dtfk.b(fdaeVar3, icsVar6, z6, gjkVar5, ikpVar5, fdatVar, (hml) obj, hpy.a(i | 1), i2);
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
        if ((599187 & i3) == 599186) {
            i5 = i2 & 32;
            i6 = i2 & 8;
            hmlVarC.t();
            if ((i & 1) != 0) {
                if (i8 == 0) {
                }
                boolean z52 = z | (true ^ z2);
                if (i6 == 0) {
                }
                if (i5 == 0) {
                }
                hmlVarC.l();
                gjz.b(fdaeVar2, icsVar3, z3, gjkVar3, ikpVar3, fdatVar, hmlVarC, i3 & 4194302, 0);
                icsVar4 = icsVar3;
                z4 = z3;
                gjkVar4 = gjkVar3;
                ikpVar4 = ikpVar3;
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }
}
