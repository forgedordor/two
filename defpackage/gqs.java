package defpackage;

import org.chromium.net.NetError;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gqs {
    public static final den a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        den denVar = hlm.a;
        a = hlm.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final dff a() {
        return dea.d(dea.c(6000, 0, dev.d, 2), 0, 0L, 6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final dff b() {
        return dea.d(dea.a(new fdap() { // from class: gqi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dft dftVar = (dft) obj;
                den denVar = gqs.a;
                dftVar.a = 6000;
                dftVar.a(Float.valueOf(0.87f), 3000).b = gqs.a;
                dftVar.a(Float.valueOf(0.1f), 6000);
                return fctx.a;
            }
        }), 0, 0L, 6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final dff c() {
        return dea.d(dea.a(new fdap() { // from class: gqj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dft dftVar = (dft) obj;
                den denVar = gqs.a;
                dftVar.a = 6000;
                Float fValueOf = Float.valueOf(90.0f);
                dfs dfsVarA = dftVar.a(fValueOf, 300);
                den denVar2 = hlm.a;
                dfsVarA.b = hlm.b;
                dftVar.a(fValueOf, 1500);
                Float fValueOf2 = Float.valueOf(180.0f);
                dftVar.a(fValueOf2, 1800);
                dftVar.a(fValueOf2, 3000);
                Float fValueOf3 = Float.valueOf(270.0f);
                dftVar.a(fValueOf3, 3300);
                dftVar.a(fValueOf3, 4500);
                Float fValueOf4 = Float.valueOf(360.0f);
                dftVar.a(fValueOf4, 4800);
                dftVar.a(fValueOf4, 6000);
                return fctx.a;
            }
        }), 0, 0L, 6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(ics icsVar, long j, float f, long j2, int i, float f2, hml hmlVar, final int i2, final int i3) {
        ics icsVar2;
        int i4;
        long jA;
        float f3;
        long j3;
        int i5;
        int i6;
        float f4;
        hml hmlVar2;
        final ics icsVar3;
        final float f5;
        final long j4;
        final float f6;
        final long j5;
        final int i7;
        hpx hpxVarL;
        int i8;
        long j6;
        final float f7;
        final int i9;
        final long j7;
        final long j8;
        final float f8;
        int i10 = i3 & 1;
        hml hmlVarC = hmlVar.c(333154241);
        if (i10 != 0) {
            i4 = i2 | 6;
            icsVar2 = icsVar;
        } else if ((i2 & 6) == 0) {
            icsVar2 = icsVar;
            i4 = (true != hmlVarC.D(icsVar2) ? 2 : 4) | i2;
        } else {
            icsVar2 = icsVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            int i11 = 16;
            jA = j;
            if ((i3 & 2) == 0 && hmlVarC.C(jA)) {
                i11 = 32;
            }
            i4 |= i11;
        } else {
            jA = j;
        }
        int i12 = i3 & 4;
        if (i12 == 0) {
            if ((i2 & 384) == 0) {
                f3 = f;
                i4 |= true != hmlVarC.A(f3) ? 128 : 256;
            }
            if ((i2 & 3072) != 0) {
                j3 = j2;
                i4 |= ((i3 & 8) == 0 && hmlVarC.C(j3)) ? 2048 : 1024;
            } else {
                j3 = j2;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                i4 |= true != hmlVarC.B(i) ? 8192 : 16384;
            }
            i6 = i3 & 32;
            if (i6 == 0) {
                i4 |= 196608;
                f4 = f2;
            } else {
                f4 = f2;
                if ((i2 & 196608) == 0) {
                    i4 |= true != hmlVarC.A(f4) ? 65536 : 131072;
                }
            }
            boolean z = true;
            if (hmlVarC.J((74899 & i4) == 74898, i4 & 1)) {
                hmlVarC.s();
                hmlVar2 = hmlVarC;
                icsVar3 = icsVar2;
                f5 = f4;
                j4 = jA;
                f6 = f3;
                j5 = j3;
                i7 = i;
            } else {
                int i13 = i3 & 8;
                int i14 = i3 & 2;
                hmlVarC.t();
                if ((i2 & 1) == 0 || hmlVarC.G()) {
                    if (i10 != 0) {
                        icsVar2 = ics.e;
                    }
                    if (i14 != 0) {
                        i4 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                        jA = gqh.a(hmlVarC);
                    }
                    if (i12 != 0) {
                        f3 = 4.0f;
                    }
                    if (i13 != 0) {
                        i8 = i4 & (-7169);
                        j6 = ije.g;
                    } else {
                        i8 = i4;
                        j6 = j3;
                    }
                    int i15 = ((i5 != 0 ? 0 : 1) ^ 1) | i;
                    f7 = i6 != 0 ? 4.0f : f4;
                    i9 = i15;
                } else {
                    hmlVarC.s();
                    if (i14 != 0) {
                        i4 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                    }
                    if (i13 != 0) {
                        i4 &= -7169;
                    }
                    i9 = i;
                    i8 = i4;
                    f7 = f4;
                    j6 = j3;
                }
                hmlVarC.l();
                final ind indVar = new ind(((kio) hmlVarC.e(jmh.e)).en(f3), 0.0f, i9, 0, 26);
                dfm dfmVarB = dfq.b(hmlVarC);
                final hsf hsfVarA = dfq.a(dfmVarB, 0.0f, 1080.0f, a(), hmlVarC);
                final hsf hsfVarA2 = dfq.a(dfmVarB, 0.0f, 360.0f, c(), hmlVarC);
                final hsf hsfVarA3 = dfq.a(dfmVarB, 0.1f, 0.87f, b(), hmlVarC);
                ics icsVarK = egq.k(dpa.a(icsVar2), 40.0f);
                boolean zD = ((i8 & 896) == 256) | ((57344 & i8) == 16384) | hmlVarC.D(hsfVarA3) | ((458752 & i8) == 131072) | hmlVarC.D(hsfVarA) | hmlVarC.D(hsfVarA2) | ((((i8 & 7168) ^ 3072) > 2048 && hmlVarC.C(j6)) || (i8 & 3072) == 2048) | hmlVarC.F(indVar);
                if ((((i8 & 112) ^ 48) <= 32 || !hmlVarC.C(jA)) && (i8 & 48) != 32) {
                    z = false;
                }
                boolean z2 = zD | z;
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                if (z2 || objS == hmk.a) {
                    j7 = j6;
                    j8 = jA;
                    f8 = f3;
                    objS = new fdap() { // from class: gqq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            imz imzVar = (imz) obj;
                            den denVar = gqs.a;
                            float fFloatValue = ((Number) hsfVarA3.a()).floatValue() * 360.0f;
                            int i16 = i9;
                            long j9 = j8;
                            boolean zA = iku.a(i16, 0);
                            float f9 = f7;
                            long j10 = j7;
                            ind indVar2 = indVar;
                            float f10 = (zA || Float.intBitsToFloat((int) (imzVar.b() & 4294967295L)) > Float.intBitsToFloat((int) (imzVar.b() >> 32))) ? f9 : f8 + f9;
                            hsf hsfVar = hsfVarA2;
                            float fEh = (f10 / ((float) (imzVar.eh(Float.intBitsToFloat((int) (imzVar.b() >> 32))) * 3.141592653589793d))) * 360.0f;
                            float fFloatValue2 = ((Number) hsfVarA.a()).floatValue() + ((Number) hsfVar.a()).floatValue();
                            long jA2 = imzVar.a();
                            imt imtVarT = imzVar.t();
                            long jA3 = imtVarT.a();
                            imtVarT.b().l();
                            try {
                                imtVarT.c.c(fFloatValue2, jA2);
                                float fMin = Math.min(fFloatValue, fEh) + fFloatValue;
                                float fMin2 = Math.min(fFloatValue, fEh);
                                gqs.f(imzVar, fMin, (360.0f - fFloatValue) - (fMin2 + fMin2), j10, indVar2);
                                gqs.f(imzVar, 0.0f, fFloatValue, j9, indVar2);
                                imtVarT.b().j();
                                imtVarT.h(jA3);
                                return fctx.a;
                            } catch (Throwable th) {
                                imtVarT.b().j();
                                imtVarT.h(jA3);
                                throw th;
                            }
                        }
                    };
                    hmwVar.af(objS);
                } else {
                    j7 = j6;
                    j8 = jA;
                    f8 = f3;
                }
                dlb.a(icsVarK, (fdap) objS, hmlVarC, 0);
                hmlVar2 = hmlVarC;
                icsVar3 = icsVar2;
                i7 = i9;
                f5 = f7;
                f6 = f8;
                j5 = j7;
                j4 = j8;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: gqr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        hml hmlVar3 = (hml) obj;
                        ((Integer) obj2).intValue();
                        ics icsVar4 = icsVar3;
                        long j9 = j4;
                        float f9 = f6;
                        long j10 = j5;
                        int i16 = i2;
                        gqs.d(icsVar4, j9, f9, j10, i7, f5, hmlVar3, hpy.a(i16 | 1), i3);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 384;
        f3 = f;
        if ((i2 & 3072) != 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        i6 = i3 & 32;
        if (i6 == 0) {
        }
        boolean z3 = true;
        if (hmlVarC.J((74899 & i4) == 74898, i4 & 1)) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(final fdae fdaeVar, ics icsVar, long j, float f, long j2, int i, float f2, hml hmlVar, final int i2, final int i3) {
        int i4;
        ics icsVar2;
        int i5;
        float f3;
        long jG;
        int i6;
        int i7;
        float f4;
        hml hmlVar2;
        final float f5;
        final ics icsVar3;
        final long j3;
        final float f6;
        final long j4;
        final int i8;
        hpx hpxVarL;
        ics icsVar4;
        long jA;
        float f7;
        final float f8;
        final int i9;
        final long j5;
        final float f9;
        final long j6;
        int i10 = i3 & 1;
        hml hmlVarC = hmlVar.c(-1798883595);
        if (i10 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.F(fdaeVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                icsVar2 = icsVar;
                i4 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i2 & 384) != 0) {
                int i12 = 128;
                if ((i3 & 4) == 0 && hmlVarC.C(j)) {
                    i12 = 256;
                }
                i4 |= i12;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    f3 = f;
                    i4 |= true != hmlVarC.A(f3) ? 1024 : 2048;
                }
                if ((i2 & 24576) == 0) {
                    int i13 = 8192;
                    jG = j2;
                    if ((i3 & 16) == 0 && hmlVarC.C(jG)) {
                        i13 = 16384;
                    }
                    i4 |= i13;
                } else {
                    jG = j2;
                }
                i6 = i3 & 32;
                if (i6 != 0) {
                    i4 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    i4 |= true != hmlVarC.B(i) ? 65536 : 131072;
                }
                i7 = i3 & 64;
                if (i7 != 0) {
                    i4 |= 1572864;
                    f4 = f2;
                } else {
                    f4 = f2;
                    if ((i2 & 1572864) == 0) {
                        i4 |= true != hmlVarC.A(f4) ? 524288 : 1048576;
                    }
                }
                if (hmlVarC.J((599187 & i4) != 599186, i4 & 1)) {
                    int i14 = i3 & 16;
                    int i15 = i3 & 4;
                    hmlVarC.t();
                    if ((i2 & 1) == 0 || hmlVarC.G()) {
                        icsVar4 = i11 != 0 ? ics.e : icsVar2;
                        if (i15 != 0) {
                            i4 &= -897;
                            jA = gqh.a(hmlVarC);
                        } else {
                            jA = j;
                        }
                        f7 = i5 != 0 ? 4.0f : f3;
                        if (i14 != 0) {
                            jG = gdd.g(32, hmlVarC);
                            i4 &= -57345;
                        }
                        int i16 = ((i6 != 0 ? 0 : 1) ^ 1) | i;
                        if (i7 != 0) {
                            f4 = 4.0f;
                        }
                        f8 = f4;
                        i9 = i16;
                    } else {
                        hmlVarC.s();
                        if (i15 != 0) {
                            i4 &= -897;
                        }
                        if (i14 != 0) {
                            i4 &= -57345;
                        }
                        i9 = i;
                        f8 = f4;
                        icsVar4 = icsVar2;
                        f7 = f3;
                        jA = j;
                    }
                    hmlVarC.l();
                    hmw hmwVar = (hmw) hmlVarC;
                    Object objS = hmwVar.S();
                    if ((i4 & 14) == 4 || objS == hmk.a) {
                        objS = new fdae() { // from class: gqm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                den denVar = gqs.a;
                                float fFloatValue = ((Number) fdaeVar.invoke()).floatValue();
                                if (fFloatValue < 0.0f) {
                                    fFloatValue = 0.0f;
                                }
                                if (fFloatValue > 1.0f) {
                                    fFloatValue = 1.0f;
                                }
                                return Float.valueOf(fFloatValue);
                            }
                        };
                        hmwVar.af(objS);
                    }
                    final fdae fdaeVar2 = (fdae) objS;
                    final ind indVar = new ind(((kio) hmlVarC.e(jmh.e)).en(f7), 0.0f, i9, 0, 26);
                    boolean zD = hmlVarC.D(fdaeVar2);
                    Object objS2 = hmwVar.S();
                    if (zD || objS2 == hmk.a) {
                        objS2 = new fdap() { // from class: gqn
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                jto jtoVar = (jto) obj;
                                den denVar = gqs.a;
                                Object objInvoke = fdaeVar2.invoke();
                                if (true == Float.isNaN(((Number) objInvoke).floatValue())) {
                                    objInvoke = null;
                                }
                                Float f10 = (Float) objInvoke;
                                jtk.p(jtoVar, new jrv(f10 != null ? f10.floatValue() : 0.0f, new fddm(0.0f, 1.0f)));
                                return fctx.a;
                            }
                        };
                        hmwVar.af(objS2);
                    }
                    ics icsVarK = egq.k(jsh.c(icsVar4, true, (fdap) objS2), 40.0f);
                    boolean zD2 = ((i4 & 458752) == 131072) | hmlVarC.D(fdaeVar2);
                    boolean z = (3670016 & i4) == 1048576;
                    boolean zF = ((((57344 & i4) ^ 24576) > 16384 && hmlVarC.C(jG)) || (i4 & 24576) == 16384) | zD2 | z | ((i4 & 7168) == 2048) | hmlVarC.F(indVar) | ((((i4 & 896) ^ 384) > 256 && hmlVarC.C(jA)) || (i4 & 384) == 256);
                    Object objS3 = hmwVar.S();
                    if (zF || objS3 == hmk.a) {
                        j5 = jA;
                        f9 = f7;
                        j6 = jG;
                        objS3 = new fdap() { // from class: gqo
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                imz imzVar = (imz) obj;
                                den denVar = gqs.a;
                                float fFloatValue = ((Number) fdaeVar2.invoke()).floatValue() * 360.0f;
                                int i17 = i9;
                                float f10 = f8;
                                if (!iku.a(i17, 0) && Float.intBitsToFloat((int) (imzVar.b() & 4294967295L)) <= Float.intBitsToFloat((int) (imzVar.b() >> 32))) {
                                    f10 += f9;
                                }
                                long j7 = j5;
                                ind indVar2 = indVar;
                                float f11 = f10;
                                long j8 = j6;
                                float fEh = (f11 / ((float) (imzVar.eh(Float.intBitsToFloat((int) (imzVar.b() >> 32))) * 3.141592653589793d))) * 360.0f;
                                float fMin = 270.0f + fFloatValue + Math.min(fFloatValue, fEh);
                                float fMin2 = Math.min(fFloatValue, fEh);
                                gqs.f(imzVar, fMin, (360.0f - fFloatValue) - (fMin2 + fMin2), j8, indVar2);
                                gqs.f(imzVar, 270.0f, fFloatValue, j7, indVar2);
                                return fctx.a;
                            }
                        };
                        hmwVar.af(objS3);
                    } else {
                        j5 = jA;
                        f9 = f7;
                        j6 = jG;
                    }
                    dlb.a(icsVarK, (fdap) objS3, hmlVarC, 0);
                    hmlVar2 = hmlVarC;
                    icsVar3 = icsVar4;
                    i8 = i9;
                    f5 = f8;
                    f6 = f9;
                    j3 = j6;
                    j4 = j5;
                } else {
                    hmlVarC.s();
                    hmlVar2 = hmlVarC;
                    f5 = f4;
                    icsVar3 = icsVar2;
                    j3 = jG;
                    f6 = f3;
                    j4 = j;
                    i8 = i;
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: gqp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            hml hmlVar3 = (hml) obj;
                            ((Integer) obj2).intValue();
                            fdae fdaeVar3 = fdaeVar;
                            ics icsVar5 = icsVar3;
                            long j7 = j4;
                            float f10 = f6;
                            long j8 = j3;
                            int i17 = i2;
                            gqs.e(fdaeVar3, icsVar5, j7, f10, j8, i8, f5, hmlVar3, hpy.a(i17 | 1), i3);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i4 |= 3072;
            f3 = f;
            if ((i2 & 24576) == 0) {
            }
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            i7 = i3 & 64;
            if (i7 != 0) {
            }
            if (hmlVarC.J((599187 & i4) != 599186, i4 & 1)) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        if ((i2 & 384) != 0) {
        }
        i5 = i3 & 8;
        if (i5 != 0) {
        }
        f3 = f;
        if ((i2 & 24576) == 0) {
        }
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        i7 = i3 & 64;
        if (i7 != 0) {
        }
        if (hmlVarC.J((599187 & i4) != 599186, i4 & 1)) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(imz imzVar, float f, float f2, long j, ind indVar) {
        long jB = imzVar.b() >> 32;
        float f3 = indVar.a / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) jB) - (f3 + f3);
        imy.d(imzVar, j, f, f2, (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), indVar, 832);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    public static final void g(final float f, final ics icsVar, long j, float f2, final long j2, int i, hml hmlVar, final int i2) {
        int i3;
        hml hmlVar2;
        final long j3;
        final float f3;
        final int i4;
        long jA;
        int i5;
        float f4;
        hml hmlVarC = hmlVar.c(-1472321743);
        if ((i2 & 6) == 0) {
            i3 = (true != hmlVarC.A(f) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i3 |= 128;
        }
        int i6 = i3 | 3072;
        if ((i2 & 24576) == 0) {
            i6 |= true != hmlVarC.C(j2) ? 8192 : 16384;
        }
        int i7 = i6 | 196608;
        if (hmlVarC.J((74899 & i7) != 74898, i7 & 1)) {
            hmlVarC.t();
            if ((i2 & 1) == 0 || hmlVarC.G()) {
                jA = gqh.a(hmlVarC);
                i5 = 1;
                f4 = 4.0f;
            } else {
                hmlVarC.s();
                jA = j;
                f4 = f2;
                i5 = i;
            }
            hmlVarC.l();
            int i8 = i7 & 14;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (i8 == 4 || objS == hmk.a) {
                objS = new fdae() { // from class: gqk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        den denVar = gqs.a;
                        return Float.valueOf(f);
                    }
                };
                hmwVar.af(objS);
            }
            hmlVar2 = hmlVarC;
            e((fdae) objS, icsVar, jA, f4, j2, i5, 0.0f, hmlVar2, i7 & 523376, 64);
            j3 = jA;
            f3 = f4;
            i4 = i5;
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
            j3 = j;
            f3 = f2;
            i4 = i;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gql
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar3 = (hml) obj;
                    ((Integer) obj2).intValue();
                    float f5 = f;
                    ics icsVar2 = icsVar;
                    long j4 = j3;
                    float f6 = f3;
                    int i9 = i2;
                    gqs.g(f5, icsVar2, j4, f6, j2, i4, hmlVar3, hpy.a(i9 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
