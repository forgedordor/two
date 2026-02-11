package defpackage;

import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqfp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final ego egoVar, final fdae fdaeVar, final gal galVar, final inz inzVar, final String str, ics icsVar, boolean z, String str2, float f, hml hmlVar, final int i, final int i2) {
        int i3;
        fdae fdaeVar2;
        gal galVar2;
        int i4;
        ics icsVar2;
        int i5;
        int i6;
        String str3;
        int i7;
        int i8;
        hml hmlVar2;
        final float f2;
        final ics icsVar3;
        final String str4;
        final boolean z2;
        hpx hpxVarL;
        int i9 = i & 6;
        hml hmlVarC = hmlVar.c(-449768508);
        if (i9 == 0) {
            i3 = (true != hmlVarC.D(egoVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 1) != 0) {
            i3 |= 48;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i & 48) == 0) {
                i3 |= true != hmlVarC.F(fdaeVar2) ? 16 : 32;
            }
        }
        if ((i2 & 2) != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                galVar2 = galVar;
                i3 |= true != hmlVarC.D(galVar2) ? 128 : 256;
            }
            if ((i2 & 4) == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= true != hmlVarC.F(inzVar) ? 1024 : 2048;
            }
            if ((i2 & 8) == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                i3 |= true != hmlVarC.D(str) ? 8192 : 16384;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 196608;
            } else {
                if ((196608 & i) == 0) {
                    icsVar2 = icsVar;
                    i3 |= true != hmlVarC.D(icsVar2) ? 65536 : 131072;
                }
                i5 = i2 & 32;
                boolean z3 = i5 == 0;
                if (i5 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    i3 |= true != hmlVarC.E(z) ? 524288 : 1048576;
                }
                i6 = i2 & 64;
                if (i6 != 0) {
                    i3 |= 12582912;
                } else {
                    if ((12582912 & i) == 0) {
                        str3 = str2;
                        i3 |= true != hmlVarC.D(str3) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                    }
                    i7 = i2 & 128;
                    if (i7 == 0) {
                        i3 |= 100663296;
                        i8 = i7;
                    } else {
                        if ((i & 100663296) == 0) {
                            i8 = i7;
                            i3 |= true != hmlVarC.A(f) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                            if ((i3 & 38347923) == 38347922 && hmlVarC.I()) {
                                hmlVarC.s();
                                z2 = z;
                                hmlVar2 = hmlVarC;
                                icsVar3 = icsVar2;
                                str4 = str3;
                                f2 = f;
                            } else {
                                if (i4 != 0) {
                                    icsVar2 = ics.e;
                                }
                                boolean z4 = (!z3) | z;
                                String str5 = i6 == 0 ? null : str3;
                                float f3 = i8 == 0 ? 24.0f : f;
                                hmlVar2 = hmlVarC;
                                gax.a(fdaeVar2, egoVar.a(egq.b(icsVar2, 1.0f), 1.0f, true), z4, evn.b(30.0f), galVar2, null, null, new egd(0.0f, 0.0f, 0.0f, 0.0f), hxe.d(-1695820876, new dqfi(inzVar, str, f3, str5), hmlVarC), hmlVar2, ((i3 >> 3) & 14) | 817889280 | ((i3 >> 12) & 896) | (57344 & (i3 << 6)), 352);
                                ics icsVar4 = icsVar2;
                                f2 = f3;
                                icsVar3 = icsVar4;
                                str4 = str5;
                                z2 = z4;
                            }
                            hpxVarL = hmlVar2.L();
                            if (hpxVarL != null) {
                                hpxVarL.d = new fdat() { // from class: dqfb
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdat
                                    public final Object a(Object obj, Object obj2) {
                                        ((Integer) obj2).intValue();
                                        ego egoVar2 = egoVar;
                                        fdae fdaeVar3 = fdaeVar;
                                        gal galVar3 = galVar;
                                        inz inzVar2 = inzVar;
                                        String str6 = str;
                                        ics icsVar5 = icsVar3;
                                        boolean z5 = z2;
                                        String str7 = str4;
                                        dqfp.a(egoVar2, fdaeVar3, galVar3, inzVar2, str6, icsVar5, z5, str7, f2, (hml) obj, hpy.a(i | 1), i2);
                                        return fctx.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i8 = i7;
                    }
                    if ((i3 & 38347923) == 38347922) {
                        if (i4 != 0) {
                        }
                        boolean z42 = (!z3) | z;
                        if (i6 == 0) {
                        }
                        if (i8 == 0) {
                        }
                        hmlVar2 = hmlVarC;
                        gax.a(fdaeVar2, egoVar.a(egq.b(icsVar2, 1.0f), 1.0f, true), z42, evn.b(30.0f), galVar2, null, null, new egd(0.0f, 0.0f, 0.0f, 0.0f), hxe.d(-1695820876, new dqfi(inzVar, str, f3, str5), hmlVarC), hmlVar2, ((i3 >> 3) & 14) | 817889280 | ((i3 >> 12) & 896) | (57344 & (i3 << 6)), 352);
                        ics icsVar42 = icsVar2;
                        f2 = f3;
                        icsVar3 = icsVar42;
                        str4 = str5;
                        z2 = z42;
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL != null) {
                    }
                }
                str3 = str2;
                i7 = i2 & 128;
                if (i7 == 0) {
                }
                if ((i3 & 38347923) == 38347922) {
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                }
            }
            icsVar2 = icsVar;
            i5 = i2 & 32;
            if (i5 == 0) {
            }
            if (i5 != 0) {
            }
            i6 = i2 & 64;
            if (i6 != 0) {
            }
            str3 = str2;
            i7 = i2 & 128;
            if (i7 == 0) {
            }
            if ((i3 & 38347923) == 38347922) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        galVar2 = galVar;
        if ((i2 & 4) == 0) {
        }
        if ((i2 & 8) == 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        icsVar2 = icsVar;
        i5 = i2 & 32;
        if (i5 == 0) {
        }
        if (i5 != 0) {
        }
        i6 = i2 & 64;
        if (i6 != 0) {
        }
        str3 = str2;
        i7 = i2 & 128;
        if (i7 == 0) {
        }
        if ((i3 & 38347923) == 38347922) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final ego egoVar, final boolean z, final fdae fdaeVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-92632601);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(egoVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            egc egcVar = gam.a;
            a(egoVar, fdaeVar, gam.c(glz.a(hmlVarC).a, glz.a(hmlVarC).b, 0L, 0L, hmlVarC, 12), jqq.a(R.drawable.gs_done_vd_theme_24, hmlVarC, 0), jqu.b(R.string.finish_recording_button_content_description, hmlVarC), null, z, jqu.b(R.string.finish_recording_button_text, hmlVarC), 0.0f, hmlVarC, (i2 & 14) | ((i2 >> 3) & 112) | ((i2 << 15) & 3670016), 144);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dqfe
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ego egoVar2 = egoVar;
                    boolean z2 = z;
                    int i4 = i;
                    dqfp.b(egoVar2, z2, fdaeVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final ego egoVar, final fdae fdaeVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-580631954);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(egoVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            egc egcVar = gam.a;
            a(egoVar, fdaeVar, gam.c(glz.a(hmlVarC).G, glz.a(hmlVarC).a, 0L, 0L, hmlVarC, 12), jqq.a(R.drawable.gs_close_vd_theme_24, hmlVarC, 0), jqu.b(R.string.cancel_button_content_description, hmlVarC), null, false, jqu.b(R.string.cancel_button_text, hmlVarC), 0.0f, hmlVarC, i2 & 126, 176);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dqfh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ego egoVar2 = egoVar;
                    int i4 = i;
                    dqfp.c(egoVar2, fdaeVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(final ego egoVar, final float f, final fdae fdaeVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(295289113);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(egoVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.A(f) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            egc egcVar = gam.a;
            h(egoVar, fdaeVar, f, gam.c(glz.a(hmlVarC).s, 0L, 0L, 0L, hmlVarC, 14), jqq.a(R.drawable.gs_mic_vd_theme_24, hmlVarC, 0), jqu.b(R.string.start_recording_button_content_description, hmlVarC), false, hmlVarC, (i2 & 14) | ((i2 >> 3) & 112) | ((i2 << 3) & 896), 96);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dqff
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ego egoVar2 = egoVar;
                    float f2 = f;
                    int i4 = i;
                    dqfp.d(egoVar2, f2, fdaeVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final ego egoVar, final fdae fdaeVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1069798011);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(egoVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            egc egcVar = gam.a;
            a(egoVar, fdaeVar, gam.c(glz.a(hmlVarC).G, glz.a(hmlVarC).a, 0L, 0L, hmlVarC, 12), jqq.a(R.drawable.gs_restart_alt_vd_theme_24, hmlVarC, 0), jqu.b(R.string.restart_recording_button_content_description, hmlVarC), null, false, jqu.b(R.string.restart_recording_button_text, hmlVarC), 0.0f, hmlVarC, i2 & 126, 176);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dqfa
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ego egoVar2 = egoVar;
                    int i4 = i;
                    dqfp.e(egoVar2, fdaeVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final ego egoVar, boolean z, final float f, fdae fdaeVar, hml hmlVar, final int i, final int i2) {
        ego egoVar2;
        int i3;
        int i4;
        fdae fdaeVar2;
        final fdae fdaeVar3;
        final boolean z2;
        hml hmlVar2;
        boolean z3;
        hpx hpxVarL;
        boolean z4 = z;
        int i5 = i & 6;
        hml hmlVarC = hmlVar.c(1233625318);
        if (i5 == 0) {
            egoVar2 = egoVar;
            i3 = (true != hmlVarC.D(egoVar2) ? 2 : 4) | i;
        } else {
            egoVar2 = egoVar;
            i3 = i;
        }
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.E(z4) ? 16 : 32;
        }
        if ((i2 & 2) != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                i3 |= true != hmlVarC.A(f) ? 128 : 256;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    fdaeVar2 = fdaeVar;
                    i3 |= true != hmlVarC.F(fdaeVar2) ? 1024 : 2048;
                }
                if ((i3 & 1171) == 1170 && hmlVarC.I()) {
                    hmlVarC.s();
                    fdaeVar3 = fdaeVar2;
                    z2 = false;
                    z3 = z4;
                    hmlVar2 = hmlVarC;
                } else {
                    boolean z5 = (z4 ? 1 : 0) | i6;
                    if (i4 == 0) {
                        hmlVarC.v(1849434622);
                        hmw hmwVar = (hmw) hmlVarC;
                        Object objS = hmwVar.S();
                        if (objS == hmk.a) {
                            objS = new fdae() { // from class: dqfc
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    return fctx.a;
                                }
                            };
                            hmwVar.af(objS);
                        }
                        hmwVar.ab();
                        fdaeVar3 = (fdae) objS;
                    } else {
                        fdaeVar3 = fdaeVar2;
                    }
                    boolean z6 = 1 != z5;
                    egc egcVar = gam.a;
                    z2 = false;
                    hml hmlVar3 = hmlVarC;
                    h(egoVar2, fdaeVar3, f, gam.c(glz.a(hmlVarC).w, glz.a(hmlVarC).b, 0L, 0L, hmlVarC, 12), jqq.a(R.drawable.gs_stop_fill1_vd_theme_24, hmlVarC, 0), jqu.b(R.string.stop_recording_button_content_description, hmlVarC), z6, hmlVar3, ((i3 << 15) & 3670016) | (i3 & 14) | ((i3 >> 6) & 112) | (i3 & 896), 64);
                    z3 = z5;
                    hmlVar2 = hmlVar3;
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    if (true == z3) {
                        z2 = true;
                    }
                    hpxVarL.d = new fdat() { // from class: dqfd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            ego egoVar3 = egoVar;
                            boolean z7 = z2;
                            float f2 = f;
                            dqfp.f(egoVar3, z7, f2, fdaeVar3, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 3072;
            fdaeVar2 = fdaeVar;
            if ((i3 & 1171) == 1170) {
                boolean z52 = (z4 ? 1 : 0) | i6;
                if (i4 == 0) {
                }
                if (1 != z52) {
                }
                egc egcVar2 = gam.a;
                z2 = false;
                hml hmlVar32 = hmlVarC;
                h(egoVar2, fdaeVar3, f, gam.c(glz.a(hmlVarC).w, glz.a(hmlVarC).b, 0L, 0L, hmlVarC, 12), jqq.a(R.drawable.gs_stop_fill1_vd_theme_24, hmlVarC, 0), jqu.b(R.string.stop_recording_button_content_description, hmlVarC), z6, hmlVar32, ((i3 << 15) & 3670016) | (i3 & 14) | ((i3 >> 6) & 112) | (i3 & 896), 64);
                z3 = z52;
                hmlVar2 = hmlVar32;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        fdaeVar2 = fdaeVar;
        if ((i3 & 1171) == 1170) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void g(final dqix dqixVar, final boolean z, final dqfz dqfzVar, hml hmlVar, final int i) {
        int i2;
        dqixVar.getClass();
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(305062365);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dqixVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(dqfzVar) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            edj.a(null, null, hxe.d(343962183, new dqfo(dqixVar, dqfzVar, z), hmlVarC), hmlVarC, 3072, 7);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dqfg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dqix dqixVar2 = dqixVar;
                    boolean z2 = z;
                    int i4 = i;
                    dqfp.g(dqixVar2, z2, dqfzVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final ego egoVar, final fdae fdaeVar, final float f, final gal galVar, final inz inzVar, final String str, boolean z, hml hmlVar, final int i, final int i2) {
        int i3;
        fdae fdaeVar2;
        gal galVar2;
        inz inzVar2;
        int i4;
        boolean z2;
        int i5;
        final boolean z3;
        hpx hpxVarL;
        int i6 = i & 6;
        hml hmlVarC = hmlVar.c(-806046630);
        if (i6 == 0) {
            i3 = (true != hmlVarC.D(egoVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 1) != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                fdaeVar2 = fdaeVar;
                i3 |= true != hmlVarC.F(fdaeVar2) ? 16 : 32;
            }
            if ((i2 & 2) == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.A(f) ? 128 : 256;
            }
            if ((i2 & 4) == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    galVar2 = galVar;
                    i3 |= true != hmlVarC.D(galVar2) ? 1024 : 2048;
                }
                if ((i2 & 8) != 0) {
                    i3 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        inzVar2 = inzVar;
                        i3 |= true != hmlVarC.F(inzVar2) ? 8192 : 16384;
                    }
                    if ((i2 & 16) != 0) {
                        if ((i & 196608) == 0) {
                            i3 |= true != hmlVarC.D(str) ? 65536 : 131072;
                        }
                        i4 = i2 & 32;
                        z2 = i4 == 0;
                        if (i4 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            i3 |= true != hmlVarC.E(z) ? 524288 : 1048576;
                        }
                        i5 = i3 | 12582912;
                        if ((4793491 & i5) == 4793490 && hmlVarC.I()) {
                            hmlVarC.s();
                            z3 = z;
                        } else {
                            boolean z4 = z | (true ^ z2);
                            int i7 = i5 >> 3;
                            fdae fdaeVar3 = fdaeVar2;
                            a(egoVar, fdaeVar3, galVar2, inzVar2, str, Float.compare(f, 300.0f) >= 0 ? egoVar.a(ics.e, 0.5f, true) : ics.e, z4, null, 28.0f, hmlVarC, (i5 & 126) | (i7 & 896) | (i7 & 7168) | (i7 & 57344) | (3670016 & i5) | (29360128 & i5), 0);
                            z3 = z4;
                        }
                        hpxVarL = hmlVarC.L();
                        if (hpxVarL != null) {
                            hpxVarL.d = new fdat() { // from class: dqez
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdat
                                public final Object a(Object obj, Object obj2) {
                                    ((Integer) obj2).intValue();
                                    ego egoVar2 = egoVar;
                                    fdae fdaeVar4 = fdaeVar;
                                    float f2 = f;
                                    gal galVar3 = galVar;
                                    inz inzVar3 = inzVar;
                                    String str2 = str;
                                    dqfp.h(egoVar2, fdaeVar4, f2, galVar3, inzVar3, str2, z3, (hml) obj, hpy.a(i | 1), i2);
                                    return fctx.a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i3 |= 196608;
                    i4 = i2 & 32;
                    if (i4 == 0) {
                    }
                    if (i4 != 0) {
                    }
                    i5 = i3 | 12582912;
                    if ((4793491 & i5) == 4793490) {
                        boolean z42 = z | (true ^ z2);
                        int i72 = i5 >> 3;
                        fdae fdaeVar32 = fdaeVar2;
                        a(egoVar, fdaeVar32, galVar2, inzVar2, str, Float.compare(f, 300.0f) >= 0 ? egoVar.a(ics.e, 0.5f, true) : ics.e, z42, null, 28.0f, hmlVarC, (i5 & 126) | (i72 & 896) | (i72 & 7168) | (i72 & 57344) | (3670016 & i5) | (29360128 & i5), 0);
                        z3 = z42;
                    }
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL != null) {
                    }
                }
                inzVar2 = inzVar;
                if ((i2 & 16) != 0) {
                }
                i4 = i2 & 32;
                if (i4 == 0) {
                }
                if (i4 != 0) {
                }
                i5 = i3 | 12582912;
                if ((4793491 & i5) == 4793490) {
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                }
            }
            galVar2 = galVar;
            if ((i2 & 8) != 0) {
            }
            inzVar2 = inzVar;
            if ((i2 & 16) != 0) {
            }
            i4 = i2 & 32;
            if (i4 == 0) {
            }
            if (i4 != 0) {
            }
            i5 = i3 | 12582912;
            if ((4793491 & i5) == 4793490) {
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        fdaeVar2 = fdaeVar;
        if ((i2 & 2) == 0) {
        }
        if ((i2 & 4) == 0) {
        }
        galVar2 = galVar;
        if ((i2 & 8) != 0) {
        }
        inzVar2 = inzVar;
        if ((i2 & 16) != 0) {
        }
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        if (i4 != 0) {
        }
        i5 = i3 | 12582912;
        if ((4793491 & i5) == 4793490) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }
}
