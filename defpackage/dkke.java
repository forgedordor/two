package defpackage;

import android.os.Trace;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkke {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float a(float f) {
        return Math.min(Math.abs(f) / 250.0f, 1.0f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ics b(ics icsVar, dkkr dkkrVar, fdae fdaeVar, iqa iqaVar) {
        return icsVar.a(new ick("com.google.android.libraries.communications.ux.components.message.bubble.addBubbleTouchGestures", dkkrVar, new dkjn(dkkrVar, iqaVar, fdaeVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final dkkr dkkrVar, ics icsVar, boolean z, ddp ddpVar, dklt dkltVar, final fdau fdauVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        int i4;
        int i5;
        dklt dkltVar2;
        fdau fdauVar2;
        int i6;
        int i7;
        int i8;
        ics icsVar3;
        ddp ddpVar2;
        final boolean z2;
        hmw hmwVar;
        Object objS;
        Object obj;
        boolean zE;
        Object objS2;
        boolean z3;
        dkgv dkgvVar;
        float f;
        float fFloatValue;
        ics icsVarA;
        final ddp ddpVar3;
        hml hmlVar2;
        final boolean z4;
        final ics icsVar4;
        int iC;
        hpx hpxVarL;
        boolean z5 = z;
        ddp ddpVarA = ddpVar;
        fdauVar.getClass();
        int i9 = i2 & 1;
        hml hmlVarC = hmlVar.c(-2027190508);
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dkkrVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i4 = i2 & 4;
            boolean z6 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z5) ? 128 : 256;
            }
            if ((i & 3072) == 0) {
                int i11 = 1024;
                if ((i2 & 8) == 0) {
                    if ((i & 4096) == 0 ? hmlVarC.D(ddpVarA) : hmlVarC.F(ddpVarA)) {
                        i11 = 2048;
                    }
                }
                i3 |= i11;
            }
            i5 = i2 & 16;
            if (i5 != 0) {
                if ((i & 24576) == 0) {
                    dkltVar2 = dkltVar;
                    i3 |= true != hmlVarC.D(dkltVar2) ? 8192 : 16384;
                }
                if ((i & 196608) == 0) {
                    fdauVar2 = fdauVar;
                    i6 = 196608;
                    i3 |= true != hmlVarC.F(fdauVar2) ? 65536 : 131072;
                } else {
                    fdauVar2 = fdauVar;
                    i6 = 196608;
                }
                if ((74899 & i3) == 74898 && hmlVarC.I()) {
                    hmlVarC.s();
                    z4 = z5;
                    ddpVar3 = ddpVarA;
                    icsVar4 = icsVar2;
                    hmlVar2 = hmlVarC;
                } else {
                    i7 = i2 & 8;
                    hmlVarC.t();
                    if ((i & 1) != 0 || hmlVarC.G()) {
                        if (i10 != 0) {
                            icsVar2 = ics.e;
                        }
                        z5 &= z6;
                        if (i7 != 0) {
                            i3 &= -7169;
                            ddpVarA = ddq.a(0.0f);
                        }
                        if (i5 == 0) {
                            i8 = i3;
                            dkltVar2 = null;
                            icsVar3 = icsVar2;
                            ddpVar2 = ddpVarA;
                        }
                        boolean z7 = z5;
                        hmlVarC.l();
                        hmlVarC.v(-301947773);
                        dkly dklyVar = dkkrVar.f;
                        z2 = dklyVar != null && ((iC = dklyVar.c()) == 2 || iC == 1);
                        Object[] objArr = new Object[0];
                        hmlVarC.v(1849434622);
                        hmwVar = (hmw) hmlVarC;
                        objS = hmwVar.S();
                        obj = hmk.a;
                        if (objS == obj) {
                            objS = new fdae() { // from class: dkhz
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    return new hpl(false, hsi.a);
                                }
                            };
                            hmwVar.af(objS);
                        }
                        hmwVar.ab();
                        hox hoxVar = (hox) hxy.a(objArr, (fdae) objS, hmlVarC, 48);
                        Object[] objArr2 = new Object[0];
                        hmlVarC.v(5004770);
                        zE = hmlVarC.E(z2);
                        objS2 = hmwVar.S();
                        if (!zE || objS2 == obj) {
                            objS2 = new fdae() { // from class: dkia
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    return new hpl(Boolean.valueOf(z2), hsi.a);
                                }
                            };
                            hmwVar.af(objS2);
                        }
                        hmwVar.ab();
                        z3 = false;
                        dkgn dkgnVar = new dkgn(z2, hoxVar, (hox) hxy.a(objArr2, (fdae) objS2, hmlVarC, 0));
                        hmwVar.ab();
                        hmlVarC.v(1785088668);
                        dkgvVar = dkkrVar.y.b;
                        if (dkgvVar == dkgv.c && o(dkkrVar) && !v(dkkrVar, hmlVarC)) {
                            z3 = true;
                        }
                        hmwVar.ab();
                        if (!z3 && !dkkrVar.h) {
                            fFloatValue = ((Number) ddpVar2.d()).floatValue();
                        } else if (dkgvVar == dkgv.a || !dkkrVar.p) {
                            f = 0.0f;
                            float fFloatValue2 = dkkrVar.h ? 0.0f : ((Number) ddpVar2.d()).floatValue();
                            hmlVarC.v(1785122007);
                            if (dkkrVar.v.d) {
                                ico icoVar = ics.e;
                                hmlVarC.v(1849434622);
                                Object objS3 = hmwVar.S();
                                if (objS3 == obj) {
                                    objS3 = new fdap() { // from class: dkhi
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj2) {
                                            jto jtoVar = (jto) obj2;
                                            jtoVar.getClass();
                                            jtk.L(jtoVar);
                                            return fctx.a;
                                        }
                                    };
                                    hmwVar.af(objS3);
                                }
                                hmwVar.ab();
                                icsVarA = icsVar3.a(jsh.c(icoVar, false, (fdap) objS3));
                            } else {
                                icsVarA = icsVar3;
                            }
                            hmwVar.ab();
                            ddpVar3 = ddpVar2;
                            int i12 = i8 << 3;
                            hmlVar2 = hmlVarC;
                            e(icsVarA, dkkrVar, z7, dkgnVar, ddpVar3, hxe.d(-89562467, new dkiv(dkkrVar, dkltVar2, f, z7, dkgnVar, ddpVar2, fdauVar2, fFloatValue2), hmlVarC), hmlVar2, (i12 & 112) | i6 | (i8 & 896) | 32768 | (i12 & 57344));
                            z4 = z7;
                            icsVar4 = icsVar3;
                        } else {
                            fFloatValue = -((((Number) ddpVar2.d()).floatValue() / (-70.0f)) * (19.0f - dkks.b(dkkrVar)));
                        }
                        f = fFloatValue;
                        float fFloatValue22 = dkkrVar.h ? 0.0f : ((Number) ddpVar2.d()).floatValue();
                        hmlVarC.v(1785122007);
                        if (dkkrVar.v.d) {
                        }
                        hmwVar.ab();
                        ddpVar3 = ddpVar2;
                        int i122 = i8 << 3;
                        hmlVar2 = hmlVarC;
                        e(icsVarA, dkkrVar, z7, dkgnVar, ddpVar3, hxe.d(-89562467, new dkiv(dkkrVar, dkltVar2, f, z7, dkgnVar, ddpVar2, fdauVar2, fFloatValue22), hmlVarC), hmlVar2, (i122 & 112) | i6 | (i8 & 896) | 32768 | (i122 & 57344));
                        z4 = z7;
                        icsVar4 = icsVar3;
                    } else {
                        hmlVarC.s();
                        if (i7 != 0) {
                            i3 &= -7169;
                        }
                    }
                    ddpVar2 = ddpVarA;
                    i8 = i3;
                    icsVar3 = icsVar2;
                    boolean z72 = z5;
                    hmlVarC.l();
                    hmlVarC.v(-301947773);
                    dkly dklyVar2 = dkkrVar.f;
                    if (dklyVar2 != null) {
                        Object[] objArr3 = new Object[0];
                        hmlVarC.v(1849434622);
                        hmwVar = (hmw) hmlVarC;
                        objS = hmwVar.S();
                        obj = hmk.a;
                        if (objS == obj) {
                        }
                        hmwVar.ab();
                        hox hoxVar2 = (hox) hxy.a(objArr3, (fdae) objS, hmlVarC, 48);
                        Object[] objArr22 = new Object[0];
                        hmlVarC.v(5004770);
                        zE = hmlVarC.E(z2);
                        objS2 = hmwVar.S();
                        if (!zE) {
                            objS2 = new fdae() { // from class: dkia
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    return new hpl(Boolean.valueOf(z2), hsi.a);
                                }
                            };
                            hmwVar.af(objS2);
                            hmwVar.ab();
                            z3 = false;
                            dkgn dkgnVar2 = new dkgn(z2, hoxVar2, (hox) hxy.a(objArr22, (fdae) objS2, hmlVarC, 0));
                            hmwVar.ab();
                            hmlVarC.v(1785088668);
                            dkgvVar = dkkrVar.y.b;
                            if (dkgvVar == dkgv.c) {
                                z3 = true;
                            }
                            hmwVar.ab();
                            if (!z3) {
                                if (dkgvVar == dkgv.a) {
                                }
                                f = 0.0f;
                                float fFloatValue222 = dkkrVar.h ? 0.0f : ((Number) ddpVar2.d()).floatValue();
                                hmlVarC.v(1785122007);
                                if (dkkrVar.v.d) {
                                }
                                hmwVar.ab();
                                ddpVar3 = ddpVar2;
                                int i1222 = i8 << 3;
                                hmlVar2 = hmlVarC;
                                e(icsVarA, dkkrVar, z72, dkgnVar2, ddpVar3, hxe.d(-89562467, new dkiv(dkkrVar, dkltVar2, f, z72, dkgnVar2, ddpVar2, fdauVar2, fFloatValue222), hmlVarC), hmlVar2, (i1222 & 112) | i6 | (i8 & 896) | 32768 | (i1222 & 57344));
                                z4 = z72;
                                icsVar4 = icsVar3;
                            }
                        }
                    }
                }
                final dklt dkltVar3 = dkltVar2;
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dkhj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj2, Object obj3) {
                            ((Integer) obj3).intValue();
                            dkkr dkkrVar2 = dkkrVar;
                            ics icsVar5 = icsVar4;
                            boolean z8 = z4;
                            ddp ddpVar4 = ddpVar3;
                            dklt dkltVar4 = dkltVar3;
                            dkke.c(dkkrVar2, icsVar5, z8, ddpVar4, dkltVar4, fdauVar, (hml) obj2, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 24576;
            dkltVar2 = dkltVar;
            if ((i & 196608) == 0) {
            }
            if ((74899 & i3) == 74898) {
                i7 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                    }
                    z5 &= z6;
                    if (i7 != 0) {
                    }
                    if (i5 == 0) {
                        ddpVar2 = ddpVarA;
                        i8 = i3;
                        icsVar3 = icsVar2;
                    }
                    boolean z722 = z5;
                    hmlVarC.l();
                    hmlVarC.v(-301947773);
                    dkly dklyVar22 = dkkrVar.f;
                    if (dklyVar22 != null) {
                    }
                }
            }
            final dklt dkltVar32 = dkltVar2;
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i & 3072) == 0) {
        }
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        dkltVar2 = dkltVar;
        if ((i & 196608) == 0) {
        }
        if ((74899 & i3) == 74898) {
        }
        final dklt dkltVar322 = dkltVar2;
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(final ego egoVar, final dkkr dkkrVar, final boolean z, final fdae fdaeVar, final hox hoxVar, final float f, final fdau fdauVar, hml hmlVar, final int i) {
        int i2;
        iby ibyVar;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1993637418);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(egoVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dkkrVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.D(hoxVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.A(f) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != hmlVarC.F(fdauVar) ? 524288 : 1048576;
        }
        if ((i2 & 599187) == 599186 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            iqa iqaVar = (iqa) hmlVarC.e(jmh.h);
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                objS = new hpf(1.0f);
                hmwVar.af(objS);
            }
            hrg hrgVar = (hrg) objS;
            hmwVar.ab();
            dkgu dkguVar = dkkrVar.y;
            icc iccVar = dkguVar.j.c ? ibw.n : ibw.o;
            dkgv dkgvVar = dkguVar.b;
            ico icoVar = ics.e;
            dkgv dkgvVar2 = dkgv.c;
            ics icsVarA = ien.a(egoVar.a(icoVar, 1.0f, dkgvVar == dkgvVar2 || dkgvVar == dkgv.b), true != dkkrVar.h ? 1.0f : 0.6f);
            int iOrdinal = dkgvVar.ordinal();
            if (iOrdinal == 0) {
                ibyVar = ibw.a;
            } else if (iOrdinal == 1) {
                ibyVar = ibw.b;
            } else {
                if (iOrdinal != 2) {
                    throw new fctg();
                }
                ibyVar = ibw.c;
            }
            ixm ixmVarA = ecz.a(ibyVar, false);
            int iA = dkgw.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarA);
            fdae fdaeVar2 = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar2);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar);
            fdat fdatVar2 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar2);
            fdat fdatVar3 = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar3);
            }
            fdat fdatVar4 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar4);
            ixm ixmVarA2 = egk.a(ecr.a, iccVar, hmlVarC, 0);
            int iA2 = dkgw.a(hmg.b(hmlVarC));
            hxi hxiVarAk2 = hmwVar.ak();
            ics icsVarB2 = icj.b(hmlVarC, icoVar);
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar2);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA2, fdatVar);
            hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                Integer numValueOf2 = Integer.valueOf(iA2);
                hmwVar.af(numValueOf2);
                hmlVarC.h(numValueOf2, fdatVar3);
            }
            hsk.b(hmlVarC, icsVarB2, fdatVar4);
            hmlVarC.v(-289688142);
            if (dkgvVar == dkgvVar2) {
                m(dkguVar.a, dkkrVar.v.d, hmlVarC, 0);
            }
            hmwVar.ab();
            n(((jou) hmlVarC.e(jmh.n)).d() * dkkrVar.v.a, hxe.d(-1204088498, new dkja(dkkrVar, fdaeVar, iqaVar, hoxVar, z, hrgVar, f, fdauVar), hmlVarC), hmlVarC, 48);
            hmlVarC.n();
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkic
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ego egoVar2 = egoVar;
                    dkkr dkkrVar2 = dkkrVar;
                    boolean z2 = z;
                    fdae fdaeVar3 = fdaeVar;
                    hox hoxVar2 = hoxVar;
                    float f2 = f;
                    dkke.d(egoVar2, dkkrVar2, z2, fdaeVar3, hoxVar2, f2, fdauVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final ics icsVar, final dkkr dkkrVar, final boolean z, final dkgn dkgnVar, final ddp ddpVar, final fdau fdauVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1610783045);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dkkrVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(dkgnVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != ((i & 32768) == 0 ? hmlVarC.D(ddpVar) : hmlVarC.F(ddpVar)) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.F(fdauVar) ? 65536 : 131072;
        }
        int i4 = i2;
        if ((74899 & i4) == 74898 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = hob.a(fcyi.a, hmlVarC);
                hmwVar.af(objS);
            }
            final fdjx fdjxVar = (fdjx) objS;
            hmlVarC.v(-1774268244);
            boolean z2 = (((Boolean) dljt.b(hmlVarC).d.invoke()).booleanValue() && z) || (!((Boolean) dljt.b(hmlVarC).d.invoke()).booleanValue() && diho.b(hmlVarC));
            hmwVar.ab();
            ics icsVarF = efy.f(egq.d(icsVar, 1.0f), dkks.b(dkkrVar), dkks.c(dkkrVar), 8.0f, dkks.a(dkkrVar, z2 && dkkrVar.y.g != null));
            if (dkkrVar.q != null) {
                icsVarF = icsVarF.a(idb.a(ics.e, 1.0f));
            }
            ics icsVar2 = icsVarF;
            hmlVarC.v(1849434622);
            Object objS2 = hmwVar.S();
            if (objS2 == obj) {
                objS2 = new ebk();
                hmwVar.af(objS2);
            }
            ebk ebkVar = (ebk) objS2;
            hmwVar.ab();
            hmlVarC.v(-1224400529);
            boolean zE = ((i4 & 112) == 32) | hmlVarC.E(z2) | hmlVarC.F(fdjxVar) | ((57344 & i4) == 16384 || ((i4 & 32768) != 0 && hmlVarC.F(ddpVar)));
            boolean z3 = (i4 & 7168) == 2048;
            Object objS3 = hmwVar.S();
            if ((zE | z3) || objS3 == obj) {
                final boolean z4 = z2;
                fdae fdaeVar = new fdae() { // from class: dkhg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        dkly dklyVar;
                        dkkr dkkrVar2 = dkkrVar;
                        if (!dkke.o(dkkrVar2) || ((dkkrVar2.v.c && z4) || !((dklyVar = dkkrVar2.f) == null || dklyVar.b().isEmpty()))) {
                            dkgnVar.a();
                        } else if (dkkrVar2.s) {
                            fdil.d(fdjxVar, null, null, new dkjb(ddpVar, null), 3);
                        }
                        return fctx.a;
                    }
                };
                hmwVar.af(fdaeVar);
                objS3 = fdaeVar;
            }
            hmwVar.ab();
            ics icsVarC = dli.c(icsVar2, ebkVar, null, false, null, null, (fdae) objS3, 28);
            int i5 = (i4 >> 6) & 7168;
            ixm ixmVarA = edl.a(ecr.c, dkks.d(dkkrVar), hmlVarC, 0);
            int iA = dkgw.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarC);
            fdae fdaeVar2 = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar2);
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
            fdauVar.a(edp.a, hmlVarC, Integer.valueOf(((i5 >> 6) & 112) | 6));
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkhr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    ics icsVar3 = icsVar;
                    dkkr dkkrVar2 = dkkrVar;
                    boolean z5 = z;
                    dkgn dkgnVar2 = dkgnVar;
                    ddp ddpVar2 = ddpVar;
                    dkke.e(icsVar3, dkkrVar2, z5, dkgnVar2, ddpVar2, fdauVar, (hml) obj2, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0297 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0158  */
    /* JADX WARN: Type inference failed for: r14v1, types: [dew, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final dkkr dkkrVar, final boolean z, final dkgn dkgnVar, final ddp ddpVar, ics icsVar, fdau fdauVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        hmw hmwVar;
        Object objS;
        Object obj;
        Object objS2;
        dhk dhkVarC;
        int i4;
        Object objE;
        boolean zD;
        Object objS3;
        boolean zD2;
        Object objS4;
        Object objS5;
        Object obj2;
        int i5;
        boolean zA;
        Object objS6;
        float f;
        Object obj3;
        int iA;
        int iA2;
        dkkp dkkpVar;
        final ddp ddpVar2;
        final boolean z2;
        final dkgn dkgnVar2;
        int i6;
        fdae fdaeVar;
        dkly dklyVar;
        fdau fdauVar2;
        boolean zB;
        final ics icsVar3;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(-2033663752);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dkkrVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= true != hmlVarC.D(dkgnVar) ? 128 : 256;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= true != ((i & 4096) == 0 ? hmlVarC.D(ddpVar) : hmlVarC.F(ddpVar)) ? 1024 : 2048;
        }
        int i7 = i2 & 16;
        if (i7 == 0) {
            if ((i & 24576) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 8192 : 16384;
            }
            if ((196608 & i) == 0) {
                i3 |= true != hmlVarC.F(fdauVar) ? 65536 : 131072;
            }
            if ((74899 & i3) == 74898 || !hmlVarC.I()) {
                ics icsVar4 = i7 == 0 ? ics.e : icsVar2;
                hmlVarC.v(1849434622);
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                obj = hmk.a;
                if (objS == obj) {
                    objS = new hpf(0.0f);
                    hmwVar.af(objS);
                }
                hrg hrgVar = (hrg) objS;
                hmwVar.ab();
                hmlVarC.v(-2082451620);
                hmlVarC.v(1849434622);
                objS2 = hmwVar.S();
                Object obj4 = objS2;
                if (objS2 == obj) {
                    dfw dfwVar = new dfw(hrgVar.a());
                    dfwVar.d(Float.valueOf(0.0f));
                    hmwVar.af(dfwVar);
                    obj4 = dfwVar;
                }
                hmwVar.ab();
                dhkVarC = dhy.c((dfw) obj4, null, hmlVarC, 0, 2);
                dkji dkjiVar = dkji.a;
                dib dibVar = diu.a;
                if (dhkVarC.t()) {
                    hmlVarC.v(1666598288);
                    boolean zD3 = hmlVarC.D(dhkVarC);
                    i4 = 0;
                    objE = hmwVar.S();
                    if (zD3 || objE == obj) {
                        hzg hzgVarA = hzf.a();
                        fdap fdapVarK = hzgVarA != null ? hzgVarA.k() : null;
                        hzg hzgVarB = hzf.b(hzgVarA);
                        try {
                            Object objE2 = dhkVarC.e();
                            hzf.e(hzgVarA, hzgVarB, fdapVarK);
                            hmwVar.af(objE2);
                            objE = objE2;
                        } catch (Throwable th) {
                            hzf.e(hzgVarA, hzgVarB, fdapVarK);
                            throw th;
                        }
                    }
                    hmwVar.ab();
                } else {
                    i4 = 0;
                    hmlVarC.v(1666852333);
                    hmwVar.ab();
                    objE = dhkVarC.e();
                }
                ((Number) objE).floatValue();
                hmlVarC.v(2130560846);
                float fFloatValue = ((Number) hrgVar.a()).floatValue();
                hmwVar.ab();
                Float fValueOf = Float.valueOf(fFloatValue);
                zD = hmlVarC.D(dhkVarC);
                objS3 = hmwVar.S();
                if (!zD || objS3 == hmk.a) {
                    dkjg dkjgVar = new dkjg(dhkVarC);
                    hxn hxnVar = hrp.a;
                    objS3 = new hnt(dkjgVar, null);
                    hmwVar.af(objS3);
                }
                ((Number) ((hsf) objS3).a()).floatValue();
                hmlVarC.v(2130560846);
                float fFloatValue2 = ((Number) hrgVar.a()).floatValue();
                hmwVar.ab();
                Float fValueOf2 = Float.valueOf(fFloatValue2);
                zD2 = hmlVarC.D(dhkVarC);
                objS4 = hmwVar.S();
                if (!zD2 || objS4 == hmk.a) {
                    dkjh dkjhVar = new dkjh(dhkVarC);
                    hxn hxnVar2 = hrp.a;
                    objS4 = new hnt(dkjhVar, null);
                    hmwVar.af(objS4);
                }
                final float fFloatValue3 = ((Number) dhy.f(dhkVarC, fValueOf, fValueOf2, dkjiVar.a(((hsf) objS4).a(), hmlVarC, Integer.valueOf(i4)), dibVar, hmlVarC, 196608).a()).floatValue();
                hmwVar.ab();
                objS5 = hmwVar.S();
                obj2 = hmk.a;
                if (objS5 == obj2) {
                    objS5 = hob.a(fcyi.a, hmlVarC);
                    hmwVar.af(objS5);
                }
                final fdjx fdjxVar = (fdjx) objS5;
                ixm ixmVarA = edl.a(ecr.c, dkks.d(dkkrVar), hmlVarC, i4);
                int iA3 = dkgw.a(hmg.b(hmlVarC));
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icsVar4);
                fdae fdaeVar2 = jbb.a;
                hmlVarC.x();
                ics icsVar5 = icsVar4;
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar2);
                }
                fdat fdatVar = jbb.e;
                hsk.b(hmlVarC, ixmVarA, fdatVar);
                fdat fdatVar2 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk, fdatVar2);
                fdat fdatVar3 = jbb.f;
                if (hmwVar.z) {
                    i5 = iA3;
                    if (!fdbq.f(hmwVar.S(), Integer.valueOf(i5))) {
                    }
                    fdat fdatVar4 = jbb.c;
                    hsk.b(hmlVarC, icsVarB, fdatVar4);
                    ico icoVar = ics.e;
                    hmlVarC.v(5004770);
                    zA = hmlVarC.A(fFloatValue3);
                    objS6 = hmwVar.S();
                    if (zA || objS6 == obj2) {
                        objS6 = new fdap() { // from class: dkhk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj5) {
                                ((kio) obj5).getClass();
                                return new kjb(fdcu.b(fFloatValue3) << 32);
                            }
                        };
                        hmwVar.af(objS6);
                    }
                    hmwVar.ab();
                    ics icsVarA = efs.a(icoVar, (fdap) objS6);
                    if (dkks.f(dkkrVar)) {
                        f = fFloatValue3;
                        obj3 = obj2;
                    } else {
                        f = fFloatValue3;
                        obj3 = obj2;
                        icsVarA = icsVarA.a(efy.i(icoVar, 19.0f, 0.0f, 2));
                    }
                    ixm ixmVarA2 = edl.a(ecr.g(-9.0f), ibw.j, hmlVarC, 6);
                    iA = dkgw.a(hmg.b(hmlVarC));
                    hxi hxiVarAk2 = hmwVar.ak();
                    ics icsVarB2 = icj.b(hmlVarC, icsVarA);
                    hmlVarC.x();
                    if (hmwVar.z) {
                        hmlVarC.z();
                    } else {
                        hmlVarC.j(fdaeVar2);
                    }
                    hsk.b(hmlVarC, ixmVarA2, fdatVar);
                    hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
                    if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                        Integer numValueOf = Integer.valueOf(iA);
                        hmwVar.af(numValueOf);
                        hmlVarC.h(numValueOf, fdatVar3);
                    }
                    hsk.b(hmlVarC, icsVarB2, fdatVar4);
                    edp edpVar = edp.a;
                    ixm ixmVarA3 = egk.a(ecr.a, ibw.o, hmlVarC, 48);
                    iA2 = dkgw.a(hmg.b(hmlVarC));
                    hxi hxiVarAk3 = hmwVar.ak();
                    ics icsVarB3 = icj.b(hmlVarC, icoVar);
                    hmlVarC.x();
                    if (hmwVar.z) {
                        hmlVarC.z();
                    } else {
                        hmlVarC.j(fdaeVar2);
                    }
                    hsk.b(hmlVarC, ixmVarA3, fdatVar);
                    hsk.b(hmlVarC, hxiVarAk3, fdatVar2);
                    if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                        Integer numValueOf2 = Integer.valueOf(iA2);
                        hmwVar.af(numValueOf2);
                        hmlVarC.h(numValueOf2, fdatVar3);
                    }
                    hsk.b(hmlVarC, icsVarB3, fdatVar4);
                    dkkpVar = dkkrVar.v;
                    egp egpVar = egp.a;
                    if (dkkpVar.b) {
                        ddpVar2 = ddpVar;
                        z2 = z;
                        dkgnVar2 = dkgnVar;
                        Object obj5 = obj3;
                        i6 = i3;
                        hmlVarC.v(1502706284);
                        if (!o(dkkrVar) || ((dkkpVar.c && z2) || !((dklyVar = dkkrVar.f) == null || dklyVar.b().isEmpty()))) {
                            int i8 = i6 & 896;
                            hmlVarC.v(1503250737);
                            hmlVarC.v(5004770);
                            Object objS7 = hmwVar.S();
                            if (i8 == 256 || objS7 == obj5) {
                                objS7 = new fdae() { // from class: dkhn
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        dkgnVar2.a();
                                        return fctx.a;
                                    }
                                };
                                hmwVar.af(objS7);
                            }
                            fdaeVar = (fdae) objS7;
                            hmwVar.ab();
                            hmwVar.ab();
                        } else {
                            int i9 = i6 & 7168;
                            boolean z3 = (i6 & 14) == 4;
                            hmlVarC.v(1502969598);
                            hmlVarC.v(-1746271574);
                            boolean zF = z3 | hmlVarC.F(fdjxVar) | (i9 == 2048 || ((i6 & 4096) != 0 && hmlVarC.F(ddpVar2)));
                            Object objS8 = hmwVar.S();
                            if (zF || objS8 == obj5) {
                                objS8 = new fdae() { // from class: dkhm
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        if (dkkrVar.s) {
                                            fdil.d(fdjxVar, null, null, new dkjc(ddpVar2, null), 3);
                                        }
                                        return fctx.a;
                                    }
                                };
                                hmwVar.af(objS8);
                            }
                            fdaeVar = (fdae) objS8;
                            hmwVar.ab();
                            hmwVar.ab();
                        }
                        hmwVar.ab();
                    } else {
                        int i10 = i3 & 7168;
                        int i11 = i3 & 896;
                        boolean z4 = (i3 & 14) == 4;
                        hmlVarC.v(1502419627);
                        hmlVarC.v(-1224400529);
                        boolean zF2 = z4 | (i10 == 2048 || ((i3 & 4096) != 0 && hmlVarC.F(ddpVar))) | (i11 == 256) | hmlVarC.F(fdjxVar);
                        boolean z5 = (i3 & 112) == 32;
                        Object objS9 = hmwVar.S();
                        if ((zF2 || z5) || objS9 == obj3) {
                            z2 = z;
                            i6 = i3;
                            fdae fdaeVar3 = new fdae() { // from class: dkhl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    dkly dklyVar2;
                                    plm.a("MessageBubble#getMessageBubbleOnClick");
                                    dkkr dkkrVar2 = dkkrVar;
                                    ddp ddpVar3 = ddpVar;
                                    dkgn dkgnVar3 = dkgnVar;
                                    fdjx fdjxVar2 = fdjxVar;
                                    try {
                                        if (!dkke.o(dkkrVar2) || ((dkkrVar2.v.c && z2) || !((dklyVar2 = dkkrVar2.f) == null || dklyVar2.b().isEmpty()))) {
                                            dkgnVar3.a();
                                        } else if (dkkrVar2.s) {
                                            fdil.d(fdjxVar2, null, null, new dkjz(ddpVar3, null), 3);
                                        }
                                        Trace.endSection();
                                        return fctx.a;
                                    } catch (Throwable th2) {
                                        Trace.endSection();
                                        throw th2;
                                    }
                                }
                            };
                            ddpVar2 = ddpVar;
                            dkgnVar2 = dkgnVar;
                            hmwVar.af(fdaeVar3);
                            objS9 = fdaeVar3;
                        } else {
                            z2 = z;
                            dkgnVar2 = dkgnVar;
                            i6 = i3;
                            ddpVar2 = ddpVar;
                        }
                        fdaeVar = (fdae) objS9;
                        hmwVar.ab();
                        hmwVar.ab();
                    }
                    fdauVar2 = fdauVar;
                    int i12 = i6 << 3;
                    hmlVarC = hmlVarC;
                    d(egpVar, dkkrVar, z2, fdaeVar, hrgVar, f, hxe.d(-1693340498, new dkjd(dkkrVar, fdauVar2, z2), hmlVarC), hmlVarC, (i12 & 112) | 1597446 | (i12 & 896));
                    hmlVarC.n();
                    hmlVarC.v(-254360724);
                    hmlVarC.v(-254360693);
                    dkgu dkguVar = dkkrVar.y;
                    zB = diho.b(hmlVarC);
                    hmwVar.ab();
                    if (!zB) {
                        p(edpVar, dkguVar.g, dkkpVar.d, hmlVarC, 6);
                    }
                    hmwVar.ab();
                    hmlVarC.n();
                    hmlVarC.n();
                    icsVar3 = icsVar5;
                } else {
                    i5 = iA3;
                }
                Integer numValueOf3 = Integer.valueOf(i5);
                hmwVar.af(numValueOf3);
                hmlVarC.h(numValueOf3, fdatVar3);
                fdat fdatVar42 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar42);
                ico icoVar2 = ics.e;
                hmlVarC.v(5004770);
                zA = hmlVarC.A(fFloatValue3);
                objS6 = hmwVar.S();
                if (zA) {
                    objS6 = new fdap() { // from class: dkhk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj52) {
                            ((kio) obj52).getClass();
                            return new kjb(fdcu.b(fFloatValue3) << 32);
                        }
                    };
                    hmwVar.af(objS6);
                    hmwVar.ab();
                    ics icsVarA2 = efs.a(icoVar2, (fdap) objS6);
                    if (dkks.f(dkkrVar)) {
                    }
                    ixm ixmVarA22 = edl.a(ecr.g(-9.0f), ibw.j, hmlVarC, 6);
                    iA = dkgw.a(hmg.b(hmlVarC));
                    hxi hxiVarAk22 = hmwVar.ak();
                    ics icsVarB22 = icj.b(hmlVarC, icsVarA2);
                    hmlVarC.x();
                    if (hmwVar.z) {
                    }
                    hsk.b(hmlVarC, ixmVarA22, fdatVar);
                    hsk.b(hmlVarC, hxiVarAk22, fdatVar2);
                    if (!hmwVar.z) {
                        Integer numValueOf4 = Integer.valueOf(iA);
                        hmwVar.af(numValueOf4);
                        hmlVarC.h(numValueOf4, fdatVar3);
                        hsk.b(hmlVarC, icsVarB22, fdatVar42);
                        edp edpVar2 = edp.a;
                        ixm ixmVarA32 = egk.a(ecr.a, ibw.o, hmlVarC, 48);
                        iA2 = dkgw.a(hmg.b(hmlVarC));
                        hxi hxiVarAk32 = hmwVar.ak();
                        ics icsVarB32 = icj.b(hmlVarC, icoVar2);
                        hmlVarC.x();
                        if (hmwVar.z) {
                        }
                        hsk.b(hmlVarC, ixmVarA32, fdatVar);
                        hsk.b(hmlVarC, hxiVarAk32, fdatVar2);
                        if (!hmwVar.z) {
                            Integer numValueOf22 = Integer.valueOf(iA2);
                            hmwVar.af(numValueOf22);
                            hmlVarC.h(numValueOf22, fdatVar3);
                            hsk.b(hmlVarC, icsVarB32, fdatVar42);
                            dkkpVar = dkkrVar.v;
                            egp egpVar2 = egp.a;
                            if (dkkpVar.b) {
                            }
                            fdauVar2 = fdauVar;
                            int i122 = i6 << 3;
                            hmlVarC = hmlVarC;
                            d(egpVar2, dkkrVar, z2, fdaeVar, hrgVar, f, hxe.d(-1693340498, new dkjd(dkkrVar, fdauVar2, z2), hmlVarC), hmlVarC, (i122 & 112) | 1597446 | (i122 & 896));
                            hmlVarC.n();
                            hmlVarC.v(-254360724);
                            hmlVarC.v(-254360693);
                            dkgu dkguVar2 = dkkrVar.y;
                            zB = diho.b(hmlVarC);
                            hmwVar.ab();
                            if (!zB) {
                            }
                            hmwVar.ab();
                            hmlVarC.n();
                            hmlVarC.n();
                            icsVar3 = icsVar5;
                        }
                    }
                }
            } else {
                hmlVarC.s();
                dkgnVar2 = dkgnVar;
                ddpVar2 = ddpVar;
                fdauVar2 = fdauVar;
                icsVar3 = icsVar2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                final dkgn dkgnVar3 = dkgnVar2;
                final ddp ddpVar3 = ddpVar2;
                final fdau fdauVar3 = fdauVar2;
                hpxVarL.d = new fdat() { // from class: dkho
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj6, Object obj7) {
                        ((Integer) obj7).intValue();
                        dkkr dkkrVar2 = dkkrVar;
                        boolean z6 = z;
                        dkgn dkgnVar4 = dkgnVar3;
                        ddp ddpVar4 = ddpVar3;
                        ics icsVar6 = icsVar3;
                        dkke.f(dkkrVar2, z6, dkgnVar4, ddpVar4, icsVar6, fdauVar3, (hml) obj6, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 24576;
        icsVar2 = icsVar;
        if ((196608 & i) == 0) {
        }
        if ((74899 & i3) == 74898) {
            if (i7 == 0) {
            }
            hmlVarC.v(1849434622);
            hmwVar = (hmw) hmlVarC;
            objS = hmwVar.S();
            obj = hmk.a;
            if (objS == obj) {
            }
            hrg hrgVar2 = (hrg) objS;
            hmwVar.ab();
            hmlVarC.v(-2082451620);
            hmlVarC.v(1849434622);
            objS2 = hmwVar.S();
            Object obj42 = objS2;
            if (objS2 == obj) {
            }
            hmwVar.ab();
            dhkVarC = dhy.c((dfw) obj42, null, hmlVarC, 0, 2);
            dkji dkjiVar2 = dkji.a;
            dib dibVar2 = diu.a;
            if (dhkVarC.t()) {
            }
            ((Number) objE).floatValue();
            hmlVarC.v(2130560846);
            float fFloatValue4 = ((Number) hrgVar2.a()).floatValue();
            hmwVar.ab();
            Float fValueOf3 = Float.valueOf(fFloatValue4);
            zD = hmlVarC.D(dhkVarC);
            objS3 = hmwVar.S();
            if (!zD) {
                dkjg dkjgVar2 = new dkjg(dhkVarC);
                hxn hxnVar3 = hrp.a;
                objS3 = new hnt(dkjgVar2, null);
                hmwVar.af(objS3);
                ((Number) ((hsf) objS3).a()).floatValue();
                hmlVarC.v(2130560846);
                float fFloatValue22 = ((Number) hrgVar2.a()).floatValue();
                hmwVar.ab();
                Float fValueOf22 = Float.valueOf(fFloatValue22);
                zD2 = hmlVarC.D(dhkVarC);
                objS4 = hmwVar.S();
                if (!zD2) {
                    dkjh dkjhVar2 = new dkjh(dhkVarC);
                    hxn hxnVar22 = hrp.a;
                    objS4 = new hnt(dkjhVar2, null);
                    hmwVar.af(objS4);
                    final float fFloatValue32 = ((Number) dhy.f(dhkVarC, fValueOf3, fValueOf22, dkjiVar2.a(((hsf) objS4).a(), hmlVarC, Integer.valueOf(i4)), dibVar2, hmlVarC, 196608).a()).floatValue();
                    hmwVar.ab();
                    objS5 = hmwVar.S();
                    obj2 = hmk.a;
                    if (objS5 == obj2) {
                    }
                    final fdjx fdjxVar2 = (fdjx) objS5;
                    ixm ixmVarA4 = edl.a(ecr.c, dkks.d(dkkrVar), hmlVarC, i4);
                    int iA32 = dkgw.a(hmg.b(hmlVarC));
                    hxi hxiVarAk4 = hmwVar.ak();
                    ics icsVarB4 = icj.b(hmlVarC, icsVar4);
                    fdae fdaeVar22 = jbb.a;
                    hmlVarC.x();
                    ics icsVar52 = icsVar4;
                    if (hmwVar.z) {
                    }
                    fdat fdatVar5 = jbb.e;
                    hsk.b(hmlVarC, ixmVarA4, fdatVar5);
                    fdat fdatVar22 = jbb.d;
                    hsk.b(hmlVarC, hxiVarAk4, fdatVar22);
                    fdat fdatVar32 = jbb.f;
                    if (hmwVar.z) {
                    }
                    Integer numValueOf32 = Integer.valueOf(i5);
                    hmwVar.af(numValueOf32);
                    hmlVarC.h(numValueOf32, fdatVar32);
                    fdat fdatVar422 = jbb.c;
                    hsk.b(hmlVarC, icsVarB4, fdatVar422);
                    ico icoVar22 = ics.e;
                    hmlVarC.v(5004770);
                    zA = hmlVarC.A(fFloatValue32);
                    objS6 = hmwVar.S();
                    if (zA) {
                    }
                }
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void g(final ics icsVar, final dkkr dkkrVar, final dkly dklyVar, final dklt dkltVar, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1548232062);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dkkrVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(dklyVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(dkltVar) ? 1024 : 2048;
        }
        int i4 = i2;
        if ((i4 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
            hmlVar2 = hmlVarC;
        } else {
            if (dklyVar == null) {
                hpx hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dkhx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            ics icsVar2 = icsVar;
                            dkkr dkkrVar2 = dkkrVar;
                            dkke.g(icsVar2, dkkrVar2, null, dkltVar, (hml) obj, hpy.a(i | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            hmlVar2 = hmlVarC;
            q(dkkrVar, dklyVar, dkltVar, efy.j(icsVar, 0.0f, 4.0f, 0.0f, 0.0f, 13), hmlVar2, (i4 >> 3) & 1022);
        }
        hpx hpxVarL2 = hmlVar2.L();
        if (hpxVarL2 != null) {
            hpxVarL2.d = new fdat() { // from class: dkhy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ics icsVar2 = icsVar;
                    dkkr dkkrVar2 = dkkrVar;
                    dkly dklyVar2 = dklyVar;
                    dkke.g(icsVar2, dkkrVar2, dklyVar2, dkltVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void h(final ede edeVar, evya evyaVar, final fdae fdaeVar, hml hmlVar, final int i) {
        int i2;
        final ede edeVar2;
        final evya evyaVar2;
        final fdae fdaeVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-721244070);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(evyaVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
            edeVar2 = edeVar;
            evyaVar2 = evyaVar;
            fdaeVar2 = fdaeVar;
        } else {
            if (evyaVar == null) {
                hpx hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dkig
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            ede edeVar3 = edeVar;
                            int i4 = i;
                            dkke.h(edeVar3, null, fdaeVar, (hml) obj, hpy.a(i4 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            edeVar2 = edeVar;
            evyaVar2 = evyaVar;
            fdaeVar2 = fdaeVar;
            djoj.a(edeVar2, evyaVar2, true, fdaeVar2, hmlVarC, (i2 & 14) | 384 | (i2 & 112) | ((i2 << 3) & 7168), 0);
            Object objE = hmlVarC.e(lyj.a);
            hmlVarC.v(5004770);
            int i4 = i2 & 896;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (i4 == 256 || objS == hmk.a) {
                objS = new fdap() { // from class: dkih
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        ((hny) obj).getClass();
                        return new dkje(fdaeVar2);
                    }
                };
                hmwVar.af(objS);
            }
            hmwVar.ab();
            hob.c(objE, (fdap) objS, hmlVarC);
        }
        hpx hpxVarL2 = hmlVarC.L();
        if (hpxVarL2 != null) {
            hpxVarL2.d = new fdat() { // from class: dkii
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ede edeVar3 = edeVar2;
                    evya evyaVar3 = evyaVar2;
                    int i5 = i;
                    dkke.h(edeVar3, evyaVar3, fdaeVar2, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void i(final ede edeVar, final dkkr dkkrVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(513315059);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dkkrVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                hpl hplVar = new hpl(null, hsi.a);
                hmwVar.af(hplVar);
                objS = hplVar;
            }
            final hox hoxVar = (hox) objS;
            hmwVar.ab();
            dkny dknyVar = dkkrVar.e;
            if (dknyVar != null) {
                j(hoxVar, dknyVar);
            }
            dkny dknyVar2 = (dkny) hoxVar.a();
            if (dknyVar2 == null) {
                hpx hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dkgy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj2, Object obj3) {
                            ((Integer) obj3).intValue();
                            ede edeVar2 = edeVar;
                            int i4 = i;
                            dkke.i(edeVar2, dkkrVar, (hml) obj2, hpy.a(i4 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            ics icsVarA = edeVar.a(egq.k(ics.e, 0.0f), dkkrVar.y.b == dkgv.a ? ibw.a : ibw.c);
            ixm ixmVarA = ecz.a(ibw.a, false);
            int iA = dkgw.a(hmg.b(hmlVarC));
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
            boolean z = dknyVar == null;
            hmlVarC.v(5004770);
            Object objS2 = hmwVar.S();
            if (objS2 == obj) {
                objS2 = new fdae() { // from class: dkgz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        dkke.j(hoxVar, null);
                        return fctx.a;
                    }
                };
                hmwVar.af(objS2);
            }
            hmwVar.ab();
            dknv.a(dknyVar2, (fdae) objS2, z, hmlVarC, 48);
            hmlVarC.n();
        }
        hpx hpxVarL2 = hmlVarC.L();
        if (hpxVarL2 != null) {
            hpxVarL2.d = new fdat() { // from class: dkha
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    ede edeVar2 = edeVar;
                    int i4 = i;
                    dkke.i(edeVar2, dkkrVar, (hml) obj2, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void j(hox hoxVar, dkny dknyVar) {
        hoxVar.b(dknyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r9v8, types: [dew, java.lang.Object] */
    public static final void k(final ede edeVar, final dkkr dkkrVar, final hox hoxVar, final boolean z, hml hmlVar, final int i) {
        int i2;
        int i3;
        Object objE;
        int i4;
        int i5 = i & 6;
        hml hmlVarC = hmlVar.c(319961404);
        if (i5 == 0) {
            i2 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dkkrVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(hoxVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.E(z) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            if (dkkrVar.n == null || !z) {
                hpx hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dkhp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            ede edeVar2 = edeVar;
                            dkkr dkkrVar2 = dkkrVar;
                            hox hoxVar2 = hoxVar;
                            dkke.k(edeVar2, dkkrVar2, hoxVar2, z, (hml) obj, hpy.a(i | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            hmlVarC.v(-1314083096);
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            Object obj2 = objS;
            if (objS == obj) {
                dfw dfwVar = new dfw(hoxVar.a());
                dfwVar.d(Float.valueOf(0.0f));
                hmwVar.af(dfwVar);
                obj2 = dfwVar;
            }
            hmwVar.ab();
            dhk dhkVarD = dhy.d((dfw) obj2, null, hmlVarC, 0, 2);
            dkjq dkjqVar = dkjq.a;
            dib dibVar = diu.a;
            if (dhkVarD.t()) {
                i3 = 0;
                hmlVarC.v(1666852333);
                hmwVar.ab();
                objE = dhkVarD.e();
            } else {
                i3 = 0;
                hmlVarC.v(1666598288);
                boolean zD = hmlVarC.D(dhkVarD);
                objE = hmwVar.S();
                if (zD || objE == obj) {
                    hzg hzgVarA = hzf.a();
                    fdap fdapVarK = hzgVarA != null ? hzgVarA.k() : null;
                    hzg hzgVarB = hzf.b(hzgVarA);
                    try {
                        Object objE2 = dhkVarD.e();
                        hzf.e(hzgVarA, hzgVarB, fdapVarK);
                        hmwVar.af(objE2);
                        objE = objE2;
                    } catch (Throwable th) {
                        hzf.e(hzgVarA, hzgVarB, fdapVarK);
                        throw th;
                    }
                }
                hmwVar.ab();
            }
            hmlVarC.v(343572223);
            ((Number) ((dfw) objE).b()).floatValue();
            float fFloatValue = ((Number) hoxVar.a()).floatValue();
            hmwVar.ab();
            Float fValueOf = Float.valueOf(fFloatValue);
            boolean zD2 = hmlVarC.D(dhkVarD);
            Object objS2 = hmwVar.S();
            if (zD2 || objS2 == hmk.a) {
                dkjo dkjoVar = new dkjo(dhkVarD);
                hxn hxnVar = hrp.a;
                objS2 = new hnt(dkjoVar, null);
                hmwVar.af(objS2);
            }
            dfw dfwVar2 = (dfw) ((hsf) objS2).a();
            hmlVarC.v(343572223);
            ((Number) dfwVar2.b()).floatValue();
            float fFloatValue2 = ((Number) hoxVar.a()).floatValue();
            hmwVar.ab();
            Float fValueOf2 = Float.valueOf(fFloatValue2);
            boolean zD3 = hmlVarC.D(dhkVarD);
            Object objS3 = hmwVar.S();
            if (zD3 || objS3 == hmk.a) {
                dkjp dkjpVar = new dkjp(dhkVarD);
                hxn hxnVar2 = hrp.a;
                objS3 = new hnt(dkjpVar, null);
                hmwVar.af(objS3);
            }
            int i6 = i3;
            float fFloatValue3 = ((Number) dhy.f(dhkVarD, fValueOf, fValueOf2, dkjqVar.a(((hsf) objS3).a(), hmlVarC, Integer.valueOf(i3)), dibVar, hmlVarC, 196608).a()).floatValue();
            hmwVar.ab();
            hmlVarC.v(-1754725085);
            int i7 = (!o(dkkrVar) || v(dkkrVar, hmlVarC)) ? i6 : 1;
            hmwVar.ab();
            if (i7 != 0) {
                i4 = -60;
            } else {
                i4 = (dkkrVar.y.b == dkgv.a ? -1 : 1) * 60;
            }
            hmlVarC.v(-1754717085);
            int i8 = (!o(dkkrVar) || v(dkkrVar, hmlVarC)) ? i6 : 1;
            hmwVar.ab();
            iby ibyVar = (i8 == 0 && dkkrVar.y.b != dkgv.a) ? ibw.f : ibw.d;
            dtfn.a(djrs.b(djrr.f10do, hmlVarC), null, efy.d(edeVar.a(egq.k(dkl.a(ien.a(efs.c(ics.e, i4, 0.0f, 2), fFloatValue3), glz.a(hmlVarC).a, evn.a), 40.0f), ibyVar), 8.0f), glz.a(hmlVarC).b, hmlVarC, 48, 0);
        }
        hpx hpxVarL2 = hmlVarC.L();
        if (hpxVarL2 != null) {
            hpxVarL2.d = new fdat() { // from class: dkhq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    ede edeVar2 = edeVar;
                    dkkr dkkrVar2 = dkkrVar;
                    hox hoxVar2 = hoxVar;
                    dkke.k(edeVar2, dkkrVar2, hoxVar2, z, (hml) obj3, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void l(final dkgu dkguVar, hml hmlVar, final int i) {
        int i2;
        hml hmlVarC = hmlVar.c(341341535);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.D(dkguVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            dkzl dkzlVar = dkguVar.h;
            if (dkzlVar != null) {
                dkzk.a(dkzlVar, true != dkguVar.e ? 0.0f : 162.0f, dkkg.c(0.0f, dkguVar.j.b && dkguVar.b != dkgv.b, dkguVar.a != null, hmlVarC, 1), dkgo.a(dkks.g(dkguVar)), hmlVarC, 0);
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkib
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i3 = i;
                    dkke.l(dkguVar, (hml) obj, hpy.a(i3 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:61:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(dkkt dkktVar, final boolean z, hml hmlVar, final int i) {
        int i2;
        long j;
        ebk ebkVar;
        int iA;
        final dkkt dkktVar2 = dkktVar;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1737591410);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkktVar2) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            if (dkktVar2 == null) {
                hpx hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dkhs
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            int i4 = i;
                            dkke.m(null, z, (hml) obj, hpy.a(i4 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            if (((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue()) {
                hmlVarC.v(1640116193);
                j = glz.a(hmlVarC).A;
                ((hmw) hmlVarC).ab();
            } else {
                hmlVarC.v(1640169265);
                j = glz.a(hmlVarC).H;
                ((hmw) hmlVarC).ab();
            }
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = new ebk();
                hmwVar.af(objS);
            }
            ebk ebkVar2 = (ebk) objS;
            hmwVar.ab();
            hmlVarC.v(-916899441);
            ico icoVar = ics.e;
            icoVar.getClass();
            hmlVarC.v(1005712476);
            hmlVarC.v(1849434622);
            Object objS2 = hmwVar.S();
            if (objS2 == obj) {
                objS2 = ddq.a(0.0f);
                hmwVar.af(objS2);
            }
            ddp ddpVar = (ddp) objS2;
            hmwVar.ab();
            dew dewVarD = glz.b(hmlVarC).d();
            fctx fctxVar = fctx.a;
            hmlVarC.v(-1633490746);
            boolean zF = hmlVarC.F(ddpVar) | hmlVarC.F(dewVarD);
            Object objS3 = hmwVar.S();
            if (zF || objS3 == obj) {
                objS3 = new dkfu(ddpVar, dewVarD, null);
                hmwVar.af(objS3);
            }
            hmwVar.ab();
            hob.g(fctxVar, (fdat) objS3, hmlVarC);
            float fFloatValue = ((Number) ddpVar.d()).floatValue();
            ics icsVarA = ifj.a(icoVar, fFloatValue, fFloatValue);
            hmwVar.ab();
            ics icsVarA2 = egq.a(icsVarA, 48.0f, 40.0f);
            fdae fdaeVar = dkktVar2.c;
            ics icsVarF = efy.f(dli.c(icsVarA2, ebkVar2, null, false, null, null, fdaeVar, 28), 8.0f, 2.0f, 8.0f, 2.0f);
            if (z) {
                hmlVarC.v(1849434622);
                Object objS4 = hmwVar.S();
                if (objS4 == obj) {
                    objS4 = new fdap() { // from class: dkht
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            jto jtoVar = (jto) obj2;
                            jtoVar.getClass();
                            jtk.z(jtoVar, 3.0f);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS4);
                }
                hmwVar.ab();
                icsVarF = icsVarF.a(jsh.c(icoVar, false, (fdap) objS4));
            }
            hmwVar.ab();
            iby ibyVar = ibw.e;
            ixm ixmVarA = ecz.a(ibyVar, false);
            int iA2 = dkgw.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarF);
            fdae fdaeVar2 = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar2);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar);
            fdat fdatVar2 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar2);
            fdat fdatVar3 = jbb.f;
            if (hmwVar.z) {
                ebkVar = ebkVar2;
            } else {
                ebkVar = ebkVar2;
                if (!fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                }
                fdat fdatVar4 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar4);
                ics icsVarH = egq.h(icoVar, 36.0f);
                evm evmVar = evn.a;
                ics icsVarC = dkr.c(dli.c(dihi.b(dihi.a(iex.a(icsVarH, evmVar), dkktVar2.b, true)), ebkVar, grb.a(false, 0.0f, 0L, 7), false, null, null, fdaeVar, 28), 1.0f, j, evmVar);
                ixm ixmVarA2 = ecz.a(ibyVar, false);
                iA = dkgw.a(hmg.b(hmlVarC));
                hxi hxiVarAk2 = hmwVar.ak();
                ics icsVarB2 = icj.b(hmlVarC, icsVarC);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar2);
                }
                hsk.b(hmlVarC, ixmVarA2, fdatVar);
                hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar3);
                }
                hsk.b(hmlVarC, icsVarB2, fdatVar4);
                dkktVar2 = dkktVar;
                dtfn.a(djrs.b(dkktVar2.a, hmlVarC), null, egq.k(icoVar, 22.0f), glz.a(hmlVarC).f, hmlVarC, 384, 0);
                hmlVarC.n();
                hmlVarC.n();
            }
            Integer numValueOf2 = Integer.valueOf(iA2);
            hmwVar.af(numValueOf2);
            hmlVarC.h(numValueOf2, fdatVar3);
            fdat fdatVar42 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar42);
            ics icsVarH2 = egq.h(icoVar, 36.0f);
            evm evmVar2 = evn.a;
            ics icsVarC2 = dkr.c(dli.c(dihi.b(dihi.a(iex.a(icsVarH2, evmVar2), dkktVar2.b, true)), ebkVar, grb.a(false, 0.0f, 0L, 7), false, null, null, fdaeVar, 28), 1.0f, j, evmVar2);
            ixm ixmVarA22 = ecz.a(ibyVar, false);
            iA = dkgw.a(hmg.b(hmlVarC));
            hxi hxiVarAk22 = hmwVar.ak();
            ics icsVarB22 = icj.b(hmlVarC, icsVarC2);
            hmlVarC.x();
            if (hmwVar.z) {
            }
            hsk.b(hmlVarC, ixmVarA22, fdatVar);
            hsk.b(hmlVarC, hxiVarAk22, fdatVar2);
            if (!hmwVar.z) {
                Integer numValueOf3 = Integer.valueOf(iA);
                hmwVar.af(numValueOf3);
                hmlVarC.h(numValueOf3, fdatVar3);
                hsk.b(hmlVarC, icsVarB22, fdatVar42);
                dkktVar2 = dkktVar;
                dtfn.a(djrs.b(dkktVar2.a, hmlVarC), null, egq.k(icoVar, 22.0f), glz.a(hmlVarC).f, hmlVarC, 384, 0);
                hmlVarC.n();
                hmlVarC.n();
            }
        }
        hpx hpxVarL2 = hmlVarC.L();
        if (hpxVarL2 != null) {
            hpxVarL2.d = new fdat() { // from class: dkhu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    dkkt dkktVar3 = dkktVar2;
                    int i4 = i;
                    dkke.m(dkktVar3, z, (hml) obj2, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void n(final float f, final fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        fdatVar.getClass();
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1255066995);
        if (i3 == 0) {
            i2 = (true != hmlVarC.A(f) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hnj.a(jmh.n.c(new dkjf(hmlVarC, f)), fdatVar, hmlVarC, (i2 & 112) | 8);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkid
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    float f2 = f;
                    int i4 = i;
                    dkke.n(f2, fdatVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean o(dkkr dkkrVar) {
        dkgu dkguVar = dkkrVar.y;
        return dkguVar.j.b && dkguVar.b != dkgv.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void p(final edp edpVar, final dirx dirxVar, final boolean z, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(2127771273);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(edpVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dirxVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            if (dirxVar == null) {
                hpx hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dkik
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            edp edpVar2 = edpVar;
                            int i4 = i;
                            dkke.p(edpVar2, null, z, (hml) obj, hpy.a(i4 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            hmlVarC.v(383771512);
            ico icoVar = ics.e;
            ics icsVarJ = efy.j(edp.a(icoVar, ibw.l), 0.0f, 0.0f, 0.0f, 2.0f, 7);
            if (diho.b(hmlVarC)) {
                icsVarJ = icsVarJ.a(efs.c(icoVar, 0.0f, -9.0f, 1));
            }
            if (z) {
                hmlVarC.v(1849434622);
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                if (objS == hmk.a) {
                    objS = new fdap() { // from class: dkil
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            jto jtoVar = (jto) obj;
                            jtoVar.getClass();
                            jtk.z(jtoVar, 2.0f);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                }
                hmwVar.ab();
                icsVarJ = icsVarJ.a(jsh.c(icoVar, false, (fdap) objS));
            }
            ((hmw) hmlVarC).ab();
            dirw.p(dirxVar, icsVarJ, hmlVarC, 0);
        }
        hpx hpxVarL2 = hmlVarC.L();
        if (hpxVarL2 != null) {
            hpxVarL2.d = new fdat() { // from class: dkgx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    edp edpVar2 = edpVar;
                    dirx dirxVar2 = dirxVar;
                    int i4 = i;
                    dkke.p(edpVar2, dirxVar2, z, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void q(final dkkr dkkrVar, final dkly dklyVar, final dklt dkltVar, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        final dkkr dkkrVar2;
        final dkly dklyVar2;
        final dklt dkltVar2;
        final ics icsVar2;
        final int i3;
        int i4 = i & 6;
        hml hmlVarC = hmlVar.c(-26539395);
        if (i4 == 0) {
            i2 = (true != hmlVarC.D(dkkrVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dklyVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(dkltVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
            dkkrVar2 = dkkrVar;
            dklyVar2 = dklyVar;
            dkltVar2 = dkltVar;
            icsVar2 = icsVar;
            i3 = i;
        } else {
            if (dklyVar.b().isEmpty()) {
                hpx hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dkie
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            dkkr dkkrVar3 = dkkrVar;
                            dkly dklyVar3 = dklyVar;
                            dklt dkltVar3 = dkltVar;
                            dkke.q(dkkrVar3, dklyVar3, dkltVar3, icsVar, (hml) obj, hpy.a(i | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            dkkrVar2 = dkkrVar;
            dklyVar2 = dklyVar;
            dkltVar2 = dkltVar;
            icsVar2 = icsVar;
            i3 = i;
            int i5 = i2 >> 3;
            boolean z = dkkrVar2.o;
            ics icsVarC = ics.e;
            if (!z) {
                icsVarC = dihi.c(icsVarC);
            }
            ics icsVarA = icsVarC.a(icsVar2);
            ixm ixmVarA = egk.a(ecr.a, ibw.o, hmlVarC, 48);
            int iA = dkgw.a(hmg.b(hmlVarC));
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
            int i6 = i5 & 14;
            hsk.b(hmlVarC, icsVarB, jbb.c);
            if (dkltVar2 != null) {
                hmlVarC.v(365948122);
                dklo.b(dklyVar2, dkltVar2, hmlVarC, i5 & 126, 0);
                hmwVar.ab();
            } else {
                hmlVarC.v(366000109);
                dklo.b(dklyVar2, null, hmlVarC, i6, 2);
                hmwVar.ab();
            }
            hmlVarC.n();
        }
        hpx hpxVarL2 = hmlVarC.L();
        if (hpxVarL2 != null) {
            hpxVarL2.d = new fdat() { // from class: dkif
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkkr dkkrVar3 = dkkrVar2;
                    dkly dklyVar3 = dklyVar2;
                    dklt dkltVar3 = dkltVar2;
                    dkke.q(dkkrVar3, dklyVar3, dkltVar3, icsVar2, (hml) obj, hpy.a(i3 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void r(dkkr dkkrVar, dklt dkltVar, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        ics icsVarA;
        final dkkr dkkrVar2 = dkkrVar;
        final dklt dkltVar2 = dkltVar;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1575306430);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkkrVar2) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dkltVar2) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            final dkly dklyVar = dkkrVar2.y.f;
            if (dklyVar == null) {
                hpx hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dkhb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            dkkr dkkrVar3 = dkkrVar2;
                            dklt dkltVar3 = dkltVar2;
                            int i4 = i;
                            dkke.r(dkkrVar3, dkltVar3, icsVar, (hml) obj, hpy.a(i4 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            dkku dkkuVar = (dkku) dklyVar;
            boolean z = dkkuVar.c != null;
            final fdci fdciVar = new fdci();
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                hmlVar2 = hmlVarC;
                objS = fdvf.a(new kjb(0L));
                hmwVar.af(objS);
            } else {
                hmlVar2 = hmlVarC;
            }
            hmwVar.ab();
            fdciVar.a = (fduf) objS;
            Object objS2 = hmwVar.S();
            if (objS2 == obj) {
                hmlVarC = hmlVar2;
                objS2 = hob.a(fcyi.a, hmlVarC);
                hmwVar.af(objS2);
            } else {
                hmlVarC = hmlVar2;
            }
            final fdjx fdjxVar = (fdjx) objS2;
            hmlVarC.v(1849434622);
            Object objS3 = hmwVar.S();
            if (objS3 == obj) {
                hpl hplVar = new hpl(null, hsi.a);
                hmwVar.af(hplVar);
                objS3 = hplVar;
            }
            final hox hoxVar = (hox) objS3;
            hmwVar.ab();
            hmlVarC.v(-2040973308);
            if (z) {
                ics icsVarC = ijn.c(egq.e(ics.e, 40.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, 0, 520191);
                hmlVarC.v(1849434622);
                Object objS4 = hmwVar.S();
                if (objS4 == obj) {
                    objS4 = new fdau() { // from class: dkhc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdau
                        public final Object a(Object obj2, Object obj3, Object obj4) {
                            ixp ixpVar = (ixp) obj2;
                            ixk ixkVar = (ixk) obj3;
                            ixpVar.getClass();
                            ixkVar.getClass();
                            long j = ((kil) obj4).a;
                            int iEp = ixpVar.ep(48.0f);
                            final iyl iylVarE = ixkVar.e(kil.m(j, 0, 0, iEp, iEp, 3));
                            return ixpVar.ej(iylVarE.a, iylVarE.b, fcvp.a, new fdap() { // from class: dkij
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj5) {
                                    iyk iykVar = (iyk) obj5;
                                    iykVar.getClass();
                                    iykVar.s(iylVarE, 0, kin.f(iykVar, -4.0f), 0.0f);
                                    return fctx.a;
                                }
                            });
                        }
                    };
                    hmwVar.af(objS4);
                }
                hmwVar.ab();
                icsVarA = icsVar.a(iwl.a(icsVarC, (fdau) objS4));
            } else {
                icsVarA = icsVar;
            }
            hmwVar.ab();
            ixm ixmVarA = ecz.a(ibw.a, false);
            int iA = dkgw.a(hmg.b(hmlVarC));
            int i4 = i2;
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
            hmlVarC.v(-1568087892);
            hmlVarC.v(-1568113412);
            float f = true != z ? 12.0f : 0.0f;
            ico icoVar = ics.e;
            ics icsVarJ = efy.j(icoVar, 0.0f, f, 0.0f, 0.0f, 13);
            if (z && dkkuVar.b.b) {
                ics icsVarA2 = ixy.a(egq.e(icoVar, 48.0f), new fdap() { // from class: dkhd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        ivy ivyVar = (ivy) obj2;
                        ivyVar.getClass();
                        ((fduf) fdciVar.a).f(new kjb(kjc.c(ivz.b(ivyVar))));
                        return fctx.a;
                    }
                });
                hmlVarC.v(1849434622);
                Object objS5 = hmwVar.S();
                if (objS5 == obj) {
                    objS5 = new ebk();
                    hmwVar.af(objS5);
                }
                hmwVar.ab();
                icsVarJ = icsVarJ.a(dli.c(icsVarA2, (ebk) objS5, null, false, null, null, new fdae() { // from class: dkhe
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        dkly dklyVar2 = dklyVar;
                        dkku dkkuVar2 = (dkku) dklyVar2;
                        fdap fdapVar = dkkuVar2.c;
                        fdci fdciVar2 = fdciVar;
                        if (fdapVar != null) {
                            fdapVar.invoke(((fduf) fdciVar2.a).c());
                        }
                        if (dkkuVar2.d != null) {
                            hox hoxVar2 = hoxVar;
                            fdlr fdlrVar = (fdlr) hoxVar2.a();
                            if (fdlrVar != null) {
                                fdlrVar.t(null);
                            }
                            hoxVar2.b(fdil.d(fdjxVar, null, null, new dkkd(dklyVar2, (fduf) fdciVar2.a, null), 3));
                        }
                        return fctx.a;
                    }
                }, 28));
            }
            hmwVar.ab();
            if (z && !dkkuVar.b.b) {
                ics icsVarE = egq.e(icoVar, 48.0f);
                hmlVarC.v(1849434622);
                Object objS6 = hmwVar.S();
                if (objS6 == obj) {
                    objS6 = new ebk();
                    hmwVar.af(objS6);
                }
                ebk ebkVar = (ebk) objS6;
                hmwVar.ab();
                hmlVarC.v(5004770);
                boolean zD = hmlVarC.D(dklyVar);
                Object objS7 = hmwVar.S();
                if (zD || objS7 == obj) {
                    objS7 = new fdae() { // from class: dkhf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fdap fdapVar = ((dkku) dklyVar).c;
                            if (fdapVar != null) {
                                fdapVar.invoke(null);
                            }
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS7);
                }
                hmwVar.ab();
                icsVarJ = icsVarJ.a(dli.c(icsVarE, ebkVar, null, false, null, null, (fdae) objS7, 28));
            }
            hmwVar.ab();
            dkltVar2 = dkltVar;
            dkkrVar2 = dkkrVar;
            q(dkkrVar2, dklyVar, dkltVar2, efy.j(icsVarJ, 0.0f, 0.0f, 0.0f, 4.0f, 7), hmlVarC, (i4 & 14) | ((i4 << 3) & 896));
            hmlVarC.n();
        }
        hpx hpxVarL2 = hmlVarC.L();
        if (hpxVarL2 != null) {
            hpxVarL2.d = new fdat() { // from class: dkhh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    dkkr dkkrVar3 = dkkrVar2;
                    dklt dkltVar3 = dkltVar2;
                    int i5 = i;
                    dkke.r(dkkrVar3, dkltVar3, icsVar, (hml) obj2, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean v(dkkr dkkrVar, hml hmlVar) {
        hmlVar.v(655456768);
        boolean z = false;
        if (dkkrVar.v.c && diho.b(hmlVar)) {
            z = true;
        }
        hmlVar.o();
        return z;
    }
}
