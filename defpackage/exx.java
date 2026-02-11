package defpackage;

import android.content.res.Resources;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class exx {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(fmx fmxVar, fcxy fcxyVar) throws Throwable {
        exw exwVar;
        if (fcxyVar instanceof exw) {
            exwVar = (exw) fcxyVar;
            int i = exwVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                exwVar.b = i - Integer.MIN_VALUE;
            } else {
                exwVar = new exw(fcxyVar);
            }
        }
        Object obj = exwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = exwVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            exwVar.c = fmxVar;
            exwVar.b = 1;
            if (fmxVar.g(exwVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fmxVar = exwVar.c;
            fctl.b(obj);
        }
        int i3 = (fmxVar.v() ? 1 : 0) | (true != fmxVar.x() ? 0 : 2);
        int i4 = true != fmxVar.w() ? 0 : 4;
        return new fay(i3 | i4 | (true != fmxVar.y() ? 0 : 8) | (true == fmxVar.u() ? 16 : 0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final flg flgVar, fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        final fdat fdatVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-954926513);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(flgVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
        }
        if (hmlVarC.J((i2 & 19) != 18, i2 & 1)) {
            hmlVarC.v(1647943935);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = new dqo(null);
                hmwVar.af(objS);
            }
            final dqo dqoVar = (dqo) objS;
            Object objS2 = hmwVar.S();
            if (objS2 == obj) {
                objS2 = new fdae() { // from class: exo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        dqp.a(dqoVar);
                        return fctx.a;
                    }
                };
                hmwVar.af(objS2);
            }
            fdatVar2 = fdatVar;
            dqa.a(dqoVar, (fdae) objS2, new fdap() { // from class: fli
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    final flg flgVar2 = flgVar;
                    dqj dqjVar = (dqj) obj2;
                    fbe fbeVar = fbe.b;
                    boolean zD = flgVar2.D();
                    fdae fdaeVar = new fdae() { // from class: flj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            flgVar2.k();
                            return fctx.a;
                        }
                    };
                    dqo dqoVar2 = dqoVar;
                    flq.a(dqjVar, dqoVar2, fbeVar, zD, fdaeVar);
                    fctx fctxVar = fctx.a;
                    flq.a(dqjVar, dqoVar2, fbe.d, !flgVar2.B(), new fdae() { // from class: flk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            flgVar2.m();
                            return fctx.a;
                        }
                    });
                    fcva.g(fctxVar, fctxVar);
                    return fctxVar;
                }
            }, null, false, null, fdatVar2, hmlVarC, ((i2 << 15) & 3670016) | 54, 56);
            hmwVar.ab();
        } else {
            fdatVar2 = fdatVar;
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: exp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    flg flgVar2 = flgVar;
                    int i4 = i;
                    exx.b(flgVar2, fdatVar2, (hml) obj2, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final fmx fmxVar, fdat fdatVar, hml hmlVar, final int i) throws Resources.NotFoundException {
        int i2;
        final fdat fdatVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(2080741862);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(fmxVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
        }
        if (hmlVarC.J((i2 & 19) != 18, i2 & 1)) {
            hmlVarC.v(-1881815793);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = new dqo(null);
                hmwVar.af(objS);
            }
            final dqo dqoVar = (dqo) objS;
            Object objS2 = hmwVar.S();
            if (objS2 == obj) {
                objS2 = hob.a(fcyi.a, hmlVarC);
                hmwVar.af(objS2);
            }
            final fdjx fdjxVar = (fdjx) objS2;
            Object objS3 = hmwVar.S();
            if (objS3 == obj) {
                hpl hplVar = new hpl(new fay(0), hsi.a);
                hmwVar.af(hplVar);
                objS3 = hplVar;
            }
            final hox hoxVar = (hox) objS3;
            Object objS4 = hmwVar.S();
            if (objS4 == obj) {
                objS4 = new fdae() { // from class: exq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        dqp.a(dqoVar);
                        return fctx.a;
                    }
                };
                hmwVar.af(objS4);
            }
            fdae fdaeVar = (fdae) objS4;
            fdap fdapVar = new fdap() { // from class: fnc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    dqj dqjVar = (dqj) obj2;
                    int i4 = ((fay) hoxVar.a()).a;
                    int i5 = i4 & 4;
                    fbe fbeVar = fbe.a;
                    final fmx fmxVar2 = fmxVar;
                    fdae fdaeVar2 = new fdae() { // from class: fnd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fmxVar2.D();
                            return fctx.a;
                        }
                    };
                    boolean z = i5 == 4;
                    dqo dqoVar2 = dqoVar;
                    fnn.a(dqjVar, dqoVar2, fbeVar, z, fdaeVar2);
                    fnn.a(dqjVar, dqoVar2, fbe.b, 1 == (i4 & 1), new fdae() { // from class: fne
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fmxVar2.H(false);
                            return fctx.a;
                        }
                    });
                    int i6 = i4 & 2;
                    fnn.a(dqjVar, dqoVar2, fbe.c, i6 == 2, new fdae() { // from class: fnf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fmxVar2.G();
                            return fctx.a;
                        }
                    });
                    int i7 = i4 & 8;
                    fnn.a(dqjVar, dqoVar2, fbe.d, i7 == 8, new fdae() { // from class: fng
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fmxVar2.m();
                            return fctx.a;
                        }
                    });
                    int i8 = i4 & 16;
                    fnn.a(dqjVar, dqoVar2, fbe.e, i8 == 16, new fdae() { // from class: fnh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fmxVar2.h();
                            return fctx.a;
                        }
                    });
                    return fctx.a;
                }
            };
            boolean zA = fmxVar.A();
            boolean zF = hmlVarC.F(fdjxVar) | hmlVarC.F(fmxVar);
            Object objS5 = hmwVar.S();
            if (zF || objS5 == obj) {
                objS5 = new fdae() { // from class: exr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        fdil.d(fdjxVar, null, fdjz.d, new ext(hoxVar, fmxVar, null), 1);
                        return fctx.a;
                    }
                };
                hmwVar.af(objS5);
            }
            fdatVar2 = fdatVar;
            dqa.a(dqoVar, fdaeVar, fdapVar, null, zA, (fdae) objS5, fdatVar2, hmlVarC, ((i2 << 15) & 3670016) | 54, 8);
            hmwVar.ab();
        } else {
            fdatVar2 = fdatVar;
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: exs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) throws Resources.NotFoundException {
                    ((Integer) obj3).intValue();
                    fmx fmxVar2 = fmxVar;
                    int i4 = i;
                    exx.c(fmxVar2, fdatVar2, (hml) obj2, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
