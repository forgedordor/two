package defpackage;

import android.net.Uri;
import j$.time.Duration;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xxu implements dpmh {
    public final xxe a;
    private final fctc b;
    private final fctc c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xxu(final fcsu fcsuVar, xxe xxeVar) {
        fcsuVar.getClass();
        this.a = xxeVar;
        this.b = fctd.a(new fdae() { // from class: xxh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return (xye) fcsuVar.b();
            }
        });
        this.c = fctd.a(new fdae() { // from class: xxi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return false;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean h(xvx xvxVar) {
        Object obj = ((dpqk) xvxVar.d.a()).a;
        dpsb dpsbVar = obj instanceof dpsb ? (dpsb) obj : null;
        return dpsbVar != null && ((Boolean) dpsbVar.f.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpmh
    public final dpos a() {
        return new dpos(new hxd(1455621114, true, new xxo()), new hxd(1845896346, true, new xxq(this)), new hxd(-1191112407, true, new xxs(this)), new hxd(778024428, true, new xxt(this)), xvh.a, null, null, 193);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpmh
    public final /* synthetic */ Object b(fdjx fdjxVar, fdae fdaeVar) {
        Object dojuVar;
        Object objA;
        xye xyeVar = (xye) this.b.a();
        iaf iafVar = new iaf();
        final xxe xxeVar = this.a;
        List<ajlt> list = xxeVar.a;
        fduf fdufVar = xxeVar.c;
        auvw.m(fdjxVar, null, new xyd(fdufVar, iafVar, list, xyeVar, fdjxVar, fdaeVar, null), 3);
        hpl hplVar = new hpl(new dpqk(null, 0.0f, null), hsi.a);
        fdvc fdvcVarC = auyf.c(fdufVar, fdjxVar, new fdap() { // from class: xxx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                return ((ajlt) xxeVar.a.get(((Integer) obj).intValue())).b().a();
            }
        });
        ArrayList arrayList = new ArrayList();
        for (ajlt ajltVar : list) {
            amvr amvrVarG = ajltVar.g();
            if (le.m(amvrVarG.b()) && (amvrVarG instanceof amwm)) {
                amwm amwmVar = (amwm) amvrVarG;
                String strB = amwmVar.b();
                strB.getClass();
                dohm dohmVar = (dohm) dogi.c(strB);
                String string = amwmVar.e().toString();
                string.getClass();
                String strL = amwmVar.l();
                int width = amwmVar.f().getWidth();
                int height = amwmVar.f().getHeight();
                Instant instantOfEpochMilli = amwmVar instanceof amvy ? Instant.ofEpochMilli(((amvy) amwmVar).a()) : Instant.now();
                instantOfEpochMilli.getClass();
                dojuVar = new dojr(dohmVar, string, null, strL, width, height, 0L, instantOfEpochMilli, dltb.a, 4);
            } else {
                if (!le.z(amvrVarG.b()) || !(amvrVarG instanceof amvy)) {
                    throw new IllegalStateException("Unhandled message content-type: ".concat(String.valueOf(amvrVarG.b())));
                }
                amvy amvyVar = (amvy) amvrVarG;
                dojm dojmVar = (dojm) dogi.c(amvyVar.b());
                Uri uriE = amvyVar.e();
                if (true == fdbq.f(uriE, Uri.EMPTY)) {
                    uriE = null;
                }
                if (uriE == null) {
                    uriE = amvyVar.d();
                }
                if (uriE == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                String string2 = uriE.toString();
                string2.getClass();
                int width2 = amvyVar.f().getWidth();
                int height2 = amvyVar.f().getHeight();
                Instant instantOfEpochMilli2 = Instant.ofEpochMilli(amvyVar.a());
                instantOfEpochMilli2.getClass();
                dltb dltbVar = dltb.a;
                Object objOrElse = amvyVar.k().orElse(0L);
                objOrElse.getClass();
                Duration durationOfMillis = Duration.ofMillis(((Number) objOrElse).longValue());
                durationOfMillis.getClass();
                dojuVar = new doju(dojmVar, string2, null, null, width2, height2, 0L, instantOfEpochMilli2, dltbVar, durationOfMillis, 12);
            }
            if (dojuVar instanceof dojr) {
                dprx dprxVar = xyeVar.a;
                String strA = ajltVar.b().a();
                strA.getClass();
                objA = dprx.a(new dprz(strA, (dojr) dojuVar, null, null, true, true, null, 68));
            } else {
                if (!(dojuVar instanceof doju)) {
                    dojuVar.toString();
                    throw new IllegalStateException("Unhandled media attachment ".concat(dojuVar.toString()));
                }
                dptk dptkVar = xyeVar.b;
                String strA2 = ajltVar.b().a();
                strA2.getClass();
                objA = dptkVar.a(fdjxVar, new dptm(strA2, (doju) dojuVar, null, null, true, false, null, 228));
            }
            arrayList.add(objA);
        }
        xxy xxyVar = new xxy(null, xyeVar, fdjxVar, xxeVar, iafVar);
        int i = fdsn.a;
        return new xvx(fdjxVar, fdvcVarC, iafVar, fdtg.b(new fdwg(xxyVar, fdufVar), fdjxVar, fdur.b, null), hplVar, arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final dplv dplvVar, final ics icsVar, final xvx xvxVar, final xxe xxeVar, hml hmlVar, final int i) {
        int i2;
        ics icsVar2;
        hml hmlVar2;
        hmw hmwVar;
        hml hmlVarC = hmlVar.c(-1074960350);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.F(dplvVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            icsVar2 = icsVar;
            i2 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
        } else {
            icsVar2 = icsVar;
        }
        if ((i & 384) == 0) {
            i2 |= true != ((i & 512) == 0 ? hmlVarC.D(xvxVar) : hmlVarC.F(xvxVar)) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.F(xxeVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.F(this) ? 8192 : 16384;
        }
        if ((i2 & 9363) == 9362 && hmlVarC.I()) {
            hmlVarC.s();
            hmlVar2 = hmlVarC;
        } else {
            int i3 = xxeVar.b;
            hmlVarC.v(5004770);
            boolean zF = hmlVarC.F(xxeVar);
            hmw hmwVar2 = (hmw) hmlVarC;
            Object objS = hmwVar2.S();
            if (zF || objS == hmk.a) {
                objS = new fdae() { // from class: xxj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return Integer.valueOf(xxeVar.d);
                    }
                };
                hmwVar2.af(objS);
            }
            hmwVar2.ab();
            etv etvVarB = eua.b(i3, (fdae) objS, hmlVarC, 2);
            boolean zH = h(xvxVar);
            Integer numValueOf = Integer.valueOf(etvVarB.j());
            hmlVarC.v(-1633490746);
            boolean zF2 = hmlVarC.F(xxeVar) | hmlVarC.D(etvVarB);
            Object objS2 = hmwVar2.S();
            if (zF2 || objS2 == hmk.a) {
                objS2 = new xxm(xxeVar, etvVarB, null);
                hmwVar2.af(objS2);
            }
            hmwVar2.ab();
            hob.g(numValueOf, (fdat) objS2, hmlVarC);
            hmlVarC.v(2050240754);
            ics icsVarE = ics.e;
            if (!zH) {
                icsVarE = dplvVar.e(dplvVar.d(icsVarE, hmlVarC), hmlVarC);
            }
            hmwVar2.ab();
            List list = xvxVar.e;
            int i4 = i2;
            int i5 = (i4 & 14) | 100859904 | ((i4 << 15) & 3670016);
            hmlVar2 = hmlVarC;
            dppw.a(dplvVar, list, etvVarB, dplvVar.b(), true, icsVar2, efy.j(icsVarE, 0.0f, 0.0f, 0.0f, 24.0f, 7), hxe.d(146510602, new xxn(dplvVar, zH, xvxVar), hmlVarC), ((Boolean) this.c.a()).booleanValue(), null, null, hmlVar2, i5, 0, 3328);
            hox hoxVar = xvxVar.d;
            hmlVar2.v(5004770);
            if ((i4 & 896) != 256) {
                boolean z = false;
                if ((i4 & 512) != 0 && hmlVar2.F(xvxVar)) {
                    z = true;
                }
                Object objS3 = hmwVar2.S();
                if (z || objS3 == hmk.a) {
                    objS3 = new fdae() { // from class: xxk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return fcva.P(xvxVar.e);
                        }
                    };
                    hmwVar = hmwVar2;
                    hmwVar.af(objS3);
                } else {
                    hmwVar = hmwVar2;
                }
                hmwVar.ab();
                dpqq.a(hoxVar, etvVarB, list, (fdae) objS3, hmlVar2, 0);
            }
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: xxl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    xxu xxuVar = this.a;
                    dplv dplvVar2 = dplvVar;
                    ics icsVar3 = icsVar;
                    xvx xvxVar2 = xvxVar;
                    xxuVar.c(dplvVar2, icsVar3, xvxVar2, xxeVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(final iiy iiyVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(862909281);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(iiyVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ics icsVarC = ijn.c(egq.e(egq.d(ics.e, 1.0f), 186.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, 1, 458751);
            hmlVarC.v(5004770);
            int i4 = i2 & 14;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (i4 == 4 || objS == hmk.a) {
                objS = new fdap() { // from class: xxf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        imw imwVar = (imw) obj;
                        imwVar.getClass();
                        imwVar.p();
                        imy.i(imwVar, iiyVar, 0L, 0L, 0.0f, null, 0, 126);
                        return fctx.a;
                    }
                };
                hmwVar.af(objS);
            }
            hmwVar.ab();
            ecz.b(ifb.c(icsVarC, (fdap) objS), hmlVarC, 0);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: xxg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    xxu xxuVar = this.a;
                    int i5 = i;
                    xxuVar.d(iiyVar, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    @Override // defpackage.dpmi
    public final /* synthetic */ void e() {
    }

    @Override // defpackage.dpmi
    public final /* synthetic */ void f() {
    }
}
