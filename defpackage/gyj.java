package defpackage;

import androidx.car.app.model.Alert;
import com.android.vcard.VCardConfig;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gyj {
    public static final hpt a = new hnz(hsi.a, new fdae() { // from class: gyd
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            hpt hptVar = gyj.a;
            return hlt.a;
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final jyq jyqVar, final fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(15327438);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(jyqVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
        }
        if (hmlVarC.J((i2 & 19) != 18, i2 & 1)) {
            hpt hptVar = a;
            hnj.a(hptVar.c(((jyq) hmlVarC.e(hptVar)).m(jyqVar)), fdatVar, hmlVarC, (i2 & 112) | 8);
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gyh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    jyq jyqVar2 = jyqVar;
                    int iA = hpy.a(i4 | 1);
                    gyj.a(jyqVar2, fdatVar, (hml) obj, iA);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:286:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final juo juoVar, ics icsVar, long j, long j2, long j3, khk khkVar, long j4, int i, boolean z, int i2, int i3, Map map, fdap fdapVar, final jyq jyqVar, hml hmlVar, final int i4, final int i5, final int i6) {
        int i7;
        ics icsVar2;
        int i8;
        long j5;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j6;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        hml hmlVar2;
        final long j7;
        int i28;
        final int i29;
        final Map map2;
        final fdap fdapVar2;
        final long j8;
        final long j9;
        final long j10;
        final khk khkVar2;
        final int i30;
        final boolean z2;
        hpx hpxVarL;
        long j11;
        long j12;
        long j13;
        boolean z3;
        int i31;
        Map map3;
        int i32;
        int i33;
        fdap fdapVar3;
        int i34;
        int i35;
        fdap fdapVar4;
        khk khkVar3;
        long jF;
        int i36;
        int i37 = i6 & 1;
        hml hmlVarC = hmlVar.c(292247417);
        if (i37 != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i7 = (true != hmlVarC.D(juoVar) ? 2 : 4) | i4;
        } else {
            i7 = i4;
        }
        int i38 = i6 & 2;
        if (i38 != 0) {
            i7 |= 48;
        } else {
            if ((i4 & 48) == 0) {
                icsVar2 = icsVar;
                i7 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i8 = i6 & 4;
            if (i8 == 0) {
                i7 |= 384;
                j5 = j;
            } else {
                j5 = j;
                if ((i4 & 384) == 0) {
                    i7 |= true != hmlVarC.C(j5) ? 128 : 256;
                }
            }
            if ((i6 & 8) == 0) {
                i7 |= 3072;
            } else if ((i4 & 3072) == 0) {
                i7 |= true != hmlVarC.F(null) ? 1024 : 2048;
            }
            i9 = i6 & 16;
            if (i9 == 0) {
                i7 |= 24576;
                i10 = i9;
            } else {
                i10 = i9;
                if ((i4 & 24576) == 0) {
                    i7 |= true != hmlVarC.C(j2) ? 8192 : 16384;
                }
                if ((i6 & 32) != 0) {
                    i7 |= 196608;
                } else {
                    int i39 = i7;
                    if ((i4 & 196608) == 0) {
                        i7 = i39 | (true != hmlVarC.D(null) ? 65536 : 131072);
                    }
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else {
                    int i40 = i7;
                    if ((i4 & 1572864) == 0) {
                        i7 = i40 | (true != hmlVarC.D(null) ? 524288 : 1048576);
                    }
                }
                if ((i6 & 128) != 0) {
                    i7 |= 12582912;
                } else {
                    int i41 = i7;
                    if ((i4 & 12582912) == 0) {
                        i7 = i41 | (true != hmlVarC.D(null) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT);
                    }
                }
                i11 = i6 & 256;
                if (i11 != 0) {
                    i7 |= 100663296;
                } else {
                    if ((i4 & 100663296) == 0) {
                        i12 = i11;
                        i7 |= true != hmlVarC.C(j3) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                    }
                    if ((i6 & 512) == 0) {
                        i7 |= 805306368;
                    } else {
                        int i42 = i7;
                        if ((i4 & 805306368) == 0) {
                            i7 = i42 | (true != hmlVarC.D(null) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912);
                        }
                        i13 = i6 & 1024;
                        if (i13 != 0) {
                            i15 = i7;
                            i16 = i5 | 6;
                            i14 = i13;
                        } else if ((i5 & 6) == 0) {
                            i14 = i13;
                            i15 = i7;
                            i16 = (true != hmlVarC.D(khkVar) ? 2 : 4) | i5;
                        } else {
                            i14 = i13;
                            i15 = i7;
                            i16 = i5;
                        }
                        i17 = i6 & 2048;
                        if (i17 != 0) {
                            i16 |= 48;
                            j6 = j4;
                        } else {
                            j6 = j4;
                            if ((i5 & 48) == 0) {
                                i16 |= true != hmlVarC.C(j6) ? 16 : 32;
                            }
                        }
                        i18 = i6 & 4096;
                        if (i18 != 0) {
                            i16 |= 384;
                            i19 = i18;
                        } else {
                            i19 = i18;
                            if ((i5 & 384) == 0) {
                                i16 |= true == hmlVarC.B(i) ? 256 : 128;
                            }
                        }
                        i20 = i6 & 8192;
                        boolean z4 = i20 == 0;
                        if (i20 != 0) {
                            i16 |= 3072;
                        } else if ((i5 & 3072) == 0) {
                            i16 |= true == hmlVarC.E(z) ? 2048 : 1024;
                        }
                        i21 = i6 & 16384;
                        if (i21 != 0) {
                            i16 |= 24576;
                        } else {
                            if ((i5 & 24576) == 0) {
                                i22 = i21;
                                i16 |= true == hmlVarC.B(i2) ? 16384 : 8192;
                            }
                            i23 = 32768 & i6;
                            int i43 = i23 == 0 ? 0 : 1;
                            if (i23 == 0) {
                                i16 |= 196608;
                            } else if ((i5 & 196608) == 0) {
                                i16 |= true != hmlVarC.B(i3) ? 65536 : 131072;
                            }
                            i24 = 65536 & i6;
                            if (i24 == 0) {
                                i16 |= 1572864;
                            } else {
                                if ((i5 & 1572864) == 0) {
                                    i25 = i24;
                                    i16 |= true != hmlVarC.F(map) ? 524288 : 1048576;
                                }
                                i26 = i6 & 131072;
                                if (i26 == 0) {
                                    if ((i5 & 12582912) == 0) {
                                        i27 = i26;
                                        i16 |= true != hmlVarC.F(fdapVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                                    }
                                    if ((100663296 & i5) == 0) {
                                        i16 |= true != hmlVarC.D(jyqVar) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                                    }
                                    if (hmlVarC.J((i15 & 306783379) == 306783378 || (38347923 & i16) != 38347922, i15 & 1)) {
                                        hmlVar2 = hmlVarC;
                                        hmlVar2.s();
                                        j7 = j2;
                                        i28 = i2;
                                        i29 = i3;
                                        map2 = map;
                                        fdapVar2 = fdapVar;
                                        j8 = j6;
                                        j9 = j5;
                                        j10 = j3;
                                        khkVar2 = khkVar;
                                        i30 = i;
                                        z2 = z;
                                    } else {
                                        hmlVarC.t();
                                        if ((i4 & 1) == 0 || hmlVarC.G()) {
                                            if (i38 != 0) {
                                                icsVar2 = ics.e;
                                            }
                                            j11 = i8 != 0 ? ije.h : j5;
                                            j12 = i10 != 0 ? kjl.a : j2;
                                            j13 = i12 != 0 ? kjl.a : j3;
                                            khk khkVar4 = i14 != 0 ? null : khkVar;
                                            if (i17 != 0) {
                                                j6 = kjl.a;
                                            }
                                            int i44 = i19 != 0 ? 1 : i;
                                            z3 = (!z4) | z;
                                            i31 = i22 != 0 ? Alert.DURATION_SHOW_INDEFINITELY : i2;
                                            int i45 = (i43 ^ 1) | i3;
                                            map3 = i25 != 0 ? fcvp.a : map;
                                            if (i27 != 0) {
                                                hmw hmwVar = (hmw) hmlVarC;
                                                i32 = i44;
                                                Object objS = hmwVar.S();
                                                i33 = i45;
                                                if (objS == hmk.a) {
                                                    objS = new fdap() { // from class: gyf
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.fdap
                                                        public final Object invoke(Object obj) {
                                                            hpt hptVar = gyj.a;
                                                            return fctx.a;
                                                        }
                                                    };
                                                    hmwVar.af(objS);
                                                }
                                                fdapVar3 = (fdap) objS;
                                            } else {
                                                i32 = i44;
                                                i33 = i45;
                                                fdapVar3 = fdapVar;
                                            }
                                            i34 = i32;
                                            i35 = i33;
                                            fdapVar4 = fdapVar3;
                                            khkVar3 = khkVar4;
                                        } else {
                                            hmlVarC.s();
                                            j12 = j2;
                                            j13 = j3;
                                            khkVar3 = khkVar;
                                            i34 = i;
                                            z3 = z;
                                            i35 = i3;
                                            map3 = map;
                                            fdapVar4 = fdapVar;
                                            j11 = j5;
                                            i31 = i2;
                                        }
                                        hmlVarC.l();
                                        int i46 = i34;
                                        hmlVarC.v(1676919644);
                                        if (j11 != 16) {
                                            i36 = i35;
                                            jF = j11;
                                        } else {
                                            hmlVarC.v(1676920417);
                                            jF = jyqVar.f();
                                            if (jF == 16) {
                                                i36 = i35;
                                                jF = ((ije) hmlVarC.e(gea.a)).i;
                                            } else {
                                                i36 = i35;
                                            }
                                            ((hmw) hmlVarC).ab();
                                        }
                                        hmw hmwVar2 = (hmw) hmlVarC;
                                        hmwVar2.ab();
                                        long j14 = glz.a(hmlVarC).a;
                                        boolean zC = hmlVarC.C(j14);
                                        Object objS2 = hmwVar2.S();
                                        if (zC || objS2 == hmk.a) {
                                            objS2 = new jyj(new jxx(j14, 0L, null, null, null, null, null, 0L, null, null, null, 0L, khl.b, null, 61438), 14);
                                            hmwVar2.af(objS2);
                                        }
                                        final jyj jyjVar = (jyj) objS2;
                                        boolean zD = ((i15 & 14) == 4) | hmlVarC.D(jyjVar);
                                        Object objS3 = hmwVar2.S();
                                        if (zD || objS3 == hmk.a) {
                                            objS3 = juoVar.b(new fdap() { // from class: gyi
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdap
                                                public final Object invoke(Object obj) {
                                                    jum jumVar = (jum) obj;
                                                    Object obj2 = jumVar.a;
                                                    hpt hptVar = gyj.a;
                                                    jui juiVar = (jui) obj2;
                                                    boolean z5 = juiVar instanceof jux;
                                                    jyj jyjVar2 = jyjVar;
                                                    if (z5) {
                                                        jux juxVar = (jux) juiVar;
                                                        if (juxVar.b == null) {
                                                            jumVar.getClass();
                                                            return jum.a(jumVar, new jux(juxVar.a, jyjVar2), 0, 14);
                                                        }
                                                    }
                                                    if (!(juiVar instanceof juw)) {
                                                        return jumVar;
                                                    }
                                                    juw juwVar = (juw) juiVar;
                                                    if (juwVar.b != null) {
                                                        return jumVar;
                                                    }
                                                    jumVar.getClass();
                                                    String str = juwVar.a;
                                                    juz juzVar = juwVar.c;
                                                    return jum.a(jumVar, new juw(str, jyjVar2), 0, 14);
                                                }
                                            });
                                            hmwVar2.af(objS3);
                                        }
                                        int i47 = i16 >> 12;
                                        int i48 = i16 << 6;
                                        int i49 = i36;
                                        fdap fdapVar5 = fdapVar4;
                                        exb.b((juo) objS3, icsVar2, jyq.z(jyqVar, jF, j12, null, null, j13, khkVar3 != null ? khkVar3.a : Integer.MIN_VALUE, j6, 16609104), fdapVar5, i46, z3, i31, i49, map3, null, hmlVarC, (i15 & 112) | (i47 & 7168) | (57344 & i48) | (458752 & i48) | (3670016 & i48) | (29360128 & i48) | (234881024 & i48), (i15 >> 9) & 14, 512);
                                        hmlVar2 = hmlVarC;
                                        fdapVar2 = fdapVar5;
                                        map2 = map3;
                                        i29 = i49;
                                        j7 = j12;
                                        khkVar2 = khkVar3;
                                        i28 = i31;
                                        j10 = j13;
                                        z2 = z3;
                                        i30 = i46;
                                        j8 = j6;
                                        j9 = j11;
                                    }
                                    hpxVarL = hmlVar2.L();
                                    if (hpxVarL == null) {
                                        final ics icsVar3 = icsVar2;
                                        final int i50 = i28;
                                        hpxVarL.d = new fdat() { // from class: gyg
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdat
                                            public final Object a(Object obj, Object obj2) {
                                                ((Integer) obj2).intValue();
                                                juo juoVar2 = juoVar;
                                                ics icsVar4 = icsVar3;
                                                long j15 = j9;
                                                long j16 = j7;
                                                long j17 = j10;
                                                khk khkVar5 = khkVar2;
                                                long j18 = j8;
                                                int i51 = i30;
                                                boolean z5 = z2;
                                                int i52 = i50;
                                                int i53 = i29;
                                                Map map4 = map2;
                                                int i54 = i4;
                                                fdap fdapVar6 = fdapVar2;
                                                int iA = hpy.a(i54 | 1);
                                                int iA2 = hpy.a(i5);
                                                gyj.b(juoVar2, icsVar4, j15, j16, j17, khkVar5, j18, i51, z5, i52, i53, map4, fdapVar6, jyqVar, (hml) obj, iA, iA2, i6);
                                                return fctx.a;
                                            }
                                        };
                                        return;
                                    }
                                    return;
                                }
                                i16 |= 12582912;
                                i27 = i26;
                                if ((100663296 & i5) == 0) {
                                }
                                if (hmlVarC.J((i15 & 306783379) == 306783378 || (38347923 & i16) != 38347922, i15 & 1)) {
                                }
                                hpxVarL = hmlVar2.L();
                                if (hpxVarL == null) {
                                }
                            }
                            i25 = i24;
                            i26 = i6 & 131072;
                            if (i26 == 0) {
                            }
                            i27 = i26;
                            if ((100663296 & i5) == 0) {
                            }
                            if (hmlVarC.J((i15 & 306783379) == 306783378 || (38347923 & i16) != 38347922, i15 & 1)) {
                            }
                            hpxVarL = hmlVar2.L();
                            if (hpxVarL == null) {
                            }
                        }
                        i22 = i21;
                        i23 = 32768 & i6;
                        if (i23 == 0) {
                        }
                        if (i23 == 0) {
                        }
                        i24 = 65536 & i6;
                        if (i24 == 0) {
                        }
                        i25 = i24;
                        i26 = i6 & 131072;
                        if (i26 == 0) {
                        }
                        i27 = i26;
                        if ((100663296 & i5) == 0) {
                        }
                        if (hmlVarC.J((i15 & 306783379) == 306783378 || (38347923 & i16) != 38347922, i15 & 1)) {
                        }
                        hpxVarL = hmlVar2.L();
                        if (hpxVarL == null) {
                        }
                    }
                    i13 = i6 & 1024;
                    if (i13 != 0) {
                    }
                    i17 = i6 & 2048;
                    if (i17 != 0) {
                    }
                    i18 = i6 & 4096;
                    if (i18 != 0) {
                    }
                    i20 = i6 & 8192;
                    if (i20 == 0) {
                    }
                    if (i20 != 0) {
                    }
                    i21 = i6 & 16384;
                    if (i21 != 0) {
                    }
                    i22 = i21;
                    i23 = 32768 & i6;
                    if (i23 == 0) {
                    }
                    if (i23 == 0) {
                    }
                    i24 = 65536 & i6;
                    if (i24 == 0) {
                    }
                    i25 = i24;
                    i26 = i6 & 131072;
                    if (i26 == 0) {
                    }
                    i27 = i26;
                    if ((100663296 & i5) == 0) {
                    }
                    if (hmlVarC.J((i15 & 306783379) == 306783378 || (38347923 & i16) != 38347922, i15 & 1)) {
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL == null) {
                    }
                }
                i12 = i11;
                if ((i6 & 512) == 0) {
                }
                i13 = i6 & 1024;
                if (i13 != 0) {
                }
                i17 = i6 & 2048;
                if (i17 != 0) {
                }
                i18 = i6 & 4096;
                if (i18 != 0) {
                }
                i20 = i6 & 8192;
                if (i20 == 0) {
                }
                if (i20 != 0) {
                }
                i21 = i6 & 16384;
                if (i21 != 0) {
                }
                i22 = i21;
                i23 = 32768 & i6;
                if (i23 == 0) {
                }
                if (i23 == 0) {
                }
                i24 = 65536 & i6;
                if (i24 == 0) {
                }
                i25 = i24;
                i26 = i6 & 131072;
                if (i26 == 0) {
                }
                i27 = i26;
                if ((100663296 & i5) == 0) {
                }
                if (hmlVarC.J((i15 & 306783379) == 306783378 || (38347923 & i16) != 38347922, i15 & 1)) {
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                }
            }
            if ((i6 & 32) != 0) {
            }
            if ((i6 & 64) != 0) {
            }
            if ((i6 & 128) != 0) {
            }
            i11 = i6 & 256;
            if (i11 != 0) {
            }
            i12 = i11;
            if ((i6 & 512) == 0) {
            }
            i13 = i6 & 1024;
            if (i13 != 0) {
            }
            i17 = i6 & 2048;
            if (i17 != 0) {
            }
            i18 = i6 & 4096;
            if (i18 != 0) {
            }
            i20 = i6 & 8192;
            if (i20 == 0) {
            }
            if (i20 != 0) {
            }
            i21 = i6 & 16384;
            if (i21 != 0) {
            }
            i22 = i21;
            i23 = 32768 & i6;
            if (i23 == 0) {
            }
            if (i23 == 0) {
            }
            i24 = 65536 & i6;
            if (i24 == 0) {
            }
            i25 = i24;
            i26 = i6 & 131072;
            if (i26 == 0) {
            }
            i27 = i26;
            if ((100663296 & i5) == 0) {
            }
            if (hmlVarC.J((i15 & 306783379) == 306783378 || (38347923 & i16) != 38347922, i15 & 1)) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        if ((i6 & 8) == 0) {
        }
        i9 = i6 & 16;
        if (i9 == 0) {
        }
        if ((i6 & 32) != 0) {
        }
        if ((i6 & 64) != 0) {
        }
        if ((i6 & 128) != 0) {
        }
        i11 = i6 & 256;
        if (i11 != 0) {
        }
        i12 = i11;
        if ((i6 & 512) == 0) {
        }
        i13 = i6 & 1024;
        if (i13 != 0) {
        }
        i17 = i6 & 2048;
        if (i17 != 0) {
        }
        i18 = i6 & 4096;
        if (i18 != 0) {
        }
        i20 = i6 & 8192;
        if (i20 == 0) {
        }
        if (i20 != 0) {
        }
        i21 = i6 & 16384;
        if (i21 != 0) {
        }
        i22 = i21;
        i23 = 32768 & i6;
        if (i23 == 0) {
        }
        if (i23 == 0) {
        }
        i24 = 65536 & i6;
        if (i24 == 0) {
        }
        i25 = i24;
        i26 = i6 & 131072;
        if (i26 == 0) {
        }
        i27 = i26;
        if ((100663296 & i5) == 0) {
        }
        if (hmlVarC.J((i15 & 306783379) == 306783378 || (38347923 & i16) != 38347922, i15 & 1)) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:271:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final String str, ics icsVar, long j, long j2, kbw kbwVar, kcc kccVar, long j3, khk khkVar, long j4, int i, boolean z, int i2, int i3, fdap fdapVar, jyq jyqVar, hml hmlVar, final int i4, final int i5, final int i6) {
        int i7;
        ics icsVar2;
        int i8;
        long j5;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        long j6;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        hml hmlVar2;
        final long j7;
        final khk khkVar2;
        final boolean z2;
        final int i31;
        final fdap fdapVar2;
        final jyq jyqVar2;
        final int i32;
        final long j8;
        final ics icsVar3;
        final long j9;
        final int i33;
        final long j10;
        final kbw kbwVar2;
        final kcc kccVar2;
        hpx hpxVarL;
        long j11;
        long j12;
        kbw kbwVar3;
        kcc kccVar3;
        long j13;
        khk khkVar3;
        int i34;
        boolean z3;
        fdap fdapVar3;
        jyq jyqVar3;
        long jF;
        kbw kbwVar4;
        int i35 = i6 & 1;
        hml hmlVarC = hmlVar.c(1809465675);
        if (i35 != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i7 = (true != hmlVarC.D(str) ? 2 : 4) | i4;
        } else {
            i7 = i4;
        }
        int i36 = i6 & 2;
        if (i36 != 0) {
            i7 |= 48;
        } else {
            if ((i4 & 48) == 0) {
                icsVar2 = icsVar;
                i7 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i8 = i6 & 4;
            if (i8 == 0) {
                i7 |= 384;
                j5 = j;
            } else {
                j5 = j;
                if ((i4 & 384) == 0) {
                    i7 |= true != hmlVarC.C(j5) ? 128 : 256;
                }
            }
            if ((i6 & 8) == 0) {
                i7 |= 3072;
            } else if ((i4 & 3072) == 0) {
                i7 |= true != hmlVarC.F(null) ? 1024 : 2048;
            }
            i9 = i6 & 16;
            if (i9 == 0) {
                i7 |= 24576;
                i10 = i9;
            } else {
                i10 = i9;
                if ((i4 & 24576) == 0) {
                    i7 |= true != hmlVarC.C(j2) ? 8192 : 16384;
                }
                i11 = i6 & 32;
                if (i11 != 0) {
                    i7 |= 196608;
                } else {
                    if ((i4 & 196608) == 0) {
                        i12 = i11;
                        i7 |= true != hmlVarC.D(kbwVar) ? 65536 : 131072;
                    }
                    i13 = i6 & 64;
                    if (i13 == 0) {
                        i7 |= 1572864;
                    } else {
                        if ((i4 & 1572864) == 0) {
                            i14 = i13;
                            i7 |= true != hmlVarC.D(kccVar) ? 524288 : 1048576;
                        }
                        if ((i6 & 128) != 0) {
                            i7 |= 12582912;
                        } else if ((i4 & 12582912) == 0) {
                            i7 |= true != hmlVarC.D(null) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                        }
                        i15 = i6 & 256;
                        if (i15 != 0) {
                            i7 |= 100663296;
                        } else if ((i4 & 100663296) == 0) {
                            i7 |= true != hmlVarC.C(j3) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                        }
                        if ((i6 & 512) != 0) {
                            i7 |= 805306368;
                            i16 = i15;
                        } else {
                            i16 = i15;
                            if ((i4 & 805306368) == 0) {
                                i7 |= true != hmlVarC.D(null) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                            }
                            i17 = i6 & 1024;
                            if (i17 == 0) {
                                i19 = i5 | 6;
                                i18 = i17;
                            } else {
                                i18 = i17;
                                if ((i5 & 6) == 0) {
                                    i19 = i5 | (true != hmlVarC.D(khkVar) ? 2 : 4);
                                } else {
                                    i19 = i5;
                                }
                            }
                            i20 = i6 & 2048;
                            if (i20 == 0) {
                                i19 |= 48;
                                j6 = j4;
                            } else {
                                j6 = j4;
                                if ((i5 & 48) == 0) {
                                    i21 = i20;
                                    i19 |= true != hmlVarC.C(j6) ? 16 : 32;
                                }
                                int i37 = i19;
                                i22 = i6 & 4096;
                                if (i22 != 0) {
                                    i23 = i37 | 384;
                                } else if ((i5 & 384) == 0) {
                                    i23 = i37 | (true == hmlVarC.B(i) ? 256 : 128);
                                } else {
                                    i23 = i37;
                                }
                                i24 = i6 & 8192;
                                boolean z4 = i24 == 0;
                                if (i24 != 0) {
                                    i23 |= 3072;
                                } else if ((i5 & 3072) == 0) {
                                    i23 |= true == hmlVarC.E(z) ? 2048 : 1024;
                                }
                                i25 = i6 & 16384;
                                if (i25 != 0) {
                                    i23 |= 24576;
                                    i26 = i2;
                                    i27 = i25;
                                } else if ((i5 & 24576) == 0) {
                                    i26 = i2;
                                    i27 = i25;
                                    i23 |= true == hmlVarC.B(i26) ? 16384 : 8192;
                                } else {
                                    i26 = i2;
                                    i27 = i25;
                                }
                                i28 = 32768 & i6;
                                int i38 = i28 != 0 ? 0 : 1;
                                if (i28 != 0) {
                                    i23 |= 196608;
                                } else if ((i5 & 196608) == 0) {
                                    i23 |= true != hmlVarC.B(i3) ? 65536 : 131072;
                                }
                                i29 = i6 & 65536;
                                if (i29 == 0) {
                                    if ((i5 & 1572864) == 0) {
                                        i30 = i29;
                                        i23 |= true != hmlVarC.F(fdapVar) ? 524288 : 1048576;
                                    }
                                    if ((i5 & 12582912) == 0) {
                                        i23 |= ((i6 & 131072) == 0 && hmlVarC.D(jyqVar)) ? VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT : 4194304;
                                    }
                                    if (hmlVarC.J((306783379 & i7) == 306783378 || (4793491 & i23) != 4793490, i7 & 1)) {
                                        hmlVar2 = hmlVarC;
                                        hmlVar2.s();
                                        j7 = j3;
                                        khkVar2 = khkVar;
                                        z2 = z;
                                        i31 = i3;
                                        fdapVar2 = fdapVar;
                                        jyqVar2 = jyqVar;
                                        i32 = i26;
                                        j8 = j5;
                                        icsVar3 = icsVar2;
                                        j9 = j2;
                                        i33 = i;
                                        j10 = j6;
                                        kbwVar2 = kbwVar;
                                        kccVar2 = kccVar;
                                    } else {
                                        int i39 = i6 & 131072;
                                        hmlVarC.t();
                                        if ((i4 & 1) == 0 || hmlVarC.G()) {
                                            if (i36 != 0) {
                                                icsVar2 = ics.e;
                                            }
                                            j11 = i8 != 0 ? ije.h : j5;
                                            j12 = i10 != 0 ? kjl.a : j2;
                                            kbwVar3 = i12 != 0 ? null : kbwVar;
                                            kccVar3 = i14 != 0 ? null : kccVar;
                                            j13 = i16 != 0 ? kjl.a : j3;
                                            khkVar3 = i18 != 0 ? null : khkVar;
                                            if (i21 != 0) {
                                                j6 = kjl.a;
                                            }
                                            i34 = i22 != 0 ? 1 : i;
                                            z3 = (!z4) | z;
                                            if (i27 != 0) {
                                                i26 = Alert.DURATION_SHOW_INDEFINITELY;
                                            }
                                            i31 = (i38 ^ 1) | i3;
                                            fdapVar3 = i30 != 0 ? null : fdapVar;
                                            if (i39 != 0) {
                                                i23 &= -29360129;
                                                jyqVar3 = (jyq) hmlVarC.e(a);
                                            } else {
                                                jyqVar3 = jyqVar;
                                            }
                                        } else {
                                            hmlVarC.s();
                                            if (i39 != 0) {
                                                i23 &= -29360129;
                                            }
                                            j12 = j2;
                                            kbwVar3 = kbwVar;
                                            j13 = j3;
                                            khkVar3 = khkVar;
                                            i34 = i;
                                            z3 = z;
                                            i31 = i3;
                                            fdapVar3 = fdapVar;
                                            jyqVar3 = jyqVar;
                                            j11 = j5;
                                            kccVar3 = kccVar;
                                        }
                                        hmlVarC.l();
                                        jyq jyqVar4 = jyqVar3;
                                        hmlVarC.v(-565217106);
                                        if (j11 != 16) {
                                            kbwVar4 = kbwVar3;
                                            jF = j11;
                                        } else {
                                            hmlVarC.v(-565216333);
                                            jF = jyqVar4.f();
                                            if (jF == 16) {
                                                kbwVar4 = kbwVar3;
                                                jF = ((ije) hmlVarC.e(gea.a)).i;
                                            } else {
                                                kbwVar4 = kbwVar3;
                                            }
                                            ((hmw) hmlVarC).ab();
                                        }
                                        ((hmw) hmlVarC).ab();
                                        long j14 = j6;
                                        kbwVar2 = kbwVar4;
                                        int i40 = i23 >> 9;
                                        int i41 = i23 << 6;
                                        exb.c(str, icsVar2, jyq.z(jyqVar4, jF, j12, kccVar3, kbwVar4, j13, khkVar3 != null ? khkVar3.a : Integer.MIN_VALUE, j14, 16609104), fdapVar3, i34, z3, i26, i31, null, hmlVarC, (i41 & 29360128) | (i40 & 7168) | (i7 & 126) | (57344 & i41) | (458752 & i41) | (3670016 & i41) | ((i7 << 18) & 1879048192), 256);
                                        hmlVar2 = hmlVarC;
                                        j8 = j11;
                                        kccVar2 = kccVar3;
                                        icsVar3 = icsVar2;
                                        khkVar2 = khkVar3;
                                        z2 = z3;
                                        j10 = j14;
                                        fdapVar2 = fdapVar3;
                                        jyqVar2 = jyqVar4;
                                        i32 = i26;
                                        i33 = i34;
                                        j9 = j12;
                                        j7 = j13;
                                    }
                                    hpxVarL = hmlVar2.L();
                                    if (hpxVarL == null) {
                                        hpxVarL.d = new fdat() { // from class: gye
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdat
                                            public final Object a(Object obj, Object obj2) {
                                                ((Integer) obj2).intValue();
                                                String str2 = str;
                                                ics icsVar4 = icsVar3;
                                                long j15 = j8;
                                                long j16 = j9;
                                                kbw kbwVar5 = kbwVar2;
                                                kcc kccVar4 = kccVar2;
                                                long j17 = j7;
                                                khk khkVar4 = khkVar2;
                                                long j18 = j10;
                                                int i42 = i33;
                                                boolean z5 = z2;
                                                int i43 = i32;
                                                int i44 = i31;
                                                int i45 = i4;
                                                fdap fdapVar4 = fdapVar2;
                                                int iA = hpy.a(i45 | 1);
                                                int iA2 = hpy.a(i5);
                                                gyj.c(str2, icsVar4, j15, j16, kbwVar5, kccVar4, j17, khkVar4, j18, i42, z5, i43, i44, fdapVar4, jyqVar2, (hml) obj, iA, iA2, i6);
                                                return fctx.a;
                                            }
                                        };
                                        return;
                                    }
                                    return;
                                }
                                i23 |= 1572864;
                                i30 = i29;
                                if ((i5 & 12582912) == 0) {
                                }
                                if (hmlVarC.J((306783379 & i7) == 306783378 || (4793491 & i23) != 4793490, i7 & 1)) {
                                }
                                hpxVarL = hmlVar2.L();
                                if (hpxVarL == null) {
                                }
                            }
                            i21 = i20;
                            int i372 = i19;
                            i22 = i6 & 4096;
                            if (i22 != 0) {
                            }
                            i24 = i6 & 8192;
                            if (i24 == 0) {
                            }
                            if (i24 != 0) {
                            }
                            i25 = i6 & 16384;
                            if (i25 != 0) {
                            }
                            i28 = 32768 & i6;
                            if (i28 != 0) {
                            }
                            if (i28 != 0) {
                            }
                            i29 = i6 & 65536;
                            if (i29 == 0) {
                            }
                            i30 = i29;
                            if ((i5 & 12582912) == 0) {
                            }
                            if (hmlVarC.J((306783379 & i7) == 306783378 || (4793491 & i23) != 4793490, i7 & 1)) {
                            }
                            hpxVarL = hmlVar2.L();
                            if (hpxVarL == null) {
                            }
                        }
                        i17 = i6 & 1024;
                        if (i17 == 0) {
                        }
                        i20 = i6 & 2048;
                        if (i20 == 0) {
                        }
                        i21 = i20;
                        int i3722 = i19;
                        i22 = i6 & 4096;
                        if (i22 != 0) {
                        }
                        i24 = i6 & 8192;
                        if (i24 == 0) {
                        }
                        if (i24 != 0) {
                        }
                        i25 = i6 & 16384;
                        if (i25 != 0) {
                        }
                        i28 = 32768 & i6;
                        if (i28 != 0) {
                        }
                        if (i28 != 0) {
                        }
                        i29 = i6 & 65536;
                        if (i29 == 0) {
                        }
                        i30 = i29;
                        if ((i5 & 12582912) == 0) {
                        }
                        if (hmlVarC.J((306783379 & i7) == 306783378 || (4793491 & i23) != 4793490, i7 & 1)) {
                        }
                        hpxVarL = hmlVar2.L();
                        if (hpxVarL == null) {
                        }
                    }
                    i14 = i13;
                    if ((i6 & 128) != 0) {
                    }
                    i15 = i6 & 256;
                    if (i15 != 0) {
                    }
                    if ((i6 & 512) != 0) {
                    }
                    i17 = i6 & 1024;
                    if (i17 == 0) {
                    }
                    i20 = i6 & 2048;
                    if (i20 == 0) {
                    }
                    i21 = i20;
                    int i37222 = i19;
                    i22 = i6 & 4096;
                    if (i22 != 0) {
                    }
                    i24 = i6 & 8192;
                    if (i24 == 0) {
                    }
                    if (i24 != 0) {
                    }
                    i25 = i6 & 16384;
                    if (i25 != 0) {
                    }
                    i28 = 32768 & i6;
                    if (i28 != 0) {
                    }
                    if (i28 != 0) {
                    }
                    i29 = i6 & 65536;
                    if (i29 == 0) {
                    }
                    i30 = i29;
                    if ((i5 & 12582912) == 0) {
                    }
                    if (hmlVarC.J((306783379 & i7) == 306783378 || (4793491 & i23) != 4793490, i7 & 1)) {
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL == null) {
                    }
                }
                i12 = i11;
                i13 = i6 & 64;
                if (i13 == 0) {
                }
                i14 = i13;
                if ((i6 & 128) != 0) {
                }
                i15 = i6 & 256;
                if (i15 != 0) {
                }
                if ((i6 & 512) != 0) {
                }
                i17 = i6 & 1024;
                if (i17 == 0) {
                }
                i20 = i6 & 2048;
                if (i20 == 0) {
                }
                i21 = i20;
                int i372222 = i19;
                i22 = i6 & 4096;
                if (i22 != 0) {
                }
                i24 = i6 & 8192;
                if (i24 == 0) {
                }
                if (i24 != 0) {
                }
                i25 = i6 & 16384;
                if (i25 != 0) {
                }
                i28 = 32768 & i6;
                if (i28 != 0) {
                }
                if (i28 != 0) {
                }
                i29 = i6 & 65536;
                if (i29 == 0) {
                }
                i30 = i29;
                if ((i5 & 12582912) == 0) {
                }
                if (hmlVarC.J((306783379 & i7) == 306783378 || (4793491 & i23) != 4793490, i7 & 1)) {
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                }
            }
            i11 = i6 & 32;
            if (i11 != 0) {
            }
            i12 = i11;
            i13 = i6 & 64;
            if (i13 == 0) {
            }
            i14 = i13;
            if ((i6 & 128) != 0) {
            }
            i15 = i6 & 256;
            if (i15 != 0) {
            }
            if ((i6 & 512) != 0) {
            }
            i17 = i6 & 1024;
            if (i17 == 0) {
            }
            i20 = i6 & 2048;
            if (i20 == 0) {
            }
            i21 = i20;
            int i3722222 = i19;
            i22 = i6 & 4096;
            if (i22 != 0) {
            }
            i24 = i6 & 8192;
            if (i24 == 0) {
            }
            if (i24 != 0) {
            }
            i25 = i6 & 16384;
            if (i25 != 0) {
            }
            i28 = 32768 & i6;
            if (i28 != 0) {
            }
            if (i28 != 0) {
            }
            i29 = i6 & 65536;
            if (i29 == 0) {
            }
            i30 = i29;
            if ((i5 & 12582912) == 0) {
            }
            if (hmlVarC.J((306783379 & i7) == 306783378 || (4793491 & i23) != 4793490, i7 & 1)) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        if ((i6 & 8) == 0) {
        }
        i9 = i6 & 16;
        if (i9 == 0) {
        }
        i11 = i6 & 32;
        if (i11 != 0) {
        }
        i12 = i11;
        i13 = i6 & 64;
        if (i13 == 0) {
        }
        i14 = i13;
        if ((i6 & 128) != 0) {
        }
        i15 = i6 & 256;
        if (i15 != 0) {
        }
        if ((i6 & 512) != 0) {
        }
        i17 = i6 & 1024;
        if (i17 == 0) {
        }
        i20 = i6 & 2048;
        if (i20 == 0) {
        }
        i21 = i20;
        int i37222222 = i19;
        i22 = i6 & 4096;
        if (i22 != 0) {
        }
        i24 = i6 & 8192;
        if (i24 == 0) {
        }
        if (i24 != 0) {
        }
        i25 = i6 & 16384;
        if (i25 != 0) {
        }
        i28 = 32768 & i6;
        if (i28 != 0) {
        }
        if (i28 != 0) {
        }
        i29 = i6 & 65536;
        if (i29 == 0) {
        }
        i30 = i29;
        if ((i5 & 12582912) == 0) {
        }
        if (hmlVarC.J((306783379 & i7) == 306783378 || (4793491 & i23) != 4793490, i7 & 1)) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }
}
