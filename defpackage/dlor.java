package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlor {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ddp a(hox hoxVar) {
        return (ddp) hoxVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final ede edeVar, final long j, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1259085763);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.C(j) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            final float fEn = ((kio) hmlVarC.e(jmh.e)).en(28.0f);
            ics icsVarC = efs.c(edeVar.a(egq.d(ics.e, 1.0f), ibw.g), 0.0f, 28.0f, 1);
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = new fdap() { // from class: dloi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        ikl iklVar = (ikl) obj2;
                        iklVar.getClass();
                        iklVar.s(1);
                        return fctx.a;
                    }
                };
                hmwVar.af(objS);
            }
            hmwVar.ab();
            ics icsVarE = egq.e(idb.a(ijn.a(icsVarC, (fdap) objS), 1.0f), 28.0f);
            hmlVarC.v(-1633490746);
            boolean zA = hmlVarC.A(fEn) | ((i2 & 112) == 32);
            Object objS2 = hmwVar.S();
            if (zA || objS2 == obj) {
                objS2 = new fdap() { // from class: dloj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        imz imzVar = (imz) obj2;
                        imzVar.getClass();
                        imzVar.r(j, 0L, (126 & 4) != 0 ? imy.c(imzVar.b(), 0L) : 0L, (126 & 8) != 0 ? 1.0f : 0.0f, (126 & 16) != 0 ? inc.a : null, (126 & 32) != 0 ? null : null, (126 & 64) != 0 ? 3 : 0);
                        long j2 = ije.a;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (imzVar.b() >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (imzVar.b() & 4294967295L));
                        imy.o(imzVar, j2, 0L, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2 + fIntBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(fEn) << 32) | (Float.floatToRawIntBits(r5) & 4294967295L), null, 0.0f, 114);
                        return fctx.a;
                    }
                };
                hmwVar.af(objS2);
            }
            hmwVar.ab();
            ecz.b(ifb.a(icsVarE, (fdap) objS2), hmlVarC, 0);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dlok
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    ede edeVar2 = edeVar;
                    int i4 = i;
                    dlor.b(edeVar2, j, (hml) obj2, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final dloh dlohVar, ics icsVar, hcn hcnVar, igr igrVar, boolean z, ije ijeVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        int i4;
        hcn hcnVar2;
        igr igrVar2;
        int i5;
        int i6;
        ije ijeVar2;
        int i7;
        boolean z2;
        int i8;
        ics icsVar3;
        hcn hcnVar3;
        final igr igrVar3;
        ije ijeVar3;
        Object objS;
        Object obj;
        hox hoxVar;
        hmw hmwVar;
        hcn hcnVar4;
        ije ijeVar4;
        boolean z3;
        Object obj2;
        boolean z4;
        hck hckVarB;
        hml hmlVar2;
        int i9;
        fdat fdatVar;
        hml hmlVar3;
        Context context;
        boolean zF;
        Object objS2;
        dew dewVar;
        dew dewVar2;
        boolean zF2;
        Object objS3;
        final ics icsVar4;
        final boolean z5;
        final hcn hcnVar5;
        final ije ijeVar5;
        hpx hpxVarL;
        boolean z6 = z;
        hml hmlVarC = hmlVar.c(-1377691920);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dlohVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    hcnVar2 = hcnVar;
                    i3 |= true != hmlVarC.D(hcnVar2) ? 128 : 256;
                }
                if ((i & 3072) == 0) {
                    int i11 = 1024;
                    if ((i2 & 8) == 0) {
                        igrVar2 = igrVar;
                        if (hmlVarC.D(igrVar2)) {
                            i11 = 2048;
                        }
                    } else {
                        igrVar2 = igrVar;
                    }
                    i3 |= i11;
                } else {
                    igrVar2 = igrVar;
                }
                i5 = i2 & 16;
                boolean z7 = i5 == 0;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    i3 |= true != hmlVarC.E(z6) ? 8192 : 16384;
                }
                i6 = i2 & 32;
                if (i6 == 0) {
                    if ((196608 & i) == 0) {
                        ijeVar2 = ijeVar;
                        i3 |= true != hmlVarC.D(ijeVar2) ? 65536 : 131072;
                    }
                    if ((74899 & i3) == 74898 || !hmlVarC.I()) {
                        i7 = i2 & 8;
                        hmlVarC.t();
                        if ((i & 1) != 0 || hmlVarC.G()) {
                            if (i10 != 0) {
                                icsVar2 = ics.e;
                            }
                            if (i4 != 0) {
                                hcnVar2 = null;
                            }
                            if (i7 != 0) {
                                i3 &= -7169;
                                igrVar2 = igr.a;
                            }
                            z6 &= z7;
                            if (i6 == 0) {
                                z2 = z6;
                                i8 = i3;
                                icsVar3 = icsVar2;
                                hcnVar3 = hcnVar2;
                                igrVar3 = igrVar2;
                                ijeVar3 = null;
                            }
                            hmlVarC.l();
                            hmlVarC.v(1849434622);
                            hmw hmwVar2 = (hmw) hmlVarC;
                            objS = hmwVar2.S();
                            obj = hmk.a;
                            if (objS == obj) {
                                hpl hplVar = new hpl(ddq.a(1.0f), hsi.a);
                                hmwVar2.af(hplVar);
                                objS = hplVar;
                            }
                            hoxVar = (hox) objS;
                            hmwVar2.ab();
                            boolean z8 = dlohVar.d;
                            hmlVarC.v(221117831);
                            if (ijeVar3 != null) {
                                hmlVarC.v(-1158363821);
                                ije ijeVar6 = ijeVar3;
                                long j = ijeVar6.i;
                                hmwVar = hmwVar2;
                                obj2 = obj;
                                z4 = false;
                                ijeVar4 = ijeVar6;
                                hcnVar4 = hcnVar3;
                                z3 = z8;
                                hckVarB = dtil.b(j, j, 0L, 0L, 0L, hmlVarC, 60);
                                hmlVar2 = hmlVarC;
                                hmwVar.ab();
                            } else {
                                hmwVar = hmwVar2;
                                hcnVar4 = hcnVar3;
                                ijeVar4 = ijeVar3;
                                z3 = z8;
                                obj2 = obj;
                                z4 = false;
                                hmlVarC.v(2040848458);
                                boolean zBooleanValue = ((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue();
                                hmwVar.ab();
                                if (zBooleanValue) {
                                    hmlVarC.v(-1158165669);
                                    hckVarB = dtil.b(glz.a(hmlVarC).F, glz.a(hmlVarC).F, 0L, 0L, 0L, hmlVarC, 60);
                                    hmlVar2 = hmlVarC;
                                    hmwVar.ab();
                                } else {
                                    hmlVarC.v(2040856382);
                                    boolean zH = dljt.h(hmlVarC);
                                    hmwVar.ab();
                                    if (zH) {
                                        hmlVarC.v(-1157931185);
                                        hckVarB = dtil.b(dljt.a(hmlVarC).d.a, dljt.a(hmlVarC).d.a, 0L, 0L, 0L, hmlVarC, 60);
                                        hmlVar2 = hmlVarC;
                                        hmwVar.ab();
                                    } else if (z3) {
                                        hmlVarC.v(-1157709938);
                                        hckVarB = dtil.b(0L, 0L, 0L, 0L, 0L, hmlVarC, 63);
                                        hmlVar2 = hmlVarC;
                                        hmwVar.ab();
                                    } else {
                                        hmlVarC.v(-1157657517);
                                        hckVarB = dtil.b(glz.a(hmlVarC).F, 0L, 0L, 0L, 0L, hmlVarC, 62);
                                        hmlVar2 = hmlVarC;
                                        hmwVar.ab();
                                    }
                                }
                            }
                            hck hckVar = hckVarB;
                            hmwVar.ab();
                            ixm ixmVarA = ecz.a(ibw.a, z4);
                            long jB = hmg.b(hmlVar2);
                            long j2 = jB ^ (jB >>> 32);
                            hxi hxiVarAk = hmwVar.ak();
                            ics icsVarB = icj.b(hmlVar2, icsVar3);
                            fdae fdaeVar = jbb.a;
                            hmlVar2.x();
                            if (hmwVar.z) {
                                hmlVar2.j(fdaeVar);
                            } else {
                                hmlVar2.z();
                            }
                            i9 = (int) j2;
                            hsk.b(hmlVar2, ixmVarA, jbb.e);
                            hsk.b(hmlVar2, hxiVarAk, jbb.d);
                            fdatVar = jbb.f;
                            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i9))) {
                                Integer numValueOf = Integer.valueOf(i9);
                                hmwVar.af(numValueOf);
                                hmlVar2.h(numValueOf, fdatVar);
                            }
                            hsk.b(hmlVar2, icsVarB, jbb.c);
                            edf edfVar = edf.a;
                            hml hmlVar4 = hmlVar2;
                            dtct.a(hxe.d(986873710, new dlom(dlohVar, igrVar3), hmlVar2), ien.a(ics.e, ((Number) a(hoxVar).d()).floatValue()), hxe.d(1143115888, new dlon(dlohVar, z2), hmlVar2), hxe.d(-1390024551, new dloo(dlohVar), hmlVar2), 0.0f, null, hckVar, true == z3 ? null : hcnVar4, hmlVar4, 3462, 48);
                            hmlVar3 = hmlVar4;
                            hmlVar3.v(-1945359647);
                            if (((Boolean) dljt.b(hmlVar3).c.invoke()).booleanValue()) {
                                long j3 = hckVar.a;
                                b(edfVar, ijg.f(ije.d(j3), ije.c(j3), ije.b(j3), ((Number) a(hoxVar).d()).floatValue(), ije.f(j3)), hmlVar3, 6);
                            }
                            hmwVar.ab();
                            hmlVar3.n();
                            context = (Context) hmlVar3.e(AndroidCompositionLocals_androidKt.b);
                            fctx fctxVar = fctx.a;
                            hmlVar3.v(-1633490746);
                            boolean z9 = (i8 & 14) != 4;
                            zF = z9 | hmlVar3.F(context);
                            objS2 = hmwVar.S();
                            if (!zF || objS2 == obj2) {
                                objS2 = new dlop(dlohVar, context, null);
                                hmwVar.af(objS2);
                            }
                            hmwVar.ab();
                            hob.g(fctxVar, (fdat) objS2, hmlVar3);
                            dewVar = dljt.d(hmlVar3).i;
                            dewVar2 = dljt.d(hmlVar3).j;
                            Boolean boolValueOf = Boolean.valueOf(dlohVar.e);
                            hmlVar3.v(-1224400529);
                            zF2 = z9 | hmlVar3.F(dewVar2) | hmlVar3.F(dewVar);
                            objS3 = hmwVar.S();
                            if (!zF2 || objS3 == obj2) {
                                objS3 = new dloq(dlohVar, dewVar2, dewVar, hoxVar, null);
                                hmwVar.af(objS3);
                            }
                            hmwVar.ab();
                            hob.g(boolValueOf, (fdat) objS3, hmlVar3);
                            icsVar4 = icsVar3;
                            z5 = z2;
                            hcnVar5 = hcnVar4;
                            ijeVar5 = ijeVar4;
                        } else {
                            hmlVarC.s();
                            if (i7 != 0) {
                                i3 &= -7169;
                            }
                        }
                        z2 = z6;
                        i8 = i3;
                        icsVar3 = icsVar2;
                        hcnVar3 = hcnVar2;
                        igrVar3 = igrVar2;
                        ijeVar3 = ijeVar2;
                        hmlVarC.l();
                        hmlVarC.v(1849434622);
                        hmw hmwVar22 = (hmw) hmlVarC;
                        objS = hmwVar22.S();
                        obj = hmk.a;
                        if (objS == obj) {
                        }
                        hoxVar = (hox) objS;
                        hmwVar22.ab();
                        boolean z82 = dlohVar.d;
                        hmlVarC.v(221117831);
                        if (ijeVar3 != null) {
                        }
                        hck hckVar2 = hckVarB;
                        hmwVar.ab();
                        ixm ixmVarA2 = ecz.a(ibw.a, z4);
                        long jB2 = hmg.b(hmlVar2);
                        long j22 = jB2 ^ (jB2 >>> 32);
                        hxi hxiVarAk2 = hmwVar.ak();
                        ics icsVarB2 = icj.b(hmlVar2, icsVar3);
                        fdae fdaeVar2 = jbb.a;
                        hmlVar2.x();
                        if (hmwVar.z) {
                        }
                        i9 = (int) j22;
                        hsk.b(hmlVar2, ixmVarA2, jbb.e);
                        hsk.b(hmlVar2, hxiVarAk2, jbb.d);
                        fdatVar = jbb.f;
                        if (hmwVar.z) {
                            Integer numValueOf2 = Integer.valueOf(i9);
                            hmwVar.af(numValueOf2);
                            hmlVar2.h(numValueOf2, fdatVar);
                            hsk.b(hmlVar2, icsVarB2, jbb.c);
                            edf edfVar2 = edf.a;
                            hml hmlVar42 = hmlVar2;
                            dtct.a(hxe.d(986873710, new dlom(dlohVar, igrVar3), hmlVar2), ien.a(ics.e, ((Number) a(hoxVar).d()).floatValue()), hxe.d(1143115888, new dlon(dlohVar, z2), hmlVar2), hxe.d(-1390024551, new dloo(dlohVar), hmlVar2), 0.0f, null, hckVar2, true == z3 ? null : hcnVar4, hmlVar42, 3462, 48);
                            hmlVar3 = hmlVar42;
                            hmlVar3.v(-1945359647);
                            if (((Boolean) dljt.b(hmlVar3).c.invoke()).booleanValue()) {
                            }
                            hmwVar.ab();
                            hmlVar3.n();
                            context = (Context) hmlVar3.e(AndroidCompositionLocals_androidKt.b);
                            fctx fctxVar2 = fctx.a;
                            hmlVar3.v(-1633490746);
                            if ((i8 & 14) != 4) {
                            }
                            zF = z9 | hmlVar3.F(context);
                            objS2 = hmwVar.S();
                            if (!zF) {
                                objS2 = new dlop(dlohVar, context, null);
                                hmwVar.af(objS2);
                                hmwVar.ab();
                                hob.g(fctxVar2, (fdat) objS2, hmlVar3);
                                dewVar = dljt.d(hmlVar3).i;
                                dewVar2 = dljt.d(hmlVar3).j;
                                Boolean boolValueOf2 = Boolean.valueOf(dlohVar.e);
                                hmlVar3.v(-1224400529);
                                zF2 = z9 | hmlVar3.F(dewVar2) | hmlVar3.F(dewVar);
                                objS3 = hmwVar.S();
                                if (!zF2) {
                                    objS3 = new dloq(dlohVar, dewVar2, dewVar, hoxVar, null);
                                    hmwVar.af(objS3);
                                    hmwVar.ab();
                                    hob.g(boolValueOf2, (fdat) objS3, hmlVar3);
                                    icsVar4 = icsVar3;
                                    z5 = z2;
                                    hcnVar5 = hcnVar4;
                                    ijeVar5 = ijeVar4;
                                }
                            }
                        }
                    } else {
                        hmlVarC.s();
                        z5 = z6;
                        hmlVar3 = hmlVarC;
                        icsVar4 = icsVar2;
                        hcnVar5 = hcnVar2;
                        igrVar3 = igrVar2;
                        ijeVar5 = ijeVar2;
                    }
                    hpxVarL = hmlVar3.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new fdat() { // from class: dlol
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj3, Object obj4) {
                                ((Integer) obj4).intValue();
                                dloh dlohVar2 = dlohVar;
                                ics icsVar5 = icsVar4;
                                hcn hcnVar6 = hcnVar5;
                                igr igrVar4 = igrVar3;
                                boolean z10 = z5;
                                dlor.c(dlohVar2, icsVar5, hcnVar6, igrVar4, z10, ijeVar5, (hml) obj3, hpy.a(i | 1), i2);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i3 |= 196608;
                ijeVar2 = ijeVar;
                if ((74899 & i3) == 74898) {
                    i7 = i2 & 8;
                    hmlVarC.t();
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                        }
                        if (i4 != 0) {
                        }
                        if (i7 != 0) {
                        }
                        z6 &= z7;
                        if (i6 == 0) {
                            z2 = z6;
                            i8 = i3;
                            icsVar3 = icsVar2;
                            hcnVar3 = hcnVar2;
                            igrVar3 = igrVar2;
                            ijeVar3 = ijeVar2;
                        }
                        hmlVarC.l();
                        hmlVarC.v(1849434622);
                        hmw hmwVar222 = (hmw) hmlVarC;
                        objS = hmwVar222.S();
                        obj = hmk.a;
                        if (objS == obj) {
                        }
                        hoxVar = (hox) objS;
                        hmwVar222.ab();
                        boolean z822 = dlohVar.d;
                        hmlVarC.v(221117831);
                        if (ijeVar3 != null) {
                        }
                        hck hckVar22 = hckVarB;
                        hmwVar.ab();
                        ixm ixmVarA22 = ecz.a(ibw.a, z4);
                        long jB22 = hmg.b(hmlVar2);
                        long j222 = jB22 ^ (jB22 >>> 32);
                        hxi hxiVarAk22 = hmwVar.ak();
                        ics icsVarB22 = icj.b(hmlVar2, icsVar3);
                        fdae fdaeVar22 = jbb.a;
                        hmlVar2.x();
                        if (hmwVar.z) {
                        }
                        i9 = (int) j222;
                        hsk.b(hmlVar2, ixmVarA22, jbb.e);
                        hsk.b(hmlVar2, hxiVarAk22, jbb.d);
                        fdatVar = jbb.f;
                        if (hmwVar.z) {
                        }
                    }
                }
                hpxVarL = hmlVar3.L();
                if (hpxVarL == null) {
                }
            }
            hcnVar2 = hcnVar;
            if ((i & 3072) == 0) {
            }
            i5 = i2 & 16;
            if (i5 == 0) {
            }
            if (i5 != 0) {
            }
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            ijeVar2 = ijeVar;
            if ((74899 & i3) == 74898) {
            }
            hpxVarL = hmlVar3.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        hcnVar2 = hcnVar;
        if ((i & 3072) == 0) {
        }
        i5 = i2 & 16;
        if (i5 == 0) {
        }
        if (i5 != 0) {
        }
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        ijeVar2 = ijeVar;
        if ((74899 & i3) == 74898) {
        }
        hpxVarL = hmlVar3.L();
        if (hpxVarL == null) {
        }
    }
}
