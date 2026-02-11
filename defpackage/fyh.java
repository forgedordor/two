package defpackage;

import com.android.vcard.VCardConfig;
import org.chromium.net.NetError;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fyh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final fdae fdaeVar, final fdat fdatVar, ics icsVar, fdat fdatVar2, fdat fdatVar3, fdat fdatVar4, fdat fdatVar5, ikp ikpVar, long j, long j2, long j3, long j4, float f, final knl knlVar, hml hmlVar, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        ics icsVar2;
        int i6;
        fdat fdatVar6;
        int i7;
        fdat fdatVar7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        long jG;
        int i13;
        int i14;
        int i15;
        boolean z;
        int i16;
        hml hmlVar2;
        final fdat fdatVar8;
        final ikp ikpVar2;
        final long j5;
        final float f2;
        final fdat fdatVar9;
        final ics icsVar3;
        final long j6;
        final long j7;
        final fdat fdatVar10;
        final fdat fdatVar11;
        final long j8;
        hpx hpxVarL;
        ikp ikpVarE;
        long jG2;
        long jG3;
        long jG4;
        ikp ikpVar3;
        int i17;
        fdat fdatVar12;
        fdat fdatVar13;
        ics icsVar4;
        fdat fdatVar14;
        fdat fdatVar15;
        long j9;
        long j10;
        long j11;
        float f3;
        long j12;
        int i18 = i3 & 1;
        hml hmlVarC = hmlVar.c(94478519);
        if (i18 != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (true != hmlVarC.F(fdaeVar) ? 2 : 4) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                i4 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else {
                if ((i & 384) == 0) {
                    icsVar2 = icsVar;
                    i4 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
                }
                i6 = i3 & 8;
                if (i6 != 0) {
                    i4 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        fdatVar6 = fdatVar2;
                        i4 |= true != hmlVarC.F(fdatVar6) ? 1024 : 2048;
                    }
                    i7 = i3 & 16;
                    if (i7 == 0) {
                        i4 |= 24576;
                    } else {
                        if ((i & 24576) == 0) {
                            fdatVar7 = fdatVar3;
                            i4 |= true != hmlVarC.F(fdatVar7) ? 8192 : 16384;
                        }
                        i8 = i3 & 32;
                        if (i8 != 0) {
                            i4 |= 196608;
                        } else if ((i & 196608) == 0) {
                            i4 |= true != hmlVarC.F(fdatVar4) ? 65536 : 131072;
                        }
                        i9 = i3 & 64;
                        if (i9 != 0) {
                            i4 |= 1572864;
                        } else {
                            if ((i & 1572864) == 0) {
                                i10 = i9;
                                i4 |= true != hmlVarC.F(fdatVar5) ? 524288 : 1048576;
                            }
                            if ((i & 12582912) != 0) {
                                int i19 = 4194304;
                                if ((i3 & 128) == 0 && hmlVarC.D(ikpVar)) {
                                    i19 = VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                                }
                                i4 |= i19;
                            }
                            if ((i & 100663296) != 0) {
                                int i20 = i3 & 256;
                                int i21 = VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING;
                                if (i20 == 0) {
                                    i11 = i6;
                                    if (hmlVarC.C(j)) {
                                        i21 = VCardConfig.FLAG_APPEND_TYPE_PARAM;
                                    }
                                } else {
                                    i11 = i6;
                                }
                                i4 |= i21;
                            } else {
                                i11 = i6;
                            }
                            if ((i & 805306368) != 0) {
                                int i22 = i3 & 512;
                                int i23 = VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                                if (i22 == 0 && hmlVarC.C(j2)) {
                                    i23 = 536870912;
                                }
                                i4 |= i23;
                            }
                            if ((i2 & 6) != 0) {
                                i12 = (((i3 & 1024) == 0 && hmlVarC.C(j3)) ? 4 : 2) | i2;
                            } else {
                                i12 = i2;
                            }
                            if ((i2 & 48) != 0) {
                                jG = j4;
                                i12 |= ((i3 & 2048) == 0 && hmlVarC.C(jG)) ? 32 : 16;
                            } else {
                                jG = j4;
                            }
                            i13 = i3 & 4096;
                            if (i13 != 0) {
                                i14 = i12;
                                if ((i2 & 384) == 0) {
                                    i15 = i13;
                                    z = true;
                                    i14 |= true != hmlVarC.A(f) ? 128 : 256;
                                }
                                if ((i2 & 3072) == 0) {
                                    i14 |= z == hmlVarC.D(knlVar) ? 2048 : 1024;
                                }
                                i16 = i14;
                                if (hmlVarC.J(((i4 & 306783379) == 306783378 && (i16 & 1171) == 1170) ? false : true, i4 & 1)) {
                                    int i24 = i3 & 2048;
                                    int i25 = i3 & 1024;
                                    int i26 = i3 & 512;
                                    int i27 = i3 & 256;
                                    int i28 = i3 & 128;
                                    hmlVarC.t();
                                    if ((i & 1) == 0 || hmlVarC.G()) {
                                        ics icsVar5 = i5 != 0 ? ics.e : icsVar2;
                                        if (i11 != 0) {
                                            fdatVar6 = null;
                                        }
                                        if (i7 != 0) {
                                            fdatVar7 = null;
                                        }
                                        fdat fdatVar16 = i8 != 0 ? null : fdatVar4;
                                        fdat fdatVar17 = i10 == 0 ? fdatVar5 : null;
                                        if (i28 != 0) {
                                            i4 &= -29360129;
                                            ikpVarE = gsc.e(2, hmlVarC);
                                        } else {
                                            ikpVarE = ikpVar;
                                        }
                                        if (i27 != 0) {
                                            jG2 = gdd.g(38, hmlVarC);
                                            i4 &= -234881025;
                                        } else {
                                            jG2 = j;
                                        }
                                        if (i26 != 0) {
                                            jG3 = gdd.g(31, hmlVarC);
                                            i4 &= -1879048193;
                                        } else {
                                            jG3 = j2;
                                        }
                                        if (i25 != 0) {
                                            i16 &= -15;
                                            jG4 = gdd.g(18, hmlVarC);
                                        } else {
                                            jG4 = j3;
                                        }
                                        if (i24 != 0) {
                                            jG = gdd.g(19, hmlVarC);
                                            i16 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                                        }
                                        ics icsVar6 = icsVar5;
                                        ikpVar3 = ikpVarE;
                                        i17 = i4;
                                        fdatVar12 = fdatVar6;
                                        fdatVar13 = fdatVar16;
                                        icsVar4 = icsVar6;
                                        fdatVar14 = fdatVar7;
                                        fdatVar15 = fdatVar17;
                                        j9 = jG3;
                                        j10 = jG2;
                                        j11 = jG4;
                                        f3 = i15 != 0 ? 0.0f : f;
                                        j12 = jG;
                                    } else {
                                        hmlVarC.s();
                                        if (i28 != 0) {
                                            i4 &= -29360129;
                                        }
                                        if (i27 != 0) {
                                            i4 &= -234881025;
                                        }
                                        if (i26 != 0) {
                                            i4 &= -1879048193;
                                        }
                                        if (i25 != 0) {
                                            i16 &= -15;
                                        }
                                        if (i24 != 0) {
                                            i16 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                                        }
                                        fdatVar15 = fdatVar5;
                                        ikpVar3 = ikpVar;
                                        j11 = j3;
                                        f3 = f;
                                        j12 = jG;
                                        i17 = i4;
                                        fdatVar12 = fdatVar6;
                                        fdatVar14 = fdatVar7;
                                        icsVar4 = icsVar2;
                                        fdatVar13 = fdatVar4;
                                        j10 = j;
                                        j9 = j2;
                                    }
                                    hmlVarC.l();
                                    hmlVar2 = hmlVarC;
                                    fyb.b(fdaeVar, fdatVar, icsVar4, fdatVar12, fdatVar14, fdatVar13, fdatVar15, ikpVar3, j10, j9, j11, j12, f3, knlVar, hmlVar2, i17 & 2147483646, i16 & 8190);
                                    icsVar3 = icsVar4;
                                    fdatVar9 = fdatVar12;
                                    fdatVar10 = fdatVar14;
                                    fdatVar11 = fdatVar13;
                                    fdatVar8 = fdatVar15;
                                    ikpVar2 = ikpVar3;
                                    j6 = j10;
                                    j5 = j9;
                                    j8 = j11;
                                    j7 = j12;
                                    f2 = f3;
                                } else {
                                    hmlVar2 = hmlVarC;
                                    hmlVar2.s();
                                    fdatVar8 = fdatVar5;
                                    ikpVar2 = ikpVar;
                                    j5 = j2;
                                    f2 = f;
                                    fdatVar9 = fdatVar6;
                                    icsVar3 = icsVar2;
                                    j6 = j;
                                    j7 = jG;
                                    fdatVar10 = fdatVar7;
                                    fdatVar11 = fdatVar4;
                                    j8 = j3;
                                }
                                hpxVarL = hmlVar2.L();
                                if (hpxVarL != null) {
                                    hpxVarL.d = new fdat() { // from class: fyg
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdat
                                        public final Object a(Object obj, Object obj2) {
                                            ((Integer) obj2).intValue();
                                            fdae fdaeVar2 = fdaeVar;
                                            fdat fdatVar18 = fdatVar;
                                            ics icsVar7 = icsVar3;
                                            fdat fdatVar19 = fdatVar9;
                                            fdat fdatVar20 = fdatVar10;
                                            fdat fdatVar21 = fdatVar11;
                                            fdat fdatVar22 = fdatVar8;
                                            ikp ikpVar4 = ikpVar2;
                                            long j13 = j6;
                                            long j14 = j5;
                                            long j15 = j8;
                                            long j16 = j7;
                                            float f4 = f2;
                                            int i29 = i;
                                            fyh.a(fdaeVar2, fdatVar18, icsVar7, fdatVar19, fdatVar20, fdatVar21, fdatVar22, ikpVar4, j13, j14, j15, j16, f4, knlVar, (hml) obj, hpy.a(i29 | 1), hpy.a(i2), i3);
                                            return fctx.a;
                                        }
                                    };
                                    return;
                                }
                                return;
                            }
                            i14 = i12 | 384;
                            i15 = i13;
                            z = true;
                            if ((i2 & 3072) == 0) {
                            }
                            i16 = i14;
                            if (hmlVarC.J(((i4 & 306783379) == 306783378 && (i16 & 1171) == 1170) ? false : true, i4 & 1)) {
                            }
                            hpxVarL = hmlVar2.L();
                            if (hpxVarL != null) {
                            }
                        }
                        i10 = i9;
                        if ((i & 12582912) != 0) {
                        }
                        if ((i & 100663296) != 0) {
                        }
                        if ((i & 805306368) != 0) {
                        }
                        if ((i2 & 6) != 0) {
                        }
                        if ((i2 & 48) != 0) {
                        }
                        i13 = i3 & 4096;
                        if (i13 != 0) {
                        }
                        i15 = i13;
                        z = true;
                        if ((i2 & 3072) == 0) {
                        }
                        i16 = i14;
                        if (hmlVarC.J(((i4 & 306783379) == 306783378 && (i16 & 1171) == 1170) ? false : true, i4 & 1)) {
                        }
                        hpxVarL = hmlVar2.L();
                        if (hpxVarL != null) {
                        }
                    }
                    fdatVar7 = fdatVar3;
                    i8 = i3 & 32;
                    if (i8 != 0) {
                    }
                    i9 = i3 & 64;
                    if (i9 != 0) {
                    }
                    i10 = i9;
                    if ((i & 12582912) != 0) {
                    }
                    if ((i & 100663296) != 0) {
                    }
                    if ((i & 805306368) != 0) {
                    }
                    if ((i2 & 6) != 0) {
                    }
                    if ((i2 & 48) != 0) {
                    }
                    i13 = i3 & 4096;
                    if (i13 != 0) {
                    }
                    i15 = i13;
                    z = true;
                    if ((i2 & 3072) == 0) {
                    }
                    i16 = i14;
                    if (hmlVarC.J(((i4 & 306783379) == 306783378 && (i16 & 1171) == 1170) ? false : true, i4 & 1)) {
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL != null) {
                    }
                }
                fdatVar6 = fdatVar2;
                i7 = i3 & 16;
                if (i7 == 0) {
                }
                fdatVar7 = fdatVar3;
                i8 = i3 & 32;
                if (i8 != 0) {
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                }
                i10 = i9;
                if ((i & 12582912) != 0) {
                }
                if ((i & 100663296) != 0) {
                }
                if ((i & 805306368) != 0) {
                }
                if ((i2 & 6) != 0) {
                }
                if ((i2 & 48) != 0) {
                }
                i13 = i3 & 4096;
                if (i13 != 0) {
                }
                i15 = i13;
                z = true;
                if ((i2 & 3072) == 0) {
                }
                i16 = i14;
                if (hmlVarC.J(((i4 & 306783379) == 306783378 && (i16 & 1171) == 1170) ? false : true, i4 & 1)) {
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                }
            }
            icsVar2 = icsVar;
            i6 = i3 & 8;
            if (i6 != 0) {
            }
            fdatVar6 = fdatVar2;
            i7 = i3 & 16;
            if (i7 == 0) {
            }
            fdatVar7 = fdatVar3;
            i8 = i3 & 32;
            if (i8 != 0) {
            }
            i9 = i3 & 64;
            if (i9 != 0) {
            }
            i10 = i9;
            if ((i & 12582912) != 0) {
            }
            if ((i & 100663296) != 0) {
            }
            if ((i & 805306368) != 0) {
            }
            if ((i2 & 6) != 0) {
            }
            if ((i2 & 48) != 0) {
            }
            i13 = i3 & 4096;
            if (i13 != 0) {
            }
            i15 = i13;
            z = true;
            if ((i2 & 3072) == 0) {
            }
            i16 = i14;
            if (hmlVarC.J(((i4 & 306783379) == 306783378 && (i16 & 1171) == 1170) ? false : true, i4 & 1)) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        icsVar2 = icsVar;
        i6 = i3 & 8;
        if (i6 != 0) {
        }
        fdatVar6 = fdatVar2;
        i7 = i3 & 16;
        if (i7 == 0) {
        }
        fdatVar7 = fdatVar3;
        i8 = i3 & 32;
        if (i8 != 0) {
        }
        i9 = i3 & 64;
        if (i9 != 0) {
        }
        i10 = i9;
        if ((i & 12582912) != 0) {
        }
        if ((i & 100663296) != 0) {
        }
        if ((i & 805306368) != 0) {
        }
        if ((i2 & 6) != 0) {
        }
        if ((i2 & 48) != 0) {
        }
        i13 = i3 & 4096;
        if (i13 != 0) {
        }
        i15 = i13;
        z = true;
        if ((i2 & 3072) == 0) {
        }
        i16 = i14;
        if (hmlVarC.J(((i4 & 306783379) == 306783378 && (i16 & 1171) == 1170) ? false : true, i4 & 1)) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }
}
