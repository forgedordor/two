package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gos {
    public static final long a = ila.a(0.5f, 0.0f);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final long j, final fdae fdaeVar, final boolean z, hml hmlVar, final int i) {
        int i2;
        ics icsVarC;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(951870469);
        if (i3 == 0) {
            i2 = (true != hmlVarC.C(j) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        if (!hmlVarC.J((i2 & 147) != 146, i2 & 1)) {
            hmlVarC.s();
        } else if (j != 16) {
            hmlVarC.v(1799274230);
            final hsf hsfVarC = ddu.c(true != z ? 0.0f : 1.0f, gpg.b(4, hmlVarC), null, hmlVarC, 0, 28);
            final String strB = hjw.b(R.string.close_sheet, hmlVarC);
            if (z) {
                hmlVarC.v(1799565289);
                int i4 = i2 & 112;
                ico icoVar = ics.e;
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                if (i4 == 32 || objS == hmk.a) {
                    objS = new gor(fdaeVar);
                    hmwVar.af(objS);
                }
                ics icsVarA = itf.a(icoVar, fdaeVar, (PointerInputEventHandler) objS);
                boolean zD = (i4 == 32) | hmlVarC.D(strB);
                Object objS2 = hmwVar.S();
                if (zD || objS2 == hmk.a) {
                    objS2 = new fdap() { // from class: gnq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            jto jtoVar = (jto) obj;
                            long j2 = gos.a;
                            jtk.z(jtoVar, 1.0f);
                            jtk.k(jtoVar, strB);
                            final fdae fdaeVar2 = fdaeVar;
                            jtk.h(jtoVar, null, new fdae() { // from class: gnt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    long j3 = gos.a;
                                    fdaeVar2.invoke();
                                    return true;
                                }
                            });
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS2);
                }
                icsVarC = jsh.c(icsVarA, true, (fdap) objS2);
                hmwVar.ab();
            } else {
                hmlVarC.v(1799991477);
                ((hmw) hmlVarC).ab();
                icsVarC = ics.e;
            }
            ics icsVarA2 = egq.c(ics.e, 1.0f).a(icsVarC);
            boolean zD2 = hmlVarC.D(hsfVarC) | ((i2 & 14) == 4);
            hmw hmwVar2 = (hmw) hmlVarC;
            Object objS3 = hmwVar2.S();
            if (zD2 || objS3 == hmk.a) {
                objS3 = new fdap() { // from class: gnr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        imz imzVar = (imz) obj;
                        long j2 = gos.a;
                        imzVar.r(j, 0L, (126 & 4) != 0 ? imy.c(imzVar.b(), 0L) : 0L, (126 & 8) != 0 ? 1.0f : fddu.e(((Number) hsfVarC.a()).floatValue(), 0.0f, 1.0f), (126 & 16) != 0 ? inc.a : null, (126 & 32) != 0 ? null : null, (126 & 64) != 0 ? 3 : 0);
                        return fctx.a;
                    }
                };
                hmwVar2.af(objS3);
            }
            dlb.a(icsVarA2, (fdap) objS3, hmlVarC, 0);
            hmwVar2.ab();
        } else {
            hmlVarC.v(1800172765);
            ((hmw) hmlVarC).ab();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gns
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar2 = (hml) obj;
                    ((Integer) obj2).intValue();
                    long j2 = j;
                    int i5 = i;
                    gos.a(j2, fdaeVar, z, hmlVar2, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float b(ikl iklVar, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (iklVar.r >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (kjx.b(0.0f, Math.min(kin.d(iklVar, 48.0f), fIntBitsToFloat), f) / fIntBitsToFloat);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float c(ikl iklVar, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (iklVar.r & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (kjx.b(0.0f, Math.min(kin.d(iklVar, 24.0f), fIntBitsToFloat), f) / fIntBitsToFloat);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:167:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0262 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0303  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final fdae fdaeVar, final ics icsVar, gsp gspVar, final float f, final boolean z, final ikp ikpVar, final long j, final long j2, final float f2, final long j3, final fdat fdatVar, final fdat fdatVar2, final got gotVar, final fdau fdauVar, hml hmlVar, final int i, final int i2) {
        int i3;
        float f3;
        float f4;
        fdat fdatVar3;
        int i4;
        hml hmlVar2;
        boolean z2;
        boolean z3;
        Object objS;
        Object objS2;
        int i5;
        boolean z4;
        boolean zF;
        Object objS3;
        hmw hmwVar;
        final gsp gspVar2 = gspVar;
        int i6 = i & 6;
        hml hmlVarC = hmlVar.c(1904798512);
        if (i6 == 0) {
            i3 = (true != hmlVarC.F(fdaeVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i3 |= true != hmlVarC.D(gspVar2) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            f3 = f;
            i3 |= true != hmlVarC.A(f3) ? 1024 : 2048;
        } else {
            f3 = f;
        }
        if ((i & 24576) == 0) {
            i3 |= true != hmlVarC.E(z) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i3 |= true != hmlVarC.D(ikpVar) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i3 |= true != hmlVarC.C(j) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i3 |= true != hmlVarC.C(j2) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i) == 0) {
            f4 = f2;
            i3 |= true != hmlVarC.A(f4) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        } else {
            f4 = f2;
        }
        if ((805306368 & i) == 0) {
            i3 |= true != hmlVarC.C(j3) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        }
        if ((i2 & 6) == 0) {
            fdatVar3 = fdatVar;
            i4 = (true != hmlVarC.F(fdatVar3) ? 2 : 4) | i2;
        } else {
            fdatVar3 = fdatVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.F(fdatVar2) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.D(gotVar) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i4 |= true != hmlVarC.F(fdauVar) ? 1024 : 2048;
        }
        int i7 = i4;
        if (hmlVarC.J(((306783379 & i3) == 306783378 && (i7 & 1171) == 1170) ? false : true, i3 & 1)) {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            final dew dewVarB = gpg.b(1, hmlVarC);
            final dew dewVarB2 = gpg.b(1, hmlVarC);
            final dew dewVarB3 = gpg.b(5, hmlVarC);
            int i8 = (i3 & 896) ^ 384;
            boolean zF2 = ((i8 > 256 && hmlVarC.D(gspVar2)) || (i3 & 384) == 256) | hmlVarC.F(dewVarB2) | hmlVarC.F(dewVarB3) | hmlVarC.F(dewVarB);
            hmw hmwVar2 = (hmw) hmlVarC;
            Object objS4 = hmwVar2.S();
            if (zF2 || objS4 == hmk.a) {
                objS4 = new fdae() { // from class: gnu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        long j4 = gos.a;
                        gsp gspVar3 = gspVar2;
                        gspVar3.e = dewVarB2;
                        gspVar3.f = dewVarB3;
                        gspVar3.c = dewVarB;
                        return fctx.a;
                    }
                };
                hmwVar2.af(objS4);
            }
            hob.i((fdae) objS4, hmlVarC);
            Object objS5 = hmwVar2.S();
            Object obj = hmk.a;
            if (objS5 == obj) {
                objS5 = hob.a(fcyi.a, hmlVarC);
                hmwVar2.af(objS5);
            }
            final fdjx fdjxVar = (fdjx) objS5;
            boolean zF3 = ((i8 > 256 && hmlVarC.D(gspVar2)) || (i3 & 384) == 256) | hmlVarC.F(fdjxVar);
            boolean z5 = (i3 & 14) == 4;
            Object objS6 = hmwVar2.S();
            if ((zF3 | z5) || objS6 == obj) {
                objS6 = new fdae() { // from class: gnv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        long j4 = gos.a;
                        final gsp gspVar3 = gspVar2;
                        if (((Boolean) gspVar3.d.b.invoke(gsq.a)).booleanValue()) {
                            final fdae fdaeVar2 = fdaeVar;
                            fdil.d(fdjxVar, null, null, new goc(gspVar3, null), 3).hK(new fdap() { // from class: gne
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    long j5 = gos.a;
                                    if (!gspVar3.k()) {
                                        fdaeVar2.invoke();
                                    }
                                    return fctx.a;
                                }
                            });
                        }
                        return fctx.a;
                    }
                };
                hmwVar2.af(objS6);
            }
            fdae fdaeVar2 = (fdae) objS6;
            boolean zF4 = hmlVarC.F(fdjxVar);
            if (i8 <= 256 || !hmlVarC.D(gspVar2)) {
                z2 = z5;
                if ((i3 & 384) != 256) {
                    z3 = false;
                }
                objS = hmwVar2.S();
                if (!(zF4 | z3 | z2) || objS == obj) {
                    objS = new fdap() { // from class: gnf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            float fFloatValue = ((Float) obj2).floatValue();
                            long j4 = gos.a;
                            final gsp gspVar3 = gspVar2;
                            fdlr fdlrVarD = fdil.d(fdjxVar, null, null, new god(gspVar3, fFloatValue, null), 3);
                            final fdae fdaeVar3 = fdaeVar;
                            fdlrVarD.hK(new fdap() { // from class: gnj
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj3) {
                                    long j5 = gos.a;
                                    if (!gspVar3.k()) {
                                        fdaeVar3.invoke();
                                    }
                                    return fctx.a;
                                }
                            });
                            return fctx.a;
                        }
                    };
                    hmwVar2.af(objS);
                }
                fdap fdapVar = (fdap) objS;
                objS2 = hmwVar2.S();
                if (objS2 == obj) {
                    objS2 = ddq.a(0.0f);
                    hmwVar2.af(objS2);
                }
                final ddp ddpVar = (ddp) objS2;
                if (i8 > 256 || !hmlVarC.D(gspVar2)) {
                    i5 = i8;
                    if ((i3 & 384) != 256) {
                        z4 = false;
                    }
                    zF = z4 | hmlVarC.F(fdjxVar) | hmlVarC.F(ddpVar);
                    objS3 = hmwVar2.S();
                    if ((zF | z2) || objS3 == obj) {
                        objS3 = new fdae() { // from class: gng
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                long j4 = gos.a;
                                gsp gspVar3 = gspVar2;
                                fdjx fdjxVar2 = fdjxVar;
                                if (gspVar3.c() == gsq.b && gspVar3.j()) {
                                    fdil.d(fdjxVar2, null, null, new gnw(ddpVar, null), 3);
                                    fdil.d(fdjxVar2, null, null, new gnx(gspVar3, null), 3);
                                } else {
                                    final fdae fdaeVar3 = fdaeVar;
                                    fdil.d(fdjxVar2, null, null, new gny(gspVar3, null), 3).hK(new fdap() { // from class: gni
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj2) {
                                            long j5 = gos.a;
                                            fdaeVar3.invoke();
                                            return fctx.a;
                                        }
                                    });
                                }
                                return fctx.a;
                            }
                        };
                        hmwVar2.af(objS3);
                    }
                    int i9 = i3;
                    int i10 = i5;
                    goa goaVar = new goa(j3, fdaeVar2, gspVar2, ddpVar, fdjxVar, fdapVar, icsVar, f3, z, ikpVar, j, j2, f4, fdatVar3, fdatVar2, fdauVar);
                    gspVar2 = gspVar2;
                    hmlVar2 = hmlVarC;
                    gpb.a((fdae) objS3, j2, gotVar, ddpVar, hxe.d(1010026864, goaVar, hmlVarC), hmlVar2, ((i9 >> 18) & 112) | 24576 | (i7 & 896) | 4096);
                    if (gspVar2.d.p().e(gsq.b)) {
                        hmlVar2.v(748447858);
                        hmwVar2.ab();
                    } else {
                        hmlVar2.v(748386354);
                        boolean z6 = (i10 > 256 && hmlVar2.D(gspVar2)) || (i9 & 384) == 256;
                        Object objS7 = hmwVar2.S();
                        if (z6 || objS7 == obj) {
                            objS7 = new gob(gspVar2, null);
                            hmwVar = hmwVar2;
                            hmwVar.af(objS7);
                        } else {
                            hmwVar = hmwVar2;
                        }
                        hob.g(gspVar2, (fdat) objS7, hmlVar2);
                        hmwVar.ab();
                    }
                } else {
                    i5 = i8;
                }
                z4 = true;
                zF = z4 | hmlVarC.F(fdjxVar) | hmlVarC.F(ddpVar);
                objS3 = hmwVar2.S();
                if (zF | z2) {
                    objS3 = new fdae() { // from class: gng
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            long j4 = gos.a;
                            gsp gspVar3 = gspVar2;
                            fdjx fdjxVar2 = fdjxVar;
                            if (gspVar3.c() == gsq.b && gspVar3.j()) {
                                fdil.d(fdjxVar2, null, null, new gnw(ddpVar, null), 3);
                                fdil.d(fdjxVar2, null, null, new gnx(gspVar3, null), 3);
                            } else {
                                final fdae fdaeVar3 = fdaeVar;
                                fdil.d(fdjxVar2, null, null, new gny(gspVar3, null), 3).hK(new fdap() { // from class: gni
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj2) {
                                        long j5 = gos.a;
                                        fdaeVar3.invoke();
                                        return fctx.a;
                                    }
                                });
                            }
                            return fctx.a;
                        }
                    };
                    hmwVar2.af(objS3);
                    int i92 = i3;
                    int i102 = i5;
                    goa goaVar2 = new goa(j3, fdaeVar2, gspVar2, ddpVar, fdjxVar, fdapVar, icsVar, f3, z, ikpVar, j, j2, f4, fdatVar3, fdatVar2, fdauVar);
                    gspVar2 = gspVar2;
                    hmlVar2 = hmlVarC;
                    gpb.a((fdae) objS3, j2, gotVar, ddpVar, hxe.d(1010026864, goaVar2, hmlVarC), hmlVar2, ((i92 >> 18) & 112) | 24576 | (i7 & 896) | 4096);
                    if (gspVar2.d.p().e(gsq.b)) {
                    }
                }
            } else {
                z2 = z5;
            }
            z3 = true;
            objS = hmwVar2.S();
            if (!(zF4 | z3 | z2)) {
                objS = new fdap() { // from class: gnf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        float fFloatValue = ((Float) obj2).floatValue();
                        long j4 = gos.a;
                        final gsp gspVar3 = gspVar2;
                        fdlr fdlrVarD = fdil.d(fdjxVar, null, null, new god(gspVar3, fFloatValue, null), 3);
                        final fdae fdaeVar3 = fdaeVar;
                        fdlrVarD.hK(new fdap() { // from class: gnj
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                long j5 = gos.a;
                                if (!gspVar3.k()) {
                                    fdaeVar3.invoke();
                                }
                                return fctx.a;
                            }
                        });
                        return fctx.a;
                    }
                };
                hmwVar2.af(objS);
                fdap fdapVar2 = (fdap) objS;
                objS2 = hmwVar2.S();
                if (objS2 == obj) {
                }
                final ddp ddpVar2 = (ddp) objS2;
                if (i8 > 256) {
                    i5 = i8;
                    if ((i3 & 384) != 256) {
                        z4 = true;
                    }
                    zF = z4 | hmlVarC.F(fdjxVar) | hmlVarC.F(ddpVar2);
                    objS3 = hmwVar2.S();
                    if (zF | z2) {
                    }
                }
            }
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gnh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    fdae fdaeVar3 = fdaeVar;
                    ics icsVar2 = icsVar;
                    gsp gspVar3 = gspVar2;
                    float f5 = f;
                    boolean z7 = z;
                    ikp ikpVar2 = ikpVar;
                    long j4 = j;
                    long j5 = j2;
                    float f6 = f2;
                    long j6 = j3;
                    fdat fdatVar4 = fdatVar;
                    fdat fdatVar5 = fdatVar2;
                    int i11 = i;
                    got gotVar2 = gotVar;
                    int iA = hpy.a(i11 | 1);
                    int iA2 = hpy.a(i2);
                    gos.d(fdaeVar3, icsVar2, gspVar3, f5, z7, ikpVar2, j4, j5, f6, j6, fdatVar4, fdatVar5, gotVar2, fdauVar, (hml) obj2, iA, iA2);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:177:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(final ede edeVar, final ddp ddpVar, final fdjx fdjxVar, final fdae fdaeVar, final fdap fdapVar, final ics icsVar, final gsp gspVar, final float f, final boolean z, final ikp ikpVar, final long j, final long j2, final float f2, final fdat fdatVar, final fdat fdatVar2, final fdau fdauVar, hml hmlVar, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        hml hmlVar2;
        ics icsVarA;
        int i7;
        int i8;
        Object objS;
        boolean zD;
        Object objS2;
        boolean z4;
        Object objS3;
        int i9 = i & 6;
        hml hmlVarC = hmlVar.c(-37400432);
        if (i9 == 0) {
            i3 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != ((i & 64) == 0 ? hmlVarC.D(ddpVar) : hmlVarC.F(ddpVar)) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i3 |= true != hmlVarC.F(fdjxVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i3 |= true != hmlVarC.F(fdaeVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i3 |= true != hmlVarC.F(fdapVar) ? 8192 : 16384;
        }
        if ((i & 196608) == 0) {
            i4 = 196608;
            i3 |= true != hmlVarC.D(icsVar) ? 65536 : 131072;
        } else {
            i4 = 196608;
        }
        if ((i & 1572864) == 0) {
            i3 |= true != hmlVarC.D(gspVar) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i3 |= true != hmlVarC.A(f) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i) == 0) {
            i3 |= true != hmlVarC.E(z) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((805306368 & i) == 0) {
            i3 |= true != hmlVarC.D(ikpVar) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        }
        if ((i2 & 6) == 0) {
            i5 = i3;
            i6 = i2 | (true != hmlVarC.C(j) ? 2 : 4);
        } else {
            i5 = i3;
            i6 = i2;
        }
        int i10 = i6;
        if ((i2 & 48) == 0) {
            i6 = i10 | (true != hmlVarC.C(j2) ? 16 : 32);
        }
        if ((i2 & 384) == 0) {
            z2 = true;
            i6 |= true == hmlVarC.A(f2) ? 256 : 128;
        } else {
            z2 = true;
        }
        if ((i2 & 3072) == 0) {
            i6 |= z2 == hmlVarC.F(fdatVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            z3 = true;
            i6 |= true == hmlVarC.F(fdatVar2) ? 16384 : 8192;
        } else {
            z3 = true;
        }
        if ((i2 & i4) == 0) {
            i6 |= z3 != hmlVarC.F(fdauVar) ? 65536 : 131072;
        }
        if (hmlVarC.J(((306783379 & i5) == 306783378 && (i6 & 74899) == 74898) ? false : true, i5 & 1)) {
            int i11 = (3670016 & i5) ^ 1572864;
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            final String strB = hjw.b(R.string.m3c_bottom_sheet_pane_title, hmlVarC);
            ics icsVarD = egq.d(egq.x(edeVar.a(icsVar, ibw.b), 0.0f, f, 1), 1.0f);
            if (z) {
                hmlVarC.v(-1582035416);
                ico icoVar = ics.e;
                hmw hmwVar = (hmw) hmlVarC;
                boolean z5 = (i11 > 1048576 && hmlVarC.D(gspVar)) || (i5 & 1572864) == 1048576;
                Object objS4 = hmwVar.S();
                if (z5 || objS4 == hmk.a) {
                    dwm dwmVar = dwm.a;
                    ddz ddzVar = gsi.a;
                    gsh gshVar = new gsh(gspVar, fdapVar, dwmVar);
                    hmwVar.af(gshVar);
                    objS4 = gshVar;
                }
                icsVarA = iqu.a(icoVar, (iqp) objS4, null);
                hmwVar.ab();
            } else {
                hmlVarC.v(-1582020936);
                ((hmw) hmlVarC).ab();
                icsVarA = ics.e;
            }
            ics icsVarA2 = icsVarD.a(icsVarA);
            hgn hgnVar = gspVar.d;
            dwm dwmVar2 = dwm.a;
            hmw hmwVar2 = (hmw) hmlVarC;
            boolean z6 = (i11 > 1048576 && hmlVarC.D(gspVar)) || (i5 & 1572864) == 1048576;
            Object objS5 = hmwVar2.S();
            if (z6) {
                i7 = i5;
            } else {
                i7 = i5;
                if (objS5 == hmk.a) {
                }
                ics icsVarA3 = hfw.a(icsVarA2, hgnVar, dwmVar2, (fdat) objS5);
                dvi dviVar = gspVar.d.d;
                boolean z7 = !z && gspVar.k();
                boolean zO = gspVar.d.o();
                i8 = i7 & 57344;
                objS = hmwVar2.S();
                if (i8 != 16384 || objS == hmk.a) {
                    objS = new goe(fdapVar, null);
                    hmwVar2.af(objS);
                }
                ics icsVarA4 = dvc.a(icsVarA3, dviVar, dwmVar2, z7, null, zO, (fdau) objS, false, 168);
                zD = hmlVarC.D(strB);
                objS2 = hmwVar2.S();
                if (!zD || objS2 == hmk.a) {
                    objS2 = new fdap() { // from class: gnl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            jto jtoVar = (jto) obj;
                            long j3 = gos.a;
                            jtk.o(jtoVar, strB);
                            jtk.z(jtoVar, 0.0f);
                            return fctx.a;
                        }
                    };
                    hmwVar2.af(objS2);
                }
                ics icsVarG = icj.g(jsh.c(icsVarA4, false, (fdap) objS2), new ehj(new eef(fddu.f((int) gspVar.a(), 0))));
                z4 = ((i11 <= 1048576 && hmlVarC.D(gspVar)) || (i7 & 1572864) == 1048576) | ((i7 & 112) == 32 || ((i7 & 64) != 0 && hmlVarC.F(ddpVar)));
                objS3 = hmwVar2.S();
                if (!z4 || objS3 == hmk.a) {
                    objS3 = new fdap() { // from class: gnm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            ikl iklVar = (ikl) obj;
                            long j3 = gos.a;
                            float fB = gspVar.d.b();
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (iklVar.r & 4294967295L));
                            if (!Float.isNaN(fB) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
                                float fFloatValue = ((Number) ddpVar.d()).floatValue();
                                iklVar.x(gos.b(iklVar, fFloatValue));
                                iklVar.y(gos.c(iklVar, fFloatValue));
                                iklVar.C(ila.a(0.5f, (fB + fIntBitsToFloat) / fIntBitsToFloat));
                            }
                            return fctx.a;
                        }
                    };
                    hmwVar2.af(objS3);
                }
                hmlVar2 = hmlVarC;
                gvk.c(gaj.b(ijn.a(icsVarG, (fdap) objS3), gspVar), ikpVar, j, j2, f2, 0.0f, null, hxe.d(728743275, new gop(fdatVar2, ddpVar, gspVar, fdatVar, fdaeVar, fdjxVar, z, fdauVar), hmlVarC), hmlVar2, 96);
            }
            objS5 = new fdat() { // from class: gnk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    gsq gsqVar;
                    final kjg kjgVar = (kjg) obj;
                    long j3 = ((kil) obj2).a;
                    long j4 = gos.a;
                    int iA = kil.a(j3);
                    final gsp gspVar2 = gspVar;
                    final float f3 = iA;
                    hjj hjjVarD = hfw.d(new fdap() { // from class: gno
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj3) {
                            hif hifVar = (hif) obj3;
                            long j5 = gos.a;
                            gsq gsqVar2 = gsq.a;
                            float f4 = f3;
                            hifVar.a(gsqVar2, f4);
                            int i12 = (int) (kjgVar.a & 4294967295L);
                            float f5 = i12;
                            float f6 = f4 / 2.0f;
                            if (f5 > f6 && !gspVar2.a) {
                                hifVar.a(gsq.c, f6);
                            }
                            if (i12 != 0) {
                                hifVar.a(gsq.b, Math.max(0.0f, f4 - f5));
                            }
                            return fctx.a;
                        }
                    });
                    int iOrdinal = ((gsq) gspVar2.d.j()).ordinal();
                    if (iOrdinal == 0) {
                        gsqVar = gsq.a;
                    } else if (iOrdinal == 1) {
                        gsqVar = gsq.b;
                        if (!hjjVarD.e(gsqVar)) {
                            gsqVar = gsq.a;
                        }
                    } else {
                        if (iOrdinal != 2) {
                            throw new fctg();
                        }
                        gsqVar = gsq.c;
                        if (!hjjVarD.e(gsqVar)) {
                            gsqVar = gsq.b;
                            if (!hjjVarD.e(gsqVar)) {
                                gsqVar = gsq.a;
                            }
                        }
                    }
                    return new fcti(hjjVarD, gsqVar);
                }
            };
            hmwVar2.af(objS5);
            ics icsVarA32 = hfw.a(icsVarA2, hgnVar, dwmVar2, (fdat) objS5);
            dvi dviVar2 = gspVar.d.d;
            if (z) {
                boolean zO2 = gspVar.d.o();
                i8 = i7 & 57344;
                objS = hmwVar2.S();
                if (i8 != 16384) {
                    objS = new goe(fdapVar, null);
                    hmwVar2.af(objS);
                    ics icsVarA42 = dvc.a(icsVarA32, dviVar2, dwmVar2, z7, null, zO2, (fdau) objS, false, 168);
                    zD = hmlVarC.D(strB);
                    objS2 = hmwVar2.S();
                    if (!zD) {
                        objS2 = new fdap() { // from class: gnl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                jto jtoVar = (jto) obj;
                                long j3 = gos.a;
                                jtk.o(jtoVar, strB);
                                jtk.z(jtoVar, 0.0f);
                                return fctx.a;
                            }
                        };
                        hmwVar2.af(objS2);
                        ics icsVarG2 = icj.g(jsh.c(icsVarA42, false, (fdap) objS2), new ehj(new eef(fddu.f((int) gspVar.a(), 0))));
                        if (i11 <= 1048576) {
                            if ((i7 & 112) == 32) {
                                z4 = ((i11 <= 1048576 && hmlVarC.D(gspVar)) || (i7 & 1572864) == 1048576) | ((i7 & 112) == 32 || ((i7 & 64) != 0 && hmlVarC.F(ddpVar)));
                                objS3 = hmwVar2.S();
                                if (!z4) {
                                    objS3 = new fdap() { // from class: gnm
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj) {
                                            ikl iklVar = (ikl) obj;
                                            long j3 = gos.a;
                                            float fB = gspVar.d.b();
                                            float fIntBitsToFloat = Float.intBitsToFloat((int) (iklVar.r & 4294967295L));
                                            if (!Float.isNaN(fB) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
                                                float fFloatValue = ((Number) ddpVar.d()).floatValue();
                                                iklVar.x(gos.b(iklVar, fFloatValue));
                                                iklVar.y(gos.c(iklVar, fFloatValue));
                                                iklVar.C(ila.a(0.5f, (fB + fIntBitsToFloat) / fIntBitsToFloat));
                                            }
                                            return fctx.a;
                                        }
                                    };
                                    hmwVar2.af(objS3);
                                    hmlVar2 = hmlVarC;
                                    gvk.c(gaj.b(ijn.a(icsVarG2, (fdap) objS3), gspVar), ikpVar, j, j2, f2, 0.0f, null, hxe.d(728743275, new gop(fdatVar2, ddpVar, gspVar, fdatVar, fdaeVar, fdjxVar, z, fdauVar), hmlVarC), hmlVar2, 96);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gnn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ede edeVar2 = edeVar;
                    ddp ddpVar2 = ddpVar;
                    fdjx fdjxVar2 = fdjxVar;
                    fdae fdaeVar2 = fdaeVar;
                    fdap fdapVar2 = fdapVar;
                    ics icsVar2 = icsVar;
                    gsp gspVar2 = gspVar;
                    float f3 = f;
                    boolean z8 = z;
                    ikp ikpVar2 = ikpVar;
                    long j3 = j;
                    long j4 = j2;
                    float f4 = f2;
                    fdat fdatVar3 = fdatVar;
                    int i12 = i;
                    fdat fdatVar4 = fdatVar2;
                    int iA = hpy.a(i12 | 1);
                    int iA2 = hpy.a(i2);
                    gos.e(edeVar2, ddpVar2, fdjxVar2, fdaeVar2, fdapVar2, icsVar2, gspVar2, f3, z8, ikpVar2, j3, j4, f4, fdatVar3, fdatVar4, fdauVar, (hml) obj, iA, iA2);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final gsp f(boolean z, hml hmlVar, int i, int i2) {
        Object objF = hmlVar.f();
        if (objF == hmk.a) {
            objF = new fdap() { // from class: gnp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    long j = gos.a;
                    return true;
                }
            };
            hmlVar.y(objF);
        }
        return gsi.a(1 == ((z ? 1 : 0) & ((i2 & 1) ^ 1)), (fdap) objF, gsq.a, false, hmlVar, (i & 14) | 384, 56);
    }
}
