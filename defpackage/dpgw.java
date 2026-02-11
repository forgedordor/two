package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpgw {
    /* JADX DEBUG: Class process forced to load method for inline: dphg.b(lvc, lva, fcxy):java.lang.Object */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (defpackage.dphg.a(r6, r7, new defpackage.dphd(), r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(final eg egVar, final String str, fcxy fcxyVar) throws Throwable {
        dpgt dpgtVar;
        Object obj;
        if (fcxyVar instanceof dpgt) {
            dpgtVar = (dpgt) fcxyVar;
            int i = dpgtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dpgtVar.c = i - Integer.MIN_VALUE;
            } else {
                dpgtVar = new dpgt(fcxyVar);
            }
        }
        Object obj2 = dpgtVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dpgtVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            lvc lvcVarP = egVar.P();
            lva lvaVar = lva.ON_PAUSE;
            fdae fdaeVar = new fdae() { // from class: dpgs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return dpgw.c(egVar, str);
                }
            };
            dpgtVar.a = egVar;
            dpgtVar.c = 1;
            obj = egVar;
            if (dphg.a(lvcVarP, lvaVar, fdaeVar, dpgtVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return fctx.a;
        }
        Object obj3 = dpgtVar.a;
        fctl.b(obj2);
        obj = obj3;
        lvc lvcVarP2 = ((hl) obj).P();
        lva lvaVar2 = lva.ON_RESUME;
        dpgtVar.a = null;
        dpgtVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (defpackage.dphg.a(r6, r7, new defpackage.dphd(), r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(final eg egVar, final Intent intent, fcxy fcxyVar) throws Throwable {
        dpgu dpguVar;
        Object obj;
        if (fcxyVar instanceof dpgu) {
            dpguVar = (dpgu) fcxyVar;
            int i = dpguVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dpguVar.c = i - Integer.MIN_VALUE;
            } else {
                dpguVar = new dpgu(fcxyVar);
            }
        }
        Object obj2 = dpguVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dpguVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            lvc lvcVarP = egVar.P();
            lva lvaVar = lva.ON_PAUSE;
            fdae fdaeVar = new fdae() { // from class: dpgr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    egVar.startActivity(intent);
                    return fctx.a;
                }
            };
            dpguVar.a = egVar;
            dpguVar.c = 1;
            obj = egVar;
            if (dphg.a(lvcVarP, lvaVar, fdaeVar, dpguVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return fctx.a;
        }
        Object obj3 = dpguVar.a;
        fctl.b(obj2);
        obj = obj3;
        lvc lvcVarP2 = ((hl) obj).P();
        lva lvaVar2 = lva.ON_RESUME;
        dpguVar.a = null;
        dpguVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fctx c(eg egVar, String str) {
        try {
            egVar.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(a.v(str, "market://details?id="))));
        } catch (ActivityNotFoundException unused) {
            egVar.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=".concat(String.valueOf(str)))));
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object d(eg egVar, String str, adx adxVar, Object obj, fcxy fcxyVar) {
        fdiu fdiuVar = new fdiu(fcym.c(fcxyVar), 1);
        fdiuVar.B();
        egVar.h.b(str, adxVar, new dpgv(fdiuVar)).a(obj, null);
        Object objM = fdiuVar.m();
        if (objM == fcyl.a) {
            fcxyVar.getClass();
        }
        return objM;
    }
}
