package defpackage;

import androidx.compose.foundation.selection.TriStateToggleableElement;
import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gbv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c0, code lost:
    
        if (r15 == 2) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e3, code lost:
    
        if (r13 == 2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00eb, code lost:
    
        throw new defpackage.fctg();
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a0  */
    /* JADX WARN: Type inference failed for: r16v2, types: [dew, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r16v3, types: [dew, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(boolean z, final jue jueVar, final ics icsVar, final gbn gbnVar, final ind indVar, final ind indVar2, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        final boolean z2;
        float f;
        int iOrdinal;
        float f2;
        final hsf hsfVarF;
        int iOrdinal2;
        float f3;
        int iOrdinal3;
        final hsf hsfVarF2;
        Object objS;
        Object obj;
        final gbm gbmVar;
        final hsf hsfVarB;
        long j;
        long j2;
        boolean z3;
        hsf hsfVarA;
        final hsf hsfVar;
        Object obj2;
        hmw hmwVar;
        long j3;
        boolean z4;
        hsf hsfVarA2;
        boolean zD;
        Object objS2;
        int i3;
        long j4;
        int i4 = i & 6;
        hml hmlVarC = hmlVar.c(-891330208);
        if (i4 == 0) {
            i2 = (true != hmlVarC.E(z) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.B(jueVar.ordinal()) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(gbnVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.F(indVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.F(indVar2) ? 65536 : 131072;
        }
        if (hmlVarC.J((74899 & i2) != 74898, i2 & 1)) {
            dhk dhkVarD = dhy.d(jueVar, null, hmlVarC, (i2 >> 3) & 14, 2);
            dew dewVarB = gpg.b(1, hmlVarC);
            gbu gbuVar = new gbu(dewVarB);
            dib dibVar = diu.a;
            jue jueVar2 = (jue) dhkVarD.e();
            hmlVarC.v(-768316570);
            int iOrdinal4 = jueVar2.ordinal();
            float f4 = 0.0f;
            if (iOrdinal4 != 0) {
                if (iOrdinal4 == 1) {
                    f = 0.0f;
                    hmw hmwVar2 = (hmw) hmlVarC;
                    hmwVar2.ab();
                    Float fValueOf = Float.valueOf(f);
                    jue jueVar3 = (jue) dhkVarD.f();
                    hmlVarC.v(-768316570);
                    iOrdinal = jueVar3.ordinal();
                    if (iOrdinal == 0) {
                        f2 = 1.0f;
                        hmwVar2.ab();
                        hsfVarF = dhy.f(dhkVarD, fValueOf, Float.valueOf(f2), gbuVar.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 0);
                        gbt gbtVar = new gbt(dewVarB);
                        jue jueVar4 = (jue) dhkVarD.e();
                        hmlVarC.v(1840054703);
                        iOrdinal2 = jueVar4.ordinal();
                        if (iOrdinal2 == 0 && iOrdinal2 != 1) {
                            if (iOrdinal2 == 2) {
                                f3 = 1.0f;
                            }
                            throw new fctg();
                        }
                        f3 = 0.0f;
                        hmwVar2.ab();
                        Float fValueOf2 = Float.valueOf(f3);
                        jue jueVar5 = (jue) dhkVarD.f();
                        hmlVarC.v(1840054703);
                        iOrdinal3 = jueVar5.ordinal();
                        if (iOrdinal3 != 0 && iOrdinal3 != 1) {
                            if (iOrdinal3 == 2) {
                                f4 = 1.0f;
                            }
                            throw new fctg();
                        }
                        hmwVar2.ab();
                        hsfVarF2 = dhy.f(dhkVarD, fValueOf2, Float.valueOf(f4), gbtVar.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 0);
                        objS = hmwVar2.S();
                        obj = hmk.a;
                        if (objS == obj) {
                            objS = new gbm(null);
                            hmwVar2.af(objS);
                        }
                        gbmVar = (gbm) objS;
                        hsfVarB = dcs.b(jueVar != jue.b ? gbnVar.b : gbnVar.a, gbn.a(jueVar, hmlVarC), hmlVarC, 0, 12);
                        if (z) {
                            int iOrdinal5 = jueVar.ordinal();
                            if (iOrdinal5 == 0) {
                                j = gbnVar.e;
                            } else if (iOrdinal5 == 1) {
                                j = gbnVar.f;
                            } else {
                                if (iOrdinal5 != 2) {
                                    throw new fctg();
                                }
                                j = gbnVar.g;
                            }
                            j2 = j;
                            z3 = false;
                        } else {
                            int iOrdinal6 = jueVar.ordinal();
                            if (iOrdinal6 == 0) {
                                j4 = gbnVar.c;
                                j2 = j4;
                                z3 = true;
                            } else if (iOrdinal6 != 1) {
                                if (iOrdinal6 != 2) {
                                    throw new fctg();
                                }
                                j4 = gbnVar.c;
                                j2 = j4;
                                z3 = true;
                            } else {
                                j4 = gbnVar.d;
                                j2 = j4;
                                z3 = true;
                            }
                        }
                        if (z3) {
                            hmlVar2 = hmlVarC;
                            hmlVar2.v(496141925);
                            hsfVarA = hsc.a(new ije(j2), hmlVar2);
                            hmwVar2.ab();
                        } else {
                            hmlVarC.v(496051715);
                            hsfVarA = dcs.b(j2, gbn.a(jueVar, hmlVarC), hmlVarC, 0, 12);
                            hmlVar2 = hmlVarC;
                            hmwVar2.ab();
                        }
                        hsfVar = hsfVarA;
                        if (z) {
                            obj2 = obj;
                            hmwVar = hmwVar2;
                            int iOrdinal7 = jueVar.ordinal();
                            if (iOrdinal7 == 0) {
                                j3 = gbnVar.j;
                            } else if (iOrdinal7 == 1) {
                                j3 = gbnVar.k;
                            } else {
                                if (iOrdinal7 != 2) {
                                    throw new fctg();
                                }
                                j3 = gbnVar.l;
                            }
                            z4 = false;
                        } else {
                            int iOrdinal8 = jueVar.ordinal();
                            if (iOrdinal8 == 0) {
                                obj2 = obj;
                                hmwVar = hmwVar2;
                                j3 = gbnVar.h;
                                z4 = true;
                            } else if (iOrdinal8 != 1) {
                                if (iOrdinal8 != 2) {
                                    throw new fctg();
                                }
                                obj2 = obj;
                                hmwVar = hmwVar2;
                                j3 = gbnVar.h;
                                z4 = true;
                            } else {
                                obj2 = obj;
                                hmwVar = hmwVar2;
                                j3 = gbnVar.i;
                                z4 = true;
                            }
                        }
                        if (z4) {
                            hmlVar2.v(633321768);
                            hsfVarA2 = hsc.a(new ije(j3), hmlVar2);
                            hmwVar.ab();
                        } else {
                            hmlVar2.v(633231558);
                            hml hmlVar3 = hmlVar2;
                            hsfVarA2 = dcs.b(j3, gbn.a(jueVar, hmlVar2), hmlVar3, 0, 12);
                            hmlVar2 = hmlVar3;
                            hmwVar.ab();
                        }
                        ics icsVarH = egq.h(egq.z(icsVar, ibw.e, 2), 20.0f);
                        zD = hmlVar2.D(hsfVar) | hmlVar2.D(hsfVarA2) | hmlVar2.F(indVar2) | hmlVar2.D(hsfVarB) | hmlVar2.D(hsfVarF) | hmlVar2.D(hsfVarF2) | hmlVar2.F(indVar);
                        objS2 = hmwVar.S();
                        if (!zD || objS2 == obj2) {
                            final hsf hsfVar2 = hsfVarA2;
                            i3 = 0;
                            fdap fdapVar = new fdap() { // from class: gbo
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj3) {
                                    imz imzVar = (imz) obj3;
                                    long j5 = ((ije) hsfVar.a()).i;
                                    long j6 = ((ije) hsfVar2.a()).i;
                                    float fEn = imzVar.en(2.0f);
                                    long jB = imzVar.b() >> 32;
                                    boolean zA = fcts.a(j5, j6);
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) jB);
                                    if (zA) {
                                        imy.o(imzVar, j5, 0L, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(fEn) << 32) | (Float.floatToRawIntBits(fEn) & 4294967295L), inc.a, 0.0f, 226);
                                    } else {
                                        ind indVar3 = indVar2;
                                        float f5 = indVar3.a;
                                        float f6 = f5 / 2.0f;
                                        long jFloatToRawIntBits = Float.floatToRawIntBits(f5);
                                        long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat - (f5 + f5));
                                        float fMax = Math.max(0.0f, fEn - f5);
                                        imy.o(imzVar, j5, (jFloatToRawIntBits << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), (jFloatToRawIntBits2 << 32) | (Float.floatToRawIntBits(r12) & 4294967295L), (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L), inc.a, 0.0f, 224);
                                        long jFloatToRawIntBits3 = Float.floatToRawIntBits(f6) & 4294967295L;
                                        float f7 = fEn - f6;
                                        imzVar = imzVar;
                                        imy.o(imzVar, j6, jFloatToRawIntBits3 | (Float.floatToRawIntBits(f6) << 32), (Float.floatToRawIntBits(fIntBitsToFloat - f5) << 32) | (Float.floatToRawIntBits(r18) & 4294967295L), (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(f7) & 4294967295L), indVar3, 0.0f, 224);
                                    }
                                    gbm gbmVar2 = gbmVar;
                                    ind indVar4 = indVar;
                                    hsf hsfVar3 = hsfVarF2;
                                    hsf hsfVar4 = hsfVarF;
                                    long j7 = ((ije) hsfVarB.a()).i;
                                    float fFloatValue = ((Number) hsfVar4.a()).floatValue();
                                    float fFloatValue2 = ((Number) hsfVar3.a()).floatValue();
                                    long jB2 = imzVar.b() >> 32;
                                    float fB = kjx.b(0.4f, 0.5f, fFloatValue2);
                                    float fB2 = kjx.b(0.7f, 0.5f, fFloatValue2);
                                    float fB3 = kjx.b(0.5f, 0.5f, fFloatValue2);
                                    float fB4 = kjx.b(0.3f, 0.5f, fFloatValue2);
                                    ikd ikdVar = gbmVar2.a;
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) jB2);
                                    ikdVar.l();
                                    ikdVar.f(0.2f * fIntBitsToFloat2, fB3 * fIntBitsToFloat2);
                                    ikdVar.e(fB * fIntBitsToFloat2, fB2 * fIntBitsToFloat2);
                                    ikdVar.e(0.8f * fIntBitsToFloat2, fIntBitsToFloat2 * fB4);
                                    iim iimVar = gbmVar2.c;
                                    iimVar.b(ikdVar, false);
                                    ikd ikdVar2 = gbmVar2.b;
                                    ikdVar2.l();
                                    iimVar.c(0.0f, iimVar.a() * fFloatValue, ikdVar2);
                                    imy.h(imzVar, ikdVar2, j7, indVar4, 52);
                                    return fctx.a;
                                }
                            };
                            hmwVar.af(fdapVar);
                            objS2 = fdapVar;
                        } else {
                            i3 = 0;
                        }
                        dlb.a(icsVarH, (fdap) objS2, hmlVar2, i3);
                        z2 = z4;
                    } else if (iOrdinal == 1) {
                        f2 = 0.0f;
                        hmwVar2.ab();
                        hsfVarF = dhy.f(dhkVarD, fValueOf, Float.valueOf(f2), gbuVar.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 0);
                        gbt gbtVar2 = new gbt(dewVarB);
                        jue jueVar42 = (jue) dhkVarD.e();
                        hmlVarC.v(1840054703);
                        iOrdinal2 = jueVar42.ordinal();
                        if (iOrdinal2 == 0) {
                        }
                        f3 = 0.0f;
                        hmwVar2.ab();
                        Float fValueOf22 = Float.valueOf(f3);
                        jue jueVar52 = (jue) dhkVarD.f();
                        hmlVarC.v(1840054703);
                        iOrdinal3 = jueVar52.ordinal();
                        if (iOrdinal3 != 0) {
                            if (iOrdinal3 == 2) {
                            }
                            throw new fctg();
                        }
                        hmwVar2.ab();
                        hsfVarF2 = dhy.f(dhkVarD, fValueOf22, Float.valueOf(f4), gbtVar2.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 0);
                        objS = hmwVar2.S();
                        obj = hmk.a;
                        if (objS == obj) {
                        }
                        gbmVar = (gbm) objS;
                        hsfVarB = dcs.b(jueVar != jue.b ? gbnVar.b : gbnVar.a, gbn.a(jueVar, hmlVarC), hmlVarC, 0, 12);
                        if (z) {
                        }
                        if (z3) {
                        }
                        hsfVar = hsfVarA;
                        if (z) {
                        }
                        if (z4) {
                        }
                        ics icsVarH2 = egq.h(egq.z(icsVar, ibw.e, 2), 20.0f);
                        zD = hmlVar2.D(hsfVar) | hmlVar2.D(hsfVarA2) | hmlVar2.F(indVar2) | hmlVar2.D(hsfVarB) | hmlVar2.D(hsfVarF) | hmlVar2.D(hsfVarF2) | hmlVar2.F(indVar);
                        objS2 = hmwVar.S();
                        if (zD) {
                            final hsf hsfVar22 = hsfVarA2;
                            i3 = 0;
                            fdap fdapVar2 = new fdap() { // from class: gbo
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj3) {
                                    imz imzVar = (imz) obj3;
                                    long j5 = ((ije) hsfVar.a()).i;
                                    long j6 = ((ije) hsfVar22.a()).i;
                                    float fEn = imzVar.en(2.0f);
                                    long jB = imzVar.b() >> 32;
                                    boolean zA = fcts.a(j5, j6);
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) jB);
                                    if (zA) {
                                        imy.o(imzVar, j5, 0L, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(fEn) << 32) | (Float.floatToRawIntBits(fEn) & 4294967295L), inc.a, 0.0f, 226);
                                    } else {
                                        ind indVar3 = indVar2;
                                        float f5 = indVar3.a;
                                        float f6 = f5 / 2.0f;
                                        long jFloatToRawIntBits = Float.floatToRawIntBits(f5);
                                        long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat - (f5 + f5));
                                        float fMax = Math.max(0.0f, fEn - f5);
                                        imy.o(imzVar, j5, (jFloatToRawIntBits << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), (jFloatToRawIntBits2 << 32) | (Float.floatToRawIntBits(r12) & 4294967295L), (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L), inc.a, 0.0f, 224);
                                        long jFloatToRawIntBits3 = Float.floatToRawIntBits(f6) & 4294967295L;
                                        float f7 = fEn - f6;
                                        imzVar = imzVar;
                                        imy.o(imzVar, j6, jFloatToRawIntBits3 | (Float.floatToRawIntBits(f6) << 32), (Float.floatToRawIntBits(fIntBitsToFloat - f5) << 32) | (Float.floatToRawIntBits(r18) & 4294967295L), (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(f7) & 4294967295L), indVar3, 0.0f, 224);
                                    }
                                    gbm gbmVar2 = gbmVar;
                                    ind indVar4 = indVar;
                                    hsf hsfVar3 = hsfVarF2;
                                    hsf hsfVar4 = hsfVarF;
                                    long j7 = ((ije) hsfVarB.a()).i;
                                    float fFloatValue = ((Number) hsfVar4.a()).floatValue();
                                    float fFloatValue2 = ((Number) hsfVar3.a()).floatValue();
                                    long jB2 = imzVar.b() >> 32;
                                    float fB = kjx.b(0.4f, 0.5f, fFloatValue2);
                                    float fB2 = kjx.b(0.7f, 0.5f, fFloatValue2);
                                    float fB3 = kjx.b(0.5f, 0.5f, fFloatValue2);
                                    float fB4 = kjx.b(0.3f, 0.5f, fFloatValue2);
                                    ikd ikdVar = gbmVar2.a;
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) jB2);
                                    ikdVar.l();
                                    ikdVar.f(0.2f * fIntBitsToFloat2, fB3 * fIntBitsToFloat2);
                                    ikdVar.e(fB * fIntBitsToFloat2, fB2 * fIntBitsToFloat2);
                                    ikdVar.e(0.8f * fIntBitsToFloat2, fIntBitsToFloat2 * fB4);
                                    iim iimVar = gbmVar2.c;
                                    iimVar.b(ikdVar, false);
                                    ikd ikdVar2 = gbmVar2.b;
                                    ikdVar2.l();
                                    iimVar.c(0.0f, iimVar.a() * fFloatValue, ikdVar2);
                                    imy.h(imzVar, ikdVar2, j7, indVar4, 52);
                                    return fctx.a;
                                }
                            };
                            hmwVar.af(fdapVar2);
                            objS2 = fdapVar2;
                            dlb.a(icsVarH2, (fdap) objS2, hmlVar2, i3);
                            z2 = z4;
                        }
                    }
                }
            }
            f = 1.0f;
            hmw hmwVar22 = (hmw) hmlVarC;
            hmwVar22.ab();
            Float fValueOf3 = Float.valueOf(f);
            jue jueVar32 = (jue) dhkVarD.f();
            hmlVarC.v(-768316570);
            iOrdinal = jueVar32.ordinal();
            if (iOrdinal == 0) {
            }
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
            z2 = z;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gbp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    boolean z5 = z2;
                    jue jueVar6 = jueVar;
                    ics icsVar2 = icsVar;
                    gbn gbnVar2 = gbnVar;
                    ind indVar3 = indVar;
                    gbv.a(z5, jueVar6, icsVar2, gbnVar2, indVar3, indVar2, (hml) obj3, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final boolean z, final fdap fdapVar, final ics icsVar, final boolean z2, final gbn gbnVar, final ebk ebkVar, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        fdae fdaeVar;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1406741137);
        if (i3 == 0) {
            i2 = (true != hmlVarC.E(z) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdapVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.E(z2) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.D(gbnVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.D(ebkVar) ? 65536 : 131072;
        }
        if (hmlVarC.J((74899 & i2) != 74898, i2 & 1)) {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            float fFloor = (float) Math.floor(((kio) hmlVarC.e(jmh.e)).en(2.0f));
            jue jueVarA = juf.a(z);
            if (fdapVar != null) {
                hmlVarC.v(2066151958);
                boolean z3 = (i2 & 112) == 32;
                boolean z4 = (i2 & 14) == 4;
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                if ((z3 | z4) || objS == hmk.a) {
                    objS = new fdae() { // from class: gbr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fdapVar.invoke(Boolean.valueOf(!z));
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                }
                fdaeVar = (fdae) objS;
                hmwVar.ab();
            } else {
                hmlVarC.v(2066217647);
                ((hmw) hmlVarC).ab();
                fdaeVar = null;
            }
            hmlVar2 = hmlVarC;
            c(jueVarA, fdaeVar, new ind(fFloor, 0.0f, 2, 0, 26), new ind(fFloor, 0.0f, 0, 0, 30), icsVar, z2, gbnVar, ebkVar, hmlVar2, (i2 << 6) & 33546240);
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gbs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    boolean z5 = z;
                    fdap fdapVar2 = fdapVar;
                    ics icsVar2 = icsVar;
                    boolean z6 = z2;
                    gbn gbnVar2 = gbnVar;
                    gbv.b(z5, fdapVar2, icsVar2, z6, gbnVar2, ebkVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final jue jueVar, final fdae fdaeVar, final ind indVar, final ind indVar2, final ics icsVar, final boolean z, final gbn gbnVar, final ebk ebkVar, hml hmlVar, final int i) {
        int i2;
        boolean z2;
        hml hmlVar2;
        ics triStateToggleableElement;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-406243761);
        if (i3 == 0) {
            i2 = (true != hmlVarC.B(jueVar.ordinal()) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(indVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.F(indVar2) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            z2 = z;
            i2 |= true != hmlVarC.E(z2) ? 65536 : 131072;
        } else {
            z2 = z;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != hmlVarC.D(gbnVar) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i2 |= true != hmlVarC.D(ebkVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        int i4 = i2;
        if (hmlVarC.J((4793491 & i4) != 4793490, i4 & 1)) {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            if (fdaeVar != null) {
                ico icoVar = ics.e;
                float f = hlj.a;
                dnk dnkVarA = grb.a(false, hlj.a / 2.0f, 0L, 4);
                jrw jrwVar = new jrw(1);
                triStateToggleableElement = dnkVarA instanceof dnk ? new TriStateToggleableElement(jueVar, ebkVar, dnkVarA, z2, jrwVar, fdaeVar) : dnkVarA == null ? new TriStateToggleableElement(jueVar, ebkVar, null, z, jrwVar, fdaeVar) : ebkVar != null ? dnh.a(icoVar, ebkVar, dnkVarA).a(new TriStateToggleableElement(jueVar, ebkVar, null, z, jrwVar, fdaeVar)) : icj.g(icoVar, new eux(dnkVarA, jueVar, z, jrwVar, fdaeVar));
            } else {
                triStateToggleableElement = ics.e;
            }
            int i5 = i4 << 6;
            hmlVar2 = hmlVarC;
            a(z, jueVar, efy.d(icsVar.a(fdaeVar != null ? gks.a(ics.e) : ics.e).a(triStateToggleableElement), 2.0f), gbnVar, indVar, indVar2, hmlVar2, ((i4 >> 15) & 14) | ((i4 << 3) & 112) | ((i4 >> 9) & 7168) | (57344 & i5) | (458752 & i5));
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gbq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    jue jueVar2 = jueVar;
                    fdae fdaeVar2 = fdaeVar;
                    ind indVar3 = indVar;
                    ind indVar4 = indVar2;
                    ics icsVar2 = icsVar;
                    boolean z3 = z;
                    gbn gbnVar2 = gbnVar;
                    gbv.c(jueVar2, fdaeVar2, indVar3, indVar4, icsVar2, z3, gbnVar2, ebkVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
