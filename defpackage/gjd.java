package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gjd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(ics icsVar, float f, final long j, hml hmlVar, final int i, final int i2) {
        int i3;
        final float f2;
        final float f3;
        boolean z;
        hmw hmwVar;
        Object objS;
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(75144485);
        boolean z2 = true;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.A(f) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i3 |= true != hmlVarC.C(j) ? 128 : 256;
        }
        if (hmlVarC.J((i3 & 147) != 146, i3 & 1)) {
            hmlVarC.t();
            if ((i & 1) == 0 || hmlVarC.G()) {
                if (i4 != 0) {
                    icsVar = ics.e;
                }
                if (i5 != 0) {
                    f3 = 1.0f;
                }
                hmlVarC.l();
                ics icsVarE = egq.e(egq.d(icsVar, 1.0f), f3);
                boolean z3 = (i3 & 112) != 32;
                if ((((i3 & 896) ^ 384) > 256 || !hmlVarC.C(j)) && (i3 & 384) != 256) {
                    z2 = false;
                }
                z = z2 | z3;
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                if (z || objS == hmk.a) {
                    objS = new fdap() { // from class: gjb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            imz imzVar = (imz) obj;
                            float f4 = f3;
                            float fEn = imzVar.en(f4);
                            float fEn2 = imzVar.en(f4) / 2.0f;
                            long jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fEn2);
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (imzVar.b() >> 32));
                            float fEn3 = imzVar.en(f4) / 2.0f;
                            imy.l(imzVar, j, (jFloatToRawIntBits << 32) | (jFloatToRawIntBits2 & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fEn3) & 4294967295L), fEn, 0, 496);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                }
                dlb.a(icsVarE, (fdap) objS, hmlVarC, 0);
                f2 = f3;
            } else {
                hmlVarC.s();
            }
            f3 = f;
            hmlVarC.l();
            ics icsVarE2 = egq.e(egq.d(icsVar, 1.0f), f3);
            if ((i3 & 112) != 32) {
            }
            if (((i3 & 896) ^ 384) > 256) {
                z2 = false;
                z = z2 | z3;
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                if (z) {
                    objS = new fdap() { // from class: gjb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            imz imzVar = (imz) obj;
                            float f4 = f3;
                            float fEn = imzVar.en(f4);
                            float fEn2 = imzVar.en(f4) / 2.0f;
                            long jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fEn2);
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (imzVar.b() >> 32));
                            float fEn3 = imzVar.en(f4) / 2.0f;
                            imy.l(imzVar, j, (jFloatToRawIntBits << 32) | (jFloatToRawIntBits2 & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fEn3) & 4294967295L), fEn, 0, 496);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                    dlb.a(icsVarE2, (fdap) objS, hmlVarC, 0);
                    f2 = f3;
                }
            } else {
                z2 = false;
                z = z2 | z3;
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                if (z) {
                }
            }
        } else {
            hmlVarC.s();
            f2 = f;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            final ics icsVar2 = icsVar;
            hpxVarL.d = new fdat() { // from class: gjc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ics icsVar3 = icsVar2;
                    float f4 = f2;
                    gjd.a(icsVar3, f4, j, (hml) obj, hpy.a(i | 1), i2);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final ics icsVar, final long j, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1534852205);
        boolean z = true;
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.A(1.0f) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.C(j) ? 128 : 256;
        }
        if (hmlVarC.J((i2 & 147) != 146, i2 & 1)) {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            ics icsVarO = egq.o(egq.b(icsVar, 1.0f), 1.0f);
            boolean z2 = (i2 & 112) == 32;
            if ((((i2 & 896) ^ 384) <= 256 || !hmlVarC.C(j)) && (i2 & 384) != 256) {
                z = false;
            }
            boolean z3 = z2 | z;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (z3 || objS == hmk.a) {
                objS = new fdap() { // from class: giz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        imz imzVar = (imz) obj;
                        float fEn = imzVar.en(1.0f);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(imzVar.en(1.0f) / 2.0f);
                        long jFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
                        float fEn2 = imzVar.en(1.0f) / 2.0f;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (imzVar.b() & 4294967295L));
                        imy.l(imzVar, j, (jFloatToRawIntBits << 32) | (jFloatToRawIntBits2 & 4294967295L), (Float.floatToRawIntBits(fEn2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), fEn, 0, 496);
                        return fctx.a;
                    }
                };
                hmwVar.af(objS);
            }
            dlb.a(icsVarO, (fdap) objS, hmlVarC, 0);
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gja
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ics icsVar2 = icsVar;
                    int i4 = i;
                    gjd.b(icsVar2, j, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
