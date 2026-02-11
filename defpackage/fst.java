package defpackage;

import com.android.vcard.VCardConfig;
import java.util.ArrayList;
import java.util.List;
import org.chromium.net.NetError;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fst {
    public static final hpt a = new hsg(new fdae() { // from class: fsg
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            hpt hptVar = fst.a;
            return null;
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(ics icsVar, fsv fsvVar, fdat fdatVar, fdat fdatVar2, fdau fdauVar, fdat fdatVar3, int i, boolean z, ikp ikpVar, float f, long j, long j2, long j3, long j4, long j5, final fdau fdauVar2, hml hmlVar, final int i2, final int i3, final int i4) {
        ics icsVar2;
        int i5;
        fsv fsvVarD;
        fdat fdatVar4;
        int i6;
        fdat fdatVar5;
        int i7;
        fdau fdauVar3;
        int i8;
        fdat fdatVar6;
        fdau fdauVar4;
        int i9;
        int i10;
        int i11;
        int i12;
        ics icsVar3;
        float f2;
        fdau fdauVar5;
        long j6;
        long jA;
        int i13;
        long j7;
        long j8;
        int i14;
        fdat fdatVar7;
        fdat fdatVar8;
        ikp ikpVar2;
        fsv fsvVar2;
        fdat fdatVar9;
        boolean z2;
        boolean z3;
        long j9;
        hml hmlVar2;
        final ics icsVar4;
        final fsv fsvVar3;
        final fdat fdatVar10;
        final fdat fdatVar11;
        final fdau fdauVar6;
        final fdat fdatVar12;
        final int i15;
        final boolean z4;
        final ikp ikpVar3;
        final float f3;
        final long j10;
        final long j11;
        final long j12;
        final long j13;
        final long j14;
        hpx hpxVarL;
        int i16 = i4 & 1;
        hml hmlVarC = hmlVar.c(1135600301);
        if (i16 != 0) {
            i5 = i2 | 6;
            icsVar2 = icsVar;
        } else if ((i2 & 6) == 0) {
            icsVar2 = icsVar;
            i5 = (true != hmlVarC.D(icsVar2) ? 2 : 4) | i2;
        } else {
            icsVar2 = icsVar;
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            int i17 = 16;
            if ((i4 & 2) == 0) {
                fsvVarD = fsvVar;
                if (hmlVarC.D(fsvVarD)) {
                    i17 = 32;
                }
            } else {
                fsvVarD = fsvVar;
            }
            i5 |= i17;
        } else {
            fsvVarD = fsvVar;
        }
        int i18 = i4 & 4;
        if (i18 != 0) {
            i5 |= 384;
        } else {
            if ((i2 & 384) == 0) {
                fdatVar4 = fdatVar;
                i5 |= true != hmlVarC.F(fdatVar4) ? 128 : 256;
            }
            i6 = i4 & 8;
            if (i6 == 0) {
                i5 |= 3072;
            } else {
                if ((i2 & 3072) == 0) {
                    fdatVar5 = fdatVar2;
                    i5 |= true != hmlVarC.F(fdatVar5) ? 1024 : 2048;
                }
                i7 = i4 & 16;
                if (i7 == 0) {
                    if ((i2 & 24576) == 0) {
                        fdauVar3 = fdauVar;
                        i5 |= true != hmlVarC.F(fdauVar3) ? 8192 : 16384;
                    }
                    i8 = i4 & 32;
                    if (i8 == 0) {
                        i5 |= 196608;
                        fdatVar6 = fdatVar3;
                    } else {
                        fdatVar6 = fdatVar3;
                        if ((i2 & 196608) == 0) {
                            i5 |= true != hmlVarC.F(fdatVar6) ? 65536 : 131072;
                        }
                    }
                    int i19 = (i3 & 6) != 0 ? i3 | 2 : i3;
                    int i20 = (i3 & 384) != 0 ? i19 | 176 : i19 | 48;
                    if ((i3 & 3072) == 0) {
                        i20 |= 1024;
                    }
                    if ((i3 & 24576) == 0) {
                        i20 |= 8192;
                    }
                    if ((i3 & 196608) == 0) {
                        i20 |= 65536;
                    }
                    if ((1572864 & i3) == 0) {
                        i20 |= 524288;
                    }
                    if ((12582912 & i3) != 0) {
                        fdauVar4 = fdauVar2;
                        i20 |= true != hmlVarC.F(fdauVar4) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                    } else {
                        fdauVar4 = fdauVar2;
                    }
                    i9 = i5 | 920125440;
                    i10 = i20;
                    if ((i9 & 306783379) != 306783378 && (i10 & 4793491) == 4793490 && hmlVarC.I()) {
                        hmlVarC.s();
                        i15 = i;
                        ikpVar3 = ikpVar;
                        j12 = j3;
                        j13 = j4;
                        j14 = j5;
                        hmlVar2 = hmlVarC;
                        icsVar4 = icsVar2;
                        fsvVar3 = fsvVarD;
                        fdatVar10 = fdatVar4;
                        fdauVar6 = fdauVar3;
                        z4 = z;
                        f3 = f;
                        j11 = j2;
                        fdatVar12 = fdatVar6;
                        fdatVar11 = fdatVar5;
                        j10 = j;
                    } else {
                        i11 = i4 & 2;
                        i12 = i10 & (-4194191);
                        hmlVarC.t();
                        if ((i2 & 1) != 0 || hmlVarC.G()) {
                            icsVar3 = i16 == 0 ? ics.e : icsVar2;
                            if (i11 != 0) {
                                i9 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                                fsvVarD = d(null, hmlVarC, 3);
                            }
                            if (i18 != 0) {
                                fdatVar4 = fok.a;
                            }
                            if (i6 != 0) {
                                fdatVar5 = fok.b;
                            }
                            if (i7 != 0) {
                                fdauVar3 = fok.c;
                            }
                            if (i8 != 0) {
                                fdatVar6 = fok.d;
                            }
                            eve eveVar = fqq.b(hmlVarC).c;
                            float f4 = fpg.a;
                            float f5 = fpg.a;
                            long jL = fqq.a(hmlVarC).l();
                            long jA2 = fof.a(jL, hmlVarC);
                            long jG = fqq.a(hmlVarC).g();
                            long jF = ijg.f(ije.d(jG), ije.c(jG), ije.b(jG), 0.32f, ije.f(jG));
                            long jA3 = fqq.a(hmlVarC).a();
                            fdau fdauVar7 = fdauVar3;
                            f2 = f5;
                            fdauVar5 = fdauVar7;
                            j6 = jA2;
                            jA = fof.a(jA3, hmlVarC);
                            i13 = 2;
                            j7 = jF;
                            j8 = jA3;
                            i14 = i9;
                            fdatVar7 = fdatVar4;
                            i12 = i12;
                            fdatVar8 = fdatVar6;
                            ikpVar2 = eveVar;
                            fsvVar2 = fsvVarD;
                            fdatVar9 = fdatVar5;
                            z2 = 3;
                            z3 = true;
                            j9 = jL;
                        } else {
                            hmlVarC.s();
                            if (i11 != 0) {
                                i9 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                            }
                            fdat fdatVar13 = fdatVar6;
                            z2 = 3;
                            i14 = i9;
                            fdatVar7 = fdatVar4;
                            fdatVar8 = fdatVar13;
                            i13 = i;
                            ikpVar2 = ikpVar;
                            j9 = j;
                            j6 = j2;
                            j7 = j3;
                            j8 = j4;
                            jA = j5;
                            icsVar3 = icsVar2;
                            fsvVar2 = fsvVarD;
                            fdatVar9 = fdatVar5;
                            fdauVar5 = fdauVar3;
                            z3 = z;
                            f2 = f;
                        }
                        hmlVarC.l();
                        int i21 = i12 << 3;
                        hmlVar2 = hmlVarC;
                        fdau fdauVar8 = fdauVar4;
                        ics icsVar5 = icsVar3;
                        b(new eee(), icsVar5, fsvVar2, fdatVar7, fdatVar9, fdauVar5, fdatVar8, i13, z3, ikpVar2, f2, j9, j6, j7, j8, jA, fdauVar8, hmlVar2, (i14 << 3) & 2147483632, ((i14 >> 27) & 14) | (i21 & 896) | (i21 & 234881024));
                        icsVar4 = icsVar5;
                        fsvVar3 = fsvVar2;
                        fdatVar10 = fdatVar7;
                        fdatVar11 = fdatVar9;
                        fdauVar6 = fdauVar5;
                        fdatVar12 = fdatVar8;
                        i15 = i13;
                        z4 = z3;
                        ikpVar3 = ikpVar2;
                        f3 = f2;
                        j10 = j9;
                        j11 = j6;
                        j12 = j7;
                        j13 = j8;
                        j14 = jA;
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new fdat() { // from class: fsk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj, Object obj2) {
                                ((Integer) obj2).intValue();
                                ics icsVar6 = icsVar4;
                                fsv fsvVar4 = fsvVar3;
                                fdat fdatVar14 = fdatVar10;
                                fdat fdatVar15 = fdatVar11;
                                fdau fdauVar9 = fdauVar6;
                                fdat fdatVar16 = fdatVar12;
                                int i22 = i15;
                                boolean z5 = z4;
                                ikp ikpVar4 = ikpVar3;
                                float f6 = f3;
                                long j15 = j10;
                                long j16 = j11;
                                long j17 = j12;
                                long j18 = j13;
                                int i23 = i2;
                                long j19 = j14;
                                int iA = hpy.a(i23 | 1);
                                int iA2 = hpy.a(i3);
                                fst.a(icsVar6, fsvVar4, fdatVar14, fdatVar15, fdauVar9, fdatVar16, i22, z5, ikpVar4, f6, j15, j16, j17, j18, j19, fdauVar2, (hml) obj, iA, iA2, i4);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i5 |= 24576;
                fdauVar3 = fdauVar;
                i8 = i4 & 32;
                if (i8 == 0) {
                }
                if ((i3 & 6) != 0) {
                }
                if ((i3 & 384) != 0) {
                }
                if ((i3 & 3072) == 0) {
                }
                if ((i3 & 24576) == 0) {
                }
                if ((i3 & 196608) == 0) {
                }
                if ((1572864 & i3) == 0) {
                }
                if ((12582912 & i3) != 0) {
                }
                i9 = i5 | 920125440;
                i10 = i20;
                if ((i9 & 306783379) != 306783378) {
                    i11 = i4 & 2;
                    i12 = i10 & (-4194191);
                    hmlVarC.t();
                    if ((i2 & 1) != 0) {
                        if (i16 == 0) {
                        }
                        if (i11 != 0) {
                        }
                        if (i18 != 0) {
                        }
                        if (i6 != 0) {
                        }
                        if (i7 != 0) {
                        }
                        if (i8 != 0) {
                        }
                        eve eveVar2 = fqq.b(hmlVarC).c;
                        float f42 = fpg.a;
                        float f52 = fpg.a;
                        long jL2 = fqq.a(hmlVarC).l();
                        long jA22 = fof.a(jL2, hmlVarC);
                        long jG2 = fqq.a(hmlVarC).g();
                        long jF2 = ijg.f(ije.d(jG2), ije.c(jG2), ije.b(jG2), 0.32f, ije.f(jG2));
                        long jA32 = fqq.a(hmlVarC).a();
                        fdau fdauVar72 = fdauVar3;
                        f2 = f52;
                        fdauVar5 = fdauVar72;
                        j6 = jA22;
                        jA = fof.a(jA32, hmlVarC);
                        i13 = 2;
                        j7 = jF2;
                        j8 = jA32;
                        i14 = i9;
                        fdatVar7 = fdatVar4;
                        i12 = i12;
                        fdatVar8 = fdatVar6;
                        ikpVar2 = eveVar2;
                        fsvVar2 = fsvVarD;
                        fdatVar9 = fdatVar5;
                        z2 = 3;
                        z3 = true;
                        j9 = jL2;
                        hmlVarC.l();
                        int i212 = i12 << 3;
                        hmlVar2 = hmlVarC;
                        fdau fdauVar82 = fdauVar4;
                        ics icsVar52 = icsVar3;
                        b(new eee(), icsVar52, fsvVar2, fdatVar7, fdatVar9, fdauVar5, fdatVar8, i13, z3, ikpVar2, f2, j9, j6, j7, j8, jA, fdauVar82, hmlVar2, (i14 << 3) & 2147483632, ((i14 >> 27) & 14) | (i212 & 896) | (i212 & 234881024));
                        icsVar4 = icsVar52;
                        fsvVar3 = fsvVar2;
                        fdatVar10 = fdatVar7;
                        fdatVar11 = fdatVar9;
                        fdauVar6 = fdauVar5;
                        fdatVar12 = fdatVar8;
                        i15 = i13;
                        z4 = z3;
                        ikpVar3 = ikpVar2;
                        f3 = f2;
                        j10 = j9;
                        j11 = j6;
                        j12 = j7;
                        j13 = j8;
                        j14 = jA;
                    }
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                }
            }
            fdatVar5 = fdatVar2;
            i7 = i4 & 16;
            if (i7 == 0) {
            }
            fdauVar3 = fdauVar;
            i8 = i4 & 32;
            if (i8 == 0) {
            }
            if ((i3 & 6) != 0) {
            }
            if ((i3 & 384) != 0) {
            }
            if ((i3 & 3072) == 0) {
            }
            if ((i3 & 24576) == 0) {
            }
            if ((i3 & 196608) == 0) {
            }
            if ((1572864 & i3) == 0) {
            }
            if ((12582912 & i3) != 0) {
            }
            i9 = i5 | 920125440;
            i10 = i20;
            if ((i9 & 306783379) != 306783378) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
            }
        }
        fdatVar4 = fdatVar;
        i6 = i4 & 8;
        if (i6 == 0) {
        }
        fdatVar5 = fdatVar2;
        i7 = i4 & 16;
        if (i7 == 0) {
        }
        fdauVar3 = fdauVar;
        i8 = i4 & 32;
        if (i8 == 0) {
        }
        if ((i3 & 6) != 0) {
        }
        if ((i3 & 384) != 0) {
        }
        if ((i3 & 3072) == 0) {
        }
        if ((i3 & 24576) == 0) {
        }
        if ((i3 & 196608) == 0) {
        }
        if ((1572864 & i3) == 0) {
        }
        if ((12582912 & i3) != 0) {
        }
        i9 = i5 | 920125440;
        i10 = i20;
        if ((i9 & 306783379) != 306783378) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final ehc ehcVar, ics icsVar, final fsv fsvVar, final fdat fdatVar, final fdat fdatVar2, final fdau fdauVar, final fdat fdatVar3, final int i, final boolean z, final ikp ikpVar, final float f, final long j, final long j2, final long j3, final long j4, final long j5, final fdau fdauVar2, hml hmlVar, final int i2, final int i3) {
        int i4;
        fdat fdatVar4;
        int i5;
        fdau fdauVar3;
        int i6;
        fdat fdatVar5;
        int i7;
        int i8;
        int i9;
        int i10;
        hml hmlVar2;
        final ics icsVar2;
        int i11 = i2 & 6;
        hml hmlVarC = hmlVar.c(50073903);
        if (i11 == 0) {
            i4 = (true != hmlVarC.D(ehcVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.D(fsvVar) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            fdatVar4 = fdatVar;
            i4 |= true != hmlVarC.F(fdatVar4) ? 1024 : 2048;
        } else {
            fdatVar4 = fdatVar;
        }
        if ((i2 & 24576) == 0) {
            i4 |= true != hmlVarC.F(fdatVar2) ? 8192 : 16384;
        }
        if ((i2 & 196608) == 0) {
            i5 = 196608;
            fdauVar3 = fdauVar;
            i4 |= true != hmlVarC.F(fdauVar3) ? 65536 : 131072;
        } else {
            i5 = 196608;
            fdauVar3 = fdauVar;
        }
        if ((i2 & 1572864) == 0) {
            i6 = 1572864;
            fdatVar5 = fdatVar3;
            i4 |= true != hmlVarC.F(fdatVar5) ? 524288 : 1048576;
        } else {
            i6 = 1572864;
            fdatVar5 = fdatVar3;
        }
        if ((i2 & 12582912) == 0) {
            i7 = 12582912;
            i8 = i;
            i4 |= true != hmlVarC.B(i8) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        } else {
            i7 = 12582912;
            i8 = i;
        }
        if ((i2 & 100663296) == 0) {
            i9 = 100663296;
            i4 |= true != hmlVarC.E(false) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        } else {
            i9 = 100663296;
        }
        if ((805306368 & i2) == 0) {
            i4 |= true != hmlVarC.F(null) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        }
        int i12 = i4;
        if ((i3 & 6) == 0) {
            i10 = (true != hmlVarC.E(z) ? 2 : 4) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= true != hmlVarC.D(ikpVar) ? 16 : 32;
        }
        if ((i3 & 384) == 0) {
            i10 |= true != hmlVarC.A(f) ? 128 : 256;
        }
        if ((i3 & 3072) == 0) {
            i10 |= true != hmlVarC.C(j) ? 1024 : 2048;
        }
        if ((i3 & 24576) == 0) {
            i10 |= true == hmlVarC.C(j2) ? 16384 : 8192;
        }
        if ((i3 & i5) == 0) {
            i10 |= true == hmlVarC.C(j3) ? 131072 : 65536;
        }
        if ((i3 & i6) == 0) {
            i10 |= true != hmlVarC.C(j4) ? 524288 : 1048576;
        }
        if ((i3 & i7) == 0) {
            i10 |= true != hmlVarC.C(j5) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((i3 & i9) == 0) {
            i10 |= true != hmlVarC.F(fdauVar2) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((i12 & 306783379) == 306783378 && (38347923 & i10) == 38347922 && hmlVarC.I()) {
            hmlVarC.s();
            icsVar2 = icsVar;
            hmlVar2 = hmlVarC;
        } else {
            hmlVarC.t();
            if ((i2 & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            int i13 = i12 & 14;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (i13 == 4 || objS == hmk.a) {
                objS = new frd(ehcVar);
                hmwVar.af(objS);
            }
            hmlVar2 = hmlVarC;
            hwv hwvVarD = hxe.d(-1236753028, new fsp((frd) objS, ehcVar, j4, j5, i8, fdatVar4, fdauVar2, fdatVar5, fdatVar2, fdauVar3, fsvVar), hmlVar2);
            hmlVar2.v(1400747316);
            icsVar2 = icsVar;
            hwvVarD.a(icsVar2, hmlVar2, Integer.valueOf(((i12 >> 3) & 14) | 48));
            hmwVar.ab();
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: fsh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ehc ehcVar2 = ehcVar;
                    ics icsVar3 = icsVar2;
                    fsv fsvVar2 = fsvVar;
                    fdat fdatVar6 = fdatVar;
                    fdat fdatVar7 = fdatVar2;
                    fdau fdauVar4 = fdauVar;
                    fdat fdatVar8 = fdatVar3;
                    int i14 = i;
                    boolean z2 = z;
                    ikp ikpVar2 = ikpVar;
                    float f2 = f;
                    long j6 = j;
                    long j7 = j2;
                    long j8 = j3;
                    long j9 = j4;
                    int i15 = i2;
                    long j10 = j5;
                    int iA = hpy.a(i15 | 1);
                    int iA2 = hpy.a(i3);
                    fst.b(ehcVar2, icsVar3, fsvVar2, fdatVar6, fdatVar7, fdauVar4, fdatVar8, i14, z2, ikpVar2, f2, j6, j7, j8, j9, j10, fdauVar2, (hml) obj, iA, iA2);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final int i, final fdat fdatVar, final fdau fdauVar, final fdat fdatVar2, final fdat fdatVar3, final ehc ehcVar, final fdat fdatVar4, hml hmlVar, final int i2) {
        int i3;
        fdau fdauVar2;
        final fdat fdatVar5;
        fdat fdatVar6;
        ehc ehcVar2;
        hml hmlVarC = hmlVar.c(675142332);
        if ((i2 & 6) == 0) {
            i3 = (true != hmlVarC.E(false) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != hmlVarC.B(i) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i3 |= true != hmlVarC.F(fdatVar) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            fdauVar2 = fdauVar;
            i3 |= true != hmlVarC.F(fdauVar2) ? 1024 : 2048;
        } else {
            fdauVar2 = fdauVar;
        }
        if ((i2 & 24576) == 0) {
            fdatVar5 = fdatVar2;
            i3 |= true != hmlVarC.F(fdatVar5) ? 8192 : 16384;
        } else {
            fdatVar5 = fdatVar2;
        }
        if ((196608 & i2) == 0) {
            fdatVar6 = fdatVar3;
            i3 |= true != hmlVarC.F(fdatVar6) ? 65536 : 131072;
        } else {
            fdatVar6 = fdatVar3;
        }
        if ((1572864 & i2) == 0) {
            ehcVar2 = ehcVar;
            i3 |= true != hmlVarC.D(ehcVar2) ? 524288 : 1048576;
        } else {
            ehcVar2 = ehcVar;
        }
        if ((12582912 & i2) == 0) {
            i3 |= true != hmlVarC.F(fdatVar4) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((4793491 & i3) == 4793490 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = new fss();
                hmwVar.af(objS);
            }
            boolean z = (i3 & 896) == 256;
            boolean z2 = (57344 & i3) == 16384;
            boolean z3 = (3670016 & i3) == 1048576;
            boolean z4 = (458752 & i3) == 131072;
            boolean z5 = (i3 & 112) == 32;
            boolean z6 = (i3 & 14) == 4;
            boolean z7 = (29360128 & i3) == 8388608;
            boolean z8 = (i3 & 7168) == 2048;
            final fss fssVar = (fss) objS;
            Object objS2 = hmwVar.S();
            if ((z8 | z7 | z | z2 | z3 | z4 | z5 | z6) || objS2 == obj) {
                final fdau fdauVar3 = fdauVar2;
                final fdat fdatVar7 = fdatVar6;
                final ehc ehcVar3 = ehcVar2;
                fdat fdatVar8 = new fdat() { // from class: fsi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Removed duplicated region for block: B:107:0x0233  */
                    @Override // defpackage.fdat
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object a(Object obj2, Object obj3) {
                        Object obj4;
                        ehc ehcVar4;
                        Object obj5;
                        fpu fpuVar;
                        Object obj6;
                        Integer num;
                        float fA;
                        Object obj7;
                        Object obj8;
                        int i4;
                        int iEp;
                        int iEp2;
                        izm izmVar = (izm) obj2;
                        long j = ((kil) obj3).a;
                        hpt hptVar = fst.a;
                        int iB = kil.b(j);
                        final int iA = kil.a(j);
                        long jM = kil.m(j, 0, 0, 0, 0, 10);
                        List listA = izmVar.a(fsu.a, fdatVar);
                        final ArrayList arrayList = new ArrayList(listA.size());
                        int size = listA.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            arrayList.add(((ixk) listA.get(i5)).e(jM));
                        }
                        if (arrayList.isEmpty()) {
                            obj4 = null;
                        } else {
                            obj4 = arrayList.get(0);
                            int i6 = ((iyl) obj4).b;
                            int iE = fcva.e(arrayList);
                            if (iE > 0) {
                                int i7 = 1;
                                while (true) {
                                    Object obj9 = arrayList.get(i7);
                                    int i8 = ((iyl) obj9).b;
                                    int i9 = i6 < i8 ? i8 : i6;
                                    if (i6 < i8) {
                                        obj4 = obj9;
                                    }
                                    if (i7 == iE) {
                                        break;
                                    }
                                    i7++;
                                    i6 = i9;
                                }
                            }
                        }
                        iyl iylVar = (iyl) obj4;
                        final int i10 = iylVar != null ? iylVar.b : 0;
                        List listA2 = izmVar.a(fsu.c, fdatVar5);
                        final ArrayList arrayList2 = new ArrayList(listA2.size());
                        int size2 = listA2.size();
                        int i11 = 0;
                        while (true) {
                            ehcVar4 = ehcVar3;
                            if (i11 >= size2) {
                                break;
                            }
                            arrayList2.add(((ixk) listA2.get(i11)).e(kim.h(jM, (-ehcVar4.b(izmVar, izmVar.q())) - ehcVar4.c(izmVar, izmVar.q()), -ehcVar4.a(izmVar))));
                            i11++;
                        }
                        if (arrayList2.isEmpty()) {
                            obj5 = null;
                        } else {
                            obj5 = arrayList2.get(0);
                            int i12 = ((iyl) obj5).b;
                            int iE2 = fcva.e(arrayList2);
                            if (iE2 > 0) {
                                Object obj10 = obj5;
                                int i13 = i12;
                                int i14 = 1;
                                while (true) {
                                    Object obj11 = arrayList2.get(i14);
                                    int i15 = ((iyl) obj11).b;
                                    int i16 = i13 < i15 ? i15 : i13;
                                    if (i13 < i15) {
                                        obj10 = obj11;
                                    }
                                    if (i14 == iE2) {
                                        break;
                                    }
                                    i14++;
                                    i13 = i16;
                                }
                                obj5 = obj10;
                            }
                        }
                        iyl iylVar2 = (iyl) obj5;
                        int i17 = iylVar2 != null ? iylVar2.b : 0;
                        List listA3 = izmVar.a(fsu.d, fdatVar7);
                        final ArrayList arrayList3 = new ArrayList(listA3.size());
                        int size3 = listA3.size();
                        int i18 = 0;
                        while (i18 < size3) {
                            arrayList3.add(((ixk) listA3.get(i18)).e(kim.h(jM, (-ehcVar4.b(izmVar, izmVar.q())) - ehcVar4.c(izmVar, izmVar.q()), -ehcVar4.a(izmVar))));
                            i18++;
                            i17 = i17;
                            listA3 = listA3;
                        }
                        int i19 = i17;
                        if (arrayList3.isEmpty()) {
                            fpuVar = null;
                        } else {
                            if (arrayList3.isEmpty()) {
                                obj7 = null;
                            } else {
                                obj7 = arrayList3.get(0);
                                int i20 = ((iyl) obj7).a;
                                int iE3 = fcva.e(arrayList3);
                                if (iE3 > 0) {
                                    Object obj12 = obj7;
                                    int i21 = i20;
                                    int i22 = 1;
                                    while (true) {
                                        Object obj13 = arrayList3.get(i22);
                                        int i23 = ((iyl) obj13).a;
                                        int i24 = i21 < i23 ? i23 : i21;
                                        if (i21 < i23) {
                                            obj12 = obj13;
                                        }
                                        if (i22 == iE3) {
                                            break;
                                        }
                                        i22++;
                                        i21 = i24;
                                    }
                                    obj7 = obj12;
                                }
                            }
                            iyl iylVar3 = (iyl) obj7;
                            int i25 = iylVar3 != null ? iylVar3.a : 0;
                            if (arrayList3.isEmpty()) {
                                i4 = i25;
                                obj8 = null;
                            } else {
                                obj8 = arrayList3.get(0);
                                int i26 = ((iyl) obj8).b;
                                int iE4 = fcva.e(arrayList3);
                                if (iE4 > 0) {
                                    Object obj14 = obj8;
                                    int i27 = i26;
                                    int i28 = 1;
                                    while (true) {
                                        Object obj15 = arrayList3.get(i28);
                                        i4 = i25;
                                        int i29 = ((iyl) obj15).b;
                                        int i30 = i27 < i29 ? i29 : i27;
                                        if (i27 < i29) {
                                            obj14 = obj15;
                                        }
                                        if (i28 == iE4) {
                                            break;
                                        }
                                        i28++;
                                        i25 = i4;
                                        i27 = i30;
                                    }
                                    obj8 = obj14;
                                } else {
                                    i4 = i25;
                                }
                            }
                            iyl iylVar4 = (iyl) obj8;
                            int i31 = iylVar4 != null ? iylVar4.b : 0;
                            if (i4 != 0 && i31 != 0) {
                                int i32 = i;
                                if (!fpv.a(i32, 0)) {
                                    if (!fpv.a(i32, 2)) {
                                        iEp = (iB - i4) / 2;
                                    } else if (izmVar.q() == kji.a) {
                                        iEp2 = izmVar.ep(16.0f);
                                        iEp = (iB - iEp2) - i4;
                                    } else {
                                        iEp = izmVar.ep(16.0f);
                                    }
                                    fpuVar = new fpu(iEp, i31);
                                } else if (izmVar.q() == kji.a) {
                                    iEp = izmVar.ep(16.0f);
                                    fpuVar = new fpu(iEp, i31);
                                } else {
                                    iEp2 = izmVar.ep(16.0f);
                                    iEp = (iB - iEp2) - i4;
                                    fpuVar = new fpu(iEp, i31);
                                }
                            }
                        }
                        List listA4 = izmVar.a(fsu.e, new hxd(-502652347, true, new fsr(fpuVar, fdatVar4)));
                        final ArrayList arrayList4 = new ArrayList(listA4.size());
                        int size4 = listA4.size();
                        for (int i33 = 0; i33 < size4; i33++) {
                            arrayList4.add(((ixk) listA4.get(i33)).e(jM));
                        }
                        if (arrayList4.isEmpty()) {
                            obj6 = null;
                        } else {
                            obj6 = arrayList4.get(0);
                            int i34 = ((iyl) obj6).b;
                            int iE5 = fcva.e(arrayList4);
                            if (iE5 > 0) {
                                int i35 = 1;
                                while (true) {
                                    Object obj16 = arrayList4.get(i35);
                                    Object obj17 = obj6;
                                    int i36 = ((iyl) obj16).b;
                                    int i37 = i34 < i36 ? i36 : i34;
                                    obj6 = i34 < i36 ? obj16 : obj17;
                                    if (i35 == iE5) {
                                        break;
                                    }
                                    i35++;
                                    i34 = i37;
                                }
                            }
                        }
                        iyl iylVar5 = (iyl) obj6;
                        Integer numValueOf = iylVar5 != null ? Integer.valueOf(iylVar5.b) : null;
                        Integer numValueOf2 = fpuVar != null ? Integer.valueOf(numValueOf == null ? fpuVar.b + izmVar.ep(16.0f) + ehcVar4.a(izmVar) : izmVar.ep(16.0f) + numValueOf.intValue() + fpuVar.b) : null;
                        int iIntValue = i19 != 0 ? i19 + (numValueOf2 != null ? numValueOf2.intValue() : numValueOf != null ? numValueOf.intValue() : ehcVar4.a(izmVar)) : 0;
                        efj efjVar = new efj(ehcVar4, izmVar);
                        float fD = arrayList.isEmpty() ? efjVar.d() : 0.0f;
                        if (arrayList4.isEmpty() || numValueOf == null) {
                            num = numValueOf;
                            fA = efjVar.a();
                        } else {
                            num = numValueOf;
                            fA = izmVar.el(num.intValue());
                        }
                        final Integer num2 = numValueOf2;
                        fdau fdauVar4 = fdauVar3;
                        final fpu fpuVar2 = fpuVar;
                        fss fssVar2 = fssVar;
                        final int i38 = iIntValue;
                        fssVar2.a.b(new egd(efy.b(efjVar, izmVar.q()), fD, efy.a(efjVar, izmVar.q()), fA));
                        int i39 = iA - i10;
                        List listA5 = izmVar.a(fsu.b, new hxd(-574531306, true, new fsq(fdauVar4, fssVar2)));
                        final ArrayList arrayList5 = new ArrayList(listA5.size());
                        int size5 = listA5.size();
                        int i40 = 0;
                        while (i40 < size5) {
                            arrayList5.add(((ixk) listA5.get(i40)).e(kil.m(jM, 0, 0, 0, i39, 7)));
                            i40++;
                            arrayList2 = arrayList2;
                        }
                        final Integer num3 = num;
                        return izmVar.ej(iB, iA, fcvp.a, new fdap() { // from class: fsl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj18) {
                                int i41;
                                iyk iykVar = (iyk) obj18;
                                hpt hptVar2 = fst.a;
                                List list = arrayList5;
                                int size6 = list.size();
                                for (int i42 = 0; i42 < size6; i42++) {
                                    iykVar.s((iyl) list.get(i42), 0, i10, 0.0f);
                                }
                                List list2 = arrayList;
                                int size7 = list2.size();
                                for (int i43 = 0; i43 < size7; i43++) {
                                    iykVar.s((iyl) list2.get(i43), 0, 0, 0.0f);
                                }
                                List list3 = arrayList2;
                                int size8 = list3.size();
                                int i44 = 0;
                                while (true) {
                                    i41 = iA;
                                    if (i44 >= size8) {
                                        break;
                                    }
                                    iykVar.s((iyl) list3.get(i44), 0, i41 - i38, 0.0f);
                                    i44++;
                                }
                                List list4 = arrayList4;
                                int size9 = list4.size();
                                for (int i45 = 0; i45 < size9; i45++) {
                                    Integer num4 = num3;
                                    iykVar.s((iyl) list4.get(i45), 0, i41 - (num4 != null ? num4.intValue() : 0), 0.0f);
                                }
                                List list5 = arrayList3;
                                int size10 = list5.size();
                                for (int i46 = 0; i46 < size10; i46++) {
                                    fpu fpuVar3 = fpuVar2;
                                    iyl iylVar6 = (iyl) list5.get(i46);
                                    int i47 = fpuVar3 != null ? fpuVar3.a : 0;
                                    Integer num5 = num2;
                                    iykVar.s(iylVar6, i47, i41 - (num5 != null ? num5.intValue() : 0), 0.0f);
                                }
                                return fctx.a;
                            }
                        });
                    }
                };
                hmwVar.af(fdatVar8);
                objS2 = fdatVar8;
            }
            izg.a(null, (fdat) objS2, hmlVarC, 0, 1);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: fsj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    hml hmlVar2 = (hml) obj2;
                    ((Integer) obj3).intValue();
                    int i4 = i;
                    fdat fdatVar9 = fdatVar;
                    fdau fdauVar4 = fdauVar;
                    fdat fdatVar10 = fdatVar2;
                    fdat fdatVar11 = fdatVar3;
                    int i5 = i2;
                    fst.c(i4, fdatVar9, fdauVar4, fdatVar10, fdatVar11, ehcVar, fdatVar4, hmlVar2, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fsv d(ftn ftnVar, hml hmlVar, int i) {
        hml hmlVar2;
        if ((i & 1) != 0) {
            final fpo fpoVar = fpo.a;
            int i2 = fpj.a;
            hmw hmwVar = (hmw) hmlVar;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = new fdap() { // from class: fph
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        int i3 = fpj.a;
                        return true;
                    }
                };
                hmwVar.af(objS);
            }
            final fdap fdapVar = (fdap) objS;
            Object[] objArr = new Object[0];
            hyu hyuVar = new hyu(new fdat() { // from class: fpl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    return (fpo) ((fpn) obj3).a.b();
                }
            }, new fdap() { // from class: fpm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    return new fpn((fpo) obj2);
                }
            });
            boolean zD = hmlVar.D(fdapVar);
            Object objS2 = hmwVar.S();
            if (zD || objS2 == obj) {
                objS2 = new fdae() { // from class: fpi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        int i3 = fpj.a;
                        return new fpn(fpoVar);
                    }
                };
                hmwVar.af(objS2);
            }
            hmlVar2 = hmlVar;
        } else {
            hmlVar2 = hmlVar;
        }
        if ((i & 2) != 0) {
            hmw hmwVar2 = (hmw) hmlVar2;
            Object objS3 = hmwVar2.S();
            if (objS3 == hmk.a) {
                objS3 = new ftn();
                hmwVar2.af(objS3);
            }
            ftnVar = (ftn) objS3;
        }
        hmw hmwVar3 = (hmw) hmlVar2;
        Object objS4 = hmwVar3.S();
        if (objS4 == hmk.a) {
            objS4 = new fsv(ftnVar);
            hmwVar3.af(objS4);
        }
        return (fsv) objS4;
    }
}
