package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amjg {
    private final fcyh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amjg(fcyh fcyhVar) {
        fcyhVar.getClass();
        this.a = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageId messageId, fcxy fcxyVar) throws Throwable {
        amje amjeVar;
        if (fcxyVar instanceof amje) {
            amjeVar = (amje) fcxyVar;
            int i = amjeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                amjeVar.c = i - Integer.MIN_VALUE;
            } else {
                amjeVar = new amje(this, fcxyVar);
            }
        }
        Object objA = amjeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = amjeVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.a);
            amjd amjdVar = new amjd(null, messageId);
            amjeVar.c = 1;
            objA = fdin.a(fcyhVarA, amjdVar, amjeVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }
}
