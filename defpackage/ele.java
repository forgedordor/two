package defpackage;

import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierElement;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import com.android.vcard.VCardConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ele {
    /* JADX DEBUG: Class process forced to load method for inline: dpp.b(ics, dyb, dwm, boolean, boolean, dvj, ebk, boolean, dop):ics */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0270 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0289  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final ics icsVar, final emi emiVar, final ekj ekjVar, final egc egcVar, final dvj dvjVar, final boolean z, final dop dopVar, final ecq ecqVar, final eci eciVar, final fdap fdapVar, hml hmlVar, final int i, final int i2) {
        int i3;
        int i4;
        final emi emiVar2;
        hml hmlVar2;
        int i5;
        boolean z2;
        Object objS;
        Object objS2;
        Object obj;
        int i6;
        hmw hmwVar;
        boolean z3;
        boolean z4;
        emi emiVar3;
        fdee fdeeVar;
        ics lazyLayoutBeyondBoundsModifierElement;
        hml hmlVarC = hmlVar.c(708740370);
        if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != hmlVarC.D(emiVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i3 |= true != ((i & 512) == 0 ? hmlVarC.D(ekjVar) : hmlVarC.F(ekjVar)) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i3 |= true != hmlVarC.D(egcVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i3 |= true != hmlVarC.E(false) ? 8192 : 16384;
        }
        if ((i & 196608) == 0) {
            i3 |= true != hmlVarC.E(true) ? 65536 : 131072;
        }
        if ((i & 1572864) == 0) {
            i3 |= true != hmlVarC.D(dvjVar) ? 524288 : 1048576;
        }
        if ((i & 12582912) == 0) {
            i3 |= true != hmlVarC.E(z) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i) == 0) {
            i3 |= true != hmlVarC.D(dopVar) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((805306368 & i) == 0) {
            i3 |= true != hmlVarC.D(ecqVar) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (true != hmlVarC.D(eciVar) ? 2 : 4);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.F(fdapVar) ? 16 : 32;
        }
        if (hmlVarC.J(((306783379 & i3) == 306783378 && (i4 & 19) == 18) ? false : true, i3 & 1)) {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            int i7 = i3 >> 3;
            int i8 = i7 & 14;
            final hsf hsfVarA = hsc.a(fdapVar, hmlVarC);
            int i9 = i8 | (i4 & 112);
            int i10 = i3;
            int i11 = i4;
            hmw hmwVar2 = (hmw) hmlVarC;
            boolean z5 = (((i9 & 14) ^ 6) > 4 && hmlVarC.D(emiVar)) || (i9 & 6) == 4;
            Object objS3 = hmwVar2.S();
            if (z5) {
                i5 = i8;
            } else {
                i5 = i8;
                if (objS3 == hmk.a) {
                }
                int i12 = i5 | ((i10 >> 9) & 112);
                final fdee fdeeVar2 = (fdee) objS3;
                z2 = ((((i12 & 14) ^ 6) <= 4 && hmlVarC.D(emiVar)) || (i12 & 6) == 4) | ((((i12 & 112) ^ 48) > 32 && hmlVarC.E(false)) || (i12 & 48) == 32);
                objS = hmwVar2.S();
                if (z2 || objS == hmk.a) {
                    objS = new emn(emiVar);
                    hmwVar2.af(objS);
                }
                emn emnVar = (emn) objS;
                objS2 = hmwVar2.S();
                obj = hmk.a;
                if (objS2 == obj) {
                    objS2 = hob.a(fcyi.a, hmlVarC);
                    hmwVar2.af(objS2);
                }
                final fdjx fdjxVar = (fdjx) objS2;
                final iie iieVar = (iie) hmlVarC.e(jmh.d);
                final ere ereVar = ((Boolean) hmlVarC.e(jmh.q)).booleanValue() ? erf.a : null;
                i6 = (i10 & 524272) | ((i11 << 18) & 3670016) | ((i10 >> 6) & 29360128);
                boolean z6 = ((((i6 & 896) ^ 384) > 256 && hmlVarC.D(ekjVar)) || (i6 & 384) == 256) | ((((i6 & 112) ^ 48) <= 32 && hmlVarC.D(emiVar)) || (i6 & 48) == 32) | ((((i6 & 7168) ^ 3072) > 2048 && hmlVarC.D(egcVar)) || (i6 & 3072) == 2048);
                if (((57344 & i6) ^ 24576) <= 16384 || !hmlVarC.E(false)) {
                    boolean z7 = (i6 & 24576) == 16384;
                    boolean z8 = z6 | z7;
                    if (((458752 & i6) ^ 196608) > 131072) {
                        boolean z9 = hmlVarC.E(true) ? true : (i6 & 196608) == 131072;
                        boolean zD = z8 | z9 | ((((3670016 & i6) ^ 1572864) > 1048576 && hmlVarC.D(eciVar)) || (i6 & 1572864) == 1048576) | ((((29360128 & i6) ^ 12582912) > 8388608 && hmlVarC.D(ecqVar)) || (i6 & 12582912) == 8388608) | hmlVarC.D(iieVar);
                        Object objS4 = hmwVar2.S();
                        if (zD || objS4 == obj) {
                            hmwVar = hmwVar2;
                            z3 = false;
                            z4 = true;
                            fdat fdatVar = new fdat() { // from class: ekz
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Type inference failed for r11v12. Raw type applied. Possible types: E */
                                /* JADX DEBUG: Type inference failed for r12v13. Raw type applied. Possible types: E */
                                /* JADX DEBUG: Type inference failed for r16v8. Raw type applied. Possible types: E */
                                /* JADX DEBUG: Type inference failed for r20v11. Raw type applied. Possible types: E */
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:136:0x03e0  */
                                /* JADX WARN: Removed duplicated region for block: B:147:0x041e  */
                                /* JADX WARN: Removed duplicated region for block: B:189:0x04d8  */
                                /* JADX WARN: Removed duplicated region for block: B:192:0x04e4  */
                                /* JADX WARN: Removed duplicated region for block: B:195:0x04ed  */
                                /* JADX WARN: Removed duplicated region for block: B:20:0x00ae  */
                                /* JADX WARN: Removed duplicated region for block: B:217:0x0562  */
                                /* JADX WARN: Removed duplicated region for block: B:21:0x00cd  */
                                /* JADX WARN: Removed duplicated region for block: B:220:0x0568 A[ADDED_TO_REGION] */
                                /* JADX WARN: Removed duplicated region for block: B:223:0x0570  */
                                /* JADX WARN: Removed duplicated region for block: B:225:0x0579  */
                                /* JADX WARN: Removed duplicated region for block: B:235:0x05b1  */
                                /* JADX WARN: Removed duplicated region for block: B:238:0x05bb  */
                                /* JADX WARN: Removed duplicated region for block: B:239:0x05bd  */
                                /* JADX WARN: Removed duplicated region for block: B:245:0x05d5 A[LOOP:12: B:244:0x05d3->B:245:0x05d5, LOOP_END] */
                                /* JADX WARN: Removed duplicated region for block: B:248:0x05ef  */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x0138  */
                                /* JADX WARN: Removed duplicated region for block: B:25:0x0141  */
                                /* JADX WARN: Removed duplicated region for block: B:266:0x064c  */
                                /* JADX WARN: Removed duplicated region for block: B:282:0x06cf  */
                                /* JADX WARN: Removed duplicated region for block: B:290:0x070f  */
                                /* JADX WARN: Removed duplicated region for block: B:294:0x072d A[ADDED_TO_REGION] */
                                /* JADX WARN: Removed duplicated region for block: B:297:0x0732  */
                                /* JADX WARN: Removed duplicated region for block: B:29:0x015d A[Catch: all -> 0x077e, TryCatch #0 {all -> 0x077e, blocks: (B:27:0x014d, B:29:0x015d, B:33:0x016a, B:34:0x0172), top: B:304:0x014d }] */
                                /* JADX WARN: Removed duplicated region for block: B:34:0x0172 A[Catch: all -> 0x077e, TRY_LEAVE, TryCatch #0 {all -> 0x077e, blocks: (B:27:0x014d, B:29:0x015d, B:33:0x016a, B:34:0x0172), top: B:304:0x014d }] */
                                /* JADX WARN: Removed duplicated region for block: B:40:0x0195  */
                                /* JADX WARN: Removed duplicated region for block: B:43:0x01a8  */
                                /* JADX WARN: Removed duplicated region for block: B:46:0x01b0  */
                                /* JADX WARN: Removed duplicated region for block: B:49:0x01c3  */
                                /* JADX WARN: Removed duplicated region for block: B:55:0x0239  */
                                /* JADX WARN: Type inference failed for: r0v10, types: [java.util.List] */
                                /* JADX WARN: Type inference failed for: r7v11, types: [ixn, java.lang.Object] */
                                /* JADX WARN: Type inference failed for: r7v23, types: [ixn, java.lang.Object] */
                                @Override // defpackage.fdat
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final Object a(Object obj2, Object obj3) {
                                    emi emiVar4;
                                    long j;
                                    Object obj4;
                                    int i13;
                                    int length;
                                    int iB;
                                    emi emiVar5;
                                    hzg hzgVarA;
                                    int i14;
                                    fdap fdapVarK;
                                    hzg hzgVarB;
                                    int iB2;
                                    int iA;
                                    int iA2;
                                    int iC;
                                    emi emiVar6;
                                    int i15;
                                    int i16;
                                    int i17;
                                    int i18;
                                    boolean z10;
                                    int i19;
                                    int i20;
                                    int i21;
                                    int i22;
                                    int size;
                                    List list;
                                    int i23;
                                    int i24;
                                    int i25;
                                    int i26;
                                    hox hoxVar;
                                    List arrayList;
                                    int size2;
                                    int i27;
                                    int i28;
                                    int i29;
                                    int i30;
                                    elp elpVar;
                                    boolean z11;
                                    int size3;
                                    int i31;
                                    float f;
                                    int i32;
                                    elm elmVar;
                                    List list2;
                                    int i33;
                                    eln elnVar;
                                    int iMin;
                                    int i34;
                                    int i35;
                                    int i36;
                                    final eos eosVar = (eos) obj2;
                                    final kil kilVar = (kil) obj3;
                                    emi emiVar7 = emiVar;
                                    eqs.a(emiVar7.o);
                                    boolean z12 = emiVar7.b || eosVar.ev();
                                    ekj ekjVar2 = ekjVar;
                                    fdae fdaeVar = fdeeVar2;
                                    egc egcVar2 = egcVar;
                                    long j2 = kilVar.a;
                                    dlc.a(j2, dwm.a);
                                    int iEp = eosVar.ep(egcVar2.b(eosVar.q()));
                                    int iEp2 = eosVar.ep(egcVar2.c(eosVar.q()));
                                    egd egdVar = (egd) egcVar2;
                                    int iEp3 = eosVar.ep(egdVar.a);
                                    final int iEp4 = iEp3 + eosVar.ep(egdVar.b);
                                    final int i37 = iEp + iEp2;
                                    int i38 = iEp4 - iEp3;
                                    long jH = kim.h(j2, -i37, -iEp4);
                                    ekt ektVar = (ekt) fdaeVar.invoke();
                                    final ely elyVar = ektVar.a.b;
                                    try {
                                        if (ekjVar2.d != null) {
                                            emiVar4 = emiVar7;
                                            j = j2;
                                            if (kil.g(ekjVar2.b, jH) && ekjVar2.c == eosVar.ed()) {
                                                obj4 = ekjVar2.d;
                                                obj4.getClass();
                                            }
                                            i13 = elyVar.h;
                                            elu eluVar = (elu) obj4;
                                            length = eluVar.a.length;
                                            if (length == i13) {
                                                elyVar.h = length;
                                                ArrayList arrayList2 = elyVar.b;
                                                arrayList2.clear();
                                                arrayList2.add(new elv());
                                                elyVar.c = 0;
                                                elyVar.d = 0;
                                                elyVar.e = 0;
                                                elyVar.f = -1;
                                                elyVar.g.clear();
                                            }
                                            ecq ecqVar2 = ecqVar;
                                            int iEp5 = eosVar.ep(((ecn) ecqVar2).a);
                                            iB = ektVar.b();
                                            int iA3 = kil.a(j) - iEp4;
                                            emiVar5 = emiVar4;
                                            final elc elcVar = new elc(ektVar, eosVar, iEp5, emiVar5, iEp3, i38, (iEp << 32) | (iEp3 & 4294967295L));
                                            final eld eldVar = new eld(eluVar, iB, iEp5, elcVar, elyVar);
                                            fdap fdapVar2 = new fdap() { // from class: ela
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdap
                                                public final Object invoke(Object obj5) {
                                                    elx elxVarC = elyVar.c(((Integer) obj5).intValue());
                                                    int i39 = elxVarC.a;
                                                    List list3 = elxVarC.b;
                                                    ArrayList arrayList3 = new ArrayList(list3.size());
                                                    int size4 = list3.size();
                                                    int i40 = 0;
                                                    for (int i41 = 0; i41 < size4; i41++) {
                                                        eld eldVar2 = eldVar;
                                                        long j3 = ((eki) list3.get(i41)).a;
                                                        arrayList3.add(new fcti(Integer.valueOf(i39), new kil(eldVar2.c(i40, 1))));
                                                        i39++;
                                                        i40++;
                                                    }
                                                    return arrayList3;
                                                }
                                            };
                                            hzgVarA = hzf.a();
                                            List arrayList3 = null;
                                            if (hzgVarA == null) {
                                                i14 = i38;
                                                fdapVarK = hzgVarA.k();
                                            } else {
                                                i14 = i38;
                                                fdapVarK = null;
                                            }
                                            hzgVarB = hzf.b(hzgVarA);
                                            iB2 = emiVar5.b();
                                            elt eltVar = emiVar5.d;
                                            iA = eoj.a(ektVar, eltVar.b, iB2);
                                            if (iB2 != iA) {
                                                eltVar.c(iA);
                                                eltVar.c.c(iB2);
                                            }
                                            if (iA >= iB || iB <= 0) {
                                                iA2 = elyVar.a(iA);
                                                iC = emiVar5.c();
                                            } else {
                                                iA2 = elyVar.a(iB - 1);
                                                iC = 0;
                                            }
                                            hzf.e(hzgVarA, hzgVarB, fdapVarK);
                                            List listA = enj.a(ektVar, emiVar5.m, emiVar5.k);
                                            float fA = (eosVar.ev() && z12) ? emiVar5.p.a() : emiVar5.f;
                                            LazyLayoutItemAnimator lazyLayoutItemAnimator = emiVar5.j;
                                            final boolean zEv = eosVar.ev();
                                            elm elmVar2 = emiVar5.c;
                                            hox hoxVar2 = emiVar5.n;
                                            fdau fdauVar = new fdau() { // from class: elb
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdau
                                                public final Object a(Object obj5, Object obj6, Object obj7) {
                                                    int iIntValue = ((Integer) obj5).intValue();
                                                    int iIntValue2 = ((Integer) obj6).intValue();
                                                    int i39 = iIntValue + i37;
                                                    long j3 = kilVar.a;
                                                    return eosVar.ej(kim.c(j3, i39), kim.b(j3, iIntValue2 + iEp4), fcvp.a, (fdap) obj7);
                                                }
                                            };
                                            if (iEp3 < 0) {
                                                ebs.c("negative beforeContentPadding");
                                            }
                                            int i39 = -iEp3;
                                            if (i14 < 0) {
                                                ebs.c("negative afterContentPadding");
                                            }
                                            iie iieVar2 = iieVar;
                                            fdjx fdjxVar2 = fdjxVar;
                                            int i40 = iA3 + i14;
                                            eos eosVar2 = eosVar;
                                            int i41 = iA2;
                                            if (iB > 0) {
                                                int iD = kil.d(jH);
                                                int iC2 = kil.c(jH);
                                                lazyLayoutItemAnimator.e(0, iD, iC2, new ArrayList(), elcVar.e(), elcVar, true, zEv, length, z12, 0, 0, fdjxVar2, iieVar2);
                                                if (!zEv) {
                                                    long jA = lazyLayoutItemAnimator.a();
                                                    if (!kjg.e(jA, 0L)) {
                                                        iD = kim.c(jH, (int) (jA >> 32));
                                                        iC2 = kim.b(jH, (int) (jA & 4294967295L));
                                                    }
                                                }
                                                emiVar6 = emiVar5;
                                                elmVar = new elm(null, 0, false, 0.0f, fdauVar.a(Integer.valueOf(iD), Integer.valueOf(iC2), new fdap() { // from class: elh
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdap
                                                    public final Object invoke(Object obj5) {
                                                        return fctx.a;
                                                    }
                                                }), 0.0f, false, fdjxVar2, eosVar2, length, fdapVar2, fcvo.a, i39, i40, 0, dwm.a, i14, iEp5);
                                            } else {
                                                emiVar6 = emiVar5;
                                                int i42 = i14;
                                                LazyLayoutItemAnimator lazyLayoutItemAnimator2 = lazyLayoutItemAnimator;
                                                eos eosVar3 = eosVar2;
                                                int i43 = iB - 1;
                                                int iRound = Math.round(fA);
                                                int i44 = iC - iRound;
                                                if (i41 == 0) {
                                                    if (i44 < 0) {
                                                        iRound += i44;
                                                        i44 = 0;
                                                        i41 = 0;
                                                    } else {
                                                        i41 = 0;
                                                    }
                                                }
                                                fcuq fcuqVar = new fcuq();
                                                if (iEp5 < 0) {
                                                    i16 = iEp5;
                                                    i15 = i16;
                                                } else {
                                                    i15 = iEp5;
                                                    i16 = 0;
                                                }
                                                int i45 = i39 + i16;
                                                int i46 = i44 + i45;
                                                while (i46 < 0 && i41 > 0) {
                                                    float f2 = fA;
                                                    int i47 = i41 - 1;
                                                    LazyLayoutItemAnimator lazyLayoutItemAnimator3 = lazyLayoutItemAnimator2;
                                                    elp elpVarD = eldVar.d(i47);
                                                    i41 = i47;
                                                    fcuqVar.add(0, elpVarD);
                                                    i46 += elpVarD.d;
                                                    fA = f2;
                                                    lazyLayoutItemAnimator2 = lazyLayoutItemAnimator3;
                                                    fdauVar = fdauVar;
                                                }
                                                float f3 = fA;
                                                fdau fdauVar2 = fdauVar;
                                                LazyLayoutItemAnimator lazyLayoutItemAnimator4 = lazyLayoutItemAnimator2;
                                                if (i46 < i45) {
                                                    i17 = iRound - (i45 - i46);
                                                    i18 = i45;
                                                } else {
                                                    i17 = iRound;
                                                    i18 = i46;
                                                }
                                                int iF = fddu.f(i40, 0);
                                                int i48 = i18 - i45;
                                                int i49 = -i48;
                                                int i50 = i48;
                                                int i51 = i41;
                                                int i52 = 0;
                                                boolean z13 = false;
                                                while (i52 < fcuqVar.a) {
                                                    if (i49 >= iF) {
                                                        fcuqVar.d(i52);
                                                        z13 = true;
                                                    } else {
                                                        i51++;
                                                        i49 += ((elp) fcuqVar.get(i52)).d;
                                                        i52++;
                                                    }
                                                }
                                                boolean z14 = z13;
                                                int i53 = i51;
                                                while (i53 < iB && (i49 < iF || i49 <= 0 || fcuqVar.isEmpty())) {
                                                    z10 = z14;
                                                    elp elpVarD2 = eldVar.d(i53);
                                                    int i54 = iF;
                                                    eln[] elnVarArr = elpVarD2.b;
                                                    int i55 = i53;
                                                    if (elnVarArr.length == 0) {
                                                        break;
                                                    }
                                                    i53 = i55 + 1;
                                                    int i56 = elpVarD2.d;
                                                    i49 += i56;
                                                    if (i49 <= i45) {
                                                        i36 = i45;
                                                        if (elnVarArr[fcur.C(elnVarArr)].a != i43) {
                                                            i50 -= i56;
                                                            i41 = i53;
                                                            iF = i54;
                                                            i45 = i36;
                                                            z14 = true;
                                                        }
                                                    } else {
                                                        i36 = i45;
                                                    }
                                                    fcuqVar.add(elpVarD2);
                                                    iF = i54;
                                                    i45 = i36;
                                                    z14 = z10;
                                                }
                                                z10 = z14;
                                                if (i49 < iA3) {
                                                    int i57 = iA3 - i49;
                                                    i20 = i50 - i57;
                                                    while (i20 < iEp3 && i41 > 0) {
                                                        int i58 = i41 - 1;
                                                        int i59 = i49;
                                                        elp elpVarD3 = eldVar.d(i58);
                                                        fcuqVar.add(0, elpVarD3);
                                                        i20 += elpVarD3.d;
                                                        i49 = i59;
                                                        i57 = i57;
                                                        i41 = i58;
                                                    }
                                                    int i60 = i57;
                                                    i49 += i60;
                                                    i19 = i17 + i60;
                                                    if (i20 < 0) {
                                                        i19 += i20;
                                                        i49 += i20;
                                                        i20 = 0;
                                                    }
                                                } else {
                                                    i19 = i17;
                                                    i20 = i50;
                                                }
                                                float f4 = (Integer.signum(Math.round(f3)) != Integer.signum(i19) || Math.abs(Math.round(f3)) < Math.abs(i19)) ? f3 : i19;
                                                float f5 = f3 - f4;
                                                float f6 = 0.0f;
                                                if (zEv && i19 > i17 && f5 <= 0.0f) {
                                                    f6 = (i19 - i17) + f5;
                                                }
                                                float f7 = f6;
                                                if (i20 < 0) {
                                                    ebs.c("negative initial offset");
                                                }
                                                int i61 = -i20;
                                                elp elpVar2 = (elp) fcuqVar.a();
                                                eln elnVar2 = (eln) fcur.I(elpVar2.b);
                                                int i62 = elnVar2 != null ? elnVar2.a : 0;
                                                int i63 = i20;
                                                elp elpVar3 = (elp) fcuqVar.f();
                                                if (elpVar3 != null) {
                                                    eln[] elnVarArr2 = elpVar3.b;
                                                    i21 = i61;
                                                    int length2 = elnVarArr2.length;
                                                    eln elnVar3 = length2 == 0 ? null : elnVarArr2[length2 - 1];
                                                    i22 = elnVar3 != null ? elnVar3.a : 0;
                                                    size = listA.size();
                                                    list = null;
                                                    i23 = 0;
                                                    while (i23 < size) {
                                                        int i64 = size;
                                                        int iIntValue = ((Number) listA.get(i23)).intValue();
                                                        if (iIntValue < 0 || iIntValue >= i62) {
                                                            i35 = i23;
                                                        } else {
                                                            eldVar.b(iIntValue);
                                                            i35 = i23;
                                                            eln elnVarC = elcVar.c(iIntValue, 0, 1, eldVar.c(0, 1));
                                                            List arrayList4 = list == null ? new ArrayList() : list;
                                                            arrayList4.add(elnVarC);
                                                            list = arrayList4;
                                                        }
                                                        i23 = i35 + 1;
                                                        size = i64;
                                                    }
                                                    if (list == null) {
                                                        list = fcvo.a;
                                                    }
                                                    List list3 = list;
                                                    if (zEv || elmVar2 == null) {
                                                        i24 = i43;
                                                        i25 = i62;
                                                        i26 = i22;
                                                        hoxVar = hoxVar2;
                                                        arrayList = null;
                                                        if (arrayList == null) {
                                                            arrayList = fcvo.a;
                                                        }
                                                        size2 = listA.size();
                                                        i27 = 0;
                                                        while (i27 < size2) {
                                                            int iIntValue2 = ((Number) listA.get(i27)).intValue();
                                                            if (i26 + 1 > iIntValue2 || iIntValue2 >= iB) {
                                                                list2 = listA;
                                                                i33 = size2;
                                                            } else {
                                                                if (zEv) {
                                                                    int size4 = arrayList.size();
                                                                    int i65 = 0;
                                                                    while (i65 < size4) {
                                                                        list2 = listA;
                                                                        eln[] elnVarArr3 = ((elp) arrayList.get(i65)).b;
                                                                        i33 = size2;
                                                                        int length3 = elnVarArr3.length;
                                                                        int i66 = 0;
                                                                        while (i66 < length3) {
                                                                            int i67 = i66;
                                                                            if (elnVarArr3[i67].a != iIntValue2) {
                                                                                i66 = i67 + 1;
                                                                            }
                                                                        }
                                                                        i65++;
                                                                        size2 = i33;
                                                                        listA = list2;
                                                                    }
                                                                }
                                                                list2 = listA;
                                                                i33 = size2;
                                                                eldVar.b(iIntValue2);
                                                                eln elnVarC2 = elcVar.c(iIntValue2, 0, 1, eldVar.c(0, 1));
                                                                if (arrayList3 == null) {
                                                                    arrayList3 = new ArrayList();
                                                                }
                                                                List list4 = arrayList3;
                                                                list4.add(elnVarC2);
                                                                arrayList3 = list4;
                                                                i27++;
                                                                size2 = i33;
                                                                listA = list2;
                                                            }
                                                            i27++;
                                                            size2 = i33;
                                                            listA = list2;
                                                        }
                                                        if (arrayList3 == null) {
                                                            arrayList3 = fcvo.a;
                                                        }
                                                        List list5 = arrayList3;
                                                        if (iEp3 <= 0 || i15 < 0) {
                                                            i28 = fcuqVar.a;
                                                            i29 = i63;
                                                            elp elpVar4 = elpVar2;
                                                            i30 = 0;
                                                            while (i30 < i28) {
                                                                int i68 = ((elp) fcuqVar.get(i30)).d;
                                                                if (i29 == 0 || i68 > i29 || i30 == fcva.e(fcuqVar)) {
                                                                    break;
                                                                }
                                                                i29 -= i68;
                                                                i30++;
                                                                elpVar4 = (elp) fcuqVar.get(i30);
                                                            }
                                                            elpVar = elpVar4;
                                                        } else {
                                                            i29 = i63;
                                                            elpVar = elpVar2;
                                                        }
                                                        int iB3 = kil.b(jH);
                                                        int i69 = i29;
                                                        int iB4 = kim.b(jH, i49);
                                                        fcuq fcuqVarAh = fcuqVar;
                                                        if (!arrayList.isEmpty()) {
                                                            fcuqVarAh = fcva.ah(fcuqVar, arrayList);
                                                        }
                                                        z11 = i49 >= Math.min(iB4, iA3);
                                                        if (z11 && i21 != 0) {
                                                            ebs.d("non-zero firstLineScrollOffset");
                                                        }
                                                        elp elpVar5 = elpVar;
                                                        int i70 = i49;
                                                        i31 = 0;
                                                        int length4 = 0;
                                                        for (size3 = fcuqVarAh.size(); i31 < size3; size3 = size3) {
                                                            length4 += ((elp) fcuqVarAh.get(i31)).b.length;
                                                            i31++;
                                                        }
                                                        final ArrayList arrayList5 = new ArrayList(length4);
                                                        if (z11) {
                                                            int size5 = list3.size() - 1;
                                                            if (size5 >= 0) {
                                                                int i71 = i21;
                                                                while (true) {
                                                                    int i72 = size5 - 1;
                                                                    eln elnVar4 = (eln) list3.get(size5);
                                                                    eosVar2 = eosVar3;
                                                                    i71 -= elnVar4.g;
                                                                    elnVar4.l(i71, 0, iB3, iB4);
                                                                    arrayList5.add(elnVar4);
                                                                    if (i72 < 0) {
                                                                        break;
                                                                    }
                                                                    size5 = i72;
                                                                    eosVar3 = eosVar2;
                                                                }
                                                            } else {
                                                                eosVar2 = eosVar3;
                                                            }
                                                            int size6 = fcuqVarAh.size();
                                                            int i73 = i21;
                                                            for (int i74 = 0; i74 < size6; i74++) {
                                                                elp elpVar6 = (elp) fcuqVarAh.get(i74);
                                                                ell.a(arrayList5, elpVar6.a(i73, iB3, iB4));
                                                                i73 += elpVar6.d;
                                                            }
                                                            int size7 = list5.size();
                                                            for (int i75 = 0; i75 < size7; i75++) {
                                                                eln elnVar5 = (eln) list5.get(i75);
                                                                elnVar5.l(i73, 0, iB3, iB4);
                                                                arrayList5.add(elnVar5);
                                                                i73 += elnVar5.g;
                                                            }
                                                        } else {
                                                            if (!list3.isEmpty() || !list5.isEmpty()) {
                                                                ebs.c("no items");
                                                            }
                                                            int size8 = fcuqVarAh.size();
                                                            int[] iArr = new int[size8];
                                                            for (int i76 = 0; i76 < size8; i76++) {
                                                                iArr[i76] = ((elp) fcuqVarAh.get(i76)).c;
                                                            }
                                                            int[] iArr2 = new int[size8];
                                                            ecqVar2.b(eosVar3, iB4, iArr, iArr2);
                                                            fddq fddqVarP = fcur.P(iArr2);
                                                            int i77 = fddqVarP.a;
                                                            int i78 = fddqVarP.b;
                                                            int i79 = fddqVarP.c;
                                                            if ((i79 > 0 && i77 <= i78) || (i79 < 0 && i78 <= i77)) {
                                                                while (true) {
                                                                    int[] iArr3 = iArr2;
                                                                    ell.a(arrayList5, ((elp) fcuqVarAh.get(i77)).a(iArr2[i77], iB3, iB4));
                                                                    if (i77 == i78) {
                                                                        break;
                                                                    }
                                                                    i77 += i79;
                                                                    iArr2 = iArr3;
                                                                }
                                                            }
                                                            eosVar2 = eosVar3;
                                                        }
                                                        lazyLayoutItemAnimator4.e((int) f4, iB3, iB4, arrayList5, elcVar.e(), elcVar, true, zEv, length, z12, i69, i70, fdjxVar2, iieVar2);
                                                        if (zEv) {
                                                            long jA2 = lazyLayoutItemAnimator4.a();
                                                            f = f4;
                                                            if (!kjg.e(jA2, 0L)) {
                                                                iB3 = kim.c(jH, Math.max(iB3, (int) (jA2 >> 32)));
                                                                int iB5 = kim.b(jH, Math.max(iB4, (int) (jA2 & 4294967295L)));
                                                                if (iB5 != iB4) {
                                                                    int size9 = arrayList5.size();
                                                                    for (int i80 = 0; i80 < size9; i80++) {
                                                                        eln elnVar6 = (eln) arrayList5.get(i80);
                                                                        elnVar6.h = iB5;
                                                                        elnVar6.i = elnVar6.d + iB5;
                                                                    }
                                                                }
                                                                i32 = iB5;
                                                            }
                                                            int i81 = iB3;
                                                            final List listB = eqd.b(ereVar, arrayList5, cti.a, iEp3, i81, i32, new fdap() { // from class: eli
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.fdap
                                                                public final Object invoke(Object obj5) {
                                                                    int iIntValue3 = ((Integer) obj5).intValue();
                                                                    elq elqVar = eldVar;
                                                                    elqVar.b(iIntValue3);
                                                                    return elcVar.c(iIntValue3, 0, 1, elqVar.c(0, 1));
                                                                }
                                                            });
                                                            int i82 = i26;
                                                            final hox hoxVar3 = hoxVar;
                                                            elmVar = new elm(elpVar5, i69, i82 != i24 || i70 > iA3, f, fdauVar2.a(Integer.valueOf(i81), Integer.valueOf(i32), new fdap() { // from class: elj
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.fdap
                                                                public final Object invoke(Object obj5) {
                                                                    final List list6 = arrayList5;
                                                                    final List list7 = listB;
                                                                    final boolean z15 = zEv;
                                                                    ((iyk) obj5).x(new fdap() { // from class: elk
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.fdap
                                                                        public final Object invoke(Object obj6) {
                                                                            boolean z16;
                                                                            List list8 = list6;
                                                                            iyk iykVar = (iyk) obj6;
                                                                            int size10 = list8.size();
                                                                            int i83 = 0;
                                                                            while (true) {
                                                                                z16 = z15;
                                                                                if (i83 >= size10) {
                                                                                    break;
                                                                                }
                                                                                ((eln) list8.get(i83)).j(iykVar, z16);
                                                                                i83++;
                                                                            }
                                                                            List list9 = list7;
                                                                            int size11 = list9.size();
                                                                            for (int i84 = 0; i84 < size11; i84++) {
                                                                                ((eln) list9.get(i84)).j(iykVar, z16);
                                                                            }
                                                                            return fctx.a;
                                                                        }
                                                                    });
                                                                    eqs.a(hoxVar3);
                                                                    return fctx.a;
                                                                }
                                                            }), f7, z10, fdjxVar2, eosVar2, length, fdapVar2, eow.a(i25, i82, arrayList5, listB), i39, i40, iB, dwm.a, i42, i15);
                                                        } else {
                                                            f = f4;
                                                        }
                                                        i32 = iB4;
                                                        int i812 = iB3;
                                                        final List listB2 = eqd.b(ereVar, arrayList5, cti.a, iEp3, i812, i32, new fdap() { // from class: eli
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.fdap
                                                            public final Object invoke(Object obj5) {
                                                                int iIntValue3 = ((Integer) obj5).intValue();
                                                                elq elqVar = eldVar;
                                                                elqVar.b(iIntValue3);
                                                                return elcVar.c(iIntValue3, 0, 1, elqVar.c(0, 1));
                                                            }
                                                        });
                                                        int i822 = i26;
                                                        if (i822 != i24) {
                                                            final hox hoxVar32 = hoxVar;
                                                            elmVar = new elm(elpVar5, i69, i822 != i24 || i70 > iA3, f, fdauVar2.a(Integer.valueOf(i812), Integer.valueOf(i32), new fdap() { // from class: elj
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.fdap
                                                                public final Object invoke(Object obj5) {
                                                                    final List list6 = arrayList5;
                                                                    final List list7 = listB2;
                                                                    final boolean z15 = zEv;
                                                                    ((iyk) obj5).x(new fdap() { // from class: elk
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.fdap
                                                                        public final Object invoke(Object obj6) {
                                                                            boolean z16;
                                                                            List list8 = list6;
                                                                            iyk iykVar = (iyk) obj6;
                                                                            int size10 = list8.size();
                                                                            int i83 = 0;
                                                                            while (true) {
                                                                                z16 = z15;
                                                                                if (i83 >= size10) {
                                                                                    break;
                                                                                }
                                                                                ((eln) list8.get(i83)).j(iykVar, z16);
                                                                                i83++;
                                                                            }
                                                                            List list9 = list7;
                                                                            int size11 = list9.size();
                                                                            for (int i84 = 0; i84 < size11; i84++) {
                                                                                ((eln) list9.get(i84)).j(iykVar, z16);
                                                                            }
                                                                            return fctx.a;
                                                                        }
                                                                    });
                                                                    eqs.a(hoxVar32);
                                                                    return fctx.a;
                                                                }
                                                            }), f7, z10, fdjxVar2, eosVar2, length, fdapVar2, eow.a(i25, i822, arrayList5, listB2), i39, i40, iB, dwm.a, i42, i15);
                                                        }
                                                    } else {
                                                        List list6 = elmVar2.i;
                                                        if (!list6.isEmpty()) {
                                                            int size10 = list6.size() - 1;
                                                            while (size10 >= 0) {
                                                                i25 = i62;
                                                                if (((eln) list6.get(size10)).a > i22 && (size10 == 0 || ((eln) list6.get(size10 - 1)).a <= i22)) {
                                                                    elnVar = (eln) list6.get(size10);
                                                                    break;
                                                                }
                                                                size10--;
                                                                i62 = i25;
                                                            }
                                                            i25 = i62;
                                                            elnVar = null;
                                                            eln elnVar7 = (eln) fcva.S(list6);
                                                            elp elpVar7 = (elp) fcva.T(fcuqVar);
                                                            int i83 = elpVar7 != null ? elpVar7.a + 1 : 0;
                                                            if (elnVar == null || (i34 = elnVar.a) > (iMin = Math.min(elnVar7.a, i43))) {
                                                                i24 = i43;
                                                            } else {
                                                                hoxVar = hoxVar2;
                                                                arrayList = null;
                                                                while (true) {
                                                                    i24 = i43;
                                                                    if (arrayList != null) {
                                                                        int size11 = arrayList.size();
                                                                        i26 = i22;
                                                                        int i84 = 0;
                                                                        while (i84 < size11) {
                                                                            int i85 = size11;
                                                                            eln[] elnVarArr4 = ((elp) arrayList.get(i84)).b;
                                                                            int i86 = i84;
                                                                            int length5 = elnVarArr4.length;
                                                                            int i87 = 0;
                                                                            while (i87 < length5) {
                                                                                int i88 = i87;
                                                                                if (elnVarArr4[i88].a == i34) {
                                                                                    break;
                                                                                }
                                                                                i87 = i88 + 1;
                                                                            }
                                                                            i84 = i86 + 1;
                                                                            size11 = i85;
                                                                        }
                                                                    } else {
                                                                        i26 = i22;
                                                                    }
                                                                    if (arrayList == null) {
                                                                        arrayList = new ArrayList();
                                                                    }
                                                                    arrayList.add(eldVar.d(i83));
                                                                    i83++;
                                                                    if (i34 == iMin) {
                                                                        break;
                                                                    }
                                                                    i34++;
                                                                    i43 = i24;
                                                                    i22 = i26;
                                                                }
                                                                if (arrayList == null) {
                                                                }
                                                                size2 = listA.size();
                                                                i27 = 0;
                                                                while (i27 < size2) {
                                                                }
                                                                if (arrayList3 == null) {
                                                                }
                                                                List list52 = arrayList3;
                                                                if (iEp3 <= 0) {
                                                                    i28 = fcuqVar.a;
                                                                    i29 = i63;
                                                                    elp elpVar42 = elpVar2;
                                                                    i30 = 0;
                                                                    while (i30 < i28) {
                                                                    }
                                                                    elpVar = elpVar42;
                                                                    int iB32 = kil.b(jH);
                                                                    int i692 = i29;
                                                                    int iB42 = kim.b(jH, i49);
                                                                    fcuq fcuqVarAh2 = fcuqVar;
                                                                    if (!arrayList.isEmpty()) {
                                                                    }
                                                                    if (i49 >= Math.min(iB42, iA3)) {
                                                                    }
                                                                    if (z11) {
                                                                        ebs.d("non-zero firstLineScrollOffset");
                                                                    }
                                                                    elp elpVar52 = elpVar;
                                                                    int i702 = i49;
                                                                    i31 = 0;
                                                                    int length42 = 0;
                                                                    while (i31 < size3) {
                                                                    }
                                                                    final List arrayList52 = new ArrayList(length42);
                                                                    if (z11) {
                                                                    }
                                                                    lazyLayoutItemAnimator4.e((int) f4, iB32, iB42, arrayList52, elcVar.e(), elcVar, true, zEv, length, z12, i692, i702, fdjxVar2, iieVar2);
                                                                    if (zEv) {
                                                                    }
                                                                    i32 = iB42;
                                                                    int i8122 = iB32;
                                                                    final List listB22 = eqd.b(ereVar, arrayList52, cti.a, iEp3, i8122, i32, new fdap() { // from class: eli
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.fdap
                                                                        public final Object invoke(Object obj5) {
                                                                            int iIntValue3 = ((Integer) obj5).intValue();
                                                                            elq elqVar = eldVar;
                                                                            elqVar.b(iIntValue3);
                                                                            return elcVar.c(iIntValue3, 0, 1, elqVar.c(0, 1));
                                                                        }
                                                                    });
                                                                    int i8222 = i26;
                                                                }
                                                            }
                                                        }
                                                        i26 = i22;
                                                        hoxVar = hoxVar2;
                                                        arrayList = null;
                                                        if (arrayList == null) {
                                                        }
                                                        size2 = listA.size();
                                                        i27 = 0;
                                                        while (i27 < size2) {
                                                        }
                                                        if (arrayList3 == null) {
                                                        }
                                                        List list522 = arrayList3;
                                                        if (iEp3 <= 0) {
                                                        }
                                                    }
                                                } else {
                                                    i21 = i61;
                                                }
                                                size = listA.size();
                                                list = null;
                                                i23 = 0;
                                                while (i23 < size) {
                                                }
                                                if (list == null) {
                                                }
                                                List list32 = list;
                                                if (zEv) {
                                                    i24 = i43;
                                                    i25 = i62;
                                                    i26 = i22;
                                                    hoxVar = hoxVar2;
                                                    arrayList = null;
                                                    if (arrayList == null) {
                                                    }
                                                    size2 = listA.size();
                                                    i27 = 0;
                                                    while (i27 < size2) {
                                                    }
                                                    if (arrayList3 == null) {
                                                    }
                                                    List list5222 = arrayList3;
                                                    if (iEp3 <= 0) {
                                                    }
                                                }
                                            }
                                            emi emiVar8 = emiVar6;
                                            emiVar8.f(elmVar, eosVar2.ev(), false);
                                            eke ekeVar = emiVar8.q;
                                            return elmVar;
                                        }
                                        emiVar4 = emiVar7;
                                        j = j2;
                                        iB2 = emiVar5.b();
                                        elt eltVar2 = emiVar5.d;
                                        iA = eoj.a(ektVar, eltVar2.b, iB2);
                                        if (iB2 != iA) {
                                        }
                                        if (iA >= iB) {
                                            iA2 = elyVar.a(iA);
                                            iC = emiVar5.c();
                                        }
                                        hzf.e(hzgVarA, hzgVarB, fdapVarK);
                                        List listA2 = enj.a(ektVar, emiVar5.m, emiVar5.k);
                                        if (eosVar.ev()) {
                                        }
                                        LazyLayoutItemAnimator lazyLayoutItemAnimator5 = emiVar5.j;
                                        final boolean zEv2 = eosVar.ev();
                                        elm elmVar22 = emiVar5.c;
                                        hox hoxVar22 = emiVar5.n;
                                        fdau fdauVar3 = new fdau() { // from class: elb
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdau
                                            public final Object a(Object obj5, Object obj6, Object obj7) {
                                                int iIntValue3 = ((Integer) obj5).intValue();
                                                int iIntValue22 = ((Integer) obj6).intValue();
                                                int i392 = iIntValue3 + i37;
                                                long j3 = kilVar.a;
                                                return eosVar.ej(kim.c(j3, i392), kim.b(j3, iIntValue22 + iEp4), fcvp.a, (fdap) obj7);
                                            }
                                        };
                                        if (iEp3 < 0) {
                                        }
                                        int i392 = -iEp3;
                                        if (i14 < 0) {
                                        }
                                        iie iieVar22 = iieVar;
                                        fdjx fdjxVar22 = fdjxVar;
                                        int i402 = iA3 + i14;
                                        eos eosVar22 = eosVar;
                                        int i412 = iA2;
                                        if (iB > 0) {
                                        }
                                        emi emiVar82 = emiVar6;
                                        emiVar82.f(elmVar, eosVar22.ev(), false);
                                        eke ekeVar2 = emiVar82.q;
                                        return elmVar;
                                    } catch (Throwable th) {
                                        hzf.e(hzgVarA, hzgVarB, fdapVarK);
                                        throw th;
                                    }
                                    ekjVar2.b = jH;
                                    ekjVar2.c = eosVar.ed();
                                    Object objA = ekjVar2.a.a(eosVar, new kil(jH));
                                    ekjVar2.d = (elu) objA;
                                    obj4 = objA;
                                    i13 = elyVar.h;
                                    elu eluVar2 = (elu) obj4;
                                    length = eluVar2.a.length;
                                    if (length == i13) {
                                    }
                                    ecq ecqVar22 = ecqVar;
                                    int iEp52 = eosVar.ep(((ecn) ecqVar22).a);
                                    iB = ektVar.b();
                                    int iA32 = kil.a(j) - iEp4;
                                    emiVar5 = emiVar4;
                                    final elo elcVar2 = new elc(ektVar, eosVar, iEp52, emiVar5, iEp3, i38, (iEp << 32) | (iEp3 & 4294967295L));
                                    final elq eldVar2 = new eld(eluVar2, iB, iEp52, elcVar2, elyVar);
                                    fdap fdapVar22 = new fdap() { // from class: ela
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj5) {
                                            elx elxVarC = elyVar.c(((Integer) obj5).intValue());
                                            int i393 = elxVarC.a;
                                            List list33 = elxVarC.b;
                                            ArrayList arrayList32 = new ArrayList(list33.size());
                                            int size42 = list33.size();
                                            int i403 = 0;
                                            for (int i413 = 0; i413 < size42; i413++) {
                                                eld eldVar22 = eldVar2;
                                                long j3 = ((eki) list33.get(i413)).a;
                                                arrayList32.add(new fcti(Integer.valueOf(i393), new kil(eldVar22.c(i403, 1))));
                                                i393++;
                                                i403++;
                                            }
                                            return arrayList32;
                                        }
                                    };
                                    hzgVarA = hzf.a();
                                    List arrayList32 = null;
                                    if (hzgVarA == null) {
                                    }
                                    hzgVarB = hzf.b(hzgVarA);
                                }
                            };
                            emiVar3 = emiVar;
                            fdeeVar = fdeeVar2;
                            hmwVar.af(fdatVar);
                            objS4 = fdatVar;
                        } else {
                            emiVar3 = emiVar;
                            fdeeVar = fdeeVar2;
                            hmwVar = hmwVar2;
                            z3 = false;
                            z4 = true;
                        }
                        fdat fdatVar2 = (fdat) objS4;
                        dwm dwmVar = dwm.a;
                        if (z) {
                            hmlVarC.v(27341124);
                            if ((((i7 & 14) ^ 6) <= 4 || !hmlVarC.D(emiVar3)) && (i7 & 6) != 4) {
                                z4 = z3;
                            }
                            Object objS5 = hmwVar.S();
                            if (z4 || objS5 == obj) {
                                objS5 = new ekk(emiVar3);
                                hmwVar.af(objS5);
                            }
                            lazyLayoutBeyondBoundsModifierElement = new LazyLayoutBeyondBoundsModifierElement((ekk) objS5, emiVar3.k, z3, dwmVar);
                            hmwVar.ab();
                        } else {
                            hmlVarC.v(27636368);
                            hmwVar.ab();
                            lazyLayoutBeyondBoundsModifierElement = ics.e;
                        }
                        fdee fdeeVar3 = fdeeVar;
                        ics icsVarA = epu.c(icsVar.a(emiVar3.h).a(emiVar3.i), fdeeVar, emnVar, dwmVar, z, false).a(lazyLayoutBeyondBoundsModifierElement).a(emiVar3.j.c);
                        emi emiVar4 = emiVar3;
                        ics icsVarA2 = dpp.a(icsVarA, emiVar4, dwmVar, z, false, dvjVar, emiVar4.r, false, dopVar, null);
                        emiVar2 = emiVar4;
                        hmlVar2 = hmlVarC;
                        eor.a(fdeeVar3, icsVarA2, emiVar2.l, fdatVar2, hmlVar2, 0);
                    }
                }
            }
            hqr hqrVar = hqr.a;
            fdae fdaeVar = new fdae() { // from class: eku
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return new ekq((fdap) hsfVarA.a());
                }
            };
            hxn hxnVar = hrp.a;
            final hnt hntVar = new hnt(fdaeVar, hqrVar);
            final hnt hntVar2 = new hnt(new fdae() { // from class: ekv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    ekq ekqVar = (ekq) hntVar.a();
                    emi emiVar5 = emiVar;
                    return new ekt(emiVar5, ekqVar, new eqr(emiVar5.d.c.a(), ekqVar));
                }
            }, hqrVar);
            objS3 = new fdca(hntVar2) { // from class: ekw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdca, defpackage.fdee
                public final Object a() {
                    return ((hsf) this.g).a();
                }
            };
            hmwVar2.af(objS3);
            int i122 = i5 | ((i10 >> 9) & 112);
            final fdae fdeeVar22 = (fdee) objS3;
            if (((i122 & 14) ^ 6) <= 4) {
                if (((i122 & 112) ^ 48) > 32) {
                    z2 = ((((i122 & 14) ^ 6) <= 4 && hmlVarC.D(emiVar)) || (i122 & 6) == 4) | ((((i122 & 112) ^ 48) > 32 && hmlVarC.E(false)) || (i122 & 48) == 32);
                    objS = hmwVar2.S();
                    if (z2) {
                        objS = new emn(emiVar);
                        hmwVar2.af(objS);
                        emn emnVar2 = (emn) objS;
                        objS2 = hmwVar2.S();
                        obj = hmk.a;
                        if (objS2 == obj) {
                        }
                        final fdjx fdjxVar2 = (fdjx) objS2;
                        final iie iieVar2 = (iie) hmlVarC.e(jmh.d);
                        final ere ereVar2 = ((Boolean) hmlVarC.e(jmh.q)).booleanValue() ? erf.a : null;
                        i6 = (i10 & 524272) | ((i11 << 18) & 3670016) | ((i10 >> 6) & 29360128);
                        if (((i6 & 112) ^ 48) <= 32) {
                            if (((i6 & 896) ^ 384) > 256) {
                                if (((i6 & 7168) ^ 3072) > 2048) {
                                    boolean z62 = ((((i6 & 896) ^ 384) > 256 && hmlVarC.D(ekjVar)) || (i6 & 384) == 256) | ((((i6 & 112) ^ 48) <= 32 && hmlVarC.D(emiVar)) || (i6 & 48) == 32) | ((((i6 & 7168) ^ 3072) > 2048 && hmlVarC.D(egcVar)) || (i6 & 3072) == 2048);
                                    if (((57344 & i6) ^ 24576) <= 16384) {
                                    }
                                    if ((i6 & 24576) == 16384) {
                                    }
                                    boolean z82 = z62 | z7;
                                    if (((458752 & i6) ^ 196608) > 131072) {
                                    }
                                } else {
                                    boolean z622 = ((((i6 & 896) ^ 384) > 256 && hmlVarC.D(ekjVar)) || (i6 & 384) == 256) | ((((i6 & 112) ^ 48) <= 32 && hmlVarC.D(emiVar)) || (i6 & 48) == 32) | ((((i6 & 7168) ^ 3072) > 2048 && hmlVarC.D(egcVar)) || (i6 & 3072) == 2048);
                                    if (((57344 & i6) ^ 24576) <= 16384) {
                                    }
                                    if ((i6 & 24576) == 16384) {
                                    }
                                    boolean z822 = z622 | z7;
                                    if (((458752 & i6) ^ 196608) > 131072) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    z2 = ((((i122 & 14) ^ 6) <= 4 && hmlVarC.D(emiVar)) || (i122 & 6) == 4) | ((((i122 & 112) ^ 48) > 32 && hmlVarC.E(false)) || (i122 & 48) == 32);
                    objS = hmwVar2.S();
                    if (z2) {
                    }
                }
            }
        } else {
            emiVar2 = emiVar;
            hmlVar2 = hmlVarC;
            hmlVar2.s();
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: eky
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    hml hmlVar3 = (hml) obj2;
                    ((Integer) obj3).intValue();
                    ics icsVar2 = icsVar;
                    emi emiVar5 = emiVar2;
                    ekj ekjVar2 = ekjVar;
                    egc egcVar2 = egcVar;
                    dvj dvjVar2 = dvjVar;
                    boolean z10 = z;
                    dop dopVar2 = dopVar;
                    ecq ecqVar2 = ecqVar;
                    eci eciVar2 = eciVar;
                    int i13 = i;
                    ele.a(icsVar2, emiVar5, ekjVar2, egcVar2, dvjVar2, z10, dopVar2, ecqVar2, eciVar2, fdapVar, hmlVar3, hpy.a(i13 | 1), hpy.a(i2));
                    return fctx.a;
                }
            };
        }
    }
}
