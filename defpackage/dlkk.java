package defpackage;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.vcard.VCardConfig;
import org.chromium.net.NetError;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlkk {
    public static final fdat a = dlkj.a;
    public static final hpt b = new hnz(hsi.a, new fdae() { // from class: dljy
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            fdat fdatVar = dlkk.a;
            return new khm(Integer.MIN_VALUE);
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(gda gdaVar, gsa gsaVar, hcr hcrVar, fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        gda gdaVar2;
        final fdat fdatVar2;
        final hcr hcrVar2;
        final gsa gsaVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-484509055);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(gdaVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(gsaVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(hcrVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
            gdaVar2 = gdaVar;
            fdatVar2 = fdatVar;
            hcrVar2 = hcrVar;
            gsaVar2 = gsaVar;
        } else {
            int i4 = i2 & 14;
            if (((Boolean) dljt.b(hmlVarC).m.invoke()).booleanValue()) {
                hmlVarC.v(1376079266);
                int i5 = i2 << 3;
                gdaVar2 = gdaVar;
                dtfb.a(gdaVar2, null, gsaVar, hcrVar, fdatVar, hmlVarC, i4 | (i5 & 896) | (i5 & 7168) | (i5 & 57344));
                gsaVar2 = gsaVar;
                hcrVar2 = hcrVar;
                fdatVar2 = fdatVar;
                hmlVarC = hmlVarC;
                ((hmw) hmlVarC).ab();
            } else {
                gdaVar2 = gdaVar;
                fdatVar2 = fdatVar;
                hcrVar2 = hcrVar;
                gsaVar2 = gsaVar;
                hmlVarC.v(1376242636);
                dtff.a(gdaVar2, gsaVar2, hcrVar2, fdatVar2, hmlVarC, i2 & 8190, 0);
                ((hmw) hmlVarC).ab();
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            final gda gdaVar3 = gdaVar2;
            hpxVarL.d = new fdat() { // from class: dljv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar2 = (hml) obj;
                    ((Integer) obj2).intValue();
                    gda gdaVar4 = gdaVar3;
                    gsa gsaVar3 = gsaVar2;
                    int i6 = i;
                    dlkk.a(gdaVar4, gsaVar3, hcrVar2, fdatVar2, hmlVar2, hpy.a(i6 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final dlim dlimVar, final dlkl dlklVar, final dljn dljnVar, final fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-830660712);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dlimVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dlklVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(dljnVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            hnj.b(new hpu[]{dlio.a.c(dlimVar), dlkn.a.c(dlklVar), dljs.a.c(dljnVar)}, fdatVar, hmlVarC, ((i2 >> 6) & 112) | 8);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dljz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar2 = (hml) obj;
                    ((Integer) obj2).intValue();
                    dlim dlimVar2 = dlimVar;
                    dlkl dlklVar2 = dlklVar;
                    int i4 = i;
                    dlkk.b(dlimVar2, dlklVar2, dljnVar, fdatVar, hmlVar2, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: dtfg.a():hcr */
    /* JADX DEBUG: Class process forced to load method for inline: dtip.a():hcr */
    /* JADX DEBUG: Class process forced to load method for inline: dtjt.b(kbj, kca):kbj */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:176:0x022a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:185:0x024b */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:232:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(fdat fdatVar, fdat fdatVar2, fdat fdatVar3, fdau fdauVar, fdat fdatVar4, fdau fdauVar2, fdax fdaxVar, fdau fdauVar3, fdat fdatVar5, boolean z, fdap fdapVar, int i, final fdat fdatVar6, hml hmlVar, final int i2, final int i3, final int i4) {
        int i5;
        fdat fdatVar7;
        fdat fdatVar8;
        fdau dljuVar;
        fdau fdauVar4;
        fdax fdaxVar2;
        fdau fdauVar5;
        fdat fdatVar9;
        int i6;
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
        fdat fdatVar10;
        fdat fdatVar11;
        fdax fdaxVar3;
        fdau fdauVar6;
        int i20;
        fdat fdatVar12;
        fdap fdapVar2;
        fdau fdauVar7;
        fdax fdaxVar4;
        fdat fdatVar13;
        boolean z2;
        fdap fdapVar3;
        fdat fdatVar14;
        int i21;
        fdat fdatVar15;
        fdau fdauVar8;
        fdat fdatVar16;
        fdat fdatVar17;
        fdat fdatVar18;
        hcr hcrVar;
        hml hmlVar2;
        final fdat fdatVar19;
        final int i22;
        final fdat fdatVar20;
        final fdau fdauVar9;
        final fdat fdatVar21;
        final fdax fdaxVar5;
        final boolean z3;
        final fdau fdauVar10;
        final fdat fdatVar22;
        final fdap fdapVar4;
        final fdat fdatVar23;
        hpx hpxVarL;
        int i23;
        fdat fdatVar24;
        int i24;
        fdat fdatVar25;
        fdatVar6.getClass();
        int i25 = i2 & 6;
        hml hmlVarC = hmlVar.c(1671211783);
        if (i25 == 0) {
            i5 = (((i4 & 1) == 0 && hmlVarC.F(fdatVar)) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i4 & 2) == 0) {
                fdat fdatVar26 = fdatVar2;
                boolean zF = hmlVarC.F(fdatVar26);
                fdatVar24 = fdatVar26;
                if (zF) {
                    i24 = 32;
                    fdatVar25 = fdatVar26;
                }
                i5 |= i24;
                fdatVar7 = fdatVar25;
            } else {
                fdatVar24 = fdatVar2;
            }
            i24 = 16;
            fdatVar25 = fdatVar24;
            i5 |= i24;
            fdatVar7 = fdatVar25;
        } else {
            fdatVar7 = fdatVar2;
        }
        if ((i2 & 384) == 0) {
            if ((i4 & 4) == 0) {
                fdatVar8 = fdatVar3;
                int i26 = hmlVarC.F(fdatVar8) ? 256 : 128;
                i5 |= i26;
            } else {
                fdatVar8 = fdatVar3;
            }
            i5 |= i26;
        } else {
            fdatVar8 = fdatVar3;
        }
        if ((i2 & 3072) == 0) {
            int i27 = 1024;
            if ((i4 & 8) == 0) {
                dljuVar = fdauVar;
                if (hmlVarC.F(dljuVar)) {
                    i27 = 2048;
                }
            } else {
                dljuVar = fdauVar;
            }
            i5 |= i27;
        } else {
            dljuVar = fdauVar;
        }
        if ((i2 & 24576) == 0) {
            int i28 = 8192;
            if ((i4 & 16) == 0 && hmlVarC.F(fdatVar4)) {
                i28 = 16384;
            }
            i5 |= i28;
        }
        if ((i2 & 196608) == 0) {
            int i29 = 65536;
            fdau fdauVar11 = fdauVar2;
            if ((i4 & 32) == 0 && hmlVarC.F(fdauVar11)) {
                i29 = 131072;
            }
            i5 |= i29;
            fdauVar4 = fdauVar11;
        } else {
            fdauVar4 = fdauVar2;
        }
        if ((i2 & 1572864) == 0) {
            int i30 = 524288;
            fdaxVar2 = fdaxVar;
            if ((i4 & 64) == 0 && hmlVarC.F(fdaxVar2)) {
                i30 = 1048576;
            }
            i5 |= i30;
        } else {
            fdaxVar2 = fdaxVar;
        }
        if ((i2 & 12582912) == 0) {
            int i31 = 4194304;
            if ((i4 & 128) == 0) {
                fdauVar5 = fdauVar3;
                if (hmlVarC.F(fdauVar5)) {
                    i31 = VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                }
            } else {
                fdauVar5 = fdauVar3;
            }
            i5 |= i31;
        } else {
            fdauVar5 = fdauVar3;
        }
        if ((i2 & 100663296) == 0) {
            int i32 = i4 & 256;
            int i33 = VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING;
            if (i32 == 0) {
                fdatVar9 = fdatVar5;
                if (hmlVarC.F(fdatVar9)) {
                    i33 = VCardConfig.FLAG_APPEND_TYPE_PARAM;
                }
            } else {
                fdatVar9 = fdatVar5;
            }
            i5 |= i33;
        } else {
            fdatVar9 = fdatVar5;
        }
        int i34 = i4 & 512;
        int i35 = 0;
        boolean z4 = i34 == 0;
        if (i34 == 0) {
            i23 = (805306368 & i2) == 0 ? true != hmlVarC.E(z) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912 : 805306368;
            i6 = i4 & 1024;
            if (i6 == 0) {
                i7 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                i7 = i3 | (true != hmlVarC.F(fdapVar) ? 2 : 4);
            } else {
                i7 = i3;
            }
            i8 = i4 & 2048;
            if (i8 != 0) {
                if ((i3 & 48) == 0) {
                    if (i == 0) {
                        i9 = -1;
                    } else {
                        i9 = i - 1;
                        i35 = i;
                    }
                    i7 |= true != hmlVarC.B(i9) ? 16 : 32;
                }
                if ((i3 & 384) == 0) {
                    i10 = i8;
                    i7 |= true != hmlVarC.F(fdatVar6) ? 128 : 256;
                } else {
                    i10 = i8;
                }
                int i36 = i7;
                if ((i5 & 306783379) == 306783378 && (i36 & 147) == 146 && hmlVarC.I()) {
                    hmlVarC.s();
                    fdatVar21 = fdatVar;
                    fdatVar19 = fdatVar4;
                    hmlVar2 = hmlVarC;
                    fdatVar20 = fdatVar7;
                    fdauVar9 = fdauVar4;
                    fdaxVar5 = fdaxVar2;
                    fdatVar23 = fdatVar8;
                    fdauVar10 = fdauVar5;
                    fdatVar22 = fdatVar9;
                    i22 = i35;
                    z3 = z;
                    fdapVar4 = fdapVar;
                } else {
                    i11 = i4 & 256;
                    i12 = i4 & 128;
                    i13 = i4 & 64;
                    i14 = i4 & 32;
                    i15 = i4 & 16;
                    i16 = i4 & 8;
                    i17 = i4 & 4;
                    i18 = i4 & 2;
                    i19 = i4 & 1;
                    hmlVarC.t();
                    if ((i2 & 1) != 0 || hmlVarC.G()) {
                        if (i19 == 0) {
                            i5 &= -15;
                            fdatVar10 = dlka.a;
                        } else {
                            fdatVar10 = fdatVar;
                        }
                        if (i18 != 0) {
                            i5 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                            fdatVar7 = dlkb.a;
                        }
                        if (i17 != 0) {
                            i5 &= -897;
                            fdatVar8 = a;
                        }
                        if (i16 != 0) {
                            dljuVar = new dlju();
                            i5 &= -7169;
                        }
                        if (i15 == 0) {
                            i5 &= -57345;
                            fdatVar11 = dlkc.a;
                        } else {
                            fdatVar11 = fdatVar4;
                        }
                        if (i14 != 0) {
                            i5 &= -458753;
                            fdauVar4 = dlkd.a;
                        }
                        if (i13 == 0) {
                            i5 &= -3670017;
                            fdaxVar3 = dlke.a;
                        } else {
                            fdaxVar3 = fdaxVar2;
                        }
                        if (i12 == 0) {
                            i5 &= -29360129;
                            fdauVar6 = dlkf.a;
                        } else {
                            fdauVar6 = fdauVar5;
                        }
                        if (i11 == 0) {
                            i20 = (-234881025) & i5;
                            fdatVar12 = dlkg.a;
                        } else {
                            i20 = i5;
                            fdatVar12 = fdatVar9;
                        }
                        boolean z5 = z4 & z;
                        if (i6 == 0) {
                            hmlVarC.v(1849434622);
                            hmw hmwVar = (hmw) hmlVarC;
                            Object objS = hmwVar.S();
                            if (objS == hmk.a) {
                                objS = new fdap() { // from class: dljw
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj) {
                                        ((Boolean) obj).booleanValue();
                                        fdat fdatVar27 = dlkk.a;
                                        return fctx.a;
                                    }
                                };
                                hmwVar.af(objS);
                            }
                            fdapVar2 = (fdap) objS;
                            hmwVar.ab();
                        } else {
                            fdapVar2 = fdapVar;
                        }
                        if (i10 == 0) {
                            fdauVar7 = fdauVar6;
                            fdaxVar4 = fdaxVar3;
                            fdatVar13 = fdatVar12;
                            z2 = z5;
                            fdapVar3 = fdapVar2;
                            fdatVar14 = fdatVar11;
                            i21 = 4;
                        } else {
                            fdauVar7 = fdauVar6;
                            fdaxVar4 = fdaxVar3;
                            fdatVar13 = fdatVar12;
                            z2 = z5;
                            fdapVar3 = fdapVar2;
                            fdatVar14 = fdatVar11;
                            i21 = i35;
                        }
                        i5 = i20;
                        fdatVar15 = fdatVar10;
                        fdatVar17 = fdatVar14;
                        fdatVar16 = fdatVar7;
                        fdauVar8 = fdauVar4;
                    } else {
                        hmlVarC.s();
                        if (i19 != 0) {
                            i5 &= -15;
                        }
                        if (i18 != 0) {
                            i5 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                        }
                        if (i17 != 0) {
                            i5 &= -897;
                        }
                        if (i16 != 0) {
                            i5 &= -7169;
                        }
                        if (i15 != 0) {
                            i5 &= -57345;
                        }
                        if (i14 != 0) {
                            i5 &= -458753;
                        }
                        if (i13 != 0) {
                            i5 &= -3670017;
                        }
                        if (i12 != 0) {
                            i5 &= -29360129;
                        }
                        if (i11 != 0) {
                            i5 &= -234881025;
                        }
                        fdatVar15 = fdatVar;
                        fdatVar17 = fdatVar4;
                        z2 = z;
                        fdapVar3 = fdapVar;
                        fdaxVar4 = fdaxVar2;
                        fdauVar7 = fdauVar5;
                        fdatVar13 = fdatVar9;
                        i21 = i35;
                        fdatVar16 = fdatVar7;
                        fdauVar8 = fdauVar4;
                    }
                    hmlVarC.l();
                    Boolean bool = (Boolean) fdatVar15.a(hmlVarC, Integer.valueOf(i5 & 14));
                    boolean zBooleanValue = bool.booleanValue();
                    ((Boolean) fdatVar16.a(hmlVarC, Integer.valueOf((i5 >> 3) & 14))).booleanValue();
                    boolean zB = dtew.b();
                    Object objE = hmlVarC.e(AndroidCompositionLocals_androidKt.b);
                    Boolean boolValueOf = Boolean.valueOf(zB);
                    dtic dticVar = (dtic) fdatVar8.a(objE, boolValueOf);
                    Object objA = dljuVar.a(bool, dticVar, boolValueOf);
                    int i37 = i5 >> 12;
                    Object objA2 = fdatVar17.a(hmlVarC, Integer.valueOf(i37 & 14));
                    int i38 = i21 - 1;
                    if (i21 != 0) {
                        throw null;
                    }
                    if (i38 != 0) {
                        fdatVar18 = fdatVar15;
                        if (i38 == 1) {
                            jyq jyqVar = dtjl.a;
                            long j = dtjk.a;
                            jyq jyqVarY = jyq.y(jyqVar, 0L, dtjk.k, dtjk.ae, null, dtjt.b(dtjk.ad, dtjk.ac), null, dtjk.l, null, 0, 0, dtjk.j, null, null, 0, 16645977);
                            jyq jyqVarY2 = jyq.y(jyqVar, 0L, dtjk.n, dtjk.ah, null, dtjt.b(dtjk.ag, dtjk.af), null, dtjk.o, null, 0, 0, dtjk.m, null, null, 0, 16645977);
                            jyq jyqVarY3 = jyq.y(jyqVar, 0L, dtjk.q, dtjk.ak, null, dtjt.b(dtjk.aj, dtjk.ai), null, dtjk.r, null, 0, 0, dtjk.p, null, null, 0, 16645977);
                            jyq jyqVarY4 = jyq.y(jyqVar, 0L, dtjk.t, dtjk.an, null, dtjt.b(dtjk.am, dtjk.al), null, dtjk.u, null, 0, 0, dtjk.s, null, null, 0, 16645977);
                            jyq jyqVarY5 = jyq.y(jyqVar, 0L, dtjk.w, dtjk.aq, null, dtjt.b(dtjk.ap, dtjk.ao), null, dtjk.x, null, 0, 0, dtjk.v, null, null, 0, 16645977);
                            jyq jyqVarY6 = jyq.y(jyqVar, 0L, dtjk.z, dtjk.at, null, dtjt.b(dtjk.as, dtjk.ar), null, dtjk.A, null, 0, 0, dtjk.y, null, null, 0, 16645977);
                            jyq jyqVarY7 = jyq.y(jyqVar, 0L, dtjk.L, dtjk.aF, null, dtjt.b(dtjk.aE, dtjk.aD), null, dtjk.M, null, 0, 0, dtjk.K, null, null, 0, 16645977);
                            jyq jyqVarY8 = jyq.y(jyqVar, 0L, dtjk.O, dtjk.aI, null, dtjt.b(dtjk.aH, dtjk.aG), null, dtjk.P, null, 0, 0, dtjk.N, null, null, 0, 16645977);
                            jyq jyqVarY9 = jyq.y(jyqVar, 0L, dtjk.R, dtjk.aL, null, dtjt.b(dtjk.aK, dtjk.aJ), null, dtjk.S, null, 0, 0, dtjk.Q, null, null, 0, 16645977);
                            jyq jyqVarY10 = jyq.y(jyqVar, 0L, dtjk.b, dtjk.V, null, dtjt.b(dtjk.U, dtjk.T), null, dtjk.c, null, 0, 0, dtjk.a, null, null, 0, 16645977);
                            jyq jyqVarY11 = jyq.y(jyqVar, 0L, dtjk.e, dtjk.Y, null, dtjt.b(dtjk.X, dtjk.W), null, dtjk.f, null, 0, 0, dtjk.d, null, null, 0, 16645977);
                            jyq jyqVarY12 = jyq.y(jyqVar, 0L, dtjk.h, dtjk.ab, null, dtjt.b(dtjk.aa, dtjk.Z), null, dtjk.i, null, 0, 0, dtjk.g, null, null, 0, 16645977);
                            jyq jyqVarY13 = jyq.y(jyqVar, 0L, dtjk.C, dtjk.aw, null, dtjt.b(dtjk.av, dtjk.au), null, dtjk.D, null, 0, 0, dtjk.B, null, null, 0, 16645977);
                            jyq jyqVarY14 = jyq.y(jyqVar, 0L, dtjk.F, dtjk.az, null, dtjt.b(dtjk.ay, dtjk.ax), null, dtjk.G, null, 0, 0, dtjk.E, null, null, 0, 16645977);
                            jyq jyqVarY15 = jyq.y(jyqVar, 0L, dtjk.I, dtjk.aC, null, dtjt.b(dtjk.aB, dtjk.aA), null, dtjk.J, null, 0, 0, dtjk.H, null, null, 0, 16645977);
                            long j2 = dtjj.a;
                            hcrVar = new hcr(jyqVarY, jyqVarY2, jyqVarY3, jyqVarY4, jyqVarY5, jyqVarY6, jyqVarY7, jyqVarY8, jyqVarY9, jyqVarY10, jyqVarY11, jyqVarY12, jyqVarY13, jyqVarY14, jyqVarY15, jyq.y(jyqVar, 0L, dtjj.k, dtjj.ae, null, dtjt.b(dtjj.ad, dtjj.ac), null, dtjj.l, null, 0, 0, dtjj.j, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.n, dtjj.ah, null, dtjt.b(dtjj.ag, dtjj.af), null, dtjj.o, null, 0, 0, dtjj.m, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.q, dtjj.ak, null, dtjt.b(dtjj.aj, dtjj.ai), null, dtjj.r, null, 0, 0, dtjj.p, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.t, dtjj.an, null, dtjt.b(dtjj.am, dtjj.al), null, dtjj.u, null, 0, 0, dtjj.s, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.w, dtjj.aq, null, dtjt.b(dtjj.ap, dtjj.ao), null, dtjj.x, null, 0, 0, dtjj.v, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.z, dtjj.at, null, dtjt.b(dtjj.as, dtjj.ar), null, dtjj.A, null, 0, 0, dtjj.y, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.L, dtjj.aF, null, dtjt.b(dtjj.aE, dtjj.aD), null, dtjj.M, null, 0, 0, dtjj.K, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.O, dtjj.aI, null, dtjt.b(dtjj.aH, dtjj.aG), null, dtjj.P, null, 0, 0, dtjj.N, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.R, dtjj.aL, null, dtjt.b(dtjj.aK, dtjj.aJ), null, dtjj.S, null, 0, 0, dtjj.Q, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.b, dtjj.V, null, dtjt.b(dtjj.U, dtjj.T), null, dtjj.c, null, 0, 0, dtjj.a, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.e, dtjj.Y, null, dtjt.b(dtjj.X, dtjj.W), null, dtjj.f, null, 0, 0, dtjj.d, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.h, dtjj.ab, null, dtjt.b(dtjj.aa, dtjj.Z), null, dtjj.i, null, 0, 0, dtjj.g, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.C, dtjj.aw, null, dtjt.b(dtjj.av, dtjj.au), null, dtjj.D, null, 0, 0, dtjj.B, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.F, dtjj.az, null, dtjt.b(dtjj.ay, dtjj.ax), null, dtjj.G, null, 0, 0, dtjj.E, null, null, 0, 16645977), jyq.y(jyqVar, 0L, dtjj.I, dtjj.aC, null, dtjt.b(dtjj.aB, dtjj.aA), null, dtjj.J, null, 0, 0, dtjj.H, null, null, 0, 16645977));
                        } else if (i38 == 2) {
                            hcrVar = dtfg.a();
                        } else {
                            if (i38 != 3) {
                                throw new fctg();
                            }
                            hcrVar = dtip.a();
                        }
                    } else {
                        fdatVar18 = fdatVar15;
                        jyq jyqVar2 = dtji.a;
                        jyq jyqVar3 = dtji.d;
                        jyq jyqVar4 = dtji.e;
                        jyq jyqVar5 = dtji.f;
                        jyq jyqVar6 = dtji.g;
                        jyq jyqVar7 = dtji.h;
                        jyq jyqVar8 = dtji.i;
                        jyq jyqVar9 = dtji.m;
                        jyq jyqVar10 = dtji.n;
                        jyq jyqVar11 = dtji.o;
                        jyq jyqVar12 = dtji.a;
                        jyq jyqVar13 = dtji.b;
                        jyq jyqVar14 = dtji.c;
                        jyq jyqVar15 = dtji.j;
                        jyq jyqVar16 = dtji.k;
                        jyq jyqVar17 = dtji.l;
                        jyq jyqVar18 = dtjh.a;
                        jyq jyqVar19 = dtjh.d;
                        jyq jyqVar20 = dtjh.e;
                        jyq jyqVar21 = dtjh.f;
                        jyq jyqVar22 = dtjh.g;
                        jyq jyqVar23 = dtjh.h;
                        jyq jyqVar24 = dtjh.i;
                        jyq jyqVar25 = dtjh.m;
                        jyq jyqVar26 = dtjh.n;
                        jyq jyqVar27 = dtjh.o;
                        jyq jyqVar28 = dtjh.a;
                        jyq jyqVar29 = dtjh.b;
                        jyq jyqVar30 = dtjh.c;
                        jyq jyqVar31 = dtjh.j;
                        jyq jyqVar32 = dtjh.k;
                        jyq jyqVar33 = dtjh.l;
                        jyqVar3.getClass();
                        jyqVar4.getClass();
                        jyqVar5.getClass();
                        jyqVar6.getClass();
                        jyqVar7.getClass();
                        jyqVar8.getClass();
                        jyqVar9.getClass();
                        jyqVar10.getClass();
                        jyqVar11.getClass();
                        jyqVar12.getClass();
                        jyqVar13.getClass();
                        jyqVar14.getClass();
                        jyqVar15.getClass();
                        jyqVar16.getClass();
                        jyqVar17.getClass();
                        jyqVar19.getClass();
                        jyqVar20.getClass();
                        jyqVar21.getClass();
                        jyqVar22.getClass();
                        jyqVar23.getClass();
                        jyqVar24.getClass();
                        jyqVar25.getClass();
                        jyqVar26.getClass();
                        jyqVar27.getClass();
                        jyqVar28.getClass();
                        jyqVar29.getClass();
                        jyqVar30.getClass();
                        jyqVar31.getClass();
                        jyqVar32.getClass();
                        jyqVar33.getClass();
                        hcrVar = new hcr(jyqVar3, jyqVar4, jyqVar5, jyqVar6, jyqVar7, jyqVar8, jyqVar9, jyqVar10, jyqVar11, jyqVar12, jyqVar13, jyqVar14, jyqVar15, jyqVar16, jyqVar17, jyqVar19, jyqVar20, jyqVar21, jyqVar22, jyqVar23, jyqVar24, jyqVar25, jyqVar26, jyqVar27, jyqVar28, jyqVar29, jyqVar30, jyqVar31, jyqVar32, jyqVar33);
                    }
                    Object objA3 = fdauVar8.a(hcrVar, hmlVarC, Integer.valueOf(i37 & 112));
                    int i39 = ((khm) hmlVarC.e(b)).a;
                    if (!khm.b(i39, Integer.MIN_VALUE)) {
                        hcr hcrVar2 = (hcr) objA3;
                        objA3 = new hcr(jyq.y(hcrVar2.a, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.b, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.c, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.d, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.e, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.f, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.g, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.h, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.i, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.j, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.k, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.l, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.m, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.n, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), jyq.y(hcrVar2.o, 0L, 0L, null, null, null, null, 0L, null, 0, i39, 0L, null, null, 0, 16711679), hcrVar2.p, hcrVar2.q, hcrVar2.r, hcrVar2.s, hcrVar2.t, hcrVar2.u, hcrVar2.v, hcrVar2.w, hcrVar2.x, hcrVar2.y, hcrVar2.z, hcrVar2.A, hcrVar2.B, hcrVar2.C, hcrVar2.D);
                    }
                    hcr hcrVar3 = (hcr) objA3;
                    gda gdaVar = (gda) objA;
                    fdat fdatVar27 = fdatVar8;
                    a(gdaVar, (gsa) objA2, hcrVar3, hxe.d(847750370, new dlki(fdaxVar4, zBooleanValue, dticVar, z2, zB, fdauVar7, hcrVar3, fdatVar13, fdatVar6, gdaVar, fdapVar3, fdatVar27), hmlVarC), hmlVarC, 3072);
                    hmlVar2 = hmlVarC;
                    fdatVar19 = fdatVar17;
                    i22 = i21;
                    fdatVar20 = fdatVar16;
                    fdauVar9 = fdauVar8;
                    fdatVar21 = fdatVar18;
                    fdaxVar5 = fdaxVar4;
                    z3 = z2;
                    fdauVar10 = fdauVar7;
                    fdatVar22 = fdatVar13;
                    fdapVar4 = fdapVar3;
                    fdatVar23 = fdatVar27;
                }
                final fdau fdauVar12 = dljuVar;
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dljx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            fdat fdatVar28 = fdatVar21;
                            fdat fdatVar29 = fdatVar20;
                            fdat fdatVar30 = fdatVar23;
                            fdau fdauVar13 = fdauVar12;
                            fdat fdatVar31 = fdatVar19;
                            fdau fdauVar14 = fdauVar9;
                            fdax fdaxVar6 = fdaxVar5;
                            fdau fdauVar15 = fdauVar10;
                            fdat fdatVar32 = fdatVar22;
                            boolean z6 = z3;
                            fdap fdapVar5 = fdapVar4;
                            int i40 = i2;
                            int i41 = i22;
                            int iA = hpy.a(i40 | 1);
                            int iA2 = hpy.a(i3);
                            dlkk.c(fdatVar28, fdatVar29, fdatVar30, fdauVar13, fdatVar31, fdauVar14, fdaxVar6, fdauVar15, fdatVar32, z6, fdapVar5, i41, fdatVar6, (hml) obj, iA, iA2, i4);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i7 |= 48;
            i35 = i;
            if ((i3 & 384) == 0) {
            }
            int i362 = i7;
            if ((i5 & 306783379) == 306783378) {
                i11 = i4 & 256;
                i12 = i4 & 128;
                i13 = i4 & 64;
                i14 = i4 & 32;
                i15 = i4 & 16;
                i16 = i4 & 8;
                i17 = i4 & 4;
                i18 = i4 & 2;
                i19 = i4 & 1;
                hmlVarC.t();
                if ((i2 & 1) != 0) {
                    if (i19 == 0) {
                    }
                    if (i18 != 0) {
                    }
                    if (i17 != 0) {
                    }
                    if (i16 != 0) {
                    }
                    if (i15 == 0) {
                    }
                    if (i14 != 0) {
                    }
                    if (i13 == 0) {
                    }
                    if (i12 == 0) {
                    }
                    if (i11 == 0) {
                    }
                    boolean z52 = z4 & z;
                    if (i6 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    i5 = i20;
                    fdatVar15 = fdatVar10;
                    fdatVar17 = fdatVar14;
                    fdatVar16 = fdatVar7;
                    fdauVar8 = fdauVar4;
                    hmlVarC.l();
                    Boolean bool2 = (Boolean) fdatVar15.a(hmlVarC, Integer.valueOf(i5 & 14));
                    boolean zBooleanValue2 = bool2.booleanValue();
                    ((Boolean) fdatVar16.a(hmlVarC, Integer.valueOf((i5 >> 3) & 14))).booleanValue();
                    boolean zB2 = dtew.b();
                    Object objE2 = hmlVarC.e(AndroidCompositionLocals_androidKt.b);
                    Boolean boolValueOf2 = Boolean.valueOf(zB2);
                    dtic dticVar2 = (dtic) fdatVar8.a(objE2, boolValueOf2);
                    Object objA4 = dljuVar.a(bool2, dticVar2, boolValueOf2);
                    int i372 = i5 >> 12;
                    Object objA22 = fdatVar17.a(hmlVarC, Integer.valueOf(i372 & 14));
                    int i382 = i21 - 1;
                    if (i21 != 0) {
                    }
                }
            }
            final fdau fdauVar122 = dljuVar;
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        i5 |= i23;
        i6 = i4 & 1024;
        if (i6 == 0) {
        }
        i8 = i4 & 2048;
        if (i8 != 0) {
        }
        i35 = i;
        if ((i3 & 384) == 0) {
        }
        int i3622 = i7;
        if ((i5 & 306783379) == 306783378) {
        }
        final fdau fdauVar1222 = dljuVar;
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }
}
