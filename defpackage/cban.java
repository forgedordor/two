package defpackage;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cban {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/workqueue/WorkQueueConstraintEvaluator");
    public final cbcr b;
    public final Context c;
    private final fdjx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cban(cbcr cbcrVar, Context context, fdjx fdjxVar) {
        cbcrVar.getClass();
        context.getClass();
        fdjxVar.getClass();
        this.b = cbcrVar;
        this.c = context;
        this.d = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(pzj pzjVar, fcxy fcxyVar) throws Throwable {
        cbam cbamVar;
        if (fcxyVar instanceof cbam) {
            cbamVar = (cbam) fcxyVar;
            int i = cbamVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbamVar.c = i - Integer.MIN_VALUE;
            } else {
                cbamVar = new cbam(this, fcxyVar);
            }
        }
        Object objB = cbamVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbamVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objB);
            fdjx fdjxVar = this.d;
            fcyi fcyiVar = fcyi.a;
            fdjz fdjzVar = fdjz.a;
            fdkf[] fdkfVarArr = {fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new cbaj(null, this, pzjVar)), fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new cbak(null, this, pzjVar)), fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new cbal(null, this, pzjVar))};
            cbamVar.c = 1;
            objB = fdii.b(fdkfVarArr, cbamVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        Iterable iterable = (Iterable) objB;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z = true;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (!((Boolean) it.next()).booleanValue()) {
                    break;
                }
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
