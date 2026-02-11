package defpackage;

import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkkg {
    public static final dkkg a = new dkkg();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dkkg() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float b(boolean z) {
        return z ? 504.0f : 356.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float c(float f, boolean z, boolean z2, hml hmlVar, int i) {
        float fEl;
        hmlVar.v(-508501803);
        int width = ((View) hmlVar.e(AndroidCompositionLocals_androidKt.f)).getWidth();
        if (width > 0) {
            hmlVar.v(-427296121);
            fEl = ((kio) hmlVar.e(jmh.e)).el(width);
            hmlVar.o();
        } else {
            hmlVar.v(-427212452);
            fEl = ((Configuration) hmlVar.e(AndroidCompositionLocals_androidKt.a)).screenWidthDp;
            hmlVar.o();
        }
        if (1 == (i & 1)) {
            f = 360.0f;
        }
        if (z && Float.compare(f, 325.0f) > 0) {
            Log.println(4, "getBubbleMaxWidth", " the max width passed to the function was bigger than the maximum allowed: " + kir.a(f) + " > " + kir.a(325.0f));
            f = 325.0f;
        }
        float f2 = z ? ((kir) fddu.n(new kir((fEl - 16.0f) - 70.0f), new kir(0.0f))).a : ((kir) fddu.n(new kir((fEl - 30.0f) - 16.0f), new kir(0.0f))).a;
        boolean z3 = z2 & ((i & 4) == 0);
        float fMin = Math.min(f, f2);
        if (z3) {
            fMin -= 22.0f;
        }
        hmlVar.o();
        return fMin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0099, code lost:
    
        if (defpackage.ddp.k(r1, r2, r3, null, r5, 12) != r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ddp ddpVar, fcxy fcxyVar) throws Throwable {
        dkkf dkkfVar;
        ddp ddpVar2;
        if (fcxyVar instanceof dkkf) {
            dkkfVar = (dkkf) fcxyVar;
            int i = dkkfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dkkfVar.c = i - Integer.MIN_VALUE;
            } else {
                dkkfVar = new dkkf(this, fcxyVar);
            }
        }
        dkkf dkkfVar2 = dkkfVar;
        Object obj = dkkfVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dkkfVar2.c;
        if (i2 == 0) {
            fctl.b(obj);
            Float f = new Float(-20.0f);
            dia diaVarC = dea.c(BasePaymentResult.ERROR_REQUEST_FAILED, 0, null, 6);
            dkkfVar2.d = ddpVar;
            dkkfVar2.c = 1;
            ddpVar2 = ddpVar;
            if (ddp.k(ddpVar2, f, diaVarC, null, dkkfVar2, 12) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            ddp ddpVar3 = dkkfVar2.d;
            fctl.b(obj);
            ddpVar2 = ddpVar3;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return fctx.a;
            }
            ddp ddpVar4 = dkkfVar2.d;
            fctl.b(obj);
            ddpVar2 = ddpVar4;
            Float f2 = new Float(0.0f);
            dia diaVarC2 = dea.c(100, 0, dev.d, 2);
            dkkfVar2.d = null;
            dkkfVar2.c = 3;
        }
        Float f3 = new Float(5.0f);
        dia diaVarC3 = dea.c(BasePaymentResult.ERROR_REQUEST_FAILED, 0, dev.d, 2);
        dkkfVar2.d = ddpVar2;
        dkkfVar2.c = 2;
        if (ddp.k(ddpVar2, f3, diaVarC3, null, dkkfVar2, 12) != fcylVar) {
            Float f22 = new Float(0.0f);
            dia diaVarC22 = dea.c(100, 0, dev.d, 2);
            dkkfVar2.d = null;
            dkkfVar2.c = 3;
        }
        return fcylVar;
    }
}
