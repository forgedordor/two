package defpackage;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class diqe {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(hml hmlVar, int i) {
        final boolean z;
        final dlim dlimVarA;
        hmw hmwVar;
        Object objS;
        Object obj;
        boolean zE;
        Object objS2;
        hml hmlVarC = hmlVar.c(1391191287);
        final int i2 = 0;
        if (i != 0) {
            z = ((Configuration) hmlVarC.e(AndroidCompositionLocals_androidKt.a)).orientation != 2;
            dlimVarA = dljt.a(hmlVarC);
            ics icsVarA = dkl.a(egq.c(ics.e, 1.0f), dljt.a(hmlVarC).d.a, ikj.a);
            hmlVarC.v(1849434622);
            hmwVar = (hmw) hmlVarC;
            objS = hmwVar.S();
            obj = hmk.a;
            if (objS == obj) {
                objS = new fdap() { // from class: dipy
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
            ics icsVarA2 = ijn.a(icsVarA, (fdap) objS);
            hmlVarC.v(-1633490746);
            zE = hmlVarC.E(z) | hmlVarC.D(dlimVarA);
            objS2 = hmwVar.S();
            if (!zE || objS2 == obj) {
                objS2 = new fdap() { // from class: dipz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        float fC;
                        boolean z2;
                        float f;
                        float fIntBitsToFloat;
                        boolean z3;
                        long j;
                        float fIntBitsToFloat2;
                        iiy iiyVarA;
                        iew iewVar = (iew) obj2;
                        iewVar.getClass();
                        final float fB = ihz.b(iewVar.a()) * 1.5f;
                        final boolean z4 = z;
                        if (z4) {
                            fC = Float.intBitsToFloat((int) (iewVar.a() >> 32)) * 0.1f;
                            z2 = true;
                        } else {
                            fC = fddu.c(Float.intBitsToFloat((int) (iewVar.a() >> 32)) - (0.8f * fB), 72.0f);
                            z2 = false;
                        }
                        float fD = z2 ? fddu.d((Float.intBitsToFloat((int) (iewVar.a() & 4294967295L)) - fB) - (fB / 5.0f), (Float.intBitsToFloat((int) (iewVar.a() & 4294967295L)) - 72.0f) - fB) : 0.1f * Float.intBitsToFloat((int) (iewVar.a() & 4294967295L));
                        dlim dlimVar = dlimVarA;
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fC) << 32;
                        long jFloatToRawIntBits2 = Float.floatToRawIntBits(fD) & 4294967295L;
                        float f2 = fB / 500.0f;
                        final iik iikVar = new iik((byte[]) null);
                        float f3 = 437.1969f * f2;
                        iikVar.f(f3, f3);
                        float f4 = f2 * 133.9566f;
                        float f5 = 353.4594f * f2;
                        float f6 = 520.9344f * f2;
                        iikVar.d(f5, f6, f2 * 217.6941f, f6, f4, f2 * 437.197f);
                        float f7 = f2 * 62.8031f;
                        iikVar.e(f7, f2 * 366.0435f);
                        float f8 = f2 * 146.5406f;
                        float f9 = f2 * 282.306f;
                        float f10 = f2 * (-20.9344f);
                        iikVar.d(f10, f9, f10, f8, f7, f7);
                        iikVar.d(f8, (-20.9343f) * f2, f9, f10, 366.0434f * f2, f7);
                        iikVar.e(f3, f4);
                        iikVar.d(f6, f2 * 217.694f, f6, f5, f3, f3);
                        iikVar.c();
                        dlih dlihVar = dlimVar.d;
                        long j2 = dlihVar.b;
                        long j3 = ije.g;
                        final iiy iiyVarD = iix.d(fcva.g(new ije(j3), new ije(j2)), 0.0f, 0.0f, 14);
                        final float fB2 = ihz.b(iewVar.a());
                        if (z4) {
                            f = 0.9f;
                            fIntBitsToFloat = (Float.intBitsToFloat((int) (iewVar.a() >> 32)) * 0.9f) - fB2;
                            z3 = true;
                        } else {
                            f = 0.9f;
                            fIntBitsToFloat = (-0.33333334f) * fB2;
                            z3 = false;
                        }
                        if (z3) {
                            j = jFloatToRawIntBits2;
                            fIntBitsToFloat2 = Float.intBitsToFloat((int) (iewVar.a() & 4294967295L)) - ((fB2 + fB2) / 3.0f);
                        } else {
                            j = jFloatToRawIntBits2;
                            fIntBitsToFloat2 = (Float.intBitsToFloat((int) (iewVar.a() & 4294967295L)) * f) - fB2;
                        }
                        long jFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat);
                        long j4 = dlihVar.c;
                        final long jFloatToRawIntBits4 = (jFloatToRawIntBits3 << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
                        if (z4) {
                            ije[] ijeVarArr = {new ije(j3), new ije(j4)};
                            int i3 = (int) (jFloatToRawIntBits4 & 4294967295L);
                            iiyVarA = iix.d(fcva.g(ijeVarArr), Float.intBitsToFloat(i3), Float.intBitsToFloat(i3) + fB2, 8);
                        } else {
                            ije[] ijeVarArr2 = {new ije(j4), new ije(j3)};
                            int i4 = (int) (jFloatToRawIntBits4 >> 32);
                            iiyVarA = iix.a(fcva.g(ijeVarArr2), Float.intBitsToFloat(i4), Float.intBitsToFloat(i4) + fB2, 8);
                        }
                        final iiy iiyVar = iiyVarA;
                        final long j5 = jFloatToRawIntBits | j;
                        return iewVar.b(new fdap() { // from class: dipw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX DEBUG: Incorrect finally slice size: {[INVOKE, IGET, INVOKE, ARITH] complete}, expected: {[INVOKE, IGET, INVOKE] complete} */
                            /* JADX WARN: Finally extract failed */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                char c;
                                long j6;
                                imz imzVar = (imz) obj3;
                                imzVar.getClass();
                                long j7 = j5;
                                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j7 >> 32));
                                float f11 = -fIntBitsToFloat3;
                                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j7 & 4294967295L));
                                float f12 = -fIntBitsToFloat4;
                                imzVar.t().c.e(fIntBitsToFloat3, fIntBitsToFloat4);
                                final ikd ikdVar = iikVar;
                                final iiy iiyVar2 = iiyVarD;
                                float f13 = fB / 2.0f;
                                try {
                                    long jFloatToRawIntBits5 = Float.floatToRawIntBits(f13) << 32;
                                    long jFloatToRawIntBits6 = Float.floatToRawIntBits(f13) & 4294967295L;
                                    fdap fdapVar = new fdap() { // from class: dipx
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj4) {
                                            imz imzVar2 = (imz) obj4;
                                            imzVar2.getClass();
                                            imy.m(imzVar2, ikdVar, iiyVar2, 0.0f, null, 60);
                                            return fctx.a;
                                        }
                                    };
                                    if (z4) {
                                        imt imtVarT = imzVar.t();
                                        j6 = 4294967295L;
                                        long jA = imtVarT.a();
                                        imtVarT.b().l();
                                        try {
                                            c = ' ';
                                            imtVarT.c.c(-90.0f, jFloatToRawIntBits5 | jFloatToRawIntBits6);
                                            fdapVar.invoke(imzVar);
                                            imtVarT.b().j();
                                            imtVarT.h(jA);
                                        } catch (Throwable th) {
                                            imtVarT.b().j();
                                            imtVarT.h(jA);
                                            throw th;
                                        }
                                    } else {
                                        c = ' ';
                                        j6 = 4294967295L;
                                        fdapVar.invoke(imzVar);
                                    }
                                    iiy iiyVar3 = iiyVar;
                                    float f14 = fB2;
                                    long j8 = jFloatToRawIntBits4;
                                    imzVar.t().c.e(f11, f12);
                                    float f15 = f14 / 2.0f;
                                    float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j8 >> c)) + f15;
                                    float fIntBitsToFloat6 = Float.intBitsToFloat((int) (j8 & j6)) + f15;
                                    imzVar.C(iiyVar3, f15, (Float.floatToRawIntBits(fIntBitsToFloat6) & j6) | (Float.floatToRawIntBits(fIntBitsToFloat5) << c), inc.a);
                                    return fctx.a;
                                } catch (Throwable th2) {
                                    imzVar.t().c.e(f11, f12);
                                    throw th2;
                                }
                            }
                        });
                    }
                };
                hmwVar.af(objS2);
            }
            hmwVar.ab();
            ecz.b(ifb.b(icsVarA2, (fdap) objS2), hmlVarC, 0);
            i2 = i;
        } else if (hmlVarC.I()) {
            hmlVarC.s();
        } else {
            i = 0;
            if (((Configuration) hmlVarC.e(AndroidCompositionLocals_androidKt.a)).orientation != 2) {
            }
            dlimVarA = dljt.a(hmlVarC);
            ics icsVarA3 = dkl.a(egq.c(ics.e, 1.0f), dljt.a(hmlVarC).d.a, ikj.a);
            hmlVarC.v(1849434622);
            hmwVar = (hmw) hmlVarC;
            objS = hmwVar.S();
            obj = hmk.a;
            if (objS == obj) {
            }
            hmwVar.ab();
            ics icsVarA22 = ijn.a(icsVarA3, (fdap) objS);
            hmlVarC.v(-1633490746);
            zE = hmlVarC.E(z) | hmlVarC.D(dlimVarA);
            objS2 = hmwVar.S();
            if (!zE) {
                objS2 = new fdap() { // from class: dipz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        float fC;
                        boolean z2;
                        float f;
                        float fIntBitsToFloat;
                        boolean z3;
                        long j;
                        float fIntBitsToFloat2;
                        iiy iiyVarA;
                        iew iewVar = (iew) obj2;
                        iewVar.getClass();
                        final float fB = ihz.b(iewVar.a()) * 1.5f;
                        final boolean z4 = z;
                        if (z4) {
                            fC = Float.intBitsToFloat((int) (iewVar.a() >> 32)) * 0.1f;
                            z2 = true;
                        } else {
                            fC = fddu.c(Float.intBitsToFloat((int) (iewVar.a() >> 32)) - (0.8f * fB), 72.0f);
                            z2 = false;
                        }
                        float fD = z2 ? fddu.d((Float.intBitsToFloat((int) (iewVar.a() & 4294967295L)) - fB) - (fB / 5.0f), (Float.intBitsToFloat((int) (iewVar.a() & 4294967295L)) - 72.0f) - fB) : 0.1f * Float.intBitsToFloat((int) (iewVar.a() & 4294967295L));
                        dlim dlimVar = dlimVarA;
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fC) << 32;
                        long jFloatToRawIntBits2 = Float.floatToRawIntBits(fD) & 4294967295L;
                        float f2 = fB / 500.0f;
                        final ikd iikVar = new iik((byte[]) null);
                        float f3 = 437.1969f * f2;
                        iikVar.f(f3, f3);
                        float f4 = f2 * 133.9566f;
                        float f5 = 353.4594f * f2;
                        float f6 = 520.9344f * f2;
                        iikVar.d(f5, f6, f2 * 217.6941f, f6, f4, f2 * 437.197f);
                        float f7 = f2 * 62.8031f;
                        iikVar.e(f7, f2 * 366.0435f);
                        float f8 = f2 * 146.5406f;
                        float f9 = f2 * 282.306f;
                        float f10 = f2 * (-20.9344f);
                        iikVar.d(f10, f9, f10, f8, f7, f7);
                        iikVar.d(f8, (-20.9343f) * f2, f9, f10, 366.0434f * f2, f7);
                        iikVar.e(f3, f4);
                        iikVar.d(f6, f2 * 217.694f, f6, f5, f3, f3);
                        iikVar.c();
                        dlih dlihVar = dlimVar.d;
                        long j2 = dlihVar.b;
                        long j3 = ije.g;
                        final iiy iiyVarD = iix.d(fcva.g(new ije(j3), new ije(j2)), 0.0f, 0.0f, 14);
                        final float fB2 = ihz.b(iewVar.a());
                        if (z4) {
                            f = 0.9f;
                            fIntBitsToFloat = (Float.intBitsToFloat((int) (iewVar.a() >> 32)) * 0.9f) - fB2;
                            z3 = true;
                        } else {
                            f = 0.9f;
                            fIntBitsToFloat = (-0.33333334f) * fB2;
                            z3 = false;
                        }
                        if (z3) {
                            j = jFloatToRawIntBits2;
                            fIntBitsToFloat2 = Float.intBitsToFloat((int) (iewVar.a() & 4294967295L)) - ((fB2 + fB2) / 3.0f);
                        } else {
                            j = jFloatToRawIntBits2;
                            fIntBitsToFloat2 = (Float.intBitsToFloat((int) (iewVar.a() & 4294967295L)) * f) - fB2;
                        }
                        long jFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat);
                        long j4 = dlihVar.c;
                        final long jFloatToRawIntBits4 = (jFloatToRawIntBits3 << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
                        if (z4) {
                            ije[] ijeVarArr = {new ije(j3), new ije(j4)};
                            int i3 = (int) (jFloatToRawIntBits4 & 4294967295L);
                            iiyVarA = iix.d(fcva.g(ijeVarArr), Float.intBitsToFloat(i3), Float.intBitsToFloat(i3) + fB2, 8);
                        } else {
                            ije[] ijeVarArr2 = {new ije(j4), new ije(j3)};
                            int i4 = (int) (jFloatToRawIntBits4 >> 32);
                            iiyVarA = iix.a(fcva.g(ijeVarArr2), Float.intBitsToFloat(i4), Float.intBitsToFloat(i4) + fB2, 8);
                        }
                        final iiy iiyVar = iiyVarA;
                        final long j5 = jFloatToRawIntBits | j;
                        return iewVar.b(new fdap() { // from class: dipw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX DEBUG: Incorrect finally slice size: {[INVOKE, IGET, INVOKE, ARITH] complete}, expected: {[INVOKE, IGET, INVOKE] complete} */
                            /* JADX WARN: Finally extract failed */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                char c;
                                long j6;
                                imz imzVar = (imz) obj3;
                                imzVar.getClass();
                                long j7 = j5;
                                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j7 >> 32));
                                float f11 = -fIntBitsToFloat3;
                                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j7 & 4294967295L));
                                float f12 = -fIntBitsToFloat4;
                                imzVar.t().c.e(fIntBitsToFloat3, fIntBitsToFloat4);
                                final ikd ikdVar = iikVar;
                                final iiy iiyVar2 = iiyVarD;
                                float f13 = fB / 2.0f;
                                try {
                                    long jFloatToRawIntBits5 = Float.floatToRawIntBits(f13) << 32;
                                    long jFloatToRawIntBits6 = Float.floatToRawIntBits(f13) & 4294967295L;
                                    fdap fdapVar = new fdap() { // from class: dipx
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj4) {
                                            imz imzVar2 = (imz) obj4;
                                            imzVar2.getClass();
                                            imy.m(imzVar2, ikdVar, iiyVar2, 0.0f, null, 60);
                                            return fctx.a;
                                        }
                                    };
                                    if (z4) {
                                        imt imtVarT = imzVar.t();
                                        j6 = 4294967295L;
                                        long jA = imtVarT.a();
                                        imtVarT.b().l();
                                        try {
                                            c = ' ';
                                            imtVarT.c.c(-90.0f, jFloatToRawIntBits5 | jFloatToRawIntBits6);
                                            fdapVar.invoke(imzVar);
                                            imtVarT.b().j();
                                            imtVarT.h(jA);
                                        } catch (Throwable th) {
                                            imtVarT.b().j();
                                            imtVarT.h(jA);
                                            throw th;
                                        }
                                    } else {
                                        c = ' ';
                                        j6 = 4294967295L;
                                        fdapVar.invoke(imzVar);
                                    }
                                    iiy iiyVar3 = iiyVar;
                                    float f14 = fB2;
                                    long j8 = jFloatToRawIntBits4;
                                    imzVar.t().c.e(f11, f12);
                                    float f15 = f14 / 2.0f;
                                    float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j8 >> c)) + f15;
                                    float fIntBitsToFloat6 = Float.intBitsToFloat((int) (j8 & j6)) + f15;
                                    imzVar.C(iiyVar3, f15, (Float.floatToRawIntBits(fIntBitsToFloat6) & j6) | (Float.floatToRawIntBits(fIntBitsToFloat5) << c), inc.a);
                                    return fctx.a;
                                } catch (Throwable th2) {
                                    imzVar.t().c.e(f11, f12);
                                    throw th2;
                                }
                            }
                        });
                    }
                };
                hmwVar.af(objS2);
                hmwVar.ab();
                ecz.b(ifb.b(icsVarA22, (fdap) objS2), hmlVarC, 0);
                i2 = i;
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: diqa
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    diqe.a((hml) obj2, hpy.a(i2 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final fdae fdaeVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-874121470);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(fdaeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            boolean zH = dljt.h(hmlVarC);
            cye.b(zH, null, dae.l(dljt.d(hmlVarC).k, 2), dae.m(dljt.d(hmlVarC).l, 2), null, hxe.d(-252810278, new diqd(zH, fdaeVar), hmlVarC), hmlVarC, 196608, 18);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: diqb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    diqe.b(fdaeVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
