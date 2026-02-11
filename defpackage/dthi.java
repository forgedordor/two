package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dthi {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final boolean z, final fdae fdaeVar, ics icsVar, boolean z2, fdat fdatVar, long j, long j2, hml hmlVar, final int i, final int i2) {
        boolean z3;
        int i3;
        fdae fdaeVar2;
        ics icsVar2;
        int i4;
        int i5;
        fdat fdatVar2;
        int i6;
        long j3;
        int i7;
        int i8;
        int i9;
        int i10;
        long j4;
        long j5;
        long j6;
        boolean z4;
        hml hmlVar2;
        final fdat fdatVar3;
        final ics icsVar3;
        final boolean z5;
        final long j7;
        final long j8;
        hpx hpxVarL;
        int i11;
        fdaeVar.getClass();
        int i12 = i2 & 1;
        hml hmlVarC = hmlVar.c(730053613);
        if (i12 != 0) {
            i3 = i | 6;
            z3 = z;
        } else {
            z3 = z;
            if ((i & 6) == 0) {
                i3 = (true != hmlVarC.E(z3) ? 2 : 4) | i;
            } else {
                i3 = i;
            }
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i & 48) == 0) {
                i3 |= true != hmlVarC.F(fdaeVar2) ? 16 : 32;
            }
        }
        int i13 = i2 & 4;
        if (i13 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            i4 = i2 & 8;
            boolean z6 = i4 != 0;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= true != hmlVarC.E(z2) ? 1024 : 2048;
            }
            i5 = i2 & 16;
            if (i5 != 0) {
                if ((i & 24576) == 0) {
                    fdatVar2 = fdatVar;
                    i3 |= true != hmlVarC.F(fdatVar2) ? 8192 : 16384;
                }
                if ((i2 & 32) != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    i3 |= true != hmlVarC.F(null) ? 65536 : 131072;
                }
                if ((1572864 & i) == 0) {
                    int i14 = 524288;
                    if ((i2 & 64) == 0) {
                        i6 = i13;
                        j3 = j;
                        if (hmlVarC.C(j3)) {
                            i14 = 1048576;
                        }
                    } else {
                        i6 = i13;
                        j3 = j;
                    }
                    i3 |= i14;
                } else {
                    i6 = i13;
                    j3 = j;
                }
                if ((12582912 & i) == 0) {
                    int i15 = 4194304;
                    if ((i2 & 128) == 0) {
                        i11 = i3;
                        if (hmlVarC.C(j2)) {
                            i15 = VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                        }
                    } else {
                        i11 = i3;
                    }
                    i7 = i11 | i15;
                } else {
                    i7 = i3;
                }
                i8 = i7 | 100663296;
                if ((i8 & 38347923) == 38347922 && hmlVarC.I()) {
                    hmlVarC.s();
                    hmlVar2 = hmlVarC;
                    j7 = j3;
                    icsVar3 = icsVar2;
                    fdatVar3 = fdatVar2;
                    z5 = z2;
                    j8 = j2;
                } else {
                    i9 = i2 & 128;
                    i10 = i2 & 64;
                    hmlVarC.t();
                    if ((i & 1) != 0 || hmlVarC.G()) {
                        if (i6 != 0) {
                            icsVar2 = ics.e;
                        }
                        boolean z7 = (!z6) | z2;
                        if (i5 != 0) {
                            fdatVar2 = null;
                        }
                        if (i10 != 0) {
                            i8 &= -3670017;
                            j3 = ((ije) hmlVarC.e(gea.a)).i;
                        }
                        if (i9 == 0) {
                            i8 &= -29360129;
                            j4 = j3;
                        } else {
                            j4 = j2;
                        }
                        j5 = j4;
                        j6 = j3;
                        z4 = z7;
                    } else {
                        hmlVarC.s();
                        if (i10 != 0) {
                            i8 &= -3670017;
                        }
                        if (i9 != 0) {
                            i8 &= -29360129;
                        }
                        z4 = z2;
                        j5 = j2;
                        j6 = j3;
                    }
                    int i16 = i8;
                    ics icsVar4 = icsVar2;
                    hmlVarC.l();
                    hmlVarC.v(1501867134);
                    hwv hwvVarD = fdatVar2 != null ? hxe.d(1066915646, new dthh(fdatVar2), hmlVarC) : null;
                    ((hmw) hmlVarC).ab();
                    hmlVar2 = hmlVarC;
                    gwo.c(z3, fdaeVar2, icsVar4, z4, hwvVarD, j6, j5, hmlVar2, i16 & 268378110);
                    fdatVar3 = fdatVar2;
                    icsVar3 = icsVar4;
                    z5 = z4;
                    j7 = j6;
                    j8 = j5;
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dthg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            boolean z8 = z;
                            fdae fdaeVar3 = fdaeVar;
                            ics icsVar5 = icsVar3;
                            boolean z9 = z5;
                            fdat fdatVar4 = fdatVar3;
                            long j9 = j7;
                            dthi.a(z8, fdaeVar3, icsVar5, z9, fdatVar4, j9, j8, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 24576;
            fdatVar2 = fdatVar;
            if ((i2 & 32) != 0) {
            }
            if ((1572864 & i) == 0) {
            }
            if ((12582912 & i) == 0) {
            }
            i8 = i7 | 100663296;
            if ((i8 & 38347923) == 38347922) {
                i9 = i2 & 128;
                i10 = i2 & 64;
                hmlVarC.t();
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                    }
                    boolean z72 = (!z6) | z2;
                    if (i5 != 0) {
                    }
                    if (i10 != 0) {
                    }
                    if (i9 == 0) {
                    }
                    j5 = j4;
                    j6 = j3;
                    z4 = z72;
                    int i162 = i8;
                    ics icsVar42 = icsVar2;
                    hmlVarC.l();
                    hmlVarC.v(1501867134);
                    hwv hwvVarD2 = fdatVar2 != null ? hxe.d(1066915646, new dthh(fdatVar2), hmlVarC) : null;
                    ((hmw) hmlVarC).ab();
                    hmlVar2 = hmlVarC;
                    gwo.c(z3, fdaeVar2, icsVar42, z4, hwvVarD2, j6, j5, hmlVar2, i162 & 268378110);
                    fdatVar3 = fdatVar2;
                    icsVar3 = icsVar42;
                    z5 = z4;
                    j7 = j6;
                    j8 = j5;
                }
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 8;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        fdatVar2 = fdatVar;
        if ((i2 & 32) != 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if ((12582912 & i) == 0) {
        }
        i8 = i7 | 100663296;
        if ((i8 & 38347923) == 38347922) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }
}
