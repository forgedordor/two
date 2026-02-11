package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dthc {
    public static final long a = kis.a(4.0f, 44.0f);
    public static final float b;
    public static final float c;
    public static final float d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        kis.a(44.0f, 4.0f);
        b = 6.0f;
        c = 2.0f;
        d = 4.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final float f, final fdap fdapVar, ics icsVar, boolean z, fdae fdaeVar, gst gstVar, ebk ebkVar, final fdau fdauVar, final fdau fdauVar2, final fddm fddmVar, hml hmlVar, final int i, final int i2, final int i3) {
        float f2;
        int i4;
        fdap fdapVar2;
        ics icsVar2;
        int i5;
        int i6;
        fdae fdaeVar2;
        gst gstVarC;
        int i7;
        int i8;
        ebk ebkVar2;
        int i9;
        int i10;
        int i11;
        ics icsVar3;
        ebk ebkVar3;
        int i12;
        boolean z2;
        fdae fdaeVar3;
        ebk ebkVar4;
        gst gstVar2;
        final ics icsVar4;
        final boolean z3;
        final fdae fdaeVar4;
        final gst gstVar3;
        final ebk ebkVar5;
        hpx hpxVarL;
        int i13 = i3 & 1;
        hml hmlVarC = hmlVar.c(1432189287);
        if (i13 != 0) {
            i4 = i | 6;
            f2 = f;
        } else {
            f2 = f;
            if ((i & 6) == 0) {
                i4 = (true != hmlVarC.A(f2) ? 2 : 4) | i;
            } else {
                i4 = i;
            }
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
            fdapVar2 = fdapVar;
        } else {
            fdapVar2 = fdapVar;
            if ((i & 48) == 0) {
                i4 |= true != hmlVarC.F(fdapVar2) ? 16 : 32;
            }
        }
        int i14 = i3 & 4;
        if (i14 != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i4 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            i5 = i3 & 8;
            boolean z4 = i5 != 0;
            if (i5 == 0) {
                i4 |= 3072;
            } else if ((i & 3072) == 0) {
                i4 |= true != hmlVarC.E(z) ? 1024 : 2048;
            }
            if ((i3 & 16) == 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                i4 |= true != hmlVarC.B(0) ? 8192 : 16384;
            }
            i6 = i3 & 32;
            if (i6 == 0) {
                i4 |= 196608;
            } else {
                if ((196608 & i) == 0) {
                    fdaeVar2 = fdaeVar;
                    i4 |= true != hmlVarC.F(fdaeVar2) ? 65536 : 131072;
                }
                if ((1572864 & i) == 0) {
                    int i15 = 524288;
                    if ((i3 & 64) == 0) {
                        gstVarC = gstVar;
                        if (hmlVarC.D(gstVarC)) {
                            i15 = 1048576;
                        }
                    } else {
                        gstVarC = gstVar;
                    }
                    i4 |= i15;
                } else {
                    gstVarC = gstVar;
                }
                i7 = i3 & 128;
                if (i7 == 0) {
                    if ((i & 12582912) == 0) {
                        i8 = i14;
                        ebkVar2 = ebkVar;
                        i4 |= true != hmlVarC.D(ebkVar2) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                    }
                    if ((100663296 & i) == 0) {
                        i4 |= true != hmlVarC.F(fdauVar) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                    }
                    if ((805306368 & i) != 0) {
                        i4 |= true != hmlVarC.F(fdauVar2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                    }
                    if ((i2 & 6) != 0) {
                        i9 = i2 | (true != hmlVarC.D(fddmVar) ? 2 : 4);
                    } else {
                        i9 = i2;
                    }
                    i10 = i9;
                    if ((i4 & 306783379) != 306783378 && (i10 & 3) == 2 && hmlVarC.I()) {
                        hmlVarC.s();
                        z3 = z;
                        ebkVar5 = ebkVar2;
                        icsVar4 = icsVar2;
                        fdaeVar4 = fdaeVar2;
                        gstVar3 = gstVarC;
                    } else {
                        i11 = i3 & 64;
                        hmlVarC.t();
                        if ((i & 1) != 0 || hmlVarC.G()) {
                            icsVar3 = i8 == 0 ? ics.e : icsVar2;
                            boolean z5 = (!z4) | z;
                            fdae fdaeVar5 = i6 == 0 ? null : fdaeVar2;
                            if (i11 != 0) {
                                gstVarC = dtgx.c(0L, 0L, 0L, hmlVarC, 1023);
                                i4 &= -3670017;
                            }
                            if (i7 == 0) {
                                hmlVarC.v(1849434622);
                                hmw hmwVar = (hmw) hmlVarC;
                                Object objS = hmwVar.S();
                                if (objS == hmk.a) {
                                    objS = new ebk();
                                    hmwVar.af(objS);
                                }
                                ebkVar3 = (ebk) objS;
                                hmwVar.ab();
                            } else {
                                ebkVar3 = ebkVar;
                            }
                            i12 = i10;
                            z2 = z5;
                            fdaeVar3 = fdaeVar5;
                            ebkVar4 = ebkVar3;
                            gstVar2 = gstVarC;
                        } else {
                            hmlVarC.s();
                            if (i11 != 0) {
                                i4 &= -3670017;
                            }
                            z2 = z;
                            ebkVar4 = ebkVar2;
                            icsVar3 = icsVar2;
                            gstVar2 = gstVarC;
                            i12 = i10;
                            fdaeVar3 = fdaeVar2;
                        }
                        hmlVarC.l();
                        int i16 = i4 >> 3;
                        gtt.d(f2, fdapVar2, icsVar3, z2, fdaeVar3, gstVar2, ebkVar4, fdauVar, fdauVar2, fddmVar, hmlVarC, (i4 & 8190) | (57344 & i16) | (458752 & i16) | (i16 & 3670016) | (29360128 & (i4 << 9)) | (234881024 & i4) | (i4 & 1879048192), i12 & 14);
                        icsVar4 = icsVar3;
                        z3 = z2;
                        fdaeVar4 = fdaeVar3;
                        gstVar3 = gstVar2;
                        ebkVar5 = ebkVar4;
                    }
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new fdat() { // from class: dtgz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj, Object obj2) {
                                hml hmlVar2 = (hml) obj;
                                ((Integer) obj2).intValue();
                                float f3 = f;
                                fdap fdapVar3 = fdapVar;
                                ics icsVar5 = icsVar4;
                                boolean z6 = z3;
                                fdae fdaeVar6 = fdaeVar4;
                                gst gstVar4 = gstVar3;
                                ebk ebkVar6 = ebkVar5;
                                fdau fdauVar3 = fdauVar;
                                int i17 = i;
                                dthc.a(f3, fdapVar3, icsVar5, z6, fdaeVar6, gstVar4, ebkVar6, fdauVar3, fdauVar2, fddmVar, hmlVar2, hpy.a(i17 | 1), hpy.a(i2), i3);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i4 |= 12582912;
                i8 = i14;
                ebkVar2 = ebkVar;
                if ((100663296 & i) == 0) {
                }
                if ((805306368 & i) != 0) {
                }
                if ((i2 & 6) != 0) {
                }
                i10 = i9;
                if ((i4 & 306783379) != 306783378) {
                    i11 = i3 & 64;
                    hmlVarC.t();
                    if ((i & 1) != 0) {
                        if (i8 == 0) {
                        }
                        boolean z52 = (!z4) | z;
                        if (i6 == 0) {
                        }
                        if (i11 != 0) {
                        }
                        if (i7 == 0) {
                        }
                        i12 = i10;
                        z2 = z52;
                        fdaeVar3 = fdaeVar5;
                        ebkVar4 = ebkVar3;
                        gstVar2 = gstVarC;
                        hmlVarC.l();
                        int i162 = i4 >> 3;
                        gtt.d(f2, fdapVar2, icsVar3, z2, fdaeVar3, gstVar2, ebkVar4, fdauVar, fdauVar2, fddmVar, hmlVarC, (i4 & 8190) | (57344 & i162) | (458752 & i162) | (i162 & 3670016) | (29360128 & (i4 << 9)) | (234881024 & i4) | (i4 & 1879048192), i12 & 14);
                        icsVar4 = icsVar3;
                        z3 = z2;
                        fdaeVar4 = fdaeVar3;
                        gstVar3 = gstVar2;
                        ebkVar5 = ebkVar4;
                    }
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                }
            }
            fdaeVar2 = fdaeVar;
            if ((1572864 & i) == 0) {
            }
            i7 = i3 & 128;
            if (i7 == 0) {
            }
            i8 = i14;
            ebkVar2 = ebkVar;
            if ((100663296 & i) == 0) {
            }
            if ((805306368 & i) != 0) {
            }
            if ((i2 & 6) != 0) {
            }
            i10 = i9;
            if ((i4 & 306783379) != 306783378) {
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i5 = i3 & 8;
        if (i5 != 0) {
        }
        if (i5 == 0) {
        }
        if ((i3 & 16) == 0) {
        }
        i6 = i3 & 32;
        if (i6 == 0) {
        }
        fdaeVar2 = fdaeVar;
        if ((1572864 & i) == 0) {
        }
        i7 = i3 & 128;
        if (i7 == 0) {
        }
        i8 = i14;
        ebkVar2 = ebkVar;
        if ((100663296 & i) == 0) {
        }
        if ((805306368 & i) != 0) {
        }
        if ((i2 & 6) != 0) {
        }
        i10 = i9;
        if ((i4 & 306783379) != 306783378) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final float f, final fdap fdapVar, final ics icsVar, boolean z, final fddm fddmVar, final fdae fdaeVar, final gst gstVar, ebk ebkVar, hml hmlVar, final int i) {
        float f2;
        int i2;
        fdap fdapVar2;
        ics icsVar2;
        fddm fddmVar2;
        ebk ebkVar2;
        final boolean z2;
        final ebk ebkVar3;
        fdapVar.getClass();
        hml hmlVarC = hmlVar.c(1784046225);
        boolean z3 = true;
        if ((i & 6) == 0) {
            f2 = f;
            i2 = (true != hmlVarC.A(f2) ? 2 : 4) | i;
        } else {
            f2 = f;
            i2 = i;
        }
        if ((i & 48) == 0) {
            fdapVar2 = fdapVar;
            i2 |= true != hmlVarC.F(fdapVar2) ? 16 : 32;
        } else {
            fdapVar2 = fdapVar;
        }
        if ((i & 384) == 0) {
            icsVar2 = icsVar;
            i2 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
        } else {
            icsVar2 = icsVar;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            fddmVar2 = fddmVar;
            i3 |= true != hmlVarC.D(fddmVar2) ? 8192 : 16384;
        } else {
            fddmVar2 = fddmVar;
        }
        int i4 = i3 | 196608;
        if ((1572864 & i) == 0) {
            i4 |= true != hmlVarC.F(fdaeVar) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i4 |= true != hmlVarC.D(gstVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        int i5 = i4 | 100663296;
        if ((38347923 & i5) == 38347922 && hmlVarC.I()) {
            hmlVarC.s();
            z2 = z;
            ebkVar3 = ebkVar;
        } else {
            hmlVarC.t();
            if ((i & 1) == 0 || hmlVarC.G()) {
                hmlVarC.v(1849434622);
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                if (objS == hmk.a) {
                    objS = new ebk();
                    hmwVar.af(objS);
                }
                hmwVar.ab();
                ebkVar2 = (ebk) objS;
            } else {
                hmlVarC.s();
                z3 = z;
                ebkVar2 = ebkVar;
            }
            hmlVarC.l();
            int i6 = i5 & 7168;
            int i7 = i5 >> 3;
            int i8 = (i5 & 14) | 905969664 | (i5 & 112) | (i5 & 896) | i6 | (i7 & 57344) | (i7 & 458752) | (i7 & 3670016) | (i7 & 29360128);
            int i9 = (i5 >> 12) & 14;
            fdap fdapVar3 = fdapVar2;
            boolean z4 = z3;
            a(f2, fdapVar3, icsVar2, z4, fdaeVar, gstVar, ebkVar2, hxe.d(-289559339, new dtha(ebkVar2, gstVar, z3), hmlVarC), hxe.d(-723523020, new dthb(z3, gstVar), hmlVarC), fddmVar2, hmlVarC, i8, i9, 0);
            z2 = z4;
            ebkVar3 = ebkVar2;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dtgy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar2 = (hml) obj;
                    ((Integer) obj2).intValue();
                    float f3 = f;
                    fdap fdapVar4 = fdapVar;
                    ics icsVar3 = icsVar;
                    boolean z5 = z2;
                    fddm fddmVar3 = fddmVar;
                    fdae fdaeVar2 = fdaeVar;
                    int i10 = i;
                    dthc.b(f3, fdapVar4, icsVar3, z5, fddmVar3, fdaeVar2, gstVar, ebkVar3, hmlVar2, hpy.a(i10 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
