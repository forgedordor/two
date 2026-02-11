package defpackage;

import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hnj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final hpu hpuVar, final fdat fdatVar, hml hmlVar, final int i) {
        hsl hslVar;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(-149765515);
        hmw hmwVar = (hmw) hmlVarC;
        hxi hxiVarAk = hmwVar.ak();
        hmwVar.ae(BasePaymentResult.ERROR_REQUEST_TIMEOUT, hmz.b);
        Object objS = hmwVar.S();
        if (fdbq.f(objS, hmk.a)) {
            hslVar = null;
        } else {
            objS.getClass();
            hslVar = (hsl) objS;
        }
        hng hngVar = hpuVar.a;
        hsl hslVarB = hngVar.b(hpuVar, hslVar);
        boolean zF = fdbq.f(hslVarB, hslVar);
        if (!zF) {
            hmwVar.af(hslVarB);
        }
        boolean z = true;
        if (!hmwVar.z) {
            hqz hqzVar = hmwVar.s;
            Object objJ = hqzVar.j(hqzVar.f);
            objJ.getClass();
            hxi hxiVar = (hxi) objJ;
            if (!(hmwVar.I() && zF) && (hpuVar.f || !hxiVarAk.containsKey(hngVar))) {
                hxiVarAk = hxiVarAk.i(hngVar, hslVarB);
            } else if ((zF && !hmwVar.l) || !hmwVar.l) {
                hxiVarAk = hxiVar;
            }
            if (!hmwVar.n && hxiVar == hxiVarAk) {
            }
            if (z && !hmwVar.z) {
                hmwVar.am(hxiVarAk);
            }
            hog hogVar = hmwVar.m;
            hogVar.d(hmz.a(hmwVar.l));
            hmwVar.l = z;
            hmwVar.B = hxiVarAk;
            hmwVar.ad(BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, hmz.c, 0, hxiVarAk);
            fdatVar.a(hmlVarC, Integer.valueOf((i >> 3) & 14));
            hmwVar.ab();
            hmwVar.ab();
            hmwVar.l = hmz.n(hogVar.b());
            hmwVar.B = null;
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: hnh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        hpu hpuVar2 = hpuVar;
                        int i2 = i;
                        hnj.a(hpuVar2, fdatVar, (hml) obj, hpy.a(i2 | 1));
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        if (hpuVar.f || !hxiVarAk.containsKey(hngVar)) {
            hxiVarAk = hxiVarAk.i(hngVar, hslVarB);
        }
        hmwVar.v = true;
        z = false;
        if (z) {
            hmwVar.am(hxiVarAk);
        }
        hog hogVar2 = hmwVar.m;
        hogVar2.d(hmz.a(hmwVar.l));
        hmwVar.l = z;
        hmwVar.B = hxiVarAk;
        hmwVar.ad(BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, hmz.c, 0, hxiVarAk);
        fdatVar.a(hmlVarC, Integer.valueOf((i >> 3) & 14));
        hmwVar.ab();
        hmwVar.ab();
        hmwVar.l = hmz.n(hogVar2.b());
        hmwVar.B = null;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final hpu[] hpuVarArr, final fdat fdatVar, hml hmlVar, final int i) {
        hxi hxiVarAl;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(415205898);
        hmw hmwVar = (hmw) hmlVarC;
        hxi hxiVarAk = hmwVar.ak();
        hmwVar.ae(BasePaymentResult.ERROR_REQUEST_TIMEOUT, hmz.b);
        boolean z = true;
        if (hmwVar.z) {
            hxiVarAl = hmwVar.al(hxiVarAk, hnl.a(hpuVarArr, hxiVarAk, hxi.d));
            hmwVar.v = true;
        } else {
            Object objK = hmwVar.s.k(0);
            objK.getClass();
            hxi hxiVar = (hxi) objK;
            Object objK2 = hmwVar.s.k(1);
            objK2.getClass();
            hxi hxiVar2 = (hxi) objK2;
            hxi hxiVarA = hnl.a(hpuVarArr, hxiVarAk, hxiVar2);
            if (!hmwVar.I() || hmwVar.n || !fdbq.f(hxiVar2, hxiVarA)) {
                hxiVarAl = hmwVar.al(hxiVarAk, hxiVarA);
                if (!hmwVar.n && fdbq.f(hxiVarAl, hxiVar)) {
                }
                if (z && !hmwVar.z) {
                    hmwVar.am(hxiVarAl);
                }
                hog hogVar = hmwVar.m;
                hogVar.d(hmz.a(hmwVar.l));
                hmwVar.l = z;
                hmwVar.B = hxiVarAl;
                hmwVar.ad(BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, hmz.c, 0, hxiVarAl);
                fdatVar.a(hmlVarC, Integer.valueOf((i >> 3) & 14));
                hmwVar.ab();
                hmwVar.ab();
                hmwVar.l = hmz.n(hogVar.b());
                hmwVar.B = null;
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                    hpxVarL.d = new fdat() { // from class: hni
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            hpu[] hpuVarArr2 = hpuVarArr;
                            int i2 = i;
                            hnj.b(hpuVarArr2, fdatVar, (hml) obj, hpy.a(i2 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            hmwVar.ac();
            hxiVarAl = hxiVar;
        }
        z = false;
        if (z) {
            hmwVar.am(hxiVarAl);
        }
        hog hogVar2 = hmwVar.m;
        hogVar2.d(hmz.a(hmwVar.l));
        hmwVar.l = z;
        hmwVar.B = hxiVarAl;
        hmwVar.ad(BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, hmz.c, 0, hxiVarAl);
        fdatVar.a(hmlVarC, Integer.valueOf((i >> 3) & 14));
        hmwVar.ab();
        hmwVar.ab();
        hmwVar.l = hmz.n(hogVar2.b());
        hmwVar.B = null;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }
}
