package defpackage;

import androidx.car.app.model.Alert;
import androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import com.android.vcard.VCardConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class exb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final List a(List list, fdae fdaeVar) {
        int iB;
        int iA;
        fdae fdaeVar2;
        if (!((Boolean) fdaeVar.invoke()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ixk ixkVar = (ixk) list.get(i);
            Object objF = ixkVar.f();
            objF.getClass();
            fdn fdnVar = ((fdw) objF).a;
            jyi jyiVarA = fdnVar.a.a();
            if (jyiVarA == null) {
                fdaeVar2 = new fdae() { // from class: fdc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return new kjb(0L);
                    }
                };
            } else {
                jum jumVarD = fdr.d(fdnVar.b, jyiVarA);
                if (jumVarD == null) {
                    fdaeVar2 = new fdae() { // from class: fdd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return new kjb(0L);
                        }
                    };
                } else {
                    final kjd kjdVarB = kje.b(jyiVarA.o(jumVarD.b, jumVarD.c).b());
                    iB = kjdVarB.b();
                    iA = kjdVarB.a();
                    fdaeVar2 = new fdae() { // from class: fde
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return new kjb(kjdVarB.d());
                        }
                    };
                    arrayList.add(new fcti(ixkVar.e(kik.b(iB, iB, iA, iA)), fdaeVar2));
                }
            }
            iB = 0;
            iA = 0;
            arrayList.add(new fcti(ixkVar.e(kik.b(iB, iB, iA, iA)), fdaeVar2));
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v39, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v40, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v60, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final juo juoVar, ics icsVar, jyq jyqVar, fdap fdapVar, int i, boolean z, int i2, int i3, Map map, ijh ijhVar, hml hmlVar, final int i4, final int i5, final int i6) {
        int i7;
        ics icsVar2;
        int i8;
        jyq jyqVar2;
        int i9;
        fdap fdapVar2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        final int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        hml hmlVar2;
        final int i24;
        final ijh ijhVar2;
        final int i25;
        final ics icsVar3;
        final jyq jyqVar3;
        final fdap fdapVar3;
        final boolean z2;
        final Map map2;
        hpx hpxVarL;
        fdap fdapVar4;
        boolean z3;
        int i26;
        int i27;
        jyq jyqVar4;
        int i28;
        fgr fgrVar;
        boolean z4;
        kbi kbiVar;
        int i29;
        hmw hmwVar;
        Object objS;
        final hox hoxVar;
        boolean zD;
        Object objS2;
        jyq jyqVar5;
        int i30;
        boolean zC;
        int i31 = i6 & 1;
        hml hmlVarC = hmlVar.c(-1343466571);
        if (i31 != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i7 = (true != hmlVarC.D(juoVar) ? 2 : 4) | i4;
        } else {
            i7 = i4;
        }
        int i32 = i6 & 2;
        if (i32 != 0) {
            i7 |= 48;
        } else {
            if ((i4 & 48) == 0) {
                icsVar2 = icsVar;
                i7 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i8 = i6 & 4;
            if (i8 == 0) {
                i7 |= 384;
            } else {
                if ((i4 & 384) == 0) {
                    jyqVar2 = jyqVar;
                    i7 |= true != hmlVarC.D(jyqVar2) ? 128 : 256;
                }
                i9 = i6 & 8;
                if (i9 != 0) {
                    i7 |= 3072;
                } else {
                    if ((i4 & 3072) == 0) {
                        fdapVar2 = fdapVar;
                        i7 |= true != hmlVarC.F(fdapVar2) ? 1024 : 2048;
                    }
                    i10 = i6 & 16;
                    if (i10 == 0) {
                        i7 |= 24576;
                        i11 = i;
                    } else if ((i4 & 24576) == 0) {
                        i11 = i;
                        i7 |= true != hmlVarC.B(i11) ? 8192 : 16384;
                    } else {
                        i11 = i;
                    }
                    i12 = i6 & 32;
                    boolean z5 = i12 != 0;
                    if (i12 == 0) {
                        i7 |= 196608;
                    } else {
                        if ((i4 & 196608) == 0) {
                            i13 = 0;
                            i7 |= true != hmlVarC.E(z) ? 65536 : 131072;
                        }
                        i14 = i6 & 64;
                        if (i14 != 0) {
                            i7 |= 1572864;
                            i15 = i2;
                            i16 = i14;
                        } else if ((1572864 & i4) == 0) {
                            i15 = i2;
                            i16 = i14;
                            i7 |= true != hmlVarC.B(i15) ? 524288 : 1048576;
                        } else {
                            i15 = i2;
                            i16 = i14;
                        }
                        i17 = i6 & 128;
                        int i33 = i17 != 0 ? i13 : 1;
                        if (i17 != 0) {
                            i7 |= 12582912;
                        } else if ((i4 & 12582912) == 0) {
                            i7 |= true != hmlVarC.B(i3) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                        }
                        i18 = i6 & 256;
                        if (i18 != 0) {
                            i7 |= 100663296;
                        } else {
                            if ((100663296 & i4) == 0) {
                                i19 = i18;
                                i7 |= true != hmlVarC.F(map) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                            }
                            i20 = i6 & 512;
                            if (i20 != 0) {
                                if ((805306368 & i4) == 0) {
                                    i21 = i20;
                                    i7 |= true != hmlVarC.F(ijhVar) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                                }
                                if ((i6 & 1024) != 0) {
                                    i22 = i5 | 6;
                                } else if ((i5 & 6) == 0) {
                                    i22 = i5 | (true != ((i5 & 8) == 0 ? hmlVarC.D(null) : hmlVarC.F(null)) ? 2 : 4);
                                } else {
                                    i22 = i5;
                                }
                                i23 = i22;
                                if (hmlVarC.J(((306783379 & i7) == 306783378 && (i23 & 3) == 2) ? i13 : 1, i7 & 1)) {
                                    int i34 = i7 >> 3;
                                    int i35 = i7 & 14;
                                    ics icsVar4 = i32 != 0 ? ics.e : icsVar2;
                                    jyq jyqVar6 = i8 != 0 ? jyq.a : jyqVar2;
                                    int i36 = i7;
                                    fdap fdapVar5 = i9 != 0 ? null : fdapVar2;
                                    if (i10 != 0) {
                                        i11 = 1;
                                    }
                                    boolean z6 = (!z5) | z;
                                    if (i16 != 0) {
                                        i15 = Alert.DURATION_SHOW_INDEFINITELY;
                                    }
                                    int i37 = i15;
                                    int i38 = i11;
                                    int i39 = (i33 ^ 1) | i3;
                                    Map map3 = i19 != 0 ? fcvp.a : map;
                                    ijh ijhVar3 = i21 != 0 ? null : ijhVar;
                                    ezo.a(i39, i37);
                                    final flr flrVar = (flr) hmlVarC.e(fly.a);
                                    if (flrVar != null) {
                                        hmlVarC.v(1588279157);
                                        z3 = z6;
                                        i26 = i37;
                                        long j = ((fnp) hmlVarC.e(fnr.a)).b;
                                        fdapVar4 = fdapVar5;
                                        Object[] objArr = new Object[1];
                                        objArr[i13] = flrVar;
                                        hyr hyrVarF = f(flrVar);
                                        boolean zF = hmlVarC.F(flrVar);
                                        i27 = i38;
                                        hmw hmwVar2 = (hmw) hmlVarC;
                                        jyqVar4 = jyqVar6;
                                        Object objS3 = hmwVar2.S();
                                        if (zF) {
                                            i28 = i36;
                                        } else {
                                            i28 = i36;
                                            if (objS3 == hmk.a) {
                                            }
                                            long jLongValue = ((Number) hxy.b(objArr, hyrVarF, (fdae) objS3, hmlVarC, i13)).longValue();
                                            zC = hmlVarC.C(jLongValue) | hmlVarC.D(flrVar) | hmlVarC.C(j);
                                            Object objS4 = hmwVar2.S();
                                            if (zC) {
                                                Object obj = objS4;
                                                if (objS4 == hmk.a) {
                                                    Object fgrVar2 = new fgr(jLongValue, flrVar, j);
                                                    hmwVar2.af(fgrVar2);
                                                    obj = fgrVar2;
                                                }
                                                hmwVar2.ab();
                                                fgrVar = (fgr) obj;
                                            }
                                        }
                                        objS3 = new fdae() { // from class: exa
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdae
                                            public final Object invoke() {
                                                return Long.valueOf(flrVar.a());
                                            }
                                        };
                                        hmwVar2.af(objS3);
                                        long jLongValue2 = ((Number) hxy.b(objArr, hyrVarF, (fdae) objS3, hmlVarC, i13)).longValue();
                                        zC = hmlVarC.C(jLongValue2) | hmlVarC.D(flrVar) | hmlVarC.C(j);
                                        Object objS42 = hmwVar2.S();
                                        if (zC) {
                                        }
                                    } else {
                                        fdapVar4 = fdapVar5;
                                        z3 = z6;
                                        i26 = i37;
                                        i27 = i38;
                                        jyqVar4 = jyqVar6;
                                        i28 = i36;
                                        hmlVarC.v(1588770321);
                                        ((hmw) hmlVarC).ab();
                                        fgrVar = null;
                                    }
                                    int length = juoVar.b.length();
                                    List list = juoVar.a;
                                    if (list != null) {
                                        int size = list.size();
                                        for (int i40 = 0; i40 < size; i40++) {
                                            jum jumVar = (jum) list.get(i40);
                                            if ((jumVar.a instanceof jya) && fdbq.f("androidx.compose.foundation.text.inlineContent", jumVar.d)) {
                                                if (jur.b(0, length, jumVar.b, jumVar.c)) {
                                                    z4 = true;
                                                    break;
                                                }
                                            }
                                        }
                                        z4 = false;
                                        boolean zA = fhc.a(juoVar);
                                        kbiVar = (kbi) hmlVarC.e(jmh.g);
                                        if (!z4 || zA) {
                                            i29 = i27;
                                            jyq jyqVar7 = jyqVar4;
                                            hmlVarC.v(1590029975);
                                            hmwVar = (hmw) hmlVarC;
                                            objS = hmwVar.S();
                                            if (i35 != 4 || objS == hmk.a) {
                                                objS = new hpl(juoVar, hsi.a);
                                                hmwVar.af(objS);
                                            }
                                            hoxVar = (hox) objS;
                                            juo juoVar2 = (juo) hoxVar.a();
                                            zD = hmlVarC.D(hoxVar);
                                            objS2 = hmwVar.S();
                                            if (!zD || objS2 == hmk.a) {
                                                objS2 = new fdap() { // from class: ewl
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdap
                                                    public final Object invoke(Object obj2) {
                                                        fha fhaVar = (fha) obj2;
                                                        hoxVar.b(fhaVar.c ? fhaVar.b : fhaVar.a);
                                                        return fctx.a;
                                                    }
                                                };
                                                hmwVar.af(objS2);
                                            }
                                            int i41 = i28 << 6;
                                            hmlVar2 = hmlVarC;
                                            int i42 = i26;
                                            boolean z7 = z4;
                                            e(icsVar4, juoVar2, fdapVar4, z7, map3, jyqVar7, i29, z3, i42, i39, kbiVar, fgrVar, ijhVar3, (fdap) objS2, hmlVar2, (i34 & 910) | ((i28 >> 12) & 57344) | (458752 & (i28 << 9)) | (3670016 & i41) | (29360128 & i41) | (234881024 & i41) | (1879048192 & i41), ((i28 >> 21) & 896) | ((i23 << 12) & 57344));
                                            jyqVar5 = jyqVar7;
                                            i26 = i42;
                                            i30 = i39;
                                            hmwVar.ab();
                                        } else {
                                            hmlVarC.v(1589017081);
                                            jyq jyqVar8 = jyqVar4;
                                            exf.b(juoVar, jyqVar8, kbiVar, null, hmlVarC, (i34 & 112) | i35 | 3072);
                                            i29 = i27;
                                            ics icsVarG = g(icsVar4, juoVar, jyqVar8, fdapVar4, i29, z3, i26, i39, kbiVar, null, null, fgrVar, ijhVar3, null);
                                            ezk ezkVar = ezk.a;
                                            int iA = ewk.a(hmg.b(hmlVarC));
                                            ics icsVarB = icj.b(hmlVarC, icsVarG);
                                            hmw hmwVar3 = (hmw) hmlVarC;
                                            hxi hxiVarAk = hmwVar3.ak();
                                            fdae fdaeVar = jbb.a;
                                            hmlVarC.x();
                                            if (hmwVar3.z) {
                                                hmlVarC.j(fdaeVar);
                                            } else {
                                                hmlVarC.z();
                                            }
                                            hsk.b(hmlVarC, ezkVar, jbb.e);
                                            hsk.b(hmlVarC, hxiVarAk, jbb.d);
                                            hsk.b(hmlVarC, icsVarB, jbb.c);
                                            fdat fdatVar = jbb.f;
                                            if (hmwVar3.z || !fdbq.f(hmwVar3.S(), Integer.valueOf(iA))) {
                                                Object objValueOf = Integer.valueOf(iA);
                                                hmwVar3.af(objValueOf);
                                                hmlVarC.h(objValueOf, fdatVar);
                                            }
                                            hmlVarC.n();
                                            hmwVar3.ab();
                                            i30 = i39;
                                            hmlVar2 = hmlVarC;
                                            jyqVar5 = jyqVar8;
                                        }
                                        jyqVar3 = jyqVar5;
                                        i25 = i29;
                                        i24 = i30;
                                        ijhVar2 = ijhVar3;
                                        icsVar3 = icsVar4;
                                        fdapVar3 = fdapVar4;
                                        i15 = i26;
                                        map2 = map3;
                                        z2 = z3;
                                    } else {
                                        z4 = false;
                                        boolean zA2 = fhc.a(juoVar);
                                        kbiVar = (kbi) hmlVarC.e(jmh.g);
                                        if (z4) {
                                            i29 = i27;
                                            jyq jyqVar72 = jyqVar4;
                                            hmlVarC.v(1590029975);
                                            hmwVar = (hmw) hmlVarC;
                                            objS = hmwVar.S();
                                            if (i35 != 4) {
                                                objS = new hpl(juoVar, hsi.a);
                                                hmwVar.af(objS);
                                                hoxVar = (hox) objS;
                                                juo juoVar22 = (juo) hoxVar.a();
                                                zD = hmlVarC.D(hoxVar);
                                                objS2 = hmwVar.S();
                                                if (!zD) {
                                                    objS2 = new fdap() { // from class: ewl
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.fdap
                                                        public final Object invoke(Object obj2) {
                                                            fha fhaVar = (fha) obj2;
                                                            hoxVar.b(fhaVar.c ? fhaVar.b : fhaVar.a);
                                                            return fctx.a;
                                                        }
                                                    };
                                                    hmwVar.af(objS2);
                                                    int i412 = i28 << 6;
                                                    hmlVar2 = hmlVarC;
                                                    int i422 = i26;
                                                    boolean z72 = z4;
                                                    e(icsVar4, juoVar22, fdapVar4, z72, map3, jyqVar72, i29, z3, i422, i39, kbiVar, fgrVar, ijhVar3, (fdap) objS2, hmlVar2, (i34 & 910) | ((i28 >> 12) & 57344) | (458752 & (i28 << 9)) | (3670016 & i412) | (29360128 & i412) | (234881024 & i412) | (1879048192 & i412), ((i28 >> 21) & 896) | ((i23 << 12) & 57344));
                                                    jyqVar5 = jyqVar72;
                                                    i26 = i422;
                                                    i30 = i39;
                                                    hmwVar.ab();
                                                    jyqVar3 = jyqVar5;
                                                    i25 = i29;
                                                    i24 = i30;
                                                    ijhVar2 = ijhVar3;
                                                    icsVar3 = icsVar4;
                                                    fdapVar3 = fdapVar4;
                                                    i15 = i26;
                                                    map2 = map3;
                                                    z2 = z3;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    hmlVar2 = hmlVarC;
                                    hmlVar2.s();
                                    i24 = i3;
                                    ijhVar2 = ijhVar;
                                    i25 = i11;
                                    icsVar3 = icsVar2;
                                    jyqVar3 = jyqVar2;
                                    fdapVar3 = fdapVar2;
                                    z2 = z;
                                    map2 = map;
                                }
                                hpxVarL = hmlVar2.L();
                                if (hpxVarL != null) {
                                    hpxVarL.d = new fdat() { // from class: ewm
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdat
                                        public final Object a(Object obj2, Object obj3) {
                                            hml hmlVar3 = (hml) obj2;
                                            ((Integer) obj3).intValue();
                                            juo juoVar3 = juoVar;
                                            ics icsVar5 = icsVar3;
                                            jyq jyqVar9 = jyqVar3;
                                            fdap fdapVar6 = fdapVar3;
                                            int i43 = i25;
                                            boolean z8 = z2;
                                            int i44 = i15;
                                            int i45 = i24;
                                            Map map4 = map2;
                                            int i46 = i4;
                                            exb.b(juoVar3, icsVar5, jyqVar9, fdapVar6, i43, z8, i44, i45, map4, ijhVar2, hmlVar3, hpy.a(i46 | 1), hpy.a(i5), i6);
                                            return fctx.a;
                                        }
                                    };
                                    return;
                                }
                                return;
                            }
                            i7 |= 805306368;
                            i21 = i20;
                            if ((i6 & 1024) != 0) {
                            }
                            i23 = i22;
                            if (hmlVarC.J(((306783379 & i7) == 306783378 && (i23 & 3) == 2) ? i13 : 1, i7 & 1)) {
                            }
                            hpxVarL = hmlVar2.L();
                            if (hpxVarL != null) {
                            }
                        }
                        i19 = i18;
                        i20 = i6 & 512;
                        if (i20 != 0) {
                        }
                        i21 = i20;
                        if ((i6 & 1024) != 0) {
                        }
                        i23 = i22;
                        if (hmlVarC.J(((306783379 & i7) == 306783378 && (i23 & 3) == 2) ? i13 : 1, i7 & 1)) {
                        }
                        hpxVarL = hmlVar2.L();
                        if (hpxVarL != null) {
                        }
                    }
                    i13 = 0;
                    i14 = i6 & 64;
                    if (i14 != 0) {
                    }
                    i17 = i6 & 128;
                    if (i17 != 0) {
                    }
                    if (i17 != 0) {
                    }
                    i18 = i6 & 256;
                    if (i18 != 0) {
                    }
                    i19 = i18;
                    i20 = i6 & 512;
                    if (i20 != 0) {
                    }
                    i21 = i20;
                    if ((i6 & 1024) != 0) {
                    }
                    i23 = i22;
                    if (hmlVarC.J(((306783379 & i7) == 306783378 && (i23 & 3) == 2) ? i13 : 1, i7 & 1)) {
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL != null) {
                    }
                }
                fdapVar2 = fdapVar;
                i10 = i6 & 16;
                if (i10 == 0) {
                }
                i12 = i6 & 32;
                if (i12 != 0) {
                }
                if (i12 == 0) {
                }
                i13 = 0;
                i14 = i6 & 64;
                if (i14 != 0) {
                }
                i17 = i6 & 128;
                if (i17 != 0) {
                }
                if (i17 != 0) {
                }
                i18 = i6 & 256;
                if (i18 != 0) {
                }
                i19 = i18;
                i20 = i6 & 512;
                if (i20 != 0) {
                }
                i21 = i20;
                if ((i6 & 1024) != 0) {
                }
                i23 = i22;
                if (hmlVarC.J(((306783379 & i7) == 306783378 && (i23 & 3) == 2) ? i13 : 1, i7 & 1)) {
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                }
            }
            jyqVar2 = jyqVar;
            i9 = i6 & 8;
            if (i9 != 0) {
            }
            fdapVar2 = fdapVar;
            i10 = i6 & 16;
            if (i10 == 0) {
            }
            i12 = i6 & 32;
            if (i12 != 0) {
            }
            if (i12 == 0) {
            }
            i13 = 0;
            i14 = i6 & 64;
            if (i14 != 0) {
            }
            i17 = i6 & 128;
            if (i17 != 0) {
            }
            if (i17 != 0) {
            }
            i18 = i6 & 256;
            if (i18 != 0) {
            }
            i19 = i18;
            i20 = i6 & 512;
            if (i20 != 0) {
            }
            i21 = i20;
            if ((i6 & 1024) != 0) {
            }
            i23 = i22;
            if (hmlVarC.J(((306783379 & i7) == 306783378 && (i23 & 3) == 2) ? i13 : 1, i7 & 1)) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        jyqVar2 = jyqVar;
        i9 = i6 & 8;
        if (i9 != 0) {
        }
        fdapVar2 = fdapVar;
        i10 = i6 & 16;
        if (i10 == 0) {
        }
        i12 = i6 & 32;
        if (i12 != 0) {
        }
        if (i12 == 0) {
        }
        i13 = 0;
        i14 = i6 & 64;
        if (i14 != 0) {
        }
        i17 = i6 & 128;
        if (i17 != 0) {
        }
        if (i17 != 0) {
        }
        i18 = i6 & 256;
        if (i18 != 0) {
        }
        i19 = i18;
        i20 = i6 & 512;
        if (i20 != 0) {
        }
        i21 = i20;
        if ((i6 & 1024) != 0) {
        }
        i23 = i22;
        if (hmlVarC.J(((306783379 & i7) == 306783378 && (i23 & 3) == 2) ? i13 : 1, i7 & 1)) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v33, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v34, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v71, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final String str, ics icsVar, jyq jyqVar, fdap fdapVar, int i, boolean z, int i2, int i3, ijh ijhVar, hml hmlVar, final int i4, final int i5) {
        int i6;
        ics icsVar2;
        int i7;
        jyq jyqVar2;
        int i8;
        fdap fdapVar2;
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
        final boolean z2;
        final int i19;
        hml hmlVar2;
        final ics icsVar3;
        final jyq jyqVar3;
        final fdap fdapVar3;
        final ijh ijhVar2;
        final int i20;
        final int i21;
        hpx hpxVarL;
        int i22;
        int i23;
        fgr fgrVar;
        jyq jyqVar4;
        ics icsVar4;
        ics icsVarG;
        int i24 = i5 & 1;
        hml hmlVarC = hmlVar.c(-1040751001);
        if (i24 != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (true != hmlVarC.D(str) ? 2 : 4) | i4;
        } else {
            i6 = i4;
        }
        int i25 = i5 & 2;
        if (i25 != 0) {
            i6 |= 48;
        } else {
            if ((i4 & 48) == 0) {
                icsVar2 = icsVar;
                i6 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i7 = i5 & 4;
            if (i7 == 0) {
                i6 |= 384;
            } else {
                if ((i4 & 384) == 0) {
                    jyqVar2 = jyqVar;
                    i6 |= true != hmlVarC.D(jyqVar2) ? 128 : 256;
                }
                i8 = i5 & 8;
                if (i8 != 0) {
                    i6 |= 3072;
                } else {
                    if ((i4 & 3072) == 0) {
                        fdapVar2 = fdapVar;
                        i6 |= true != hmlVarC.F(fdapVar2) ? 1024 : 2048;
                    }
                    i9 = i5 & 16;
                    if (i9 == 0) {
                        i6 |= 24576;
                        i10 = i;
                    } else if ((i4 & 24576) == 0) {
                        i10 = i;
                        i6 |= true != hmlVarC.B(i10) ? 8192 : 16384;
                    } else {
                        i10 = i;
                    }
                    i11 = i5 & 32;
                    boolean z3 = i11 != 0;
                    if (i11 == 0) {
                        i6 |= 196608;
                    } else {
                        if ((i4 & 196608) == 0) {
                            i12 = 0;
                            i6 |= true != hmlVarC.E(z) ? 65536 : 131072;
                        }
                        i13 = i5 & 64;
                        if (i13 != 0) {
                            i6 |= 1572864;
                            i14 = i2;
                            i15 = i13;
                        } else if ((1572864 & i4) == 0) {
                            i14 = i2;
                            i15 = i13;
                            i6 |= true != hmlVarC.B(i14) ? 524288 : 1048576;
                        } else {
                            i14 = i2;
                            i15 = i13;
                        }
                        i16 = i5 & 128;
                        int i26 = i16 != 0 ? i12 : 1;
                        if (i16 != 0) {
                            i6 |= 12582912;
                        } else if ((i4 & 12582912) == 0) {
                            i6 |= true != hmlVarC.B(i3) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                        }
                        i17 = i5 & 256;
                        if (i17 == 0) {
                            if ((100663296 & i4) == 0) {
                                i18 = i17;
                                i6 |= true != hmlVarC.F(ijhVar) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                            }
                            if ((i5 & 512) == 0) {
                                i6 |= 805306368;
                            } else if ((i4 & 805306368) == 0) {
                                i6 |= true != ((1073741824 & i4) == 0 ? hmlVarC.D(null) : hmlVarC.F(null)) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                            }
                            if (hmlVarC.J((306783379 & i6) == 306783378 ? 1 : i12, i6 & 1)) {
                                hmlVarC.s();
                                z2 = z;
                                i19 = i3;
                                hmlVar2 = hmlVarC;
                                icsVar3 = icsVar2;
                                jyqVar3 = jyqVar2;
                                fdapVar3 = fdapVar2;
                                ijhVar2 = ijhVar;
                                i20 = i14;
                                i21 = i10;
                            } else {
                                if (i25 != 0) {
                                    icsVar2 = ics.e;
                                }
                                if (i7 != 0) {
                                    jyqVar2 = jyq.a;
                                }
                                fdap fdapVar4 = i8 != 0 ? null : fdapVar2;
                                int i27 = i9 != 0 ? 1 : i10;
                                boolean z4 = (!z3) | z;
                                if (i15 != 0) {
                                    i14 = Integer.MAX_VALUE;
                                }
                                int i28 = (i26 ^ 1) | i3;
                                ijh ijhVar3 = i18 != 0 ? null : ijhVar;
                                ezo.a(i28, i14);
                                final flr flrVar = (flr) hmlVarC.e(fly.a);
                                if (flrVar != null) {
                                    hmlVarC.v(356433987);
                                    long j = ((fnp) hmlVarC.e(fnr.a)).b;
                                    Object[] objArr = new Object[1];
                                    objArr[i12] = flrVar;
                                    hyr hyrVarF = f(flrVar);
                                    boolean zF = hmlVarC.F(flrVar);
                                    hmw hmwVar = (hmw) hmlVarC;
                                    i22 = i28;
                                    Object objS = hmwVar.S();
                                    if (zF || objS == hmk.a) {
                                        objS = new fdae() { // from class: ewv
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdae
                                            public final Object invoke() {
                                                return Long.valueOf(flrVar.a());
                                            }
                                        };
                                        hmwVar.af(objS);
                                    }
                                    i23 = i14;
                                    long jLongValue = ((Number) hxy.b(objArr, hyrVarF, (fdae) objS, hmlVarC, i12)).longValue();
                                    boolean zC = hmlVarC.C(jLongValue) | hmlVarC.D(flrVar) | hmlVarC.C(j);
                                    Object objS2 = hmwVar.S();
                                    if (!zC) {
                                        Object obj = objS2;
                                        if (objS2 == hmk.a) {
                                            Object fgrVar2 = new fgr(jLongValue, flrVar, j);
                                            hmwVar.af(fgrVar2);
                                            obj = fgrVar2;
                                        }
                                        hmwVar.ab();
                                        fgrVar = (fgr) obj;
                                    }
                                } else {
                                    i22 = i28;
                                    i23 = i14;
                                    hmlVarC.v(356925151);
                                    ((hmw) hmlVarC).ab();
                                    fgrVar = null;
                                }
                                hng hngVar = jmh.g;
                                kbi kbiVar = (kbi) hmlVarC.e(hngVar);
                                exf.a(str, jyqVar2, kbiVar, hmlVarC, ((i6 >> 3) & 112) | (i6 & 14));
                                if (fgrVar == null && fdapVar4 == null) {
                                    hmlVarC.v(357885748);
                                    ((hmw) hmlVarC).ab();
                                    jyq jyqVar5 = jyqVar2;
                                    jyqVar4 = jyqVar5;
                                    icsVarG = icsVar2.a(new TextStringSimpleElement(str, jyqVar5, kbiVar, i27, z4, i23, i22, ijhVar3));
                                    icsVar4 = icsVar2;
                                } else {
                                    jyqVar4 = jyqVar2;
                                    hmlVarC.v(357242994);
                                    icsVar4 = icsVar2;
                                    icsVarG = g(icsVar4, new juo(str), jyqVar4, fdapVar4, i27, z4, i23, i22, (kbi) hmlVarC.e(hngVar), null, null, fgrVar, ijhVar3, null);
                                    ((hmw) hmlVarC).ab();
                                }
                                ezk ezkVar = ezk.a;
                                int iA = ewk.a(hmg.b(hmlVarC));
                                ics icsVarB = icj.b(hmlVarC, icsVarG);
                                hmw hmwVar2 = (hmw) hmlVarC;
                                hxi hxiVarAk = hmwVar2.ak();
                                fdae fdaeVar = jbb.a;
                                hmlVarC.x();
                                if (hmwVar2.z) {
                                    hmlVarC.j(fdaeVar);
                                } else {
                                    hmlVarC.z();
                                }
                                hsk.b(hmlVarC, ezkVar, jbb.e);
                                hsk.b(hmlVarC, hxiVarAk, jbb.d);
                                hsk.b(hmlVarC, icsVarB, jbb.c);
                                fdat fdatVar = jbb.f;
                                if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(iA))) {
                                    Object objValueOf = Integer.valueOf(iA);
                                    hmwVar2.af(objValueOf);
                                    hmlVarC.h(objValueOf, fdatVar);
                                }
                                hmlVarC.n();
                                hmlVar2 = hmlVarC;
                                icsVar3 = icsVar4;
                                jyqVar3 = jyqVar4;
                                fdapVar3 = fdapVar4;
                                i21 = i27;
                                z2 = z4;
                                i20 = i23;
                                i19 = i22;
                                ijhVar2 = ijhVar3;
                            }
                            hpxVarL = hmlVar2.L();
                            if (hpxVarL == null) {
                                hpxVarL.d = new fdat() { // from class: eww
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdat
                                    public final Object a(Object obj2, Object obj3) {
                                        ((Integer) obj3).intValue();
                                        String str2 = str;
                                        ics icsVar5 = icsVar3;
                                        jyq jyqVar6 = jyqVar3;
                                        fdap fdapVar5 = fdapVar3;
                                        int i29 = i21;
                                        boolean z5 = z2;
                                        int i30 = i20;
                                        int i31 = i19;
                                        exb.c(str2, icsVar5, jyqVar6, fdapVar5, i29, z5, i30, i31, ijhVar2, (hml) obj2, hpy.a(i4 | 1), i5);
                                        return fctx.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i6 |= 100663296;
                        i18 = i17;
                        if ((i5 & 512) == 0) {
                        }
                        if (hmlVarC.J((306783379 & i6) == 306783378 ? 1 : i12, i6 & 1)) {
                        }
                        hpxVarL = hmlVar2.L();
                        if (hpxVarL == null) {
                        }
                    }
                    i12 = 0;
                    i13 = i5 & 64;
                    if (i13 != 0) {
                    }
                    i16 = i5 & 128;
                    if (i16 != 0) {
                    }
                    if (i16 != 0) {
                    }
                    i17 = i5 & 256;
                    if (i17 == 0) {
                    }
                    i18 = i17;
                    if ((i5 & 512) == 0) {
                    }
                    if (hmlVarC.J((306783379 & i6) == 306783378 ? 1 : i12, i6 & 1)) {
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL == null) {
                    }
                }
                fdapVar2 = fdapVar;
                i9 = i5 & 16;
                if (i9 == 0) {
                }
                i11 = i5 & 32;
                if (i11 != 0) {
                }
                if (i11 == 0) {
                }
                i12 = 0;
                i13 = i5 & 64;
                if (i13 != 0) {
                }
                i16 = i5 & 128;
                if (i16 != 0) {
                }
                if (i16 != 0) {
                }
                i17 = i5 & 256;
                if (i17 == 0) {
                }
                i18 = i17;
                if ((i5 & 512) == 0) {
                }
                if (hmlVarC.J((306783379 & i6) == 306783378 ? 1 : i12, i6 & 1)) {
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                }
            }
            jyqVar2 = jyqVar;
            i8 = i5 & 8;
            if (i8 != 0) {
            }
            fdapVar2 = fdapVar;
            i9 = i5 & 16;
            if (i9 == 0) {
            }
            i11 = i5 & 32;
            if (i11 != 0) {
            }
            if (i11 == 0) {
            }
            i12 = 0;
            i13 = i5 & 64;
            if (i13 != 0) {
            }
            i16 = i5 & 128;
            if (i16 != 0) {
            }
            if (i16 != 0) {
            }
            i17 = i5 & 256;
            if (i17 == 0) {
            }
            i18 = i17;
            if ((i5 & 512) == 0) {
            }
            if (hmlVarC.J((306783379 & i6) == 306783378 ? 1 : i12, i6 & 1)) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i7 = i5 & 4;
        if (i7 == 0) {
        }
        jyqVar2 = jyqVar;
        i8 = i5 & 8;
        if (i8 != 0) {
        }
        fdapVar2 = fdapVar;
        i9 = i5 & 16;
        if (i9 == 0) {
        }
        i11 = i5 & 32;
        if (i11 != 0) {
        }
        if (i11 == 0) {
        }
        i12 = 0;
        i13 = i5 & 64;
        if (i13 != 0) {
        }
        i16 = i5 & 128;
        if (i16 != 0) {
        }
        if (i16 != 0) {
        }
        i17 = i5 & 256;
        if (i17 == 0) {
        }
        i18 = i17;
        if ((i5 & 512) == 0) {
        }
        if (hmlVarC.J((306783379 & i6) == 306783378 ? 1 : i12, i6 & 1)) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    public static final /* synthetic */ void d(final String str, final ics icsVar, final jyq jyqVar, final fdap fdapVar, final int i, final boolean z, final int i2, final int i3, final ijh ijhVar, hml hmlVar, final int i4) {
        String str2;
        int i5;
        hml hmlVar2;
        int i6 = i4 & 6;
        hml hmlVarC = hmlVar.c(-1186827822);
        if (i6 == 0) {
            str2 = str;
            i5 = (true != hmlVarC.D(str2) ? 2 : 4) | i4;
        } else {
            str2 = str;
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i4 & 384) == 0) {
            i5 |= true != hmlVarC.D(jyqVar) ? 128 : 256;
        }
        if ((i4 & 3072) == 0) {
            i5 |= true != hmlVarC.F(fdapVar) ? 1024 : 2048;
        }
        if ((i4 & 24576) == 0) {
            i5 |= true != hmlVarC.B(i) ? 8192 : 16384;
        }
        if ((196608 & i4) == 0) {
            i5 |= true != hmlVarC.E(z) ? 65536 : 131072;
        }
        if ((1572864 & i4) == 0) {
            i5 |= true != hmlVarC.B(i2) ? 524288 : 1048576;
        }
        if ((12582912 & i4) == 0) {
            i5 |= true != hmlVarC.B(i3) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i4) == 0) {
            i5 |= true != hmlVarC.F(ijhVar) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if (hmlVarC.J((38347923 & i5) != 38347922, i5 & 1)) {
            hmlVar2 = hmlVarC;
            c(str2, icsVar, jyqVar, fdapVar, i, z, i2, i3, ijhVar, hmlVar2, i5 & 268435454, 512);
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: ewx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    String str3 = str;
                    ics icsVar2 = icsVar;
                    jyq jyqVar2 = jyqVar;
                    fdap fdapVar2 = fdapVar;
                    int i7 = i;
                    boolean z2 = z;
                    int i8 = i2;
                    int i9 = i3;
                    exb.d(str3, icsVar2, jyqVar2, fdapVar2, i7, z2, i8, i9, ijhVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final ics icsVar, final juo juoVar, final fdap fdapVar, final boolean z, final Map map, final jyq jyqVar, final int i, final boolean z2, final int i2, final int i3, final kbi kbiVar, final fgr fgrVar, final ijh ijhVar, final fdap fdapVar2, hml hmlVar, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        final fdr fdrVar;
        fdae fdaeVar;
        fcti fctiVar;
        fdap fdapVar3;
        final hox hoxVar;
        fdap fdapVar4;
        Object fduVar;
        Map map2 = map;
        int i11 = i4 & 6;
        hml hmlVarC = hmlVar.c(-2118572703);
        if (i11 == 0) {
            i6 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= true != hmlVarC.D(juoVar) ? 16 : 32;
        }
        if ((i4 & 384) == 0) {
            i6 |= true != hmlVarC.F(fdapVar) ? 128 : 256;
        }
        if ((i4 & 3072) == 0) {
            i6 |= true != hmlVarC.E(z) ? 1024 : 2048;
        }
        if ((i4 & 24576) == 0) {
            i6 |= true != hmlVarC.F(map2) ? 8192 : 16384;
        }
        if ((196608 & i4) == 0) {
            i6 |= true != hmlVarC.D(jyqVar) ? 65536 : 131072;
        }
        if ((1572864 & i4) == 0) {
            i6 |= true != hmlVarC.B(i) ? 524288 : 1048576;
        }
        if ((12582912 & i4) == 0) {
            i6 |= true != hmlVarC.E(z2) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i4) == 0) {
            i7 = i2;
            i6 |= true != hmlVarC.B(i7) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        } else {
            i7 = i2;
        }
        if ((805306368 & i4) == 0) {
            i8 = i3;
            i6 |= true != hmlVarC.B(i8) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        } else {
            i8 = i3;
        }
        int i12 = i6;
        if ((i5 & 6) == 0) {
            i9 = (true != hmlVarC.F(kbiVar) ? 2 : 4) | i5;
        } else {
            i9 = i5;
        }
        if ((i5 & 48) == 0) {
            i9 |= true != hmlVarC.F(fgrVar) ? 16 : 32;
        }
        if ((i5 & 384) == 0) {
            i9 |= true != hmlVarC.F(ijhVar) ? 128 : 256;
        }
        if ((i5 & 3072) == 0) {
            i9 |= true == hmlVarC.F(fdapVar2) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i9 |= true == ((i5 & 32768) == 0 ? hmlVarC.D(null) : hmlVarC.F(null)) ? 16384 : 8192;
        }
        if (hmlVarC.J(((i12 & 306783379) == 306783378 && (i9 & 9363) == 9362) ? false : true, i12 & 1)) {
            int i13 = i12 & 112;
            if (fhc.a(juoVar)) {
                hmlVarC.v(145660419);
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                i10 = i9;
                if (i13 == 32 || objS == hmk.a) {
                    objS = new fdr(juoVar);
                    hmwVar.af(objS);
                }
                hmwVar.ab();
                fdrVar = (fdr) objS;
            } else {
                i10 = i9;
                hmlVarC.v(145726076);
                ((hmw) hmlVarC).ab();
                fdrVar = null;
            }
            if (fhc.a(juoVar)) {
                hmlVarC.v(145924291);
                boolean zD = hmlVarC.D(fdrVar) | (i13 == 32);
                hmw hmwVar2 = (hmw) hmlVarC;
                Object objS2 = hmwVar2.S();
                if (zD || objS2 == hmk.a) {
                    objS2 = new fdae() { // from class: ewn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            juo juoVar2;
                            fdr fdrVar2 = fdrVar;
                            juo juoVar3 = juoVar;
                            if (fdrVar2 != null) {
                                iac iacVar = fdrVar2.c;
                                if (iacVar.isEmpty()) {
                                    juoVar2 = fdrVar2.b;
                                } else {
                                    fbc fbcVar = new fbc(fdrVar2.b);
                                    int iA = iacVar.a();
                                    for (int i14 = 0; i14 < iA; i14++) {
                                        ((fdap) iacVar.get(i14)).invoke(fbcVar);
                                    }
                                    juoVar2 = fbcVar.b;
                                }
                                fdrVar2.b = juoVar2;
                                if (juoVar2 != null) {
                                    return juoVar2;
                                }
                            }
                            return juoVar3;
                        }
                    };
                    hmwVar2.af(objS2);
                }
                fdaeVar = (fdae) objS2;
                hmwVar2.ab();
            } else {
                hmlVarC.v(146021569);
                hmw hmwVar3 = (hmw) hmlVarC;
                Object objS3 = hmwVar3.S();
                if (i13 == 32 || objS3 == hmk.a) {
                    objS3 = new fdae() { // from class: ewo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return juoVar;
                        }
                    };
                    hmwVar3.af(objS3);
                }
                fdaeVar = (fdae) objS3;
                hmwVar3.ab();
            }
            fdae fdaeVar2 = fdaeVar;
            if (!z) {
                fctiVar = new fcti(null, null);
            } else if (map2 == null || map2.isEmpty()) {
                fctiVar = evz.a;
            } else {
                List listF = juoVar.f("androidx.compose.foundation.text.inlineContent", 0, juoVar.b.length());
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int size = listF.size();
                int i14 = 0;
                while (i14 < size) {
                    int i15 = i14;
                    jum jumVar = (jum) listF.get(i14);
                    List list = listF;
                    ezr ezrVar = (ezr) map2.get(jumVar.a);
                    int i16 = size;
                    if (ezrVar != null) {
                        int i17 = jumVar.b;
                        int i18 = jumVar.c;
                        arrayList.add(new jum(ezrVar.a, i17, i18));
                        arrayList2.add(new jum(ezrVar.b, i17, i18));
                    }
                    i14 = i15 + 1;
                    map2 = map;
                    listF = list;
                    size = i16;
                }
                fctiVar = new fcti(arrayList, arrayList2);
            }
            Object obj = fctiVar.b;
            List list2 = (List) fctiVar.a;
            List list3 = (List) obj;
            if (z) {
                hmlVarC.v(146337676);
                hmw hmwVar4 = (hmw) hmlVarC;
                Object objS4 = hmwVar4.S();
                if (objS4 == hmk.a) {
                    fdapVar3 = null;
                    hpl hplVar = new hpl(null, hsi.a);
                    hmwVar4.af(hplVar);
                    objS4 = hplVar;
                } else {
                    fdapVar3 = null;
                }
                hmwVar4.ab();
                hoxVar = (hox) objS4;
            } else {
                fdapVar3 = null;
                hmlVarC.v(146425436);
                ((hmw) hmlVarC).ab();
                hoxVar = null;
            }
            if (z) {
                hmlVarC.v(146518685);
                boolean zD2 = hmlVarC.D(hoxVar);
                hmw hmwVar5 = (hmw) hmlVarC;
                Object objS5 = hmwVar5.S();
                if (zD2 || objS5 == hmk.a) {
                    objS5 = new fdap() { // from class: ewp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            hox hoxVar2 = hoxVar;
                            List list4 = (List) obj2;
                            if (hoxVar2 != null) {
                                hoxVar2.b(list4);
                            }
                            return fctx.a;
                        }
                    };
                    hmwVar5.af(objS5);
                }
                hmwVar5.ab();
                fdapVar4 = (fdap) objS5;
            } else {
                hmlVarC.v(146590108);
                ((hmw) hmlVarC).ab();
                fdapVar4 = fdapVar3;
            }
            int i19 = (i12 >> 3) & 14;
            exf.b(juoVar, jyqVar, kbiVar, list2, hmlVarC, ((i12 >> 12) & 112) | i19 | ((i10 << 6) & 896));
            juo juoVar2 = (juo) fdaeVar2.invoke();
            boolean zF = hmlVarC.F(fdrVar) | ((i12 & 896) == 256);
            hmw hmwVar6 = (hmw) hmlVarC;
            Object objS6 = hmwVar6.S();
            if (zF || objS6 == hmk.a) {
                objS6 = new fdap() { // from class: ewq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        fdr fdrVar2 = fdrVar;
                        jyi jyiVar = (jyi) obj2;
                        if (fdrVar2 != null) {
                            fdrVar2.a.b(jyiVar);
                        }
                        fdap fdapVar5 = fdapVar;
                        if (fdapVar5 != null) {
                            fdapVar5.invoke(jyiVar);
                        }
                        return fctx.a;
                    }
                };
                hmwVar6.af(objS6);
            }
            ics icsVarG = g(icsVar, juoVar2, jyqVar, (fdap) objS6, i, z2, i7, i8, kbiVar, list2, fdapVar4, fgrVar, ijhVar, fdapVar2);
            if (z) {
                hmlVarC.v(147945522);
                boolean zF2 = hmlVarC.F(fdrVar);
                Object objS7 = hmwVar6.S();
                if (zF2 || objS7 == hmk.a) {
                    objS7 = new fdae() { // from class: ews
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fdr fdrVar2 = fdrVar;
                            return Boolean.valueOf(fdrVar2 != null ? ((Boolean) new fdm(fdrVar2).invoke()).booleanValue() : false);
                        }
                    };
                    hmwVar6.af(objS7);
                }
                fdae fdaeVar3 = (fdae) objS7;
                boolean zD3 = hmlVarC.D(hoxVar);
                Object objS8 = hmwVar6.S();
                if (zD3 || objS8 == hmk.a) {
                    objS8 = new fdae() { // from class: ewt
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            hox hoxVar2 = hoxVar;
                            if (hoxVar2 != null) {
                                return (List) hoxVar2.a();
                            }
                            return null;
                        }
                    };
                    hmwVar6.af(objS8);
                }
                fduVar = new fdu(fdaeVar3, (fdae) objS8);
                hmwVar6.ab();
            } else {
                hmlVarC.v(147768791);
                boolean zF3 = hmlVarC.F(fdrVar);
                Object objS9 = hmwVar6.S();
                if (zF3 || objS9 == hmk.a) {
                    objS9 = new fdae() { // from class: ewr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fdr fdrVar2 = fdrVar;
                            return Boolean.valueOf(fdrVar2 != null ? ((Boolean) new fdm(fdrVar2).invoke()).booleanValue() : false);
                        }
                    };
                    hmwVar6.af(objS9);
                }
                fduVar = new fan((fdae) objS9);
                hmwVar6.ab();
            }
            int iA = ewk.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar6.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarG);
            fdae fdaeVar4 = jbb.a;
            hmlVarC.x();
            if (hmwVar6.z) {
                hmlVarC.j(fdaeVar4);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, fduVar, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar = jbb.f;
            if (hmwVar6.z || !fdbq.f(hmwVar6.S(), Integer.valueOf(iA))) {
                Object objValueOf = Integer.valueOf(iA);
                hmwVar6.af(objValueOf);
                hmlVarC.h(objValueOf, fdatVar);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            if (fdrVar == null) {
                hmlVarC.v(-433557001);
            } else {
                hmlVarC.v(-291080374);
                fdrVar.b(hmlVarC, 0);
            }
            hmwVar6.ab();
            if (list3 == null) {
                hmlVarC.v(-433506223);
            } else {
                hmlVarC.v(-433506222);
                evz.a(juoVar, list3, hmlVarC, i19);
            }
            hmwVar6.ab();
            hmlVarC.n();
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: ewu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    ics icsVar2 = icsVar;
                    juo juoVar3 = juoVar;
                    fdap fdapVar5 = fdapVar;
                    boolean z3 = z;
                    Map map3 = map;
                    jyq jyqVar2 = jyqVar;
                    int i20 = i;
                    boolean z4 = z2;
                    int i21 = i2;
                    int i22 = i3;
                    kbi kbiVar2 = kbiVar;
                    fgr fgrVar2 = fgrVar;
                    ijh ijhVar2 = ijhVar;
                    int i23 = i4;
                    exb.e(icsVar2, juoVar3, fdapVar5, z3, map3, jyqVar2, i20, z4, i21, i22, kbiVar2, fgrVar2, ijhVar2, fdapVar2, (hml) obj2, hpy.a(i23 | 1), hpy.a(i5));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final hyr f(final flr flrVar) {
        return new hyu(new fdat() { // from class: ewy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj, Object obj2) {
                Long l = (Long) obj2;
                if (fly.a(flrVar, l.longValue())) {
                    return l;
                }
                return null;
            }
        }, new fdap() { // from class: ewz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Long l = (Long) obj;
                l.longValue();
                return l;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final ics g(ics icsVar, juo juoVar, jyq jyqVar, fdap fdapVar, int i, boolean z, int i2, int i3, kbi kbiVar, List list, fdap fdapVar2, fgr fgrVar, ijh ijhVar, fdap fdapVar3) {
        if (fgrVar == null) {
            return icsVar.a(ics.e).a(new TextAnnotatedStringElement(juoVar, jyqVar, kbiVar, fdapVar, i, z, i2, i3, list, fdapVar2, ijhVar, fdapVar3));
        }
        return icsVar.a(fgrVar.f).a(new SelectableTextAnnotatedStringElement(juoVar, jyqVar, kbiVar, fdapVar, i, z, i2, i3, list, fdapVar2, fgrVar, ijhVar));
    }
}
