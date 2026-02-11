package defpackage;

import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierElement;
import com.android.vcard.VCardConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class erv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x04ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(ics icsVar, final etv etvVar, final egc egcVar, final dwm dwmVar, final dzo dzoVar, final boolean z, final dop dopVar, int i, final float f, final esa esaVar, iqp iqpVar, final ibx ibxVar, final icc iccVar, final eaw eawVar, final fdav fdavVar, hml hmlVar, final int i2, final int i3) {
        int i4;
        int i5;
        boolean z2;
        int i6;
        boolean z3;
        int i7;
        boolean z4;
        eaw eawVar2;
        fdav fdavVar2;
        ics icsVar2;
        final iqp iqpVar2;
        hml hmlVar2;
        final int i8;
        etv etvVar2;
        final fdjx fdjxVar;
        hmw hmwVar;
        Object obj;
        int i9;
        boolean z5;
        final dwm dwmVar2;
        final etv etvVar3;
        Object obj2;
        boolean z6;
        boolean z7;
        Object objS;
        dsj dsjVar;
        boolean zD;
        Object objS2;
        ics lazyLayoutBeyondBoundsModifierElement;
        int i10 = i2 & 6;
        hml hmlVarC = hmlVar.c(-572816025);
        if (i10 == 0) {
            i4 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.D(etvVar) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.D(egcVar) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i4 |= true != hmlVarC.E(false) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i4 |= true != hmlVarC.B(dwmVar.ordinal()) ? 8192 : 16384;
        }
        if ((i2 & 196608) == 0) {
            i5 = 196608;
            i4 |= true != hmlVarC.D(dzoVar) ? 65536 : 131072;
        } else {
            i5 = 196608;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= true != hmlVarC.E(z) ? 524288 : 1048576;
        }
        if ((i2 & 12582912) == 0) {
            z2 = true;
            i4 |= true != hmlVarC.D(dopVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        } else {
            z2 = true;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= z2 != hmlVarC.B(i) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((i2 & 805306368) == 0) {
            i6 = 805306368;
            i4 |= true != hmlVarC.A(f) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        } else {
            i6 = 805306368;
        }
        int i11 = i4;
        if ((i3 & 6) == 0) {
            z3 = true;
            i7 = (true != hmlVarC.D(esaVar) ? 2 : 4) | i3;
        } else {
            z3 = true;
            i7 = i3;
        }
        if ((i3 & 48) == 0) {
            i7 |= z3 != hmlVarC.F(iqpVar) ? 16 : 32;
        }
        if ((i3 & 384) == 0) {
            z4 = true;
            i7 |= true != hmlVarC.F(null) ? 128 : 256;
        } else {
            z4 = true;
        }
        if ((i3 & 3072) == 0) {
            i7 |= z4 != hmlVarC.D(ibxVar) ? 1024 : 2048;
        }
        if ((i3 & 24576) == 0) {
            i7 |= z4 != hmlVarC.D(iccVar) ? 8192 : 16384;
        }
        if ((i3 & i5) == 0) {
            eawVar2 = eawVar;
            i7 |= z4 != hmlVarC.D(eawVar2) ? 65536 : 131072;
        } else {
            eawVar2 = eawVar;
        }
        if ((i3 & 1572864) == 0) {
            fdavVar2 = fdavVar;
            i7 |= z4 != hmlVarC.F(fdavVar2) ? 524288 : 1048576;
        } else {
            fdavVar2 = fdavVar;
        }
        if (hmlVarC.J(((i11 & 306783379) == 306783378 && (599187 & i7) == 599186) ? false : true, i11 & 1)) {
            int i12 = i11 & 112;
            hmw hmwVar2 = (hmw) hmlVarC;
            Object objS3 = hmwVar2.S();
            if (i12 == 32 || objS3 == hmk.a) {
                objS3 = new fdae() { // from class: erm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return Integer.valueOf(etvVar.b());
                    }
                };
                hmwVar2.af(objS3);
            }
            int i13 = i11 >> 3;
            int i14 = i7 >> 15;
            int i15 = i13 & 14;
            Object obj3 = objS3;
            int i16 = i7 & 896;
            int i17 = i7;
            final fdae fdaeVar = (fdae) obj3;
            final hsf hsfVarA = hsc.a(fdavVar2, hmlVarC);
            final hsf hsfVarA2 = hsc.a(null, hmlVarC);
            int i18 = i15 | (i14 & 112) | i16;
            boolean zD2 = ((((i18 & 14) ^ 6) > 4 && hmlVarC.D(etvVar)) || (i18 & 6) == 4) | hmlVarC.D(hsfVarA) | hmlVarC.D(hsfVarA2) | hmlVarC.D(fdaeVar);
            Object objS4 = hmwVar2.S();
            if (zD2 || objS4 == hmk.a) {
                hqr hqrVar = hqr.a;
                fdae fdaeVar2 = new fdae() { // from class: erp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return new esr((fdav) hsfVarA.a(), (fdap) hsfVarA2.a(), ((Number) fdaeVar.invoke()).intValue());
                    }
                };
                hxn hxnVar = hrp.a;
                final hnt hntVar = new hnt(fdaeVar2, hqrVar);
                final hnt hntVar2 = new hnt(new fdae() { // from class: erq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        esr esrVar = (esr) hntVar.a();
                        etv etvVar4 = etvVar;
                        return new esu(etvVar4, esrVar, new eqr(etvVar4.e.d.a(), esrVar));
                    }
                }, hqrVar);
                objS4 = new fdca(hntVar2) { // from class: eru
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdca, defpackage.fdee
                    public final Object a() {
                        return ((hsf) this.g).a();
                    }
                };
                hmwVar2.af(objS4);
            }
            final fdee fdeeVar = (fdee) objS4;
            Object objS5 = hmwVar2.S();
            Object obj4 = hmk.a;
            if (objS5 == obj4) {
                objS5 = hob.a(fcyi.a, hmlVarC);
                hmwVar2.af(objS5);
            }
            fdjx fdjxVar2 = (fdjx) objS5;
            Object objS6 = hmwVar2.S();
            if (i12 == 32 || objS6 == obj4) {
                objS6 = new fdae() { // from class: ern
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return Integer.valueOf(etvVar.b());
                    }
                };
                hmwVar2.af(objS6);
            }
            int i19 = i11 >> 9;
            int i20 = i17 << 15;
            int i21 = (i11 & 65520) | (i19 & 458752) | (i19 & 3670016) | ((i17 << 21) & 29360128) | (i20 & 234881024) | (i20 & 1879048192);
            final fdae fdaeVar3 = (fdae) objS6;
            boolean z8 = ((((i21 & 112) ^ 48) > 32 && hmlVarC.D(etvVar)) || (i21 & 48) == 32) | ((((i21 & 896) ^ 384) > 256 && hmlVarC.D(egcVar)) || (i21 & 384) == 256);
            if (((i21 & 7168) ^ 3072) <= 2048 || !hmlVarC.E(false)) {
                boolean z9 = (i21 & 3072) == 2048;
                boolean zD3 = ((((i21 & 458752) ^ i5) > 131072 && hmlVarC.B(i)) || (i21 & i5) == 131072) | z8 | z9 | ((((57344 & i21) ^ 24576) > 16384 && hmlVarC.B(dwmVar.ordinal())) || (i21 & 24576) == 16384) | ((((234881024 & i21) ^ 100663296) > 67108864 && hmlVarC.D(ibxVar)) || (i21 & 100663296) == 67108864) | ((((1879048192 & i21) ^ i6) > 536870912 && hmlVarC.D(iccVar)) || (i21 & i6) == 536870912) | ((((3670016 & i21) ^ 1572864) > 1048576 && hmlVarC.A(f)) || (i21 & 1572864) == 1048576) | ((((29360128 & i21) ^ 12582912) > 8388608 && hmlVarC.D(esaVar)) || (i21 & 12582912) == 8388608) | ((((i14 & 14) ^ 6) > 4 && hmlVarC.D(eawVar2)) || (i14 & 6) == 4) | hmlVarC.D(fdaeVar3) | hmlVarC.D(fdjxVar2);
                Object objS7 = hmwVar2.S();
                if (zD3 || objS7 == obj4) {
                    fdjxVar = fdjxVar2;
                    hmwVar = hmwVar2;
                    hmlVar2 = hmlVarC;
                    i8 = i;
                    obj = obj4;
                    i9 = 4;
                    z5 = true;
                    dwmVar2 = dwmVar;
                    objS7 = new fdat() { // from class: etc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Incorrect finally slice size: {[INVOKE, IGET] complete}, expected: {[INVOKE] complete} */
                        /* JADX DEBUG: Multi-variable search result rejected for r18v17, resolved type: E */
                        /* JADX DEBUG: Multi-variable search result rejected for r4v42, resolved type: E */
                        /* JADX WARN: Finally extract failed */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r15v44, types: [ixn, java.lang.Object] */
                        /* JADX WARN: Type inference failed for: r20v5, types: [ixn, java.lang.Object] */
                        @Override // defpackage.fdat
                        public final Object a(Object obj5, Object obj6) {
                            hox hoxVar;
                            int iB;
                            dwm dwmVar3;
                            int iA;
                            int i22;
                            int i23;
                            etv etvVar4;
                            int i24;
                            final ibx ibxVar2;
                            int i25;
                            final icc iccVar2;
                            final long j;
                            int i26;
                            eos eosVar;
                            int i27;
                            int i28;
                            int i29;
                            int i30;
                            int i31;
                            erx erxVar;
                            int i32;
                            esu esuVar;
                            ArrayList arrayList;
                            List arrayList2;
                            dwm dwmVar4;
                            boolean z10;
                            int i33;
                            erx erxVar2;
                            int i34;
                            int i35;
                            int i36;
                            int i37;
                            int i38;
                            List list;
                            ArrayList arrayList3;
                            List arrayList4;
                            List list2;
                            Object obj7;
                            int i39;
                            int i40;
                            eaw eawVar3;
                            List list3;
                            int i41;
                            etd etdVar;
                            int[] iArr;
                            etc etcVar = this;
                            etv etvVar5 = etvVar;
                            final eos eosVar2 = (eos) obj5;
                            final kil kilVar = (kil) obj6;
                            eqs.a(etvVar5.x);
                            final dwm dwmVar5 = dwmVar2;
                            dwm dwmVar6 = dwm.a;
                            boolean z11 = dwmVar5 == dwmVar6;
                            eaw eawVar4 = eawVar;
                            dwm dwmVar7 = z11 ? dwmVar6 : dwm.b;
                            egc egcVar2 = egcVar;
                            long j2 = kilVar.a;
                            dlc.a(j2, dwmVar7);
                            int iEp = z11 ? eosVar2.ep(egcVar2.b(eosVar2.q())) : eosVar2.ep(efy.b(egcVar2, eosVar2.q()));
                            int iEp2 = z11 ? eosVar2.ep(egcVar2.c(eosVar2.q())) : eosVar2.ep(efy.a(egcVar2, eosVar2.q()));
                            float f2 = f;
                            egd egdVar = (egd) egcVar2;
                            int iEp3 = eosVar2.ep(egdVar.a);
                            final int iEp4 = eosVar2.ep(egdVar.b) + iEp3;
                            final int i42 = iEp2 + iEp;
                            int i43 = true != z11 ? i42 : iEp4;
                            int i44 = z11 ? iEp3 : iEp;
                            boolean z12 = z11;
                            long jH = kim.h(j2, -i42, -iEp4);
                            etvVar5.o = eosVar2;
                            int iEp5 = eosVar2.ep(f2);
                            int iA2 = z12 ? kil.a(j2) - iEp4 : kil.b(j2) - i42;
                            long j3 = jH;
                            long j4 = iEp;
                            long j5 = iEp3;
                            int iF = fddu.f(esaVar.a(eosVar2, iA2, iEp5), 0);
                            int iB2 = dwmVar5 == dwmVar6 ? kil.b(j3) : iF;
                            int iA3 = dwmVar5 != dwmVar6 ? kil.a(j3) : iF;
                            int i45 = i43 - i44;
                            fdae fdaeVar4 = fdeeVar;
                            etvVar5.u = kim.k(0, iB2, iA3, 5);
                            final esu esuVar2 = (esu) fdaeVar4.invoke();
                            int i46 = iA2 + i44;
                            hzg hzgVarA = hzf.a();
                            fdap fdapVarK = hzgVarA != null ? hzgVarA.k() : null;
                            hzg hzgVarB = hzf.b(hzgVarA);
                            try {
                                int iJ = etvVar5.j();
                                etf etfVar = etvVar5.e;
                                int iA4 = eoj.a(esuVar2, etfVar.c, iJ);
                                if (iJ != iA4) {
                                    etfVar.b(iA4);
                                    etfVar.d.c(iJ);
                                }
                                int iJ2 = etvVar5.j();
                                float fC = etvVar5.c();
                                int i47 = i46 + i45;
                                int iA5 = eawVar4.a(i47, iF, i44, i45, iJ2, etvVar5.b());
                                int i48 = i44;
                                int i49 = i47;
                                int i50 = i48;
                                int i51 = iF + iEp5;
                                int iB3 = fdcu.b(iA5 - (fC * i51));
                                fdae fdaeVar5 = fdaeVar3;
                                hzf.e(hzgVarA, hzgVarB, fdapVarK);
                                List listA = enj.a(esuVar2, etvVar5.v, etvVar5.q);
                                int iIntValue = ((Number) fdaeVar5.invoke()).intValue();
                                hox hoxVar2 = etvVar5.w;
                                fdau fdauVar = new fdau() { // from class: etb
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdau
                                    public final Object a(Object obj8, Object obj9, Object obj10) {
                                        int iIntValue2 = ((Integer) obj8).intValue();
                                        int iIntValue3 = ((Integer) obj9).intValue();
                                        int i52 = iIntValue2 + i42;
                                        long j6 = kilVar.a;
                                        return eosVar2.ej(kim.c(j6, i52), kim.b(j6, iIntValue3 + iEp4), fcvp.a, (fdap) obj10);
                                    }
                                };
                                if (i50 < 0) {
                                    ebs.c("negative beforeContentPadding");
                                }
                                int i52 = -i50;
                                if (i45 < 0) {
                                    ebs.c("negative afterContentPadding");
                                }
                                fdjx fdjxVar3 = fdjxVar;
                                int i53 = i8;
                                int i54 = iA2 + i45;
                                eos eosVar3 = eosVar2;
                                boolean z13 = false;
                                int iF2 = fddu.f(i51, 0);
                                int iG = fddu.g(i53, iIntValue);
                                if (iIntValue <= 0) {
                                    etdVar = new etd(fcvo.a, iF, iEp5, i45, dwmVar5, i52, i54, iG, eawVar4, fdauVar.a(Integer.valueOf(kil.d(j3)), Integer.valueOf(kil.c(j3)), new fdap() { // from class: esw
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj8) {
                                            return fctx.a;
                                        }
                                    }), fdjxVar3);
                                    etvVar4 = etvVar5;
                                } else {
                                    int i55 = i54;
                                    int i56 = iEp5;
                                    dwm dwmVar8 = dwm.a;
                                    if (dwmVar5 == dwmVar8) {
                                        hoxVar = hoxVar2;
                                        iB = kil.b(j3);
                                    } else {
                                        hoxVar = hoxVar2;
                                        iB = iF;
                                    }
                                    if (dwmVar5 != dwmVar8) {
                                        dwmVar3 = dwmVar8;
                                        iA = kil.a(j3);
                                    } else {
                                        dwmVar3 = dwmVar8;
                                        iA = iF;
                                    }
                                    List list4 = listA;
                                    long jK = kim.k(0, iB, iA, 5);
                                    int i57 = iA4;
                                    int i58 = iB3;
                                    while (i57 > 0 && i58 > 0) {
                                        i57--;
                                        i58 -= iF2;
                                    }
                                    int i59 = -i58;
                                    if (i57 >= iIntValue) {
                                        i23 = iIntValue - 1;
                                        i22 = 0;
                                    } else {
                                        int i60 = i57;
                                        i22 = i59;
                                        i23 = i60;
                                    }
                                    etvVar4 = etvVar5;
                                    fcuq fcuqVar = new fcuq();
                                    int i61 = i52 + (i56 < 0 ? i56 : 0);
                                    int i62 = i22 + i61;
                                    int i63 = iF2;
                                    int iMax = 0;
                                    while (true) {
                                        i24 = iA2;
                                        ibxVar2 = ibxVar;
                                        i25 = i55;
                                        iccVar2 = iccVar;
                                        j = (j4 << 32) | (j5 & 4294967295L);
                                        if (i62 >= 0 || i23 <= 0) {
                                            break;
                                        }
                                        int i64 = i23 - 1;
                                        long j6 = j3;
                                        int i65 = iIntValue;
                                        long j7 = jK;
                                        erx erxVarA = eta.a(eosVar3, i64, j7, esuVar2, j, dwmVar5, ibxVar2, iccVar2, eosVar3.q());
                                        fcuqVar.add(0, erxVarA);
                                        iMax = Math.max(iMax, erxVarA.f);
                                        i62 += i63;
                                        etcVar = this;
                                        i50 = i50;
                                        i23 = i64;
                                        jK = j7;
                                        iIntValue = i65;
                                        iA2 = i24;
                                        i55 = i25;
                                        j3 = j6;
                                        i56 = i56;
                                        fdauVar = fdauVar;
                                    }
                                    int i66 = i62;
                                    int i67 = i56;
                                    fdau fdauVar2 = fdauVar;
                                    int i68 = i50;
                                    long j8 = j3;
                                    final hox hoxVar3 = hoxVar;
                                    dwm dwmVar9 = dwmVar3;
                                    int i69 = iIntValue;
                                    int i70 = i23;
                                    final long j9 = jK;
                                    if (i66 < i61) {
                                        i66 = i61;
                                    }
                                    int i71 = i66 - i61;
                                    int i72 = iMax;
                                    int i73 = i25;
                                    int iF3 = fddu.f(i73, 0);
                                    int i74 = i71;
                                    eos eosVar4 = eosVar3;
                                    int i75 = i70;
                                    int i76 = -i71;
                                    int i77 = 0;
                                    boolean z14 = false;
                                    while (i77 < fcuqVar.a) {
                                        if (i76 >= iF3) {
                                            fcuqVar.d(i77);
                                            z14 = true;
                                        } else {
                                            i75++;
                                            i76 += i63;
                                            i77++;
                                        }
                                    }
                                    int i78 = i70;
                                    int i79 = i69;
                                    int i80 = i75;
                                    while (i80 < i79 && (i76 < iF3 || i76 <= 0 || fcuqVar.isEmpty())) {
                                        int i81 = iF3;
                                        int i82 = i79 - 1;
                                        int i83 = i73;
                                        int i84 = i79;
                                        int i85 = i78;
                                        int i86 = i72;
                                        eos eosVar5 = eosVar4;
                                        erx erxVarA2 = eta.a(eosVar5, i80, j9, esuVar2, j, dwmVar5, ibxVar2, iccVar2, eosVar4.q());
                                        i76 += i80 == i82 ? iF : i63;
                                        if (i76 > i61 || i80 == i82) {
                                            int iMax2 = Math.max(i86, erxVarA2.f);
                                            fcuqVar.add(erxVarA2);
                                            i72 = iMax2;
                                            i78 = i85;
                                        } else {
                                            i74 -= i63;
                                            z14 = true;
                                            i72 = i86;
                                            i78 = i80 + 1;
                                        }
                                        i80++;
                                        eosVar4 = eosVar5;
                                        iF3 = i81;
                                        i73 = i83;
                                        i79 = i84;
                                    }
                                    int i87 = i79;
                                    int i88 = i73;
                                    int i89 = i78;
                                    int i90 = i72;
                                    eos eosVar6 = eosVar4;
                                    if (i76 < i24) {
                                        int i91 = i24 - i76;
                                        int i92 = i68;
                                        int i93 = i90;
                                        i30 = i74 - i91;
                                        while (i30 < i92 && i89 > 0) {
                                            i89--;
                                            int i94 = i92;
                                            erx erxVarA3 = eta.a(eosVar6, i89, j9, esuVar2, j, dwmVar5, ibxVar2, iccVar2, eosVar6.q());
                                            eos eosVar7 = eosVar6;
                                            fcuqVar.add(0, erxVarA3);
                                            int iMax3 = Math.max(i93, erxVarA3.f);
                                            i30 += i63;
                                            i91 = i91;
                                            i92 = i94;
                                            i80 = i80;
                                            i76 = i76;
                                            i93 = iMax3;
                                            eosVar6 = eosVar7;
                                        }
                                        eosVar = eosVar6;
                                        i26 = i92;
                                        int i95 = i91;
                                        int i96 = i93;
                                        int i97 = i76;
                                        i27 = i80;
                                        int i98 = i97 + i95;
                                        if (i30 < 0) {
                                            i28 = i98 + i30;
                                            i29 = i96;
                                            i30 = 0;
                                        } else {
                                            i28 = i98;
                                            i29 = i96;
                                        }
                                    } else {
                                        i26 = i68;
                                        int i99 = i76;
                                        eosVar = eosVar6;
                                        i27 = i80;
                                        i28 = i99;
                                        i29 = i90;
                                        i30 = i74;
                                    }
                                    if (i30 < 0) {
                                        ebs.c("invalid currentFirstPageScrollOffset");
                                    }
                                    int i100 = -i30;
                                    erx erxVar3 = (erx) fcuqVar.a();
                                    if (i26 > 0 || i67 < 0) {
                                        int i101 = fcuqVar.a;
                                        erx erxVar4 = erxVar3;
                                        int i102 = i30;
                                        int i103 = 0;
                                        while (i103 < i101 && i102 != 0) {
                                            i31 = i27;
                                            if (i63 > i102 || i103 == fcva.e(fcuqVar)) {
                                                break;
                                            }
                                            i102 -= i63;
                                            i103++;
                                            erxVar4 = (erx) fcuqVar.get(i103);
                                            i27 = i31;
                                        }
                                        i31 = i27;
                                        erxVar = erxVar4;
                                        i32 = i102;
                                    } else {
                                        i31 = i27;
                                        erxVar = erxVar3;
                                        i32 = i30;
                                    }
                                    final eos eosVar8 = eosVar;
                                    int i104 = i67;
                                    fdap fdapVar = new fdap() { // from class: esx
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj8) {
                                            int iIntValue2 = ((Integer) obj8).intValue();
                                            long j10 = j9;
                                            esu esuVar3 = esuVar2;
                                            long j11 = j;
                                            dwm dwmVar10 = dwmVar5;
                                            ibx ibxVar3 = ibxVar2;
                                            icc iccVar3 = iccVar2;
                                            eos eosVar9 = eosVar8;
                                            return eta.a(eosVar9, iIntValue2, j10, esuVar3, j11, dwmVar10, ibxVar3, iccVar3, eosVar9.q());
                                        }
                                    };
                                    int i105 = i89 - 1;
                                    int iMax4 = Math.max(0, i89 - iG);
                                    if (iMax4 <= i105) {
                                        arrayList = null;
                                        while (true) {
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            esuVar = esuVar2;
                                            arrayList.add(fdapVar.invoke(Integer.valueOf(i105)));
                                            if (i105 == iMax4) {
                                                break;
                                            }
                                            i105--;
                                            esuVar2 = esuVar;
                                        }
                                    } else {
                                        esuVar = esuVar2;
                                        arrayList = null;
                                    }
                                    int size = list4.size();
                                    List arrayList5 = arrayList;
                                    int i106 = 0;
                                    while (i106 < size) {
                                        int i107 = i104;
                                        List list5 = list4;
                                        int i108 = size;
                                        int iIntValue2 = ((Number) list5.get(i106)).intValue();
                                        if (iIntValue2 < iMax4) {
                                            if (arrayList5 == null) {
                                                arrayList5 = new ArrayList();
                                            }
                                            arrayList5.add(fdapVar.invoke(Integer.valueOf(iIntValue2)));
                                        }
                                        i106++;
                                        size = i108;
                                        list4 = list5;
                                        i104 = i107;
                                    }
                                    int i109 = i104;
                                    List list6 = list4;
                                    if (arrayList5 == null) {
                                        arrayList5 = fcvo.a;
                                    }
                                    List list7 = arrayList5;
                                    int size2 = list7.size();
                                    int iMax5 = i29;
                                    for (int i110 = 0; i110 < size2; i110++) {
                                        iMax5 = Math.max(iMax5, ((erx) list7.get(i110)).f);
                                    }
                                    int i111 = ((erx) fcuqVar.e()).a;
                                    final esu esuVar3 = esuVar;
                                    int i112 = iMax5;
                                    final eos eosVar9 = eosVar;
                                    fdap fdapVar2 = new fdap() { // from class: esy
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj8) {
                                            int iIntValue3 = ((Integer) obj8).intValue();
                                            long j10 = j9;
                                            esu esuVar4 = esuVar3;
                                            long j11 = j;
                                            dwm dwmVar10 = dwmVar5;
                                            ibx ibxVar3 = ibxVar2;
                                            icc iccVar3 = iccVar2;
                                            eos eosVar10 = eosVar9;
                                            return eta.a(eosVar10, iIntValue3, j10, esuVar4, j11, dwmVar10, ibxVar3, iccVar3, eosVar10.q());
                                        }
                                    };
                                    eos eosVar10 = eosVar9;
                                    int iMin = Math.min(iG, (i87 - i111) - 1) + i111;
                                    int i113 = i111 + 1;
                                    if (i113 <= iMin) {
                                        arrayList2 = null;
                                        while (true) {
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            arrayList2.add(fdapVar2.invoke(Integer.valueOf(i113)));
                                            if (i113 == iMin) {
                                                break;
                                            }
                                            i113++;
                                        }
                                    } else {
                                        arrayList2 = null;
                                    }
                                    int size3 = list6.size();
                                    int i114 = 0;
                                    while (i114 < size3) {
                                        int iIntValue3 = ((Number) list6.get(i114)).intValue();
                                        int i115 = iMin;
                                        if (i115 + 1 <= iIntValue3 && iIntValue3 < i87) {
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            arrayList2.add(fdapVar2.invoke(Integer.valueOf(iIntValue3)));
                                        }
                                        i114++;
                                        iMin = i115;
                                    }
                                    if (arrayList2 == null) {
                                        arrayList2 = fcvo.a;
                                    }
                                    List list8 = arrayList2;
                                    int size4 = list8.size();
                                    int iMax6 = i112;
                                    for (int i116 = 0; i116 < size4; i116++) {
                                        iMax6 = Math.max(iMax6, ((erx) list8.get(i116)).f);
                                    }
                                    if (fdbq.f(erxVar, fcuqVar.a()) && list7.isEmpty() && list8.isEmpty()) {
                                        z10 = true;
                                        dwmVar4 = dwmVar9;
                                    } else {
                                        dwmVar4 = dwmVar9;
                                        z10 = false;
                                    }
                                    int iC = kim.c(j8, dwmVar5 == dwmVar4 ? iMax6 : i28);
                                    if (dwmVar5 == dwmVar4) {
                                        iMax6 = i28;
                                    }
                                    int iB4 = kim.b(j8, iMax6);
                                    if (dwmVar5 == dwmVar4) {
                                        i33 = iB4;
                                    } else {
                                        i33 = iB4;
                                        iB4 = iC;
                                    }
                                    boolean z15 = i28 < Math.min(iB4, i24);
                                    if (!z15 || i100 == 0) {
                                        erxVar2 = erxVar;
                                    } else {
                                        erxVar2 = erxVar;
                                        ebs.d(a.g(i100, "non-zero pagesScrollOffset="));
                                    }
                                    int i117 = i33;
                                    final ArrayList arrayList6 = new ArrayList(fcuqVar.a + list7.size() + list8.size());
                                    if (z15) {
                                        if (!list7.isEmpty() || !list8.isEmpty()) {
                                            ebs.c("No extra pages");
                                        }
                                        int i118 = fcuqVar.a;
                                        int[] iArr2 = new int[i118];
                                        for (int i119 = 0; i119 < i118; i119++) {
                                            iArr2[i119] = iF;
                                        }
                                        int[] iArr3 = new int[i118];
                                        i34 = i87;
                                        i35 = iG;
                                        i36 = i24;
                                        ecn ecnVar = new ecn(eosVar10.el(i109), false, null);
                                        if (dwmVar5 == dwmVar4) {
                                            ecnVar.b(eosVar10, iB4, iArr2, iArr3);
                                            iArr = iArr3;
                                            i37 = i117;
                                            i38 = iC;
                                        } else {
                                            iArr = iArr3;
                                            i37 = i117;
                                            i38 = iC;
                                            ecnVar.b(eosVar10, iB4, iArr2, kji.a, iArr);
                                            eosVar10 = eosVar10;
                                        }
                                        fddq fddqVarP = fcur.P(iArr);
                                        int i120 = fddqVarP.a;
                                        int i121 = fddqVarP.b;
                                        int i122 = fddqVarP.c;
                                        if ((i122 > 0 && i120 <= i121) || (i122 < 0 && i121 <= i120)) {
                                            while (true) {
                                                int i123 = iArr[i120];
                                                erx erxVar5 = (erx) fcuqVar.get(i120);
                                                erxVar5.b(i123, i38, i37);
                                                arrayList6.add(erxVar5);
                                                if (i120 == i121) {
                                                    break;
                                                }
                                                i120 += i122;
                                            }
                                        }
                                        list = list7;
                                        i109 = i109;
                                    } else {
                                        i34 = i87;
                                        i35 = iG;
                                        i36 = i24;
                                        i37 = i117;
                                        i38 = iC;
                                        int size5 = list7.size();
                                        int i124 = i100;
                                        for (int i125 = 0; i125 < size5; i125++) {
                                            erx erxVar6 = (erx) list7.get(i125);
                                            i124 -= i51;
                                            erxVar6.b(i124, i38, i37);
                                            arrayList6.add(erxVar6);
                                        }
                                        list = list7;
                                        int i126 = fcuqVar.a;
                                        for (int i127 = 0; i127 < i126; i127++) {
                                            erx erxVar7 = (erx) fcuqVar.get(i127);
                                            erxVar7.b(i100, i38, i37);
                                            arrayList6.add(erxVar7);
                                            i100 += i51;
                                        }
                                        int size6 = list8.size();
                                        for (int i128 = 0; i128 < size6; i128++) {
                                            erx erxVar8 = (erx) list8.get(i128);
                                            erxVar8.b(i100, i38, i37);
                                            arrayList6.add(erxVar8);
                                            i100 += i51;
                                        }
                                    }
                                    if (z10) {
                                        arrayList3 = arrayList6;
                                    } else {
                                        arrayList3 = new ArrayList(arrayList6.size());
                                        int size7 = arrayList6.size();
                                        for (int i129 = 0; i129 < size7; i129++) {
                                            Object obj8 = arrayList6.get(i129);
                                            int i130 = ((erx) obj8).a;
                                            if (i130 >= ((erx) fcuqVar.a()).a && i130 <= ((erx) fcuqVar.e()).a) {
                                                arrayList3.add(obj8);
                                            }
                                        }
                                    }
                                    if (list.isEmpty()) {
                                        arrayList4 = fcvo.a;
                                    } else {
                                        arrayList4 = new ArrayList(arrayList6.size());
                                        int size8 = arrayList6.size();
                                        for (int i131 = 0; i131 < size8; i131++) {
                                            Object obj9 = arrayList6.get(i131);
                                            if (((erx) obj9).a < ((erx) fcuqVar.a()).a) {
                                                arrayList4.add(obj9);
                                            }
                                        }
                                    }
                                    if (list8.isEmpty()) {
                                        list2 = fcvo.a;
                                    } else {
                                        ArrayList arrayList7 = new ArrayList(arrayList6.size());
                                        int size9 = arrayList6.size();
                                        for (int i132 = 0; i132 < size9; i132++) {
                                            Object obj10 = arrayList6.get(i132);
                                            if (((erx) obj10).a > ((erx) fcuqVar.e()).a) {
                                                arrayList7.add(obj10);
                                            }
                                        }
                                        list2 = arrayList7;
                                    }
                                    if (arrayList3.isEmpty()) {
                                        list3 = list2;
                                        eosVar3 = eosVar10;
                                        eawVar3 = eawVar4;
                                        i39 = i26;
                                        i41 = i63;
                                        i40 = i36;
                                        obj7 = null;
                                    } else {
                                        obj7 = arrayList3.get(0);
                                        erx erxVar9 = (erx) obj7;
                                        i39 = i26;
                                        i40 = i36;
                                        float fA = eax.a(i49, i39, i45, i63, erxVar9.h, erxVar9.a, eawVar4, i34);
                                        i49 = i49;
                                        eawVar3 = eawVar4;
                                        float f3 = -Math.abs(fA);
                                        int iE = fcva.e(arrayList3);
                                        if (iE > 0) {
                                            int i133 = 1;
                                            while (true) {
                                                Object obj11 = arrayList3.get(i133);
                                                list3 = list2;
                                                erx erxVar10 = (erx) obj11;
                                                eosVar3 = eosVar10;
                                                eaw eawVar5 = eawVar3;
                                                int i134 = i49;
                                                int i135 = i63;
                                                float fA2 = eax.a(i134, i39, i45, i135, erxVar10.h, erxVar10.a, eawVar5, i34);
                                                i41 = i135;
                                                i49 = i134;
                                                eawVar3 = eawVar5;
                                                float f4 = -Math.abs(fA2);
                                                int iCompare = Float.compare(f3, f4);
                                                if (iCompare < 0) {
                                                    obj7 = obj11;
                                                }
                                                if (i133 == iE) {
                                                    break;
                                                }
                                                if (iCompare < 0) {
                                                    f3 = f4;
                                                }
                                                i133++;
                                                i63 = i41;
                                                list2 = list3;
                                                eosVar10 = eosVar3;
                                            }
                                        } else {
                                            list3 = list2;
                                            eosVar3 = eosVar10;
                                            i41 = i63;
                                        }
                                    }
                                    erx erxVar11 = (erx) obj7;
                                    int i136 = i34;
                                    float fE = i41 == 0 ? 0.0f : fddu.e((eawVar3.a(i49, iF, i39, i45, erxVar11 != null ? erxVar11.a : 0, i136) - (erxVar11 != null ? erxVar11.h : 0)) / i41, -0.5f, 0.5f);
                                    ?? A = fdauVar2.a(Integer.valueOf(i38), Integer.valueOf(i37), new fdap() { // from class: esz
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj12) {
                                            final List list9 = arrayList6;
                                            ((iyk) obj12).x(new fdap() { // from class: esv
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdap
                                                public final Object invoke(Object obj13) {
                                                    List list10 = list9;
                                                    iyk iykVar = (iyk) obj13;
                                                    int size10 = list10.size();
                                                    int i137 = 0;
                                                    while (i137 < size10) {
                                                        erx erxVar12 = (erx) list10.get(i137);
                                                        if (erxVar12.i == Integer.MIN_VALUE) {
                                                            ebs.c("position() should be called first");
                                                        }
                                                        List list11 = erxVar12.b;
                                                        int size11 = list11.size();
                                                        int i138 = 0;
                                                        while (i138 < size11) {
                                                            iyl iylVar = (iyl) list11.get(i138);
                                                            int[] iArr4 = erxVar12.g;
                                                            int i139 = i138 + i138;
                                                            int i140 = iArr4[i139];
                                                            long j10 = iArr4[i139 + 1];
                                                            int i141 = i137;
                                                            long jD = kjb.d((i140 << 32) | (j10 & 4294967295L), erxVar12.c);
                                                            if (erxVar12.e) {
                                                                iykVar.v(iylVar, jD, 0.0f, iyn.a);
                                                            } else {
                                                                iyk.C(iykVar, iylVar, jD);
                                                            }
                                                            i138++;
                                                            i137 = i141;
                                                        }
                                                        i137++;
                                                    }
                                                    return fctx.a;
                                                }
                                            });
                                            eqs.a(hoxVar3);
                                            return fctx.a;
                                        }
                                    });
                                    z13 = false;
                                    int i137 = i35;
                                    etdVar = new etd(arrayList3, iF, i109, i45, dwmVar5, i52, i88, i137, erxVar2, erxVar11, fE, i32, i31 < i136 || i28 > i40, eawVar3, A, z14, arrayList4, list3, fdjxVar3);
                                }
                                etvVar4.s(etdVar, eosVar3.ev(), z13);
                                return etdVar;
                            } catch (Throwable th) {
                                hzf.e(hzgVarA, hzgVarB, fdapVarK);
                                throw th;
                            }
                        }
                    };
                    etvVar3 = etvVar;
                    hmwVar.af(objS7);
                } else {
                    fdjxVar = fdjxVar2;
                    hmwVar = hmwVar2;
                    hmlVar2 = hmlVarC;
                    i8 = i;
                    obj = obj4;
                    i9 = 4;
                    z5 = true;
                    dwmVar2 = dwmVar;
                    etvVar3 = etvVar;
                }
                fdat fdatVar = (fdat) objS7;
                final boolean z10 = dwmVar2 == dwm.a ? z5 : false;
                boolean zE = (((((i13 & 14) ^ 6) <= i9 || !hmlVar2.D(etvVar3)) && (i13 & 6) != i9) ? false : z5) | hmlVar2.E(z10);
                Object objS8 = hmwVar.S();
                if (zE) {
                    obj2 = obj;
                } else {
                    obj2 = obj;
                    if (objS8 == obj2) {
                    }
                    z6 = i12 != 32 ? z5 : false;
                    z7 = (i11 & 458752) != 131072 ? z5 : false;
                    ept eptVar = (ept) objS8;
                    objS = hmwVar.S();
                    if (!(z7 | z6) || objS == obj2) {
                        objS = new eud(dzoVar, etvVar3);
                        hmwVar.af(objS);
                    }
                    eud eudVar = (eud) objS;
                    dsjVar = (dsj) hmlVar2.e(dsm.a);
                    zD = z6 | hmlVar2.D(dsjVar);
                    objS2 = hmwVar.S();
                    if (!zD || objS2 == obj2) {
                        objS2 = new esc(etvVar3, dsjVar);
                        hmwVar.af(objS2);
                    }
                    esc escVar = (esc) objS2;
                    if (z) {
                        hmlVar2.v(-853375077);
                        hmwVar.ab();
                        lazyLayoutBeyondBoundsModifierElement = ics.e;
                    } else {
                        hmlVar2.v(-853803900);
                        int i22 = i15 | ((i11 >> 21) & 112);
                        boolean z11 = ((((i22 & 14) ^ 6) <= i9 || !hmlVar2.D(etvVar3)) && (i22 & 6) != i9) ? false : z5;
                        if ((((i22 & 112) ^ 48) <= 32 || !hmlVar2.B(i8)) && (i22 & 48) != 32) {
                            z5 = false;
                        }
                        boolean z12 = z11 | z5;
                        Object objS9 = hmwVar.S();
                        if (z12 || objS9 == obj2) {
                            objS9 = new esb(etvVar3, i8);
                            hmwVar.af(objS9);
                        }
                        lazyLayoutBeyondBoundsModifierElement = new LazyLayoutBeyondBoundsModifierElement((esb) objS9, etvVar3.q, false, dwmVar2);
                        hmwVar.ab();
                    }
                    ics icsVar3 = lazyLayoutBeyondBoundsModifierElement;
                    icsVar2 = icsVar;
                    ics icsVarC = epu.c(icsVar2.a(etvVar3.t).a(etvVar3.r), fdeeVar, eptVar, dwmVar2, z, false);
                    etv etvVar4 = etvVar3;
                    etvVar2 = etvVar4;
                    iqpVar2 = iqpVar;
                    eor.a(fdeeVar, iqu.a(dpp.a((!z ? icsVarC.a(jsh.c(ics.e, false, new fdap() { // from class: esg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj5) {
                            final etv etvVar5 = etvVar3;
                            boolean z13 = z10;
                            final fdjx fdjxVar3 = fdjxVar;
                            jto jtoVar = (jto) obj5;
                            if (z13) {
                                fdae fdaeVar4 = new fdae() { // from class: esh
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        return Boolean.valueOf(esp.a(etvVar5, fdjxVar3));
                                    }
                                };
                                fdeh[] fdehVarArr = jtk.a;
                                jtoVar.e(jsa.x, new jrn(null, fdaeVar4));
                                jtoVar.e(jsa.z, new jrn(null, new fdae() { // from class: esi
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        return Boolean.valueOf(esp.b(etvVar5, fdjxVar3));
                                    }
                                }));
                            } else {
                                fdae fdaeVar5 = new fdae() { // from class: esj
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        return Boolean.valueOf(esp.a(etvVar5, fdjxVar3));
                                    }
                                };
                                fdeh[] fdehVarArr2 = jtk.a;
                                jtoVar.e(jsa.y, new jrn(null, fdaeVar5));
                                jtoVar.e(jsa.A, new jrn(null, new fdae() { // from class: esk
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        return Boolean.valueOf(esp.b(etvVar5, fdjxVar3));
                                    }
                                }));
                            }
                            return fctx.a;
                        }
                    })) : icsVarC.a(ics.e)).a(icsVar3), etvVar4, dwmVar, z, false, eudVar, etvVar4.A, false, dopVar, escVar).a(itf.a(ics.e, etvVar2, new ert(etvVar2))), iqpVar2, null), etvVar2.p, fdatVar, hmlVar2, 0);
                }
                objS8 = new erw(etvVar3, z10);
                hmwVar.af(objS8);
                if (i12 != 32) {
                }
                if ((i11 & 458752) != 131072) {
                }
                ept eptVar2 = (ept) objS8;
                objS = hmwVar.S();
                if (!(z7 | z6)) {
                    objS = new eud(dzoVar, etvVar3);
                    hmwVar.af(objS);
                    eud eudVar2 = (eud) objS;
                    dsjVar = (dsj) hmlVar2.e(dsm.a);
                    zD = z6 | hmlVar2.D(dsjVar);
                    objS2 = hmwVar.S();
                    if (!zD) {
                        objS2 = new esc(etvVar3, dsjVar);
                        hmwVar.af(objS2);
                        esc escVar2 = (esc) objS2;
                        if (z) {
                        }
                        ics icsVar32 = lazyLayoutBeyondBoundsModifierElement;
                        icsVar2 = icsVar;
                        ics icsVarC2 = epu.c(icsVar2.a(etvVar3.t).a(etvVar3.r), fdeeVar, eptVar2, dwmVar2, z, false);
                        etv etvVar42 = etvVar3;
                        etvVar2 = etvVar42;
                        iqpVar2 = iqpVar;
                        eor.a(fdeeVar, iqu.a(dpp.a((!z ? icsVarC2.a(jsh.c(ics.e, false, new fdap() { // from class: esg
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj5) {
                                final etv etvVar5 = etvVar3;
                                boolean z13 = z10;
                                final fdjx fdjxVar3 = fdjxVar;
                                jto jtoVar = (jto) obj5;
                                if (z13) {
                                    fdae fdaeVar4 = new fdae() { // from class: esh
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            return Boolean.valueOf(esp.a(etvVar5, fdjxVar3));
                                        }
                                    };
                                    fdeh[] fdehVarArr = jtk.a;
                                    jtoVar.e(jsa.x, new jrn(null, fdaeVar4));
                                    jtoVar.e(jsa.z, new jrn(null, new fdae() { // from class: esi
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            return Boolean.valueOf(esp.b(etvVar5, fdjxVar3));
                                        }
                                    }));
                                } else {
                                    fdae fdaeVar5 = new fdae() { // from class: esj
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            return Boolean.valueOf(esp.a(etvVar5, fdjxVar3));
                                        }
                                    };
                                    fdeh[] fdehVarArr2 = jtk.a;
                                    jtoVar.e(jsa.y, new jrn(null, fdaeVar5));
                                    jtoVar.e(jsa.A, new jrn(null, new fdae() { // from class: esk
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            return Boolean.valueOf(esp.b(etvVar5, fdjxVar3));
                                        }
                                    }));
                                }
                                return fctx.a;
                            }
                        })) : icsVarC2.a(ics.e)).a(icsVar32), etvVar42, dwmVar, z, false, eudVar2, etvVar42.A, false, dopVar, escVar2).a(itf.a(ics.e, etvVar2, new ert(etvVar2))), iqpVar2, null), etvVar2.p, fdatVar, hmlVar2, 0);
                    }
                }
            }
        } else {
            icsVar2 = icsVar;
            iqpVar2 = iqpVar;
            hmlVar2 = hmlVarC;
            i8 = i;
            etvVar2 = etvVar;
            hmlVar2.s();
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            final etv etvVar5 = etvVar2;
            final int i23 = i8;
            final ics icsVar4 = icsVar2;
            hpxVarL.d = new fdat() { // from class: ero
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj5, Object obj6) {
                    ((Integer) obj6).intValue();
                    ics icsVar5 = icsVar4;
                    etv etvVar6 = etvVar5;
                    egc egcVar2 = egcVar;
                    dwm dwmVar3 = dwmVar;
                    dzo dzoVar2 = dzoVar;
                    boolean z13 = z;
                    dop dopVar2 = dopVar;
                    int i24 = i23;
                    float f2 = f;
                    esa esaVar2 = esaVar;
                    iqp iqpVar3 = iqpVar2;
                    ibx ibxVar2 = ibxVar;
                    icc iccVar2 = iccVar;
                    eaw eawVar3 = eawVar;
                    int i25 = i2;
                    erv.a(icsVar5, etvVar6, egcVar2, dwmVar3, dzoVar2, z13, dopVar2, i24, f2, esaVar2, iqpVar3, ibxVar2, iccVar2, eawVar3, fdavVar, (hml) obj5, hpy.a(i25 | 1), hpy.a(i3));
                    return fctx.a;
                }
            };
        }
    }
}
