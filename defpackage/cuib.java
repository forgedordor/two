package defpackage;

import org.chromium.net.NetError;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cuib {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final sgd sgdVar, long j, boolean z, fdae fdaeVar, hml hmlVar, final int i, final int i2) {
        int i3;
        final long j2;
        boolean z2;
        fdae fdaeVar2;
        int i4;
        int i5;
        boolean z3;
        final boolean z4;
        boolean z5;
        final fdae fdaeVar3;
        boolean z6;
        final long j3;
        hpx hpxVarL;
        sgdVar.getClass();
        int i6 = i2 & 1;
        hml hmlVarC = hmlVar.c(504968037);
        if (i6 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(sgdVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            int i7 = 16;
            j2 = j;
            if ((i2 & 2) == 0 && hmlVarC.C(j2)) {
                i7 = 32;
            }
            i3 |= i7;
        } else {
            j2 = j;
        }
        if ((i & 384) == 0) {
            int i8 = 128;
            if ((i2 & 4) == 0) {
                z2 = z;
                if (hmlVarC.E(z2)) {
                    i8 = 256;
                }
            } else {
                z2 = z;
            }
            i3 |= i8;
        } else {
            z2 = z;
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                fdaeVar2 = fdaeVar;
                i3 |= true != hmlVarC.F(fdaeVar2) ? 1024 : 2048;
            }
            if ((i3 & 1171) == 1170 || !hmlVarC.I()) {
                i4 = i2 & 4;
                i5 = i2 & 2;
                hmlVarC.t();
                if ((i & 1) != 0 || hmlVarC.G()) {
                    if (i5 != 0) {
                        i3 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                        j2 = glz.a(hmlVarC).p;
                    }
                    if (i4 == 0) {
                        z3 = !dlv.a(hmlVarC);
                        i3 &= -897;
                    } else {
                        z3 = z2;
                    }
                    if (i9 == 0) {
                        fdaeVar3 = null;
                        z4 = z3;
                        z6 = true;
                        int i10 = (i3 & 896) ^ 384;
                        int i11 = (i3 & 112) ^ 48;
                        hmlVarC.l();
                        int i12 = i3 & 14;
                        if (fdaeVar3 != null) {
                            hmlVarC.v(-1767407245);
                            hmlVarC.v(-1746271574);
                            boolean z7 = (i12 == 4 ? z6 : false) | (((i11 <= 32 || !hmlVarC.C(j2)) && (i3 & 48) != 32) ? false : z6);
                            if (i10 > 256) {
                                boolean z8 = z6;
                                if (!hmlVarC.E(z4)) {
                                    z8 = z6;
                                    if ((i3 & 384) != 256) {
                                        z8 = false;
                                    }
                                }
                                boolean z9 = z7 | z8;
                                hmw hmwVar = (hmw) hmlVarC;
                                Object objS = hmwVar.S();
                                if (z9 || objS == hmk.a) {
                                    objS = new fdae() { // from class: cuhw
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            sgdVar.b(j2, z4, sgg.b);
                                            return fctx.a;
                                        }
                                    };
                                    hmwVar.af(objS);
                                }
                                hmwVar.ab();
                                hob.i((fdae) objS, hmlVarC);
                                hmwVar.ab();
                                j3 = j2;
                            }
                        } else {
                            boolean z10 = z6;
                            hmlVarC.v(-1767292824);
                            ije ijeVar = new ije(j2);
                            Boolean boolValueOf = Boolean.valueOf(z4);
                            Object[] objArr = new Object[4];
                            objArr[0] = sgdVar;
                            objArr[z10 ? 1 : 0] = ijeVar;
                            objArr[2] = boolValueOf;
                            objArr[3] = fdaeVar3;
                            hmlVarC.v(-1224400529);
                            boolean z11 = (i12 == 4 ? z10 ? 1 : 0 : false) | (((i11 <= 32 || !hmlVarC.C(j2)) && (i3 & 48) != 32) ? false : z10 ? 1 : 0) | (((i10 <= 256 || !hmlVarC.E(z4)) && (i3 & 384) != 256) ? false : z10 ? 1 : 0);
                            boolean z12 = (i3 & 7168) == 2048 ? z10 ? 1 : 0 : false;
                            hmw hmwVar2 = (hmw) hmlVarC;
                            Object objS2 = hmwVar2.S();
                            if ((z11 || z12) || objS2 == hmk.a) {
                                j3 = j2;
                                objS2 = new fdap() { // from class: cuhx
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj) {
                                        ((hny) obj).getClass();
                                        sgdVar.b(j3, z4, sgg.b);
                                        return new cuhz(fdaeVar3);
                                    }
                                };
                                hmwVar2.af(objS2);
                            } else {
                                j3 = j2;
                            }
                            hmwVar2.ab();
                            hob.d(objArr, (fdap) objS2, hmlVarC);
                            hmwVar2.ab();
                        }
                    } else {
                        z4 = z3;
                        z5 = true;
                    }
                } else {
                    hmlVarC.s();
                    if (i5 != 0) {
                        i3 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                    }
                    if (i4 != 0) {
                        i3 &= -897;
                    }
                    z5 = true;
                    z4 = z2;
                }
                fdaeVar3 = fdaeVar2;
                z6 = z5;
                int i102 = (i3 & 896) ^ 384;
                int i112 = (i3 & 112) ^ 48;
                hmlVarC.l();
                int i122 = i3 & 14;
                if (fdaeVar3 != null) {
                }
            } else {
                hmlVarC.s();
                z4 = z2;
                j3 = j2;
                fdaeVar3 = fdaeVar2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: cuhy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        sgd sgdVar2 = sgdVar;
                        long j4 = j3;
                        boolean z13 = z4;
                        cuib.a(sgdVar2, j4, z13, fdaeVar3, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 3072;
        fdaeVar2 = fdaeVar;
        if ((i3 & 1171) == 1170) {
            i4 = i2 & 4;
            i5 = i2 & 2;
            hmlVarC.t();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                }
                if (i4 == 0) {
                }
                if (i9 == 0) {
                }
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final sgd sgdVar, long j, boolean z, fdae fdaeVar, hml hmlVar, final int i, final int i2) {
        int i3;
        final long j2;
        boolean z2;
        fdae fdaeVar2;
        int i4;
        int i5;
        boolean z3;
        final boolean z4;
        boolean z5;
        final fdae fdaeVar3;
        boolean z6;
        final long j3;
        hpx hpxVarL;
        sgdVar.getClass();
        int i6 = i2 & 1;
        hml hmlVarC = hmlVar.c(866378567);
        if (i6 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(sgdVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            int i7 = 16;
            j2 = j;
            if ((i2 & 2) == 0 && hmlVarC.C(j2)) {
                i7 = 32;
            }
            i3 |= i7;
        } else {
            j2 = j;
        }
        if ((i & 384) == 0) {
            int i8 = 128;
            if ((i2 & 4) == 0) {
                z2 = z;
                if (hmlVarC.E(z2)) {
                    i8 = 256;
                }
            } else {
                z2 = z;
            }
            i3 |= i8;
        } else {
            z2 = z;
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                fdaeVar2 = fdaeVar;
                i3 |= true != hmlVarC.F(fdaeVar2) ? 1024 : 2048;
            }
            if ((i3 & 1171) == 1170 || !hmlVarC.I()) {
                i4 = i2 & 4;
                i5 = i2 & 2;
                hmlVarC.t();
                if ((i & 1) != 0 || hmlVarC.G()) {
                    if (i5 != 0) {
                        i3 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                        j2 = glz.a(hmlVarC).p;
                    }
                    if (i4 == 0) {
                        z3 = !dlv.a(hmlVarC);
                        i3 &= -897;
                    } else {
                        z3 = z2;
                    }
                    if (i9 == 0) {
                        fdaeVar3 = null;
                        z4 = z3;
                        z6 = true;
                        int i10 = (i3 & 896) ^ 384;
                        int i11 = (i3 & 112) ^ 48;
                        hmlVarC.l();
                        int i12 = i3 & 14;
                        if (fdaeVar3 != null) {
                            hmlVarC.v(1825644117);
                            hmlVarC.v(-1746271574);
                            boolean z7 = (i12 == 4 ? z6 : false) | (((i11 <= 32 || !hmlVarC.C(j2)) && (i3 & 48) != 32) ? false : z6);
                            if (i10 > 256) {
                                boolean z8 = z6;
                                if (!hmlVarC.E(z4)) {
                                    z8 = z6;
                                    if ((i3 & 384) != 256) {
                                        z8 = false;
                                    }
                                }
                                boolean z9 = z7 | z8;
                                hmw hmwVar = (hmw) hmlVarC;
                                Object objS = hmwVar.S();
                                if (z9 || objS == hmk.a) {
                                    objS = new fdae() { // from class: cuht
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            sgdVar.a(j2, z4, sgg.b);
                                            return fctx.a;
                                        }
                                    };
                                    hmwVar.af(objS);
                                }
                                hmwVar.ab();
                                hob.i((fdae) objS, hmlVarC);
                                hmwVar.ab();
                                j3 = j2;
                            }
                        } else {
                            boolean z10 = z6;
                            hmlVarC.v(1825754570);
                            ije ijeVar = new ije(j2);
                            Boolean boolValueOf = Boolean.valueOf(z4);
                            Object[] objArr = new Object[4];
                            objArr[0] = sgdVar;
                            objArr[z10 ? 1 : 0] = ijeVar;
                            objArr[2] = boolValueOf;
                            objArr[3] = fdaeVar3;
                            hmlVarC.v(-1224400529);
                            boolean z11 = (i12 == 4 ? z10 ? 1 : 0 : false) | (((i11 <= 32 || !hmlVarC.C(j2)) && (i3 & 48) != 32) ? false : z10 ? 1 : 0) | (((i10 <= 256 || !hmlVarC.E(z4)) && (i3 & 384) != 256) ? false : z10 ? 1 : 0);
                            boolean z12 = (i3 & 7168) == 2048 ? z10 ? 1 : 0 : false;
                            hmw hmwVar2 = (hmw) hmlVarC;
                            Object objS2 = hmwVar2.S();
                            if ((z11 || z12) || objS2 == hmk.a) {
                                j3 = j2;
                                objS2 = new fdap() { // from class: cuhu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj) {
                                        ((hny) obj).getClass();
                                        sgdVar.a(j3, z4, sgg.b);
                                        return new cuia(fdaeVar3);
                                    }
                                };
                                hmwVar2.af(objS2);
                            } else {
                                j3 = j2;
                            }
                            hmwVar2.ab();
                            hob.d(objArr, (fdap) objS2, hmlVarC);
                            hmwVar2.ab();
                        }
                    } else {
                        z4 = z3;
                        z5 = true;
                    }
                } else {
                    hmlVarC.s();
                    if (i5 != 0) {
                        i3 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                    }
                    if (i4 != 0) {
                        i3 &= -897;
                    }
                    z5 = true;
                    z4 = z2;
                }
                fdaeVar3 = fdaeVar2;
                z6 = z5;
                int i102 = (i3 & 896) ^ 384;
                int i112 = (i3 & 112) ^ 48;
                hmlVarC.l();
                int i122 = i3 & 14;
                if (fdaeVar3 != null) {
                }
            } else {
                hmlVarC.s();
                z4 = z2;
                j3 = j2;
                fdaeVar3 = fdaeVar2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: cuhv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        sgd sgdVar2 = sgdVar;
                        long j4 = j3;
                        boolean z13 = z4;
                        cuib.b(sgdVar2, j4, z13, fdaeVar3, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 3072;
        fdaeVar2 = fdaeVar;
        if ((i3 & 1171) == 1170) {
            i4 = i2 & 4;
            i5 = i2 & 2;
            hmlVarC.t();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                }
                if (i4 == 0) {
                }
                if (i9 == 0) {
                }
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }
}
