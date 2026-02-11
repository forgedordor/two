package defpackage;

import android.content.res.Resources;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dqa {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dqo dqoVar, final fdae fdaeVar, final fdap fdapVar, ics icsVar, boolean z, fdae fdaeVar2, final fdat fdatVar, hml hmlVar, final int i, final int i2) throws Resources.NotFoundException {
        int i3;
        fdap fdapVar2;
        int i4;
        ics icsVar2;
        int i5;
        int i6;
        final fdae fdaeVar3;
        final boolean z2;
        hpx hpxVarL;
        ics icsVarA;
        int i7 = i2 & 1;
        hml hmlVarC = hmlVar.c(1877873755);
        if (i7 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dqoVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                i3 |= true != hmlVarC.F(fdaeVar) ? 16 : 32;
            }
            if ((i2 & 4) == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    fdapVar2 = fdapVar;
                    i3 |= true != hmlVarC.F(fdapVar2) ? 128 : 256;
                }
                i4 = i2 & 8;
                if (i4 == 0) {
                    if ((i & 3072) == 0) {
                        icsVar2 = icsVar;
                        i3 |= true != hmlVarC.D(icsVar2) ? 1024 : 2048;
                    }
                    i5 = i2 & 16;
                    boolean z3 = i5 != 0;
                    if (i5 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        i3 |= true != hmlVarC.E(z) ? 8192 : 16384;
                    }
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= 196608;
                        fdaeVar3 = fdaeVar2;
                    } else {
                        fdaeVar3 = fdaeVar2;
                        if ((i & 196608) == 0) {
                            i3 |= true != hmlVarC.F(fdaeVar3) ? 65536 : 131072;
                        }
                    }
                    if ((1572864 & i) == 0) {
                        i3 |= true != hmlVarC.F(fdatVar) ? 524288 : 1048576;
                    }
                    if (hmlVarC.J((599187 & i3) == 599186, i3 & 1)) {
                        hmlVarC.s();
                        z2 = z;
                    } else {
                        int i8 = i3 & 14;
                        if (i4 != 0) {
                            icsVar2 = ics.e;
                        }
                        boolean z4 = (!z3) | z;
                        if (i6 != 0) {
                            hmw hmwVar = (hmw) hmlVarC;
                            Object objS = hmwVar.S();
                            if (objS == hmk.a) {
                                objS = new fdae() { // from class: dpx
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        return fctx.a;
                                    }
                                };
                                hmwVar.af(objS);
                            }
                            fdaeVar3 = (fdae) objS;
                        }
                        if (z4) {
                            hmlVarC.v(1788348907);
                            boolean z5 = (458752 & i3) == 131072;
                            boolean z6 = i8 == 4;
                            hmw hmwVar2 = (hmw) hmlVarC;
                            Object objS2 = hmwVar2.S();
                            if ((z5 | z6) || objS2 == hmk.a) {
                                objS2 = new fdap() { // from class: dpy
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj) {
                                        fdaeVar3.invoke();
                                        dqoVar.b(new dqm(((ihs) obj).a));
                                        return fctx.a;
                                    }
                                };
                                hmwVar2.af(objS2);
                            }
                            icsVarA = itf.a(icsVar2, dqd.a, new dqc((fdap) objS2));
                            hmwVar2.ab();
                        } else {
                            hmlVarC.v(1788505767);
                            ((hmw) hmlVarC).ab();
                            icsVarA = icsVar2;
                        }
                        ixm ixmVarA = ecz.a(ibw.a, true);
                        long jB = hmg.b(hmlVarC);
                        long j = jB ^ (jB >>> 32);
                        hmw hmwVar3 = (hmw) hmlVarC;
                        hxi hxiVarAk = hmwVar3.ak();
                        ics icsVarB = icj.b(hmlVarC, icsVarA);
                        fdae fdaeVar4 = jbb.a;
                        hmlVarC.x();
                        if (hmwVar3.z) {
                            hmlVarC.j(fdaeVar4);
                        } else {
                            hmlVarC.z();
                        }
                        int i9 = (int) j;
                        hsk.b(hmlVarC, ixmVarA, jbb.e);
                        hsk.b(hmlVarC, hxiVarAk, jbb.d);
                        fdat fdatVar2 = jbb.f;
                        if (hmwVar3.z || !fdbq.f(hmwVar3.S(), Integer.valueOf(i9))) {
                            Integer numValueOf = Integer.valueOf(i9);
                            hmwVar3.af(numValueOf);
                            hmlVarC.h(numValueOf, fdatVar2);
                        }
                        hsk.b(hmlVarC, icsVarB, jbb.c);
                        fdatVar.a(hmlVarC, Integer.valueOf((i3 >> 18) & 14));
                        b(dqoVar, fdaeVar, null, fdapVar2, hmlVarC, (i3 & 126) | ((i3 << 3) & 7168));
                        hmlVarC.n();
                        z2 = z4;
                    }
                    final fdae fdaeVar5 = fdaeVar3;
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL == null) {
                        final ics icsVar3 = icsVar2;
                        hpxVarL.d = new fdat() { // from class: dpz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj, Object obj2) throws Resources.NotFoundException {
                                ((Integer) obj2).intValue();
                                dqo dqoVar2 = dqoVar;
                                fdae fdaeVar6 = fdaeVar;
                                fdap fdapVar3 = fdapVar;
                                ics icsVar4 = icsVar3;
                                boolean z7 = z2;
                                fdae fdaeVar7 = fdaeVar5;
                                dqa.a(dqoVar2, fdaeVar6, fdapVar3, icsVar4, z7, fdaeVar7, fdatVar, (hml) obj, hpy.a(i | 1), i2);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i3 |= 3072;
                icsVar2 = icsVar;
                i5 = i2 & 16;
                if (i5 != 0) {
                }
                if (i5 == 0) {
                }
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                if ((1572864 & i) == 0) {
                }
                if (hmlVarC.J((599187 & i3) == 599186, i3 & 1)) {
                }
                final fdae fdaeVar52 = fdaeVar3;
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                }
            }
            fdapVar2 = fdapVar;
            i4 = i2 & 8;
            if (i4 == 0) {
            }
            icsVar2 = icsVar;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            if (i5 == 0) {
            }
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            if (hmlVarC.J((599187 & i3) == 599186, i3 & 1)) {
            }
            final fdae fdaeVar522 = fdaeVar3;
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
            }
        }
        if ((i2 & 4) == 0) {
        }
        fdapVar2 = fdapVar;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        icsVar2 = icsVar;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        if (i5 == 0) {
        }
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if (hmlVarC.J((599187 & i3) == 599186, i3 & 1)) {
        }
        final fdae fdaeVar5222 = fdaeVar3;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final dqo dqoVar, final fdae fdaeVar, final ics icsVar, final fdap fdapVar, hml hmlVar, final int i) throws Resources.NotFoundException {
        int i2;
        dqo dqoVar2;
        int i3;
        hml hmlVarC = hmlVar.c(645832757);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.D(dqoVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 16 : 32;
        }
        int i4 = i2 | 384;
        if ((i & 3072) == 0) {
            i4 |= true != hmlVarC.F(fdapVar) ? 1024 : 2048;
        }
        if (hmlVarC.J((i4 & 1171) != 1170, i4 & 1)) {
            icsVar = ics.e;
            dqn dqnVarA = dqoVar.a();
            if (!(dqnVarA instanceof dqm)) {
                hpx hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dpv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) throws Resources.NotFoundException {
                            ((Integer) obj2).intValue();
                            dqo dqoVar3 = dqoVar;
                            fdae fdaeVar2 = fdaeVar;
                            ics icsVar2 = icsVar;
                            dqa.b(dqoVar3, fdaeVar2, icsVar2, fdapVar, (hml) obj, hpy.a(i | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            dqoVar2 = dqoVar;
            i3 = i;
            dqm dqmVar = (dqm) dqnVarA;
            boolean zD = hmlVarC.D(dqmVar);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (zD || objS == hmk.a) {
                objS = new dqf(kjc.c(dqmVar.a));
                hmwVar.af(objS);
            }
            dqz.c((dqf) objS, fdaeVar, icsVar, fdapVar, hmlVarC, i4 & 8176);
        } else {
            dqoVar2 = dqoVar;
            i3 = i;
            hmlVarC.s();
        }
        final ics icsVar2 = icsVar;
        hpx hpxVarL2 = hmlVarC.L();
        if (hpxVarL2 != null) {
            final dqo dqoVar3 = dqoVar2;
            final int i5 = i3;
            hpxVarL2.d = new fdat() { // from class: dpw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) throws Resources.NotFoundException {
                    ((Integer) obj2).intValue();
                    dqo dqoVar4 = dqoVar3;
                    fdae fdaeVar2 = fdaeVar;
                    ics icsVar3 = icsVar2;
                    dqa.b(dqoVar4, fdaeVar2, icsVar3, fdapVar, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
