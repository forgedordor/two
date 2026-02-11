package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dnc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final inz inzVar, final String str, ics icsVar, iby ibyVar, iva ivaVar, float f, ijf ijfVar, hml hmlVar, final int i, final int i2) {
        inz inzVar2;
        int i3;
        ics icsVar2;
        int i4;
        iby ibyVar2;
        int i5;
        iva ivaVar2;
        int i6;
        float f2;
        int i7;
        ijf ijfVar2;
        int i8;
        final ijf ijfVar3;
        final ics icsVar3;
        final iby ibyVar3;
        final float f3;
        hpx hpxVarL;
        int i9;
        iby ibyVar4;
        ics icsVarC;
        int i10 = i2 & 1;
        hml hmlVarC = hmlVar.c(1142754848);
        if (i10 != 0) {
            i3 = i | 6;
            inzVar2 = inzVar;
        } else {
            inzVar2 = inzVar;
            if ((i & 6) == 0) {
                i3 = (true != hmlVarC.F(inzVar2) ? 2 : 4) | i;
            } else {
                i3 = i;
            }
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.D(str) ? 16 : 32;
        }
        int i11 = i2 & 4;
        if (i11 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    ibyVar2 = ibyVar;
                    i3 |= true != hmlVarC.D(ibyVar2) ? 1024 : 2048;
                }
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        ivaVar2 = ivaVar;
                        i3 |= true != hmlVarC.D(ivaVar2) ? 8192 : 16384;
                    }
                    i6 = i2 & 32;
                    if (i6 != 0) {
                        if ((196608 & i) == 0) {
                            f2 = f;
                            i3 |= true != hmlVarC.A(f2) ? 65536 : 131072;
                        }
                        i7 = i2 & 64;
                        if (i7 != 0) {
                            i3 |= 1572864;
                            ijfVar2 = ijfVar;
                        } else {
                            ijfVar2 = ijfVar;
                            if ((i & 1572864) == 0) {
                                i3 |= true != hmlVarC.D(ijfVar2) ? 524288 : 1048576;
                            }
                        }
                        i8 = i3;
                        if (hmlVarC.J((i3 & 599187) != 599186, i8 & 1)) {
                            if (i11 != 0) {
                                icsVar2 = ics.e;
                            }
                            if (i4 != 0) {
                                ibyVar4 = ibw.e;
                                i9 = i5;
                            } else {
                                i9 = i5;
                                ibyVar4 = ibyVar2;
                            }
                            if (i9 != 0) {
                                ivaVar2 = iuz.b;
                            }
                            float f4 = i6 != 0 ? 1.0f : f2;
                            ijf ijfVar4 = i7 != 0 ? null : ijfVar2;
                            if (str != null) {
                                hmlVarC.v(1899233828);
                                int i12 = i8 & 112;
                                ico icoVar = ics.e;
                                hmw hmwVar = (hmw) hmlVarC;
                                Object objS = hmwVar.S();
                                if (i12 == 32 || objS == hmk.a) {
                                    objS = new fdap() { // from class: dmy
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj) {
                                            jto jtoVar = (jto) obj;
                                            jtk.k(jtoVar, str);
                                            jtk.q(jtoVar, 5);
                                            return fctx.a;
                                        }
                                    };
                                    hmwVar.af(objS);
                                }
                                icsVarC = jsh.c(icoVar, false, (fdap) objS);
                                hmwVar.ab();
                            } else {
                                hmlVarC.v(1899392610);
                                ((hmw) hmlVarC).ab();
                                icsVarC = ics.e;
                            }
                            ics icsVarA = iff.a(iex.b(icsVar2.a(icsVarC)), inzVar2, ibyVar4, ivaVar2, f4, ijfVar4, 2);
                            hmw hmwVar2 = (hmw) hmlVarC;
                            Object objS2 = hmwVar2.S();
                            if (objS2 == hmk.a) {
                                objS2 = dnb.a;
                                hmwVar2.af(objS2);
                            }
                            ixm ixmVar = (ixm) objS2;
                            long jB = hmg.b(hmlVarC);
                            long j = jB ^ (jB >>> 32);
                            ics icsVarB = icj.b(hmlVarC, icsVarA);
                            hxi hxiVarAk = hmwVar2.ak();
                            fdae fdaeVar = jbb.a;
                            hmlVarC.x();
                            if (hmwVar2.z) {
                                hmlVarC.j(fdaeVar);
                            } else {
                                hmlVarC.z();
                            }
                            int i13 = (int) j;
                            hsk.b(hmlVarC, ixmVar, jbb.e);
                            hsk.b(hmlVarC, hxiVarAk, jbb.d);
                            hsk.b(hmlVarC, icsVarB, jbb.c);
                            fdat fdatVar = jbb.f;
                            if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(i13))) {
                                Integer numValueOf = Integer.valueOf(i13);
                                hmwVar2.af(numValueOf);
                                hmlVarC.h(numValueOf, fdatVar);
                            }
                            hmlVarC.n();
                            icsVar3 = icsVar2;
                            ibyVar3 = ibyVar4;
                            f3 = f4;
                            ijfVar3 = ijfVar4;
                        } else {
                            hmlVarC.s();
                            ijfVar3 = ijfVar2;
                            icsVar3 = icsVar2;
                            ibyVar3 = ibyVar2;
                            f3 = f2;
                        }
                        final iva ivaVar3 = ivaVar2;
                        hpxVarL = hmlVarC.L();
                        if (hpxVarL != null) {
                            hpxVarL.d = new fdat() { // from class: dmz
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdat
                                public final Object a(Object obj, Object obj2) {
                                    ((Integer) obj2).intValue();
                                    inz inzVar3 = inzVar;
                                    String str2 = str;
                                    ics icsVar4 = icsVar3;
                                    iby ibyVar5 = ibyVar3;
                                    iva ivaVar4 = ivaVar3;
                                    float f5 = f3;
                                    dnc.a(inzVar3, str2, icsVar4, ibyVar5, ivaVar4, f5, ijfVar3, (hml) obj, hpy.a(i | 1), i2);
                                    return fctx.a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i3 |= 196608;
                    f2 = f;
                    i7 = i2 & 64;
                    if (i7 != 0) {
                    }
                    i8 = i3;
                    if (hmlVarC.J((i3 & 599187) != 599186, i8 & 1)) {
                    }
                    final iva ivaVar32 = ivaVar2;
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL != null) {
                    }
                }
                ivaVar2 = ivaVar;
                i6 = i2 & 32;
                if (i6 != 0) {
                }
                f2 = f;
                i7 = i2 & 64;
                if (i7 != 0) {
                }
                i8 = i3;
                if (hmlVarC.J((i3 & 599187) != 599186, i8 & 1)) {
                }
                final iva ivaVar322 = ivaVar2;
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                }
            }
            ibyVar2 = ibyVar;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            ivaVar2 = ivaVar;
            i6 = i2 & 32;
            if (i6 != 0) {
            }
            f2 = f;
            i7 = i2 & 64;
            if (i7 != 0) {
            }
            i8 = i3;
            if (hmlVarC.J((i3 & 599187) != 599186, i8 & 1)) {
            }
            final iva ivaVar3222 = ivaVar2;
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        ibyVar2 = ibyVar;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        ivaVar2 = ivaVar;
        i6 = i2 & 32;
        if (i6 != 0) {
        }
        f2 = f;
        i7 = i2 & 64;
        if (i7 != 0) {
        }
        i8 = i3;
        if (hmlVarC.J((i3 & 599187) != 599186, i8 & 1)) {
        }
        final iva ivaVar32222 = ivaVar2;
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(ijp ijpVar, String str, ics icsVar, iby ibyVar, iva ivaVar, hml hmlVar, int i, int i2) {
        if ((i2 & 4) != 0) {
            icsVar = ics.e;
        }
        ics icsVar2 = icsVar;
        if ((i2 & 8) != 0) {
            ibyVar = ibw.e;
        }
        iby ibyVar2 = ibyVar;
        iva ivaVar2 = (i2 & 16) != 0 ? iuz.b : ivaVar;
        boolean zD = hmlVar.D(ijpVar);
        Object objF = hmlVar.f();
        if (zD || objF == hmk.a) {
            inx inxVar = new inx(ijpVar, (ijpVar.b() & 4294967295L) | (ijpVar.c() << 32));
            inxVar.a = 1;
            hmlVar.y(inxVar);
            objF = inxVar;
        }
        a((inx) objF, str, icsVar2, ibyVar2, ivaVar2, 1.0f, null, hmlVar, i & 65520, 0);
    }
}
