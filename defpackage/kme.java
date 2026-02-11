package defpackage;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kme {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(fdae fdaeVar, knl knlVar, fdat fdatVar, hml hmlVar, int i, int i2) {
        int i3;
        knl knlVar2;
        int i4;
        knl knlVar3;
        hpx hpxVarL;
        boolean z;
        int i5 = i2 & 1;
        hml hmlVarC = hmlVar.c(826668973);
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.F(fdaeVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                knlVar2 = knlVar;
                i3 |= true != hmlVarC.D(knlVar2) ? 16 : 32;
            }
            if ((i & 384) == 0) {
                i3 |= true != hmlVarC.F(fdatVar) ? 128 : 256;
            }
            i4 = i3;
            if (hmlVarC.J((i4 & 147) == 146, i4 & 1)) {
                hmlVarC.s();
                knlVar3 = knlVar2;
            } else {
                knlVar3 = i6 != 0 ? new knl(false, 7) : knlVar2;
                View view = (View) hmlVarC.e(AndroidCompositionLocals_androidKt.f);
                kio kioVar = (kio) hmlVarC.e(jmh.e);
                kji kjiVar = (kji) hmlVarC.e(jmh.j);
                hnb hnbVarC = hmg.c(hmlVarC);
                hsf hsfVarA = hsc.a(fdatVar, hmlVarC);
                Object[] objArr = new Object[0];
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                Object obj = hmk.a;
                if (objS == obj) {
                    objS = kma.a;
                    hmwVar.af(objS);
                }
                UUID uuid = (UUID) hxy.a(objArr, (fdae) objS, hmlVarC, 48);
                boolean zD = hmlVarC.D(view) | hmlVarC.D(kioVar);
                Object objS2 = hmwVar.S();
                if (zD || objS2 == obj) {
                    knp knpVar = new knp(fdaeVar, knlVar3, view, kjiVar, kioVar, uuid);
                    z = true;
                    knpVar.d.c(hnbVarC, new hxd(346960332, true, new klz(hsfVarA)));
                    hmwVar.af(knpVar);
                    objS2 = knpVar;
                } else {
                    z = true;
                }
                knp knpVar2 = (knp) objS2;
                fctx fctxVar = fctx.a;
                boolean zF = hmlVarC.F(knpVar2);
                Object objS3 = hmwVar.S();
                if (zF || objS3 == obj) {
                    objS3 = new klt(knpVar2, null);
                    hmwVar.af(objS3);
                }
                hob.g(fctxVar, (fdat) objS3, hmlVarC);
                boolean zF2 = hmlVarC.F(knpVar2);
                Object objS4 = hmwVar.S();
                if (zF2 || objS4 == obj) {
                    objS4 = new klv(knpVar2);
                    hmwVar.af(objS4);
                }
                hob.c(knpVar2, (fdap) objS4, hmlVarC);
                boolean zF3 = hmlVarC.F(knpVar2) | ((i4 & 14) == 4 ? z : false);
                if ((i4 & 112) != 32) {
                    z = false;
                }
                boolean zB = zF3 | z | hmlVarC.B(kjiVar.ordinal());
                Object objS5 = hmwVar.S();
                if (zB || objS5 == obj) {
                    objS5 = new klw(knpVar2, fdaeVar, knlVar3, kjiVar);
                    hmwVar.af(objS5);
                }
                hob.i((fdae) objS5, hmlVarC);
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new klx(fdaeVar, knlVar3, fdatVar, i, i2);
                return;
            }
            return;
        }
        i3 |= 48;
        knlVar2 = knlVar;
        if ((i & 384) == 0) {
        }
        i4 = i3;
        if (hmlVarC.J((i4 & 147) == 146, i4 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ void b(ics icsVar, fdat fdatVar, hml hmlVar, int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1090521195);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
        }
        if (hmlVarC.J((i2 & 19) != 18, i2 & 1)) {
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                objS = kmc.a;
                hmwVar.af(objS);
            }
            ixm ixmVar = (ixm) objS;
            long jB = hmg.b(hmlVarC);
            long j = jB ^ (jB >>> 32);
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVar);
            int i4 = (((((i2 << 3) & 112) | (((i2 >> 3) & 14) | 384)) << 6) & 896) | 6;
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            int i5 = (int) j;
            hsk.b(hmlVarC, ixmVar, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar2 = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i5))) {
                Integer numValueOf = Integer.valueOf(i5);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar2);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            fdatVar.a(hmlVarC, Integer.valueOf((i4 >> 6) & 14));
            hmlVarC.n();
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new kmd(icsVar, fdatVar, i);
        }
    }
}
