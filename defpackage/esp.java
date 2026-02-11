package defpackage;

import com.android.vcard.VCardConfig;
import org.chromium.net.NetError;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class esp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean a(etv etvVar, fdjx fdjxVar) {
        if (!etvVar.g()) {
            return false;
        }
        fdil.d(fdjxVar, null, null, new esn(etvVar, null), 3);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(etv etvVar, fdjx fdjxVar) {
        if (!etvVar.h()) {
            return false;
        }
        fdil.d(fdjxVar, null, null, new eso(etvVar, null), 3);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final etv etvVar, ics icsVar, egc egcVar, esa esaVar, int i, float f, icc iccVar, dzo dzoVar, boolean z, iqp iqpVar, eaw eawVar, dop dopVar, final fdav fdavVar, hml hmlVar, final int i2, final int i3, final int i4) {
        int i5;
        ics icsVar2;
        int i6;
        egc egdVar;
        int i7;
        esa esaVar2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        iqp iqpVar2;
        int i16;
        int i17;
        final icc iccVar2;
        final boolean z2;
        final eaw eawVar2;
        final egc egcVar2;
        final esa esaVar3;
        final ics icsVar3;
        final int i18;
        final float f2;
        final dop dopVar2;
        final iqp iqpVar3;
        final dzo dzoVar2;
        hpx hpxVarL;
        etv etvVar2;
        int i19;
        dzo dzoVarA;
        iqp iqpVarB;
        int i20;
        int i21;
        egc egcVar3;
        dop dopVarA;
        dzo dzoVar3;
        boolean z3;
        eaw eawVar3;
        float f3;
        icc iccVar3;
        ics icsVar4;
        esa esaVar4;
        int i22;
        int i23;
        int i24 = i4 & 1;
        hml hmlVarC = hmlVar.c(1860873769);
        if (i24 != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = (true != hmlVarC.D(etvVar) ? 2 : 4) | i2;
        } else {
            i5 = i2;
        }
        int i25 = i4 & 2;
        if (i25 != 0) {
            i5 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                icsVar2 = icsVar;
                i5 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i6 = i4 & 4;
            if (i6 == 0) {
                i5 |= 384;
            } else {
                if ((i2 & 384) == 0) {
                    egdVar = egcVar;
                    i5 |= true != hmlVarC.D(egdVar) ? 128 : 256;
                }
                i7 = i4 & 8;
                if (i7 != 0) {
                    i5 |= 3072;
                } else {
                    if ((i2 & 3072) == 0) {
                        esaVar2 = esaVar;
                        i5 |= true != hmlVarC.D(esaVar2) ? 1024 : 2048;
                    }
                    i8 = i4 & 16;
                    if (i8 == 0) {
                        i5 |= 24576;
                    } else {
                        if ((i2 & 24576) == 0) {
                            i9 = i;
                            i5 |= true != hmlVarC.B(i9) ? 8192 : 16384;
                        }
                        i10 = i4 & 32;
                        if (i10 != 0) {
                            i5 |= 196608;
                        } else {
                            if ((i2 & 196608) == 0) {
                                i11 = i10;
                                i5 |= true != hmlVarC.A(f) ? 65536 : 131072;
                            }
                            i12 = i4 & 64;
                            if (i12 == 0) {
                                i5 |= 1572864;
                            } else {
                                if ((i2 & 1572864) == 0) {
                                    i13 = i12;
                                    i5 |= true != hmlVarC.D(iccVar) ? 524288 : 1048576;
                                }
                                if ((i2 & 12582912) == 0) {
                                    int i26 = 4194304;
                                    if ((i4 & 128) == 0 && hmlVarC.D(dzoVar)) {
                                        i26 = VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                                    }
                                    i5 |= i26;
                                }
                                i14 = i4 & 256;
                                boolean z4 = i14 == 0;
                                if (i14 != 0) {
                                    i5 |= 100663296;
                                } else if ((i2 & 100663296) == 0) {
                                    i5 |= true != hmlVarC.E(z) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                                }
                                if ((i4 & 512) == 0) {
                                    i23 = (i2 & 805306368) == 0 ? true != hmlVarC.E(false) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912 : 805306368;
                                    if ((i4 & 1024) == 0) {
                                        i15 = i3 | 6;
                                    } else if ((i3 & 6) == 0) {
                                        i15 = i3 | (true != hmlVarC.F(null) ? 2 : 4);
                                    } else {
                                        i15 = i3;
                                    }
                                    if ((i3 & 48) != 0) {
                                        if ((i4 & 2048) == 0) {
                                            iqpVar2 = iqpVar;
                                            int i27 = hmlVarC.F(iqpVar2) ? 32 : 16;
                                            i15 |= i27;
                                        } else {
                                            iqpVar2 = iqpVar;
                                        }
                                        i15 |= i27;
                                    } else {
                                        iqpVar2 = iqpVar;
                                    }
                                    i16 = i4 & 4096;
                                    if (i16 == 0) {
                                        i15 |= 384;
                                        i17 = i16;
                                    } else {
                                        i17 = i16;
                                        if ((i3 & 384) == 0) {
                                            i15 |= true == hmlVarC.D(eawVar) ? 256 : 128;
                                        }
                                    }
                                    if ((i3 & 3072) == 0) {
                                        i15 |= 1024;
                                    }
                                    if ((i3 & 24576) != 0) {
                                        i15 |= true == hmlVarC.F(fdavVar) ? 16384 : 8192;
                                    }
                                    if (hmlVarC.J((306783379 & i5) == 306783378 || (i15 & 9363) != 9362, i5 & 1)) {
                                        hmlVarC.s();
                                        iccVar2 = iccVar;
                                        z2 = z;
                                        eawVar2 = eawVar;
                                        egcVar2 = egdVar;
                                        esaVar3 = esaVar2;
                                        icsVar3 = icsVar2;
                                        i18 = i9;
                                        f2 = f;
                                        dopVar2 = dopVar;
                                        iqpVar3 = iqpVar2;
                                        dzoVar2 = dzoVar;
                                    } else {
                                        int i28 = i4 & 2048;
                                        int i29 = i4 & 128;
                                        hmlVarC.t();
                                        if ((i2 & 1) == 0 || hmlVarC.G()) {
                                            ics icsVar5 = i25 != 0 ? ics.e : icsVar2;
                                            if (i6 != 0) {
                                                egdVar = new egd(0.0f, 0.0f, 0.0f, 0.0f);
                                            }
                                            esa esaVar5 = i7 != 0 ? ery.a : esaVar2;
                                            int i30 = i8 != 0 ? 0 : i9;
                                            float f4 = i11 == 0 ? f : 0.0f;
                                            icc iccVar4 = i13 != 0 ? ibw.n : iccVar;
                                            if (i29 != 0) {
                                                i19 = (-29360129) & i5;
                                                dzoVarA = ese.a(etvVar, null, null, null, hmlVarC, (i5 & 14) | 196608, 30);
                                                etvVar2 = etvVar;
                                            } else {
                                                etvVar2 = etvVar;
                                                i19 = i5;
                                                dzoVarA = dzoVar;
                                            }
                                            boolean z5 = (!z4) | z;
                                            if (i28 != 0) {
                                                i15 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                                                iqpVarB = ese.b(etvVar2, dwm.b, hmlVarC, (i19 & 14) | 432);
                                            } else {
                                                iqpVarB = iqpVar2;
                                            }
                                            eaw eawVar4 = i17 != 0 ? eav.a : eawVar;
                                            i20 = i15 & (-7169);
                                            i21 = i19;
                                            egcVar3 = egdVar;
                                            dopVarA = dor.a(hmlVarC);
                                            dzoVar3 = dzoVarA;
                                            z3 = z5;
                                            eawVar3 = eawVar4;
                                            f3 = f4;
                                            iccVar3 = iccVar4;
                                            iqpVar3 = iqpVarB;
                                            icsVar4 = icsVar5;
                                            esaVar4 = esaVar5;
                                            i22 = i30;
                                        } else {
                                            hmlVarC.s();
                                            if (i29 != 0) {
                                                i5 &= -29360129;
                                            }
                                            if (i28 != 0) {
                                                i15 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                                            }
                                            dzoVar3 = dzoVar;
                                            eawVar3 = eawVar;
                                            i20 = i15 & (-7169);
                                            egcVar3 = egdVar;
                                            esaVar4 = esaVar2;
                                            icsVar4 = icsVar2;
                                            i22 = i9;
                                            iccVar3 = iccVar;
                                            dopVarA = dopVar;
                                            i21 = i5;
                                            iqpVar3 = iqpVar2;
                                            f3 = f;
                                            z3 = z;
                                        }
                                        hmlVarC.l();
                                        ics icsVar6 = icsVar4;
                                        int i31 = i21 >> 6;
                                        int i32 = i20 << 6;
                                        int i33 = i20;
                                        egc egcVar4 = egcVar3;
                                        int i34 = i21 << 12;
                                        erv.a(icsVar6, etvVar, egcVar4, dwm.b, dzoVar3, z3, dopVarA, i22, f3, esaVar4, iqpVar3, ibw.k, iccVar3, eawVar3, fdavVar, hmlVarC, ((i21 >> 18) & 7168) | ((i21 >> 3) & 14) | 24576 | ((i21 << 3) & 112) | (i21 & 896) | (i31 & 458752) | (i31 & 3670016) | (234881024 & i34) | (i34 & 1879048192), (i32 & 896) | ((i21 >> 9) & 14) | 3072 | (i33 & 112) | (i31 & 57344) | ((i33 << 9) & 458752) | (i32 & 3670016));
                                        float f5 = f3;
                                        dzoVar2 = dzoVar3;
                                        esaVar3 = esaVar4;
                                        z2 = z3;
                                        i18 = i22;
                                        iccVar2 = iccVar3;
                                        dopVar2 = dopVarA;
                                        f2 = f5;
                                        egcVar2 = egcVar4;
                                        eawVar2 = eawVar3;
                                        icsVar3 = icsVar6;
                                    }
                                    hpxVarL = hmlVarC.L();
                                    if (hpxVarL == null) {
                                        hpxVarL.d = new fdat() { // from class: esm
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdat
                                            public final Object a(Object obj, Object obj2) {
                                                ((Integer) obj2).intValue();
                                                etv etvVar3 = etvVar;
                                                ics icsVar7 = icsVar3;
                                                egc egcVar5 = egcVar2;
                                                esa esaVar6 = esaVar3;
                                                int i35 = i18;
                                                float f6 = f2;
                                                icc iccVar5 = iccVar2;
                                                dzo dzoVar4 = dzoVar2;
                                                boolean z6 = z2;
                                                iqp iqpVar4 = iqpVar3;
                                                eaw eawVar5 = eawVar2;
                                                dop dopVar3 = dopVar2;
                                                int i36 = i2;
                                                esp.c(etvVar3, icsVar7, egcVar5, esaVar6, i35, f6, iccVar5, dzoVar4, z6, iqpVar4, eawVar5, dopVar3, fdavVar, (hml) obj, hpy.a(i36 | 1), hpy.a(i3), i4);
                                                return fctx.a;
                                            }
                                        };
                                        return;
                                    }
                                    return;
                                }
                                i5 |= i23;
                                if ((i4 & 1024) == 0) {
                                }
                                if ((i3 & 48) != 0) {
                                }
                                i16 = i4 & 4096;
                                if (i16 == 0) {
                                }
                                if ((i3 & 3072) == 0) {
                                }
                                if ((i3 & 24576) != 0) {
                                }
                                if (hmlVarC.J((306783379 & i5) == 306783378 || (i15 & 9363) != 9362, i5 & 1)) {
                                }
                                hpxVarL = hmlVarC.L();
                                if (hpxVarL == null) {
                                }
                            }
                            i13 = i12;
                            if ((i2 & 12582912) == 0) {
                            }
                            i14 = i4 & 256;
                            if (i14 == 0) {
                            }
                            if (i14 != 0) {
                            }
                            if ((i4 & 512) == 0) {
                            }
                            i5 |= i23;
                            if ((i4 & 1024) == 0) {
                            }
                            if ((i3 & 48) != 0) {
                            }
                            i16 = i4 & 4096;
                            if (i16 == 0) {
                            }
                            if ((i3 & 3072) == 0) {
                            }
                            if ((i3 & 24576) != 0) {
                            }
                            if (hmlVarC.J((306783379 & i5) == 306783378 || (i15 & 9363) != 9362, i5 & 1)) {
                            }
                            hpxVarL = hmlVarC.L();
                            if (hpxVarL == null) {
                            }
                        }
                        i11 = i10;
                        i12 = i4 & 64;
                        if (i12 == 0) {
                        }
                        i13 = i12;
                        if ((i2 & 12582912) == 0) {
                        }
                        i14 = i4 & 256;
                        if (i14 == 0) {
                        }
                        if (i14 != 0) {
                        }
                        if ((i4 & 512) == 0) {
                        }
                        i5 |= i23;
                        if ((i4 & 1024) == 0) {
                        }
                        if ((i3 & 48) != 0) {
                        }
                        i16 = i4 & 4096;
                        if (i16 == 0) {
                        }
                        if ((i3 & 3072) == 0) {
                        }
                        if ((i3 & 24576) != 0) {
                        }
                        if (hmlVarC.J((306783379 & i5) == 306783378 || (i15 & 9363) != 9362, i5 & 1)) {
                        }
                        hpxVarL = hmlVarC.L();
                        if (hpxVarL == null) {
                        }
                    }
                    i9 = i;
                    i10 = i4 & 32;
                    if (i10 != 0) {
                    }
                    i11 = i10;
                    i12 = i4 & 64;
                    if (i12 == 0) {
                    }
                    i13 = i12;
                    if ((i2 & 12582912) == 0) {
                    }
                    i14 = i4 & 256;
                    if (i14 == 0) {
                    }
                    if (i14 != 0) {
                    }
                    if ((i4 & 512) == 0) {
                    }
                    i5 |= i23;
                    if ((i4 & 1024) == 0) {
                    }
                    if ((i3 & 48) != 0) {
                    }
                    i16 = i4 & 4096;
                    if (i16 == 0) {
                    }
                    if ((i3 & 3072) == 0) {
                    }
                    if ((i3 & 24576) != 0) {
                    }
                    if (hmlVarC.J((306783379 & i5) == 306783378 || (i15 & 9363) != 9362, i5 & 1)) {
                    }
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL == null) {
                    }
                }
                esaVar2 = esaVar;
                i8 = i4 & 16;
                if (i8 == 0) {
                }
                i9 = i;
                i10 = i4 & 32;
                if (i10 != 0) {
                }
                i11 = i10;
                i12 = i4 & 64;
                if (i12 == 0) {
                }
                i13 = i12;
                if ((i2 & 12582912) == 0) {
                }
                i14 = i4 & 256;
                if (i14 == 0) {
                }
                if (i14 != 0) {
                }
                if ((i4 & 512) == 0) {
                }
                i5 |= i23;
                if ((i4 & 1024) == 0) {
                }
                if ((i3 & 48) != 0) {
                }
                i16 = i4 & 4096;
                if (i16 == 0) {
                }
                if ((i3 & 3072) == 0) {
                }
                if ((i3 & 24576) != 0) {
                }
                if (hmlVarC.J((306783379 & i5) == 306783378 || (i15 & 9363) != 9362, i5 & 1)) {
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                }
            }
            egdVar = egcVar;
            i7 = i4 & 8;
            if (i7 != 0) {
            }
            esaVar2 = esaVar;
            i8 = i4 & 16;
            if (i8 == 0) {
            }
            i9 = i;
            i10 = i4 & 32;
            if (i10 != 0) {
            }
            i11 = i10;
            i12 = i4 & 64;
            if (i12 == 0) {
            }
            i13 = i12;
            if ((i2 & 12582912) == 0) {
            }
            i14 = i4 & 256;
            if (i14 == 0) {
            }
            if (i14 != 0) {
            }
            if ((i4 & 512) == 0) {
            }
            i5 |= i23;
            if ((i4 & 1024) == 0) {
            }
            if ((i3 & 48) != 0) {
            }
            i16 = i4 & 4096;
            if (i16 == 0) {
            }
            if ((i3 & 3072) == 0) {
            }
            if ((i3 & 24576) != 0) {
            }
            if (hmlVarC.J((306783379 & i5) == 306783378 || (i15 & 9363) != 9362, i5 & 1)) {
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i6 = i4 & 4;
        if (i6 == 0) {
        }
        egdVar = egcVar;
        i7 = i4 & 8;
        if (i7 != 0) {
        }
        esaVar2 = esaVar;
        i8 = i4 & 16;
        if (i8 == 0) {
        }
        i9 = i;
        i10 = i4 & 32;
        if (i10 != 0) {
        }
        i11 = i10;
        i12 = i4 & 64;
        if (i12 == 0) {
        }
        i13 = i12;
        if ((i2 & 12582912) == 0) {
        }
        i14 = i4 & 256;
        if (i14 == 0) {
        }
        if (i14 != 0) {
        }
        if ((i4 & 512) == 0) {
        }
        i5 |= i23;
        if ((i4 & 1024) == 0) {
        }
        if ((i3 & 48) != 0) {
        }
        i16 = i4 & 4096;
        if (i16 == 0) {
        }
        if ((i3 & 3072) == 0) {
        }
        if ((i3 & 24576) != 0) {
        }
        if (hmlVarC.J((306783379 & i5) == 306783378 || (i15 & 9363) != 9362, i5 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(final etv etvVar, final ics icsVar, final egc egcVar, final esa esaVar, ibx ibxVar, final dzo dzoVar, boolean z, iqp iqpVar, final eaw eawVar, dop dopVar, final fdav fdavVar, hml hmlVar, final int i, final int i2) {
        int i3;
        dzo dzoVar2;
        eaw eawVar2;
        final ibx ibxVar2;
        final boolean z2;
        final iqp iqpVar2;
        final dop dopVar2;
        iqp iqpVarB;
        ibx ibxVar3;
        dop dopVarA;
        hml hmlVarC = hmlVar.c(-1590376023);
        boolean z3 = true;
        if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(etvVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i3 |= true != hmlVarC.D(egcVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i3 |= true != hmlVarC.D(esaVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i3 |= true != hmlVarC.B(2) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i3 |= true != hmlVarC.A(8.0f) ? 65536 : 131072;
        }
        int i4 = i3 | 1572864;
        if ((12582912 & i) == 0) {
            dzoVar2 = dzoVar;
            i4 |= true != hmlVarC.D(dzoVar2) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        } else {
            dzoVar2 = dzoVar;
        }
        int i5 = i2 | 6;
        if ((i2 & 48) == 0) {
            i5 = i2 | 22;
        }
        if ((i2 & 384) == 0) {
            eawVar2 = eawVar;
            i5 |= true != hmlVarC.D(eawVar2) ? 128 : 256;
        } else {
            eawVar2 = eawVar;
        }
        if ((i2 & 3072) == 0) {
            i5 |= 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= true == hmlVarC.F(fdavVar) ? 16384 : 8192;
        }
        int i6 = i4 | 905969664;
        if (hmlVarC.J(((306783379 & i6) == 306783378 && (i5 & 9363) == 9362) ? false : true, i6 & 1)) {
            int i7 = i5 & (-7281);
            hmlVarC.t();
            if ((i & 1) == 0 || hmlVarC.G()) {
                ibx ibxVar4 = ibw.k;
                iqpVarB = ese.b(etvVar, dwm.a, hmlVarC, (i6 & 14) | 432);
                ibxVar3 = ibxVar4;
                dopVarA = dor.a(hmlVarC);
            } else {
                hmlVarC.s();
                ibxVar3 = ibxVar;
                z3 = z;
                iqpVarB = iqpVar;
                dopVarA = dopVar;
            }
            hmlVarC.l();
            int i8 = ((i6 >> 3) & 14) | 24576;
            int i9 = i6 << 3;
            int i10 = i6 & 896;
            int i11 = i6 >> 18;
            int i12 = i6 >> 6;
            int i13 = i6 << 12;
            int i14 = i6 >> 9;
            int i15 = i7 << 6;
            erv.a(icsVar, etvVar, egcVar, dwm.a, dzoVar2, z3, dopVarA, 2, 8.0f, esaVar, iqpVarB, ibxVar3, ibw.n, eawVar2, fdavVar, hmlVarC, (i11 & 7168) | i8 | (i9 & 112) | i10 | (i12 & 458752) | (i12 & 3670016) | (i13 & 234881024) | (i13 & 1879048192), (i14 & 7168) | (i14 & 14) | 24576 | (i15 & 896) | ((i7 << 9) & 458752) | (i15 & 3670016));
            z2 = z3;
            iqpVar2 = iqpVarB;
            ibxVar2 = ibxVar3;
            dopVar2 = dopVarA;
        } else {
            hmlVarC.s();
            ibxVar2 = ibxVar;
            z2 = z;
            iqpVar2 = iqpVar;
            dopVar2 = dopVar;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: esl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar2 = (hml) obj;
                    ((Integer) obj2).intValue();
                    etv etvVar2 = etvVar;
                    ics icsVar2 = icsVar;
                    egc egcVar2 = egcVar;
                    esa esaVar2 = esaVar;
                    ibx ibxVar5 = ibxVar2;
                    dzo dzoVar3 = dzoVar;
                    boolean z4 = z2;
                    iqp iqpVar3 = iqpVar2;
                    eaw eawVar3 = eawVar;
                    dop dopVar3 = dopVar2;
                    int i16 = i;
                    esp.d(etvVar2, icsVar2, egcVar2, esaVar2, ibxVar5, dzoVar3, z4, iqpVar3, eawVar3, dopVar3, fdavVar, hmlVar2, hpy.a(i16 | 1), hpy.a(i2));
                    return fctx.a;
                }
            };
        }
    }
}
