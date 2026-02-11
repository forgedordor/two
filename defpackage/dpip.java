package defpackage;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpip {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int a(hox hoxVar) {
        return ((Number) hoxVar.a()).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(hml hmlVar, int i) {
        dpir dpirVar;
        final int i2;
        hml hmlVarC = hmlVar.c(120234263);
        if (i == 0) {
            i2 = 0;
            if (hmlVarC.I()) {
                hmlVarC.s();
            } else {
                i = 0;
                dpirVar = (dpir) hmlVarC.e(dpjg.a);
                if (dpirVar != null || !c(dpirVar)) {
                    dpirVar = null;
                }
                if (dpirVar != null) {
                    dpirVar.g((View) hmlVarC.e(AndroidCompositionLocals_androidKt.f), false);
                }
                i2 = i;
            }
        } else {
            dpirVar = (dpir) hmlVarC.e(dpjg.a);
            if (dpirVar != null) {
                dpirVar = null;
                if (dpirVar != null) {
                }
                i2 = i;
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dpin
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dpip.b((hml) obj, hpy.a(i2 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean c(dpir dpirVar) {
        dpjd dpjdVarF = dpirVar.f();
        return dpjdVarF == dpjd.a || dpjdVarF == dpjd.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean d(hml hmlVar) {
        hmlVar.v(1302998044);
        hmlVar.v(1849434622);
        Object objF = hmlVar.f();
        Object obj = hmk.a;
        if (objF == obj) {
            hpl hplVar = new hpl(dpjd.d, hsi.a);
            hmlVar.y(hplVar);
            objF = hplVar;
        }
        hox hoxVar = (hox) objF;
        hmlVar.o();
        int iA = ehv.d(hmlVar).a((kio) hmlVar.e(jmh.e));
        hmlVar.v(1849434622);
        Object objF2 = hmlVar.f();
        if (objF2 == obj) {
            hpl hplVar2 = new hpl(0, hsi.a);
            hmlVar.y(hplVar2);
            objF2 = hplVar2;
        }
        hox hoxVar2 = (hox) objF2;
        hmlVar.o();
        Integer numValueOf = Integer.valueOf(iA);
        Integer numValueOf2 = Integer.valueOf(a(hoxVar2));
        hmlVar.v(-1746271574);
        boolean zB = hmlVar.B(iA);
        Object objF3 = hmlVar.f();
        if (zB || objF3 == obj) {
            objF3 = new dpio(iA, hoxVar2, hoxVar, null);
            hmlVar.y(objF3);
        }
        hmlVar.o();
        hob.f(numValueOf, numValueOf2, (fdat) objF3, hmlVar);
        boolean z = e(hoxVar) == dpjd.a || e(hoxVar) == dpjd.b;
        hmlVar.o();
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final dpjd e(hox hoxVar) {
        return (dpjd) hoxVar.a();
    }
}
