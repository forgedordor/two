package defpackage;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmip {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dmhc dmhcVar, ics icsVar, hml hmlVar, final int i, final int i2) {
        int i3;
        final ics icsVar2;
        hmw hmwVar;
        Object objS;
        Object obj;
        final ddp ddpVar;
        final lvj lvjVar;
        boolean zF;
        Object objS2;
        boolean zF2;
        Object objS3;
        boolean zF3;
        Object objS4;
        hpx hpxVarL;
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(1254868071);
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dmhcVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i3 & 19) == 18 || !hmlVarC.I()) {
                ics icsVar3 = i5 == 0 ? ics.e : icsVar2;
                hmlVarC.v(1849434622);
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                obj = hmk.a;
                if (objS == obj) {
                    objS = ddq.a(0.0f);
                    hmwVar.af(objS);
                }
                ddpVar = (ddp) objS;
                hmwVar.ab();
                lvjVar = (lvj) hmlVarC.e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                long j = ije.d;
                long j2 = ije.a;
                gjk gjkVarA = dtfh.a(ijg.f(ije.d(j2), ije.c(j2), ije.b(j2), 0.5f, ije.f(j2)), j, hmlVarC, 12);
                ics icsVarC = dkr.c(egq.k(icsVar3, 52.0f), 3.0f, j, evn.a);
                hmlVarC.v(5004770);
                zF = hmlVarC.F(ddpVar);
                objS2 = hmwVar.S();
                if (!zF || objS2 == obj) {
                    objS2 = new fdap() { // from class: dmil
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            ikl iklVar = (ikl) obj2;
                            iklVar.getClass();
                            ddp ddpVar2 = ddpVar;
                            iklVar.x(((Number) ddpVar2.d()).floatValue());
                            iklVar.y(((Number) ddpVar2.d()).floatValue());
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS2);
                }
                hmwVar.ab();
                ics icsVarA = ijn.a(icsVarC, (fdap) objS2);
                hmlVarC.v(-1633490746);
                zF2 = ((i3 & 14) != 4) | hmlVarC.F(lvjVar);
                objS3 = hmwVar.S();
                if (!zF2 || objS3 == obj) {
                    objS3 = new fdae() { // from class: dmim
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            dmhcVar.a.invoke(lvjVar);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS3);
                }
                hmwVar.ab();
                hmlVarC = hmlVarC;
                ics icsVar4 = icsVar3;
                dtfk.a((fdae) objS3, icsVarA, false, null, gjkVarA, dmib.a, hmlVarC, 1572864, 44);
                fctx fctxVar = fctx.a;
                hmlVarC.v(5004770);
                zF3 = hmlVarC.F(ddpVar);
                objS4 = hmwVar.S();
                if (!zF3 || objS4 == obj) {
                    objS4 = new dmio(ddpVar, null);
                    hmwVar.af(objS4);
                }
                hmwVar.ab();
                hob.g(fctxVar, (fdat) objS4, hmlVarC);
                icsVar2 = icsVar4;
            } else {
                hmlVarC.s();
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dmin
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj2, Object obj3) {
                        ((Integer) obj3).intValue();
                        dmhc dmhcVar2 = dmhcVar;
                        int i6 = i;
                        dmip.a(dmhcVar2, icsVar2, (hml) obj2, hpy.a(i6 | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        icsVar2 = icsVar;
        if ((i3 & 19) == 18) {
            if (i5 == 0) {
            }
            hmlVarC.v(1849434622);
            hmwVar = (hmw) hmlVarC;
            objS = hmwVar.S();
            obj = hmk.a;
            if (objS == obj) {
            }
            ddpVar = (ddp) objS;
            hmwVar.ab();
            lvjVar = (lvj) hmlVarC.e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            long j3 = ije.d;
            long j22 = ije.a;
            gjk gjkVarA2 = dtfh.a(ijg.f(ije.d(j22), ije.c(j22), ije.b(j22), 0.5f, ije.f(j22)), j3, hmlVarC, 12);
            ics icsVarC2 = dkr.c(egq.k(icsVar3, 52.0f), 3.0f, j3, evn.a);
            hmlVarC.v(5004770);
            zF = hmlVarC.F(ddpVar);
            objS2 = hmwVar.S();
            if (!zF) {
                objS2 = new fdap() { // from class: dmil
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        ikl iklVar = (ikl) obj2;
                        iklVar.getClass();
                        ddp ddpVar2 = ddpVar;
                        iklVar.x(((Number) ddpVar2.d()).floatValue());
                        iklVar.y(((Number) ddpVar2.d()).floatValue());
                        return fctx.a;
                    }
                };
                hmwVar.af(objS2);
                hmwVar.ab();
                ics icsVarA2 = ijn.a(icsVarC2, (fdap) objS2);
                hmlVarC.v(-1633490746);
                zF2 = ((i3 & 14) != 4) | hmlVarC.F(lvjVar);
                objS3 = hmwVar.S();
                if (!zF2) {
                    objS3 = new fdae() { // from class: dmim
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            dmhcVar.a.invoke(lvjVar);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS3);
                    hmwVar.ab();
                    hmlVarC = hmlVarC;
                    ics icsVar42 = icsVar3;
                    dtfk.a((fdae) objS3, icsVarA2, false, null, gjkVarA2, dmib.a, hmlVarC, 1572864, 44);
                    fctx fctxVar2 = fctx.a;
                    hmlVarC.v(5004770);
                    zF3 = hmlVarC.F(ddpVar);
                    objS4 = hmwVar.S();
                    if (!zF3) {
                        objS4 = new dmio(ddpVar, null);
                        hmwVar.af(objS4);
                        hmwVar.ab();
                        hob.g(fctxVar2, (fdat) objS4, hmlVarC);
                        icsVar2 = icsVar42;
                    }
                }
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }
}
