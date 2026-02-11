package defpackage;

import com.android.vcard.VCardConfig;
import org.chromium.net.NetError;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class eig {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(ics icsVar, ejy ejyVar, egc egcVar, boolean z, ecq ecqVar, ibx ibxVar, dvj dvjVar, boolean z2, dop dopVar, final fdap fdapVar, hml hmlVar, final int i, final int i2) {
        ics icsVar2;
        int i3;
        ejy ejyVarA;
        egc egdVar;
        int i4;
        ecq ecqVar2;
        int i5;
        ibx ibxVar2;
        int i6;
        fdap fdapVar2;
        hml hmlVar2;
        final dvj dvjVar2;
        final ics icsVar3;
        final ejy ejyVar2;
        final egc egcVar2;
        final ecq ecqVar3;
        final ibx ibxVar3;
        final boolean z3;
        final dop dopVar2;
        final boolean z4;
        hpx hpxVarL;
        dvj dvjVarA;
        dop dopVarA;
        int i7;
        boolean z5;
        boolean z6 = z;
        int i8 = i2 & 1;
        hml hmlVarC = hmlVar.c(53695811);
        if (i8 != 0) {
            i3 = i | 6;
            icsVar2 = icsVar;
        } else if ((i & 6) == 0) {
            icsVar2 = icsVar;
            i3 = (true != hmlVarC.D(icsVar2) ? 2 : 4) | i;
        } else {
            icsVar2 = icsVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            int i9 = 16;
            if ((i2 & 2) == 0) {
                ejyVarA = ejyVar;
                if (hmlVarC.D(ejyVarA)) {
                    i9 = 32;
                }
            } else {
                ejyVarA = ejyVar;
            }
            i3 |= i9;
        } else {
            ejyVarA = ejyVar;
        }
        int i10 = i2 & 4;
        if (i10 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                egdVar = egcVar;
                i3 |= true != hmlVarC.D(egdVar) ? 128 : 256;
            }
            i4 = i2 & 8;
            boolean z7 = i4 != 0;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= true != hmlVarC.E(z6) ? 1024 : 2048;
            }
            if ((i & 24576) != 0) {
                int i11 = 8192;
                if ((i2 & 16) == 0) {
                    ecqVar2 = ecqVar;
                    if (hmlVarC.D(ecqVar2)) {
                        i11 = 16384;
                    }
                } else {
                    ecqVar2 = ecqVar;
                }
                i3 |= i11;
            } else {
                ecqVar2 = ecqVar;
            }
            i5 = i2 & 32;
            if (i5 != 0) {
                if ((196608 & i) == 0) {
                    ibxVar2 = ibxVar;
                    i3 |= true != hmlVarC.D(ibxVar2) ? 65536 : 131072;
                }
                if ((1572864 & i) == 0) {
                    i3 |= 524288;
                }
                i6 = i3 | 12582912;
                if ((100663296 & i) == 0) {
                    i6 = i3 | 46137344;
                }
                if ((805306368 & i) == 0) {
                    fdapVar2 = fdapVar;
                    i6 |= true != hmlVarC.F(fdapVar2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                } else {
                    fdapVar2 = fdapVar;
                }
                if (hmlVarC.J((i6 & 306783379) != 306783378, i6 & 1)) {
                    int i12 = i2 & 16;
                    int i13 = i2 & 2;
                    hmlVarC.t();
                    if ((i & 1) == 0 || hmlVarC.G()) {
                        if (i8 != 0) {
                            icsVar2 = ics.e;
                        }
                        if (i13 != 0) {
                            i6 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                            ejyVarA = ekb.a(0, hmlVarC, 3);
                        }
                        if (i10 != 0) {
                            egdVar = new egd(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        z6 &= z7;
                        if (i12 != 0) {
                            i6 &= -57345;
                            ecqVar2 = !z6 ? ecr.c : ecr.d;
                        }
                        if (i5 != 0) {
                            ibxVar2 = ibw.j;
                        }
                        dvjVarA = dxb.a(hmlVarC);
                        dopVarA = dor.a(hmlVarC);
                        i7 = i6 & (-238551041);
                        z5 = true;
                    } else {
                        hmlVarC.s();
                        if (i13 != 0) {
                            i6 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                        }
                        if (i12 != 0) {
                            i6 &= -57345;
                        }
                        i7 = i6 & (-238551041);
                        dvjVarA = dvjVar;
                        z5 = z2;
                        dopVarA = dopVar;
                    }
                    boolean z8 = z6;
                    ics icsVar4 = icsVar2;
                    ejy ejyVar3 = ejyVarA;
                    ecq ecqVar4 = ecqVar2;
                    ibx ibxVar4 = ibxVar2;
                    egc egcVar3 = egdVar;
                    hmlVarC.l();
                    hmlVar2 = hmlVarC;
                    eiz.a(icsVar4, ejyVar3, egcVar3, z8, true, dvjVarA, z5, dopVarA, ibxVar4, ecqVar4, null, null, fdapVar2, hmlVar2, (i7 & 14) | 24576 | (i7 & 112) | (i7 & 896) | (i7 & 7168) | ((i7 >> 3) & 3670016) | ((i7 << 12) & 1879048192), ((i7 >> 12) & 14) | ((i7 >> 18) & 7168), 6400);
                    icsVar3 = icsVar4;
                    ejyVar2 = ejyVar3;
                    egcVar2 = egcVar3;
                    z4 = z8;
                    dvjVar2 = dvjVarA;
                    z3 = z5;
                    dopVar2 = dopVarA;
                    ibxVar3 = ibxVar4;
                    ecqVar3 = ecqVar4;
                } else {
                    hmlVar2 = hmlVarC;
                    hmlVar2.s();
                    dvjVar2 = dvjVar;
                    icsVar3 = icsVar2;
                    ejyVar2 = ejyVarA;
                    egcVar2 = egdVar;
                    ecqVar3 = ecqVar2;
                    ibxVar3 = ibxVar2;
                    z3 = z2;
                    dopVar2 = dopVar;
                    z4 = z6;
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: eie
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            ics icsVar5 = icsVar3;
                            ejy ejyVar4 = ejyVar2;
                            egc egcVar4 = egcVar2;
                            boolean z9 = z4;
                            ecq ecqVar5 = ecqVar3;
                            ibx ibxVar5 = ibxVar3;
                            dvj dvjVar3 = dvjVar2;
                            boolean z10 = z3;
                            dop dopVar3 = dopVar2;
                            eig.a(icsVar5, ejyVar4, egcVar4, z9, ecqVar5, ibxVar5, dvjVar3, z10, dopVar3, fdapVar, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 196608;
            ibxVar2 = ibxVar;
            if ((1572864 & i) == 0) {
            }
            i6 = i3 | 12582912;
            if ((100663296 & i) == 0) {
            }
            if ((805306368 & i) == 0) {
            }
            if (hmlVarC.J((i6 & 306783379) != 306783378, i6 & 1)) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        egdVar = egcVar;
        i4 = i2 & 8;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i & 24576) != 0) {
        }
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        ibxVar2 = ibxVar;
        if ((1572864 & i) == 0) {
        }
        i6 = i3 | 12582912;
        if ((100663296 & i) == 0) {
        }
        if ((805306368 & i) == 0) {
        }
        if (hmlVarC.J((i6 & 306783379) != 306783378, i6 & 1)) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(ics icsVar, ejy ejyVar, egc egcVar, eci eciVar, icc iccVar, dvj dvjVar, boolean z, dop dopVar, final fdap fdapVar, hml hmlVar, final int i, final int i2) {
        ics icsVar2;
        int i3;
        ejy ejyVarA;
        egc egdVar;
        eci eciVar2;
        int i4;
        icc iccVar2;
        dvj dvjVarA;
        int i5;
        fdap fdapVar2;
        hml hmlVar2;
        final ics icsVar3;
        final ejy ejyVar2;
        final egc egcVar2;
        final eci eciVar3;
        final icc iccVar3;
        final dvj dvjVar2;
        final boolean z2;
        final dop dopVar2;
        hpx hpxVarL;
        ics icsVar4;
        dop dopVarA;
        int i6;
        boolean z3;
        int i7 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1884325601);
        if (i7 != 0) {
            i3 = i | 6;
            icsVar2 = icsVar;
        } else if ((i & 6) == 0) {
            icsVar2 = icsVar;
            i3 = (true != hmlVarC.D(icsVar2) ? 2 : 4) | i;
        } else {
            icsVar2 = icsVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            int i8 = 16;
            if ((i2 & 2) == 0) {
                ejyVarA = ejyVar;
                if (hmlVarC.D(ejyVarA)) {
                    i8 = 32;
                }
            } else {
                ejyVarA = ejyVar;
            }
            i3 |= i8;
        } else {
            ejyVarA = ejyVar;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                egdVar = egcVar;
                i3 |= true != hmlVarC.D(egdVar) ? 128 : 256;
            }
            if ((i2 & 8) == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= true != hmlVarC.E(false) ? 1024 : 2048;
            }
            if ((i & 24576) != 0) {
                int i10 = 8192;
                if ((i2 & 16) == 0) {
                    eciVar2 = eciVar;
                    if (hmlVarC.D(eciVar2)) {
                        i10 = 16384;
                    }
                } else {
                    eciVar2 = eciVar;
                }
                i3 |= i10;
            } else {
                eciVar2 = eciVar;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    iccVar2 = iccVar;
                    i3 |= true != hmlVarC.D(iccVar2) ? 65536 : 131072;
                }
                if ((1572864 & i) == 0) {
                    int i11 = 524288;
                    if ((i2 & 64) == 0) {
                        dvjVarA = dvjVar;
                        if (hmlVarC.D(dvjVarA)) {
                            i11 = 1048576;
                        }
                    } else {
                        dvjVarA = dvjVar;
                    }
                    i3 |= i11;
                } else {
                    dvjVarA = dvjVar;
                }
                i5 = 12582912 | i3;
                if ((100663296 & i) == 0) {
                    i5 = i3 | 46137344;
                }
                if ((805306368 & i) == 0) {
                    fdapVar2 = fdapVar;
                    i5 |= true != hmlVarC.F(fdapVar2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                } else {
                    fdapVar2 = fdapVar;
                }
                if (hmlVarC.J((306783379 & i5) != 306783378, i5 & 1)) {
                    int i12 = i2 & 64;
                    int i13 = i2 & 16;
                    int i14 = i2 & 2;
                    hmlVarC.t();
                    if ((i & 1) == 0 || hmlVarC.G()) {
                        ics icsVar5 = i7 != 0 ? ics.e : icsVar2;
                        if (i14 != 0) {
                            i5 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                            ejyVarA = ekb.a(0, hmlVarC, 3);
                        }
                        if (i9 != 0) {
                            egdVar = new egd(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i13 != 0) {
                            i5 &= -57345;
                            eciVar2 = ecr.a;
                        }
                        if (i4 != 0) {
                            iccVar2 = ibw.m;
                        }
                        if (i12 != 0) {
                            i5 &= -3670017;
                            dvjVarA = dxb.a(hmlVarC);
                        }
                        icsVar4 = icsVar5;
                        dopVarA = dor.a(hmlVarC);
                        i6 = i5 & (-234881025);
                        z3 = true;
                    } else {
                        hmlVarC.s();
                        if (i14 != 0) {
                            i5 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                        }
                        if (i13 != 0) {
                            i5 &= -57345;
                        }
                        if (i12 != 0) {
                            i5 &= -3670017;
                        }
                        i6 = i5 & (-234881025);
                        z3 = z;
                        dopVarA = dopVar;
                        icsVar4 = icsVar2;
                    }
                    eci eciVar4 = eciVar2;
                    icc iccVar4 = iccVar2;
                    dvj dvjVar3 = dvjVarA;
                    ejy ejyVar3 = ejyVarA;
                    egc egcVar3 = egdVar;
                    hmlVarC.l();
                    int i15 = i6 >> 3;
                    hmlVar2 = hmlVarC;
                    eiz.a(icsVar4, ejyVar3, egcVar3, false, false, dvjVar3, z3, dopVarA, null, null, iccVar4, eciVar4, fdapVar2, hmlVar2, (i6 & 14) | 24576 | (i6 & 112) | (i6 & 896) | (i6 & 7168) | (458752 & i15) | (i15 & 3670016), ((i6 >> 12) & 112) | ((i6 >> 6) & 896) | ((i6 >> 18) & 7168), 1792);
                    icsVar3 = icsVar4;
                    ejyVar2 = ejyVar3;
                    egcVar2 = egcVar3;
                    dvjVar2 = dvjVar3;
                    z2 = z3;
                    dopVar2 = dopVarA;
                    iccVar3 = iccVar4;
                    eciVar3 = eciVar4;
                } else {
                    hmlVar2 = hmlVarC;
                    hmlVar2.s();
                    icsVar3 = icsVar2;
                    ejyVar2 = ejyVarA;
                    egcVar2 = egdVar;
                    eciVar3 = eciVar2;
                    iccVar3 = iccVar2;
                    dvjVar2 = dvjVarA;
                    z2 = z;
                    dopVar2 = dopVar;
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: eif
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            ics icsVar6 = icsVar3;
                            ejy ejyVar4 = ejyVar2;
                            egc egcVar4 = egcVar2;
                            eci eciVar5 = eciVar3;
                            icc iccVar5 = iccVar3;
                            dvj dvjVar4 = dvjVar2;
                            boolean z4 = z2;
                            dop dopVar3 = dopVar2;
                            eig.b(icsVar6, ejyVar4, egcVar4, eciVar5, iccVar5, dvjVar4, z4, dopVar3, fdapVar, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 196608;
            iccVar2 = iccVar;
            if ((1572864 & i) == 0) {
            }
            i5 = 12582912 | i3;
            if ((100663296 & i) == 0) {
            }
            if ((805306368 & i) == 0) {
            }
            if (hmlVarC.J((306783379 & i5) != 306783378, i5 & 1)) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        egdVar = egcVar;
        if ((i2 & 8) == 0) {
        }
        if ((i & 24576) != 0) {
        }
        i4 = i2 & 32;
        if (i4 != 0) {
        }
        iccVar2 = iccVar;
        if ((1572864 & i) == 0) {
        }
        i5 = 12582912 | i3;
        if ((100663296 & i) == 0) {
        }
        if ((805306368 & i) == 0) {
        }
        if (hmlVarC.J((306783379 & i5) != 306783378, i5 & 1)) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }
}
