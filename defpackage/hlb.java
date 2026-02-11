package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hlb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ics a(ics icsVar, boolean z, final String str) {
        return z ? jsh.c(icsVar, false, new fdap() { // from class: hke
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                jtk.e((jto) obj, str);
                return fctx.a;
            }
        }) : icsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ics b(ics icsVar, final ijh ijhVar, final ikp ikpVar) {
        return ifb.b(icsVar, new fdap() { // from class: hkg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                iew iewVar = (iew) obj;
                final ijz ijzVarA = ikpVar.a(iewVar.a(), iewVar.q(), iewVar);
                final ijh ijhVar2 = ijhVar;
                return iewVar.b(new fdap() { // from class: hkf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        ika.c((imz) obj2, ijzVarA, ijhVar2.a());
                        return fctx.a;
                    }
                });
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ics c(ics icsVar, final fdae fdaeVar) {
        return iwl.a(icsVar, new fdau() { // from class: hkd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdau
            public final Object a(Object obj, Object obj2, Object obj3) {
                ixp ixpVar = (ixp) obj;
                ixk ixkVar = (ixk) obj2;
                float f = ((kir) fdaeVar.invoke()).a;
                long j = ((kil) obj3).a;
                final iyl iylVarE = ixkVar.e(kil.m(j, 0, 0, kim.b(j, !kir.b(f, Float.NaN) ? ixpVar.ep(f) : 0), 0, 11));
                return ixpVar.ej(iylVarE.a, iylVarE.b, fcvp.a, new fdap() { // from class: hjx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj4) {
                        ((iyk) obj4).s(iylVarE, 0, 0, 0.0f);
                        return fctx.a;
                    }
                });
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(long j, jyq jyqVar, fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        final fdat fdatVar2;
        final jyq jyqVar2;
        final long j2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(396611577);
        if (i3 == 0) {
            i2 = (true != hmlVarC.C(j) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(jyqVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 128 : 256;
        }
        if (hmlVarC.J((i2 & 147) != 146, i2 & 1)) {
            hjt.a(j, jyqVar, fdatVar, hmlVarC, i2 & 1022);
            j2 = j;
            jyqVar2 = jyqVar;
            fdatVar2 = fdatVar;
        } else {
            fdatVar2 = fdatVar;
            jyqVar2 = jyqVar;
            j2 = j;
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: hkh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    long j3 = j2;
                    jyq jyqVar3 = jyqVar2;
                    hlb.d(j3, jyqVar3, fdatVar2, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final long j, final fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(590397809);
        if (i3 == 0) {
            i2 = (true != hmlVarC.C(j) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
        }
        if (hmlVarC.J((i2 & 19) != 18, i2 & 1)) {
            hnj.a(gea.a.c(new ije(j)), fdatVar, hmlVarC, (i2 & 112) | 8);
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: hjy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    long j2 = j;
                    int i4 = i;
                    hlb.e(j2, fdatVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float f(hml hmlVar) {
        long jI = glz.d(hmlVar).l.i();
        kce kceVar = hlq.a;
        long j = hlq.l;
        if (kjl.b(jI) != 4294967296L) {
            jI = j;
        }
        return ((kio) hmlVar.e(jmh.e)).eg(jI) / 2.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float g(hml hmlVar) {
        float f = ((kir) hmlVar.e(gks.c)).a;
        if (true == Float.isNaN(f)) {
            f = 0.0f;
        }
        return fddu.c((f - 24.0f) / 2.0f, 0.0f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x026b, code lost:
    
        if (r4 == 2) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0296, code lost:
    
        if (r4 == 2) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x029e, code lost:
    
        throw new defpackage.fctg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x02f1, code lost:
    
        if (r0 == 2) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0317, code lost:
    
        if (r0 == 2) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0320, code lost:
    
        throw new defpackage.fctg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0358, code lost:
    
        if (r3 == 2) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x037e, code lost:
    
        if (r3 == 2) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0386, code lost:
    
        throw new defpackage.fctg();
     */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x071b  */
    /* JADX WARN: Type inference failed for: r18v1, types: [dew, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v2, types: [dew, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v3, types: [dew, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v4, types: [dew, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v5, types: [dew, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final int i, final CharSequence charSequence, final fdat fdatVar, final gxw gxwVar, final fdau fdauVar, final fdat fdatVar2, final fdat fdatVar3, final fdat fdatVar4, final boolean z, boolean z2, boolean z3, final ebk ebkVar, final egc egcVar, final gxi gxiVar, fdat fdatVar5, hml hmlVar, final int i2, final int i3) {
        int i4;
        int i5;
        boolean z4;
        int i6;
        boolean z5;
        int i7;
        final fdat fdatVar6;
        final boolean z6;
        final boolean z7;
        float f;
        int iOrdinal;
        float f2;
        int iOrdinal2;
        float f3;
        int iOrdinal3;
        float f4;
        int iOrdinal4;
        float f5;
        int iOrdinal5;
        int i8;
        hsf hsfVarF;
        ilg ilgVarF;
        boolean zD;
        Object objS;
        ilg ilgVarF2;
        boolean zD2;
        Object objS2;
        Object objS3;
        Object obj;
        hsf hsfVar;
        int i9;
        jyq jyqVar;
        jyq jyqVar2;
        boolean z8;
        gxi gxiVar2;
        hwv hwvVarD;
        Object objS4;
        fdat fdatVar7;
        fdat fdatVar8;
        egc egcVar2;
        gxi gxiVar3;
        hmw hmwVar;
        hsf hsfVar2;
        hwv hwvVar;
        final hsf hsfVar3;
        Object obj2;
        hwv hwvVar2;
        Object objS5;
        hwv hwvVar3;
        long j;
        boolean z9;
        boolean z10;
        hwv hwvVar4;
        int i10;
        int i11;
        hml hmlVarC = hmlVar.c(546805032);
        if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.B(i + (-1)) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 = i4 | (true != hmlVarC.F(charSequence) ? 16 : 32);
        } else {
            i5 = i4;
        }
        if ((i2 & 384) == 0) {
            i5 |= true != hmlVarC.F(fdatVar) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            z4 = true;
            i5 |= true != hmlVarC.D(gxwVar) ? 1024 : 2048;
        } else {
            z4 = true;
        }
        if ((i2 & 24576) == 0) {
            i5 |= z4 != hmlVarC.F(fdauVar) ? 8192 : 16384;
        }
        if ((i2 & 196608) == 0) {
            i6 = 196608;
            i5 |= true != hmlVarC.F(fdatVar2) ? 65536 : 131072;
        } else {
            i6 = 196608;
        }
        if ((1572864 & i2) == 0) {
            i5 |= true != hmlVarC.F(null) ? 524288 : 1048576;
        }
        if ((12582912 & i2) == 0) {
            i5 |= true != hmlVarC.F(fdatVar3) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i2) == 0) {
            i5 |= true != hmlVarC.F(null) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((805306368 & i2) == 0) {
            i5 |= true != hmlVarC.F(null) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        }
        int i12 = i5;
        if ((i3 & 6) == 0) {
            z5 = true;
            i7 = (true != hmlVarC.F(fdatVar4) ? 2 : 4) | i3;
        } else {
            z5 = true;
            i7 = i3;
        }
        if ((i3 & 48) == 0) {
            i7 |= z5 == hmlVarC.E(z) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i7 |= z5 == hmlVarC.E(z2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i7 |= z5 == hmlVarC.E(z3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i7 |= z5 != hmlVarC.D(ebkVar) ? 8192 : 16384;
        }
        if ((i3 & i6) == 0) {
            i7 |= z5 != hmlVarC.D(egcVar) ? 65536 : 131072;
        }
        if ((1572864 & i3) == 0) {
            i7 |= true != hmlVarC.D(gxiVar) ? 524288 : 1048576;
        }
        if ((12582912 & i3) == 0) {
            i7 |= true != hmlVarC.F(fdatVar5) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        int i13 = i7;
        if (hmlVarC.J(((306783379 & i12) == 306783378 && (i13 & 4793491) == 4793490) ? false : true, i12 & 1)) {
            boolean zBooleanValue = ((Boolean) ebg.a(ebkVar, hmlVarC, (i13 >> 12) & 14).a()).booleanValue();
            hja hjaVar = zBooleanValue ? hja.a : charSequence.length() == 0 ? hja.b : hja.c;
            long j2 = !z2 ? gxiVar.l : z3 ? gxiVar.m : zBooleanValue ? gxiVar.j : gxiVar.k;
            hcr hcrVarD = glz.d(hmlVarC);
            jyq jyqVar3 = hcrVarD.j;
            jyq jyqVar4 = hcrVarD.l;
            long jF = jyqVar3.f();
            long j3 = ije.h;
            boolean z11 = (fcts.a(jF, j3) && !fcts.a(jyqVar4.f(), j3)) || (!fcts.a(jyqVar3.f(), j3) && fcts.a(jyqVar4.f(), j3));
            long jF2 = jyqVar4.f();
            if (z11 && jF2 == 16) {
                jF2 = j2;
            }
            long jF3 = jyqVar3.f();
            long j4 = (z11 && jF3 == 16) ? j2 : jF3;
            boolean z12 = z11;
            boolean z13 = fdauVar != null;
            long j5 = jF2;
            dhk dhkVarD = dhy.d(hjaVar, "TextFieldInputState", hmlVarC, 48, 0);
            hkv hkvVar = new hkv(gpg.b(2, hmlVarC));
            dib dibVar = diu.a;
            hja hjaVar2 = (hja) dhkVarD.e();
            hmlVarC.v(-1436405362);
            int iOrdinal6 = hjaVar2.ordinal();
            float f6 = 1.0f;
            if (iOrdinal6 != 0) {
                if (iOrdinal6 == 1) {
                    if (z13) {
                        f = 0.0f;
                    }
                    hmw hmwVar2 = (hmw) hmlVarC;
                    hmwVar2.ab();
                    Float fValueOf = Float.valueOf(f);
                    hja hjaVar3 = (hja) dhkVarD.f();
                    hmlVarC.v(-1436405362);
                    iOrdinal = hjaVar3.ordinal();
                    if (iOrdinal == 0) {
                        f2 = 1.0f;
                        hmwVar2.ab();
                        hsf hsfVarF2 = dhy.f(dhkVarD, fValueOf, Float.valueOf(f2), hkvVar.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 196608);
                        dew dewVarB = gpg.b(5, hmlVarC);
                        hkx hkxVar = new hkx(dewVarB, gpg.b(6, hmlVarC));
                        hja hjaVar4 = (hja) dhkVarD.e();
                        hmlVarC.v(-1093194547);
                        iOrdinal2 = hjaVar4.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 == 1) {
                                if (z13) {
                                }
                                hmwVar2.ab();
                                Float fValueOf2 = Float.valueOf(f3);
                                hja hjaVar5 = (hja) dhkVarD.f();
                                hmlVarC.v(-1093194547);
                                iOrdinal3 = hjaVar5.ordinal();
                                if (iOrdinal3 == 0) {
                                    f4 = 1.0f;
                                    hmwVar2.ab();
                                    final hsf hsfVarF3 = dhy.f(dhkVarD, fValueOf2, Float.valueOf(f4), hkxVar.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 196608);
                                    hky hkyVar = new hky(dewVarB);
                                    hja hjaVar6 = (hja) dhkVarD.e();
                                    hmlVarC.v(-1258455321);
                                    iOrdinal4 = hjaVar6.ordinal();
                                    if (iOrdinal4 != 0) {
                                        if (iOrdinal4 == 1) {
                                            if (z13) {
                                                f5 = 0.0f;
                                            }
                                            hmwVar2.ab();
                                            Float fValueOf3 = Float.valueOf(f5);
                                            hja hjaVar7 = (hja) dhkVarD.f();
                                            hmlVarC.v(-1258455321);
                                            iOrdinal5 = hjaVar7.ordinal();
                                            if (iOrdinal5 != 0) {
                                                if (iOrdinal5 == 1) {
                                                    if (z13) {
                                                        f6 = 0.0f;
                                                    }
                                                }
                                            }
                                            int i14 = i12 << 18;
                                            int i15 = i13 << 21;
                                            int i16 = i12 >> 3;
                                            i8 = i - 1;
                                            hmwVar2.ab();
                                            hsfVarF = dhy.f(dhkVarD, fValueOf3, Float.valueOf(f6), hkyVar.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 196608);
                                            dew dewVarB2 = gpg.b(5, hmlVarC);
                                            hkw hkwVar = new hkw(dewVarB2);
                                            hja hjaVar8 = (hja) dhkVarD.f();
                                            hmlVarC.v(-12973394);
                                            int[] iArr = hkz.a;
                                            long j6 = iArr[hjaVar8.ordinal()] != 1 ? j5 : j4;
                                            hmwVar2.ab();
                                            ilgVarF = ije.f(j6);
                                            zD = hmlVarC.D(ilgVarF);
                                            objS = hmwVar2.S();
                                            if (!zD || objS == hmk.a) {
                                                objS = cys.a.invoke(ilgVarF);
                                                hmwVar2.af(objS);
                                            }
                                            dib dibVar2 = (dib) objS;
                                            hja hjaVar9 = (hja) dhkVarD.e();
                                            hmlVarC.v(-12973394);
                                            long j7 = iArr[hjaVar9.ordinal()] != 1 ? j5 : j4;
                                            hmwVar2.ab();
                                            ije ijeVar = new ije(j7);
                                            hja hjaVar10 = (hja) dhkVarD.f();
                                            hmlVarC.v(-12973394);
                                            long j8 = iArr[hjaVar10.ordinal()] != 1 ? j5 : j4;
                                            hmwVar2.ab();
                                            hsf hsfVarF4 = dhy.f(dhkVarD, ijeVar, new ije(j8), hkwVar.a(dhkVarD.d(), hmlVarC, 0), dibVar2, hmlVarC, 196608);
                                            hku hkuVar = new hku(dewVarB2);
                                            hmlVarC.v(-464752477);
                                            hmwVar2.ab();
                                            ilgVarF2 = ije.f(j2);
                                            zD2 = hmlVarC.D(ilgVarF2);
                                            objS2 = hmwVar2.S();
                                            if (!zD2 || objS2 == hmk.a) {
                                                objS2 = cys.a.invoke(ilgVarF2);
                                                hmwVar2.af(objS2);
                                            }
                                            hmlVarC.v(-464752477);
                                            hmwVar2.ab();
                                            ije ijeVar2 = new ije(j2);
                                            hmlVarC.v(-464752477);
                                            hmwVar2.ab();
                                            hsf hsfVarF5 = dhy.f(dhkVarD, ijeVar2, new ije(j2), hkuVar.a(dhkVarD.d(), hmlVarC, 0), (dib) objS2, hmlVarC, 196608);
                                            objS3 = hmwVar2.S();
                                            obj = hmk.a;
                                            if (objS3 == obj) {
                                                objS3 = new hkt();
                                                hmwVar2.af(objS3);
                                            }
                                            hkt hktVar = (hkt) objS3;
                                            if (fdauVar != null) {
                                                hmlVarC.v(-1891724857);
                                                hmwVar2.ab();
                                                gxiVar2 = gxiVar;
                                                hsfVar = hsfVarF2;
                                                i9 = i12;
                                                hwvVarD = null;
                                                jyqVar = jyqVar3;
                                                jyqVar2 = jyqVar4;
                                                z8 = true;
                                            } else {
                                                hmlVarC.v(-1891724856);
                                                hsfVar = hsfVarF2;
                                                i9 = i12;
                                                jyqVar = jyqVar3;
                                                jyqVar2 = jyqVar4;
                                                z8 = true;
                                                gxiVar2 = gxiVar;
                                                hwvVarD = hxe.d(-1076580032, new hko(jyqVar, jyqVar2, hsfVar, hsfVarF5, z12, hsfVarF4, fdauVar, hktVar), hmlVarC);
                                                hmwVar2.ab();
                                            }
                                            long j9 = z2 ? gxiVar2.p : z3 ? gxiVar2.q : zBooleanValue ? gxiVar2.n : gxiVar2.o;
                                            objS4 = hmwVar2.S();
                                            if (objS4 == obj) {
                                                hsi hsiVar = hsi.a;
                                                fdae fdaeVar = new fdae() { // from class: hjz
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdae
                                                    public final Object invoke() {
                                                        return Boolean.valueOf(((Number) hsfVarF3.a()).floatValue() > 0.0f);
                                                    }
                                                };
                                                hxn hxnVar = hrp.a;
                                                hnt hntVar = new hnt(fdaeVar, hsiVar);
                                                hmwVar2.af(hntVar);
                                                objS4 = hntVar;
                                            }
                                            hsf hsfVar4 = (hsf) objS4;
                                            if (fdatVar2 == null && charSequence.length() == 0 && ((Boolean) hsfVar4.a()).booleanValue()) {
                                                hmlVarC.v(-1890614343);
                                                fdatVar7 = fdatVar3;
                                                egcVar2 = egcVar;
                                                gxiVar3 = gxiVar;
                                                hmwVar = hmwVar2;
                                                hsfVar2 = hsfVar;
                                                hwvVar = hwvVarD;
                                                hsfVar3 = hsfVarF;
                                                fdatVar6 = fdatVar5;
                                                obj2 = obj;
                                                jyq jyqVar5 = jyqVar;
                                                fdatVar8 = fdatVar4;
                                                hwv hwvVarD2 = hxe.d(1405547205, new hkq(hsfVarF3, j9, jyqVar5, fdatVar2), hmlVarC);
                                                hmwVar.ab();
                                                hwvVar2 = hwvVarD2;
                                            } else {
                                                fdatVar7 = fdatVar3;
                                                fdatVar8 = fdatVar4;
                                                egcVar2 = egcVar;
                                                gxiVar3 = gxiVar2;
                                                hmwVar = hmwVar2;
                                                hsfVar2 = hsfVar;
                                                hwvVar = hwvVarD;
                                                hsfVar3 = hsfVarF;
                                                fdatVar6 = fdatVar5;
                                                obj2 = obj;
                                                hmlVarC.v(-1890218102);
                                                hmwVar.ab();
                                                hwvVar2 = null;
                                            }
                                            if (z2) {
                                                long j10 = gxiVar3.x;
                                            } else if (z3) {
                                                long j11 = gxiVar3.y;
                                            } else if (zBooleanValue) {
                                                long j12 = gxiVar3.v;
                                            } else {
                                                long j13 = gxiVar3.w;
                                            }
                                            objS5 = hmwVar.S();
                                            if (objS5 == obj2) {
                                                hsi hsiVar2 = hsi.a;
                                                fdae fdaeVar2 = new fdae() { // from class: hka
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdae
                                                    public final Object invoke() {
                                                        return Boolean.valueOf(((Number) hsfVar3.a()).floatValue() > 0.0f);
                                                    }
                                                };
                                                hxn hxnVar2 = hrp.a;
                                                hnt hntVar2 = new hnt(fdaeVar2, hsiVar2);
                                                hmwVar.af(hntVar2);
                                                objS5 = hntVar2;
                                            }
                                            hmlVarC.v(-1889502870);
                                            hmwVar.ab();
                                            if (z2) {
                                                long j14 = gxiVar3.B;
                                            } else if (z3) {
                                                long j15 = gxiVar3.C;
                                            } else if (zBooleanValue) {
                                                long j16 = gxiVar3.z;
                                            } else {
                                                long j17 = gxiVar3.A;
                                            }
                                            hmlVarC.v(-1888927510);
                                            hmwVar.ab();
                                            if (z2) {
                                                long j18 = gxiVar3.d;
                                            } else if (z3) {
                                                long j19 = gxiVar3.e;
                                            } else if (zBooleanValue) {
                                                long j20 = gxiVar3.b;
                                            } else {
                                                long j21 = gxiVar3.c;
                                            }
                                            hmlVarC.v(-1888752639);
                                            hmwVar.ab();
                                            long j22 = z2 ? gxiVar3.h : z3 ? gxiVar3.i : zBooleanValue ? gxiVar3.f : gxiVar3.g;
                                            if (fdatVar7 != null) {
                                                hmlVarC.v(-1888472864);
                                                hmwVar.ab();
                                                hwvVar3 = null;
                                            } else {
                                                hmlVarC.v(-1888472863);
                                                hwv hwvVarD3 = hxe.d(1334518521, new hks(j22, fdatVar7), hmlVarC);
                                                hmwVar.ab();
                                                hwvVar3 = hwvVarD3;
                                            }
                                            if (z2) {
                                                j = gxiVar3.t;
                                                z10 = z3;
                                                z9 = false;
                                            } else if (z3) {
                                                j = gxiVar3.u;
                                                z9 = z8;
                                                z10 = z9;
                                            } else {
                                                j = zBooleanValue ? gxiVar3.r : gxiVar3.s;
                                                z9 = z8;
                                                z10 = false;
                                            }
                                            if (fdatVar8 != null) {
                                                hmlVarC.v(-1888179387);
                                                hmwVar.ab();
                                                hwvVar4 = null;
                                            } else {
                                                hmlVarC.v(-1888179386);
                                                hwv hwvVarD4 = hxe.d(837168720, new hkr(j, jyqVar2, fdatVar8), hmlVarC);
                                                hmwVar.ab();
                                                hwvVar4 = hwvVarD4;
                                            }
                                            if (i8 == 0) {
                                                int i17 = i14 & 1879048192;
                                                int i18 = i15 & 234881024;
                                                int i19 = (i16 & 112) | 6;
                                                hmlVarC.v(-1886783239);
                                                Object objS6 = hmwVar.S();
                                                if (objS6 == obj2) {
                                                    i10 = i17;
                                                    i11 = i18;
                                                    hpl hplVar = new hpl(new ihz(0L), hsi.a);
                                                    hmwVar.af(hplVar);
                                                    objS6 = hplVar;
                                                } else {
                                                    i10 = i17;
                                                    i11 = i18;
                                                }
                                                final hox hoxVar = (hox) objS6;
                                                hwv hwvVarD5 = hxe.d(528115858, new hkl(hoxVar, gxwVar, egcVar2, fdatVar6), hmlVarC);
                                                hwv hwvVar5 = hwvVar4;
                                                ico icoVar = ics.e;
                                                final hsf hsfVar5 = hsfVar2;
                                                hla hlaVar = new hla(new fdca(hsfVar5) { // from class: hkj
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdca, defpackage.fdee
                                                    public final Object a() {
                                                        return ((hsf) this.g).a();
                                                    }
                                                });
                                                boolean zD3 = hmlVarC.D(hsfVar5) | ((i9 & 7168) == 2048 ? z8 : false);
                                                Object objS7 = hmwVar.S();
                                                if (zD3 || objS7 == obj2) {
                                                    objS7 = new fdap() { // from class: hkb
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.fdap
                                                        public final Object invoke(Object obj3) {
                                                            float fFloatValue = ((Number) hsfVar5.a()).floatValue();
                                                            long j23 = ((ihz) obj3).a;
                                                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j23 >> 32)) * fFloatValue;
                                                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j23 & 4294967295L)) * fFloatValue;
                                                            hox hoxVar2 = hoxVar;
                                                            if (Float.intBitsToFloat((int) (((ihz) hoxVar2.a()).a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((ihz) hoxVar2.a()).a & 4294967295L)) != fIntBitsToFloat2) {
                                                                hoxVar2.b(new ihz((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(fIntBitsToFloat2))));
                                                            }
                                                            return fctx.a;
                                                        }
                                                    };
                                                    hmwVar.af(objS7);
                                                }
                                                hmlVarC = hmlVarC;
                                                gpy.c(icoVar, fdatVar, hwvVar2, hwvVar, hwvVar3, z, gxwVar, hlaVar, (fdap) objS7, hwvVarD5, hwvVar5, egcVar2, hmlVarC, i19 | i11 | i10, ((i13 >> 3) & 57344) | 384);
                                                hmwVar.ab();
                                            } else {
                                                final hsf hsfVar6 = hsfVar2;
                                                hmlVarC.v(-1887834697);
                                                gxu.b(ics.e, fdatVar, hwvVar, hwvVar2, hwvVar3, z, gxwVar, new hla(new fdca(hsfVar6) { // from class: hki
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdca, defpackage.fdee
                                                    public final Object a() {
                                                        return ((hsf) this.g).a();
                                                    }
                                                }), hxe.d(-1729858187, new hkm(fdatVar6), hmlVarC), hwvVar4, egcVar, hmlVarC, (i14 & 1879048192) | (i15 & 234881024) | (i16 & 112) | 6, ((i13 >> 6) & 7168) | 48);
                                                hmlVarC = hmlVarC;
                                                hmwVar.ab();
                                            }
                                            z6 = z9;
                                            z7 = z10;
                                        }
                                    }
                                    f5 = 1.0f;
                                    hmwVar2.ab();
                                    Float fValueOf32 = Float.valueOf(f5);
                                    hja hjaVar72 = (hja) dhkVarD.f();
                                    hmlVarC.v(-1258455321);
                                    iOrdinal5 = hjaVar72.ordinal();
                                    if (iOrdinal5 != 0) {
                                    }
                                    int i142 = i12 << 18;
                                    int i152 = i13 << 21;
                                    int i162 = i12 >> 3;
                                    i8 = i - 1;
                                    hmwVar2.ab();
                                    hsfVarF = dhy.f(dhkVarD, fValueOf32, Float.valueOf(f6), hkyVar.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 196608);
                                    dew dewVarB22 = gpg.b(5, hmlVarC);
                                    hkw hkwVar2 = new hkw(dewVarB22);
                                    hja hjaVar82 = (hja) dhkVarD.f();
                                    hmlVarC.v(-12973394);
                                    int[] iArr2 = hkz.a;
                                    if (iArr2[hjaVar82.ordinal()] != 1) {
                                    }
                                    hmwVar2.ab();
                                    ilgVarF = ije.f(j6);
                                    zD = hmlVarC.D(ilgVarF);
                                    objS = hmwVar2.S();
                                    if (!zD) {
                                        objS = cys.a.invoke(ilgVarF);
                                        hmwVar2.af(objS);
                                        dib dibVar22 = (dib) objS;
                                        hja hjaVar92 = (hja) dhkVarD.e();
                                        hmlVarC.v(-12973394);
                                        if (iArr2[hjaVar92.ordinal()] != 1) {
                                        }
                                        hmwVar2.ab();
                                        ije ijeVar3 = new ije(j7);
                                        hja hjaVar102 = (hja) dhkVarD.f();
                                        hmlVarC.v(-12973394);
                                        if (iArr2[hjaVar102.ordinal()] != 1) {
                                        }
                                        hmwVar2.ab();
                                        hsf hsfVarF42 = dhy.f(dhkVarD, ijeVar3, new ije(j8), hkwVar2.a(dhkVarD.d(), hmlVarC, 0), dibVar22, hmlVarC, 196608);
                                        hku hkuVar2 = new hku(dewVarB22);
                                        hmlVarC.v(-464752477);
                                        hmwVar2.ab();
                                        ilgVarF2 = ije.f(j2);
                                        zD2 = hmlVarC.D(ilgVarF2);
                                        objS2 = hmwVar2.S();
                                        if (!zD2) {
                                            objS2 = cys.a.invoke(ilgVarF2);
                                            hmwVar2.af(objS2);
                                            hmlVarC.v(-464752477);
                                            hmwVar2.ab();
                                            ije ijeVar22 = new ije(j2);
                                            hmlVarC.v(-464752477);
                                            hmwVar2.ab();
                                            hsf hsfVarF52 = dhy.f(dhkVarD, ijeVar22, new ije(j2), hkuVar2.a(dhkVarD.d(), hmlVarC, 0), (dib) objS2, hmlVarC, 196608);
                                            objS3 = hmwVar2.S();
                                            obj = hmk.a;
                                            if (objS3 == obj) {
                                            }
                                            hkt hktVar2 = (hkt) objS3;
                                            if (fdauVar != null) {
                                            }
                                            if (z2) {
                                            }
                                            objS4 = hmwVar2.S();
                                            if (objS4 == obj) {
                                            }
                                            hsf hsfVar42 = (hsf) objS4;
                                            if (fdatVar2 == null) {
                                                fdatVar7 = fdatVar3;
                                                fdatVar8 = fdatVar4;
                                                egcVar2 = egcVar;
                                                gxiVar3 = gxiVar2;
                                                hmwVar = hmwVar2;
                                                hsfVar2 = hsfVar;
                                                hwvVar = hwvVarD;
                                                hsfVar3 = hsfVarF;
                                                fdatVar6 = fdatVar5;
                                                obj2 = obj;
                                                hmlVarC.v(-1890218102);
                                                hmwVar.ab();
                                                hwvVar2 = null;
                                                if (z2) {
                                                }
                                                objS5 = hmwVar.S();
                                                if (objS5 == obj2) {
                                                }
                                                hmlVarC.v(-1889502870);
                                                hmwVar.ab();
                                                if (z2) {
                                                }
                                                hmlVarC.v(-1888927510);
                                                hmwVar.ab();
                                                if (z2) {
                                                }
                                                hmlVarC.v(-1888752639);
                                                hmwVar.ab();
                                                if (z2) {
                                                }
                                                if (fdatVar7 != null) {
                                                }
                                                if (z2) {
                                                }
                                                if (fdatVar8 != null) {
                                                }
                                                if (i8 == 0) {
                                                }
                                                z6 = z9;
                                                z7 = z10;
                                            }
                                        }
                                    }
                                } else {
                                    if (iOrdinal3 == 1) {
                                        if (z13) {
                                        }
                                        hmwVar2.ab();
                                        final hsf hsfVarF32 = dhy.f(dhkVarD, fValueOf2, Float.valueOf(f4), hkxVar.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 196608);
                                        hky hkyVar2 = new hky(dewVarB);
                                        hja hjaVar62 = (hja) dhkVarD.e();
                                        hmlVarC.v(-1258455321);
                                        iOrdinal4 = hjaVar62.ordinal();
                                        if (iOrdinal4 != 0) {
                                        }
                                        f5 = 1.0f;
                                        hmwVar2.ab();
                                        Float fValueOf322 = Float.valueOf(f5);
                                        hja hjaVar722 = (hja) dhkVarD.f();
                                        hmlVarC.v(-1258455321);
                                        iOrdinal5 = hjaVar722.ordinal();
                                        if (iOrdinal5 != 0) {
                                        }
                                        int i1422 = i12 << 18;
                                        int i1522 = i13 << 21;
                                        int i1622 = i12 >> 3;
                                        i8 = i - 1;
                                        hmwVar2.ab();
                                        hsfVarF = dhy.f(dhkVarD, fValueOf322, Float.valueOf(f6), hkyVar2.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 196608);
                                        dew dewVarB222 = gpg.b(5, hmlVarC);
                                        hkw hkwVar22 = new hkw(dewVarB222);
                                        hja hjaVar822 = (hja) dhkVarD.f();
                                        hmlVarC.v(-12973394);
                                        int[] iArr22 = hkz.a;
                                        if (iArr22[hjaVar822.ordinal()] != 1) {
                                        }
                                        hmwVar2.ab();
                                        ilgVarF = ije.f(j6);
                                        zD = hmlVarC.D(ilgVarF);
                                        objS = hmwVar2.S();
                                        if (!zD) {
                                        }
                                    }
                                    f4 = 0.0f;
                                    hmwVar2.ab();
                                    final hsf hsfVarF322 = dhy.f(dhkVarD, fValueOf2, Float.valueOf(f4), hkxVar.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 196608);
                                    hky hkyVar22 = new hky(dewVarB);
                                    hja hjaVar622 = (hja) dhkVarD.e();
                                    hmlVarC.v(-1258455321);
                                    iOrdinal4 = hjaVar622.ordinal();
                                    if (iOrdinal4 != 0) {
                                    }
                                    f5 = 1.0f;
                                    hmwVar2.ab();
                                    Float fValueOf3222 = Float.valueOf(f5);
                                    hja hjaVar7222 = (hja) dhkVarD.f();
                                    hmlVarC.v(-1258455321);
                                    iOrdinal5 = hjaVar7222.ordinal();
                                    if (iOrdinal5 != 0) {
                                    }
                                    int i14222 = i12 << 18;
                                    int i15222 = i13 << 21;
                                    int i16222 = i12 >> 3;
                                    i8 = i - 1;
                                    hmwVar2.ab();
                                    hsfVarF = dhy.f(dhkVarD, fValueOf3222, Float.valueOf(f6), hkyVar22.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 196608);
                                    dew dewVarB2222 = gpg.b(5, hmlVarC);
                                    hkw hkwVar222 = new hkw(dewVarB2222);
                                    hja hjaVar8222 = (hja) dhkVarD.f();
                                    hmlVarC.v(-12973394);
                                    int[] iArr222 = hkz.a;
                                    if (iArr222[hjaVar8222.ordinal()] != 1) {
                                    }
                                    hmwVar2.ab();
                                    ilgVarF = ije.f(j6);
                                    zD = hmlVarC.D(ilgVarF);
                                    objS = hmwVar2.S();
                                    if (!zD) {
                                    }
                                }
                            }
                            f3 = 0.0f;
                            hmwVar2.ab();
                            Float fValueOf22 = Float.valueOf(f3);
                            hja hjaVar52 = (hja) dhkVarD.f();
                            hmlVarC.v(-1093194547);
                            iOrdinal3 = hjaVar52.ordinal();
                            if (iOrdinal3 == 0) {
                            }
                        }
                        f3 = 1.0f;
                        hmwVar2.ab();
                        Float fValueOf222 = Float.valueOf(f3);
                        hja hjaVar522 = (hja) dhkVarD.f();
                        hmlVarC.v(-1093194547);
                        iOrdinal3 = hjaVar522.ordinal();
                        if (iOrdinal3 == 0) {
                        }
                    } else {
                        if (iOrdinal == 1) {
                            if (z13) {
                                f2 = 0.0f;
                            }
                            hmwVar2.ab();
                            hsf hsfVarF22 = dhy.f(dhkVarD, fValueOf, Float.valueOf(f2), hkvVar.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 196608);
                            dew dewVarB3 = gpg.b(5, hmlVarC);
                            hkx hkxVar2 = new hkx(dewVarB3, gpg.b(6, hmlVarC));
                            hja hjaVar42 = (hja) dhkVarD.e();
                            hmlVarC.v(-1093194547);
                            iOrdinal2 = hjaVar42.ordinal();
                            if (iOrdinal2 != 0) {
                            }
                            f3 = 1.0f;
                            hmwVar2.ab();
                            Float fValueOf2222 = Float.valueOf(f3);
                            hja hjaVar5222 = (hja) dhkVarD.f();
                            hmlVarC.v(-1093194547);
                            iOrdinal3 = hjaVar5222.ordinal();
                            if (iOrdinal3 == 0) {
                            }
                        }
                        f2 = 1.0f;
                        hmwVar2.ab();
                        hsf hsfVarF222 = dhy.f(dhkVarD, fValueOf, Float.valueOf(f2), hkvVar.a(dhkVarD.d(), hmlVarC, 0), dibVar, hmlVarC, 196608);
                        dew dewVarB32 = gpg.b(5, hmlVarC);
                        hkx hkxVar22 = new hkx(dewVarB32, gpg.b(6, hmlVarC));
                        hja hjaVar422 = (hja) dhkVarD.e();
                        hmlVarC.v(-1093194547);
                        iOrdinal2 = hjaVar422.ordinal();
                        if (iOrdinal2 != 0) {
                        }
                        f3 = 1.0f;
                        hmwVar2.ab();
                        Float fValueOf22222 = Float.valueOf(f3);
                        hja hjaVar52222 = (hja) dhkVarD.f();
                        hmlVarC.v(-1093194547);
                        iOrdinal3 = hjaVar52222.ordinal();
                        if (iOrdinal3 == 0) {
                        }
                    }
                }
            }
            f = 1.0f;
            hmw hmwVar22 = (hmw) hmlVarC;
            hmwVar22.ab();
            Float fValueOf4 = Float.valueOf(f);
            hja hjaVar32 = (hja) dhkVarD.f();
            hmlVarC.v(-1436405362);
            iOrdinal = hjaVar32.ordinal();
            if (iOrdinal == 0) {
            }
        } else {
            fdatVar6 = fdatVar5;
            hmlVarC.s();
            z6 = z2;
            z7 = z3;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: hkc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    int i20 = i;
                    CharSequence charSequence2 = charSequence;
                    fdat fdatVar9 = fdatVar;
                    gxw gxwVar2 = gxwVar;
                    fdau fdauVar2 = fdauVar;
                    fdat fdatVar10 = fdatVar2;
                    fdat fdatVar11 = fdatVar3;
                    fdat fdatVar12 = fdatVar4;
                    boolean z14 = z;
                    boolean z15 = z6;
                    boolean z16 = z7;
                    ebk ebkVar2 = ebkVar;
                    egc egcVar3 = egcVar;
                    gxi gxiVar4 = gxiVar;
                    int i21 = i2;
                    hlb.h(i20, charSequence2, fdatVar9, gxwVar2, fdauVar2, fdatVar10, fdatVar11, fdatVar12, z14, z15, z16, ebkVar2, egcVar3, gxiVar4, fdatVar6, (hml) obj3, hpy.a(i21 | 1), hpy.a(i3));
                    return fctx.a;
                }
            };
        }
    }
}
