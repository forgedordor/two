package defpackage;

import com.android.vcard.VCardConfig;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dppw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dplv dplvVar, final List list, final etv etvVar, boolean z, boolean z2, ics icsVar, ics icsVar2, fdaw fdawVar, boolean z3, fdap fdapVar, fdap fdapVar2, hml hmlVar, final int i, final int i2, final int i3) {
        dplv dplvVar2;
        int i4;
        etv etvVar2;
        int i5;
        int i6;
        int i7;
        final ics icsVar3;
        int i8;
        ics icsVar4;
        int i9;
        int i10;
        boolean z4;
        int i11;
        int i12;
        int i13;
        boolean z5;
        hmw hmwVar;
        Object objS;
        Object obj;
        Object objS2;
        boolean zF;
        Object objS3;
        hml hmlVar2;
        final boolean z6;
        final boolean z7;
        final ics icsVar5;
        final fdaw fdawVar2;
        final fdap fdapVar3;
        final fdap fdapVar4;
        final boolean z8;
        hpx hpxVarL;
        list.getClass();
        etvVar.getClass();
        hml hmlVarC = hmlVar.c(-1419253601);
        if ((i & 6) == 0) {
            dplvVar2 = dplvVar;
            i4 = (true != hmlVarC.F(dplvVar2) ? 2 : 4) | i;
        } else {
            dplvVar2 = dplvVar;
            i4 = i;
        }
        if ((i3 & 1) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= true != hmlVarC.F(list) ? 16 : 32;
        }
        if ((i3 & 2) != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                etvVar2 = etvVar;
                i4 |= true != hmlVarC.D(etvVar2) ? 128 : 256;
            }
            if ((i3 & 4) == 0) {
                i4 |= 3072;
            } else if ((i & 3072) == 0) {
                i4 |= true != hmlVarC.E(true) ? 1024 : 2048;
            }
            i5 = i3 & 8;
            boolean z9 = i5 != 0;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                i4 |= true != hmlVarC.E(z) ? 8192 : 16384;
            }
            i6 = i3 & 16;
            boolean z10 = i6 != 0;
            if (i6 == 0) {
                i4 |= 196608;
            } else if ((i & 196608) == 0) {
                i4 |= true != hmlVarC.E(z2) ? 65536 : 131072;
            }
            i7 = i3 & 32;
            if (i7 == 0) {
                i4 |= 1572864;
                icsVar3 = icsVar;
            } else {
                icsVar3 = icsVar;
                if ((i & 1572864) == 0) {
                    i4 |= true != hmlVarC.D(icsVar3) ? 524288 : 1048576;
                }
            }
            i8 = i3 & 64;
            if (i8 == 0) {
                i4 |= 12582912;
                icsVar4 = icsVar2;
            } else {
                icsVar4 = icsVar2;
                if ((i & 12582912) == 0) {
                    i4 |= true != hmlVarC.D(icsVar4) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                }
            }
            i9 = i3 & 128;
            if (i9 == 0) {
                i4 |= 100663296;
            } else {
                if ((i & 100663296) == 0) {
                    i10 = i9;
                    i4 |= true != hmlVarC.F(fdawVar) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                }
                if ((i3 & 256) == 0) {
                    if ((i & 805306368) == 0) {
                        z4 = false;
                        i4 |= true != hmlVarC.E(false) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                    }
                    i11 = i3 & 512;
                    if (i11 == 0) {
                        z4 = true;
                    }
                    if (i11 == 0) {
                        i12 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        i12 = i2 | (true != hmlVarC.E(z3) ? 2 : 4);
                    } else {
                        i12 = i2;
                    }
                    i13 = i12 | 432;
                    z5 = z4;
                    if ((306783379 & i4) != 306783378 && (i13 & 147) == 146 && hmlVarC.I()) {
                        hmlVarC.s();
                        z7 = z2;
                        fdawVar2 = fdawVar;
                        fdapVar3 = fdapVar;
                        z8 = z3;
                        hmlVar2 = hmlVarC;
                        icsVar5 = icsVar4;
                        z6 = z;
                        fdapVar4 = fdapVar2;
                    } else {
                        boolean z11 = z9 & z;
                        boolean z12 = z10 & z2;
                        if (i7 != 0) {
                            icsVar3 = ics.e;
                        }
                        ics icsVar6 = icsVar3;
                        ics icsVar7 = i8 == 0 ? ics.e : icsVar4;
                        fdaw fdawVar3 = i10 == 0 ? null : fdawVar;
                        boolean z13 = z5 & z3;
                        hmlVarC.v(1849434622);
                        hmwVar = (hmw) hmlVarC;
                        objS = hmwVar.S();
                        obj = hmk.a;
                        if (objS == obj) {
                            objS = new fdap() { // from class: dppj
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    ((String) obj2).getClass();
                                    return fctx.a;
                                }
                            };
                            hmwVar.af(objS);
                        }
                        fdap fdapVar5 = (fdap) objS;
                        hmwVar.ab();
                        hmlVarC.v(1849434622);
                        objS2 = hmwVar.S();
                        if (objS2 == obj) {
                            objS2 = new fdap() { // from class: dppk
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    ((String) obj2).getClass();
                                    return fctx.a;
                                }
                            };
                            hmwVar.af(objS2);
                        }
                        fdap fdapVar6 = (fdap) objS2;
                        hmwVar.ab();
                        int size = list.size();
                        hmlVarC.v(5004770);
                        zF = hmlVarC.F(list);
                        objS3 = hmwVar.S();
                        if (!zF || objS3 == obj) {
                            objS3 = new fdap() { // from class: dppl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    return (dppx) list.get(((Integer) obj2).intValue());
                                }
                            };
                            hmwVar.af(objS3);
                        }
                        hmwVar.ab();
                        int i14 = i4 << 3;
                        hmlVar2 = hmlVarC;
                        b(dplvVar2, (fdap) objS3, size, etvVar2, z11, z12, icsVar6, icsVar7, fdawVar3, fdapVar5, fdapVar6, z13, hmlVar2, (i4 & 14) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (3670016 & i14) | (29360128 & i14) | (234881024 & i14) | (i14 & 1879048192), ((i4 >> 21) & 896) | ((i13 >> 3) & 126) | ((i13 << 9) & 7168));
                        z6 = z11;
                        z7 = z12;
                        icsVar3 = icsVar6;
                        icsVar5 = icsVar7;
                        fdawVar2 = fdawVar3;
                        fdapVar3 = fdapVar5;
                        fdapVar4 = fdapVar6;
                        z8 = z13;
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new fdat() { // from class: dppm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj2, Object obj3) {
                                ((Integer) obj3).intValue();
                                dplv dplvVar3 = dplvVar;
                                List list2 = list;
                                etv etvVar3 = etvVar;
                                boolean z14 = z6;
                                boolean z15 = z7;
                                ics icsVar8 = icsVar3;
                                ics icsVar9 = icsVar5;
                                fdaw fdawVar4 = fdawVar2;
                                boolean z16 = z8;
                                fdap fdapVar7 = fdapVar3;
                                int i15 = i;
                                dppw.a(dplvVar3, list2, etvVar3, z14, z15, icsVar8, icsVar9, fdawVar4, z16, fdapVar7, fdapVar4, (hml) obj2, hpy.a(i15 | 1), hpy.a(i2), i3);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i4 |= 805306368;
                z4 = false;
                i11 = i3 & 512;
                if (i11 == 0) {
                }
                if (i11 == 0) {
                }
                i13 = i12 | 432;
                z5 = z4;
                if ((306783379 & i4) != 306783378) {
                    boolean z112 = z9 & z;
                    boolean z122 = z10 & z2;
                    if (i7 != 0) {
                    }
                    ics icsVar62 = icsVar3;
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    boolean z132 = z5 & z3;
                    hmlVarC.v(1849434622);
                    hmwVar = (hmw) hmlVarC;
                    objS = hmwVar.S();
                    obj = hmk.a;
                    if (objS == obj) {
                    }
                    fdap fdapVar52 = (fdap) objS;
                    hmwVar.ab();
                    hmlVarC.v(1849434622);
                    objS2 = hmwVar.S();
                    if (objS2 == obj) {
                    }
                    fdap fdapVar62 = (fdap) objS2;
                    hmwVar.ab();
                    int size2 = list.size();
                    hmlVarC.v(5004770);
                    zF = hmlVarC.F(list);
                    objS3 = hmwVar.S();
                    if (!zF) {
                        objS3 = new fdap() { // from class: dppl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                return (dppx) list.get(((Integer) obj2).intValue());
                            }
                        };
                        hmwVar.af(objS3);
                        hmwVar.ab();
                        int i142 = i4 << 3;
                        hmlVar2 = hmlVarC;
                        b(dplvVar2, (fdap) objS3, size2, etvVar2, z112, z122, icsVar62, icsVar7, fdawVar3, fdapVar52, fdapVar62, z132, hmlVar2, (i4 & 14) | (i142 & 7168) | (57344 & i142) | (458752 & i142) | (3670016 & i142) | (29360128 & i142) | (234881024 & i142) | (i142 & 1879048192), ((i4 >> 21) & 896) | ((i13 >> 3) & 126) | ((i13 << 9) & 7168));
                        z6 = z112;
                        z7 = z122;
                        icsVar3 = icsVar62;
                        icsVar5 = icsVar7;
                        fdawVar2 = fdawVar3;
                        fdapVar3 = fdapVar52;
                        fdapVar4 = fdapVar62;
                        z8 = z132;
                    }
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                }
            }
            i10 = i9;
            if ((i3 & 256) == 0) {
            }
            z4 = false;
            i11 = i3 & 512;
            if (i11 == 0) {
            }
            if (i11 == 0) {
            }
            i13 = i12 | 432;
            z5 = z4;
            if ((306783379 & i4) != 306783378) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
            }
        }
        etvVar2 = etvVar;
        if ((i3 & 4) == 0) {
        }
        i5 = i3 & 8;
        if (i5 != 0) {
        }
        if (i5 == 0) {
        }
        i6 = i3 & 16;
        if (i6 != 0) {
        }
        if (i6 == 0) {
        }
        i7 = i3 & 32;
        if (i7 == 0) {
        }
        i8 = i3 & 64;
        if (i8 == 0) {
        }
        i9 = i3 & 128;
        if (i9 == 0) {
        }
        i10 = i9;
        if ((i3 & 256) == 0) {
        }
        z4 = false;
        i11 = i3 & 512;
        if (i11 == 0) {
        }
        if (i11 == 0) {
        }
        i13 = i12 | 432;
        z5 = z4;
        if ((306783379 & i4) != 306783378) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final dplv dplvVar, final fdap fdapVar, final int i, final etv etvVar, final boolean z, final boolean z2, final ics icsVar, final ics icsVar2, final fdaw fdawVar, final fdap fdapVar2, final fdap fdapVar3, final boolean z3, hml hmlVar, final int i2, final int i3) {
        int i4;
        etv etvVar2;
        fdaw fdawVar2;
        fdap fdapVar4;
        int i5;
        boolean z4;
        boolean z5;
        hml hmlVar2;
        hml hmlVarC = hmlVar.c(1445853573);
        if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.F(dplvVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.F(fdapVar) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.B(i) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            etvVar2 = etvVar;
            i4 |= true != hmlVarC.D(etvVar2) ? 1024 : 2048;
        } else {
            etvVar2 = etvVar;
        }
        if ((i2 & 24576) == 0) {
            i4 |= true != hmlVarC.E(true) ? 8192 : 16384;
        }
        if ((i2 & 196608) == 0) {
            i4 |= true != hmlVarC.E(z) ? 65536 : 131072;
        }
        if ((1572864 & i2) == 0) {
            i4 |= true != hmlVarC.E(z2) ? 524288 : 1048576;
        }
        if ((12582912 & i2) == 0) {
            i4 |= true != hmlVarC.D(icsVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i2) == 0) {
            i4 |= true != hmlVarC.D(icsVar2) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((805306368 & i2) == 0) {
            fdawVar2 = fdawVar;
            i4 |= true != hmlVarC.F(fdawVar2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        } else {
            fdawVar2 = fdawVar;
        }
        int i6 = i4;
        if ((i3 & 6) == 0) {
            fdapVar4 = fdapVar2;
            i5 = (true != hmlVarC.F(fdapVar4) ? 2 : 4) | i3;
        } else {
            fdapVar4 = fdapVar2;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= true != hmlVarC.F(fdapVar3) ? 16 : 32;
        }
        if ((i3 & 384) == 0) {
            z4 = true;
            i5 |= true == hmlVarC.E(false) ? 256 : 128;
        } else {
            z4 = true;
        }
        if ((i3 & 3072) == 0) {
            i5 |= z4 == hmlVarC.E(z3) ? 2048 : 1024;
        }
        int i7 = i5;
        if ((i6 & 306783379) == 306783378 && (i7 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
            hmlVar2 = hmlVarC;
        } else if (!z2 || etvVar2.j() >= i) {
            z5 = true;
            hmlVar2 = hmlVarC;
            esp.c(etvVar, joj.a(icsVar, "ATTACHMENT_RENDERER_PAGER"), efy.g(((kir) fddu.n(new kir(((kir) ddu.b((z5 || z) ? 0.0f : 30.0f, new dtgd().b(), hmlVarC, 0, 12).a()).a), new kir(0.0f))).a, 0.0f, 2), null, 0, 15.0f, null, null, z5, null, null, null, hxe.d(1634167460, new dppv(icsVar2, etvVar2, fdapVar, dplvVar, fdawVar2, z3, fdapVar4, fdapVar3), hmlVarC), hmlVar2, ((i6 >> 9) & 14) | 196608 | ((i7 << 21) & 1879048192), 24576, 15576);
        } else {
            dppx dppxVar = (dppx) fdapVar.invoke(Integer.valueOf(etvVar2.j()));
            if ((dppxVar instanceof dpsb) && ((Boolean) ((dpsb) dppxVar).f.a()).booleanValue()) {
                z5 = false;
            }
            if (z5) {
                hmlVar2 = hmlVarC;
                esp.c(etvVar, joj.a(icsVar, "ATTACHMENT_RENDERER_PAGER"), efy.g(((kir) fddu.n(new kir(((kir) ddu.b((z5 || z) ? 0.0f : 30.0f, new dtgd().b(), hmlVarC, 0, 12).a()).a), new kir(0.0f))).a, 0.0f, 2), null, 0, 15.0f, null, null, z5, null, null, null, hxe.d(1634167460, new dppv(icsVar2, etvVar2, fdapVar, dplvVar, fdawVar2, z3, fdapVar4, fdapVar3), hmlVarC), hmlVar2, ((i6 >> 9) & 14) | 196608 | ((i7 << 21) & 1879048192), 24576, 15576);
            }
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dpph
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dplv dplvVar2 = dplvVar;
                    fdap fdapVar5 = fdapVar;
                    int i8 = i;
                    etv etvVar3 = etvVar;
                    boolean z6 = z;
                    boolean z7 = z2;
                    ics icsVar3 = icsVar;
                    ics icsVar4 = icsVar2;
                    fdaw fdawVar3 = fdawVar;
                    fdap fdapVar6 = fdapVar2;
                    fdap fdapVar7 = fdapVar3;
                    int i9 = i2;
                    dppw.b(dplvVar2, fdapVar5, i8, etvVar3, z6, z7, icsVar3, icsVar4, fdawVar3, fdapVar6, fdapVar7, z3, (hml) obj, hpy.a(i9 | 1), hpy.a(i3));
                    return fctx.a;
                }
            };
        }
    }
}
