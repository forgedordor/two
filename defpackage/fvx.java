package defpackage;

import androidx.car.app.model.Alert;
import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fvx {
    public static final hpt a = new hnz(hsi.a, new fdae() { // from class: fvt
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            hpt hptVar = fvx.a;
            return fwa.a;
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final jyq jyqVar, final fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-13499697);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(jyqVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hpt hptVar = a;
            hnj.a(hptVar.c(((jyq) hmlVarC.e(hptVar)).m(jyqVar)), fdatVar, hmlVarC, (i2 & 112) | 8);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: fvv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    jyq jyqVar2 = jyqVar;
                    int iA = hpy.a(i4 | 1);
                    fvx.a(jyqVar2, fdatVar, (hml) obj, iA);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: exb.d(java.lang.String, ics, jyq, fdap, int, boolean, int, int, ijh, hml, int):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final String str, ics icsVar, long j, long j2, long j3, long j4, int i, boolean z, int i2, int i3, fdap fdapVar, jyq jyqVar, hml hmlVar, final int i4, final int i5, final int i6) {
        int i7;
        ics icsVar2;
        int i8;
        long j5;
        int i9;
        int i10;
        int i11;
        int i12;
        long j6;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        long j7;
        long j8;
        int i25;
        boolean z2;
        int i26;
        int i27;
        fdap fdapVar2;
        jyq jyqVar2;
        long jF;
        boolean zC;
        hmw hmwVar;
        Object objS;
        hml hmlVar2;
        final long j9;
        final ics icsVar3;
        final long j10;
        final fdap fdapVar3;
        final int i28;
        final boolean z3;
        final jyq jyqVar3;
        final int i29;
        final long j11;
        final long j12;
        final int i30;
        hpx hpxVarL;
        int i31;
        int i32;
        int i33 = i6 & 1;
        hml hmlVarC = hmlVar.c(1028090691);
        if (i33 != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i7 = (true != hmlVarC.D(str) ? 2 : 4) | i4;
        } else {
            i7 = i4;
        }
        int i34 = i6 & 2;
        if (i34 != 0) {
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
            i9 = i6 & 8;
            if (i9 == 0) {
                i7 |= 3072;
                i10 = i9;
            } else {
                i10 = i9;
                if ((i4 & 3072) == 0) {
                    i7 |= true != hmlVarC.C(j2) ? 1024 : 2048;
                }
                if ((i6 & 16) != 0) {
                    i7 |= 24576;
                } else if ((i4 & 24576) == 0) {
                    i7 |= true != hmlVarC.D(null) ? 8192 : 16384;
                }
                if ((i6 & 32) != 0) {
                    i7 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    i7 |= true != hmlVarC.D(null) ? 65536 : 131072;
                }
                if ((i6 & 64) != 0) {
                    i7 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    i7 |= true != hmlVarC.D(null) ? 524288 : 1048576;
                }
                i11 = i6 & 128;
                if (i11 != 0) {
                    i7 |= 12582912;
                } else if ((12582912 & i4) == 0) {
                    i7 |= true != hmlVarC.C(j3) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                }
                if ((i6 & 256) == 0) {
                    i32 = (i4 & 100663296) == 0 ? true != hmlVarC.D(null) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM : 100663296;
                    if ((i6 & 512) != 0) {
                        i31 = (i4 & 805306368) == 0 ? true != hmlVarC.D(null) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912 : 805306368;
                        i12 = i6 & 1024;
                        if (i12 != 0) {
                            i14 = i5 | 6;
                            j6 = j4;
                            i13 = i12;
                        } else {
                            j6 = j4;
                            if ((i5 & 6) == 0) {
                                i13 = i12;
                                i14 = i5 | (true != hmlVarC.C(j6) ? 2 : 4);
                            } else {
                                i13 = i12;
                                i14 = i5;
                            }
                        }
                        i15 = i6 & 2048;
                        if (i15 != 0) {
                            i14 |= 48;
                        } else {
                            if ((i5 & 48) == 0) {
                                i16 = i15;
                                i17 = i11;
                                i14 |= true != hmlVarC.B(i) ? 16 : 32;
                            }
                            i18 = i6 & 4096;
                            boolean z4 = i18 != 0;
                            if (i18 == 0) {
                                i14 |= 384;
                            } else if ((i5 & 384) == 0) {
                                i14 |= true == hmlVarC.E(z) ? 256 : 128;
                            }
                            i19 = i6 & 8192;
                            if (i19 == 0) {
                                i14 |= 3072;
                            } else {
                                if ((i5 & 3072) == 0) {
                                    i20 = i19;
                                    i14 |= true == hmlVarC.B(i2) ? 2048 : 1024;
                                }
                                i21 = i6 & 16384;
                                int i35 = i21 != 0 ? 0 : 1;
                                if (i21 != 0) {
                                    i14 |= 24576;
                                } else if ((i5 & 24576) == 0) {
                                    i14 |= true == hmlVarC.B(i3) ? 16384 : 8192;
                                }
                                i22 = 32768 & i6;
                                if (i22 == 0) {
                                    if ((i5 & 196608) == 0) {
                                        i23 = i22;
                                        i14 |= true != hmlVarC.F(fdapVar) ? 65536 : 131072;
                                    }
                                    if ((i5 & 1572864) == 0) {
                                        i14 |= ((i6 & 65536) == 0 && hmlVarC.D(jyqVar)) ? 1048576 : 524288;
                                    }
                                    if ((306783379 & i7) != 306783378 && (599187 & i14) == 599186 && hmlVarC.I()) {
                                        hmlVarC.s();
                                        i30 = i;
                                        fdapVar3 = fdapVar;
                                        jyqVar3 = jyqVar;
                                        hmlVar2 = hmlVarC;
                                        j10 = j6;
                                        j9 = j5;
                                        icsVar3 = icsVar2;
                                        j11 = j2;
                                        j12 = j3;
                                        z3 = z;
                                        i29 = i2;
                                        i28 = i3;
                                    } else {
                                        i24 = i6 & 65536;
                                        hmlVarC.t();
                                        if ((i4 & 1) != 0 || hmlVarC.G()) {
                                            if (i34 != 0) {
                                                icsVar2 = ics.e;
                                            }
                                            if (i8 != 0) {
                                                j5 = ije.h;
                                            }
                                            j7 = i10 == 0 ? kjl.a : j2;
                                            j8 = i17 == 0 ? kjl.a : j3;
                                            if (i13 != 0) {
                                                j6 = kjl.a;
                                            }
                                            i25 = i16 == 0 ? 1 : i;
                                            z2 = (!z4) | z;
                                            i26 = i20 == 0 ? Alert.DURATION_SHOW_INDEFINITELY : i2;
                                            i27 = (1 ^ i35) | i3;
                                            fdapVar2 = i23 == 0 ? null : fdapVar;
                                            if (i24 == 0) {
                                                i14 &= -3670017;
                                                jyqVar2 = (jyq) hmlVarC.e(a);
                                            }
                                            hmlVarC.l();
                                            jyq jyqVar4 = jyqVar2;
                                            int i36 = i27;
                                            long j13 = ((ije) hmlVarC.e(C0001for.a)).i;
                                            jF = j5 != 16 ? j5 : jyqVar4.f() != 16 ? jyqVar4.f() : ijg.f(ije.d(j13), ije.c(j13), ije.b(j13), ((Number) hmlVarC.e(fop.a)).floatValue(), ije.f(j13));
                                            long j14 = j6;
                                            jyq jyqVarZ = jyq.z(jyqVar4, 0L, j7, null, null, j8, Integer.MIN_VALUE, j14, 16609105);
                                            zC = hmlVarC.C(jF);
                                            hmwVar = (hmw) hmlVarC;
                                            objS = hmwVar.S();
                                            if (zC || objS == hmk.a) {
                                                objS = new fvw(jF);
                                                hmwVar.af(objS);
                                            }
                                            int i37 = i14 << 9;
                                            exb.d(str, icsVar2, jyqVarZ, fdapVar2, i25, z2, i26, i36, (ijh) objS, hmlVarC, ((i14 >> 6) & 7168) | (i7 & 126) | (57344 & i37) | (458752 & i37) | (3670016 & i37) | (i37 & 29360128));
                                            hmlVar2 = hmlVarC;
                                            j9 = j5;
                                            icsVar3 = icsVar2;
                                            j10 = j14;
                                            fdapVar3 = fdapVar2;
                                            i28 = i36;
                                            z3 = z2;
                                            jyqVar3 = jyqVar4;
                                            i29 = i26;
                                            j11 = j7;
                                            j12 = j8;
                                            i30 = i25;
                                        } else {
                                            hmlVarC.s();
                                            if (i24 != 0) {
                                                i14 &= -3670017;
                                            }
                                            j7 = j2;
                                            j8 = j3;
                                            i25 = i;
                                            z2 = z;
                                            i26 = i2;
                                            i27 = i3;
                                            fdapVar2 = fdapVar;
                                        }
                                        jyqVar2 = jyqVar;
                                        hmlVarC.l();
                                        jyq jyqVar42 = jyqVar2;
                                        int i362 = i27;
                                        long j132 = ((ije) hmlVarC.e(C0001for.a)).i;
                                        if (j5 != 16) {
                                        }
                                        long j142 = j6;
                                        jyq jyqVarZ2 = jyq.z(jyqVar42, 0L, j7, null, null, j8, Integer.MIN_VALUE, j142, 16609105);
                                        zC = hmlVarC.C(jF);
                                        hmwVar = (hmw) hmlVarC;
                                        objS = hmwVar.S();
                                        if (zC) {
                                            objS = new fvw(jF);
                                            hmwVar.af(objS);
                                            int i372 = i14 << 9;
                                            exb.d(str, icsVar2, jyqVarZ2, fdapVar2, i25, z2, i26, i362, (ijh) objS, hmlVarC, ((i14 >> 6) & 7168) | (i7 & 126) | (57344 & i372) | (458752 & i372) | (3670016 & i372) | (i372 & 29360128));
                                            hmlVar2 = hmlVarC;
                                            j9 = j5;
                                            icsVar3 = icsVar2;
                                            j10 = j142;
                                            fdapVar3 = fdapVar2;
                                            i28 = i362;
                                            z3 = z2;
                                            jyqVar3 = jyqVar42;
                                            i29 = i26;
                                            j11 = j7;
                                            j12 = j8;
                                            i30 = i25;
                                        }
                                    }
                                    hpxVarL = hmlVar2.L();
                                    if (hpxVarL == null) {
                                        hpxVarL.d = new fdat() { // from class: fvu
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdat
                                            public final Object a(Object obj, Object obj2) {
                                                ((Integer) obj2).intValue();
                                                String str2 = str;
                                                ics icsVar4 = icsVar3;
                                                long j15 = j9;
                                                long j16 = j11;
                                                long j17 = j12;
                                                long j18 = j10;
                                                int i38 = i30;
                                                boolean z5 = z3;
                                                int i39 = i29;
                                                int i40 = i28;
                                                int i41 = i4;
                                                fdap fdapVar4 = fdapVar3;
                                                int iA = hpy.a(i41 | 1);
                                                int iA2 = hpy.a(i5);
                                                fvx.b(str2, icsVar4, j15, j16, j17, j18, i38, z5, i39, i40, fdapVar4, jyqVar3, (hml) obj, iA, iA2, i6);
                                                return fctx.a;
                                            }
                                        };
                                        return;
                                    }
                                    return;
                                }
                                i14 |= 196608;
                                i23 = i22;
                                if ((i5 & 1572864) == 0) {
                                }
                                if ((306783379 & i7) != 306783378) {
                                    i24 = i6 & 65536;
                                    hmlVarC.t();
                                    if ((i4 & 1) != 0) {
                                        if (i34 != 0) {
                                        }
                                        if (i8 != 0) {
                                        }
                                        if (i10 == 0) {
                                        }
                                        if (i17 == 0) {
                                        }
                                        if (i13 != 0) {
                                        }
                                        if (i16 == 0) {
                                        }
                                        z2 = (!z4) | z;
                                        if (i20 == 0) {
                                        }
                                        i27 = (1 ^ i35) | i3;
                                        if (i23 == 0) {
                                        }
                                        if (i24 == 0) {
                                            jyqVar2 = jyqVar;
                                        }
                                        hmlVarC.l();
                                        jyq jyqVar422 = jyqVar2;
                                        int i3622 = i27;
                                        long j1322 = ((ije) hmlVarC.e(C0001for.a)).i;
                                        if (j5 != 16) {
                                        }
                                        long j1422 = j6;
                                        jyq jyqVarZ22 = jyq.z(jyqVar422, 0L, j7, null, null, j8, Integer.MIN_VALUE, j1422, 16609105);
                                        zC = hmlVarC.C(jF);
                                        hmwVar = (hmw) hmlVarC;
                                        objS = hmwVar.S();
                                        if (zC) {
                                        }
                                    }
                                }
                                hpxVarL = hmlVar2.L();
                                if (hpxVarL == null) {
                                }
                            }
                            i20 = i19;
                            i21 = i6 & 16384;
                            if (i21 != 0) {
                            }
                            if (i21 != 0) {
                            }
                            i22 = 32768 & i6;
                            if (i22 == 0) {
                            }
                            i23 = i22;
                            if ((i5 & 1572864) == 0) {
                            }
                            if ((306783379 & i7) != 306783378) {
                            }
                            hpxVarL = hmlVar2.L();
                            if (hpxVarL == null) {
                            }
                        }
                        i16 = i15;
                        i17 = i11;
                        i18 = i6 & 4096;
                        if (i18 != 0) {
                        }
                        if (i18 == 0) {
                        }
                        i19 = i6 & 8192;
                        if (i19 == 0) {
                        }
                        i20 = i19;
                        i21 = i6 & 16384;
                        if (i21 != 0) {
                        }
                        if (i21 != 0) {
                        }
                        i22 = 32768 & i6;
                        if (i22 == 0) {
                        }
                        i23 = i22;
                        if ((i5 & 1572864) == 0) {
                        }
                        if ((306783379 & i7) != 306783378) {
                        }
                        hpxVarL = hmlVar2.L();
                        if (hpxVarL == null) {
                        }
                    }
                    i7 |= i31;
                    i12 = i6 & 1024;
                    if (i12 != 0) {
                    }
                    i15 = i6 & 2048;
                    if (i15 != 0) {
                    }
                    i16 = i15;
                    i17 = i11;
                    i18 = i6 & 4096;
                    if (i18 != 0) {
                    }
                    if (i18 == 0) {
                    }
                    i19 = i6 & 8192;
                    if (i19 == 0) {
                    }
                    i20 = i19;
                    i21 = i6 & 16384;
                    if (i21 != 0) {
                    }
                    if (i21 != 0) {
                    }
                    i22 = 32768 & i6;
                    if (i22 == 0) {
                    }
                    i23 = i22;
                    if ((i5 & 1572864) == 0) {
                    }
                    if ((306783379 & i7) != 306783378) {
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL == null) {
                    }
                }
                i7 |= i32;
                if ((i6 & 512) != 0) {
                }
                i7 |= i31;
                i12 = i6 & 1024;
                if (i12 != 0) {
                }
                i15 = i6 & 2048;
                if (i15 != 0) {
                }
                i16 = i15;
                i17 = i11;
                i18 = i6 & 4096;
                if (i18 != 0) {
                }
                if (i18 == 0) {
                }
                i19 = i6 & 8192;
                if (i19 == 0) {
                }
                i20 = i19;
                i21 = i6 & 16384;
                if (i21 != 0) {
                }
                if (i21 != 0) {
                }
                i22 = 32768 & i6;
                if (i22 == 0) {
                }
                i23 = i22;
                if ((i5 & 1572864) == 0) {
                }
                if ((306783379 & i7) != 306783378) {
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                }
            }
            if ((i6 & 16) != 0) {
            }
            if ((i6 & 32) != 0) {
            }
            if ((i6 & 64) != 0) {
            }
            i11 = i6 & 128;
            if (i11 != 0) {
            }
            if ((i6 & 256) == 0) {
            }
            i7 |= i32;
            if ((i6 & 512) != 0) {
            }
            i7 |= i31;
            i12 = i6 & 1024;
            if (i12 != 0) {
            }
            i15 = i6 & 2048;
            if (i15 != 0) {
            }
            i16 = i15;
            i17 = i11;
            i18 = i6 & 4096;
            if (i18 != 0) {
            }
            if (i18 == 0) {
            }
            i19 = i6 & 8192;
            if (i19 == 0) {
            }
            i20 = i19;
            i21 = i6 & 16384;
            if (i21 != 0) {
            }
            if (i21 != 0) {
            }
            i22 = 32768 & i6;
            if (i22 == 0) {
            }
            i23 = i22;
            if ((i5 & 1572864) == 0) {
            }
            if ((306783379 & i7) != 306783378) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        i9 = i6 & 8;
        if (i9 == 0) {
        }
        if ((i6 & 16) != 0) {
        }
        if ((i6 & 32) != 0) {
        }
        if ((i6 & 64) != 0) {
        }
        i11 = i6 & 128;
        if (i11 != 0) {
        }
        if ((i6 & 256) == 0) {
        }
        i7 |= i32;
        if ((i6 & 512) != 0) {
        }
        i7 |= i31;
        i12 = i6 & 1024;
        if (i12 != 0) {
        }
        i15 = i6 & 2048;
        if (i15 != 0) {
        }
        i16 = i15;
        i17 = i11;
        i18 = i6 & 4096;
        if (i18 != 0) {
        }
        if (i18 == 0) {
        }
        i19 = i6 & 8192;
        if (i19 == 0) {
        }
        i20 = i19;
        i21 = i6 & 16384;
        if (i21 != 0) {
        }
        if (i21 != 0) {
        }
        i22 = 32768 & i6;
        if (i22 == 0) {
        }
        i23 = i22;
        if ((i5 & 1572864) == 0) {
        }
        if ((306783379 & i7) != 306783378) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    public static final /* synthetic */ void c(ics icsVar, long j, long j2, long j3, long j4, int i, boolean z, int i2, fdap fdapVar, jyq jyqVar, hml hmlVar, final int i3, final int i4) {
        int i5;
        long j5;
        long j6;
        boolean z2;
        int i6;
        fdap fdapVar2;
        jyq jyqVar2;
        int i7;
        int i8;
        ics icsVar2;
        long j7;
        long j8;
        hml hmlVar2;
        final ics icsVar3;
        final long j9;
        final long j10;
        final long j11;
        final long j12;
        final int i9;
        final boolean z3;
        final int i10;
        final fdap fdapVar3;
        final jyq jyqVar3;
        hml hmlVarC = hmlVar.c(-366126944);
        if ((i3 & 6) == 0) {
            i5 = i3 | (true != hmlVarC.D("Next") ? 2 : 4);
        } else {
            i5 = i3;
        }
        int i11 = i4 | 28086;
        if ((196608 & i4) == 0) {
            i11 = 93622 | i4;
        }
        int i12 = i5 | 920350128;
        if ((306783379 & i12) == 306783378 && (74899 & i11) == 74898 && hmlVarC.I()) {
            hmlVarC.s();
            j9 = j;
            j10 = j2;
            j11 = j3;
            j12 = j4;
            i9 = i;
            z3 = z;
            i10 = i2;
            fdapVar3 = fdapVar;
            jyqVar3 = jyqVar;
            hmlVar2 = hmlVarC;
            icsVar3 = icsVar;
        } else {
            int i13 = (-458753) & i11;
            hmlVarC.t();
            if ((i3 & 1) == 0 || hmlVarC.G()) {
                ico icoVar = ics.e;
                j5 = ije.h;
                j6 = kjl.a;
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                if (objS == hmk.a) {
                    objS = new fdap() { // from class: fvr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            hpt hptVar = fvx.a;
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                }
                z2 = true;
                i6 = i13;
                fdapVar2 = (fdap) objS;
                jyqVar2 = (jyq) hmlVarC.e(a);
                i7 = Integer.MAX_VALUE;
                i8 = 1;
                icsVar2 = icoVar;
                j7 = j6;
                j8 = j7;
            } else {
                hmlVarC.s();
                icsVar2 = icsVar;
                j5 = j;
                j6 = j3;
                j8 = j4;
                i8 = i;
                z2 = z;
                i7 = i2;
                fdapVar2 = fdapVar;
                jyqVar2 = jyqVar;
                i6 = i13;
                j7 = j2;
            }
            hmlVarC.l();
            int i14 = (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | ((i6 << 3) & 458752);
            int i15 = i12 & 2147483646;
            long j13 = j5;
            long j14 = j6;
            long j15 = j8;
            boolean z4 = z2;
            int i16 = i8;
            int i17 = i7;
            fdap fdapVar4 = fdapVar2;
            jyq jyqVar4 = jyqVar2;
            hmlVar2 = hmlVarC;
            b("Next", icsVar2, j13, j7, j14, j15, i16, z4, i17, 1, fdapVar4, jyqVar4, hmlVar2, i15, i14, 0);
            icsVar3 = icsVar2;
            j9 = j13;
            j10 = j7;
            j11 = j14;
            j12 = j15;
            i9 = i16;
            z3 = z4;
            i10 = i17;
            fdapVar3 = fdapVar4;
            jyqVar3 = jyqVar4;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: fvs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ics icsVar4 = icsVar3;
                    long j16 = j9;
                    long j17 = j10;
                    long j18 = j11;
                    long j19 = j12;
                    int i18 = i9;
                    boolean z5 = z3;
                    int i19 = i10;
                    int i20 = i3;
                    fdap fdapVar5 = fdapVar3;
                    int iA = hpy.a(i20 | 1);
                    int iA2 = hpy.a(i4);
                    fvx.c(icsVar4, j16, j17, j18, j19, i18, z5, i19, fdapVar5, jyqVar3, (hml) obj, iA, iA2);
                    return fctx.a;
                }
            };
        }
    }
}
