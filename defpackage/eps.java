package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class eps {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r19v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r22v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r22v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r22v3, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r8v10, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r8v11, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r8v12, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ca A[Catch: emz -> 0x01b4, TryCatch #5 {emz -> 0x01b4, blocks: (B:32:0x00c6, B:34:0x00ca, B:36:0x00d9, B:38:0x00e8, B:44:0x00fa, B:48:0x0129), top: B:108:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e8 A[Catch: emz -> 0x01b4, TryCatch #5 {emz -> 0x01b4, blocks: (B:32:0x00c6, B:34:0x00ca, B:36:0x00d9, B:38:0x00e8, B:44:0x00fa, B:48:0x0129), top: B:108:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0227  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0182 -> B:100:0x018d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(epo epoVar, int i, int i2, int i3, kio kioVar, fcxy fcxyVar) throws Throwable {
        epr eprVar;
        int i4;
        int i5;
        int i6;
        epr eprVar2;
        final epo epoVar2;
        float fEn;
        float fEn2;
        float fEn3;
        fdce fdceVar;
        fdci fdciVar;
        final int i7;
        final int i8;
        final float f;
        final fdcg fdcgVar;
        float f2;
        epr eprVar3;
        float f3;
        int i9;
        int i10;
        deb debVarC;
        Float f4;
        boolean z;
        fdap fdapVar;
        epo epoVar3;
        int i11;
        int i12;
        epo epoVar4;
        int i13;
        epr eprVar4;
        int i14;
        float fMax;
        final epo epoVar5;
        final int i15;
        final fdci fdciVar2;
        float f5;
        int i16;
        float f6;
        if (fcxyVar instanceof epr) {
            eprVar = (epr) fcxyVar;
            int i17 = eprVar.i;
            if ((i17 & Integer.MIN_VALUE) != 0) {
                eprVar.i = i17 - Integer.MIN_VALUE;
            } else {
                eprVar = new epr(fcxyVar);
            }
        }
        Object obj = eprVar.h;
        fcyl fcylVar = fcyl.a;
        int i18 = eprVar.i;
        float f7 = 0.0f;
        int i19 = 1;
        if (i18 == 0) {
            fctl.b(obj);
            if (i < 0.0f) {
                ebs.c("Index should be non-negative");
            }
            try {
                fEn = kioVar.en(2500.0f);
                fEn2 = kioVar.en(1500.0f);
                fEn3 = kioVar.en(50.0f);
                fdceVar = new fdce();
                fdceVar.a = true;
                fdciVar = new fdci();
                fdciVar.a = dec.b(0.0f, 0.0f, 30);
            } catch (emz e) {
                e = e;
                i4 = 1;
            }
            if (!c(epoVar, i)) {
                int i20 = i > epoVar.b() ? 1 : 0;
                fdcg fdcgVar2 = new fdcg();
                fdcgVar2.a = 1;
                i7 = i2;
                i8 = i3;
                f = fEn2;
                fdcgVar = fdcgVar2;
                f2 = fEn;
                eprVar3 = eprVar;
                f3 = fEn3;
                i9 = i;
                i10 = i20;
                epoVar2 = epoVar;
                if (fdceVar.a) {
                }
                return fctx.a;
            }
            i4 = 1;
            try {
                throw new emz(epoVar.f(i), (deb) fdciVar.a);
            } catch (emz e2) {
                e = e2;
                i5 = i2;
                i6 = i;
                eprVar2 = eprVar;
                epoVar2 = epoVar;
                debVarC = dec.c(e.b, 0.0f, 0.0f, 30);
                final fdcf fdcfVar = new fdcf();
                final float f8 = e.a + i5;
                f4 = new Float(f8);
                if (((Number) debVarC.b()).floatValue() != 0.0f) {
                }
                fdapVar = new fdap() { // from class: epq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        float f9 = f8;
                        float fC = 0.0f;
                        ddy ddyVar = (ddy) obj2;
                        if (f9 > 0.0f) {
                            fC = fddu.d(((Number) ddyVar.a()).floatValue(), f9);
                        } else if (f9 < 0.0f) {
                            fC = fddu.c(((Number) ddyVar.a()).floatValue(), f9);
                        }
                        epo epoVar6 = epoVar2;
                        fdcf fdcfVar2 = fdcfVar;
                        float f10 = fC - fdcfVar2.a;
                        if (f10 != epoVar6.a(f10) || fC != ((Number) ddyVar.a()).floatValue()) {
                            ddyVar.c();
                        }
                        fdcfVar2.a += f10;
                        return fctx.a;
                    }
                };
                eprVar2.m = (ejn) epoVar2;
                eprVar2.j = null;
                eprVar2.k = null;
                eprVar2.l = null;
                eprVar2.a = i6;
                eprVar2.b = i5;
                eprVar2.i = 2;
                if (dgv.j(debVarC, f4, null, z, fdapVar, eprVar2, 2) != fcylVar) {
                }
                return fcylVar;
            }
        }
        if (i18 != 1) {
            if (i18 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = eprVar.b;
            i12 = eprVar.a;
            epoVar3 = eprVar.m;
            fctl.b(obj);
            epoVar3.e(i12, i11);
            return fctx.a;
        }
        i10 = eprVar.d;
        float f9 = eprVar.g;
        float f10 = eprVar.f;
        f2 = eprVar.e;
        int i21 = eprVar.c;
        i5 = eprVar.b;
        i6 = eprVar.a;
        fdcg fdcgVar3 = eprVar.l;
        fdci fdciVar3 = eprVar.k;
        fdceVar = eprVar.j;
        ejn ejnVar = eprVar.m;
        try {
            fctl.b(obj);
            epr eprVar5 = eprVar;
            f3 = f9;
            epoVar2 = ejnVar;
            fdciVar = fdciVar3;
            f6 = f10;
            eprVar3 = eprVar5;
            i4 = 1;
            i8 = i21;
            i7 = i5;
            try {
                try {
                    fdcgVar3.a += i4;
                } catch (emz e3) {
                    e = e3;
                    eprVar2 = eprVar3;
                    i5 = i7;
                }
            } catch (emz e4) {
                e = e4;
                epoVar4 = epoVar2;
                i13 = i9;
                eprVar4 = eprVar3;
                i4 = i19;
            }
            i19 = i4;
            f = f6;
            i9 = i6;
            fdcgVar = fdcgVar3;
            f7 = 0.0f;
        } catch (emz e5) {
            e = e5;
            epoVar2 = ejnVar;
            i4 = 1;
            eprVar2 = eprVar;
        }
        if (fdceVar.a && ((ejn) epoVar2).a.d().d() > 0) {
            try {
                try {
                    try {
                        try {
                            int iF = epoVar2.f(i9) + i7;
                            if (Math.abs(iF) >= f2) {
                                fMax = i10 != 0 ? f2 : -f2;
                            } else {
                                fMax = Math.max(Math.abs(iF), f3);
                                if (i10 == 0) {
                                    fMax = -fMax;
                                }
                            }
                            fdciVar.a = dec.c((deb) fdciVar.a, f7, f7, 30);
                            final fdcf fdcfVar2 = new fdcf();
                            deb debVar = (deb) fdciVar.a;
                            Float f11 = new Float(fMax);
                            int i22 = ((Number) ((deb) fdciVar.a).b()).floatValue() != f7 ? 0 : i19;
                            final boolean z2 = i19 == i10 ? 0 : i19;
                            fdap fdapVar2 = new fdap() { // from class: epp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    boolean z3 = z2;
                                    fdce fdceVar2 = fdceVar;
                                    int i23 = i15;
                                    int i24 = i7;
                                    epo epoVar6 = epoVar5;
                                    ddy ddyVar = (ddy) obj2;
                                    if (!eps.c(epoVar6, i23)) {
                                        float f12 = f;
                                        float fD = f12 > 0.0f ? fddu.d(((Number) ddyVar.a()).floatValue(), f12) : fddu.c(((Number) ddyVar.a()).floatValue(), f12);
                                        fdcf fdcfVar3 = fdcfVar2;
                                        float f13 = fD - fdcfVar3.a;
                                        float fA = epoVar6.a(f13);
                                        if (!eps.c(epoVar6, i23) && !eps.b(z3, epoVar6, i23, i24)) {
                                            if (f13 != fA) {
                                                ddyVar.c();
                                                fdceVar2.a = false;
                                                return fctx.a;
                                            }
                                            float f14 = f;
                                            fdcfVar3.a += f13;
                                            if (z3) {
                                                if (((Number) ddyVar.a()).floatValue() > f14) {
                                                    ddyVar.c();
                                                }
                                            } else if (((Number) ddyVar.a()).floatValue() < (-f14)) {
                                                ddyVar.c();
                                            }
                                            int i25 = i8;
                                            fdcg fdcgVar4 = fdcgVar;
                                            if (z3) {
                                                if (fdcgVar4.a >= 2 && i23 - epoVar6.d() > i25) {
                                                    epoVar6.e(i23 - i25, 0);
                                                }
                                            } else if (fdcgVar4.a >= 2 && epoVar6.b() - i23 > i25) {
                                                epoVar6.e(i25 + i23, 0);
                                            }
                                        }
                                    }
                                    if (!eps.b(z3, epoVar6, i23, i24)) {
                                        if (eps.c(epoVar6, i23)) {
                                            throw new emz(epoVar6.f(i23), (deb) fdciVar2.a);
                                        }
                                        return fctx.a;
                                    }
                                    epoVar6.e(i23, i24);
                                    fdceVar2.a = false;
                                    ddyVar.c();
                                    return fctx.a;
                                }
                            };
                            eprVar3.m = (ejn) epoVar4;
                            eprVar3.j = fdceVar;
                            eprVar3.k = fdciVar2;
                            eprVar3.l = fdcgVar3;
                            eprVar3.a = i13;
                            eprVar3.b = i14;
                            eprVar3.c = i16;
                            eprVar3.e = f2;
                            eprVar3.f = f5;
                            eprVar3.g = f3;
                            eprVar3.d = i10;
                            eprVar3.i = 1;
                            if (dgv.j(debVar, f11, null, i22, fdapVar2, eprVar4, 2) != fcylVar) {
                                i6 = i13;
                                fdciVar = fdciVar2;
                                i7 = i14;
                                i8 = i16;
                                eprVar3 = eprVar4;
                                f6 = f5;
                                epoVar2 = epoVar4;
                                fdcgVar3.a += i4;
                                i19 = i4;
                                f = f6;
                                i9 = i6;
                                fdcgVar = fdcgVar3;
                                f7 = 0.0f;
                                if (fdceVar.a) {
                                    int iF2 = epoVar2.f(i9) + i7;
                                    if (Math.abs(iF2) >= f2) {
                                    }
                                    fdciVar.a = dec.c((deb) fdciVar.a, f7, f7, 30);
                                    final fdcf fdcfVar22 = new fdcf();
                                    deb debVar2 = (deb) fdciVar.a;
                                    Float f112 = new Float(fMax);
                                    if (((Number) ((deb) fdciVar.a).b()).floatValue() != f7) {
                                    }
                                    if (i19 == i10) {
                                    }
                                    epoVar5 = epoVar2;
                                    i15 = i9;
                                    final fdce fdceVar2 = fdceVar;
                                    fdciVar2 = fdciVar;
                                    final float f12 = fMax;
                                    fdap fdapVar22 = new fdap() { // from class: epp
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj2) {
                                            boolean z3 = z2;
                                            fdce fdceVar22 = fdceVar2;
                                            int i23 = i15;
                                            int i24 = i7;
                                            epo epoVar6 = epoVar5;
                                            ddy ddyVar = (ddy) obj2;
                                            if (!eps.c(epoVar6, i23)) {
                                                float f122 = f12;
                                                float fD = f122 > 0.0f ? fddu.d(((Number) ddyVar.a()).floatValue(), f122) : fddu.c(((Number) ddyVar.a()).floatValue(), f122);
                                                fdcf fdcfVar3 = fdcfVar22;
                                                float f13 = fD - fdcfVar3.a;
                                                float fA = epoVar6.a(f13);
                                                if (!eps.c(epoVar6, i23) && !eps.b(z3, epoVar6, i23, i24)) {
                                                    if (f13 != fA) {
                                                        ddyVar.c();
                                                        fdceVar22.a = false;
                                                        return fctx.a;
                                                    }
                                                    float f14 = f;
                                                    fdcfVar3.a += f13;
                                                    if (z3) {
                                                        if (((Number) ddyVar.a()).floatValue() > f14) {
                                                            ddyVar.c();
                                                        }
                                                    } else if (((Number) ddyVar.a()).floatValue() < (-f14)) {
                                                        ddyVar.c();
                                                    }
                                                    int i25 = i8;
                                                    fdcg fdcgVar4 = fdcgVar;
                                                    if (z3) {
                                                        if (fdcgVar4.a >= 2 && i23 - epoVar6.d() > i25) {
                                                            epoVar6.e(i23 - i25, 0);
                                                        }
                                                    } else if (fdcgVar4.a >= 2 && epoVar6.b() - i23 > i25) {
                                                        epoVar6.e(i25 + i23, 0);
                                                    }
                                                }
                                            }
                                            if (!eps.b(z3, epoVar6, i23, i24)) {
                                                if (eps.c(epoVar6, i23)) {
                                                    throw new emz(epoVar6.f(i23), (deb) fdciVar2.a);
                                                }
                                                return fctx.a;
                                            }
                                            epoVar6.e(i23, i24);
                                            fdceVar22.a = false;
                                            ddyVar.c();
                                            return fctx.a;
                                        }
                                    };
                                    i13 = i15;
                                    fdceVar = fdceVar2;
                                    f5 = f;
                                    fdcgVar3 = fdcgVar;
                                    i16 = i8;
                                    i14 = i7;
                                    epoVar4 = epoVar5;
                                    eprVar3.m = (ejn) epoVar4;
                                    eprVar3.j = fdceVar;
                                    eprVar3.k = fdciVar2;
                                    eprVar3.l = fdcgVar3;
                                    eprVar3.a = i13;
                                    eprVar3.b = i14;
                                    eprVar3.c = i16;
                                    eprVar3.e = f2;
                                    eprVar3.f = f5;
                                    eprVar3.g = f3;
                                    eprVar3.d = i10;
                                    i4 = 1;
                                    eprVar3.i = 1;
                                    eprVar4 = eprVar3;
                                    if (dgv.j(debVar2, f112, null, i22, fdapVar22, eprVar4, 2) != fcylVar) {
                                    }
                                }
                            }
                        } catch (emz e6) {
                            e = e6;
                            eprVar4 = eprVar3;
                            i4 = i19;
                            epoVar4 = epoVar5;
                            i13 = i15;
                            i14 = i7;
                            epoVar2 = epoVar4;
                            i6 = i13;
                            i5 = i14;
                            eprVar2 = eprVar4;
                            debVarC = dec.c(e.b, 0.0f, 0.0f, 30);
                            final fdcf fdcfVar3 = new fdcf();
                            final float f82 = e.a + i5;
                            f4 = new Float(f82);
                            if (((Number) debVarC.b()).floatValue() != 0.0f) {
                            }
                            fdapVar = new fdap() { // from class: epq
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    float f92 = f82;
                                    float fC = 0.0f;
                                    ddy ddyVar = (ddy) obj2;
                                    if (f92 > 0.0f) {
                                        fC = fddu.d(((Number) ddyVar.a()).floatValue(), f92);
                                    } else if (f92 < 0.0f) {
                                        fC = fddu.c(((Number) ddyVar.a()).floatValue(), f92);
                                    }
                                    epo epoVar6 = epoVar2;
                                    fdcf fdcfVar23 = fdcfVar3;
                                    float f102 = fC - fdcfVar23.a;
                                    if (f102 != epoVar6.a(f102) || fC != ((Number) ddyVar.a()).floatValue()) {
                                        ddyVar.c();
                                    }
                                    fdcfVar23.a += f102;
                                    return fctx.a;
                                }
                            };
                            eprVar2.m = (ejn) epoVar2;
                            eprVar2.j = null;
                            eprVar2.k = null;
                            eprVar2.l = null;
                            eprVar2.a = i6;
                            eprVar2.b = i5;
                            eprVar2.i = 2;
                            if (dgv.j(debVarC, f4, null, z, fdapVar, eprVar2, 2) != fcylVar) {
                            }
                            return fcylVar;
                        }
                        epoVar5 = epoVar2;
                        i15 = i9;
                        final fdce fdceVar22 = fdceVar;
                        fdciVar2 = fdciVar;
                        final float f122 = fMax;
                    } catch (emz e7) {
                        e = e7;
                        eprVar4 = eprVar3;
                        i4 = 1;
                    }
                    i13 = i15;
                    fdceVar = fdceVar22;
                    f5 = f;
                    fdcgVar3 = fdcgVar;
                    i16 = i8;
                    i14 = i7;
                    epoVar4 = epoVar5;
                } catch (emz e8) {
                    e = e8;
                    eprVar4 = eprVar3;
                }
                i4 = 1;
            } catch (emz e9) {
                e = e9;
                epoVar2 = epoVar4;
                i6 = i13;
                i5 = i14;
                eprVar2 = eprVar4;
                debVarC = dec.c(e.b, 0.0f, 0.0f, 30);
                final fdcf fdcfVar32 = new fdcf();
                final float f822 = e.a + i5;
                f4 = new Float(f822);
                if (((Number) debVarC.b()).floatValue() != 0.0f) {
                }
                fdapVar = new fdap() { // from class: epq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        float f92 = f822;
                        float fC = 0.0f;
                        ddy ddyVar = (ddy) obj2;
                        if (f92 > 0.0f) {
                            fC = fddu.d(((Number) ddyVar.a()).floatValue(), f92);
                        } else if (f92 < 0.0f) {
                            fC = fddu.c(((Number) ddyVar.a()).floatValue(), f92);
                        }
                        epo epoVar6 = epoVar2;
                        fdcf fdcfVar23 = fdcfVar32;
                        float f102 = fC - fdcfVar23.a;
                        if (f102 != epoVar6.a(f102) || fC != ((Number) ddyVar.a()).floatValue()) {
                            ddyVar.c();
                        }
                        fdcfVar23.a += f102;
                        return fctx.a;
                    }
                };
                eprVar2.m = (ejn) epoVar2;
                eprVar2.j = null;
                eprVar2.k = null;
                eprVar2.l = null;
                eprVar2.a = i6;
                eprVar2.b = i5;
                eprVar2.i = 2;
                if (dgv.j(debVarC, f4, null, z, fdapVar, eprVar2, 2) != fcylVar) {
                }
                return fcylVar;
            }
            eprVar4 = eprVar3;
            return fcylVar;
        }
        return fctx.a;
        debVarC = dec.c(e.b, 0.0f, 0.0f, 30);
        final fdcf fdcfVar322 = new fdcf();
        final float f8222 = e.a + i5;
        f4 = new Float(f8222);
        z = ((Number) debVarC.b()).floatValue() != 0.0f ? 0 : i4;
        fdapVar = new fdap() { // from class: epq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                float f92 = f8222;
                float fC = 0.0f;
                ddy ddyVar = (ddy) obj2;
                if (f92 > 0.0f) {
                    fC = fddu.d(((Number) ddyVar.a()).floatValue(), f92);
                } else if (f92 < 0.0f) {
                    fC = fddu.c(((Number) ddyVar.a()).floatValue(), f92);
                }
                epo epoVar6 = epoVar2;
                fdcf fdcfVar23 = fdcfVar322;
                float f102 = fC - fdcfVar23.a;
                if (f102 != epoVar6.a(f102) || fC != ((Number) ddyVar.a()).floatValue()) {
                    ddyVar.c();
                }
                fdcfVar23.a += f102;
                return fctx.a;
            }
        };
        eprVar2.m = (ejn) epoVar2;
        eprVar2.j = null;
        eprVar2.k = null;
        eprVar2.l = null;
        eprVar2.a = i6;
        eprVar2.b = i5;
        eprVar2.i = 2;
        if (dgv.j(debVarC, f4, null, z, fdapVar, eprVar2, 2) != fcylVar) {
            epoVar3 = epoVar2;
            i11 = i5;
            i12 = i6;
            epoVar3.e(i12, i11);
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(boolean z, epo epoVar, int i, int i2) {
        if (z) {
            if (epoVar.b() > i) {
                return true;
            }
            return epoVar.b() == i && epoVar.c() > i2;
        }
        if (epoVar.b() < i) {
            return true;
        }
        return epoVar.b() == i && epoVar.c() < i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean c(epo epoVar, int i) {
        return i <= epoVar.d() && epoVar.b() <= i;
    }
}
