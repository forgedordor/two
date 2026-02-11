package defpackage;

import com.android.vcard.VCardConfig;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fyx {
    public static final float a;
    private static final hpt b = new hnz(hsi.a, new fdae() { // from class: fys
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            float f = fyx.a;
            return gis.a;
        }
    });
    private static final float c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        new hnz(hsi.a, new fdae() { // from class: fyt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                float f = fyx.a;
                return git.a;
            }
        });
        new den(0.8f, 0.0f, 0.8f, 0.15f);
        c = 4.0f;
        a = 12.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00db, code lost:
    
        if (defpackage.dgv.j(r1, r2, r3, false, r5, r6, 4) == r0) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(final hcq hcqVar, float f, dep depVar, ddz ddzVar, fcxy fcxyVar) throws Throwable {
        fyw fywVar;
        final fdcf fdcfVar;
        fdcf fdcfVar2;
        if (fcxyVar instanceof fyw) {
            fywVar = (fyw) fcxyVar;
            int i = fywVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fywVar.c = i - Integer.MIN_VALUE;
            } else {
                fywVar = new fyw(fcxyVar);
            }
        }
        fyw fywVar2 = fywVar;
        Object obj = fywVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = fywVar2.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (hcqVar.a() < 0.01f || hcqVar.a() == 1.0f) {
                return new kjo(0L);
            }
            fdcfVar = new fdcf();
            fdcfVar.a = f;
            if (depVar != null && Math.abs(f) > 1.0f) {
                final fdcf fdcfVar3 = new fdcf();
                deb debVarB = dec.b(0.0f, f, 28);
                fdap fdapVar = new fdap() { // from class: fyq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        ddy ddyVar = (ddy) obj2;
                        float f2 = fyx.a;
                        float fFloatValue = ((Number) ddyVar.a()).floatValue();
                        fdcf fdcfVar4 = fdcfVar3;
                        float f3 = fFloatValue - fdcfVar4.a;
                        hcq hcqVar2 = hcqVar;
                        float fC = hcqVar2.c();
                        hcqVar2.e(fC + f3);
                        float fAbs = Math.abs(fC - hcqVar2.c());
                        fdcfVar4.a = ((Number) ddyVar.a()).floatValue();
                        fdcfVar.a = ((Number) ddyVar.b()).floatValue();
                        if (Math.abs(f3 - fAbs) > 0.5f) {
                            ddyVar.c();
                        }
                        return fctx.a;
                    }
                };
                fywVar2.a = hcqVar;
                fywVar2.e = (dgi) ddzVar;
                fywVar2.d = fdcfVar;
                fywVar2.c = 1;
                if (dgv.g(debVarB, depVar, false, fdapVar, fywVar2) != fcylVar) {
                }
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fdcfVar2 = (fdcf) fywVar2.a;
                fctl.b(obj);
                return new kjo(kjp.a(0.0f, fdcfVar2.a));
            }
            fdcf fdcfVar4 = fywVar2.d;
            ddzVar = fywVar2.e;
            hcq hcqVar2 = (hcq) fywVar2.a;
            fctl.b(obj);
            fdcfVar = fdcfVar4;
            hcqVar = hcqVar2;
        }
        ddz ddzVar2 = ddzVar;
        if (ddzVar2 != null && hcqVar.c() < 0.0f && hcqVar.c() > hcqVar.b) {
            deb debVarB2 = dec.b(hcqVar.c(), 0.0f, 30);
            Float f2 = new Float(hcqVar.a() < 0.5f ? 0.0f : hcqVar.b);
            fdap fdapVar2 = new fdap() { // from class: fyr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    float f3 = fyx.a;
                    hcqVar.e(((Number) ((ddy) obj2).a()).floatValue());
                    return fctx.a;
                }
            };
            fywVar2.a = fdcfVar;
            fywVar2.e = null;
            fywVar2.d = null;
            fywVar2.c = 2;
        }
        fdcfVar2 = fdcfVar;
        return new kjo(kjp.a(0.0f, fdcfVar2.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final ics icsVar, final fdat fdatVar, final jyq jyqVar, final jyq jyqVar2, final ibx ibxVar, final fdat fdatVar2, final fdau fdauVar, final float f, final ehc ehcVar, final hck hckVar, final hcn hcnVar, hml hmlVar, final int i, final int i2) {
        ics icsVar2;
        int i3;
        jyq jyqVar3;
        jyq jyqVar4;
        ibx ibxVar2;
        fdat fdatVar3;
        fdau fdauVar2;
        hck hckVar2;
        int i4;
        int i5;
        int i6 = i & 6;
        hml hmlVarC = hmlVar.c(-2033800111);
        if (i6 == 0) {
            icsVar2 = icsVar;
            i3 = (true != hmlVarC.D(icsVar2) ? 2 : 4) | i;
        } else {
            icsVar2 = icsVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            jyqVar3 = jyqVar;
            i3 |= true != hmlVarC.D(jyqVar3) ? 128 : 256;
        } else {
            jyqVar3 = jyqVar;
        }
        if ((i & 3072) == 0) {
            i3 |= true != hmlVarC.F(null) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            jyqVar4 = jyqVar2;
            i3 |= true != hmlVarC.D(jyqVar4) ? 8192 : 16384;
        } else {
            jyqVar4 = jyqVar2;
        }
        if ((196608 & i) == 0) {
            ibxVar2 = ibxVar;
            i3 |= true != hmlVarC.D(ibxVar2) ? 65536 : 131072;
        } else {
            ibxVar2 = ibxVar;
        }
        if ((1572864 & i) == 0) {
            fdatVar3 = fdatVar2;
            i3 |= true != hmlVarC.F(fdatVar3) ? 524288 : 1048576;
        } else {
            fdatVar3 = fdatVar2;
        }
        if ((12582912 & i) == 0) {
            fdauVar2 = fdauVar;
            i3 |= true != hmlVarC.F(fdauVar2) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        } else {
            fdauVar2 = fdauVar;
        }
        if ((100663296 & i) == 0) {
            i3 |= true != hmlVarC.A(f) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((805306368 & i) == 0) {
            i3 |= true != hmlVarC.D(ehcVar) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        }
        if ((i2 & 6) == 0) {
            hckVar2 = hckVar;
            i4 = i2 | (true != hmlVarC.D(hckVar2) ? 2 : 4);
        } else {
            hckVar2 = hckVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 = i3;
            i4 |= true != hmlVarC.D(hcnVar) ? 16 : 32;
        } else {
            i5 = i3;
        }
        if (hmlVarC.J(((i5 & 306783379) == 306783378 && (i4 & 19) == 18) ? false : true, i5 & 1)) {
            ((gsr) hmlVarC.e(b)).a(new gss(icsVar2, fdatVar, jyqVar3, jyqVar4, ibxVar2, fdatVar3, fdauVar2, f, ehcVar, hckVar2, hcnVar), hmlVarC, 0);
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: fyp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar2 = (hml) obj;
                    ((Integer) obj2).intValue();
                    ics icsVar3 = icsVar;
                    fdat fdatVar4 = fdatVar;
                    jyq jyqVar5 = jyqVar;
                    jyq jyqVar6 = jyqVar2;
                    ibx ibxVar3 = ibxVar;
                    fdat fdatVar5 = fdatVar2;
                    fdau fdauVar3 = fdauVar;
                    float f2 = f;
                    ehc ehcVar2 = ehcVar;
                    int i7 = i;
                    fyx.b(icsVar3, fdatVar4, jyqVar5, jyqVar6, ibxVar3, fdatVar5, fdauVar3, f2, ehcVar2, hckVar, hcnVar, hmlVar2, hpy.a(i7 | 1), hpy.a(i2));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final fdat fdatVar, final ics icsVar, final fdat fdatVar2, final fdau fdauVar, final float f, final ehc ehcVar, final hck hckVar, final hcn hcnVar, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1784421840);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(fdatVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(fdatVar2) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.F(fdauVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.A(f) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.D(ehcVar) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != hmlVarC.D(hckVar) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i2 |= true != hmlVarC.D(hcnVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if (hmlVarC.J((4793491 & i2) != 4793490, i2 & 1)) {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            int i4 = i2 << 12;
            hmlVar2 = hmlVarC;
            b(icsVar, fdatVar, hct.a(13, hmlVarC), jyq.a, ibw.j, fdatVar2, fdauVar, (kir.b(f, Float.NaN) || kir.b(f, Float.POSITIVE_INFINITY)) ? 64.0f : f, ehcVar, hckVar, hcnVar, hmlVar2, ((i2 >> 3) & 14) | 224256 | ((i2 << 3) & 112) | (i4 & 3670016) | (i4 & 29360128) | (i4 & 1879048192), (i2 >> 18) & 126);
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: fyn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar3 = (hml) obj;
                    ((Integer) obj2).intValue();
                    fdat fdatVar3 = fdatVar;
                    ics icsVar2 = icsVar;
                    fdat fdatVar4 = fdatVar2;
                    fdau fdauVar2 = fdauVar;
                    float f2 = f;
                    ehc ehcVar2 = ehcVar;
                    int i5 = i;
                    fyx.c(fdatVar3, icsVar2, fdatVar4, fdauVar2, f2, ehcVar2, hckVar, hcnVar, hmlVar3, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0407  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final ics icsVar, final hil hilVar, final long j, final long j2, final long j3, long j4, final fdat fdatVar, final jyq jyqVar, final jyq jyqVar2, fdae fdaeVar, final ecq ecqVar, final ibx ibxVar, final fdat fdatVar2, fdat fdatVar3, final float f, hml hmlVar, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        boolean z2;
        int i8;
        int i9;
        boolean z3;
        float f2;
        long j5;
        hml hmlVar2;
        int i10;
        int iA;
        Object objS;
        int iA2;
        int iA3;
        final fdae fdaeVar2 = fdaeVar;
        fdat fdatVar4 = fdatVar3;
        int i11 = i & 6;
        hml hmlVarC = hmlVar.c(126395868);
        if (i11 == 0) {
            i3 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != ((i & 64) == 0 ? hmlVarC.D(hilVar) : hmlVarC.F(hilVar)) ? 16 : 32;
        }
        int i12 = i3;
        if ((i & 384) == 0) {
            i4 = i12 | (true != hmlVarC.C(j) ? 128 : 256);
        } else {
            i4 = i12;
        }
        int i13 = i4;
        if ((i & 3072) == 0) {
            i5 = i13 | (true != hmlVarC.C(j2) ? 1024 : 2048);
        } else {
            i5 = i13;
        }
        int i14 = i5;
        if ((i & 24576) == 0) {
            z = true;
            i14 |= true != hmlVarC.C(j3) ? 8192 : 16384;
        } else {
            z = true;
        }
        if ((i & 196608) == 0) {
            i14 |= z != hmlVarC.C(j4) ? 65536 : 131072;
        }
        if ((i & 1572864) == 0) {
            i6 = 1572864;
            i7 = 196608;
            i14 |= true != hmlVarC.F(fdatVar) ? 524288 : 1048576;
        } else {
            i6 = 1572864;
            i7 = 196608;
        }
        if ((i & 12582912) == 0) {
            i14 |= true != hmlVarC.D(jyqVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((i & 100663296) == 0) {
            i14 |= true != hmlVarC.F(null) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((i & 805306368) == 0) {
            i14 |= true != hmlVarC.D(jyqVar2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        }
        if ((i2 & 6) == 0) {
            z2 = true;
            i8 = (true != hmlVarC.F(fdaeVar2) ? 2 : 4) | i2;
        } else {
            z2 = true;
            i8 = i2;
        }
        if ((i2 & 48) == 0) {
            i8 |= z2 == hmlVarC.D(ecqVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i9 = i8 | (true == hmlVarC.D(ibxVar) ? 256 : 128);
        } else {
            i9 = i8;
        }
        if ((i2 & 3072) == 0) {
            z3 = true;
            i9 |= true == hmlVarC.B(0) ? 2048 : 1024;
        } else {
            z3 = true;
        }
        if ((i2 & 24576) == 0) {
            i9 |= z3 == hmlVarC.E(false) ? 16384 : 8192;
        }
        if ((i2 & i7) == 0) {
            i9 |= z3 != hmlVarC.F(fdatVar2) ? 65536 : 131072;
        }
        if ((i2 & i6) == 0) {
            i9 |= z3 != hmlVarC.F(fdatVar4) ? 524288 : 1048576;
        }
        if ((i2 & 12582912) == 0) {
            f2 = f;
            i9 |= true != hmlVarC.A(f2) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        } else {
            f2 = f;
        }
        int i15 = i9;
        if (hmlVarC.J(((i14 & 306783379) == 306783378 && (4793491 & i15) == 4793490) ? false : true, i14 & 1)) {
            int i16 = i14 >> 12;
            int i17 = i14 >> 18;
            int i18 = i14 >> 9;
            int i19 = i15 & 14;
            boolean z4 = (i14 & 112) == 32 || ((i14 & 64) != 0 && hmlVarC.D(hilVar));
            boolean z5 = (i15 & 112) == 32;
            boolean z6 = z4;
            boolean z7 = (i15 & 896) == 256;
            boolean z8 = (i15 & 7168) == 2048;
            boolean z9 = (29360128 & i15) == 8388608;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS2 = hmwVar.S();
            if ((z6 | z5 | z7 | z8 | z9) || objS2 == hmk.a) {
                objS2 = new hcm(hilVar, ecqVar, ibxVar, f2);
                hmwVar.af(objS2);
            }
            hcm hcmVar = (hcm) objS2;
            int iA4 = hmg.a(hmlVarC);
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVar);
            fdae fdaeVar3 = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar3);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar5 = jbb.e;
            hsk.b(hmlVarC, hcmVar, fdatVar5);
            fdat fdatVar6 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar6);
            fdat fdatVar7 = jbb.f;
            if (hmwVar.z) {
                i10 = iA4;
            } else {
                i10 = iA4;
                if (!fdbq.f(hmwVar.S(), Integer.valueOf(i10))) {
                }
                fdat fdatVar8 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar8);
                ico icoVar = ics.e;
                ics icsVarA = iwa.a(icoVar, "navigationIcon");
                float f3 = c;
                ics icsVarJ = efy.j(icsVarA, f3, 0.0f, 0.0f, 0.0f, 14);
                iby ibyVar = ibw.a;
                ixm ixmVarA = ecz.a(ibyVar, false);
                iA = hmg.a(hmlVarC);
                hxi hxiVarAk2 = hmwVar.ak();
                ics icsVarB2 = icj.b(hmlVarC, icsVarJ);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar3);
                }
                hsk.b(hmlVarC, ixmVarA, fdatVar5);
                hsk.b(hmlVarC, hxiVarAk2, fdatVar6);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar7);
                }
                hsk.b(hmlVarC, icsVarB2, fdatVar8);
                hpt hptVar = gea.a;
                hnj.a(hptVar.c(new ije(j)), fdatVar2, hmlVarC, ((i15 >> 12) & 112) | 8);
                hmlVarC.n();
                hmlVarC.v(-1359701523);
                ics icsVarI = efy.i(iwa.a(icoVar, ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_TITLE), f3, 0.0f, 2);
                hmlVarC.v(510340109);
                hmwVar.ab();
                ics icsVarA2 = icsVarI.a(icoVar);
                objS = hmwVar.S();
                if (i19 != 4 || objS == hmk.a) {
                    fdaeVar2 = fdaeVar;
                    objS = new fdap() { // from class: fyu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            float f4 = fyx.a;
                            ((ikl) obj).a(((Number) fdaeVar2.invoke()).floatValue());
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                } else {
                    fdaeVar2 = fdaeVar;
                }
                ics icsVarA3 = ijn.a(icsVarA2, (fdap) objS);
                ixm ixmVarA2 = ecz.a(ibyVar, false);
                iA2 = hmg.a(hmlVarC);
                hxi hxiVarAk3 = hmwVar.ak();
                ics icsVarB3 = icj.b(hmlVarC, icsVarA3);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar3);
                }
                hsk.b(hmlVarC, ixmVarA2, fdatVar5);
                hsk.b(hmlVarC, hxiVarAk3, fdatVar6);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                    Integer numValueOf2 = Integer.valueOf(iA2);
                    hmwVar.af(numValueOf2);
                    hmlVarC.h(numValueOf2, fdatVar7);
                }
                hsk.b(hmlVarC, icsVarB3, fdatVar8);
                hjt.a(j2, jyqVar, fdatVar, hmlVarC, (i18 & 14) | (i17 & 112) | (i16 & 896));
                hmlVar2 = hmlVarC;
                hmlVar2.n();
                hmwVar.ab();
                ics icsVarJ2 = efy.j(iwa.a(icoVar, "actionIcons"), 0.0f, 0.0f, f3, 0.0f, 11);
                ixm ixmVarA3 = ecz.a(ibyVar, false);
                iA3 = hmg.a(hmlVar2);
                hxi hxiVarAk4 = hmwVar.ak();
                ics icsVarB4 = icj.b(hmlVar2, icsVarJ2);
                hmlVar2.x();
                if (hmwVar.z) {
                    hmlVar2.z();
                } else {
                    hmlVar2.j(fdaeVar3);
                }
                hsk.b(hmlVar2, ixmVarA3, fdatVar5);
                hsk.b(hmlVar2, hxiVarAk4, fdatVar6);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA3))) {
                    Integer numValueOf3 = Integer.valueOf(iA3);
                    hmwVar.af(numValueOf3);
                    hmlVar2.h(numValueOf3, fdatVar7);
                }
                hsk.b(hmlVar2, icsVarB4, fdatVar8);
                j5 = j4;
                fdatVar4 = fdatVar3;
                hnj.a(hptVar.c(new ije(j5)), fdatVar4, hmlVar2, ((i15 >> 15) & 112) | 8);
                hmlVar2.n();
                hmlVar2.n();
            }
            Integer numValueOf4 = Integer.valueOf(i10);
            hmwVar.af(numValueOf4);
            hmlVarC.h(numValueOf4, fdatVar7);
            fdat fdatVar82 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar82);
            ico icoVar2 = ics.e;
            ics icsVarA4 = iwa.a(icoVar2, "navigationIcon");
            float f32 = c;
            ics icsVarJ3 = efy.j(icsVarA4, f32, 0.0f, 0.0f, 0.0f, 14);
            iby ibyVar2 = ibw.a;
            ixm ixmVarA4 = ecz.a(ibyVar2, false);
            iA = hmg.a(hmlVarC);
            hxi hxiVarAk22 = hmwVar.ak();
            ics icsVarB22 = icj.b(hmlVarC, icsVarJ3);
            hmlVarC.x();
            if (hmwVar.z) {
            }
            hsk.b(hmlVarC, ixmVarA4, fdatVar5);
            hsk.b(hmlVarC, hxiVarAk22, fdatVar6);
            if (!hmwVar.z) {
                Integer numValueOf5 = Integer.valueOf(iA);
                hmwVar.af(numValueOf5);
                hmlVarC.h(numValueOf5, fdatVar7);
                hsk.b(hmlVarC, icsVarB22, fdatVar82);
                hpt hptVar2 = gea.a;
                hnj.a(hptVar2.c(new ije(j)), fdatVar2, hmlVarC, ((i15 >> 12) & 112) | 8);
                hmlVarC.n();
                hmlVarC.v(-1359701523);
                ics icsVarI2 = efy.i(iwa.a(icoVar2, ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_TITLE), f32, 0.0f, 2);
                hmlVarC.v(510340109);
                hmwVar.ab();
                ics icsVarA22 = icsVarI2.a(icoVar2);
                objS = hmwVar.S();
                if (i19 != 4) {
                    fdaeVar2 = fdaeVar;
                    objS = new fdap() { // from class: fyu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            float f4 = fyx.a;
                            ((ikl) obj).a(((Number) fdaeVar2.invoke()).floatValue());
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                    ics icsVarA32 = ijn.a(icsVarA22, (fdap) objS);
                    ixm ixmVarA22 = ecz.a(ibyVar2, false);
                    iA2 = hmg.a(hmlVarC);
                    hxi hxiVarAk32 = hmwVar.ak();
                    ics icsVarB32 = icj.b(hmlVarC, icsVarA32);
                    hmlVarC.x();
                    if (hmwVar.z) {
                    }
                    hsk.b(hmlVarC, ixmVarA22, fdatVar5);
                    hsk.b(hmlVarC, hxiVarAk32, fdatVar6);
                    if (!hmwVar.z) {
                        Integer numValueOf22 = Integer.valueOf(iA2);
                        hmwVar.af(numValueOf22);
                        hmlVarC.h(numValueOf22, fdatVar7);
                        hsk.b(hmlVarC, icsVarB32, fdatVar82);
                        hjt.a(j2, jyqVar, fdatVar, hmlVarC, (i18 & 14) | (i17 & 112) | (i16 & 896));
                        hmlVar2 = hmlVarC;
                        hmlVar2.n();
                        hmwVar.ab();
                        ics icsVarJ22 = efy.j(iwa.a(icoVar2, "actionIcons"), 0.0f, 0.0f, f32, 0.0f, 11);
                        ixm ixmVarA32 = ecz.a(ibyVar2, false);
                        iA3 = hmg.a(hmlVar2);
                        hxi hxiVarAk42 = hmwVar.ak();
                        ics icsVarB42 = icj.b(hmlVar2, icsVarJ22);
                        hmlVar2.x();
                        if (hmwVar.z) {
                        }
                        hsk.b(hmlVar2, ixmVarA32, fdatVar5);
                        hsk.b(hmlVar2, hxiVarAk42, fdatVar6);
                        if (!hmwVar.z) {
                            Integer numValueOf32 = Integer.valueOf(iA3);
                            hmwVar.af(numValueOf32);
                            hmlVar2.h(numValueOf32, fdatVar7);
                            hsk.b(hmlVar2, icsVarB42, fdatVar82);
                            j5 = j4;
                            fdatVar4 = fdatVar3;
                            hnj.a(hptVar2.c(new ije(j5)), fdatVar4, hmlVar2, ((i15 >> 15) & 112) | 8);
                            hmlVar2.n();
                            hmlVar2.n();
                        }
                    }
                }
            }
        } else {
            j5 = j4;
            hmlVar2 = hmlVarC;
            hmlVar2.s();
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            final long j6 = j5;
            final fdat fdatVar9 = fdatVar4;
            hpxVarL.d = new fdat() { // from class: fyv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ics icsVar2 = icsVar;
                    hil hilVar2 = hilVar;
                    long j7 = j;
                    long j8 = j2;
                    long j9 = j3;
                    long j10 = j6;
                    fdat fdatVar10 = fdatVar;
                    jyq jyqVar3 = jyqVar;
                    jyq jyqVar4 = jyqVar2;
                    fdae fdaeVar4 = fdaeVar2;
                    ecq ecqVar2 = ecqVar;
                    ibx ibxVar2 = ibxVar;
                    fdat fdatVar11 = fdatVar2;
                    int i20 = i;
                    fdat fdatVar12 = fdatVar9;
                    int iA5 = hpy.a(i20 | 1);
                    int iA6 = hpy.a(i2);
                    fyx.d(icsVar2, hilVar2, j7, j8, j9, j10, fdatVar10, jyqVar3, jyqVar4, fdaeVar4, ecqVar2, ibxVar2, fdatVar11, fdatVar12, f, (hml) obj, iA5, iA6);
                    return fctx.a;
                }
            };
        }
    }
}
