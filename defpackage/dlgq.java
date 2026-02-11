package defpackage;

import android.text.BidiFormatter;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.android.vcard.VCardConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlgq {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ivy a(hox hoxVar) {
        return (ivy) hoxVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final jyi b(hox hoxVar) {
        return (jyi) hoxVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(hox hoxVar, jyi jyiVar) {
        hoxVar.b(jyiVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(hox hoxVar, ivy ivyVar) {
        hoxVar.b(ivyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(final String str, final String str2, final String str3, final float f, ics icsVar, long j, jyq jyqVar, jyk jykVar, jyi jyiVar, float f2, float f3, icc iccVar, List list, final boolean z, boolean z2, final fdat fdatVar, hml hmlVar, final int i, final int i2, final int i3) {
        int i4;
        float f4;
        int i5;
        ics icsVar2;
        int i6;
        long j2;
        final jyq jyqVar2;
        final jyk jykVar2;
        int i7;
        int i8;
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
        boolean z3;
        int i21;
        int i22;
        int i23;
        int i24;
        jyq jyqVar3;
        jyk jykVarA;
        final float f5;
        List list2;
        int i25;
        final ics icsVar3;
        final float f6;
        boolean z4;
        final jyi jyiVar2;
        final icc iccVar2;
        hmw hmwVar;
        int i26;
        Object objS;
        final long j3;
        final List list3;
        final boolean z5;
        hml hmlVar2;
        hpx hpxVarL;
        int i27;
        int i28;
        fdatVar.getClass();
        int i29 = i3 & 1;
        hml hmlVarC = hmlVar.c(-238168904);
        if (i29 != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (true != hmlVarC.D(str) ? 2 : 4) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                i4 |= true != hmlVarC.D(str2) ? 16 : 32;
            }
            if ((i3 & 4) == 0) {
                i4 |= 384;
            } else {
                if ((i & 384) == 0) {
                    i4 |= true != hmlVarC.D(str3) ? 128 : 256;
                }
                if ((i3 & 8) != 0) {
                    i4 |= 3072;
                } else if ((i & 3072) == 0) {
                    i4 |= true != hmlVarC.A(16.0f) ? 1024 : 2048;
                }
                if ((i3 & 16) != 0) {
                    i4 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        f4 = f;
                        i4 |= true != hmlVarC.A(f4) ? 8192 : 16384;
                    }
                    i5 = i3 & 32;
                    if (i5 == 0) {
                        i4 |= 196608;
                        icsVar2 = icsVar;
                    } else {
                        icsVar2 = icsVar;
                        if ((i & 196608) == 0) {
                            i4 |= true != hmlVarC.D(icsVar2) ? 65536 : 131072;
                        }
                    }
                    if ((i & 1572864) != 0) {
                        i6 = 1572864;
                        j2 = j;
                        i4 |= ((i3 & 64) == 0 && hmlVarC.C(j2)) ? 1048576 : 524288;
                    } else {
                        i6 = 1572864;
                        j2 = j;
                    }
                    if ((i & 12582912) != 0) {
                        if ((i3 & 128) == 0) {
                            jyqVar2 = jyqVar;
                            if (hmlVarC.D(jyqVar2)) {
                                i28 = VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                            }
                            i4 |= i28;
                        } else {
                            jyqVar2 = jyqVar;
                        }
                        i28 = 4194304;
                        i4 |= i28;
                    } else {
                        jyqVar2 = jyqVar;
                    }
                    if ((i & 100663296) != 0) {
                        if ((i3 & 256) == 0) {
                            jykVar2 = jykVar;
                            if (hmlVarC.D(jykVar2)) {
                                i27 = VCardConfig.FLAG_APPEND_TYPE_PARAM;
                            }
                            i4 |= i27;
                        } else {
                            jykVar2 = jykVar;
                        }
                        i27 = VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING;
                        i4 |= i27;
                    } else {
                        jykVar2 = jykVar;
                    }
                    i7 = i3 & 512;
                    if (i7 == 0) {
                        i4 |= 805306368;
                    } else {
                        if ((i & 805306368) == 0) {
                            i8 = i7;
                            i4 |= true != ((i & 1073741824) == 0 ? hmlVarC.D(jyiVar) : hmlVarC.F(jyiVar)) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                        }
                        i9 = i3 & 1024;
                        if (i9 != 0) {
                            i11 = i2 | 6;
                            i10 = i9;
                        } else if ((i2 & 6) == 0) {
                            i10 = i9;
                            i11 = i2 | (true != hmlVarC.A(f2) ? 2 : 4);
                        } else {
                            i10 = i9;
                            i11 = i2;
                        }
                        i12 = i3 & 2048;
                        if (i12 != 0) {
                            i11 |= 48;
                            i13 = i12;
                        } else if ((i2 & 48) == 0) {
                            i13 = i12;
                            i11 |= true != hmlVarC.A(f3) ? 16 : 32;
                        } else {
                            i13 = i12;
                        }
                        if ((i3 & 4096) != 0) {
                            i14 = i11 | 384;
                        } else {
                            int i30 = i11;
                            if ((i2 & 384) == 0) {
                                i14 = i30 | (true != hmlVarC.A(0.0f) ? 128 : 256);
                            } else {
                                i14 = i30;
                            }
                        }
                        i15 = i3 & 8192;
                        if (i15 != 0) {
                            i14 |= 3072;
                            i16 = i15;
                        } else {
                            i16 = i15;
                            if ((i2 & 3072) == 0) {
                                i14 |= true == hmlVarC.D(iccVar) ? 2048 : 1024;
                            }
                        }
                        i17 = i3 & 16384;
                        if (i17 != 0) {
                            i14 |= 24576;
                            i18 = i17;
                        } else {
                            i18 = i17;
                            if ((i2 & 24576) == 0) {
                                i14 |= true == hmlVarC.F(list) ? 16384 : 8192;
                            }
                        }
                        if ((32768 & i3) != 0) {
                            i14 |= 196608;
                        } else if ((i2 & 196608) == 0) {
                            i14 |= true != hmlVarC.E(z) ? 65536 : 131072;
                        }
                        i19 = i3 & 65536;
                        if (i19 != 0) {
                            i14 |= i6;
                            i20 = i19;
                        } else {
                            if ((i2 & i6) == 0) {
                                i20 = i19;
                                z3 = true;
                                i14 |= true == hmlVarC.E(z2) ? 1048576 : 524288;
                                if ((i2 & 12582912) != 0) {
                                    i21 = i14 | (z3 == hmlVarC.F(fdatVar) ? VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT : 4194304);
                                } else {
                                    i21 = i14;
                                }
                                if ((306783379 & i4) != 306783378 && (i21 & 4793491) == 4793490 && hmlVarC.I()) {
                                    hmlVarC.s();
                                    jyiVar2 = jyiVar;
                                    f6 = f2;
                                    iccVar2 = iccVar;
                                    z5 = z2;
                                    hmlVar2 = hmlVarC;
                                    icsVar3 = icsVar2;
                                    j3 = j2;
                                    f5 = f3;
                                    list3 = list;
                                } else {
                                    i22 = i3 & 256;
                                    i23 = i3 & 128;
                                    i24 = i3 & 64;
                                    hmlVarC.t();
                                    if ((i & 1) != 0 || hmlVarC.G()) {
                                        ics icsVar4 = i5 == 0 ? ics.e : icsVar2;
                                        if (i24 != 0) {
                                            i4 &= -3670017;
                                            j2 = ((ije) hmlVarC.e(gea.a)).i;
                                        }
                                        if (i23 == 0) {
                                            jyqVar3 = (jyq) hmlVarC.e(gyj.a);
                                            i4 &= -29360129;
                                        } else {
                                            jyqVar3 = jyqVar2;
                                        }
                                        if (i22 == 0) {
                                            jykVarA = jyl.a(hmlVarC);
                                            i4 &= -234881025;
                                        } else {
                                            jykVarA = jykVar2;
                                        }
                                        jyi jyiVar3 = i8 == 0 ? null : jyiVar;
                                        float f7 = i10 == 0 ? 0.0f : f2;
                                        f5 = i13 == 0 ? 0.0f : f3;
                                        icc iccVar3 = i16 == 0 ? ibw.n : iccVar;
                                        list2 = i18 == 0 ? fcvo.a : list;
                                        if (i20 == 0) {
                                            float f8 = f7;
                                            jykVar2 = jykVarA;
                                            i25 = i4;
                                            icsVar3 = icsVar4;
                                            f6 = f8;
                                            jyiVar2 = jyiVar3;
                                            iccVar2 = iccVar3;
                                            z4 = true;
                                        } else {
                                            float f9 = f7;
                                            jykVar2 = jykVarA;
                                            i25 = i4;
                                            icsVar3 = icsVar4;
                                            f6 = f9;
                                            z4 = z2;
                                            jyiVar2 = jyiVar3;
                                            iccVar2 = iccVar3;
                                        }
                                        jyqVar2 = jyqVar3;
                                    } else {
                                        hmlVarC.s();
                                        if (i24 != 0) {
                                            i4 &= -3670017;
                                        }
                                        if (i23 != 0) {
                                            i4 &= -29360129;
                                        }
                                        if (i22 != 0) {
                                            i4 &= -234881025;
                                        }
                                        jyiVar2 = jyiVar;
                                        f6 = f2;
                                        iccVar2 = iccVar;
                                        list2 = list;
                                        z4 = z2;
                                        i25 = i4;
                                        icsVar3 = icsVar2;
                                        f5 = f3;
                                    }
                                    hmlVarC.l();
                                    hmlVarC.v(-1247026551);
                                    hmlVarC.v(5004770);
                                    hmwVar = (hmw) hmlVarC;
                                    i26 = i25;
                                    objS = hmwVar.S();
                                    if ((i26 & 14) != 4 || objS == hmk.a) {
                                        objS = Boolean.valueOf(BidiFormatter.getInstance().isRtl(str));
                                        hmwVar.af(objS);
                                    }
                                    boolean zBooleanValue = ((Boolean) objS).booleanValue();
                                    hmwVar.ab();
                                    kji kjiVar = !zBooleanValue ? kji.b : (kji) hmlVarC.e(jmh.j);
                                    hmwVar.ab();
                                    j3 = j2;
                                    list3 = list2;
                                    z5 = z4;
                                    hmlVar2 = hmlVarC;
                                    hnj.a(jmh.j.c(kjiVar), hxe.d(-1076885512, new dlgk(str, str2, str3, f4, icsVar3, j3, jyqVar2, jykVar2, jyiVar2, f6, f5, iccVar2, list3, z, z5, fdatVar), hmlVar2), hmlVar2, 56);
                                }
                                hpxVarL = hmlVar2.L();
                                if (hpxVarL == null) {
                                    hpxVarL.d = new fdat() { // from class: dlga
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdat
                                        public final Object a(Object obj, Object obj2) {
                                            ((Integer) obj2).intValue();
                                            String str4 = str;
                                            String str5 = str2;
                                            String str6 = str3;
                                            float f10 = f;
                                            ics icsVar5 = icsVar3;
                                            long j4 = j3;
                                            jyq jyqVar4 = jyqVar2;
                                            jyk jykVar3 = jykVar2;
                                            jyi jyiVar4 = jyiVar2;
                                            float f11 = f6;
                                            float f12 = f5;
                                            icc iccVar4 = iccVar2;
                                            List list4 = list3;
                                            boolean z6 = z;
                                            boolean z7 = z5;
                                            int i31 = i;
                                            dlgq.e(str4, str5, str6, f10, icsVar5, j4, jyqVar4, jykVar3, jyiVar4, f11, f12, iccVar4, list4, z6, z7, fdatVar, (hml) obj, hpy.a(i31 | 1), hpy.a(i2), i3);
                                            return fctx.a;
                                        }
                                    };
                                    return;
                                }
                                return;
                            }
                            i20 = i19;
                        }
                        z3 = true;
                        if ((i2 & 12582912) != 0) {
                        }
                        if ((306783379 & i4) != 306783378) {
                            i22 = i3 & 256;
                            i23 = i3 & 128;
                            i24 = i3 & 64;
                            hmlVarC.t();
                            if ((i & 1) != 0) {
                                if (i5 == 0) {
                                }
                                if (i24 != 0) {
                                }
                                if (i23 == 0) {
                                }
                                if (i22 == 0) {
                                }
                                if (i8 == 0) {
                                }
                                if (i10 == 0) {
                                }
                                if (i13 == 0) {
                                }
                                if (i16 == 0) {
                                }
                                if (i18 == 0) {
                                }
                                if (i20 == 0) {
                                }
                                jyqVar2 = jyqVar3;
                                hmlVarC.l();
                                hmlVarC.v(-1247026551);
                                hmlVarC.v(5004770);
                                hmwVar = (hmw) hmlVarC;
                                i26 = i25;
                                objS = hmwVar.S();
                                if ((i26 & 14) != 4) {
                                    objS = Boolean.valueOf(BidiFormatter.getInstance().isRtl(str));
                                    hmwVar.af(objS);
                                    boolean zBooleanValue2 = ((Boolean) objS).booleanValue();
                                    hmwVar.ab();
                                    if (!zBooleanValue2) {
                                    }
                                    hmwVar.ab();
                                    j3 = j2;
                                    list3 = list2;
                                    z5 = z4;
                                    hmlVar2 = hmlVarC;
                                    hnj.a(jmh.j.c(kjiVar), hxe.d(-1076885512, new dlgk(str, str2, str3, f4, icsVar3, j3, jyqVar2, jykVar2, jyiVar2, f6, f5, iccVar2, list3, z, z5, fdatVar), hmlVar2), hmlVar2, 56);
                                }
                            }
                        }
                        hpxVarL = hmlVar2.L();
                        if (hpxVarL == null) {
                        }
                    }
                    i8 = i7;
                    i9 = i3 & 1024;
                    if (i9 != 0) {
                    }
                    i12 = i3 & 2048;
                    if (i12 != 0) {
                    }
                    if ((i3 & 4096) != 0) {
                    }
                    i15 = i3 & 8192;
                    if (i15 != 0) {
                    }
                    i17 = i3 & 16384;
                    if (i17 != 0) {
                    }
                    if ((32768 & i3) != 0) {
                    }
                    i19 = i3 & 65536;
                    if (i19 != 0) {
                    }
                    z3 = true;
                    if ((i2 & 12582912) != 0) {
                    }
                    if ((306783379 & i4) != 306783378) {
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL == null) {
                    }
                }
                f4 = f;
                i5 = i3 & 32;
                if (i5 == 0) {
                }
                if ((i & 1572864) != 0) {
                }
                if ((i & 12582912) != 0) {
                }
                if ((i & 100663296) != 0) {
                }
                i7 = i3 & 512;
                if (i7 == 0) {
                }
                i8 = i7;
                i9 = i3 & 1024;
                if (i9 != 0) {
                }
                i12 = i3 & 2048;
                if (i12 != 0) {
                }
                if ((i3 & 4096) != 0) {
                }
                i15 = i3 & 8192;
                if (i15 != 0) {
                }
                i17 = i3 & 16384;
                if (i17 != 0) {
                }
                if ((32768 & i3) != 0) {
                }
                i19 = i3 & 65536;
                if (i19 != 0) {
                }
                z3 = true;
                if ((i2 & 12582912) != 0) {
                }
                if ((306783379 & i4) != 306783378) {
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                }
            }
            if ((i3 & 8) != 0) {
            }
            if ((i3 & 16) != 0) {
            }
            f4 = f;
            i5 = i3 & 32;
            if (i5 == 0) {
            }
            if ((i & 1572864) != 0) {
            }
            if ((i & 12582912) != 0) {
            }
            if ((i & 100663296) != 0) {
            }
            i7 = i3 & 512;
            if (i7 == 0) {
            }
            i8 = i7;
            i9 = i3 & 1024;
            if (i9 != 0) {
            }
            i12 = i3 & 2048;
            if (i12 != 0) {
            }
            if ((i3 & 4096) != 0) {
            }
            i15 = i3 & 8192;
            if (i15 != 0) {
            }
            i17 = i3 & 16384;
            if (i17 != 0) {
            }
            if ((32768 & i3) != 0) {
            }
            i19 = i3 & 65536;
            if (i19 != 0) {
            }
            z3 = true;
            if ((i2 & 12582912) != 0) {
            }
            if ((306783379 & i4) != 306783378) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
            }
        }
        if ((i3 & 4) == 0) {
        }
        if ((i3 & 8) != 0) {
        }
        if ((i3 & 16) != 0) {
        }
        f4 = f;
        i5 = i3 & 32;
        if (i5 == 0) {
        }
        if ((i & 1572864) != 0) {
        }
        if ((i & 12582912) != 0) {
        }
        if ((i & 100663296) != 0) {
        }
        i7 = i3 & 512;
        if (i7 == 0) {
        }
        i8 = i7;
        i9 = i3 & 1024;
        if (i9 != 0) {
        }
        i12 = i3 & 2048;
        if (i12 != 0) {
        }
        if ((i3 & 4096) != 0) {
        }
        i15 = i3 & 8192;
        if (i15 != 0) {
        }
        i17 = i3 & 16384;
        if (i17 != 0) {
        }
        if ((32768 & i3) != 0) {
        }
        i19 = i3 & 65536;
        if (i19 != 0) {
        }
        z3 = true;
        if ((i2 & 12582912) != 0) {
        }
        if ((306783379 & i4) != 306783378) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(final String str, final String str2, final String str3, final float f, final ics icsVar, final long j, final jyq jyqVar, final jyk jykVar, jyi jyiVar, float f2, final float f3, icc iccVar, List list, final boolean z, final boolean z2, final fdat fdatVar, hml hmlVar, final int i, final int i2) {
        int i3;
        int i4;
        boolean z3;
        boolean z4;
        boolean z5;
        int i5;
        List list2;
        boolean z6;
        int i6;
        List list3;
        int i7;
        juo juoVar;
        juo juoVar2;
        long jK;
        float f4;
        kio kioVar;
        jyi jyiVarB;
        jyi jyiVar2;
        icc iccVar2;
        hml hmlVar2;
        final jyi jyiVar3;
        hmw hmwVar;
        jyi jyiVar4;
        Object objB;
        int i8 = i & 6;
        hml hmlVarC = hmlVar.c(-283485782);
        if (i8 == 0) {
            i3 = (true != hmlVarC.D(str) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i9 = i3;
        if ((i & 48) == 0) {
            i4 = i9 | (true != hmlVarC.D(str2) ? 16 : 32);
        } else {
            i4 = i9;
        }
        if ((i & 384) == 0) {
            i4 |= true != hmlVarC.D(str3) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i4 |= true != hmlVarC.A(16.0f) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            z3 = true;
            i4 |= true != hmlVarC.A(f) ? 8192 : 16384;
        } else {
            z3 = true;
        }
        if ((196608 & i) == 0) {
            i4 |= z3 != hmlVarC.D(icsVar) ? 65536 : 131072;
        }
        if ((i & 1572864) == 0) {
            i4 |= true != hmlVarC.C(j) ? 524288 : 1048576;
        }
        if ((i & 12582912) == 0) {
            z4 = true;
            i4 |= true != hmlVarC.D(jyqVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        } else {
            z4 = true;
        }
        if ((100663296 & i) == 0) {
            i4 |= z4 != hmlVarC.D(jykVar) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((805306368 & i) == 0) {
            i4 |= true != ((1073741824 & i) == 0 ? hmlVarC.D(jyiVar) : hmlVarC.F(jyiVar)) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        }
        int i10 = i4;
        if ((i2 & 6) == 0) {
            z5 = true;
            i5 = (true != hmlVarC.A(f2) ? 2 : 4) | i2;
        } else {
            z5 = true;
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= z5 != hmlVarC.A(f3) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i5 |= true != hmlVarC.A(0.0f) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i5 |= true != hmlVarC.D(iccVar) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            list2 = list;
            z6 = true;
            i5 |= true != hmlVarC.F(list2) ? 8192 : 16384;
        } else {
            list2 = list;
            z6 = true;
        }
        if ((i2 & 196608) == 0) {
            i6 = i5 | (z6 != hmlVarC.E(z) ? 65536 : 131072);
        } else {
            i6 = i5;
        }
        if ((i2 & 1572864) == 0) {
            i6 |= z6 != hmlVarC.E(z2) ? 524288 : 1048576;
        }
        if ((i2 & 12582912) == 0) {
            i6 |= z6 != hmlVarC.F(fdatVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((i10 & 306783379) == 306783378 && (i6 & 4793491) == 4793490 && hmlVarC.I()) {
            hmlVarC.s();
            iccVar2 = iccVar;
            hmlVar2 = hmlVarC;
            jyiVar3 = jyiVar;
            f4 = f2;
        } else {
            int i11 = i10 & 112;
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            int i12 = i10 & 14;
            fcti fctiVarE = dijr.e(str, list, 0L, hmlVarC, i12 | ((i6 >> 9) & 112), 4);
            list2 = list;
            juo juoVar3 = (juo) fctiVarE.a;
            List list4 = (List) fctiVarE.b;
            hmlVarC.v(-1633490746);
            boolean zD = hmlVarC.D(juoVar3) | hmlVarC.D(list4);
            hmw hmwVar2 = (hmw) hmlVarC;
            Object objS = hmwVar2.S();
            if (zD || objS == hmk.a) {
                hpl hplVar = new hpl(null, hsi.a);
                hmwVar2.af(hplVar);
                objS = hplVar;
            }
            final hox hoxVar = (hox) objS;
            hmwVar2.ab();
            hmlVarC.v(-1633490746);
            boolean zD2 = hmlVarC.D(juoVar3) | hmlVarC.D(list4);
            Object objS2 = hmwVar2.S();
            if (zD2 || objS2 == hmk.a) {
                list3 = list4;
                objS2 = new hpl(null, hsi.a);
                hmwVar2.af(objS2);
            } else {
                list3 = list4;
            }
            final hox hoxVar2 = (hox) objS2;
            hmwVar2.ab();
            float f5 = 16.0f + f3 + 0.0f;
            kio kioVar2 = (kio) hmlVarC.e(jmh.e);
            hmlVarC.v(-1846858118);
            if (((Boolean) dljt.b(hmlVarC).h.invoke()).booleanValue()) {
                hmlVarC.v(5004770);
                Object objS3 = hmwVar2.S();
                i7 = 0;
                if (i12 == 4 || objS3 == hmk.a) {
                    objS3 = new juo((String) fcva.S(fdgn.R(juoVar3, new char[]{'\n'})));
                    hmwVar2.af(objS3);
                }
                juoVar = (juo) objS3;
                hmwVar2.ab();
            } else {
                i7 = 0;
                juoVar = new juo((String) fcva.S(fdgn.R(juoVar3, new char[]{'\n'})));
            }
            hmwVar2.ab();
            if (((Boolean) dljt.b(hmlVarC).i.invoke()).booleanValue()) {
                juoVar2 = juoVar;
                int i13 = i7;
                jK = kim.k(i13, fdcu.b(Float.valueOf(kioVar2.en(f)).floatValue()), i13, 13);
            } else {
                juoVar2 = juoVar;
                int i14 = i7;
                jK = kim.k(i14, (int) Float.valueOf(kioVar2.en(f)).floatValue(), i14, 13);
            }
            hmlVarC.v(-1846841972);
            if (z) {
                hmlVarC.v(-1224400529);
                boolean zD3 = ((((i10 & 29360128) ^ 12582912) > 8388608 && hmlVarC.D(jyqVar)) || (i10 & 12582912) == 8388608) | (i12 == 4) | hmlVarC.D(kioVar2);
                boolean z7 = (i10 & 57344) == 16384;
                Object objS4 = hmwVar2.S();
                if ((zD3 || z7) || objS4 == hmk.a) {
                    if (jyiVar == null) {
                        kioVar = kioVar2;
                        f4 = f2;
                        objB = jyk.b(jykVar, juoVar2, jyqVar, 0, false, 0, jK, null, null, null, 1980);
                        jyiVar4 = null;
                    } else {
                        f4 = f2;
                        kioVar = kioVar2;
                        jyiVar4 = jyiVar;
                        objB = jyiVar4;
                    }
                    hmwVar2.af(objB);
                } else {
                    f4 = f2;
                    kioVar = kioVar2;
                    objB = objS4;
                    jyiVar4 = jyiVar;
                }
                jyiVarB = (jyi) objB;
                hmwVar2.ab();
                jyiVar2 = jyiVar4;
            } else {
                f4 = f2;
                kioVar = kioVar2;
                juo juoVar4 = juoVar2;
                long j2 = jK;
                if (jyiVar == null) {
                    jyiVarB = jyk.b(jykVar, juoVar4, jyqVar, 0, false, 0, j2, null, null, null, 1980);
                    jyiVar2 = null;
                } else {
                    jyiVarB = jyiVar;
                    jyiVar2 = jyiVarB;
                }
            }
            hmwVar2.ab();
            jvc jvcVar = jyiVarB.b;
            int i15 = jvcVar.f;
            float fEh = kioVar.eh(jvcVar.d(i15 - 1)) + f5;
            jvc jvcVar2 = jvcVar;
            jul julVar = new jul((byte[]) null);
            julVar.e(juoVar3);
            String str4 = "inline_content";
            ezs.a(julVar, "inline_content", str3);
            juo juoVarB = julVar.b();
            float fEe = kioVar.ee();
            List listR = fdgn.R(str, new char[]{'\n'});
            ArrayList arrayList = new ArrayList(fcva.p(listR, 10));
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf(jyk.a(jykVar, (String) it.next(), jyqVar, 0, 0, kim.k(0, (int) kioVar.en(f), 0, 13), 988).b.d));
                str4 = str4;
                jvcVar2 = jvcVar2;
                i15 = i15;
                fEh = fEh;
                it = it;
                hmwVar2 = hmwVar2;
            }
            hmw hmwVar3 = hmwVar2;
            String str5 = str4;
            float f6 = fEh;
            jvc jvcVar3 = jvcVar2;
            float f7 = ((i15 != 1 || Float.compare(f6, f) > 0) ? Float.compare(f6, f) > 0 ? f - 1.0f : (f - r21) - 1.0f : ((kir) fcxl.c(new kir(f5), new kir((((kir) fcxl.c(new kir(f4), new kir(fcva.K(arrayList) != null ? dlsr.a(r8.floatValue()) : 0.0f))).a - r21) - 1.0f))).a) / fEe;
            long jD = Float.compare((fEe * f7) - f7, f7) > 0 ? kjm.d(4294967296L, kjl.a(kioVar.es(f7))) : kjm.d(4294967296L, f7);
            iccVar2 = iccVar;
            Map mapC = fcwa.c(new fcti(str5, new ezr(new jvp(jD, jyqVar.i(), Float.compare(dlsr.a(jvcVar3.b(0)), 72.0f) > 0 ? 3 : 4), hxe.d(1537255106, new dlgp(f3, iccVar2, fdatVar), hmlVarC))));
            final boolean zA = diho.a(z2, hmlVarC);
            hmlVarC.v(-1846735039);
            boolean zBooleanValue = ((Boolean) dljt.b(hmlVarC).l.invoke()).booleanValue();
            hmwVar3.ab();
            if (zBooleanValue) {
                int i16 = i10 >> 3;
                hmlVarC.v(-1414158783);
                diju dijuVar = new diju(str, list2, str2);
                hmlVarC.v(-1633490746);
                boolean zE = (i11 == 32) | hmlVarC.E(zA);
                Object objS5 = hmwVar3.S();
                if (zE || objS5 == hmk.a) {
                    objS5 = new fdap() { // from class: dlgb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            jto jtoVar = (jto) obj;
                            jtoVar.getClass();
                            String str6 = str2;
                            if (str6 != null) {
                                if (zA) {
                                    jtk.v(jtoVar, new juo(""));
                                }
                                jtk.k(jtoVar, str6);
                            }
                            return fctx.a;
                        }
                    };
                    hmwVar = hmwVar3;
                    hmwVar.af(objS5);
                } else {
                    hmwVar = hmwVar3;
                }
                hmwVar.ab();
                ics icsVarC = jsh.c(icsVar, false, (fdap) objS5);
                hmlVarC.v(5004770);
                boolean zD4 = hmlVarC.D(hoxVar);
                Object objS6 = hmwVar.S();
                if (zD4 || objS6 == hmk.a) {
                    objS6 = new fdap() { // from class: dlgc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            jyi jyiVar5 = (jyi) obj;
                            jyiVar5.getClass();
                            dlgq.c(hoxVar, jyiVar5);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS6);
                }
                hmwVar.ab();
                dijr.f(dijuVar, null, icsVarC, j, jyqVar, null, 0L, (fdap) objS6, false, mapC, str5, str3, null, hmlVarC, (i10 >> 9) & 64512, (i16 & 112) | 6, 4450);
                hmlVar2 = hmlVarC;
                hmwVar.ab();
            } else {
                hmlVar2 = hmlVarC;
                hmlVar2.v(-1846706162);
                boolean zBooleanValue2 = ((Boolean) dljt.b(hmlVar2).h.invoke()).booleanValue();
                hmwVar3.ab();
                if (zBooleanValue2) {
                    int i17 = i10 >> 3;
                    hmlVar2.v(-1413250452);
                    hmlVar2.v(-1633490746);
                    boolean zE2 = (i11 == 32) | hmlVar2.E(zA);
                    Object objS7 = hmwVar3.S();
                    if (zE2 || objS7 == hmk.a) {
                        objS7 = new fdap() { // from class: dlgd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                jto jtoVar = (jto) obj;
                                jtoVar.getClass();
                                String str6 = str2;
                                if (str6 != null) {
                                    if (zA) {
                                        jtk.v(jtoVar, new juo(""));
                                    }
                                    jtk.k(jtoVar, str6);
                                }
                                return fctx.a;
                            }
                        };
                        hmwVar3.af(objS7);
                    }
                    hmwVar3.ab();
                    ics icsVarC2 = jsh.c(icsVar, false, (fdap) objS7);
                    hmlVar2.v(5004770);
                    boolean zD5 = hmlVar2.D(hoxVar2);
                    Object objS8 = hmwVar3.S();
                    if (zD5 || objS8 == hmk.a) {
                        objS8 = new fdap() { // from class: dlge
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                ivy ivyVar = (ivy) obj;
                                ivyVar.getClass();
                                dlgq.d(hoxVar2, ivyVar);
                                return fctx.a;
                            }
                        };
                        hmwVar3.af(objS8);
                    }
                    hmwVar3.ab();
                    ics icsVarA = iyb.a(icsVarC2, (fdap) objS8);
                    Object[] objArr = {juoVar3, list3, b(hoxVar)};
                    hmlVar2.v(-1746271574);
                    List list5 = list3;
                    boolean zD6 = hmlVar2.D(hoxVar) | hmlVar2.D(hoxVar2) | hmlVar2.F(list5);
                    Object objS9 = hmwVar3.S();
                    if (zD6 || objS9 == hmk.a) {
                        objS9 = new dlgm(list5, hoxVar, hoxVar2);
                        hmwVar3.af(objS9);
                    }
                    hmwVar3.ab();
                    ics icsVarB = itf.b(icsVarA, objArr, (PointerInputEventHandler) objS9);
                    hmlVar2.v(5004770);
                    boolean zD7 = hmlVar2.D(hoxVar);
                    Object objS10 = hmwVar3.S();
                    if (zD7 || objS10 == hmk.a) {
                        objS10 = new fdap() { // from class: dlgf
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                jyi jyiVar5 = (jyi) obj;
                                jyiVar5.getClass();
                                dlgq.c(hoxVar, jyiVar5);
                                return fctx.a;
                            }
                        };
                        hmwVar3.af(objS10);
                    }
                    hmwVar3.ab();
                    dthx.a(juoVarB, icsVarB, j, 0L, 0L, null, 0L, 0, false, 0, mapC, (fdap) objS10, jyqVar, hmlVar2, (i10 >> 12) & 896, i17 & 3670016, 16376);
                    hmwVar3.ab();
                } else {
                    List list6 = list3;
                    hmlVar2.v(-1412368285);
                    hmlVar2.v(-1633490746);
                    boolean zE3 = (i11 == 32) | hmlVar2.E(zA);
                    Object objS11 = hmwVar3.S();
                    if (zE3 || objS11 == hmk.a) {
                        objS11 = new fdap() { // from class: dlgg
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                jto jtoVar = (jto) obj;
                                jtoVar.getClass();
                                String str6 = str2;
                                if (str6 != null) {
                                    if (zA) {
                                        jtk.v(jtoVar, new juo(""));
                                    }
                                    jtk.k(jtoVar, str6);
                                }
                                return fctx.a;
                            }
                        };
                        hmwVar3.af(objS11);
                    }
                    hmwVar3.ab();
                    ics icsVarC3 = jsh.c(icsVar, false, (fdap) objS11);
                    hmlVar2.v(5004770);
                    boolean zD8 = hmlVar2.D(hoxVar2);
                    Object objS12 = hmwVar3.S();
                    if (zD8 || objS12 == hmk.a) {
                        objS12 = new fdap() { // from class: dlgh
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                ivy ivyVar = (ivy) obj;
                                ivyVar.getClass();
                                dlgq.d(hoxVar2, ivyVar);
                                return fctx.a;
                            }
                        };
                        hmwVar3.af(objS12);
                    }
                    hmwVar3.ab();
                    ics icsVarA2 = iyb.a(icsVarC3, (fdap) objS12);
                    boolean z8 = true;
                    Object[] objArr2 = {juoVar3, list6, b(hoxVar)};
                    hmlVar2.v(-1746271574);
                    boolean zD9 = hmlVar2.D(hoxVar) | hmlVar2.D(hoxVar2) | hmlVar2.F(list6);
                    Object objS13 = hmwVar3.S();
                    if (zD9 || objS13 == hmk.a) {
                        objS13 = new dlgn(list6, hoxVar, hoxVar2);
                        hmwVar3.af(objS13);
                    }
                    hmwVar3.ab();
                    ics icsVarB2 = itf.b(icsVarA2, objArr2, (PointerInputEventHandler) objS13);
                    hmlVar2.v(5004770);
                    if ((((i10 & 3670016) ^ 1572864) <= 1048576 || !hmlVar2.C(j)) && (i10 & 1572864) != 1048576) {
                        z8 = false;
                    }
                    Object objS14 = hmwVar3.S();
                    if (z8 || objS14 == hmk.a) {
                        objS14 = new dlgl(j);
                        hmwVar3.af(objS14);
                    }
                    ijh ijhVar = (ijh) objS14;
                    hmwVar3.ab();
                    hmlVar2.v(5004770);
                    boolean zD10 = hmlVar2.D(hoxVar);
                    Object objS15 = hmwVar3.S();
                    if (zD10 || objS15 == hmk.a) {
                        objS15 = new fdap() { // from class: dlgi
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                jyi jyiVar5 = (jyi) obj;
                                jyiVar5.getClass();
                                dlgq.c(hoxVar, jyiVar5);
                                return fctx.a;
                            }
                        };
                        hmwVar3.af(objS15);
                    }
                    hmwVar3.ab();
                    exb.b(juoVarB, icsVarB2, jyqVar, (fdap) objS15, 0, false, 0, 0, mapC, ijhVar, hmlVar2, (i10 >> 15) & 896, 0, 1264);
                    hmwVar3.ab();
                }
            }
            jyiVar3 = jyiVar2;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            final float f8 = f4;
            final List list7 = list2;
            final icc iccVar3 = iccVar2;
            hpxVarL.d = new fdat() { // from class: dlgj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    String str6 = str;
                    String str7 = str2;
                    String str8 = str3;
                    float f9 = f;
                    ics icsVar2 = icsVar;
                    long j3 = j;
                    jyq jyqVar2 = jyqVar;
                    jyk jykVar2 = jykVar;
                    jyi jyiVar5 = jyiVar3;
                    float f10 = f8;
                    float f11 = f3;
                    icc iccVar4 = iccVar3;
                    List list8 = list7;
                    boolean z9 = z;
                    boolean z10 = z2;
                    int i18 = i;
                    dlgq.f(str6, str7, str8, f9, icsVar2, j3, jyqVar2, jykVar2, jyiVar5, f10, f11, iccVar4, list8, z9, z10, fdatVar, (hml) obj, hpy.a(i18 | 1), hpy.a(i2));
                    return fctx.a;
                }
            };
        }
    }
}
