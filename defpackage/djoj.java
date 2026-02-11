package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djoj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:145:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final ede edeVar, final evya evyaVar, boolean z, fdae fdaeVar, hml hmlVar, final int i, final int i2) {
        int i3;
        fdae fdaeVar2;
        fdae fdaeVar3;
        boolean zD;
        hmw hmwVar;
        Object objS;
        qrs qrsVarD;
        hmw hmwVar2;
        int i4;
        iby ibyVar;
        iva ivaVar;
        boolean z2;
        int i5;
        boolean zD2;
        Object objS2;
        hmw hmwVar3;
        final boolean z3;
        final fdae fdaeVar4;
        hpx hpxVarL;
        int i6 = i & 6;
        hml hmlVarC = hmlVar.c(-1279019314);
        if (i6 == 0) {
            i3 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 1) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.D(evyaVar) ? 16 : 32;
        }
        int i7 = i2 & 2;
        boolean z4 = i7 == 0;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                fdaeVar2 = fdaeVar;
                i3 |= true != hmlVarC.F(fdaeVar2) ? 1024 : 2048;
            }
            if ((i3 & 1171) == 1170 || !hmlVarC.I()) {
                boolean z5 = z & z4;
                fdaeVar3 = i8 == 0 ? null : fdaeVar2;
                String str = (dljt.g(hmlVarC) || (evyaVar.b & 1) == 0) ? evyaVar.c : evyaVar.g;
                str.getClass();
                hmlVarC.v(5004770);
                zD = hmlVarC.D(str);
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                if (!zD || objS == hmk.a) {
                    hpl hplVar = new hpl(false, hsi.a);
                    hmwVar.af(hplVar);
                    objS = hplVar;
                }
                hox hoxVar = (hox) objS;
                hmwVar.ab();
                qrsVarD = qsm.d(new qrw(str), hmlVarC);
                String str2 = str;
                hmw hmwVar4 = hmwVar;
                final qrk qrkVarA = qqp.a(qrsVarD.a(), ((Boolean) hoxVar.a()).booleanValue(), false, null, 0.0f, 0, hmlVarC, 0, 1020);
                hmlVarC.v(-776894832);
                if (fdaeVar3 == null && qrkVarA.e() == 1.0f) {
                    fdaeVar3.invoke();
                } else {
                    if (qrsVarD.a() == null) {
                        hmlVarC.v(1849434622);
                        Object objS3 = hmwVar4.S();
                        Object obj = hmk.a;
                        if (objS3 == obj) {
                            objS3 = new hpf(0.0f);
                            hmwVar2 = hmwVar4;
                            hmwVar2.af(objS3);
                        } else {
                            hmwVar2 = hmwVar4;
                        }
                        final hrg hrgVar = (hrg) objS3;
                        hmwVar2.ab();
                        final Float fC = dljt.c(hmlVarC);
                        hmlVarC.v(-776881523);
                        ico icoVar = ics.e;
                        ics icsVarA = joj.a(edeVar.b(icoVar), "LottieEffectAnimation");
                        hmlVarC.v(5004770);
                        Object objS4 = hmwVar2.S();
                        if (objS4 == obj) {
                            objS4 = new fdap() { // from class: djoe
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    ikl iklVar = (ikl) obj2;
                                    iklVar.getClass();
                                    hrg hrgVar2 = hrgVar;
                                    if (hrgVar2.c() == 0.0f) {
                                        hrgVar2.h(Float.intBitsToFloat((int) (iklVar.r & 4294967295L)));
                                    }
                                    return fctx.a;
                                }
                            };
                            hmwVar2.af(objS4);
                        }
                        hmwVar2.ab();
                        ics icsVarA2 = ijn.a(icsVarA, (fdap) objS4);
                        if (z5 && hrgVar.c() != 0.0f) {
                            ics icsVarA3 = ecs.a(icoVar, 1.0f, false);
                            hmlVarC.v(5004770);
                            Object objS5 = hmwVar2.S();
                            if (objS5 == obj) {
                                objS5 = new fdap() { // from class: djof
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj2) {
                                        ikl iklVar = (ikl) obj2;
                                        iklVar.getClass();
                                        iklVar.E((-hrgVar.c()) / 2.0f);
                                        iklVar.x(1500.0f / Float.intBitsToFloat((int) (iklVar.r >> 32)));
                                        iklVar.y(1500.0f / Float.intBitsToFloat((int) (iklVar.r & 4294967295L)));
                                        return fctx.a;
                                    }
                                };
                                hmwVar2.af(objS5);
                            }
                            hmwVar2.ab();
                            icsVarA2 = icsVarA2.a(ijn.a(icsVarA3, (fdap) objS5));
                        }
                        ics icsVar = icsVarA2;
                        hmwVar2.ab();
                        qnm qnmVarA = qrsVarD.a();
                        int i9 = 8;
                        switch (evyaVar.e) {
                            case 0:
                                i4 = 2;
                                break;
                            case 1:
                                i4 = 3;
                                break;
                            case 2:
                                i4 = 4;
                                break;
                            case 3:
                                i4 = 5;
                                break;
                            case 4:
                                i4 = 6;
                                break;
                            case 5:
                                i4 = 7;
                                break;
                            case 6:
                                i4 = 8;
                                break;
                            case 7:
                                i4 = 9;
                                break;
                            case 8:
                                i4 = 10;
                                break;
                            case 9:
                                i4 = 11;
                                break;
                            default:
                                i4 = 0;
                                break;
                        }
                        if (i4 == 0) {
                            i4 = 1;
                        }
                        switch (i4 - 2) {
                            case 1:
                                ibyVar = ibw.a;
                                break;
                            case 2:
                                ibyVar = ibw.b;
                                break;
                            case 3:
                                ibyVar = ibw.c;
                                break;
                            case 4:
                                ibyVar = ibw.d;
                                break;
                            case 5:
                                ibyVar = ibw.e;
                                break;
                            case 6:
                                ibyVar = ibw.f;
                                break;
                            case 7:
                                ibyVar = ibw.g;
                                break;
                            case 8:
                                ibyVar = ibw.h;
                                break;
                            case 9:
                                ibyVar = ibw.i;
                                break;
                            default:
                                ibyVar = ibw.e;
                                break;
                        }
                        switch (evyaVar.d) {
                            case 0:
                                i9 = 2;
                                break;
                            case 1:
                                i9 = 3;
                                break;
                            case 2:
                                i9 = 4;
                                break;
                            case 3:
                                i9 = 5;
                                break;
                            case 4:
                                i9 = 6;
                                break;
                            case 5:
                                i9 = 7;
                                break;
                            case 6:
                                break;
                            case 7:
                                i9 = 9;
                                break;
                            default:
                                i9 = 0;
                                break;
                        }
                        if (i9 == 0) {
                            i9 = 1;
                        }
                        switch (i9 - 2) {
                            case 1:
                                ivaVar = iuz.a;
                                break;
                            case 2:
                                ivaVar = iuz.g;
                                break;
                            case 3:
                                ivaVar = iuz.c;
                                break;
                            case 4:
                                ivaVar = iuz.d;
                                break;
                            case 5:
                                ivaVar = iuz.b;
                                break;
                            case 6:
                                ivaVar = iuz.e;
                                break;
                            case 7:
                                ivaVar = iuz.f;
                                break;
                            default:
                                ivaVar = iuz.b;
                                break;
                        }
                        hmlVarC.v(-1633490746);
                        boolean zD3 = hmlVarC.D(fC) | hmlVarC.D(qrkVarA);
                        Object objS6 = hmwVar2.S();
                        if (zD3 || objS6 == obj) {
                            objS6 = new fdae() { // from class: djog
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    Float f = fC;
                                    return Float.valueOf(f != null ? f.floatValue() : qrkVarA.e());
                                }
                            };
                            hmwVar2.af(objS6);
                        }
                        hmwVar2.ab();
                        z2 = z5;
                        hmwVar4 = hmwVar2;
                        i5 = -1633490746;
                        qrj.b(qnmVarA, (fdae) objS6, icsVar, 2, null, ibyVar, ivaVar, false, hmlVarC, 1572864, 0, 6584);
                        hmlVarC = hmlVarC;
                    }
                    hmwVar4.ab();
                    hmlVarC.v(i5);
                    zD2 = hmlVarC.D(hoxVar) | ((i3 & 112) == 32);
                    objS2 = hmwVar4.S();
                    if (zD2 || objS2 == hmk.a) {
                        objS2 = new djoi(evyaVar, hoxVar, null);
                        hmwVar3 = hmwVar4;
                        hmwVar3.af(objS2);
                    } else {
                        hmwVar3 = hmwVar4;
                    }
                    hmwVar3.ab();
                    hob.g(str2, (fdat) objS2, hmlVarC);
                    z3 = z2;
                    fdaeVar4 = fdaeVar3;
                }
                z2 = z5;
                i5 = -1633490746;
                hmwVar4.ab();
                hmlVarC.v(i5);
                zD2 = hmlVarC.D(hoxVar) | ((i3 & 112) == 32);
                objS2 = hmwVar4.S();
                if (zD2) {
                    objS2 = new djoi(evyaVar, hoxVar, null);
                    hmwVar3 = hmwVar4;
                    hmwVar3.af(objS2);
                    hmwVar3.ab();
                    hob.g(str2, (fdat) objS2, hmlVarC);
                    z3 = z2;
                    fdaeVar4 = fdaeVar3;
                }
            } else {
                hmlVarC.s();
                z3 = z;
                fdaeVar4 = fdaeVar2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: djoh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj2, Object obj3) {
                        ((Integer) obj3).intValue();
                        ede edeVar2 = edeVar;
                        evya evyaVar2 = evyaVar;
                        boolean z6 = z3;
                        djoj.a(edeVar2, evyaVar2, z6, fdaeVar4, (hml) obj2, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 3072;
        fdaeVar2 = fdaeVar;
        if ((i3 & 1171) == 1170) {
            boolean z52 = z & z4;
            if (i8 == 0) {
            }
            if (dljt.g(hmlVarC)) {
                str.getClass();
                hmlVarC.v(5004770);
                zD = hmlVarC.D(str);
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                if (!zD) {
                    hpl hplVar2 = new hpl(false, hsi.a);
                    hmwVar.af(hplVar2);
                    objS = hplVar2;
                    hox hoxVar2 = (hox) objS;
                    hmwVar.ab();
                    qrsVarD = qsm.d(new qrw(str), hmlVarC);
                    String str22 = str;
                    hmw hmwVar42 = hmwVar;
                    final qrk qrkVarA2 = qqp.a(qrsVarD.a(), ((Boolean) hoxVar2.a()).booleanValue(), false, null, 0.0f, 0, hmlVarC, 0, 1020);
                    hmlVarC.v(-776894832);
                    if (fdaeVar3 == null) {
                        if (qrsVarD.a() == null) {
                            z2 = z52;
                            i5 = -1633490746;
                        }
                        hmwVar42.ab();
                        hmlVarC.v(i5);
                        zD2 = hmlVarC.D(hoxVar2) | ((i3 & 112) == 32);
                        objS2 = hmwVar42.S();
                        if (zD2) {
                        }
                    }
                }
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }
}
