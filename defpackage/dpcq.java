package defpackage;

import android.content.Context;
import android.view.Window;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpcq {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(hml hmlVar, int i) {
        final Window window;
        boolean zF;
        hmw hmwVar;
        Object objS;
        final int i2;
        hml hmlVarC = hmlVar.c(1596226231);
        if (i == 0) {
            i2 = 0;
            if (hmlVarC.I()) {
                hmlVarC.s();
            } else {
                i = 0;
                window = dpgx.b((Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b)).getWindow();
                hmlVarC.v(5004770);
                zF = hmlVarC.F(window);
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                if (!zF || objS == hmk.a) {
                    objS = new fdap() { // from class: dpcm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            ((hny) obj).getClass();
                            Window window2 = window;
                            lfq.a(window2, false);
                            return new dpco(window2);
                        }
                    };
                    hmwVar.af(objS);
                }
                hmwVar.ab();
                hob.c(window, (fdap) objS, hmlVarC);
                i2 = i;
            }
        } else {
            window = dpgx.b((Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b)).getWindow();
            hmlVarC.v(5004770);
            zF = hmlVarC.F(window);
            hmwVar = (hmw) hmlVarC;
            objS = hmwVar.S();
            if (!zF) {
                objS = new fdap() { // from class: dpcm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        ((hny) obj).getClass();
                        Window window2 = window;
                        lfq.a(window2, false);
                        return new dpco(window2);
                    }
                };
                hmwVar.af(objS);
                hmwVar.ab();
                hob.c(window, (fdap) objS, hmlVarC);
                i2 = i;
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dpcn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dpcq.a((hml) obj, hpy.a(i2 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
